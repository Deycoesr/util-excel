package me.deycoesr.util.excel.model;

import lombok.Data;
import lombok.NonNull;
import lombok.experimental.Accessors;
import lombok.extern.slf4j.Slf4j;
import me.deycoesr.util.excel.annotation.Convert;
import me.deycoesr.util.excel.annotation.ExcelColumn;
import me.deycoesr.util.excel.exception.NotSupportTypeException;
import me.deycoesr.util.excel.loader.Loader;
import me.deycoesr.util.excel.loader.LoaderMapper;
import me.deycoesr.util.excel.loader.impl.LoadCovert;
import me.deycoesr.util.excel.util.Utils;
import org.apache.commons.lang3.ArrayUtils;

import java.lang.reflect.Field;
import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Monday 02 Dec 2019 11:28
 */
@Data
@Accessors(chain = true)
@Slf4j
public final class ExcelColumnInfo {

    private ExcelColumnInfo() {
    }

    private boolean hasCell;

    private int columnIndex;

    /**
     * 属性的注解
     */
    private ExcelColumn fieldAnnotation;

    /***
     * 头名字
     */
    private String[] headNames;

    /**
     * 去掉空格的头名字
     */
    private String[] deleteWhitespaceHeadNames;

    /**
     * 是否必须
     */
    private boolean require;

    /**
     * 是否允许空格
     */
    private boolean blank;

    /**
     * 是否有限定值
     */
    private boolean haveLimitedValues;

    /**
     * 多个限定值
     */
    private String[] limitedValues;

    private String[] deleteWhitespaceLimitedValues;

    /**
     * 是否限制数字
     */
    private boolean limitedNumber;

    /**
     * 是否有最大限制
     */
    private boolean limitMaxNumber;

    /**
     * 最大限制值
     */
    private Number maxNumber;

    /**
     * 是否有最小限制
     */
    private boolean limitMinNumber;

    /**
     * 最小限制值
     */
    private Number minNumber;

    /**
     * 是否可重复
     */
    private boolean repeatable;

    /**
     * excel 原始头名字
     */
    private String excelOriginHeadName;

    private Loader<?> loader;

    private Class<?> type;

    private String methodName;

    public static class Builder {

        public static ExcelColumnInfo build() {
            return new ExcelColumnInfo();
        }

        public static ExcelColumnInfo build(@NonNull ExcelColumn annotation, @NonNull Field field) {
            final ExcelColumnInfo result = new ExcelColumnInfo()
                    .setFieldAnnotation(annotation)
                    .setBlank(annotation.blank())
                    .setRequire(annotation.require())
                    .setLimitedNumber(annotation.limitedNumber())
                    .setHeadNames(annotation.value());

            result.setMethodName("set" + Utils.toFirstUpperCase(field.getName()));

            {
                Class<?> type = field.getType();
                result.setType(type);
                Loader<?> loader = LoaderMapper.get(type);
                if (Objects.isNull(loader)) {
                    Convert convert = field.getAnnotation(Convert.class);
                    if (Objects.isNull(convert)) {
                        throw new NotSupportTypeException(String.format("不支持该类型: %s", type.getName()));
                    } else {
                        loader = new LoadCovert(convert.value());
                    }
                }
                result.setLoader(loader);
            }

            result.setDeleteWhitespaceHeadNames(Utils.deleteWhitespace(annotation.value()));

            if (Double.isNaN(annotation.maxNumber())) {
                result.setLimitMaxNumber(false);
            } else {
                result.setLimitMaxNumber(true);
                result.setMaxNumber(annotation.maxNumber());
            }

            if (Double.isNaN(annotation.minNumber())) {
                result.setLimitMinNumber(false);
            } else {
                result.setLimitMinNumber(true);
                result.setMinNumber(annotation.minNumber());
            }

            if (result.isLimitMaxNumber() && result.isLimitMinNumber()) {
                if (result.getMaxNumber().doubleValue() < result.getMinNumber().doubleValue()) {
                    Number tempMaxNumber = result.getMaxNumber();
                    result.setMaxNumber(result.getMinNumber());
                    result.setMinNumber(tempMaxNumber);
                    log.warn("最大值小于最小值: 最大值为[ {} ] 最小值为[ {} ]", result.getMaxNumber(), result.getMinNumber());
                }
            }

            if (ArrayUtils.isEmpty(annotation.limitedValues())) {
                result.setHaveLimitedValues(false);
            } else {
                result.setHaveLimitedValues(true);
                String[] limitedValues = annotation.limitedValues();
                result.setLimitedValues(limitedValues);
                result.setDeleteWhitespaceLimitedValues(Utils.deleteWhitespace(limitedValues));
            }
            return result;
        }
    }
}