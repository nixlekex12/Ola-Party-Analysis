package com.yy.gslbsdk.db;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class DelayTB implements Serializable {
    private static final long serialVersionUID = 1349183969932437646L;
    private long delay;
    private String host;
    private int id;
    private String ip;

    public DelayTB() {
        this.id = -1;
        this.delay = -1;
    }

    public long getDelay() {
        return this.delay;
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

    public void setDelay(long r1) {
        this.delay = r1;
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
}
