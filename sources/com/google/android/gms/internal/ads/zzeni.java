package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
final class zzeni implements com.google.android.gms.ads.internal.zzg {
    final /* synthetic */ zzccn zza;
    final /* synthetic */ zzfhf zzb;
    final /* synthetic */ zzfgt zzc;
    final /* synthetic */ zzeno zzd;
    final /* synthetic */ zzenj zze;

    zzeni(zzenj r1, zzccn r2, zzfhf r3, zzfgt r4, zzeno r5) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r1;
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zza(View r5) {
        zzeno r0 = this.zzd;
        Object r6 = zzenj.zzd(this.zze).zza(this.zzb, this.zzc, r5, r0);
        this.zza.zzc(r6);
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzb() {
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzc() {
    }
}
