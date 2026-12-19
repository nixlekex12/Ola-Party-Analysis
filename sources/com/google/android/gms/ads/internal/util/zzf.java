package com.google.android.gms.ads.internal.util;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.ads.zzfuv;

/* JADX INFO: loaded from: classes2.dex */
public final class zzf extends zzfuv {
    public zzf(Looper r1) {
        super(r1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r3) {
        super.handleMessage(r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdMobHandler.handleMessage");
    }

    @Override // com.google.android.gms.internal.ads.zzfuv
    protected final void zza(Message r2) {
        super.zza(r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzp();
        zzt.zzM(com.google.android.gms.ads.internal.zzu.zzo().zzd(), th);
        throw th;
    }
}
