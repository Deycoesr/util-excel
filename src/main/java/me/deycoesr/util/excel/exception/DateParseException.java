package me.deycoesr.util.excel.exception;

import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

import java.text.ParseException;

/**
 * @author Deycoesr@gmail.com
 * @since Wednesday 27 Nov 2019 22:54
 */
public class DateParseException extends ValidateException {

    private static final long serialVersionUID = 2108509190032836878L;

    public DateParseException() {
        super("时间处理异常");
    }

    public DateParseException(String msg, ParseException e) {
        this(msg + "\n" + e.getMessage());
    }

    public DateParseException(String msg) {
        super(msg);
    }

    public DateParseException(ExcelColumnInfo excelColumnInfo, Cell cell, String value, String message) {
        super(excelColumnInfo, cell, value, message);
    }

}
