package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class OpenRequest extends BaseRequest {
    private String Sc;
    private String cf;
    private String ec;
    private String rt;

    public OpenRequest(Context r1, String r2) {
        super(r1, r2);
    }

    public String getCf() {
        return this.cf;
    }

    public String getEc() {
        return this.ec;
    }

    public String getRt() {
        return this.rt;
    }

    public String getSc() {
        return this.Sc;
    }

    public void setCf(String r1) {
        this.cf = r1;
    }

    public void setEc(String r1) {
        this.ec = r1;
    }

    public void setRt(String r1) {
        this.rt = r1;
    }

    public void setSc(String r1) {
        this.Sc = r1;
    }
}
