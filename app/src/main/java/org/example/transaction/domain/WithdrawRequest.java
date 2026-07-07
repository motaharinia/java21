package org.example.transaction.domain;

import java.math.BigDecimal;

/**
 * Request DTO for withdrawal transactions.
 * Using Java records for immutability and clean syntax.
 */
public record WithdrawRequest(Long accountId, BigDecimal amount) {}

