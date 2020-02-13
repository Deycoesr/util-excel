package me.deycoesr.util.excel.exception;

import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

/**
 * @author Deycoesr@gmail.com
 * @since Wednesday 27 Nov 2019 11:32
 */
public class LimitedValueException extends LimitedException {
    private static final long serialVersionUID = -7331284682099107010L;

    public LimitedValueException() {
        super("限定值异常");
    }

    public LimitedValueException(String msg) {
        super(msg);
    }

    public LimitedValueException(ExcelColumnInfo excelColumnInfo, Cell cell, String value, String message) {
        super(excelColumnInfo, cell, value, message);
    }
}
