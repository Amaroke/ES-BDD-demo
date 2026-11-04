package com.banque.virement;

import java.math.BigDecimal;

public record Transfer(BigDecimal amount, TransferStatus status) {
}
