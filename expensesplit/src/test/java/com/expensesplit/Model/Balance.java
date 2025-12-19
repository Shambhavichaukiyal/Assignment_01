package com.expensesplit.Model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "balances")
@IdClass(BalanceId.class)
public class Balance {
    @Id
    @Column(name = "from_user_id")
    private Long fromUserId;

    @Id
    @Column(name = "to_user_id")
    private Long toUserId;

    @Id
    @Column(name = "group_id")
    private Long groupId;

    private BigDecimal amount;

    // constructors, getters, setters
    public Balance() {
    }

    public Balance(Long fromUserId, Long toUserId, Long groupId, BigDecimal amount) {
        this.fromUserId = fromUserId;
        this.toUserId = toUserId;
        this.groupId = groupId;
        this.amount = amount;
    }

    // getters and setters
    public Long getFromUserId() {
        return fromUserId;
    }

    public void setFromUserId(Long fromUserId) {
        this.fromUserId = fromUserId;
    }

    public Long getToUserId() {
        return toUserId;
    }

    public void setToUserId(Long toUserId) {
        this.toUserId = toUserId;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
