package me.deycoesr.util.excel.loader;

import me.deycoesr.util.excel.exception.LoadFiledException;
import me.deycoesr.util.excel.model.ExcelColumnInfo;
import org.apache.poi.ss.usermodel.Cell;
import org.springframework.lang.Nullable;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.1
 * @since Monday 02 Dec 2019 11:25
 */
@FunctionalInterface
public interface Loader<T> {
    /**
     * 装载属性
     *
     * @param cell            excel 单元格
     * @param excelColumnInfo {@link ExcelColumnInfo} 该列的信息
     * @return 装填的值 可以为 null
     * @throws LoadFiledException 装载属性失败
     */
    @Nullable
    T load(Cell cell, ExcelColumnInfo excelColumnInfo) throws LoadFiledException;
}
