package com.android.volley.toolbox;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.android.volley.Request;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public abstract class k<T> extends Request<T> {
    private static final String PROTOCOL_CONTENT_TYPE = null;

    @Nullable
    @GuardedBy
    private com.android.volley.i.b<T> mListener;
    private final Object mLock;

    @Nullable
    private final String mRequestBody;

    static {
        PROTOCOL_CONTENT_TYPE = String.format("application/json; charset=%s", new Object[]{"utf-8"});
    }

    public k(int r1, String r2, @Nullable String r3, com.android.volley.i.b<T> r4, @Nullable com.android.volley.i.a r5) {
        super(r1, r2, r5);
        this.mLock = new Object();
        this.mListener = r4;
        this.mRequestBody = r3;
    }

    @Deprecated
    public k(String r7, String r8, com.android.volley.i.b<T> r9, com.android.volley.i.a r10) {
        this(-1, r7, r8, r9, r10);
    }

    @Override // com.android.volley.Request
    public void cancel() {
        super.cancel();
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mListener = null;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.android.volley.Request
    protected void deliverResponse(T r3) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        com.android.volley.i.b<T> r1 = this.mListener;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        if (r1 == null) goto L14;
        r1.onResponse(r3);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.android.volley.Request
    public byte[] getBody() {
        String r2 = this.mRequestBody;     // Catch: UnsupportedEncodingException -> L8
        if (r2 == null) goto L12;
        return r2.getBytes("utf-8");
    L12:
        return null;
    L8:
        com.android.volley.l.f("Unsupported Encoding while trying to get the bytes of %s using %s", new Object[]{this.mRequestBody, "utf-8"});
        return null;
    }

    @Override // com.android.volley.Request
    public String getBodyContentType() {
        return PROTOCOL_CONTENT_TYPE;
    }

    @Override // com.android.volley.Request
    @Deprecated
    public byte[] getPostBody() {
        return getBody();
    }

    @Override // com.android.volley.Request
    @Deprecated
    public String getPostBodyContentType() {
        return getBodyContentType();
    }

    @Override // com.android.volley.Request
    protected abstract com.android.volley.i<T> parseNetworkResponse(com.android.volley.h r1);
}
