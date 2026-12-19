package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfea implements zzfek {
    private final zzfek zza;

    @Nullable
    private zzcys zzb;

    public zzfea(zzfek r1) {
        this.zza = r1;
    }

    public final synchronized zzcys zza() {
        monitor-enter(this);
        zzcys r0 = this.zzb;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized com.google.common.util.concurrent.m zzb(zzfel r2, zzfej r3, @Nullable zzcys r4) {
        monitor-enter(this);
        this.zzb = r4;     // Catch: Throwable -> L11
        if (r2.zza == null) goto L8;
        zzcvx r5 = r4.zzb();     // Catch: Throwable -> L11
        com.google.common.util.concurrent.m r6 = r5.zzi(r5.zzk(zzgft.zzh(r2.zza)));     // Catch: Throwable -> L11
        monitor-exit(this);
        return r6;
    L8:
        com.google.common.util.concurrent.m r7 = ((zzfdz) this.zza).zzb(r2, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r7;
    L11:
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
