package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeyy implements zzexw {
    private final Executor zza;
    private final String zzb;

    @Nullable
    private final PackageInfo zzc;
    private final zzcbp zzd;

    public zzeyy(zzcbp r1, Executor r2, String r3, @Nullable PackageInfo r4, int r5) {
        this.zzd = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 41;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        return zzgft.zzf(zzgft.zzm(zzgft.zzh(this.zzb), new zzeyw(), this.zza), Throwable.class, new zzeyx(this), this.zza);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzc(Throwable r2) throws Exception {
        return zzgft.zzh(new zzeyz(this.zzb));
    }
}
