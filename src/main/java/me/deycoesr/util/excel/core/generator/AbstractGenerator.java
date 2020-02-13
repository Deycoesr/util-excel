package me.deycoesr.util.excel.core.generator;

import lombok.extern.slf4j.Slf4j;
import me.deycoesr.util.excel.annotation.ExcelColumn;
import me.deycoesr.util.excel.core.Definition;
import me.deycoesr.util.excel.core.Generator;
import me.deycoesr.util.excel.core.LoaderAdapter;
import me.deycoesr.util.excel.exception.MultipleValidateException;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;

import java.lang.reflect.Field;
import java.util.*;

/**
 * @author Deycoesr@gmail.com
 * @since Monday 10 February 2020 21:47
 */
@Slf4j
public abstract class AbstractGenerator<T> implements Generator<T> {

    protected final MultipleValidateException exception;

    private final boolean multipleValidate;

    public AbstractGenerator(boolean multipleValidate) {
        if (multipleValidate) {
            this.multipleValidate = true;
            exception = new MultipleValidateException();
        } else {
            this.multipleValidate = false;
            this.exception = null;
        }
    }

    /**
     * 检测到缺失一列调用的事件
     *
     * @param info {@link ExcelColumnInfo}
     */
    abstract void requireExceptionEvent(ExcelColumnInfo info);

    /**
     * 遍历 excel 行处理的时间
     *
     * @param excelColumnInfos {@link ExcelColumnInfo}
     * @param loaderAdapter    {@link LoaderAdapter} 装载器的适配器
     * @param row              当前行对象
     */
    abstract void eachRowEvent(Collection<ExcelColumnInfo> excelColumnInfos,
                               LoaderAdapter<T> loaderAdapter,
                               Row row);

    /**
     * 只有在 {@link #multipleValidate} 等于 {@code true} 并且 {@link #exception} 不等于 {@code null} 并且
     * {@link MultipleValidateException#hasException} 为 {@code true} 时才会触发该事件
     *
     * @param finalResult 最终结果
     */
    abstract void hasExceptionEvent(List<T> finalResult);

    @SuppressWarnings("deprecation")
    private void fullHead(Row head, Map<String, ExcelColumnInfo> excelColumnInfoMap) {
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

    private Map<String, ExcelColumnInfo> getExcelColumnInfoMap(Field[] declaredFields, int lastRowNum) {
        Map<String, ExcelColumnInfo> excelColumnInfoMap = new HashMap<>(declaredFields.length);
        // 获得属性
        for (Field declaredField : declaredFields) {
            ExcelColumn annotation = declaredField.getAnnotation(ExcelColumn.class);
            if (Objects.nonNull(annotation)) {
                excelColumnInfoMap.put(declaredField.getName(), new ExcelColumnInfo(annotation, declaredField, lastRowNum));
            }
        }
        return excelColumnInfoMap;
    }

    @Override
    public final List<T> generate(Class<T> targetClass, Sheet targetSheet, int headRow) {
        final int lastRowNum = targetSheet.getPhysicalNumberOfRows();
        Map<String, ExcelColumnInfo> excelColumnInfoMap = getExcelColumnInfoMap(targetClass.getDeclaredFields(), lastRowNum);
        fullHead(targetSheet.getRow(headRow), excelColumnInfoMap);
        int qualified = 0;
        Iterator<Map.Entry<String, ExcelColumnInfo>> iterator = excelColumnInfoMap.entrySet().iterator();
        while (iterator.hasNext()) {
            ExcelColumnInfo value = iterator.next().getValue();
            if (!value.isHasCell()) {
                iterator.remove();
                if (value.isRequire()) {
                    requireExceptionEvent(value);
                }
            } else {
                ++qualified;
            }
        }
        if (qualified < 1) {
            log.warn("未找到相匹配的列");
            return Collections.emptyList();
        }
        List<T> result = new LinkedList<>();
        LoaderAdapter<T> loaderAdapter = new LoaderAdapter<>(targetClass, qualified);
        Collection<ExcelColumnInfo> excelColumnInfos = excelColumnInfoMap.values();
        int consecutiveBlankLines = 0;
        for (int i = headRow + 1; i <= lastRowNum; i++) {
            if (consecutiveBlankLines >= Definition.MAX_CONSECUTIVE_BLANK_LINES) {
                break;
            }
            Row row = targetSheet.getRow(i);
            if (Objects.isNull(row)) {
                consecutiveBlankLines++;
                continue;
            }
            loaderAdapter.newObj();

            eachRowEvent(excelColumnInfos, loaderAdapter, row);

            if (loaderAdapter.isInitialObj()) {
                consecutiveBlankLines++;
            } else {
                result.add(loaderAdapter.getObj());
            }
        }
        if (multipleValidate) {
            hasExceptionEvent(result);
        }

        return result;
    }

}
