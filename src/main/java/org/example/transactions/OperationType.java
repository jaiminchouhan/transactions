package org.example.transactions;

public enum OperationType {
    PURCHASE(1, "PURCHASE"),
    INSTALLMENT_PURCHASE(2, "INSTALLMENT PURCHASE"),
    WITHDRAWAL(3, "WITHDRAWAL"),
    PAYMENT(4, "PAYMENT");

    private final int id;
    private final String description;

    OperationType(int id, String description) {
        this.id = id;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public static OperationType fromId(int id) {
        for (OperationType type : values()) {
            if (type.id == id) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid OperationType id: " + id);
    }
}
