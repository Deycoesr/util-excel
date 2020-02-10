package me.deycoesr.util.excel.loader.impl;

import me.deycoesr.util.excel.core.Converter;
import me.deycoesr.util.excel.exception.ExcelHandleException;
import me.deycoesr.util.excel.exception.LoadException;
import me.deycoesr.util.excel.exception.NotSupportTypeException;
import me.deycoesr.util.excel.loader.Loader;
import me.deycoesr.util.excel.loader.LoaderMapper;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import me.deycoesr.util.excel.util.Utils;
import org.apache.poi.ss.usermodel.Cell;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.1
 * @since Friday 24 January 2020 19:41
 */
public final class LoadCovert implements Loader<Object> {

    @SuppressWarnings("rawtypes")
    private final Converter converter;
    private final Loader<?> loader;
    private final Class<?> param;

    @SuppressWarnings("rawtypes")
    public LoadCovert(Class<?> aClass) {
        try {
            converter = (Converter) aClass.newInstance();
            Type[] genericInterfaces = aClass.getGenericInterfaces();
            for (Type type : genericInterfaces) {
                if (type instanceof ParameterizedType && type.getTypeName().contains(Converter.class.getTypeName())) {
                    ParameterizedType parameterizedType = (ParameterizedType) type;
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    param = (Class<?>) actualTypeArguments[0];
                    loader = LoaderMapper.get(param);
                    if (Objects.isNull(loader)) {
                        throw new NotSupportTypeException(String.format("不支持该类型 [ %s ]", param.getTypeName()));
                    }
                    return;
                }
            }
            throw new ExcelHandleException(String.format("[ %s ] 未实现 %s 接口", aClass.getTypeName(), Converter.class.getTypeName()));
        } catch (InstantiationException | IllegalAccessException e) {
            throw new ExcelHandleException(e.getMessage());
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public final Object load(Cell cell, ExcelColumnInfo excelColumnInfo) throws LoadException {
        Object load = loader.load(cell, excelColumnInfo);
        if (Utils.isLoadNullValue(load)) {
            return null;
        }
        return converter.convertToTargetObject(param.cast(load));
    }
}
