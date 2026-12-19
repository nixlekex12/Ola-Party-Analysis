package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class zzaor {
    public byte[] zza;
    public int zzb;
    private final int zzc;
    private boolean zzd;
    private boolean zze;

    public zzaor(int r2, int r3) {
        this.zzc = r2;
        byte[] r4 = new byte[131];
        this.zza = r4;
        r4[2] = 1;
    }

    public final void zza(byte[] r4, int r5, int r6) {
        if (this.zzd == true) goto L5;
        return;
    L5:
        int r7 = r6 - r5;
        byte[] r0 = this.zza;
        int r1 = r0.length;
        int r2 = this.zzb + r7;
        if (r1 >= r2) goto L8;
        this.zza = Arrays.copyOf(r0, r2 + r2);
    L8:
        System.arraycopy(r4, r5, this.zza, this.zzb, r7);
        this.zzb += r7;
    }

    public final void zzb() {
        this.zzd = false;
        this.zze = false;
    }

    public final void zzc(int r4) {
        boolean r1 = true;
        zzeq.zzf(!this.zzd);
        if (r4 == this.zzc) goto L6;
        r1 = false;
    L6:
        this.zzd = r1;
        if (r1 == false) goto L10;
        this.zzb = 3;
        this.zze = false;
        return;
    }

    public final boolean zzd(int r3) {
        if (this.zzd == true) goto L5;
        return false;
    L5:
        this.zzb -= r3;
        this.zzd = false;
        this.zze = true;
        return true;
    }

    public final boolean zze() {
        return this.zze;
    }
}
