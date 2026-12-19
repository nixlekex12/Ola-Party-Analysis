package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfdy {
    public static void zza(AtomicReference r0, zzfdx r1) {
        Object r2 = r0.get();
        if (r2 != null) goto L13;
        return;
    L13:
        r1.zza(r2);     // Catch: NullPointerException -> L7 RemoteException -> L10
        return;
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("NullPointerException occurs when invoking a method from a delegating listener.", e);
    }
}
