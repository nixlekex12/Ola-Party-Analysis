package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzccf implements Executor {
    private final Handler zza;

    zzccf() {
        this.zza = new com.google.android.gms.ads.internal.util.zzf(Looper.getMainLooper());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) goto L11;
        this.zza.post(r3);
        return;
    L11:
        r3.run();     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzp();
        com.google.android.gms.ads.internal.util.zzt.zzM(com.google.android.gms.ads.internal.zzu.zzo().zzd(), th);
        throw th;
    }
}
