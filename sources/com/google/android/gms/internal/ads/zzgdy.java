package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgdy implements Serializable {
    private static final zzgdy zza = null;
    private final int[] zzb;
    private final int zzc;

    static {
        zza = new zzgdy(new int[0], 0, 0);
    }

    private zzgdy(int[] r1, int r2, int r3) {
        this.zzb = r1;
        this.zzc = r3;
    }

    public static zzgdy zzb(int[] r3) {
        int[] r4 = Arrays.copyOf(r3, r3.length);
        return new zzgdy(r4, 0, r4.length);
    }

    public static zzgdy zzc() {
        return zza;
    }

    public final boolean equals(@CheckForNull Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzgdy) == true) goto L8;
        return false;
    L8:
        zzgdy r7 = (zzgdy) r6;
        if (this.zzc != r7.zzc) goto L18;
        int r1 = 0;
    L12:
        if (r1 >= this.zzc) goto L17;
        if (zza(r1) != r7.zza(r1)) goto L15;
        r1 = r1 + 1;
        goto L12
    L15:
        return false;
    L17:
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        int r0 = 1;
        int r1 = 0;
    L4:
        if (r1 >= this.zzc) goto L6;
        r0 = (r0 * 31) + this.zzb[r1];
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    public final String toString() {
        int r0 = this.zzc;
        if (r0 == 0) goto L10;
        StringBuilder r1 = new StringBuilder(r0 * 5);
        r1.append('[');
        r1.append(this.zzb[0]);
        int r2 = 1;
    L6:
        if (r2 >= this.zzc) goto L8;
        r1.append(", ");
        r1.append(this.zzb[r2]);
        r2 = r2 + 1;
        goto L6
    L8:
        r1.append(']');
        return r1.toString();
    L10:
        return "[]";
    }

    public final int zza(int r3) {
        zzfyg.zza(r3, this.zzc, "index");
        return this.zzb[r3];
    }
}
