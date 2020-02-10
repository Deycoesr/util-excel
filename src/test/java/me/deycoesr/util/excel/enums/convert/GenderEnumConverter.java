package me.deycoesr.util.excel.enums.convert;

import me.deycoesr.util.excel.core.Converter;
import me.deycoesr.util.excel.enums.GenderEnum;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.1
 * @since Friday 24 January 2020 19:57
 */
public class GenderEnumConverter implements Converter<String, GenderEnum> {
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
