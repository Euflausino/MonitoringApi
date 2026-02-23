package com.euflausino.monitoring.adapter.output.cpu;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class CpuEntityJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private Integer coreFisica;
    private Integer coreLogica;
    private Double cpuUsage;
    private LocalDateTime timestamp;

    public CpuEntityJpa(String id, Integer coreFisica, Integer coreLogica, Double cpuUsage) {
        this.id = id;
        this.coreFisica = coreFisica;
        this.coreLogica = coreLogica;
        this.cpuUsage = cpuUsage;
        this.timestamp = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public CpuEntityJpa() {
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
