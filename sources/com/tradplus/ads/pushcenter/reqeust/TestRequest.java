package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class TestRequest extends BaseRequest {
    private String abc;

    public TestRequest(Context r1, String r2) {
        super(r1, r2);
        this.abc = "123";
    }

    public String getAbc() {
        return this.abc;
    }

    public void setAbc(String r1) {
        this.abc = r1;
    }
}
