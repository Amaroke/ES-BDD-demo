package com.banque.virement;

import java.math.BigDecimal;

public class Account {
    private final BigDecimal threshold;
    private BigDecimal transferredToday = BigDecimal.ZERO;

    public Account(BigDecimal threshold) {
        this.threshold = threshold;
    }

    public void recordTransfer(BigDecimal amount) {
        transferredToday = transferredToday.add(amount);
    }

    public Transfer issue(BigDecimal amount) {
        if (transferredToday.add(amount).compareTo(threshold) > 0) {
            return new Transfer(amount, TransferStatus.PENDING_APPROVAL);
        }
        recordTransfer(amount);
        return new Transfer(amount, TransferStatus.EXECUTED);
    }
}
