package me.deycoesr.util.excel.loader;


import me.deycoesr.util.excel.loader.impl.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.1
 * @since Monday 02 Dec 2019 13:54
 */
public class LoaderMapper {
    private static final Map<Class<?>, Loader<?>> LOAD_FILED_MAP = new ConcurrentHashMap<>();

    static {
        LOAD_FILED_MAP.put(String.class, new LoadString());
        LOAD_FILED_MAP.put(Date.class, new LoadDate());
        LOAD_FILED_MAP.put(BigDecimal.class, new LoadBigDecimal());
        {
            LoadInteger loadFiledOfInteger = new LoadInteger();
            LOAD_FILED_MAP.put(Integer.class, loadFiledOfInteger);
            LOAD_FILED_MAP.put(Integer.TYPE, loadFiledOfInteger);
        }

        {
            LoadDouble loadFiledOfDouble = new LoadDouble();
            LOAD_FILED_MAP.put(Double.class, loadFiledOfDouble);
            LOAD_FILED_MAP.put(Double.TYPE, loadFiledOfDouble);
        }
        {
            LoadBoolean loadFiledOfBoolean = new LoadBoolean();
            LOAD_FILED_MAP.put(Boolean.TYPE, loadFiledOfBoolean);
            LOAD_FILED_MAP.put(Boolean.class, loadFiledOfBoolean);
        }
        {
            LoadFloat loadFiledOfFloat = new LoadFloat();
            LOAD_FILED_MAP.put(Float.TYPE, loadFiledOfFloat);
            LOAD_FILED_MAP.put(Float.class, loadFiledOfFloat);
        }
        {
            LoadCharacter loadCharacter = new LoadCharacter();
            LOAD_FILED_MAP.put(Character.TYPE, loadCharacter);
            LOAD_FILED_MAP.put(Character.class, loadCharacter);
        }
    }

    public static Map<Class<?>, Loader<?>> getMapper() {
        return LOAD_FILED_MAP;
    }

    public static Loader<?> getLoadFile(Class<?> aClass) {
        return LOAD_FILED_MAP.get(aClass);
    }
}
