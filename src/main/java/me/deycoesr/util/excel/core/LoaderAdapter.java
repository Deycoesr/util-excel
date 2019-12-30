package me.deycoesr.util.excel.core;

import me.deycoesr.util.excel.exception.LoadFiledException;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;

import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.2
 * @since Saturday 14 December 2019 16:23
 */
public class LoaderAdapter<T> {

    @SuppressWarnings({"unchecked", "unused"})
    public LoaderAdapter(T obj, int qualified) {
        this.obj = obj;
        this.clazz = (Class<T>) obj.getClass();
        this.qualified = qualified;
    }

    public LoaderAdapter(Class<T> clazz, int qualified) throws IllegalAccessException, InstantiationException {
        this.clazz = clazz;
        this.obj = clazz.newInstance();
        this.qualified = qualified;
    }

    private final int qualified;

    private int nullCellCounter = 0;

    private T obj;

    private Class<T> clazz;

    public final T getObj() {
        return obj;
    }

    public final void newObj() throws IllegalAccessException, InstantiationException {
        this.obj = clazz.newInstance();
    }


    public final boolean loadObj(Cell cell,
                                 ExcelColumnInfo excelColumnInfo) throws LoadFiledException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        if (Objects.nonNull(cell)) {
            Object value = excelColumnInfo.getLoader().load(cell, excelColumnInfo);
            if (Objects.isNull(value)) {
                if (nullCellCounter < qualified) {
                    ++nullCellCounter;
                } else {
                    nullCellCounter = 0;
                    return true;
                }
            } else {
                clazz.getMethod(excelColumnInfo.getMethodName(), excelColumnInfo.getType()).invoke(obj, value);
                return false;
            }
        }
        return false;
    }
}
