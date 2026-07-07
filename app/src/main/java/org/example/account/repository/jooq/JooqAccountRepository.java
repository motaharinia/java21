package org.example.account.repository.jooq;

import jakarta.inject.Singleton;
import java.math.BigDecimal;

import org.example.account.domain.AccountRecord;
import org.example.account.domain.AccountRepository;
import org.jooq.DSLContext;

import static org.example.db.generated.tables.Accounts.ACCOUNTS;


/**
 * Repository for Account data access using JOOQ and Micronaut.
 * Note: In a real application, use JOOQ's code generator to generate table classes from your database schema.
 */
@Singleton
public class JooqAccountRepository implements AccountRepository {

    private final DSLContext dsl;

    public JooqAccountRepository(DSLContext dsl) {
        this.dsl = dsl;
    }

    @Override
    public BigDecimal getBalance(long accountId) {
        return dsl.select(ACCOUNTS.BALANCE)
                .from(ACCOUNTS)
                .where(ACCOUNTS.ID.eq(accountId))
                .fetchOneInto(BigDecimal.class);
    }

    /**
     * Retrieves an account by ID.
     * This is a placeholder implementation - would use generated JOOQ table classes in production.
     */
    @Override
    public AccountRecord getAccount(long accountId) {
         return dsl.selectFrom(ACCOUNTS)
                 .where(ACCOUNTS.ID.eq(accountId))
                 .fetchOneInto(AccountRecord.class);
    }

    /**
     * Updates account balance with optimistic locking using version field.
     */
    @Override
    public int updateBalance(long accountId, BigDecimal amount, long version) {
        // In a real application, you would use:
         return dsl.update(ACCOUNTS)
                 .set(ACCOUNTS.BALANCE, ACCOUNTS.BALANCE.minus(amount))
                 .set(ACCOUNTS.VERSION, ACCOUNTS.VERSION.plus(1))
                 .where(ACCOUNTS.ID.eq(accountId))
                 .and(ACCOUNTS.VERSION.eq(version))
                 .and(ACCOUNTS.BALANCE.greaterOrEqual(amount))
                 .execute();
    }


}

