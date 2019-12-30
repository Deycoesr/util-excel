package me.deycoesr.util.excel.core;

import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import me.deycoesr.util.excel.annotation.ExcelColumn;
import me.deycoesr.util.excel.annotation.ExcelObject;
import me.deycoesr.util.excel.exception.ExcelHandleException;
import me.deycoesr.util.excel.exception.MultipleValidateException;
import me.deycoesr.util.excel.exception.RequireException;
import me.deycoesr.util.excel.exception.ValidateException;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.*;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.*;

/**
 * <p>
 * 如果对于内存有要求建议使用 alibaba/easyexcel
 * 这个只是对 apache/poi 的再次封装
 * </p>
 *
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Monday 02 Dec 2019 13:58
 */
@Slf4j
public class ExcelReader {

    public static <T> List<T> read(@NonNull Class<T> targetClass, @NonNull InputStream inputStream) {
        ExcelObject annotation = targetClass.getAnnotation(ExcelObject.class);
        if (Objects.isNull(annotation)) {
            annotation = Definition.DEFAULT_EXCEL_OBJECT;
        }
        int headRow;
        if (annotation.headRow() > -1) {
            headRow = annotation.headRow();
        } else {
            throw new IllegalArgumentException();
        }
        List<T> result;
        try (Workbook workbook = WorkbookFactory.create(inputStream)) {
            Sheet sheet;
            if (StringUtils.isBlank(annotation.sheetName())) {
                sheet = workbook.getSheetAt(annotation.sheetAt());
            } else {
                sheet = workbook.getSheet(annotation.sheetName());
            }
            if (annotation.multipleValidateException()) {
                result = multipleExceptionGenerate(targetClass, sheet, headRow);
            } else {
                result = generate(targetClass, sheet, headRow);
            }
        } catch (IOException | NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new ExcelHandleException(e.getMessage());
        }
        return result;
    }

    private static <T> List<T> multipleExceptionGenerate(Class<T> targetClass, Sheet targetSheet, int headRow) throws NoSuchMethodException, IllegalAccessException, InstantiationException, InvocationTargetException {
        Map<String, ExcelColumnInfo> excelColumnInfoMap = getExcelColumnInfoMap(targetClass.getDeclaredFields());
        fullHead(targetSheet.getRow(headRow), excelColumnInfoMap);
        int qualified = 0;
        Iterator<Map.Entry<String, ExcelColumnInfo>> iterator = excelColumnInfoMap.entrySet().iterator();
        MultipleValidateException exception = new MultipleValidateException();
        while (iterator.hasNext()) {
            ExcelColumnInfo value = iterator.next().getValue();
            if (!value.isHasCell()) {
                iterator.remove();
                if (value.isRequire()) {
                    exception.add(new RequireException("[ " + String.join(" 或 ", value.getHeadNames())
                            + " ] 是必要的列"));
                }
            } else {
                ++qualified;
            }
        }
        if (qualified < 1) {
            log.warn("未找到相匹配的列");
            return Collections.emptyList();
        }
        final int lastRowNum = targetSheet.getPhysicalNumberOfRows();
        List<T> result = new LinkedList<>();
        LoaderAdapter<T> loaderAdapter = new LoaderAdapter<>(targetClass, qualified);
        int consecutiveBlankLines = 0;
        OUT_LOOP:
        for (int i = headRow + 1; i <= lastRowNum; i++) {
            if (consecutiveBlankLines >= Definition.MAX_CONSECUTIVE_BLANK_LINES) {
                break;
            }
            Collection<ExcelColumnInfo> values = excelColumnInfoMap.values();
            Row row = targetSheet.getRow(i);
            loaderAdapter.newObj();
            for (ExcelColumnInfo excelColumnInfo : values) {
                Cell cell;
                try {
                    cell = row.getCell(excelColumnInfo.getColumnIndex());
                } catch (NullPointerException ignored) {
                    consecutiveBlankLines++;
                    continue OUT_LOOP;
                }
                try {
                    if (loaderAdapter.loadObj(cell, excelColumnInfo)) {
                        consecutiveBlankLines++;
                        continue OUT_LOOP;
                    }
                } catch (ValidateException e) {
                    exception.add(e);
                }
            }
            result.add(loaderAdapter.getObj());
        }
        if (exception.hasException()) {
            exception.setFinalResult(result);
            exception.throwThis();
        }
        return result;
    }

