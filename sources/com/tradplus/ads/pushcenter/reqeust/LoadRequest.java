package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class LoadRequest extends BaseRequest {
    private String ec;
    private String op;
    private String requestId;

    public LoadRequest(Context r1, String r2) {
        super(r1, r2);
    }

    public String getEc() {
        return this.ec;
    }

    public String getOp() {
        return this.op;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public void setEc(String r1) {
        this.ec = r1;
    }

    public void setOp(String r1) {
        this.op = r1;
    }

    public void setRequestId(String r1) {
        this.requestId = r1;
    }
}
