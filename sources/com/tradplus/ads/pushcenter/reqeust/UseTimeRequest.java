package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class UseTimeRequest extends BaseRequest {
    private long use_time;

    public UseTimeRequest() {
    }

    public UseTimeRequest(Context r1, String r2, long r3) {
        super(r1, r2);
        this.use_time = r3;
    }

    public long getUse_time() {
        return this.use_time;
    }

    public void setUse_time(long r1) {
        this.use_time = r1;
    }
}
