package me.deycoesr.util.excel.annotation;

import me.deycoesr.util.excel.core.generator.GenerationMode;
import me.deycoesr.util.excel.exception.MultipleValidateException;
import org.apache.commons.lang3.StringUtils;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @author Deycoesr@gmail.com
 * @since Thursday 28 Nov 2019 10:25
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ExcelObject {

    /**
     * 标题行数
     */
    int headRow() default 0;

    /**
     * 是否开启捕捉多个验证异常
     * 如果有异常最终会抛出 {@link MultipleValidateException}
     */
    boolean catchValidateException() default false;


    /**
     * 生成模式
     *
     * @see GenerationMode
     */
    GenerationMode generationMode() default GenerationMode.STANDARD;

    /**
     * excel sheet 的编号
     */
    int sheetAt() default 0;

    /**
     * 当值不等于空时 {@link StringUtils#isBlank(CharSequence)} 时就以该值为准 {@link #sheetAt()} 无效
     */
    String sheetName() default "";
}
