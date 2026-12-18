package com.letswakeup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Entity
@Table(name = "wake_up_logs")
public class WakeUpLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "item_id", nullable = false)
    private BathroomItem item;

    @Column(name = "scheduled_time", nullable = false)
    private LocalDateTime scheduledTime;

    @Column(name = "dismissed_time")
    private LocalDateTime dismissedTime;

    @Column(nullable = false)
    private int attempts = 0;

    @Enumerated(EnumType.STRING)
    @Column(name = "dismiss_method", nullable = false, length = 30)
    private DismissMethod dismissMethod;

    @Column(name = "ai_confidence", precision = 4, scale = 3)
    private BigDecimal aiConfidence;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected WakeUpLog() {
    }

    public WakeUpLog(User user, BathroomItem item, LocalDateTime scheduledTime, DismissMethod dismissMethod) {
        this.user = user;
        this.item = item;
        this.scheduledTime = scheduledTime;
        this.dismissMethod = dismissMethod;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now(ZoneOffset.UTC);
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public BathroomItem getItem() {
        return item;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public LocalDateTime getDismissedTime() {
        return dismissedTime;
    }

    public void setDismissedTime(LocalDateTime dismissedTime) {
        this.dismissedTime = dismissedTime;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public DismissMethod getDismissMethod() {
        return dismissMethod;
    }

    public void setDismissMethod(DismissMethod dismissMethod) {
        this.dismissMethod = dismissMethod;
    }

    public BigDecimal getAiConfidence() {
        return aiConfidence;
    }

    public void setAiConfidence(BigDecimal aiConfidence) {
        this.aiConfidence = aiConfidence;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public enum DismissMethod {
        AI_VERIFIED,
        FALLBACK_MATH,
        FALLBACK_HOLD,
        MANUAL_TEST
    }
}
