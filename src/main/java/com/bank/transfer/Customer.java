package com.bank.transfer;

import java.math.BigDecimal;

public class Customer {

    private static final BigDecimal APPROVAL_FREE_DAILY_THRESHOLD = new BigDecimal("10000");

    private BigDecimal executedToday = BigDecimal.ZERO;

    public void recordExecutedTransfer(BigDecimal amount) {
        executedToday = executedToday.add(amount);
    }

    public Transfer issueTransfer(BigDecimal amount) {
        BigDecimal dailyTotal = executedToday.add(amount);
        if (dailyTotal.compareTo(APPROVAL_FREE_DAILY_THRESHOLD) > 0) {
            return new Transfer(TransferStatus.PENDING_APPROVAL);
        }
        return new Transfer(TransferStatus.EXECUTED);
    }
}
