```java
import lombok.Data;
import lombok.experimental.Accessors;
import me.deycoesr.util.excel.annotation.ExcelColumn;
import me.deycoesr.util.excel.annotation.ExcelObject;

@Data
@Accessors(chain = true)
@ExcelObject(multipleValidateException = true)
public class TestModel {

    @ExcelColumn({"名字"})
    private String name;

    @ExcelColumn(value = {"年龄"}, minNumber = 0, maxNumber = 200)
    private Integer age;

    @ExcelColumn(value = {"地址"}, blankToNull = false)
    private String address;

    @ExcelColumn(value = {"性别"}, limitedValues = {"男", "女"})
    private Character gender;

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

    private final static String ROOT_PATH = TestModel.class.getResource("/").getPath();

    public void main(String[] args) throws FileNotFoundException {
        FileInputStream fis = new FileInputStream(new File(ROOT_PATH + "TEST.xlsx"));
        List<TestModel> read = ExcelReader.read(TestModel.class, fis);
        read.forEach(System.out::println);
    }
}
```
了解更多功能见 [@ExcelColumn](https://github.com/Deycoesr/util-excel/blob/master/src/main/java/me/deycoesr/util/excel/annotation/ExcelColumn.java) 和 [@ExcelObject](https://github.com/Deycoesr/util-excel/blob/master/src/main/java/me/deycoesr/util/excel/annotation/ExcelObject.java) 