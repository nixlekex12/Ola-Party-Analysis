package com.yy.gslbsdk.db;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class ServerTB implements Serializable {
    private static final long serialVersionUID = 5363924125145918963L;
    private int id;
    private String ip;
    private int isp;
    private int ver;

    public ServerTB() {
        this.id = -1;
        this.isp = -1;
        this.ver = -1;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L18:
        return false;
    L8:
        if (getClass() != r4.getClass()) goto L18;
        ServerTB r5 = (ServerTB) r4;
        if (this.isp == r5.isp) goto L14;
        return false;
    L14:
        if (this.ver == r5.ver) goto L17;
        return false;
    L17:
        return this.ip.equals(r5.ip);
    }

    public int getId() {
        return this.id;
    }

    public String getIp() {
        return this.ip;
    }

    public int getIsp() {
        return this.isp;
    }

    public int getVer() {
        return this.ver;
    }

    public int hashCode() {
        return (((this.isp * 31) + this.ip.hashCode()) * 31) + this.ver;
    }

    public void setId(int r1) {
        this.id = r1;
    }

    public void setIp(String r1) {
        this.ip = r1;
    }

    public void setIsp(int r1) {
        this.isp = r1;
    }

    public void setVer(int r1) {
        this.ver = r1;
    }

    public String toString() {
        return this.ip + "-" + this.isp + "-" + this.ver;
    }
}
