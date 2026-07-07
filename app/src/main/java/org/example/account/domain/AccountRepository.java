package org.example.account.domain;

import java.math.BigDecimal;

public interface AccountRepository {
    BigDecimal getBalance(long accountId);
    AccountRecord getAccount(long accountId);
    int updateBalance(long accountId, BigDecimal amount, long version);

}
