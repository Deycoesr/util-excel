package me.deycoesr.util.excel.loader.impl;

import me.deycoesr.util.excel.exception.DateParseException;
import me.deycoesr.util.excel.exception.ValidateException;
import me.deycoesr.util.excel.loader.Loader;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import me.deycoesr.util.excel.util.Utils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;

import javax.annotation.Nullable;
import java.util.Date;
import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @since Monday 02 Dec 2019 11:48
 */
public final class LoadDate implements Loader<Date> {

    @SuppressWarnings("deprecation")
    @Nullable
    @Override
    public final Date load(final ExcelColumnInfo excelColumnInfo, final Cell cell) {
        try {
            if (DateUtil.isCellDateFormatted(cell)) {
                Date dateCellValue = cell.getDateCellValue();
                if (Objects.nonNull(dateCellValue)) {
                    excelColumnInfo.duplicateDataCheck(excelColumnInfo, cell, dateCellValue.toString());
                }
                return dateCellValue;
            } else {
                return null;
            }
        } catch (IllegalStateException e) {
            if (excelColumnInfo.isNullable()) {
                return null;
            } else {
                cell.setCellType(CellType.STRING);
                throw new DateParseException(excelColumnInfo, cell, cell.getStringCellValue(), "时间格式错误");
            }
        }
    }
}
