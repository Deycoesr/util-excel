package me.deycoesr.util.excel.core;

import org.apache.poi.ss.usermodel.Sheet;

import java.util.List;

/**
 * @author Deycoesr@gmail.com
 * @since Monday 10 February 2020 21:52
 */
@FunctionalInterface
public interface Generator<T> {

    List<T> generate(Class<T> targetClass, Sheet targetSheet, int headRow);

}
