package org.example.transactions.transaction;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TransactionCreationRequest {

    private String accountId;
    private String operationTypeId;
    private String amount;

    public TransactionCreationRequest(String accountId,
                                      String operationTypeId,
                                      String amount) {
        this.accountId = accountId;
        this.operationTypeId = operationTypeId;
        this.amount = amount;
    }

    @JsonProperty("account_id")
    public String getAccountId() {
        return accountId;
    }

    @JsonProperty("operation_type_id")
    public String getOperationTypeId() {
        return operationTypeId;
    }

    @JsonProperty("amount")
    public String getAmount() {
        return amount;
    }
}
