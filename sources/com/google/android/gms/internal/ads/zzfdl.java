package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfdl implements zzfek {
    private zzcys zza;
    private final Executor zzb;

    public zzfdl() {
        this.zzb = zzggk.zzb();
    }

    public final zzcys zza() {
        return this.zza;
    }

    public final com.google.common.util.concurrent.m zzb(zzfel r2, zzfej r3, @Nullable zzcys r4) {
        zzcyr r5 = r3.zza(r2.zzb);
        r5.zzb(new zzfeo(true));
        zzcys r6 = (zzcys) r5.zzh();
        this.zza = r6;
        final zzcvx r7 = r6.zzb();
        final zzfjl r8 = new zzfjl();
        return zzgft.zzm(zzgft.zzn(zzgfk.zzu(r7.zzj()), new zzfdj(this, r8, r7), this.zzb), new zzfdk(r8), this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzfek
    public final /* bridge */ /* synthetic */ com.google.common.util.concurrent.m zzc(zzfel r1, zzfej r2, @Nullable Object r3) {
        return zzb(r1, r2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfek
    public final /* synthetic */ Object zzd() {
        return this.zza;
    }
}
