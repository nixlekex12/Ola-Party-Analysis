package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class InitNetworkRequest extends BaseRequest {
    private String as;
    private String asn;
    private String cf;
    private String ec;
    private String emsg;
    private String lt;
    private String msg;

    public InitNetworkRequest(Context r1, String r2) {
        super(r1, r2);
    }

    public String getAs() {
        return this.as;
    }

    public String getAsn() {
        return this.asn;
    }

    public String getCf() {
        return this.cf;
    }

    public String getEc() {
        return this.ec;
    }

    public String getEmsg() {
        return this.emsg;
    }

    public String getLt() {
        return this.lt;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setAs(String r1) {
        this.as = r1;
    }

    public void setAsn(String r1) {
        this.asn = r1;
    }

    public void setCf(String r1) {
        this.cf = r1;
    }

    public void setEc(String r1) {
        this.ec = r1;
    }

    public void setEmsg(String r1) {
        this.emsg = r1;
    }

    public void setLt(String r1) {
        this.lt = r1;
    }

    public void setMsg(String r1) {
        this.msg = r1;
    }
}
