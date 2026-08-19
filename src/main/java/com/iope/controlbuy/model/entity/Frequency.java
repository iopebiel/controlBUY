package com.iope.controlbuy.model.entity;


import lombok.Getter;

@Getter
public enum Frequency {
    DAILY("DAILY"),
    WEEKLY("WEEKLY"),
    BIWEEKLY("BIWEEKLY"),
    MONTHLY("MONTHLY");

    private final String value;

    Frequency(String value) {
        this.value = value;
    }

}
