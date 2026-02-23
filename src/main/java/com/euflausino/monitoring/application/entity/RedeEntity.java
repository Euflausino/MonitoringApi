package com.euflausino.monitoring.application.entity;

import java.time.LocalDateTime;

public class RedeEntity {

    private String id;
    private String interfaceRede;
    private String ip;
    private Long upload;
    private Long download;
    private LocalDateTime timestamp;

    public RedeEntity(String id, String interfaceRede, String ip, Long upload, Long download, LocalDateTime timestamp) {
        this.id = id;
        this.interfaceRede = interfaceRede;
        this.ip = ip;
        this.upload = upload;
        this.download = download;
        this.timestamp = timestamp;
    }

    public RedeEntity() {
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
