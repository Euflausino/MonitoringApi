package com.euflausino.monitoring.application.entity;

import java.time.LocalDateTime;

public class OSEntity {

    private String id;
    private String system;
    private LocalDateTime timestamp;

    public OSEntity(String id,String system, LocalDateTime timestamp) {
        this.id = id;
        this.system = system;
        this.timestamp = timestamp;
    }

    public OSEntity() {
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSystem() {
        return system;
    }

    public void setSystem(String system) {
        this.system = system;
    }
}
