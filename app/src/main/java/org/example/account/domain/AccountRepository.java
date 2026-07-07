package org.example.account.domain;

import java.math.BigDecimal;

public interface AccountRepository {
    AccountRecord getAccount(long accountId);
    int updateBalance(long accountId, BigDecimal amount, long version);

}
