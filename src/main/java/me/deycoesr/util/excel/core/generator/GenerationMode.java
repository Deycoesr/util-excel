package me.deycoesr.util.excel.core.generator;

import me.deycoesr.util.excel.core.Generator;

/**
 * @author Deycoesr@gmail.com
 * @since Tue 03/03/2020
 */
public enum GenerationMode {

    /**
     * 捕捉所有验证异常 {@link me.deycoesr.util.excel.exception.ValidateException}
     */
    CATCH_VALIDATE_EXCEPTION(new CatchValidateExceptionGenerator<>()),
    /**
     * 标准模式 有异常就抛出
     */
    STANDARD(new StandardGenerator<>());

    private Generator<?> generator;

    GenerationMode(Generator<?> generator) {
        this.generator = generator;
    }

    public Generator<?> getGenerator() {
        return generator;
    }
}
