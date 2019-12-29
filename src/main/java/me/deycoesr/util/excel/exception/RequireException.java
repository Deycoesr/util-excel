package me.deycoesr.util.excel.exception;

import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Wednesday 27 Nov 2019 23:25
 */
public class RequireException extends ValidateException {

    private static final long serialVersionUID = -8193609446583562631L;

    public RequireException() {
        super("该列是必要的");
    }

    public RequireException(String msg) {
        super(msg);
    }

    public RequireException(ExcelColumnInfo excelColumnInfo, Cell cell, String message) {
        super(excelColumnInfo, cell, message);
    }
}
