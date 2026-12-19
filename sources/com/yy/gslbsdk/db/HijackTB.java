package com.yy.gslbsdk.db;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class HijackTB implements Serializable {
    private static final long serialVersionUID = 1349183969932437646L;
    private String dnsip;
    private String hip;
    private String host;
    private int id;
    private int nt;
    private String uip;

    public HijackTB() {
        this.id = -1;
        this.nt = -1;
    }

    public String getDnsip() {
        return this.dnsip;
    }

    public String getHip() {
        return this.hip;
    }

    public String getHost() {
        return this.host;
    }

    public int getId() {
        return this.id;
    }

    public int getNt() {
        return this.nt;
    }

    public String getUip() {
        return this.uip;
    }

    public void setDnsip(String r1) {
        this.dnsip = r1;
    }

    public void setHip(String r1) {
        this.hip = r1;
    }

    public void setHost(String r1) {
        this.host = r1;
    }

    public void setId(int r1) {
        this.id = r1;
    }

    public void setNt(int r1) {
        this.nt = r1;
    }

    public void setUip(String r1) {
        this.uip = r1;
    }
}
