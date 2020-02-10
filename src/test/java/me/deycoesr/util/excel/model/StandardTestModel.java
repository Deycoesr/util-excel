package me.deycoesr.util.excel.model;

import lombok.Data;
import lombok.experimental.Accessors;
import me.deycoesr.util.excel.annotation.Convert;
import me.deycoesr.util.excel.annotation.ExcelColumn;
import me.deycoesr.util.excel.annotation.ExcelObject;
import me.deycoesr.util.excel.enums.GenderEnum;
import me.deycoesr.util.excel.enums.convert.GenderEnumConverter;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.1
 * @since Monday 10 February 2020 22:30
 */
@Data
@Accessors(chain = true)
@ExcelObject
public class StandardTestModel {

    @ExcelColumn({"名字"})
    private String name;

    @ExcelColumn(value = {"年龄"}, minNumber = 0, maxNumber = 200)
    private Integer age;

    @ExcelColumn(value = {"地址"})
    private String address;

    @Convert(GenderEnumConverter.class)
    @ExcelColumn(value = {"性别"}, limitedValues = {"男", "女"})
    private GenderEnum gender;

    @ExcelColumn({"电话", "手机号"})
    private String phone;

    @ExcelColumn({"email", "电子邮件"})
    private String email;

    @ExcelColumn(value = {"余额"}, maxNumber = 100, limitedNumber = true, minNumber = 30)
    private BigDecimal money;

    @ExcelColumn({"时间"})
    private Date time;

    @ExcelColumn(value = "信息", require = false)
    private String message;
}
