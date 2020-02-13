package me.deycoesr.util.excel.exception;

import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

/**
 * @author Deycoesr@gmail.com
 * @since Wednesday 27 Nov 2019 11:32
 */
public class LimitedException extends ValidateException {
    private static final long serialVersionUID = -958841856016154207L;

    public LimitedException() {
        super("限制异常");
    }

    public LimitedException(String msg) {
        super(msg);
    }

    public LimitedException(ExcelColumnInfo excelColumnInfo, Cell cell, String value, String message) {
        super(excelColumnInfo, cell, value, message);
    }
}
