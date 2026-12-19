package com.alibaba.sdk.android.oss.network;

import android.content.Context;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.callback.OSSRetryCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.OSSResult;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public class ExecutionContext<Request extends OSSRequest, Result extends OSSResult> {
    private Context applicationContext;
    private CancellationHandler cancellationHandler;
    private OkHttpClient client;
    private OSSCompletedCallback completedCallback;
    private OSSProgressCallback progressCallback;
    private Request request;
    private OSSRetryCallback retryCallback;

    public ExecutionContext(OkHttpClient r2, Request r3) {
        this(r2, r3, null);
    }

    public ExecutionContext(OkHttpClient r2, Request r3, Context r4) {
        this.cancellationHandler = new CancellationHandler();
        setClient(r2);
        setRequest(r3);
        this.applicationContext = r4;
    }

    public Context getApplicationContext() {
        return this.applicationContext;
    }

    public CancellationHandler getCancellationHandler() {
        return this.cancellationHandler;
    }

    public OkHttpClient getClient() {
        return this.client;
    }

    public OSSCompletedCallback<Request, Result> getCompletedCallback() {
        return this.completedCallback;
    }

    public OSSProgressCallback getProgressCallback() {
        return this.progressCallback;
    }

    public Request getRequest() {
        return this.request;
    }

    public OSSRetryCallback getRetryCallback() {
        return this.retryCallback;
    }

    public void setClient(OkHttpClient r1) {
        this.client = r1;
    }

    public void setCompletedCallback(OSSCompletedCallback<Request, Result> r1) {
        this.completedCallback = r1;
    }

    public void setProgressCallback(OSSProgressCallback r1) {
        this.progressCallback = r1;
    }

    public void setRequest(Request r1) {
        this.request = r1;
    }

    public void setRetryCallback(OSSRetryCallback r1) {
        this.retryCallback = r1;
    }
}
