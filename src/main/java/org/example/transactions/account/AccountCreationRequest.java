package org.example.transactions.account;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AccountCreationRequest {

    private String documentNumber;

    public AccountCreationRequest(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    @JsonProperty("document_number")
    public String getDocumentNumber() {
        return documentNumber;
    }
}
