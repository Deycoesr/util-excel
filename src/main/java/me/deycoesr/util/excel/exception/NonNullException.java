package me.deycoesr.util.excel.exception;

import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

/**
 * @author Deycoesr@gmail.com
 * @since Tuesday 26 Nov 2019 09:23
 */
public class NonNullException extends ValidateException {

    private static final long serialVersionUID = -171821221085499230L;

    public NonNullException() {
        super("不能为空");
    }

    public NonNullException(String msg) {
        super(msg);
    }

    public NonNullException(ExcelColumnInfo excelColumnInfo, Cell cell, String value, String message) {
        super(excelColumnInfo, cell, value, message);
    }
}
