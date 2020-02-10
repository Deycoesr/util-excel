package me.deycoesr.util.excel.annotation;

import me.deycoesr.util.excel.core.Converter;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.1
 * @since Friday 24 January 2020 19:38
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Convert {
    Class<? extends Converter<?, ?>> value();
}
