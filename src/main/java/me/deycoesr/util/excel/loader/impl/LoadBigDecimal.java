package me.deycoesr.util.excel.loader.impl;

import me.deycoesr.util.excel.common.LoadNumber;
import me.deycoesr.util.excel.exception.LoadFiledException;
import me.deycoesr.util.excel.loader.Loader;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.springframework.lang.Nullable;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.4
 * @since Monday 09 December 2019 17:51
 */
public final class LoadBigDecimal implements Loader<BigDecimal> {

    @Nullable
    @Override
    public final BigDecimal load(Cell cell, ExcelColumnInfo excelColumnInfo) throws LoadFiledException {
        Number number = LoadNumber.loadNumber(cell, excelColumnInfo);
        return Objects.isNull(number) ? null : NumberUtils.toScaledBigDecimal(number.toString());
    }

}
