package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdo {

    @Deprecated
    public static final zzn zza = null;
    private static final String zzc = null;
    private static final String zzd = null;
    private static final String zze = null;
    private static final String zzf = null;
    public final int zzb;
    private final zzde zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final boolean[] zzj;

    static {
        zzc = Integer.toString(0, 36);
        zzd = Integer.toString(1, 36);
        zze = Integer.toString(3, 36);
        zzf = Integer.toString(4, 36);
        zza = new zzdn();
    }

    public zzdo(zzde r5, boolean r6, int[] r7, boolean[] r8) {
        int r0 = r5.zzb;
        this.zzb = r0;
        boolean r2 = true;
        if (r0 == r7.length) goto L5;
    L7:
        boolean r1 = false;
    L8:
        zzeq.zzd(r1);
        this.zzg = r5;
        if (r6 == false) goto L12;
        if (r0 <= 1) goto L12;
    L13:
        this.zzh = r2;
        this.zzi = (int[]) r7.clone();
        this.zzj = (boolean[]) r8.clone();
        return;
    L12:
        r2 = false;
        goto L13
    L5:
        if (r0 != r8.length) goto L7;
        r1 = true;
        goto L8
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (zzdo.class != r5.getClass()) goto L19;
        zzdo r6 = (zzdo) r5;
        if (this.zzh != r6.zzh) goto L19;
        if (this.zzg.equals(r6.zzg) == false) goto L19;
        if (Arrays.equals(this.zzi, r6.zzi) == false) goto L19;
        if (Arrays.equals(this.zzj, r6.zzj) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzg.hashCode() * 31;
        int[] r1 = this.zzi;
        int r2 = ((r0 + (this.zzh ? 1 : 0)) * 31) + Arrays.hashCode(r1);
        return (r2 * 31) + Arrays.hashCode(this.zzj);
    }

    public final int zza() {
        return this.zzg.zzd;
    }

    public final zzan zzb(int r2) {
        return this.zzg.zzb(r2);
    }

    public final boolean zzc() {
        boolean[] r0 = this.zzj;
        int r1 = r0.length;
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L12;
        if (r0[r3] == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L12:
        return false;
    }

    public final boolean zzd(int r2) {
        return this.zzj[r2];
    }
}
