package me.deycoesr.util.excel.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import me.deycoesr.util.excel.annotation.Convert;
import me.deycoesr.util.excel.annotation.ExcelColumn;
import me.deycoesr.util.excel.annotation.ExcelObject;
import me.deycoesr.util.excel.core.generator.GenerationMode;
import me.deycoesr.util.excel.enums.GenderEnum;
import me.deycoesr.util.excel.enums.convert.GenderEnumConverter;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @since Sunday 29 December 2019 15:35
 */
@Data
@Accessors(chain = true)
@ExcelObject(generationMode = GenerationMode.CATCH_VALIDATE_EXCEPTION)
public class CatchValidateTestModel {

    @ExcelColumn({"名字"})
    private String name;

    @ExcelColumn(value = {"年龄"}, minNumber = 0, maxNumber = 200)
    private Integer age;

    @ExcelColumn(value = {"地址"})
    private String address;

    @Convert(GenderEnumConverter.class)
    @ExcelColumn(value = {"性别"}, limitedValues = {"男", "女"}, repeatable = false)
    private GenderEnum gender;

    @ExcelColumn({"电话", "手机号"})
    private String phone;

    @ExcelColumn({"email", "电子邮件"})
    private String email;

    @ExcelColumn(value = {"余额"}, maxNumber = 100, limitedNumber = true, minNumber = 30, nullable = false)
    private BigDecimal money;

    @ExcelColumn({"时间"})
    private Date time;

    @ExcelColumn(value = "信息", require = false)
    private String message;
}
