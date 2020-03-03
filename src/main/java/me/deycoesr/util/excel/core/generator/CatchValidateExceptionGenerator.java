package me.deycoesr.util.excel.core.generator;

import me.deycoesr.util.excel.core.LoaderAdapter;
import me.deycoesr.util.excel.exception.MultipleValidateException;
import me.deycoesr.util.excel.exception.RequireException;
import me.deycoesr.util.excel.exception.ValidateException;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;

import java.util.Collection;
import java.util.List;

/**
 * @author Deycoesr@gmail.com
 * @since Monday 10 February 2020 21:49
 */
@SuppressWarnings("all")
public class CatchValidateExceptionGenerator<T> extends AbstractGenerator<T> {

    private final ThreadLocal<MultipleValidateException> exception = new ThreadLocal<>();

    @Override
    void startEvent() {
        exception.set(new MultipleValidateException());
    }

    @Override
    void requireExceptionEvent(ExcelColumnInfo info) {
        exception.get().add(new RequireException("[ " + String.join(" 或 ", info.getHeadNames())
                + " ] 是必要的列"));
    }

    @Override
    void eachRowEvent(Collection<ExcelColumnInfo> excelColumnInfos, LoaderAdapter<T> loaderAdapter, Row row) {
        for (ExcelColumnInfo excelColumnInfo : excelColumnInfos) {
            Cell cell = row.getCell(excelColumnInfo.getColumnIndex());
            try {
                loaderAdapter.loadObj(cell, excelColumnInfo);
            } catch (ValidateException e) {
                exception.get().add(e);
            }
        }
    }

    @Override
    void finishEvent(List<T> result) {
        MultipleValidateException multipleValidateException = exception.get();
        if (multipleValidateException.hasException()) {
            try {
                multipleValidateException.setFinalResult(result);
                multipleValidateException.throwThis();
            } finally {
                exception.remove();
            }
        }
    }
}
