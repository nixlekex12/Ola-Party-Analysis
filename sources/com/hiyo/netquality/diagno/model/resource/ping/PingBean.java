package com.hiyo.netquality.diagno.model.resource.ping;

import androidx.annotation.Keep;
import com.hiyo.netquality.diagno.tester.BaseTestResult;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class PingBean extends BaseTestResult {
    private int allTime;
    private String domain;
    private String ip;
    private float lossRate;
    private int receive;
    private float rttAvg;
    private float rttMDev;
    private float rttMax;
    private float rttMin;
    private int transmitted;
    private int ttl;

    public PingBean() {
        super(false);
        this.domain = "*";
        this.ip = "*";
    }

    public int getAllTime() {
        return this.allTime;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getIp() {
        return this.ip;
    }

    public float getLossRate() {
        return this.lossRate;
    }

    public int getReceive() {
        return this.receive;
    }

    public float getRttAvg() {
        return this.rttAvg;
    }

    public float getRttMDev() {
        return this.rttMDev;
    }

    public float getRttMax() {
        return this.rttMax;
    }

    public float getRttMin() {
        return this.rttMin;
    }

    public int getTransmitted() {
        return this.transmitted;
    }

    public int getTtl() {
        return this.ttl;
    }

    public void setAllTime(int r1) {
        this.allTime = r1;
    }

    public void setDomain(String r1) {
        this.domain = r1;
    }

    public void setIp(String r1) {
        this.ip = r1;
    }

    public void setLossRate(float r1) {
        this.lossRate = r1;
    }

    public void setReceive(int r1) {
        this.receive = r1;
    }

    public void setRttAvg(float r1) {
        this.rttAvg = r1;
    }

    public void setRttMDev(float r1) {
        this.rttMDev = r1;
    }

    public void setRttMax(float r1) {
        this.rttMax = r1;
    }

    public void setRttMin(float r1) {
        this.rttMin = r1;
    }

    public void setTransmitted(int r1) {
        this.transmitted = r1;
    }

    public void setTtl(int r1) {
        this.ttl = r1;
    }

    public String toString() {
        return "PingBean{domain='" + this.domain + "', ip='" + this.ip + "', lossRate=" + this.lossRate + ", receive=" + this.receive + ", rttAvg=" + this.rttAvg + ", rttMDev=" + this.rttMDev + ", rttMax=" + this.rttMax + ", rttMin=" + this.rttMin + ", ttl=" + this.ttl + ", transmitted=" + this.transmitted + ", allTime=" + this.allTime + '}';
    }
}
