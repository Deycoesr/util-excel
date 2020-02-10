package me.deycoesr.util.excel.loader;


import me.deycoesr.util.excel.common.LoadNumber;
import me.deycoesr.util.excel.exception.LoadException;
import me.deycoesr.util.excel.loader.impl.*;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.poi.ss.usermodel.Cell;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.2
 * @since Monday 02 Dec 2019 13:54
 */
public class LoaderMapper {

    private static final Map<Class<?>, Loader<?>> LOADER_MAP = new ConcurrentHashMap<>();

    static {
        LOADER_MAP.put(String.class, new LoadString());
        LOADER_MAP.put(Date.class, new LoadDate());
        LOADER_MAP.put(BigDecimal.class, (cell, excelColumnInfo) -> {
            String str = LoadNumber.loadNumber(cell, excelColumnInfo, Object::toString);
            return Objects.isNull(str) ? null : NumberUtils.toScaledBigDecimal(str);
        });
        {
            Loader<Byte> loadByte = (cell, excelColumnInfo) ->
                    LoadNumber.loadNumber(cell, excelColumnInfo, Number::byteValue);
            LOADER_MAP.put(Byte.class, loadByte);
            LOADER_MAP.put(Byte.TYPE, loadByte);
        }
        {
            Loader<Integer> loadInteger = (cell, excelColumnInfo) ->
                    LoadNumber.loadNumber(cell, excelColumnInfo, Number::intValue);
            LOADER_MAP.put(Integer.class, loadInteger);
            LOADER_MAP.put(Integer.TYPE, loadInteger);
        }
        {
            Loader<Long> loadLong = (cell, excelColumnInfo) ->
                    LoadNumber.loadNumber(cell, excelColumnInfo, Number::longValue);
            LOADER_MAP.put(Long.class, loadLong);
            LOADER_MAP.put(Long.TYPE, loadLong);
        }
        {
            Loader<Double> loadDouble = (cell, excelColumnInfo) ->
                    LoadNumber.loadNumber(cell, excelColumnInfo, Number::doubleValue);
            LOADER_MAP.put(Double.class, loadDouble);
            LOADER_MAP.put(Double.TYPE, loadDouble);
        }
        {
            Loader<Float> loadFloat = (cell, excelColumnInfo) ->
                    LoadNumber.loadNumber(cell, excelColumnInfo, Number::floatValue);
            LOADER_MAP.put(Float.TYPE, loadFloat);
            LOADER_MAP.put(Float.class, loadFloat);
        }
        {
            LoadBoolean loadBoolean = new LoadBoolean();
            LOADER_MAP.put(Boolean.TYPE, loadBoolean);
            LOADER_MAP.put(Boolean.class, loadBoolean);
        }
        {
            LoadCharacter loadCharacter = new LoadCharacter();
            LOADER_MAP.put(Character.TYPE, loadCharacter);
            LOADER_MAP.put(Character.class, loadCharacter);
        }
    }

    public static Loader<?> get(Class<?> aClass) {
        return LOADER_MAP.get(aClass);
    }
}
