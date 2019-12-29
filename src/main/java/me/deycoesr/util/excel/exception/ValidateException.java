package me.deycoesr.util.excel.exception;

import me.deycoesr.util.excel.model.ExcelColumnInfo;
import me.deycoesr.util.excel.util.Utils;
import org.apache.poi.ss.usermodel.Cell;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Monday 02 Dec 2019 10:56
 */
public class ValidateException extends ExcelHandleException {

    private static final long serialVersionUID = 2040198709295110744L;

    public ValidateException() {
        super("验证数据异常");
    }

    public ValidateException(String msg) {
        super(msg);
    }

    public ValidateException(ExcelColumnInfo excelColumnInfo, Cell cell, String message) {
        super(Utils.getExceptionMessagePrefix(excelColumnInfo, cell.getRowIndex()) + message);
    }

}
