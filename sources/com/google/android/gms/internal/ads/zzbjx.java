package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzbjx extends zzbiy {
    final /* synthetic */ zzbka zza;

    /* synthetic */ zzbjx(zzbka r1, zzbjw r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbiz
    public final void zze(zzbip r3, String r4) {
        zzbka r0 = this.zza;
        if (zzbka.zza(r0) != null) goto L5;
        return;
    L5:
        zzbka.zza(r0).zzb(zzbka.zze(r0, r3), r4);
    }
}
