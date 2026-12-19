package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class zacz extends com.google.android.gms.internal.base.zau {
    final /* synthetic */ zada zaa;

    public zacz(zada r1, Looper r2) {
        this.zaa = r1;
        super(r2);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r5) {
        int r0 = r5.what;
        if (r0 != 0) goto L5;
        PendingResult r6 = (PendingResult) r5.obj;
        Object r1 = zada.zad(this.zaa);
        monitor-enter(r1);
        zada r2 = (zada) Preconditions.checkNotNull(zada.zac(this.zaa));     // Catch: Throwable -> L22
        if (r6 != null) goto L17;
        Status r7 = new Status(13, "Transform returned null");     // Catch: Throwable -> L22
    L15:
        zada.zag(r2, r7);     // Catch: Throwable -> L22
    L20:
        monitor-exit(r1);     // Catch: Throwable -> L22
        return;
    L17:
        if ((r6 instanceof zacp) == false) goto L19;
        r7 = ((zacp) r6).zaa();     // Catch: Throwable -> L22
        goto L15
    L19:
        r2.zai(r6);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    L5:
        if (r0 == 1) goto L8;
        Log.e("TransformedResultImpl", "TransformationResultHandler received unknown message type: " + r0);
        return;
    L8:
        RuntimeException r8 = (RuntimeException) r5.obj;
        Log.e("TransformedResultImpl", "Runtime exception on the transformation worker thread: ".concat(String.valueOf(r8.getMessage())));
        throw r8;
    }
}
