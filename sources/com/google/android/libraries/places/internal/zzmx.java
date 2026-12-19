package com.google.android.libraries.places.internal;

import java.math.RoundingMode;
import java.util.Arrays;
import javax.annotation.CheckForNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzmx {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean zzh;

    zzmx(String r10, char[] r11) {
        byte[] r1 = new byte[TJ.FLAG_FORCESSE3];
        Arrays.fill(r1, (byte) -1);
        int r4 = 0;
    L4:
        if (r4 >= r11.length) goto L14;
        char r5 = r11[r4];
        boolean r6 = true;
        if (r5 >= 128) goto L8;
        boolean r7 = true;
    L9:
        zziy.zzf(r7, "Non-ASCII character: %s", r5);
        if (r1[r5] == (-1)) goto L13;
        r6 = false;
    L13:
        zziy.zzf(r6, "Duplicate character: %s", r5);
        r1[r5] = (byte) r4;
        r4 = r4 + 1;
        goto L4
    L8:
        r7 = false;
        goto L9
    L14:
        this(r10, r11, r1, false);
    }

    private zzmx(String r4, char[] r5, byte[] r6, boolean r7) {
        this.zze = r4;
        r5.getClass();
        this.zzf = r5;
        int r8 = r5.length;     // Catch: ArithmeticException -> L10
        int r9 = zzadj.zzb(r8, RoundingMode.UNNECESSARY);     // Catch: ArithmeticException -> L10
        this.zzb = r9;     // Catch: ArithmeticException -> L10
        int r10 = Integer.numberOfTrailingZeros(r9);
        int r0 = 1 << (3 - r10);
        this.zzc = r0;
        this.zzd = r9 >> r10;
        this.zza = r8 - 1;
        this.zzg = r6;
        boolean[] r11 = new boolean[r0];
        int r12 = 0;
    L6:
        if (r12 >= this.zzd) goto L8;
        r11[zzadj.zza(r12 * 8, this.zzb, RoundingMode.CEILING)] = true;
        r12 = r12 + 1;
        goto L6
    L8:
        this.zzh = false;
        return;
    L10:
        e = move-exception;
        throw new IllegalArgumentException("Illegal alphabet length " + r5.length, e);
    }

    static /* bridge */ /* synthetic */ char[] zzc(zzmx r0) {
        return r0.zzf;
    }

    public final boolean equals(@CheckForNull Object r3) {
        if ((r3 instanceof zzmx) == false) goto L8;
        zzmx r4 = (zzmx) r3;
        boolean r0 = r4.zzh;
        if (Arrays.equals(this.zzf, r4.zzf) == false) goto L8;
        return true;
    L8:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzf) + 1237;
    }

    public final String toString() {
        return this.zze;
    }

    final char zza(int r2) {
        return this.zzf[r2];
    }

    public final boolean zzb(char r2) {
        if (this.zzg[61] == (-1)) goto L6;
        return true;
    L6:
        return false;
    }
}
