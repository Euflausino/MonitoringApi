package com.euflausino.monitoring.adapter.output.disco;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class DiscoEntityJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String disco;
    private Long totalSpace;
    private Long freeSpace;
    private Long read;
    private Long write;
    private LocalDateTime timestamp;

    public DiscoEntityJpa(String id, String disco, Long totalSpace, Long freeSpace, Long read, Long write) {
        this.id = id;
        this.disco = disco;
        this.totalSpace = totalSpace;
        this.freeSpace = freeSpace;
        this.read = read;
        this.write = write;
        this.timestamp = LocalDateTime.now();
    }

    public DiscoEntityJpa() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDisco() {
        return disco;
    }

    public void setDisco(String disco) {
        this.disco = disco;
    }

    public Long getTotalSpace() {
        return totalSpace;
    }

    public void setTotalSpace(Long totalSpace) {
        this.totalSpace = totalSpace;
    }

    public Long getFreeSpace() {
        return freeSpace;
    }

    public void setFreeSpace(Long freeSpace) {
        this.freeSpace = freeSpace;
    }

    public Long getRead() {
        return read;
    }

    public void setRead(Long read) {
        this.read = read;
    }

    public Long getWrite() {
        return write;
    }

    public void setWrite(Long write) {
        this.write = write;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

}
