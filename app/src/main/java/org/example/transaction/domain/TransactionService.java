package org.example.transaction.domain;

import java.math.BigDecimal;

public interface TransactionService {
    void processWithdrawal(Long accountId, BigDecimal amount);
}
