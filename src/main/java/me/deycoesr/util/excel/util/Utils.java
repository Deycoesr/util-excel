package me.deycoesr.util.excel.util;

import lombok.NonNull;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;

import java.util.Arrays;

/**
 * @author Deycoesr@gmail.com
 * @since Monday 02 Dec 2019 11:39
 */
public final class Utils {

    private Utils() {
    }

    public static String toFirstUpperCase(@NonNull String str) {
        final char[] chars = str.toCharArray();
        chars[0] = Character.toUpperCase(chars[0]);
        return new String(chars);
    }

    public static String[] deleteWhitespace(@NonNull String[] strings) {
        return Arrays.stream(strings).map(StringUtils::deleteWhitespace).toArray(String[]::new);
    }

    public static StringBuilder getExceptionMessagePrefix(String headName, int rowIndex, String value) {
        return new StringBuilder("[ ").append(headName).append(" ]列 - [ ").append(rowIndex + 1)
                .append(" ]行 - 值为[ ").append(value).append(" ]: ");
    }

    public static StringBuilder getExceptionMessagePrefix(ExcelColumnInfo info, Cell cell, String value) {
        return getExceptionMessagePrefix(info.getExcelOriginHeadName(), cell.getRowIndex(), value);
    }
}
