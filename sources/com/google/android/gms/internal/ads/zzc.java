package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc {

    @VisibleForTesting
    static final String zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final String zzk = null;
    private static final String zzl = null;
    private static final String zzm = null;
    private static final String zzn = null;
    private static final String zzo = null;
    private static final String zzp = null;
    private static final String zzq = null;
    private static final String zzr = null;
    public final long zzc;
    public final int zzd;

    @Deprecated
    public final Uri[] zze;
    public final zzbu[] zzf;
    public final int[] zzg;
    public final long[] zzh;
    public final long zzi;
    public final boolean zzj;

    static {
        zzk = Integer.toString(0, 36);
        zzl = Integer.toString(1, 36);
        zzm = Integer.toString(2, 36);
        zzn = Integer.toString(3, 36);
        zzo = Integer.toString(4, 36);
        zzp = Integer.toString(5, 36);
        zzq = Integer.toString(6, 36);
        zzr = Integer.toString(7, 36);
        zza = Integer.toString(8, 36);
        zzb = new zzb();
    }

    public zzc(long r12) {
        this(0, -1, -1, new int[0], new zzbu[0], new long[0], 0, false);
    }

    private zzc(long r1, int r3, int r4, int[] r5, zzbu[] r6, long[] r7, long r8, boolean r10) {
        int r2 = r5.length;
        int r9 = r6.length;
        int r11 = 0;
        if (r2 != r9) goto L5;
        boolean r12 = true;
    L6:
        zzeq.zzd(r12);
        this.zzc = 0;
        this.zzd = r3;
        this.zzg = r5;
        this.zzf = r6;
        this.zzh = r7;
        this.zzi = 0;
        this.zzj = false;
        this.zze = new Uri[r9];
    L7:
        Uri[] r13 = this.zze;
        if (r11 >= r13.length) goto L14;
        zzbu r14 = r6[r11];
        if (r14 != null) goto L12;
        Uri r15 = null;
    L13:
        r13[r11] = r15;
        r11 = r11 + 1;
        goto L7
    L12:
        zzbn r16 = r14.zzd;
        r16.getClass();
        r15 = r16.zzb;
        goto L13
    L14:
        return;
    L5:
        r12 = false;
        goto L6
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (zzc.class != r5.getClass()) goto L19;
        zzc r6 = (zzc) r5;
        if (this.zzd != r6.zzd) goto L19;
        if (Arrays.equals(this.zzf, r6.zzf) == false) goto L19;
        if (Arrays.equals(this.zzg, r6.zzg) == false) goto L19;
        if (Arrays.equals(this.zzh, r6.zzh) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        return ((((((((this.zzd * 31) - 1) * 961) + Arrays.hashCode(this.zzf)) * 31) + Arrays.hashCode(this.zzg)) * 31) + Arrays.hashCode(this.zzh)) * 961;
    }

    public final int zza(@IntRange int r4) {
        int r5 = r4 + 1;
    L3:
        int[] r1 = this.zzg;
        if (r5 >= r1.length) goto L10;
        int r2 = r1[r5];
        if (r2 == 0) goto L10;
        if (r2 == 1) goto L10;
        r5 = r5 + 1;
    L10:
        return r5;
    }

    @CheckResult
    public final zzc zzb(int r15) {
        int[] r16 = this.zzg;
        int r0 = r16.length;
        int r2 = Math.max(0, r0);
        int[] r8 = Arrays.copyOf(r16, r2);
        Arrays.fill(r8, r0, r2, 0);
        long[] r17 = this.zzh;
        int r1 = r17.length;
        int r3 = Math.max(0, r1);
        long[] r10 = Arrays.copyOf(r17, r3);
        Arrays.fill(r10, r1, r3, -9223372036854775807L);
        return new zzc(0, 0, -1, r8, (zzbu[]) Arrays.copyOf(this.zzf, 0), r10, 0, false);
    }
}
