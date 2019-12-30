package me.deycoesr.util.excel.loader.impl;

import org.springframework.lang.Nullable;
import me.deycoesr.util.excel.common.LoadNumber;
import me.deycoesr.util.excel.loader.Loader;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.4
 * @since Monday 02 Dec 2019 11:47
 */
public final class LoadFloat implements Loader<Float> {

    @Nullable
    @Override
    public final Float load(Cell cell, ExcelColumnInfo excelColumnInfo) {
        Number number = LoadNumber.loadNumber(cell, excelColumnInfo);
        return Objects.isNull(number) ? null : number.floatValue();
    }

}
