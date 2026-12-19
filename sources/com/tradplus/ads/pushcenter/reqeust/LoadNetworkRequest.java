package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;
import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class LoadNetworkRequest extends BaseRequest {
    private String PID;
    private String adsource;
    private int apid;
    private String as;
    private String as_ver;
    private String asu;
    private String ec;
    private String emsg;
    private String fill;
    private String lt;
    private String requestId;

    public LoadNetworkRequest(Context r1, String r2) {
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

    public String getAs_ver() {
        return this.as_ver;
    }

    public String getAsu() {
        return this.asu;
    }

    public String getEc() {
        return this.ec;
    }

    public String getEmsg() {
        return this.emsg;
    }

    public String getFill() {
        return this.fill;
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

    public void resetUUID() {
        setSuuid(UUID.randomUUID().toString());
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

    public void setAs_ver(String r1) {
        this.as_ver = r1;
    }

    public void setAsu(String r1) {
        this.asu = r1;
    }

    public void setEc(String r1) {
        this.ec = r1;
    }

    public void setEmsg(String r1) {
        this.emsg = r1;
    }

    public void setFill(String r1) {
        this.fill = r1;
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
}
