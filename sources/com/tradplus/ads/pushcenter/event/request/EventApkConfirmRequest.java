package com.tradplus.ads.pushcenter.event.request;

import android.content.Context;
import com.tradplus.ads.pushcenter.event.EventBaseRequest;

/* JADX INFO: loaded from: classes4.dex */
public class EventApkConfirmRequest extends EventBaseRequest {
    String isConfirm;

    public EventApkConfirmRequest(Context r1, String r2) {
        super(r1, r2);
    }

    public String getIsConfirm() {
        return this.isConfirm;
    }

    public void setIsConfirm(String r1) {
        this.isConfirm = r1;
    }
}
