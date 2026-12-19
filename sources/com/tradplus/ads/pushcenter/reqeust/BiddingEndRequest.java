package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class BiddingEndRequest extends BaseRequest {
    private String PID;
    private String adsource;
    private int apid;
    private String as;
    private String asu;
    private String bi;
    private String bidfloor;
    private String bt;
    private String ec;
    private String ecpm;
    private String emsg;
    private String nbr;
    private String requestId;
    private String rt;

    public BiddingEndRequest(Context r1, String r2) {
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

    public String getBi() {
        return this.bi;
    }

    public String getBidfloor() {
        return this.bidfloor;
    }

    public String getBt() {
        return this.bt;
    }

    public String getEc() {
        return this.ec;
    }

    public String getEcpm() {
        return this.ecpm;
    }

    public String getEmsg() {
        return this.emsg;
    }

    public String getNbr() {
        return this.nbr;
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

    public void setBi(String r1) {
        this.bi = r1;
    }

    public void setBidfloor(String r1) {
        this.bidfloor = r1;
    }

    public void setBt(String r1) {
        this.bt = r1;
    }

    public void setEc(String r1) {
        this.ec = r1;
    }

    public void setEcpm(String r1) {
        this.ecpm = r1;
    }

    public void setEmsg(String r1) {
        this.emsg = r1;
    }

    public void setNbr(String r1) {
        this.nbr = r1;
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
