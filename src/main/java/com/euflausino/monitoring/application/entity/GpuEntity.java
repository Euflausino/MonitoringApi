package com.euflausino.monitoring.application.entity;


import java.time.LocalDateTime;

public class GpuEntity {

    private String id;
    private String gpuName;
    private Long vramSize;
    private LocalDateTime timestamp;

    public GpuEntity(String id,String gpuName, Long vramSize, LocalDateTime timestamp) {
        this.id = id;
        this.gpuName = gpuName;
        this.vramSize = vramSize;
        this.timestamp = timestamp;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public GpuEntity() {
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
