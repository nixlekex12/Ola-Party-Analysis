package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzaxc;
import com.google.android.gms.internal.ads.zzaxd;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class zzp implements Callable {
    final /* synthetic */ zzt zza;

    zzp(zzt r1) {
        this.zza = r1;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzt r0 = this.zza;
        return new zzaxd(zzaxc.zzt(zzt.zzm(r0).afmaVersion, zzt.zzc(r0), false));
    }
}
