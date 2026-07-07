package org.example.transaction.service.impl;

import io.micronaut.context.annotation.Primary;
import jakarta.inject.Singleton;
import org.example.account.domain.AccountRecord;
import org.example.transaction.domain.TransactionService;
import org.example.transaction.exception.InsufficientFundsException;
import org.example.account.repository.jooq.JooqAccountRepository;

import java.math.BigDecimal;

/**
 * Service for handling transaction processing using Micronaut.
 * Uses JOOQ via the AccountRepository for data access.
 */
@Primary
@Singleton
public class TransactionServiceImpl implements TransactionService {

    private final JooqAccountRepository accountRepository;

    public TransactionServiceImpl(JooqAccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public BigDecimal getAccountBalance(Long accountId) {
        return accountRepository.getBalance(accountId);
    }

    /**
     * Processes a withdrawal transaction with optimistic locking.
     * In Java 21, this can be handled by lightweight Virtual Threads for better throughput.
     */
    @Override
    public void processWithdrawal(Long accountId, BigDecimal amount) {
        // Gets the account and version
        AccountRecord account = accountRepository.getAccount(accountId);
        Long currentVersion = account.getVersion();

        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException("Balance too low");
        }

        // Update balance with optimistic locking using version field
        int updatedRows = accountRepository.updateBalance(accountId, amount, currentVersion);

        if (updatedRows == 0) {
            throw new InsufficientFundsException("Account was updated by another transaction. Please retry.");
        }

        // Additional business logic like logging or notifying the user
    }
}

