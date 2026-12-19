package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcz {

    @Deprecated
    public static final zzn zza = null;
    private static final String zzh = null;
    private static final String zzi = null;
    private static final String zzj = null;
    private static final String zzk = null;
    private static final String zzl = null;

    @Nullable
    public Object zzb;

    @Nullable
    public Object zzc;
    public int zzd;
    public long zze;
    public long zzf;
    public boolean zzg;
    private zzd zzm;

    static {
        zzh = Integer.toString(0, 36);
        zzi = Integer.toString(1, 36);
        zzj = Integer.toString(2, 36);
        zzk = Integer.toString(3, 36);
        zzl = Integer.toString(4, 36);
        zza = new zzcy();
    }

    public zzcz() {
        this.zzm = zzd.zza;
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L23:
        return false;
    L8:
        if (zzcz.class.equals(r8.getClass()) == false) goto L23;
        zzcz r9 = (zzcz) r8;
        if (zzgd.zzG(this.zzb, r9.zzb) == false) goto L23;
        if (zzgd.zzG(this.zzc, r9.zzc) == false) goto L23;
        if (this.zzd != r9.zzd) goto L23;
        if (this.zze != r9.zze) goto L23;
        if (this.zzg != r9.zzg) goto L23;
        if (zzgd.zzG(this.zzm, r9.zzm) == false) goto L23;
        return true;
    }

    public final int hashCode() {
        Object r0 = this.zzb;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        Object r3 = this.zzc;
        if (r3 == null) goto L10;
        r1 = r3.hashCode();
    L10:
        int r4 = ((((r2 + 217) * 31) + r1) * 31) + this.zzd;
        long r5 = this.zze;
        int r6 = (((r4 * 31) + ((int) (r5 ^ (r5 >>> 32)))) * 961) + (this.zzg ? 1 : 0);
        return (r6 * 31) + this.zzm.hashCode();
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public final int zza(int r2) {
        return this.zzm.zza(r2).zzd;
    }

    public final int zzb() {
        int r0 = this.zzm.zzc;
        return 0;
    }

    public final int zzc(long r1) {
        return -1;
    }

    public final int zzd(long r1) {
        this.zzm.zzb(-1);
        return -1;
    }

    public final int zze(int r2) {
        return this.zzm.zza(r2).zza(-1);
    }

    public final int zzf(int r2, int r3) {
        return this.zzm.zza(r2).zza(r3);
    }

    public final int zzg() {
        int r0 = this.zzm.zze;
        return 0;
    }

    public final long zzh(int r3, int r4) {
        zzc r5 = this.zzm.zza(r3);
        if (r5.zzd != (-1)) goto L5;
        return -9223372036854775807L;
    L5:
        return r5.zzh[r4];
    }

    public final long zzi(int r3) {
        long r0 = this.zzm.zza(r3).zzc;
        return 0;
    }

    public final long zzj() {
        long r0 = this.zzm.zzd;
        return 0;
    }

    public final long zzk(int r3) {
        long r0 = this.zzm.zza(r3).zzi;
        return 0;
    }

    public final zzcz zzl(@Nullable Object r1, @Nullable Object r2, int r3, long r4, long r6, zzd r8, boolean r9) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r3;
        this.zze = r4;
        this.zzf = 0;
        this.zzm = r8;
        this.zzg = r9;
        return this;
    }

    public final boolean zzm(int r2) {
        zzb();
        if (r2 != (-1)) goto L7;
        this.zzm.zzb(-1);
        return false;
    L7:
        return false;
    }

    public final boolean zzn(int r2) {
        boolean r3 = this.zzm.zza(r2).zzj;
        return false;
    }
}
