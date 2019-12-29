package me.deycoesr.util.excel.loader.impl;

import org.springframework.lang.Nullable;
import me.deycoesr.util.excel.core.Definition;
import me.deycoesr.util.excel.exception.LimitedValueException;
import me.deycoesr.util.excel.exception.LoadFiledException;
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
 * @since Monday 09 December 2019 17:39
 */
public final class LoadCharacter implements Loader<Character> {

    @SuppressWarnings("deprecation")
    @Nullable
    @Override
    public final Character load(Cell cell, ExcelColumnInfo excelColumnInfo) throws LoadFiledException {
        cell.setCellType(CellType.STRING);
        String cellValue = cell.getStringCellValue();
        if (StringUtils.isBlank(cellValue)) {
            if (excelColumnInfo.isBlank()) {
                return excelColumnInfo.isBlankToNull() ? null : Definition.BLANK_CHARACTER;
            } else {
                throw new NotBlankException(excelColumnInfo, cell, "不能为空");
            }
        } else {
            String val = StringUtils.deleteWhitespace(cellValue);
            if (val.length() > 1) {
                throw new LoadFiledException(excelColumnInfo, cell, "只能为一个字符");
            } else {
                if (excelColumnInfo.isHaveLimitedValues()) {
                    if (!ArrayUtils.contains(excelColumnInfo.getDeleteWhitespaceLimitedValues(), val)) {
                        throw new LimitedValueException(excelColumnInfo, cell, "只能为 " + String.join(" 或 ", excelColumnInfo.getLimitedValues()));
                    }
                }
                return val.charAt(0);
            }
        }
    }
}
