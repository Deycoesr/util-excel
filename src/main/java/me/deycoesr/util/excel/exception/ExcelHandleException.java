package me.deycoesr.util.excel.exception;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Tuesday 26 Nov 2019 09:29
 */
public class ExcelHandleException extends RuntimeException {

    private static final long serialVersionUID = -7084937850543168230L;

    public ExcelHandleException() {
        super("表格处理异常");
    }

    public ExcelHandleException(String msg) {
        super(msg);
    }
}
