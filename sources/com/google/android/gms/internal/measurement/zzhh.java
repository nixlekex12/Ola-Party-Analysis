package com.google.android.gms.internal.measurement;

import android.os.Binder;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzhh {
    public static Object zza(zzhi r2) {
        return r2.zza();
    L4:
        long r0 = Binder.clearCallingIdentity();
        Object r3 = r2.zza();     // Catch: Throwable -> L8
        Binder.restoreCallingIdentity(r0);
        return r3;
    L8:
        th = move-exception;
        Binder.restoreCallingIdentity(r0);
        throw th;
    }
}
