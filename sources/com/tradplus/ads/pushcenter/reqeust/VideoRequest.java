package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class VideoRequest extends BaseRequest {
    private String PID;
    private String adRequestId;
    private String adsource;
    private int apid;
    private String as;
    private String asu;
    private String custom_show_data;
    private String ec;
    private String ecpm;
    private String ecpm_cny;
    private String ecpm_precision;
    private String emsg;
    private String imp_currency;
    private String imp_ecpm;
    private String imp_precision;
    private String op;
    private String requestId;
    private String scid;
    private String uva_ecpm_range;

    public VideoRequest(Context r1, String r2) {
        super(r1, r2);
    }

    public String getAdRequestId() {
        return this.adRequestId;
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

    public String getCustom_show_data() {
        return this.custom_show_data;
    }

    public String getEc() {
        return this.ec;
    }

    public String getEcpm() {
        return this.ecpm;
    }

    public String getEcpm_cny() {
        return this.ecpm_cny;
    }

    public String getEcpm_precision() {
        return this.ecpm_precision;
    }

    public String getEmsg() {
        return this.emsg;
    }

    public String getImp_currency() {
        return this.imp_currency;
    }

    public String getImp_ecpm() {
        return this.imp_ecpm;
    }

    public String getImp_precision() {
        return this.imp_precision;
    }

    public String getOp() {
        return this.op;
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

    @Override // com.tradplus.ads.pushcenter.reqeust.BaseRequest
    public String getUva_ecpm_range() {
        return this.uva_ecpm_range;
    }

    public void setAdRequestId(String r1) {
        this.adRequestId = r1;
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

    public void setCustom_show_data(String r1) {
        this.custom_show_data = r1;
    }

    public void setEc(String r1) {
        this.ec = r1;
    }

    public void setEcpm(String r1) {
        this.ecpm = r1;
    }

    public void setEcpm_cny(String r1) {
        this.ecpm_cny = r1;
    }

    public void setEcpm_precision(String r1) {
        this.ecpm_precision = r1;
    }

    public void setEmsg(String r1) {
        this.emsg = r1;
    }

    public void setImp_currency(String r1) {
        this.imp_currency = r1;
    }

    public void setImp_ecpm(String r1) {
        this.imp_ecpm = r1;
    }

    public void setImp_precision(String r1) {
        this.imp_precision = r1;
    }

    public void setOp(String r1) {
        this.op = r1;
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

    @Override // com.tradplus.ads.pushcenter.reqeust.BaseRequest
    public void setUva_ecpm_range(String r1) {
        this.uva_ecpm_range = r1;
    }
}
