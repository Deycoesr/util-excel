package me.deycoesr.util.excel.common;

import com.sun.istack.internal.NotNull;
import com.sun.istack.internal.Nullable;
import me.deycoesr.util.excel.exception.ExceededMaximumException;
import me.deycoesr.util.excel.exception.ExceededMinimumException;
import me.deycoesr.util.excel.exception.NotBlankException;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;

import java.util.function.Function;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.5
 * @since Monday 02 Dec 2019 11:42
 */
public final class LoadNumber {

    /**
     * @param <R> {@link #apply(Number)} 的返回值类型
     * @author Deycoesr@gmail.com
     * @version 0.0.1
     * @since Monday 10 February 2020 18:56
     */
    @FunctionalInterface
    public interface NumberFunction<R> {
        /**
         * 详情见 {@link Function#apply(R)}
         *
         * @param number 不能为 {@code null}
         * @return 可能返回 {@code null}
         */
        @Nullable
        R apply(@NotNull Number number);
    }

    @Nullable
    @SuppressWarnings("deprecation")
    public static <R> R loadNumber(Cell cell, ExcelColumnInfo excelColumnInfo, NumberFunction<R> function) {
        cell.setCellType(CellType.STRING);
        String cellValue = cell.getStringCellValue();
        if (StringUtils.isBlank(cellValue)) {
            if (excelColumnInfo.isBlank()) {
                return null;
            } else {
                throw new NotBlankException(excelColumnInfo, cell, "不能为空格");
            }
        }

        cellValue = StringUtils.deleteWhitespace(cellValue);

        if (NumberUtils.isCreatable(cellValue)) {
            @NotNull Number resultNumber = NumberUtils.createNumber(cellValue);
            if (excelColumnInfo.isLimitMaxNumber()) {
                if (resultNumber.doubleValue() > excelColumnInfo.getMaxNumber().doubleValue()) {
                    if (excelColumnInfo.isLimitedNumber()) {
                        resultNumber = excelColumnInfo.getMaxNumber();
                    } else {
                        throw new ExceededMaximumException(excelColumnInfo, cell, "最大值为: " + excelColumnInfo.getMaxNumber());
                    }
                }
            }

            if (excelColumnInfo.isLimitMinNumber()) {
                if (resultNumber.doubleValue() < excelColumnInfo.getMinNumber().doubleValue()) {
                    if (excelColumnInfo.isLimitedNumber()) {
                        resultNumber = excelColumnInfo.getMinNumber();
                    } else {
                        throw new ExceededMinimumException(excelColumnInfo, cell, "最小值为: " + excelColumnInfo.getMinNumber());
                    }
                }
            }
            return function.apply(resultNumber);
        } else {
            return null;
        }
    }
}
