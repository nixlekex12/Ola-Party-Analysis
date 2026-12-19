package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfdz implements zzfek {

    @Nullable
    private zzcys zza;

    public zzfdz() {
    }

    public final synchronized zzcys zza() {
        monitor-enter(this);
        zzcys r0 = this.zza;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized com.google.common.util.concurrent.m zzb(zzfel r1, zzfej r2, @Nullable zzcys r3) {
        monitor-enter(this);
        if (r3 == null) goto L5;
        this.zza = r3;     // Catch: Throwable -> L9
    L6:
        zzcvx r4 = this.zza.zzb();     // Catch: Throwable -> L9
        com.google.common.util.concurrent.m r5 = r4.zzi(r4.zzj());     // Catch: Throwable -> L9
        monitor-exit(this);
        return r5;
    L5:
        this.zza = (zzcys) r2.zza(r1.zzb).zzh();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzfek
    public final /* bridge */ /* synthetic */ com.google.common.util.concurrent.m zzc(zzfel r1, zzfej r2, @Nullable Object r3) {
        return zzb(r1, r2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfek
    public final /* bridge */ /* synthetic */ Object zzd() {
        return zza();
    }
}
