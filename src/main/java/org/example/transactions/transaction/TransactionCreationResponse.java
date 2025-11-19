package org.example.transactions.transaction;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.example.transactions.OperationType;

public class TransactionCreationResponse {

    private Integer transactionId;
    private Integer accountId;
    private Integer operationTypeId;
    private Double amount;

    public TransactionCreationResponse(Integer transactionId,
                                       Integer accountId,
                                       OperationType operationType,
                                       Double amount) {
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.operationTypeId = operationType != null ? operationType.getId() : null;
        this.amount = amount;
    }

    @JsonProperty("transaction_id")
    public Integer getTransactionId() {
        return transactionId;
    }

    @JsonProperty("account_id")
    public Integer getAccountId() {
        return accountId;
    }

    @JsonProperty("operation_type_id")
    public Integer getOperationTypeId() {
        return operationTypeId;
    }

    @JsonProperty("amount")
    public Double getAmount() {
        return amount;
    }
}