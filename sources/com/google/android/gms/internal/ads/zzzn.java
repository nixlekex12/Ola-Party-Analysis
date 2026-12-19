package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzzn {
    public final int zza;
    public final zzmq[] zzb;
    public final zzzg[] zzc;
    public final zzdp zzd;

    @Nullable
    public final Object zze;

    public zzzn(zzmq[] r1, zzzg[] r2, zzdp r3, @Nullable Object r4) {
        this.zzb = r1;
        this.zzc = (zzzg[]) r2.clone();
        this.zzd = r3;
        this.zze = r4;
        this.zza = r1.length;
    }

    public final boolean zza(@Nullable zzzn r4, int r5) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (zzgd.zzG(this.zzb[r5], r4.zzb[r5]) == true) goto L8;
    L11:
        return false;
    L8:
        if (zzgd.zzG(this.zzc[r5], r4.zzc[r5]) == false) goto L11;
        return true;
    }

    public final boolean zzb(int r2) {
        if (this.zzb[r2] == null) goto L6;
        return true;
    L6:
        return false;
    }
}
