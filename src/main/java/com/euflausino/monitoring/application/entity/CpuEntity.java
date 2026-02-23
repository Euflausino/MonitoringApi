package com.euflausino.monitoring.application.entity;

import java.time.LocalDateTime;

public class CpuEntity {

    private String id;
    private Integer coreFisica;
    private Integer coreLogica;
    private Double cpuUsage;
    private LocalDateTime timestamp;

    public CpuEntity(String id,Integer coreFisica, Integer coreLogica, Double cpuUsage,  LocalDateTime timestamp) {
        this.id = id;
        this.coreFisica = coreFisica;
        this.coreLogica = coreLogica;
        this.cpuUsage = cpuUsage;
        this.timestamp = timestamp;
    }

    public CpuEntity() {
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

    public Integer getCoreFisica() {
        return coreFisica;
    }

    public void setCoreFisica(Integer coreFisica) {
        this.coreFisica = coreFisica;
    }

    public Integer getCoreLogica() {
        return coreLogica;
    }

    public void setCoreLogica(Integer coreLogica) {
        this.coreLogica = coreLogica;
    }

    public Double getCpuUsage() {
        return cpuUsage;
    }

    public void setCpuUsage(Double cpuUsage) {
        this.cpuUsage = cpuUsage;
    }
}
