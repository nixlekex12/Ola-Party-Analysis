package com.google.android.gms.internal.ads;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes3.dex */
final class zzfec implements zzfxu {
    final /* synthetic */ zzfeg zza;

    zzfec(zzfeg r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfxu
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object apply(@NullableDecl Object r4) {
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", (zzebh) r4);
        com.google.android.gms.ads.internal.util.zze.zza("Failed to get a cache key, reverting to legacy flow.");
        zzfeg r5 = this.zza;
        zzfeg.zzd(r5, new zzfef(null, zzfeg.zzb(r5), null));
        return zzfeg.zza(this.zza);
    }
}
