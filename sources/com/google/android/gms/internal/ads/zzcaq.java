package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcaq implements zzban {
    private final Context zza;
    private final Object zzb;
    private final String zzc;
    private boolean zzd;

    public zzcaq(Context r2, String r3) {
        if (r2.getApplicationContext() == null) goto L5;
        r2 = r2.getApplicationContext();
    L5:
        this.zza = r2;
        this.zzc = r3;
        this.zzd = false;
        this.zzb = new Object();
    }

    public final String zza() {
        return this.zzc;
    }

    public final void zzb(boolean r4) {
        if (com.google.android.gms.ads.internal.zzu.zzn().zzp(this.zza) == true) goto L5;
        return;
    L5:
        Object r0 = this.zzb;
        monitor-enter(r0);
    L21:
        th = move-exception;
        throw th;
    L8:
        if (this.zzd != r4) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L11:
        this.zzd = r4;     // Catch: Throwable -> L21
        if (TextUtils.isEmpty(this.zzc) == false) goto L16;
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L16:
        if (this.zzd == false) goto L18;
        com.google.android.gms.ads.internal.zzu.zzn().zzf(this.zza, this.zzc);     // Catch: Throwable -> L21
    L19:
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L18:
        com.google.android.gms.ads.internal.zzu.zzn().zzg(this.zza, this.zzc);     // Catch: Throwable -> L21
        goto L19
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final void zzdp(zzbam r1) {
        zzb(r1.zzj);
    }
}
