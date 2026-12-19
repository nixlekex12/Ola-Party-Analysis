package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public final class zzggv {
    public static Object zza(Future r1) throws ExecutionException {
        boolean r0 = false;
    L13:
        Object r2 = r1.get();     // Catch: Throwable -> L7 InterruptedException -> L12
    L4:
        if (r0 == false) goto L6;
        Thread.currentThread().interrupt();
    L6:
        return r2;
    L12:
        r0 = true;
    L7:
        th = move-exception;
        if (r0 == false) goto L11;
        Thread.currentThread().interrupt();
    L11:
        throw th;
    }
}
