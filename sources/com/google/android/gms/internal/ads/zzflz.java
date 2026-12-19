package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzflz implements zzdgn, zzdab, zzdgr {
    private final zzfmn zza;
    private final zzfmc zzb;

    zzflz(Context r1, zzfmn r2) {
        this.zza = r2;
        this.zzb = zzfmb.zza(r1, zzfmu.zzx);
    }

    @Override // com.google.android.gms.internal.ads.zzdgr
    public final void zza() {
    }

    @Override // com.google.android.gms.internal.ads.zzdgr
    public final void zzb() {
        if (((Boolean) zzbgd.zzd.zze()).booleanValue() == false) goto L6;
        zzfmn r0 = this.zza;
        zzfmc r1 = this.zzb;
        r1.zzh(true);
        r0.zza(r1);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final void zzk() {
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final void zzl() {
        if (((Boolean) zzbgd.zzd.zze()).booleanValue() == false) goto L6;
        this.zzb.zzj();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdab
    public final void zzq(com.google.android.gms.ads.internal.client.zze r3) {
        if (((Boolean) zzbgd.zzd.zze()).booleanValue() == false) goto L6;
        zzfmn r0 = this.zza;
        zzfmc r1 = this.zzb;
        r1.zzc(r3.zza().toString());
        r1.zzh(false);
        r0.zza(r1);
        return;
    }
}
