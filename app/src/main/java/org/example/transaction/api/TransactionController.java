package org.example.transaction.api;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Post;
import jakarta.inject.Inject;
import org.example.transaction.service.impl.TransactionServiceImpl;
import org.example.transaction.domain.WithdrawRequest;

import java.math.BigDecimal;

/**
 * REST Controller for transaction operations using Micronaut.
 * In Java 21, each request is handled by a lightweight Virtual Thread,
 * allowing for high-throughput I/O operations.
 */
@Controller("/api/transactions")
public class TransactionController {

    private final TransactionServiceImpl transactionService;

    @Inject
    public TransactionController(TransactionServiceImpl transactionService) {
        this.transactionService = transactionService;
    }

    @Get("/health")
    public HttpResponse<String> healthCheck() {
        return HttpResponse.ok("Transaction Service is up and running");
    }

    @Get("/{accountId}/balance")
    public HttpResponse<BigDecimal> getBalance(Long accountId) {
        BigDecimal balance = transactionService.getAccountBalance(accountId);
        if (balance == null) {
            return HttpResponse.notFound();
        }
        return HttpResponse.ok(balance);
    }

    @Post("/withdraw")
    public HttpResponse<String> withdraw(@Body WithdrawRequest request) {
        // In Java 21, this request is handled by a lightweight Virtual Thread,
        // allowing for high-throughput I/O operations.
        transactionService.processWithdrawal(request.accountId(), request.amount());
        return HttpResponse.ok("Transaction processed successfully");
    }
}

