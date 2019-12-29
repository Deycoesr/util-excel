package me.deycoesr.util.excel.exception;

import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.2
 * @since Thursday 28 Nov 2019 09:30
 */
public class LoadFiledException extends ValidateException {
    public LoadFiledException() {
        super("装载数据异常");
    }

    public LoadFiledException(String msg) {
        super(msg);
    }

    public LoadFiledException(ExcelColumnInfo excelColumnInfo, Cell cell, String message) {
        super(excelColumnInfo, cell, message);
    }

}
