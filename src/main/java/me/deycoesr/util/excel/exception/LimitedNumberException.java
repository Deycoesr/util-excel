package me.deycoesr.util.excel.exception;

import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

/**
 * @author Deycoesr@gmail.com
 * @since Tuesday 26 Nov 2019 09:56
 */
public class LimitedNumberException extends LimitedException {
    private static final long serialVersionUID = -4380199748127383567L;

    public LimitedNumberException() {
        super("数字超出限制");
    }

    public LimitedNumberException(String msg) {
        super(msg);
    }

    public LimitedNumberException(ExcelColumnInfo excelColumnInfo, Cell cell, String value, String message) {
        super(excelColumnInfo, cell, value, message);
    }

}
