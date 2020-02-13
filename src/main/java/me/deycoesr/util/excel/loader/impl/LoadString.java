package me.deycoesr.util.excel.loader.impl;

import me.deycoesr.util.excel.exception.LimitedValueException;
import me.deycoesr.util.excel.exception.NonNullException;
import me.deycoesr.util.excel.exception.ValidateException;
import me.deycoesr.util.excel.loader.Loader;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import me.deycoesr.util.excel.util.Utils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;

import javax.annotation.Nullable;
import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @since Monday 02 Dec 2019 11:37
 */
public final class LoadString implements Loader<String> {

    public static final LoadString INSTANCE = new LoadString();

    private LoadString() {
    }

    @SuppressWarnings("deprecation")
    @Nullable
    @Override
    public final String load(final ExcelColumnInfo excelColumnInfo, final Cell cell) {
        cell.setCellType(CellType.STRING);
        String cellValue = cell.getStringCellValue();
        if (StringUtils.isBlank(cellValue)) {
            if (excelColumnInfo.isNullable()) {
                return null;
            } else {
                throw new NonNullException(excelColumnInfo, cell, cellValue, "不能为空");
            }
        } else {
            if (excelColumnInfo.isHaveLimitedValues()) {
                if (!ArrayUtils.contains(excelColumnInfo.getDeleteWhitespaceLimitedValues(), StringUtils.deleteWhitespace(cellValue))) {
                    throw new LimitedValueException(excelColumnInfo, cell, cellValue, "只能为 " + String.join(" 或 ", excelColumnInfo.getLimitedValues()));
                }
            }
            cellValue = cellValue.trim();
            excelColumnInfo.duplicateDataCheck(excelColumnInfo, cell, cellValue);
            return cellValue;
        }
    }

}
