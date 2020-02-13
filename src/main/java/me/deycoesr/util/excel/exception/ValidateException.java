package me.deycoesr.util.excel.exception;

import me.deycoesr.util.excel.model.ExcelColumnInfo;
import me.deycoesr.util.excel.util.Utils;
import org.apache.poi.ss.usermodel.Cell;

/**
 * @author Deycoesr@gmail.com
 * @since Monday 02 Dec 2019 10:56
 */
public class ValidateException extends LoadException {

    private static final long serialVersionUID = 2040198709295110744L;

    public ValidateException() {
        super("验证数据异常");
    }

    public ValidateException(String msg) {
        super(msg);
    }

    public ValidateException(ExcelColumnInfo info, Cell cell, String value, String message) {
        super(Utils.getExceptionMessagePrefix(info, cell, value).append(message).toString());
    }

    public ValidateException(ExcelColumnInfo.PositionInfo info, String msg) {
        super(Utils.getExceptionMessagePrefix(info.getColumnName(), info.getRowIndex(), info.getValue()).append(msg).toString());
    }

}
