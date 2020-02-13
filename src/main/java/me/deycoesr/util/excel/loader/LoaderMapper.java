package me.deycoesr.util.excel.loader;


import me.deycoesr.util.excel.common.LoadNumber;
import me.deycoesr.util.excel.exception.ValidateException;
import me.deycoesr.util.excel.loader.impl.LoadDate;
import me.deycoesr.util.excel.loader.impl.LoadString;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.math.NumberUtils;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author Deycoesr@gmail.com
 * @since Monday 02 Dec 2019 13:54
 */
public class LoaderMapper {

    private static final Map<Class<?>, Loader<?>> LOADER_MAP = new ConcurrentHashMap<>();

    static {
        LOADER_MAP.put(String.class, LoadString.INSTANCE);
        LOADER_MAP.put(Date.class, new LoadDate());
        LOADER_MAP.put(BigDecimal.class, (excelColumnInfo, cell) -> {
            final String str = LoadNumber.loadNumber(excelColumnInfo, cell, Object::toString);
            return Objects.isNull(str) ? null : NumberUtils.toScaledBigDecimal(str);
        });
        {
            Loader<Byte> loadByte = (excelColumnInfo, cell) ->
                    LoadNumber.loadNumber(excelColumnInfo, cell, Number::byteValue);
            LOADER_MAP.put(Byte.class, loadByte);
            LOADER_MAP.put(Byte.TYPE, loadByte);
        }
        {
            Loader<Integer> loadInteger = (excelColumnInfo, cell) ->
                    LoadNumber.loadNumber(excelColumnInfo, cell, Number::intValue);
            LOADER_MAP.put(Integer.class, loadInteger);
            LOADER_MAP.put(Integer.TYPE, loadInteger);
        }
        {
            Loader<Long> loadLong = (excelColumnInfo, cell) ->
                    LoadNumber.loadNumber(excelColumnInfo, cell, Number::longValue);
            LOADER_MAP.put(Long.class, loadLong);
            LOADER_MAP.put(Long.TYPE, loadLong);
        }
        {
            Loader<Double> loadDouble = (excelColumnInfo, cell) ->
                    LoadNumber.loadNumber(excelColumnInfo, cell, Number::doubleValue);
            LOADER_MAP.put(Double.class, loadDouble);
            LOADER_MAP.put(Double.TYPE, loadDouble);
        }
        {
            Loader<Float> loadFloat = (excelColumnInfo, cell) ->
                    LoadNumber.loadNumber(excelColumnInfo, cell, Number::floatValue);
            LOADER_MAP.put(Float.TYPE, loadFloat);
            LOADER_MAP.put(Float.class, loadFloat);
        }
        {
            Loader<Boolean> loadBoolean = (excelColumnInfo, cell) -> {
                final String load = LoadString.INSTANCE.load(excelColumnInfo, cell);
                return Objects.isNull(load) ? null : BooleanUtils.toBoolean(load);
            };
            LOADER_MAP.put(Boolean.TYPE, loadBoolean);
            LOADER_MAP.put(Boolean.class, loadBoolean);
        }
        {
            Loader<Character> loadCharacter = (excelColumnInfo, cell) -> {
                final String load = LoadString.INSTANCE.load(excelColumnInfo, cell);
                if (Objects.isNull(load)) {
                    return null;
                }
                if (load.length() > 1) {
                    throw new ValidateException(excelColumnInfo, cell, load, "只能为单个字符");
                }
                return load.charAt(0);
            };
            LOADER_MAP.put(Character.TYPE, loadCharacter);
            LOADER_MAP.put(Character.class, loadCharacter);
        }
    }

    public static Loader<?> get(Class<?> aClass) {
        return LOADER_MAP.get(aClass);
    }
}
