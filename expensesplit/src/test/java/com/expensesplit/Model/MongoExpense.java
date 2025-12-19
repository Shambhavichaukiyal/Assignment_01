package com.expensesplit.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Document(collection = "expenses")
public class MongoExpense {
    @Id
    private String expenseId;
    private Long groupId;
    private Long payerId;
    private BigDecimal amount;
    private String splitType; // "equal", "exact", "percentage"
    private Map<Long, BigDecimal> splits;
    private String description;
    private LocalDateTime createdAt;

    // constructors, getters, setters
    public MongoExpense() {
    }

    // getters and setters
    public String getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(String expenseId) {
        this.expenseId = expenseId;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public Long getPayerId() {
        return payerId;
    }

    public void setPayerId(Long payerId) {
        this.payerId = payerId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getSplitType() {
        return splitType;
    }

    public void setSplitType(String splitType) {
        this.splitType = splitType;
    }

    public Map<Long, BigDecimal> getSplits() {
        return splits;
    }

    public void setSplits(Map<Long, BigDecimal> splits) {
        this.splits = splits;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
