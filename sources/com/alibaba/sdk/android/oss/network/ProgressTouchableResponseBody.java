package com.alibaba.sdk.android.oss.network;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
public class ProgressTouchableResponseBody<T extends OSSRequest> extends ResponseBody {
    private BufferedSource mBufferedSource;
    private OSSProgressCallback mProgressListener;
    private final ResponseBody mResponseBody;
    private T request;

    public ProgressTouchableResponseBody(ResponseBody r1, ExecutionContext r2) {
        this.mResponseBody = r1;
        this.mProgressListener = r2.getProgressCallback();
        this.request = (T) r2.getRequest();
    }

    static /* synthetic */ OSSProgressCallback access$000(ProgressTouchableResponseBody r0) {
        return r0.mProgressListener;
    }

    static /* synthetic */ OSSRequest access$100(ProgressTouchableResponseBody r0) {
        return r0.request;
    }

    static /* synthetic */ ResponseBody access$200(ProgressTouchableResponseBody r0) {
        return r0.mResponseBody;
    }

    private Source source(final Source r2) {
        return new AnonymousClass1(this, r2);
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        return this.mResponseBody.contentLength();
    }

    @Override // okhttp3.ResponseBody
    public MediaType contentType() {
        return this.mResponseBody.contentType();
    }

    @Override // okhttp3.ResponseBody
    public BufferedSource source() {
        if (this.mBufferedSource != null) goto L6;
        this.mBufferedSource = Okio.buffer(source(this.mResponseBody.source()));
    L6:
        return this.mBufferedSource;
    }
}
