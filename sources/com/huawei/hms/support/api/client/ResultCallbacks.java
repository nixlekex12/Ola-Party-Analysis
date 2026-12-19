package com.huawei.hms.support.api.client;

import com.huawei.hms.common.api.Releasable;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ResultCallbacks<R extends Result> implements ResultCallback<R> {
    private static final String TAG = "ResultCallbacks";

    public ResultCallbacks() {
    }

    public abstract void onFailure(Status r1);

    public final void onResult(R r4) {
        Status r0 = r4.getStatus();     // Catch: Exception -> L9
        if (r0.isSuccess() == false) goto L5;
        onSuccess(r4);     // Catch: Exception -> L9
    L12:
        return;
    L5:
        onFailure(r0);     // Catch: Exception -> L9
        if ((r4 instanceof Releasable) == false) goto L12;
        ((Releasable) r4).release();     // Catch: Exception -> L9
    L9:
        e = move-exception;
        HMSLog.w(TAG, "Failed to release " + r4 + ", reason: " + e);
    }

    @Override // com.huawei.hms.support.api.client.ResultCallback
    public /* bridge */ /* synthetic */ void onResult(Object r1) {
        onResult((Result) r1);
    }

    public abstract void onSuccess(R r1);
}
