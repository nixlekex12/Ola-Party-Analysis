package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfmk implements zzgfp {
    final /* synthetic */ zzfmn zza;
    final /* synthetic */ zzfmc zzb;
    final /* synthetic */ boolean zzc;

    zzfmk(zzfmn r1, zzfmc r2, boolean r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r3) {
        zzfmc r0 = this.zzb;
        if (r0.zzl() == false) goto L8;
        zzfmn r1 = this.zza;
        r0.zzi(r3);
        r0.zzh(false);
        r1.zza(r0);
        if (this.zzc == false) goto L9;
        this.zza.zzi();
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zzb(Object r2) {
        zzfmc r3 = this.zzb;
        r3.zzh(true);
        this.zza.zza(r3);
        if (this.zzc == false) goto L6;
        this.zza.zzi();
        return;
    }
}
