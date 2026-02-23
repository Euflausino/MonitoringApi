package com.euflausino.monitoring.adapter.output.gpu;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


import java.time.LocalDateTime;

@Entity
public class GpuEntityJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String gpuName;
    private Long vramSize;
    private LocalDateTime timestamp;

    public GpuEntityJpa(String id,String gpuName, Long vramSize) {
        this.id = id;
        this.gpuName = gpuName;
        this.vramSize = vramSize;
        this.timestamp = LocalDateTime.now();
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public GpuEntityJpa() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGpuName() {
        return gpuName;
    }

    public void setGpuName(String gpuName) {
        this.gpuName = gpuName;
    }

    public Long getVramSize() {
        return vramSize;
    }

    public void setVramSize(Long vramSize) {
        this.vramSize = vramSize;
    }

}
