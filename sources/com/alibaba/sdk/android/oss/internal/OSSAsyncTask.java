package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.model.OSSResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class OSSAsyncTask<T extends OSSResult> {
    private volatile boolean canceled;
    private ExecutionContext context;
    private Future<T> future;

    public OSSAsyncTask() {
    }

    public static OSSAsyncTask wrapRequestTask(Future r1, ExecutionContext r2) {
        OSSAsyncTask r0 = new OSSAsyncTask();
        r0.future = r1;
        r0.context = r2;
        return r0;
    }

    public void cancel() {
        this.canceled = true;
        ExecutionContext r0 = this.context;
        if (r0 == null) goto L6;
        r0.getCancellationHandler().cancel();
        return;
    }

    public T getResult() throws ClientException, ServiceException {
        return this.future.get();
    L15:
        e = move-exception;
        throw new ClientException(" InterruptedException and message : " + e.getMessage(), e);
    L4:
        e = move-exception;
        Throwable r0 = e.getCause();
        if ((r0 instanceof ClientException) == true) goto L14;
        if ((r0 instanceof ServiceException) == false) goto L12;
        throw ((ServiceException) r0);
    L12:
        throw new ClientException("Unexpected exception!" + r0.getMessage());
    L14:
        throw ((ClientException) r0);
    }

    public boolean isCanceled() {
        return this.canceled;
    }

    public boolean isCompleted() {
        return this.future.isDone();
    }

    public void waitUntilFinished() {
        this.future.get();     // Catch: Exception -> L4
        return;
    }
}
