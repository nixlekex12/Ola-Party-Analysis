package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zziy {
    public final String zza;
    public final zzan zzb;
    public final zzan zzc;
    public final int zzd;
    public final int zze;

    public zziy(String r3, zzan r4, zzan r5, int r6, int r7) {
        boolean r0 = false;
        if (r6 == 0) goto L6;
        if (r7 != 0) goto L7;
        r7 = 0;
    L7:
        zzeq.zzd(r0);
        zzeq.zzc(r3);
        this.zza = r3;
        this.zzb = r4;
        r5.getClass();
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        return;
    L6:
        r0 = true;
        goto L7
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L21:
        return false;
    L8:
        if (zziy.class != r5.getClass()) goto L21;
        zziy r6 = (zziy) r5;
        if (this.zzd != r6.zzd) goto L21;
        if (this.zze != r6.zze) goto L21;
        if (this.zza.equals(r6.zza) == false) goto L21;
        if (this.zzb.equals(r6.zzb) == false) goto L21;
        if (this.zzc.equals(r6.zzc) == false) goto L21;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzd + 527;
        String r1 = this.zza;
        int r2 = (((r0 * 31) + this.zze) * 31) + r1.hashCode();
        int r3 = (r2 * 31) + this.zzb.hashCode();
        return (r3 * 31) + this.zzc.hashCode();
    }
}
