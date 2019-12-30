package me.deycoesr.util.excel.loader.impl;

import me.deycoesr.util.excel.common.LoadNumber;
import me.deycoesr.util.excel.exception.LoadFiledException;
import me.deycoesr.util.excel.loader.Loader;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;
import org.springframework.lang.Nullable;

import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.1
 * @since Monday 30 December 2019 21:43
 */
public class LoadLong implements Loader<Long> {

    @Nullable
    @Override
    public Long load(Cell cell, ExcelColumnInfo excelColumnInfo) throws LoadFiledException {
        Number number = LoadNumber.loadNumber(cell, excelColumnInfo);
        return Objects.isNull(number) ? null : number.longValue();
    }

}
