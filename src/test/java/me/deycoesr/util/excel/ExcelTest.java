package me.deycoesr.util.excel;

import lombok.extern.slf4j.Slf4j;
import me.deycoesr.util.excel.core.ExcelReader;
import me.deycoesr.util.excel.exception.MultipleValidateException;
import me.deycoesr.util.excel.exception.ValidateException;
import me.deycoesr.util.excel.model.CatchValidateTestModel;
import me.deycoesr.util.excel.model.StandardTestModel;
import org.junit.Assert;
import org.junit.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.2
 * @since Sunday 29 December 2019 15:26
 */
@Slf4j
public class ExcelTest {

    private final static String MAIN_PATH = ExcelTest.class.getResource("/").getPath();

    /**
     * 基本测试
     */
    @Test
    public void baseTest() throws FileNotFoundException {
        FileInputStream fis = new FileInputStream(MAIN_PATH + "TEST.xlsx");
        List<CatchValidateTestModel> read = ExcelReader.read(CatchValidateTestModel.class, fis);
        Assert.assertFalse(read.isEmpty());
        read.forEach(item -> log.info(item.toString()));
    }

    /**
     * 多验证异常捕捉测试
     */
    @Test
    public void multipleValidateExceptionTest() throws FileNotFoundException {
        FileInputStream fis = new FileInputStream(MAIN_PATH + "EXCEPTION_TEST.xlsx");
        try {
            List<CatchValidateTestModel> read = ExcelReader.read(CatchValidateTestModel.class, fis);
        } catch (MultipleValidateException e) {
            List<String> listMessage = e.getListMessage();
            Assert.assertFalse(listMessage.isEmpty());
            listMessage.forEach(log::error);
            List<?> finalResult = e.getFinalResult();
            Assert.assertFalse(finalResult.isEmpty());
            finalResult.forEach(item -> log.info(item.toString()));
        }
    }

    /**
     * 抛出异常测试
     */
    @Test
    public void standardTest() throws FileNotFoundException {
        FileInputStream fis = new FileInputStream(MAIN_PATH + "EXCEPTION_TEST.xlsx");
        try {
            List<StandardTestModel> read = ExcelReader.read(StandardTestModel.class, fis);
        } catch (ValidateException e) {
            log.error(e.getMessage());
            return;
        }
        throw new AssertionError();
    }

    /**
     * 并发测试
     */
    public static void main(String[] args) {
        for (int j = 0; j < 6; j++) {
            new Thread(() -> {
                for (int i = 0; i < 3000; i++) {
                    List<CatchValidateTestModel> handle = null;
                    try {
                        handle = ExcelReader.read(CatchValidateTestModel.class, new FileInputStream(MAIN_PATH + "TEST.xlsx"));
                    } catch (FileNotFoundException ignored) {
                    }
                    if (Objects.isNull(handle)) {
                        throw new RuntimeException();
                    } else {
                        System.err.println("-----------------------------------------------");
                        handle.parallelStream()
                                .map(item -> item.setName(String.valueOf(Thread.currentThread().getId())))
                                .forEach(System.out::println);
                    }
                }
            }).start();
        }
    }
}
