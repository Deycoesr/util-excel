package me.deycoesr.util.excel.example;

import lombok.Data;
import lombok.Getter;
import lombok.experimental.Accessors;
import me.deycoesr.util.excel.annotation.Convert;
import me.deycoesr.util.excel.annotation.ExcelColumn;
import me.deycoesr.util.excel.annotation.ExcelObject;
import me.deycoesr.util.excel.core.Converter;
import me.deycoesr.util.excel.core.ExcelReader;
import me.deycoesr.util.excel.core.generator.GenerationMode;
import me.deycoesr.util.excel.model.CatchValidateTestModel;
import org.apache.commons.lang3.StringUtils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author Deycoesr@gmail.com
 * @since Monday 10 February 2020 22:19
 */
@Data
@Accessors(chain = true)
@ExcelObject(generationMode = GenerationMode.CATCH_VALIDATE_EXCEPTION)
public class ExampleModel {

    @ExcelColumn({"名字"})
    private String name;

    @ExcelColumn(value = {"年龄"}, minNumber = 0, maxNumber = 200)
    private Integer age;

    @ExcelColumn(value = {"地址"})
    private String address;

    @Getter
    public enum GenderEnum {
        MALE("男", new Byte("1")),
        FEMALE("女", new Byte("0")),
        UNKNOWN("未知", Byte.MIN_VALUE);

        private final String value;
        private final Byte code;

        GenderEnum(String value, Byte code) {
            this.value = value;
            this.code = code;
        }
    }

    public static class GenderEnumConverter implements Converter<String, GenderEnum> {
        @Override
        public GenderEnum convertToTargetObject(String value) {
            for (GenderEnum genderEnum : GenderEnum.values()) {
                if (StringUtils.equals(genderEnum.getValue(), value)) {
                    return genderEnum;
                }
            }
            return GenderEnum.UNKNOWN;
        }
    }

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

    private final static String MEAN_PATH = CatchValidateTestModel.class.getResource("/").getPath();

    public static void main(String[] args) throws FileNotFoundException {
        FileInputStream fis = new FileInputStream(MEAN_PATH + "TEST.xlsx");
        List<ExampleModel> read = ExcelReader.read(ExampleModel.class, fis);
        read.forEach(System.out::println);
    }
}
