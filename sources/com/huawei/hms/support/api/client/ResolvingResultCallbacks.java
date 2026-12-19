package com.huawei.hms.support.api.client;

import android.app.Activity;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ResolvingResultCallbacks<R extends Result> extends ResultCallbacks<R> {
    private static final String TAG = "ResolvingResultCallbacks";
    private final Activity mActivity;
    private final int requestCode;

    protected ResolvingResultCallbacks(Activity r2, int r3) {
        this.mActivity = (Activity) Preconditions.checkNotNull(r2, "Activity must not be null");
        this.requestCode = r3;
    }

    @Override // com.huawei.hms.support.api.client.ResultCallbacks
    public final void onFailure(Status r3) {
    L7:
        e = move-exception;
        HMSLog.e(TAG, "Failed to start resolution: " + e);
        onUnresolvableFailure(Status.RESULT_INTERNAL_ERROR);
        return;
    L3:
        if (r3.hasResolution() == false) goto L5;
        r3.startResolutionForResult(this.mActivity, this.requestCode);     // Catch: Exception -> L7
    L10:
        return;
    L5:
        onUnresolvableFailure(r3);     // Catch: Exception -> L7
        goto L10
    }

    @Override // com.huawei.hms.support.api.client.ResultCallbacks
    public abstract void onSuccess(R r1);

    public abstract void onUnresolvableFailure(Status r1);
}
