package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzggk {
    public static zzgge zza(ExecutorService r1) {
        if ((r1 instanceof zzgge) == false) goto L6;
        return (zzgge) r1;
    L6:
        if ((r1 instanceof ScheduledExecutorService) == false) goto L8;
        zzgge r0 = new zzggj((ScheduledExecutorService) r1);
    L10:
        return r0;
    L8:
        r0 = new zzggg(r1);
        goto L10
    }

    public static Executor zzb() {
        return zzgfh.zza;
    }

    static Executor zzc(Executor r1, zzgeh r2) {
        r1.getClass();
        if (r1 != zzgfh.zza) goto L6;
        return r1;
    L6:
        return new zzggf(r1, r2);
    }
}
