package com.banque.virement;

import io.cucumber.java.ParameterType;

import java.math.BigDecimal;

public class ParameterTypes {

    @ParameterType("(\\d{1,3}(?: \\d{3})*) €")
    public BigDecimal amount(String value) {
        return new BigDecimal(value.replace(" ", ""));
    }

    @ParameterType("exécuté|en attente de validation")
    public TransferStatus status(String value) {
        return switch (value) {
            case "exécuté" -> TransferStatus.EXECUTED;
            case "en attente de validation" -> TransferStatus.PENDING_APPROVAL;
            default -> throw new IllegalArgumentException(value);
        };
    }
}
