package me.deycoesr.util.excel.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.extern.slf4j.Slf4j;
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

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @since Monday 02 Dec 2019 11:28
 */
@Data
@Accessors(chain = true)
@Slf4j
public final class ExcelColumnInfo {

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

    @Data
    @Accessors(chain = true)
    @AllArgsConstructor
    @NoArgsConstructor
    public static class PositionInfo {
        private String columnName;
        private int rowIndex;
        private String value;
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

//    @Deprecated
//    public static class Builder {

//        @Deprecated
//        public static ExcelColumnInfo build(ExcelColumn annotation, @NonNull Field field) {
//            final ExcelColumnInfo result = new ExcelColumnInfo()
//                    .setFieldAnnotation(annotation)
//                    .setNullable(annotation.nullable())
//                    .setRequire(annotation.require())
//                    .setLimitedNumber(annotation.limitedNumber())
//                    .setHeadNames(annotation.value());
//
//            result.setMethodName("set" + Utils.toFirstUpperCase(field.getName()));
//
//            {
//                Class<?> type = field.getType();
//                result.setType(type);
//                Loader<?> loader = LoaderMapper.get(type);
//                if (Objects.isNull(loader)) {
//                    Convert convert = field.getAnnotation(Convert.class);
//                    if (Objects.isNull(convert)) {
//                        throw new NotSupportTypeException(String.format("不支持该类型: %s", type.getName()));
//                    } else {
//                        loader = new LoadCovert(convert.value());
//                    }
//                }
//                result.setLoader(loader);
//            }
//
//            result.setDeleteWhitespaceHeadNames(Utils.deleteWhitespace(annotation.value()));
//
//            if (result.setLimitMaxNumber(!Double.isNaN(annotation.maxNumber())).isLimitMaxNumber()) {
//                result.setMaxNumber(annotation.maxNumber());
//            }
//
//            if (result.setLimitMinNumber(!Double.isNaN(annotation.minNumber())).isLimitMinNumber()) {
//                result.setMinNumber(annotation.minNumber());
//            }
//
//            if (result.isLimitMaxNumber() && result.isLimitMinNumber()) {
//                if (result.getMaxNumber().doubleValue() < result.getMinNumber().doubleValue()) {
//                    Number tempMaxNumber = result.getMaxNumber();
//                    result.setMaxNumber(result.getMinNumber());
//                    result.setMinNumber(tempMaxNumber);
//                    log.warn("最大值小于最小值: 最大值为[ {} ] 最小值为[ {} ]", result.getMaxNumber(), result.getMinNumber());
//                }
//            }
//
//            if (result.setHaveLimitedValues(ArrayUtils.isNotEmpty(annotation.limitedValues())).isHaveLimitedValues()) {
//                String[] limitedValues = annotation.limitedValues();
//                result.setLimitedValues(limitedValues);
//                result.setDeleteWhitespaceLimitedValues(Utils.deleteWhitespace(limitedValues));
//            }
//
//            return result;
//        }
//    }
}