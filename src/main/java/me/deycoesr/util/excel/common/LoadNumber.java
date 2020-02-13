package me.deycoesr.util.excel.common;

import me.deycoesr.util.excel.core.Definition;
import me.deycoesr.util.excel.exception.ExceededMaximumException;
import me.deycoesr.util.excel.exception.ExceededMinimumException;
import me.deycoesr.util.excel.exception.NumberParseException;
import me.deycoesr.util.excel.loader.impl.LoadString;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.poi.ss.usermodel.Cell;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @since Monday 02 Dec 2019 11:42
 */
public final class LoadNumber {

    /**
     * @param <R> {@link #apply(Number)} 的返回值类型
     * @author Deycoesr@gmail.com
     * @since Monday 10 February 2020 18:56
     */
    @FunctionalInterface
    public interface NumberFunction<R> {
        /**
         * 详情见 {@link java.util.function.IntFunction#apply(int)}
         *
         * @param number 不能为 {@code null}
         * @return 可能返回 {@code null}
         */
        @Nullable
        R apply(@Nonnull Number number);
    }

    @Nullable
    public static <R> R loadNumber(final ExcelColumnInfo excelColumnInfo, final Cell cell, final NumberFunction<R> function) {
        String load = LoadString.INSTANCE.load(excelColumnInfo, cell);
        if (Objects.isNull(load)) {
            return null;
        }

        load = StringUtils.deleteWhitespace(load);

        if (NumberUtils.isCreatable(load)) {
            @Nonnull Number resultNumber = NumberUtils.createNumber(load);
            if (excelColumnInfo.isLimitMaxNumber()) {
                if (resultNumber.doubleValue() > excelColumnInfo.getMaxNumber().doubleValue()) {
                    if (excelColumnInfo.isLimitedNumber()) {
                        resultNumber = excelColumnInfo.getMaxNumber();
                    } else {
                        throw new ExceededMaximumException(excelColumnInfo, cell, load, "最大值为: " + excelColumnInfo.getMaxNumber());
                    }
                }
            }

            if (excelColumnInfo.isLimitMinNumber()) {
                if (resultNumber.doubleValue() < excelColumnInfo.getMinNumber().doubleValue()) {
                    if (excelColumnInfo.isLimitedNumber()) {
                        resultNumber = excelColumnInfo.getMinNumber();
                    } else {
                        throw new ExceededMinimumException(excelColumnInfo, cell, load, "最小值为: " + excelColumnInfo.getMinNumber());
                    }
                }
            }
            return function.apply(resultNumber);
        } else {
            if (excelColumnInfo.isNullable()) {
                return null;
            } else {
                throw new NumberParseException(excelColumnInfo, cell, load, String.format("[ %s ] 无法转换为数字", load));
            }
        }
    }
}
