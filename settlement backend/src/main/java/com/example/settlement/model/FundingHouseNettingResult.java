package com.example.settlement.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "fund_house_netting_result")
public class FundingHouseNettingResult implements SettlementInstruction {

    /* ---------- Primary Key ---------- */
    @Id
    @Column(name = "fund_house_id")
    private Long fundHouseId;

    /* ---------- Netting Columns ---------- */
    @Column(name = "settlement_date")
    private LocalDate settlementDate;

    @Column(name = "net_amount")
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private Type type;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status;

    /* ---------- Additional Columns ---------- */
    @Column(name = "nsece_id")
    private Long nseceId;

    @Column(name = "broker_node_id")
    private String brokerNodeId;

    @Column(name = "lease_id")
    private String leaseId;

    @Column(name = "lease_expiry")
    private LocalDateTime leaseExpiry;

    /* ---------- Interface implementations ---------- */

    /**
     * Settlement worker ID
     * Logical ID = fundHouseId
     */
    @Override
    @Transient
    public Long getId() {
        return fundHouseId;
    }

    @Override
    public Type getType() {
        return type;
    }

    @Override
    public BigDecimal getAmount() {
        return amount;
    }

    @Override
    public Long getNseceId() {
        return nseceId;
    }

    @Override
    public Long getParticipantId() {
        return fundHouseId;
    }

    @Override
    @Transient
    public ParticipantType getParticipantType() {
        return ParticipantType.FUND_HOUSE;
    }

    @Override
    public Status getStatus() {
        return status;
    }

    /* ---------- Required setters ---------- */

    @Override
    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public void setBrokerNodeId(String brokerNodeId) {
        this.brokerNodeId = brokerNodeId;
    }

    @Override
    public void setLeaseId(String leaseId) {
        this.leaseId = leaseId;
    }

    @Override
    public void setLeaseExpiry(LocalDateTime leaseExpiry) {
        this.leaseExpiry = leaseExpiry;
    }

    /* ---------- Other setters ---------- */

    public void setFundHouseId(Long fundHouseId) {
        this.fundHouseId = fundHouseId;
    }

    public void setSettlementDate(LocalDate settlementDate) {
        this.settlementDate = settlementDate;
    }

    public LocalDate getSettlementDate() {
        return settlementDate;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setNseceId(Long nseceId) {
        this.nseceId = nseceId;
    }

    /* ---------- enums ---------- */
    public enum Type { PAY_IN, PAY_OUT }
    public enum Status { NETTED, INITIATED, SETTLED, FAILED }
}
