package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class ReadyRequest extends BaseRequest {
    private String PID;
    private String adsource;
    private int apid;
    private String as;
    private String asu;
    private String iar;
    private String lt;
    private String requestId;
    private String scid;

    public ReadyRequest(Context r1, String r2) {
        super(r1, r2);
    }

    public String getAdsource() {
        return this.adsource;
    }

    public int getApid() {
        return this.apid;
    }

    public String getAs() {
        return this.as;
    }

    public String getAsu() {
        return this.asu;
    }

    public String getIar() {
        return this.iar;
    }

    public String getLt() {
        return this.lt;
    }

    public String getPID() {
        return this.PID;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getScid() {
        return this.scid;
    }

    public void setAdsource(String r1) {
        this.adsource = r1;
    }

    public void setApid(int r1) {
        this.apid = r1;
    }

    public void setAs(String r1) {
        this.as = r1;
    }

    public void setAsu(String r1) {
        this.asu = r1;
    }

    public void setIar(String r1) {
        this.iar = r1;
    }

    public void setLt(String r1) {
        this.lt = r1;
    }

    public void setPID(String r1) {
        this.PID = r1;
    }

    public void setRequestId(String r1) {
        this.requestId = r1;
    }

    public void setScid(String r1) {
        this.scid = r1;
    }
}
