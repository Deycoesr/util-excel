package me.deycoesr.util.excel.enums;

import lombok.Getter;

/**
 * @author Deycoesr@gmail.com
 * @version 0.0.1
 * @since Thursday 23 January 2020 12:14
 */
@Getter
public enum GenderEnum {
    MALE("男", new Byte("1")),
    FEMALE("女", new Byte("0")),
    UNKNOWN("未知", Byte.MIN_VALUE),
    ;


    private final String value;
    private final Byte code;

    GenderEnum(String value, Byte code) {
        this.value = value;
        this.code = code;
    }
}
