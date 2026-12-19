package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzzi {
    private final String[] zza;
    private final int[] zzb;
    private final zzxr[] zzc;
    private final int[] zzd;
    private final int[][][] zze;
    private final zzxr zzf;

    @VisibleForTesting
    zzzi(String[] r1, int[] r2, zzxr[] r3, int[] r4, int[][][] r5, zzxr r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zze = r5;
        this.zzd = r4;
        this.zzf = r6;
    }

    public final int zza(int r8, int r9, boolean r10) {
        int r11 = this.zzc[r8].zzb(r9).zzb;
        int[] r0 = new int[r11];
        int r1 = 0;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r11) goto L8;
        if ((this.zze[r8][r9][r2] & 7) != 4) goto L7;
        r0[r3] = r2;
        r3 = r3 + 1;
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        int[] r12 = Arrays.copyOf(r0, r3);
        String r4 = null;
        boolean r5 = false;
        int r6 = 0;
        int r7 = 16;
    L10:
        if (r1 >= r12.length) goto L16;
        String r13 = this.zzc[r8].zzb(r9).zzb(r12[r1]).zzn;
        int r14 = r6 + 1;
        if (r6 != 0) goto L14;
        r4 = r13;
    L15:
        r7 = Math.min(r7, this.zze[r8][r9][r1] & 24);
        r1 = r1 + 1;
        r6 = r14;
        goto L10
    L14:
        r5 = r5 | (!zzgd.zzG(r4, r13));
        goto L15
    L16:
        if (r5 == true) goto L18;
        return r7;
    L18:
        return Math.min(r7, this.zzd[r8]);
    }

    public final int zzb(int r2, int r3, int r4) {
        return this.zze[r2][r3][r4];
    }

    public final int zzc(int r2) {
        return this.zzb[r2];
    }

    public final zzxr zzd(int r2) {
        return this.zzc[r2];
    }

    public final zzxr zze() {
        return this.zzf;
    }
}
