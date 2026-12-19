package com.google.android.gms.internal.ads;

import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
final class zzzr {
    private final Handler zza;
    private final zzzt zzb;
    private boolean zzc;

    public zzzr(Handler r1, zzzt r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    static /* bridge */ /* synthetic */ Handler zza(zzzr r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ zzzt zzb(zzzr r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ boolean zzd(zzzr r0) {
        return r0.zzc;
    }

    public final void zzc() {
        this.zzc = true;
    }
}
