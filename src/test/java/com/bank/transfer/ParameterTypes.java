package com.bank.transfer;

import io.cucumber.java.ParameterType;

import java.math.BigDecimal;

public class ParameterTypes {

    @ParameterType("€[0-9][0-9,]*")
    public BigDecimal amount(String value) {
        return new BigDecimal(value.substring(1).replace(",", ""));
    }
}
