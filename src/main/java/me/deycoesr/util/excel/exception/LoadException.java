package me.deycoesr.util.excel.exception;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Thursday 28 Nov 2019 09:30
 */
public class LoadException extends ExcelHandleException {

    private static final long serialVersionUID = -5642783233163059748L;

    public LoadException() {
        super("装载数据异常");
    }

    public LoadException(String msg) {
        super(msg);
    }

}
