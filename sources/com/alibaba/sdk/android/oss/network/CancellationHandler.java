package com.alibaba.sdk.android.oss.network;

import okhttp3.Call;

/* JADX INFO: loaded from: classes.dex */
public class CancellationHandler {
    private volatile Call call;
    private volatile boolean isCancelled;

    public CancellationHandler() {
    }

    public void cancel() {
        if (this.call == null) goto L5;
        this.call.cancel();
    L5:
        this.isCancelled = true;
    }

    public boolean isCancelled() {
        return this.isCancelled;
    }

    public void setCall(Call r1) {
        this.call = r1;
    }
}
