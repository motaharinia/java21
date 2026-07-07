package org.example.transaction.domain;

import java.math.BigDecimal;

public interface TransactionService {
    BigDecimal getAccountBalance(Long accountId);
    void processWithdrawal(Long accountId, BigDecimal amount);
}
