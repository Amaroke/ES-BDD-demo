package com.bank.transfer;

import java.math.BigDecimal;

public record Transfer(BigDecimal amount, TransferStatus status) {
}
