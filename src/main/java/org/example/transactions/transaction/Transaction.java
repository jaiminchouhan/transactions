package org.example.transactions.transaction;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.example.transactions.OperationType;

import java.time.LocalDateTime;

public class Transaction {

    Integer transactionId;
    Integer accountId;
    OperationType operationType;
    Double amount;
    LocalDateTime eventDate;

    public Transaction(Integer transactionId,
                       Integer accountId,
                       OperationType operationType,
                       Double amount) {
        this.accountId = accountId;
        this.transactionId = transactionId;
        this.operationType = operationType;
        this.amount = amount;
        this.eventDate = LocalDateTime.now();
    }

    @JsonProperty("account_id")
    public Integer getAccountId() {
        return accountId;
    }

    public void setAccountId(Integer accountId) {
        this.accountId = accountId;
    }

    @JsonProperty("transaction_id")
    public Integer getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Integer transactionId) {
        this.transactionId = transactionId;
    }

    @JsonProperty("operation_type")
    public OperationType getOperationType() {
        return operationType;
    }

    public void setOperationType(OperationType operationType) {
        this.operationType = operationType;
    }

    @JsonProperty("amount")
    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}