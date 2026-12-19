package com.tradplus.ads.pushcenter.event.request;

import android.content.Context;
import com.tradplus.ads.pushcenter.event.EventBaseRequest;

/* JADX INFO: loaded from: classes4.dex */
public class EventClickRequest extends EventBaseRequest {
    private String errorCode;

    public EventClickRequest(Context r1, String r2) {
        super(r1, r2);
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(String r1) {
        this.errorCode = r1;
    }
}
