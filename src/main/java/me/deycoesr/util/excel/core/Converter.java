package me.deycoesr.util.excel.core;

import com.sun.istack.internal.Nullable;

/**
 * 自定义转换器
 *
 * @param <R> 返回类型
 * @param <V> 参数类型
 * @author Deycoesr@gmail.com
 * @version 0.0.1
 * @since Thursday 23 January 2020 14:25
 */
public interface Converter<V, R> {

    /**
     * 转换成目标对象
     *
     * @param value 要转换的值 只支持基本实现类型, 详情见 {@link me.deycoesr.util.excel.annotation.ExcelColumn} 注释
     *              不支持嵌套
     * @return 最后的结果
     */
    @Nullable
    R convertToTargetObject(@Nullable V value);

}
