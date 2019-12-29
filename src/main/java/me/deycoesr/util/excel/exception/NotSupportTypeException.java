package me.deycoesr.util.excel.exception;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.2
 * @since Monday 16 December 2019 17:20
 */
public class NotSupportTypeException extends ExcelHandleException {

    private static final long serialVersionUID = -1847683301336598589L;

    public NotSupportTypeException() {
        super("不支持该类型");
    }

    public NotSupportTypeException(String msg) {
        super(msg);
    }
}
