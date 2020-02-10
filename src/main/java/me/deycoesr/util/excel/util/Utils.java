package me.deycoesr.util.excel.util;

import lombok.NonNull;
import me.deycoesr.util.excel.core.Definition;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Monday 02 Dec 2019 11:39
 */
public final class Utils {

    private Utils() {
    }

    public static String getExceptionMessagePrefix(@NonNull ExcelColumnInfo columnInfo, int rowIndex) {
        return "[ " + columnInfo.getExcelOriginHeadName().trim() + " ]列 [ " + (rowIndex + 1) + " ]行 - ";
    }

    public static String toFirstUpperCase(@NonNull String str) {
        final char[] chars = str.toCharArray();
        chars[0] = Character.toUpperCase(chars[0]);
        return new String(chars);
    }

    public static String[] deleteWhitespace(@NonNull String[] strings) {
        return Arrays.stream(strings).map(StringUtils::deleteWhitespace).toArray(String[]::new);
    }

    public static boolean isLoadNullValue(Object o) {
        return Objects.isNull(o) || Definition.BLANK_STRING.equals(o) || Definition.BLANK_CHARACTER.equals(o);
    }

    public static boolean nonLoadNullValue(Object o) {
        return !isLoadNullValue(o);
    }
}
