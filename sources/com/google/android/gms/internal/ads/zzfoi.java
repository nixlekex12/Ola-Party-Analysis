package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfoi {
    private boolean zza;

    public zzfoi() {
    }

    final void zza(Context r2) {
        zzfqd.zzc(r2, "Application Context cannot be null");
        if (this.zza == true) goto L6;
        this.zza = true;
        zzfpm.zzb().zzd(r2);
        zzfpd.zza().zzd(r2);
        zzfpx.zzb(r2);
        zzfpy.zzd(r2);
        zzfqb.zza(r2);
        zzfpj.zzb().zzc(r2);
        zzfpc.zza().zzd(r2);
        return;
    }

    final boolean zzb() {
        return this.zza;
    }
}
