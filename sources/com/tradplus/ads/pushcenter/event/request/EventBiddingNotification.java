package com.tradplus.ads.pushcenter.event.request;

import android.content.Context;
import com.tradplus.ads.pushcenter.reqeust.BaseRequest;

/* JADX INFO: loaded from: classes4.dex */
public class EventBiddingNotification extends BaseRequest {
    private String PID;
    private String adsource;
    private int apid;
    private String as;
    private String asu;
    private String ec;
    private String lc;
    private String requestid;

    public EventBiddingNotification(Context r1, String r2) {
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

    public String getEc() {
        return this.ec;
    }

    public String getLc() {
        return this.lc;
    }

    public String getPID() {
        return this.PID;
    }

    public String getRequestid() {
        return this.requestid;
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

    public void setEc(String r1) {
        this.ec = r1;
    }

    public void setLc(String r1) {
        this.lc = r1;
    }

    public void setPID(String r1) {
        this.PID = r1;
    }

    public void setRequestid(String r1) {
        this.requestid = r1;
    }
}
