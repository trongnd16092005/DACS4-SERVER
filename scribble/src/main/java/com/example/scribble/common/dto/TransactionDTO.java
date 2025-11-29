package com.example.scribble.common.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class TransactionDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private int transactionId;
    private int userId;
    private Integer bookId;           // optional: liên quan đến sách (nếu có)
    private double amount;
    private String currency;         // e.g. "USD", "VND"
    private String status;           // e.g. "pending", "completed", "failed", "refunded"
    private String paymentMethod;    // e.g. "stripe", "paypal", "momo"
    private String reference;        // payment gateway reference / transaction code
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt; // optional

    public TransactionDTO() {}

    public TransactionDTO(int transactionId, int userId, Integer bookId, double amount, String currency,
                          String status, String paymentMethod, String reference,
                          LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.transactionId = transactionId;
        this.userId = userId;
        this.bookId = bookId;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.reference = reference;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters / Setters
    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int transactionId) { this.transactionId = transactionId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public Integer getBookId() { return bookId; }
    public void setBookId(Integer bookId) { this.bookId = bookId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "TransactionDTO{" +
                "transactionId=" + transactionId +
                ", userId=" + userId +
                ", bookId=" + bookId +
                ", amount=" + amount +
                ", currency='" + currency + '\'' +
                ", status='" + status + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", reference='" + reference + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        TransactionDTO that = (TransactionDTO) o;
        return transactionId == that.transactionId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(transactionId);
    }
}
