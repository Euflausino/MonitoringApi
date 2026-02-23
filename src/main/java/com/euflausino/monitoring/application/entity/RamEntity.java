package com.euflausino.monitoring.application.entity;

import java.time.LocalDateTime;

public class RamEntity {

    private String id;
    private Long total;
    private Long free;
    private Long swapTotal;
    private Long swapUsed;
    private LocalDateTime timestamp;

    public RamEntity(String id, Long total, Long free, Long swapTotal, Long swapUsed,  LocalDateTime timestamp) {
        this.id = id;
        this.total = total;
        this.free = free;
        this.swapTotal = swapTotal;
        this.swapUsed = swapUsed;
        this.timestamp = timestamp;
    }

    public RamEntity() {
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public Long getFree() {
        return free;
    }

    public void setFree(Long free) {
        this.free = free;
    }

    public Long getSwapTotal() {
        return swapTotal;
    }

    public void setSwapTotal(Long swapTotal) {
        this.swapTotal = swapTotal;
    }

    public Long getSwapUsed() {
        return swapUsed;
    }

    public void setSwapUsed(Long swapUsed) {
        this.swapUsed = swapUsed;
    }
}
