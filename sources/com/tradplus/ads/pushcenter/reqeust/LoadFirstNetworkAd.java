package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class LoadFirstNetworkAd extends BaseRequest {
    private String PID;
    private String adsource;
    private int apid;
    private String as;
    private String asu;
    private String lt;
    private String requestId;
    private String rt;

    public LoadFirstNetworkAd(Context r1, String r2) {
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

    public String getLt() {
        return this.lt;
    }

    public String getPID() {
        return this.PID;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getRt() {
        return this.rt;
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

    public void setLt(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        r4 = "0";
    L5:
        this.lt = Math.abs(Long.parseLong(r4)) + "";
    }

    public void setPID(String r1) {
        this.PID = r1;
    }

    public void setRequestId(String r1) {
        this.requestId = r1;
    }

    public void setRt(String r1) {
        this.rt = r1;
    }
}
