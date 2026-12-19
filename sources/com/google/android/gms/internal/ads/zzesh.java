package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzesh implements zzexv {
    public final int zza;
    public final boolean zzb;
    public final boolean zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final float zzi;
    public final boolean zzj;

    public zzesh(int r1, boolean r2, boolean r3, int r4, int r5, int r6, int r7, int r8, float r9, boolean r10) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Bundle r4 = (Bundle) r3;
        r4.putInt("am", this.zza);
        r4.putBoolean("ma", this.zzb);
        r4.putBoolean("sp", this.zzc);
        r4.putInt("muv", this.zzd);
        zzbeg r0 = zzbep.zzkV;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L5;
        r4.putInt("muv_min", this.zze);
        r4.putInt("muv_max", this.zzf);
    L5:
        r4.putInt("rm", this.zzg);
        r4.putInt("riv", this.zzh);
        r4.putFloat("android_app_volume", this.zzi);
        r4.putBoolean("android_app_muted", this.zzj);
    }
}
