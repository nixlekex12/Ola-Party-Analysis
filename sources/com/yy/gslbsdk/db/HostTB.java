package com.yy.gslbsdk.db;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class HostTB implements Serializable {
    private static final long serialVersionUID = -2142662150610590774L;
    private String host;
    private int id;
    private long insertTime;
    private int isPre;

    public HostTB() {
        this.id = -1;
        this.isPre = -1;
        this.insertTime = -1;
    }

    public String getHost() {
        return this.host;
    }

    public int getId() {
        return this.id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getIsPre() {
        return this.isPre;
    }

    public void setHost(String r1) {
        this.host = r1;
    }

    public void setId(int r1) {
        this.id = r1;
    }

    public void setInsertTime(long r1) {
        this.insertTime = r1;
    }

    public void setIsPre(int r1) {
        this.isPre = r1;
    }
}
