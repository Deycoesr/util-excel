package me.deycoesr.util.excel.core;

import me.deycoesr.util.excel.exception.ExcelHandleException;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import me.deycoesr.util.excel.util.Utils;
import org.apache.poi.ss.usermodel.Cell;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.3
 * @since Saturday 14 December 2019 16:23
 */
public class LoaderAdapter<T> {

    private final int qualified;

    private int nullCellCounter = 0;

    private T obj;

    private Class<T> clazz;

    private boolean initialObj;

    public LoaderAdapter(Class<T> clazz, int qualified) {
        this.clazz = clazz;
        this.qualified = qualified;
        this.obj = newInstance();
        this.initialObj = true;
    }

    @SuppressWarnings({"unchecked", "unused"})
    public LoaderAdapter(T obj, int qualified) {
        this.obj = obj;
        this.initialObj = true;
        this.clazz = (Class<T>) obj.getClass();
        this.qualified = qualified;
    }

    public final T getObj() {
        this.initialObj = false;
        return obj;
    }

    public final void newObj() {
        if (!this.initialObj) {
            this.obj = newInstance();
            this.initialObj = true;
        }
    }

    private T newInstance() {
        try {
            return clazz.newInstance();
        } catch (InstantiationException | IllegalAccessException e) {
            throw new ExcelHandleException(String.format("[ %s ] 该类未提供无参构造函数", clazz.getTypeName()));
        }
    }

    public final boolean isInitialObj() {
        return this.initialObj;
    }


    public final void loadObj(Cell cell,
                              ExcelColumnInfo excelColumnInfo) {

        if (Objects.nonNull(cell)) {
            Object value = excelColumnInfo.getLoader().load(cell, excelColumnInfo);
            if (Utils.nonLoadNullValue(value)) {
                Method method;
                try {
                    method = clazz.getMethod(excelColumnInfo.getMethodName(), excelColumnInfo.getType());
                } catch (NoSuchMethodException e) {
                    throw new ExcelHandleException(String.format("未找到 [ %s(%s) ] 方法", excelColumnInfo.getMethodName(), excelColumnInfo.getType().getTypeName()));
                }
                try {
                    method.invoke(obj, value);
                    if (initialObj) {
                        initialObj = false;
                    }
                } catch (IllegalAccessException | InvocationTargetException e) {
                    throw new ExcelHandleException("[ %s(%s) ] 方法无法调用");
                }
            }
        }
    }
}
