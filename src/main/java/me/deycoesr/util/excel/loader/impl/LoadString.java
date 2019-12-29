package me.deycoesr.util.excel.loader.impl;

import org.springframework.lang.Nullable;
import me.deycoesr.util.excel.core.Definition;
import me.deycoesr.util.excel.exception.LimitedValueException;
import me.deycoesr.util.excel.exception.NotBlankException;
import me.deycoesr.util.excel.loader.Loader;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Monday 02 Dec 2019 11:37
 */
public final class LoadString implements Loader<String> {

    @SuppressWarnings("deprecation")
    @Nullable
    @Override
    public final String load(Cell cell, ExcelColumnInfo excelColumnInfo) {
        cell.setCellType(CellType.STRING);
        String cellValue = cell.getStringCellValue();
        if (StringUtils.isBlank(cellValue)) {
            if (excelColumnInfo.isBlank()) {
                return excelColumnInfo.isBlankToNull() ? null : Definition.BLANK_STRING;
            } else {
                throw new NotBlankException(excelColumnInfo, cell, "不能为空");
            }
        } else {
            if (excelColumnInfo.isHaveLimitedValues()) {
                if (!ArrayUtils.contains(excelColumnInfo.getDeleteWhitespaceLimitedValues(), StringUtils.deleteWhitespace(cellValue))) {
                    throw new LimitedValueException(excelColumnInfo, cell, "只能为 " + String.join(" 或 ", excelColumnInfo.getLimitedValues()));
                }
            }
            return cellValue.trim();
        }
    }

}
