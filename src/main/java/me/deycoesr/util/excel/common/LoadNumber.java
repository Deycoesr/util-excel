package me.deycoesr.util.excel.common;

import me.deycoesr.util.excel.exception.ExceededMaximumException;
import me.deycoesr.util.excel.exception.ExceededMinimumException;
import me.deycoesr.util.excel.exception.NotBlankException;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;

import java.util.Optional;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Monday 02 Dec 2019 11:42
 */
public final class LoadNumber {

    @SuppressWarnings("deprecation")
    public static Optional<Number> loadNumber(Cell cell, ExcelColumnInfo excelColumnInfo) {
        cell.setCellType(CellType.STRING);
        String cellValue = cell.getStringCellValue();
        if (StringUtils.isBlank(cellValue)) {
            if (excelColumnInfo.isBlank()) {
                return Optional.empty();
            } else {
                throw new NotBlankException(excelColumnInfo, cell, "不能为空格");
            }
        }

        cellValue = StringUtils.deleteWhitespace(cellValue);
        Number resultNumber = null;

        if (NumberUtils.isCreatable(cellValue)) {
            resultNumber = NumberUtils.createNumber(cellValue);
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
        }
        return Optional.ofNullable(resultNumber);
    }
}
