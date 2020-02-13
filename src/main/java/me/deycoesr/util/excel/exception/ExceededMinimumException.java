package me.deycoesr.util.excel.exception;

import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

/**
 * @author Deycoesr@gmail.com
 * @since Tuesday 26 Nov 2019 10:00
 */
public class ExceededMinimumException extends LimitedNumberException {
    private static final long serialVersionUID = 3825024190592270974L;

    public ExceededMinimumException() {
        super("超出最小值");
    }

    public ExceededMinimumException(String msg) {
        super(msg);
    }

    public ExceededMinimumException(ExcelColumnInfo excelColumnInfo, Cell cell, String value, String message) {
        super(excelColumnInfo, cell, value, message);
    }
}
