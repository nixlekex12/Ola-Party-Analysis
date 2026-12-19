package com.huawei.hms.common.internal;

import android.os.Parcelable;
import com.huawei.hmf.tasks.CancellationToken;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TaskApiCall<ClientT extends AnyClient, ResultT> {
    private static final String TAG = "TaskApiCall";
    private int apiLevel;
    private final String mRequestJson;
    private final String mUri;
    private Parcelable parcelable;
    private CancellationToken token;
    private String transactionId;

    @Deprecated
    public TaskApiCall(String r2, String r3) {
        this.apiLevel = 1;
        this.mUri = r2;
        this.mRequestJson = r3;
        this.parcelable = null;
        this.transactionId = null;
    }

    public TaskApiCall(String r2, String r3, String r4) {
        this.apiLevel = 1;
        this.mUri = r2;
        this.mRequestJson = r3;
        this.parcelable = null;
        this.transactionId = r4;
    }

    public TaskApiCall(String r1, String r2, String r3, int r4) {
        this.mUri = r1;
        this.mRequestJson = r2;
        this.parcelable = null;
        this.transactionId = r3;
        this.apiLevel = r4;
    }

    protected abstract void doExecute(ClientT r1, ResponseErrorCode r2, String r3, TaskCompletionSource<ResultT> r4);

    public int getApiLevel() {
        return this.apiLevel;
    }

    @Deprecated
    public int getMinApkVersion() {
        return 30000000;
    }

    public Parcelable getParcelable() {
        return this.parcelable;
    }

    public String getRequestJson() {
        return this.mRequestJson;
    }

    public CancellationToken getToken() {
        return this.token;
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    public String getUri() {
        return this.mUri;
    }

    public final void onResponse(ClientT r5, ResponseErrorCode r6, String r7, TaskCompletionSource<ResultT> r8) {
        CancellationToken r0 = this.token;
        if (r0 != null) goto L5;
    L8:
        HMSLog.i(TAG, "doExecute, uri:" + this.mUri + ", errorCode:" + r6.getErrorCode() + ", transactionId:" + this.transactionId);
        doExecute(r5, r6, r7, r8);
        return;
    L5:
        if (r0.isCancellationRequested() == false) goto L8;
        HMSLog.i(TAG, "This Task has been canceled, uri:" + this.mUri + ", transactionId:" + this.transactionId);
    }

    public void setApiLevel(int r1) {
        this.apiLevel = r1;
    }

    public void setParcelable(Parcelable r1) {
        this.parcelable = r1;
    }

    public void setToken(CancellationToken r1) {
        this.token = r1;
    }

    public void setTransactionId(String r1) {
        this.transactionId = r1;
    }
}
