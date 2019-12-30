package me.deycoesr.util.excel.exception;

import org.apache.commons.lang3.StringUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.2
 * @since Monday 02 Dec 2019 11:06
 */
public class MultipleValidateException extends ValidateException {

    private static final long serialVersionUID = -7215639260989141345L;

    private List<?> finalResult = Collections.emptyList();

    private List<ValidateException> messages = new LinkedList<>();

    public MultipleValidateException() {
        super("多个数据验证异常");
    }

    public MultipleValidateException(String msg) {
        super(msg);
    }

    public MultipleValidateException(ValidateException... validateExceptions) {
        messages.addAll(Arrays.asList(validateExceptions));
    }

    public void setFinalResult(List<?> finalResult) {
        if (Objects.nonNull(finalResult)) {
            this.finalResult = finalResult;
        }
    }

    public List<?> getFinalResult() {
        return this.finalResult;
    }

    public void add(ValidateException validateException) {
        if (Objects.isNull(validateException) || StringUtils.isBlank(validateException.getMessage())) {
            return;
        }
        messages.add(validateException);
    }

    public void throwThis() {
        throw this;
    }

    public List<String> getListMessage() {
        return messages.parallelStream().map(ValidateException::getMessage).collect(Collectors.toList());
    }

    public boolean hasException() {
        return !messages.isEmpty();
    }

    @Override
    public String getMessage() {
        if (messages.isEmpty()) {
            return super.getMessage();
        } else {
            StringBuilder sb = new StringBuilder("你有多个数据异常:\n");
            messages.forEach(item -> sb.append(item.getMessage()).append("\n"));
            return sb.toString();
        }
    }
}
