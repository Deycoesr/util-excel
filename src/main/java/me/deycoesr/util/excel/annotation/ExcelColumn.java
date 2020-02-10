package me.deycoesr.util.excel.annotation;


import me.deycoesr.util.excel.core.Definition;
import me.deycoesr.util.excel.exception.*;
import org.apache.commons.lang3.StringUtils;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * <p>
 * 现在支持的基本类型:
 * {@link Boolean}
 * {@link Character}
 * {@link Double}
 * {@link Float}
 * {@link Integer}
 * {@link Long}
 * {@link String}
 * {@link java.math.BigDecimal}
 * {@link java.util.Date}
 * <p>
 * 如果想要扩展其它类型见 {@link Convert} 和 {@link me.deycoesr.util.excel.core.Converter}
 * 例子: {@link <a href="https://github.com/Deycoesr/util-excel/blob/master/src/test/java/me/deycoesr/util/excel/example/ExampleModel.java"></a>}
 * </p>
 * </p>
 *
 * @author Deycoesr@gmail.com
 * @version 0.0.1
 * @since Monday 25 Nov 2019 20:19
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ExcelColumn {

    /**
     * 标题的名字
     */
    String[] value();

    /**
     * 这一列 是否必要
     * 如果未发现该列, 会抛出 {@link RequireException}
     */
    boolean require() default true;

    /**
     * 是否允许为 空格, 空白
     * <p>
     * 如果为 {@code false} 并且 {@link StringUtils#isBlank(CharSequence)} 值为 {@code true}时
     * 会抛出 {@link NotBlankException}
     * </p>
     * <p>
     * 如果为 {@code true} 并且 {@link StringUtils#isBlank(CharSequence)} 值为 {@code true}时
     * 当类型为 {@link String} 和 {@link Character} 时会装载 {@link Definition#BLANK_CHARACTER} 和 {@link Definition#BLANK_STRING}
     * 其他类型就不会进行装载
     * </p>
     */
    boolean blank() default true;

    /**
     * 限制出现的值
     * 当值为 {"Lynn", "Cmon", "Rtun"} 那么那列的值出现这三个之外的值就会抛出 {@link LimitedValueException}
     * 仅对 {@link String} 和 {@link Character} 有效
     */
    String[] limitedValues() default {};

    /**
     * 最大数 仅限于数字 也就是 {@link Number}
     */
    double maxNumber() default Double.NaN;

    /**
     * 最小数 仅限于数字 也就是 {@link Number}
     */
    double minNumber() default Double.NaN;

    /**
     * 是否限制数字
     * 前提是 {@link #maxNumber()} 和 {@link #minNumber()} 不等于 {@link Double#NaN} 否则 无效
     * <p>
     * 如果为 {@code true} 当数字超出最大值或最小值时 会赋值为 最大值和最小值
     * 如果为 {@code false} 当数字超出最大值或最小时 会直接抛出 {@link ExceededMaximumException} 或
     * {@link ExceededMinimumException} 异常 可以使用它们的父类
     * {@link LimitedNumberException} 一起捕获
     * </p>
     */
    boolean limitedNumber() default false;

}