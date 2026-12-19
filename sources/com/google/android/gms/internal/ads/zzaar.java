package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaar {
    private final Context zza;
    private zzdr zzb;
    private zzcu zzc;
    private boolean zzd;

    public zzaar(Context r1) {
        this.zza = r1.getApplicationContext();
    }

    static /* bridge */ /* synthetic */ Context zza(zzaar r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ zzcu zzb(zzaar r0) {
        return r0.zzc;
    }

    public final zzabc zzc() {
        zzeq.zzf(!this.zzd);
        zzabb r2 = null;
        if (this.zzc == null) goto L5;
    L8:
        zzabc r0 = new zzabc(this, r2);
        this.zzd = true;
        return r0;
    L5:
        if (this.zzb != null) goto L7;
        this.zzb = new zzaav(null);
    L7:
        this.zzc = new zzaaw(this.zzb);
        goto L8
    }
}
