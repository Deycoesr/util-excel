package me.deycoesr.util.excel.loader;


import me.deycoesr.util.excel.loader.impl.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;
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
        LOADER_MAP.put(BigDecimal.class, new LoadBigDecimal());
        {
            LoadInteger loadInteger = new LoadInteger();
            LOADER_MAP.put(Integer.class, loadInteger);
            LOADER_MAP.put(Integer.TYPE, loadInteger);
        }

        {
            LoadLong loadLong = new LoadLong();
            LOADER_MAP.put(Long.class, loadLong);
            LOADER_MAP.put(Long.TYPE, loadLong);
        }

        {
            LoadDouble loadDouble = new LoadDouble();
            LOADER_MAP.put(Double.class, loadDouble);
            LOADER_MAP.put(Double.TYPE, loadDouble);
        }
        {
            LoadBoolean loadBoolean = new LoadBoolean();
            LOADER_MAP.put(Boolean.TYPE, loadBoolean);
            LOADER_MAP.put(Boolean.class, loadBoolean);
        }
        {
            LoadFloat loadFloat = new LoadFloat();
            LOADER_MAP.put(Float.TYPE, loadFloat);
            LOADER_MAP.put(Float.class, loadFloat);
        }
        {
            LoadCharacter loadCharacter = new LoadCharacter();
            LOADER_MAP.put(Character.TYPE, loadCharacter);
            LOADER_MAP.put(Character.class, loadCharacter);
        }
    }

    public static Map<Class<?>, Loader<?>> getMapper() {
        return LOADER_MAP;
    }

    public static Loader<?> getLoadFile(Class<?> aClass) {
        return LOADER_MAP.get(aClass);
    }
}
