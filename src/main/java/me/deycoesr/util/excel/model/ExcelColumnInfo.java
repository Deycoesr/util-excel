package me.deycoesr.util.excel.model;

import me.deycoesr.util.excel.annotation.Convert;
import me.deycoesr.util.excel.annotation.ExcelColumn;
import me.deycoesr.util.excel.core.Definition;
import me.deycoesr.util.excel.exception.NotSupportTypeException;
import me.deycoesr.util.excel.exception.ValidateException;
import me.deycoesr.util.excel.loader.Loader;
import me.deycoesr.util.excel.loader.LoaderMapper;
import me.deycoesr.util.excel.loader.impl.LoadCovert;
import me.deycoesr.util.excel.util.Utils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @since Monday 02 Dec 2019 11:28
 */
public final class ExcelColumnInfo {

    private static final Logger log = LoggerFactory.getLogger(ExcelColumnInfo.class);

    private boolean hasCell;

    private int columnIndex;

    /**
     * 属性的注解
     */
    private final ExcelColumn fieldAnnotation;

    /***
     * 头名字
     */
    private final String[] headNames;

    /**
     * 去掉空格的头名字
     */
    private final String[] deleteWhitespaceHeadNames;

    /**
     * 是否必须
     */
    private final boolean require;

    /**
     * 是否允许 null
     */
    private final boolean nullable;

    /**
     * 是否有限定值
     */
    private final boolean haveLimitedValues;

    /**
     * 多个限定值
     */
    private String[] limitedValues;

    private String[] deleteWhitespaceLimitedValues;

    /**
     * 是否限制数字
     */
    private final boolean limitedNumber;

    /**
     * 是否有最大限制
     */
    private final boolean limitMaxNumber;

    /**
     * 最大限制值
     */
    private Number maxNumber;

    /**
     * 是否有最小限制
     */
    private final boolean limitMinNumber;

    /**
     * 最小限制值
     */
    private Number minNumber;

    /**
     * 是否可重复
     */
    private boolean repeatable;

    private Map<String, PositionInfo> map;

    public static class PositionInfo {

        private String columnName;
        private int rowIndex;
        private String value;

        public PositionInfo() {
        }

        public PositionInfo(String columnName, int rowIndex, String value) {
            this.columnName = columnName;
            this.rowIndex = rowIndex;
            this.value = value;
        }

        public String getColumnName() {
            return columnName;
        }

        public PositionInfo setColumnName(String columnName) {
            this.columnName = columnName;
            return this;
        }

        public int getRowIndex() {
            return rowIndex;
        }

        public PositionInfo setRowIndex(int rowIndex) {
            this.rowIndex = rowIndex;
            return this;
        }

        public String getValue() {
            return value;
        }

        public PositionInfo setValue(String value) {
            this.value = value;
            return this;
        }
    }

    public void duplicateDataCheck(ExcelColumnInfo excelColumnInfo, Cell cell, String value) {
        if (!excelColumnInfo.isRepeatable()) {
            ExcelColumnInfo.PositionInfo oldPut = excelColumnInfo.getMap().put(value, new ExcelColumnInfo.PositionInfo(excelColumnInfo.getExcelOriginHeadName(), cell.getRowIndex(), value));
            if (Objects.nonNull(oldPut)) {
                excelColumnInfo.getMap().put(oldPut.getValue(), oldPut);
                throw new ValidateException(excelColumnInfo, cell, value, "与 " + Utils.getExceptionMessagePrefix(oldPut.getColumnName(), oldPut.getRowIndex(), oldPut.getValue()).append("重复"));
            }
        }
    }

    /**
     * excel 原始头名字
     */
    private String excelOriginHeadName;

    /**
     * 对应的加载器
     */
    private final Loader<?> loader;

    /**
     * 当前属性
     */
    private final Class<?> type;

    /**
     * set 方法名
     */
    private final String methodName;

