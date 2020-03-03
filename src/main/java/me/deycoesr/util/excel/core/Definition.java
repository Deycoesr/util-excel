package me.deycoesr.util.excel.core;


import me.deycoesr.util.excel.annotation.ExcelObject;
import me.deycoesr.util.excel.core.generator.GenerationMode;

import java.lang.annotation.Annotation;

/**
 * @author Deycoesr@gmail.com
 * @since Sunday 15 December 2019 13:57
 */
public class Definition {

    private Definition() {
    }

    public static final int MAX_CONSECUTIVE_BLANK_LINES = 10;

    public static final ExcelObject DEFAULT_EXCEL_OBJECT = new ExcelObject() {
        @Override
        public Class<? extends Annotation> annotationType() {
            return ExcelObject.class;
        }

        @Override
        public int headRow() {
            return 1;
        }

        @Override
        public boolean catchValidateException() {
            return false;
        }

        @Override
        public GenerationMode generationMode() {
            return GenerationMode.STANDARD;
        }

        @Override
        public int sheetAt() {
            return 0;
        }

        @Override
        public String sheetName() {
            return "";
        }
    };

}
