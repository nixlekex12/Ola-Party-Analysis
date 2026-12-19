package com.android.volley.toolbox;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.android.volley.Request;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public class n extends Request<String> {

    @Nullable
    @GuardedBy
    private com.android.volley.i.b<String> mListener;
    private final Object mLock;

    public n(int r1, String r2, com.android.volley.i.b<String> r3, @Nullable com.android.volley.i.a r4) {
        super(r1, r2, r4);
        this.mLock = new Object();
        this.mListener = r3;
    }

    public n(String r2, com.android.volley.i.b<String> r3, @Nullable com.android.volley.i.a r4) {
        this(0, r2, r3, r4);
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
    protected /* bridge */ /* synthetic */ void deliverResponse(String r1) {
        deliverResponse2(r1);
    }

    /* JADX INFO: renamed from: deliverResponse, reason: avoid collision after fix types in other method */
    protected void deliverResponse2(String r3) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        com.android.volley.i.b<String> r1 = this.mListener;     // Catch: Throwable -> L9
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
    protected com.android.volley.i<String> parseNetworkResponse(com.android.volley.h r4) {
        String r0 = new String(r4.b, e.f(r4.c));     // Catch: UnsupportedEncodingException -> L4
    L6:
        return com.android.volley.i.c(r0, e.e(r4));
    L4:
        r0 = new String(r4.b);
        goto L6
    }
}
