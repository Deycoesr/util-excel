package me.deycoesr.util.excel.core;

import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import me.deycoesr.util.excel.annotation.ExcelObject;
import me.deycoesr.util.excel.core.generator.CatchValidateExceptionGenerator;
import me.deycoesr.util.excel.core.generator.StandardGenerator;
import me.deycoesr.util.excel.exception.ExcelHandleException;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 如果对于内存有要求建议使用 alibaba/easyexcel
 * 这个只是对 apache/poi 的再次封装
 * </p>
 *
 * @author Deycoesr@gmail.com
 * @version 0.0.4
 * @since Monday 02 Dec 2019 13:58
 */
@Slf4j
public class ExcelReader {

    public static <T> List<T> read(@NonNull Class<T> targetClass, @NonNull InputStream inputStream) {
        ExcelObject annotation = targetClass.getAnnotation(ExcelObject.class);
        if (Objects.isNull(annotation)) {
            annotation = Definition.DEFAULT_EXCEL_OBJECT;
        }
        int headRow;
        if (annotation.headRow() > -1) {
            headRow = annotation.headRow();
        } else {
            throw new IllegalArgumentException();
        }
        List<T> result;
        try (Workbook workbook = WorkbookFactory.create(inputStream)) {
            Sheet sheet;
            if (StringUtils.isBlank(annotation.sheetName())) {
                sheet = workbook.getSheetAt(annotation.sheetAt());
            } else {
                sheet = workbook.getSheet(annotation.sheetName());
            }
            Generator<T> generator;
            if (annotation.catchValidateException()) {
                generator = new CatchValidateExceptionGenerator<>();
            } else {
                generator = new StandardGenerator<>();
            }
            result = generator.generate(targetClass, sheet, headRow);
        } catch (IOException e) {
            throw new ExcelHandleException(e.getMessage());
        }
        return result;
    }

}
