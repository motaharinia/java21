package org.example.account.domain;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a database record for an account.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountRecord {
    private Long id;
    private BigDecimal balance;
    private Long version;
}

