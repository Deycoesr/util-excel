package me.deycoesr.util.excel.exception;

import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Tuesday 26 Nov 2019 09:23
 */
public class NotBlankException extends ValidateException {

    private static final long serialVersionUID = -171821221085499230L;

    public NotBlankException() {
        super("不能为空");
    }

    public NotBlankException(String msg) {
        super(msg);
    }

    public NotBlankException(ExcelColumnInfo excelColumnInfo, Cell cell, String message) {
        super(excelColumnInfo, cell, message);
    }
}
