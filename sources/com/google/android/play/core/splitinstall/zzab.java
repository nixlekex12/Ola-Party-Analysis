package com.google.android.play.core.splitinstall;

import com.google.android.play.core.splitinstall.internal.zzcb;

/* JADX INFO: loaded from: classes3.dex */
public final class zzab implements zzcb {
    private final zzcb zza;
    private final zzcb zzb;
    private final zzcb zzc;
    private final zzcb zzd;

    public zzab(zzcb r1, zzcb r2, zzcb r3, zzcb r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzcb, com.google.android.play.core.splitinstall.internal.zzby
    public final /* bridge */ /* synthetic */ Object zza() {
        Object r0 = this.zza.zza();
        zzbc r1 = (zzbc) r0;
        return new zzaa(r1, (zzx) this.zzb.zza(), (zzs) this.zzc.zza(), (zzbe) this.zzd.zza());
    }
}
