package me.deycoesr.util.excel.exception;

import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

/**
 * @author Deycoesr@gmail.com
 * @since Tuesday 11 February 2020 17:24
 */
public class NumberParseException extends ValidateException {

    private static final long serialVersionUID = -9158110707021460027L;


    public NumberParseException() {
        super("时间处理异常");
    }

    public NumberParseException(String msg) {
        super(msg);
    }

    public NumberParseException(ExcelColumnInfo excelColumnInfo, Cell cell, String value, String message) {
        super(excelColumnInfo, cell, value, message);
    }
}
