package me.deycoesr.util.excel.annotation;


import me.deycoesr.util.excel.exception.*;
import org.apache.commons.lang3.StringUtils;
import me.deycoesr.util.excel.core.Definition;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * <p>
 * 现在支持的类型:
 * {@link java.math.BigDecimal}
 * {@link Boolean}
 * {@link Character}
 * {@link java.util.Date}
 * {@link Double}
 * {@link Float}
 * {@link Integer}
 * {@link String}
 * {@link Long}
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
     */
    boolean require() default true;

    /**
     * 是否允许为 空格, 空白
     * <p>
     * 如果为 {@code false} 并且判断装载的 {@link StringUtils#isBlank(CharSequence)} 值为 {@code true}时
     * 会抛出 {@link NotBlankException}
     * </p>
     * <p>
     * 如果为 {@code true} 并且判断装载的 {@link StringUtils#isBlank(CharSequence)} 值为 {@code true}时
     * 当类型为 {@link String} 和 {@link Character} 时会根据 {@link #blankToNull()} 的规则进行装载其他类型
     * 其他类型就不会进行装载
     * </p>
     */
    boolean blank() default true;

    /**
     * 对于空格是否转换为 null
     * 仅对 {@link String} 和 {@link Character} 有效
     * 其他类型会直接转换为 null
     * 如果为 {@code false} 那么在装载 {@link String} 时会吧 {@code "  "} 转换为 {@link Definition#BLANK_STRING}
     * 而 {@link Character} 就转换为 {@link Definition#BLANK_CHARACTER}
     * 如果为 {@code true} 在装载 {@link String} 和 {@link Character} 遇到空格值 就不会装载值
     */
    boolean blankToNull() default true;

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
     * 如果为 true 当数字超出最大值或最小值时 会赋值为 最大值和最小值
     * 如果为 false  当数字超出最大值或最小时 会直接抛出 {@link ExceededMaximumException} 或
     * {@link ExceededMinimumException} 异常 可以使用它们的父类
     * {@link LimitedNumberException} 一起捕获
     * </p>
     */
    boolean limitedNumber() default false;

}