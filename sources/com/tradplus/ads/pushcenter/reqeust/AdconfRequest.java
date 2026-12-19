package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class AdconfRequest extends BaseRequest {
    private String Sc;
    private String cf;
    private String ec;
    private String loaded_count;
    private String op;
    private String requestId;
    private String rt;
    private float uva_ecpm;

    public AdconfRequest(Context r1, String r2) {
        super(r1, r2);
    }

    public String getCf() {
        return this.cf;
    }

    public String getEc() {
        return this.ec;
    }

    public String getLoaded_count() {
        return this.loaded_count;
    }

    public String getOp() {
        return this.op;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getRt() {
        return this.rt;
    }

    public String getSc() {
        return this.Sc;
    }

    public float getUva_ecpm() {
        return this.uva_ecpm;
    }

    public void setCf(String r1) {
        this.cf = r1;
    }

    public void setEc(String r1) {
        this.ec = r1;
    }

    public void setLoaded_count(String r1) {
        this.loaded_count = r1;
    }

    public void setOp(String r1) {
        this.op = r1;
    }

    public void setRequestId(String r1) {
        this.requestId = r1;
    }

    public void setRt(String r1) {
        this.rt = r1;
    }

    public void setSc(String r1) {
        this.Sc = r1;
    }

    public void setUva_ecpm(float r1) {
        this.uva_ecpm = r1;
    }
}