    public ExcelColumnInfo(ExcelColumn annotation, Field field, int lastRowNum) {
        this.fieldAnnotation = annotation;
        this.nullable = annotation.nullable();
        this.require = annotation.require();
        this.limitedNumber = annotation.limitedNumber();
        this.headNames = annotation.value();
        this.methodName = "set" + Utils.toFirstUpperCase(field.getName());

        if (!(this.repeatable = annotation.repeatable())) {
            map = new HashMap<>(lastRowNum + Definition.MAX_CONSECUTIVE_BLANK_LINES);
        }

        Class<?> type = field.getType();
        Loader<?> loader = LoaderMapper.get(type);
        if (Objects.isNull(loader)) {
            Convert convert = field.getAnnotation(Convert.class);
            if (Objects.isNull(convert)) {
                throw new NotSupportTypeException(String.format("不支持该类型: %s", type.getName()));
            } else {
                loader = new LoadCovert(convert.value());
            }
        }

        this.type = type;
        this.loader = loader;
        this.deleteWhitespaceHeadNames = Utils.deleteWhitespace(annotation.value());

        if (this.limitMaxNumber = !Double.isNaN(annotation.maxNumber())) {
            this.maxNumber = annotation.maxNumber();
        }

        if (this.limitMinNumber = !Double.isNaN(annotation.minNumber())) {
            this.minNumber = annotation.minNumber();
        }

        if (this.limitMaxNumber && this.limitMinNumber) {
            if (this.maxNumber.doubleValue() < this.minNumber.doubleValue()) {
                Number tempMaxNumber = this.maxNumber;
                this.maxNumber = this.minNumber;
                this.minNumber = tempMaxNumber;
                log.warn("最大值小于最小值: 最大值为[ {} ] 最小值为[ {} ]", this.maxNumber, this.minNumber);
            }
        }

        if (this.haveLimitedValues = ArrayUtils.isNotEmpty(annotation.limitedValues())) {
            String[] limitedValues = annotation.limitedValues();
            this.limitedValues = limitedValues;
            this.deleteWhitespaceLimitedValues = Utils.deleteWhitespace(limitedValues);
        }
    }

    public boolean isHasCell() {
        return hasCell;
    }

    public ExcelColumnInfo setHasCell(boolean hasCell) {
        this.hasCell = hasCell;
        return this;
    }

    public int getColumnIndex() {
        return columnIndex;
    }

    public ExcelColumnInfo setColumnIndex(int columnIndex) {
        this.columnIndex = columnIndex;
        return this;
    }

    public ExcelColumn getFieldAnnotation() {
        return fieldAnnotation;
    }

    public String[] getHeadNames() {
        return headNames;
    }

    public String[] getDeleteWhitespaceHeadNames() {
        return deleteWhitespaceHeadNames;
    }

    public boolean isRequire() {
        return require;
    }

    public boolean isNullable() {
        return nullable;
    }

    public boolean isHaveLimitedValues() {
        return haveLimitedValues;
    }

    public String[] getLimitedValues() {
        return limitedValues;
    }

    public ExcelColumnInfo setLimitedValues(String[] limitedValues) {
        this.limitedValues = limitedValues;
        return this;
    }

    public String[] getDeleteWhitespaceLimitedValues() {
        return deleteWhitespaceLimitedValues;
    }

    public ExcelColumnInfo setDeleteWhitespaceLimitedValues(String[] deleteWhitespaceLimitedValues) {
        this.deleteWhitespaceLimitedValues = deleteWhitespaceLimitedValues;
        return this;
    }

    public boolean isLimitedNumber() {
        return limitedNumber;
    }

    public boolean isLimitMaxNumber() {
        return limitMaxNumber;
    }

    public Number getMaxNumber() {
        return maxNumber;
    }

    public ExcelColumnInfo setMaxNumber(Number maxNumber) {
        this.maxNumber = maxNumber;
        return this;
    }

    public boolean isLimitMinNumber() {
        return limitMinNumber;
    }

    public Number getMinNumber() {
        return minNumber;
    }

    public ExcelColumnInfo setMinNumber(Number minNumber) {
        this.minNumber = minNumber;
        return this;
    }

    public boolean isRepeatable() {
        return repeatable;
    }

    public ExcelColumnInfo setRepeatable(boolean repeatable) {
        this.repeatable = repeatable;
        return this;
    }

    public Map<String, PositionInfo> getMap() {
        return map;
    }

    public ExcelColumnInfo setMap(Map<String, PositionInfo> map) {
        this.map = map;
        return this;
    }

    public String getExcelOriginHeadName() {
        return excelOriginHeadName;
    }

    public ExcelColumnInfo setExcelOriginHeadName(String excelOriginHeadName) {
        this.excelOriginHeadName = excelOriginHeadName;
        return this;
    }

    public Loader<?> getLoader() {
        return loader;
    }

    public Class<?> getType() {
        return type;
    }

    public String getMethodName() {
        return methodName;
    }

}