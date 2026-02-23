package com.euflausino.monitoring.adapter.output.ram;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class RamEntityJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private Long total;
    private Long free;
    private Long swapTotal;
    private Long swapUsed;
    private LocalDateTime timestamp = LocalDateTime.now();

    public RamEntityJpa(String id, Long total, Long free, Long swapTotal, Long swapUsed) {
        this.id = id;
        this.total = total;
        this.free = free;
        this.swapTotal = swapTotal;
        this.swapUsed = swapUsed;
        this.timestamp = LocalDateTime.now();
    }

    public RamEntityJpa() {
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
