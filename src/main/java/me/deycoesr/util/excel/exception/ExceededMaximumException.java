package me.deycoesr.util.excel.exception;

import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Tuesday 26 Nov 2019 09:57
 */
public class ExceededMaximumException extends LimitedNumberException {
    private static final long serialVersionUID = -6721080690961477799L;

    public ExceededMaximumException() {
        super("超出最大值");
    }

    public ExceededMaximumException(String msg) {
        super(msg);
    }

    public ExceededMaximumException(ExcelColumnInfo excelColumnInfo, Cell cell, String message) {
        super(excelColumnInfo, cell, message);
    }
}
