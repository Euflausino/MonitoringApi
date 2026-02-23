package com.euflausino.monitoring.adapter.output.rede;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class RedeEntityJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String interfaceRede;
    private String ip;
    private Long upload;
    private Long download;
    private LocalDateTime timestamp;

    public RedeEntityJpa(String id, String interfaceRede, String ip, Long upload, Long download) {
        this.id = id;
        this.interfaceRede = interfaceRede;
        this.ip = ip;
        this.upload = upload;
        this.download = download;
        this.timestamp = LocalDateTime.now();
    }

    public RedeEntityJpa() {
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

    public String getInterfaceRede() {
        return interfaceRede;
    }

    public void setInterfaceRede(String interfaceRede) {
        this.interfaceRede = interfaceRede;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public Long getUpload() {
        return upload;
    }

    public void setUpload(Long upload) {
        this.upload = upload;
    }

    public Long getDownload() {
        return download;
    }

    public void setDownload(Long download) {
        this.download = download;
    }

}
