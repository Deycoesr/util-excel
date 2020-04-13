package me.deycoesr.util.excel.core.generator;

import lombok.extern.slf4j.Slf4j;
import me.deycoesr.util.excel.annotation.ExcelColumn;
import me.deycoesr.util.excel.core.Definition;
import me.deycoesr.util.excel.core.Generator;
import me.deycoesr.util.excel.core.LoaderAdapter;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.util.*;

/**
 * @author Deycoesr@gmail.com
 * @since Monday 10 February 2020 21:47
 */
public abstract class AbstractGenerator<T> implements Generator<T> {

    private static final Logger log = LoggerFactory.getLogger(AbstractGenerator.class);

    /**
     * 开始事件
     */
    abstract void startEvent();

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
     * 完成事件
     *
     * @param result 最终返回的结果
     */
    abstract void finishEvent(List<T> result);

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

        startEvent();

        int lastRowNum = targetSheet.getPhysicalNumberOfRows();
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
        LoaderAdapter<T> loaderAdapter = new LoaderAdapter<>(targetClass);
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

        finishEvent(result);

        return result;
    }

}
