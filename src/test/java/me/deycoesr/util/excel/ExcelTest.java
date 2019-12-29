package me.deycoesr.util.excel;

import lombok.extern.slf4j.Slf4j;
import me.deycoesr.util.excel.core.ExcelReader;
import me.deycoesr.util.excel.model.TestModel;
import org.junit.Assert;
import org.junit.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.1
 * @since Sunday 29 December 2019 15:26
 */
@Slf4j
public class ExcelTest {

    private final static String rootPath = ExcelTest.class.getResource("/").getPath();

    @Test
    public void otherTest() throws FileNotFoundException {
        FileInputStream fis = new FileInputStream(new File(rootPath + "TEST.xlsx"));
        List<TestModel> read = ExcelReader.read(TestModel.class, fis);
        Assert.assertFalse(read.isEmpty());
        read.forEach(item -> log.info(item.toString()));
    }

    /**
     * 并发测试
     */
    public static void main(String[] args) {
        for (int j = 0; j < 6; j++) {
            new Thread(() -> {
                for (int i = 0; i < 3000; i++) {
                    List<TestModel> handle = null;
                    try {
                        handle = ExcelReader.read(TestModel.class, new FileInputStream(new File(rootPath + "TEST.xlsx")));
                    } catch (FileNotFoundException ignored) {
                    }
                    if (Objects.isNull(handle)) {
                        try {
                            TimeUnit.SECONDS.sleep(3);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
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
