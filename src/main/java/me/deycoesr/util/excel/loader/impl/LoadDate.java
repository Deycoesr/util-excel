package me.deycoesr.util.excel.loader.impl;

import org.apache.poi.ss.usermodel.DateUtil;
import org.springframework.lang.Nullable;
import me.deycoesr.util.excel.exception.DateParseException;
import me.deycoesr.util.excel.loader.Loader;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.ss.usermodel.Cell;

import java.util.Date;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Monday 02 Dec 2019 11:48
 */
public final class LoadDate implements Loader<Date> {

    @Nullable
    @Override
    public final Date load(Cell cell, ExcelColumnInfo excelColumnInfo) {
        try {
            if (DateUtil.isCellDateFormatted(cell)) {
                return cell.getDateCellValue();
            } else {
                return null;
            }
        } catch (IllegalStateException e) {
            if (excelColumnInfo.isBlank()) {
                return null;
            } else {
                throw new DateParseException(excelColumnInfo, cell, "时间格式错误");
            }
        }
    }
}
