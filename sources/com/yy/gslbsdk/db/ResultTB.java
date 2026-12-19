package com.yy.gslbsdk.db;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class ResultTB implements Serializable, Cloneable {
    private static final long serialVersionUID = -3157206435418951459L;
    private String cmd;
    private long endTime;
    private String host;
    private int id;
    private String ip;
    private String network;
    private String serverId;
    private String serverIp;
    public String[] serverIpList;
    private int source;
    private int ttl;
    private String uip;
    private long updateTime;
    private String view;

    public ResultTB() {
        this.id = -1;
        this.ttl = -1;
        this.endTime = -1;
        this.updateTime = -1;
        this.serverIp = "";
        this.serverId = "";
        this.serverIpList = new String[0];
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public String getCmd() {
        return this.cmd;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public String getHost() {
        return this.host;
    }

    public int getId() {
        return this.id;
    }

    public String getIp() {
        return this.ip;
    }

    public String getNetwork() {
        return this.network;
    }

    public String getServerId() {
        return this.serverId;
    }

    public String getServerIp() {
        return this.serverIp;
    }

    public String[] getServerIpList() {
        return this.serverIpList;
    }

    public int getSource() {
        return this.source;
    }

    public int getTtl() {
        return this.ttl;
    }

    public String getUip() {
        return this.uip;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getView() {
        return this.view;
    }

    public void setCmd(String r1) {
        this.cmd = r1;
    }

    public void setEndTime(long r1) {
        this.endTime = r1;
    }

    public void setHost(String r1) {
        this.host = r1;
    }

    public void setId(int r1) {
        this.id = r1;
    }

    public void setIp(String r1) {
        this.ip = r1;
    }

    public void setNetwork(String r1) {
        this.network = r1;
    }

    public void setServerId(String r1) {
        this.serverId = r1;
    }

    public void setServerIp(String r1) {
        this.serverIp = r1;
    }

    public void setServerIpList(String[] r1) {
        this.serverIpList = r1;
    }

    public void setSource(int r1) {
        this.source = r1;
    }

    public void setTtl(int r1) {
        this.ttl = r1;
    }

    public void setUip(String r1) {
        this.uip = r1;
    }

    public void setUpdateTime(long r1) {
        this.updateTime = r1;
    }

    public void setView(String r1) {
        this.view = r1;
    }
}
