package me.deycoesr.util.excel.loader.impl;

import me.deycoesr.util.excel.exception.NotBlankException;
import me.deycoesr.util.excel.loader.Loader;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.springframework.lang.Nullable;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Monday 02 Dec 2019 11:48
 */
public final class LoadBoolean implements Loader<Boolean> {

    @SuppressWarnings("deprecation")
    @Nullable
    @Override
    public final Boolean load(Cell cell, ExcelColumnInfo excelColumnInfo) {
        cell.setCellType(CellType.STRING);
        String cellValue = cell.getStringCellValue();
        if (StringUtils.isNotBlank(cellValue)) {
            return BooleanUtils.toBoolean(cellValue);
        } else {
            if (excelColumnInfo.isBlank()) {
                return null;
            } else {
                throw new NotBlankException(excelColumnInfo, cell, "不允许为空格");
            }
        }
    }
}