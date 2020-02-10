package me.deycoesr.util.excel.core.generator;

import me.deycoesr.util.excel.core.LoaderAdapter;
import me.deycoesr.util.excel.exception.RequireException;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;

import java.util.Collection;
import java.util.List;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.1
 * @since Monday 10 February 2020 21:51
 */
public class StandardGenerator<T> extends AbstractGenerator<T> {

    public StandardGenerator() {
        super(false);
    }

    @Override
    void requireExceptionEvent(ExcelColumnInfo info) {
        throw new RequireException("[ " + String.join(" 或 ", info.getHeadNames())
                + " ] 是必要的列");
    }

    @Override
    void eachRowEvent(Collection<ExcelColumnInfo> excelColumnInfos, LoaderAdapter<T> loaderAdapter, Row row) {
        for (ExcelColumnInfo excelColumnInfo : excelColumnInfos) {
            Cell cell = row.getCell(excelColumnInfo.getColumnIndex());
            loaderAdapter.loadObj(cell, excelColumnInfo);
        }
    }

    @Override
    void hasExceptionEvent(List<T> finalResult) {
    }
}
