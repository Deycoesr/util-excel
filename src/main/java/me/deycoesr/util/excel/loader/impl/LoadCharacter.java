package me.deycoesr.util.excel.loader.impl;

import me.deycoesr.util.excel.core.Definition;
import me.deycoesr.util.excel.exception.LoadException;
import me.deycoesr.util.excel.exception.ValidateException;
import me.deycoesr.util.excel.loader.Loader;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

import javax.annotation.Nonnull;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.4
 * @since Monday 09 December 2019 17:39
 */
public final class LoadCharacter implements Loader<Character> {

    private static final LoadString LOAD_STRING = new LoadString();

    @Nonnull
    @Override
    public final Character load(Cell cell, ExcelColumnInfo excelColumnInfo) throws LoadException {
        @Nonnull String load = LOAD_STRING.load(cell, excelColumnInfo);
        if (load.equals(Definition.BLANK_STRING)) {
            return Definition.BLANK_CHARACTER;
        }
        if (load.length() > 1) {
            throw new ValidateException(excelColumnInfo, cell, "只能为单个字符");
        }
        return load.charAt(0);
    }
}