    private static <T> List<T> generate(Class<T> targetClass, Sheet targetSheet, int headRow) throws NoSuchMethodException, IllegalAccessException, InstantiationException, InvocationTargetException {
        Map<String, ExcelColumnInfo> excelColumnInfoMap = getExcelColumnInfoMap(targetClass.getDeclaredFields());
        fullHead(targetSheet.getRow(headRow), excelColumnInfoMap);
        int qualified = checkExcelColumnInfoMap(excelColumnInfoMap);

        if (qualified < 1) {
            log.warn("未找到相匹配的列");
            return Collections.emptyList();
        }
        final int lastRowNum = targetSheet.getPhysicalNumberOfRows();
        List<T> result = new LinkedList<>();
        LoaderAdapter<T> loaderAdapter = new LoaderAdapter<>(targetClass, qualified);
        int consecutiveBlankLines = 0;
        OUT_LOOP:
        for (int i = headRow + 1; i <= lastRowNum; i++) {
            if (consecutiveBlankLines >= Definition.MAX_CONSECUTIVE_BLANK_LINES) {
                break;
            }
            Collection<ExcelColumnInfo> values = excelColumnInfoMap.values();
            Row row = targetSheet.getRow(i);
            loaderAdapter.newObj();
            for (ExcelColumnInfo excelColumnInfo : values) {
                Cell cell;
                try {
                    cell = row.getCell(excelColumnInfo.getColumnIndex());
                } catch (NullPointerException ignored) {
                    consecutiveBlankLines++;
                    continue OUT_LOOP;
                }
                if (loaderAdapter.loadObj(cell, excelColumnInfo)) {
                    consecutiveBlankLines++;
                    continue OUT_LOOP;
                }
            }
            result.add(loaderAdapter.getObj());
        }
        return result;
    }

    @SuppressWarnings("deprecation")
    private static void fullHead(Row head, Map<String, ExcelColumnInfo> excelColumnInfoMap) {
        Collection<ExcelColumnInfo> values = excelColumnInfoMap.values();
        for (Cell cell : head) {
            cell.setCellType(CellType.STRING);
            for (ExcelColumnInfo columnInfo : values) {
                if (columnInfo.isHasCell()) {
                    continue;
                }
                String originHeadName = cell.getStringCellValue();
                if (ArrayUtils.contains(columnInfo.getDeleteWhitespaceHeadNames(), StringUtils.deleteWhitespace(originHeadName))) {
                    columnInfo.setHasCell(true);
                    columnInfo.setColumnIndex(cell.getColumnIndex());
                    columnInfo.setExcelOriginHeadName(originHeadName);
                    break;
                }
            }
        }
    }

    private static int checkExcelColumnInfoMap(Map<String, ExcelColumnInfo> excelColumnInfoMap) throws RequireException {
        int counter = 0;
        Iterator<Map.Entry<String, ExcelColumnInfo>> iterator = excelColumnInfoMap.entrySet().iterator();
        while (iterator.hasNext()) {
            ExcelColumnInfo value = iterator.next().getValue();
            if (!value.isHasCell()) {
                iterator.remove();
                if (value.isRequire()) {
                    throw new RequireException("[ " + String.join(" 或 ", value.getHeadNames())
                            + " ] 是必要的列");
                }
            } else {
                ++counter;
            }
        }
        return counter;
    }

    private static Map<String, ExcelColumnInfo> getExcelColumnInfoMap(Field[] declaredFields) {
        Map<String, ExcelColumnInfo> excelColumnInfoMap = new HashMap<>(declaredFields.length);
        // 获得属性
        for (Field declaredField : declaredFields) {
            ExcelColumn annotation = declaredField.getAnnotation(ExcelColumn.class);
            if (Objects.nonNull(annotation)) {
                excelColumnInfoMap.put(declaredField.getName(), ExcelColumnInfo.Builder.build(annotation, declaredField));
            }
        }
        return excelColumnInfoMap;
    }
}
