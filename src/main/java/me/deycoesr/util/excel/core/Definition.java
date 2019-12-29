package me.deycoesr.util.excel.core;


import me.deycoesr.util.excel.annotation.ExcelObject;

import java.lang.annotation.Annotation;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.1
 * @since Sunday 15 December 2019 13:57
 */
public class Definition {

    private Definition() {
    }

    public final static String BLANK_STRING = "";

    public final static Character BLANK_CHARACTER = ' ';

    public final static int MAX_CONSECUTIVE_BLANK_LINES = 10;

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
        public boolean multipleValidateException() {
            return false;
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
