package com.tradplus.ads.pushcenter.event.request;

import android.content.Context;
import com.tradplus.ads.pushcenter.event.EventBaseRequest;

/* JADX INFO: loaded from: classes4.dex */
public class EventReadyRequest extends EventBaseRequest {
    private String is_ad_ready;

    public EventReadyRequest(Context r1, String r2) {
        super(r1, r2);
    }

    public String getIs_ad_ready() {
        return this.is_ad_ready;
    }

    public void setIs_ad_ready(String r1) {
        this.is_ad_ready = r1;
    }
}
