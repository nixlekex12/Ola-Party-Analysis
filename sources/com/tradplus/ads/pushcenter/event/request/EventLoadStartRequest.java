package com.tradplus.ads.pushcenter.event.request;

import android.content.Context;
import com.tradplus.ads.pushcenter.event.EventBaseRequest;

/* JADX INFO: loaded from: classes4.dex */
public class EventLoadStartRequest extends EventBaseRequest {
    private String url;

    public EventLoadStartRequest(Context r1, String r2) {
        super(r1, r2);
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String r1) {
        this.url = r1;
    }
}
