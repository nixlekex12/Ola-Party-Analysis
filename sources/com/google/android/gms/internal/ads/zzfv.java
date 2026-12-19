package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfv {
    public static final zzfv zza = null;
    public static final zzfv zzb = null;
    private final int zzc;
    private final int zzd;

    static {
        zza = new zzfv(-1, -1);
        zzb = new zzfv(0, 0);
    }

    public zzfv(int r4, int r5) {
        boolean r0 = false;
        if (r4 == (-1)) goto L5;
        if (r4 >= 0) goto L5;
    L8:
        zzeq.zzd(r0);
        this.zzc = r4;
        this.zzd = r5;
        return;
    L5:
        if (r5 == (-1)) goto L7;
        if (r5 < 0) goto L8;
    L7:
        r0 = true;
        goto L8
    }

    public final boolean equals(@Nullable Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (this != r5) goto L9;
        return true;
    L9:
        if ((r5 instanceof zzfv) == false) goto L15;
        zzfv r6 = (zzfv) r5;
        if (this.zzc != r6.zzc) goto L15;
        if (this.zzd != r6.zzd) goto L15;
        return true;
    L15:
        return false;
    }

    public final int hashCode() {
        int r0 = this.zzc;
        int r1 = r0 << 16;
        int r2 = (r0 >>> 16) | r1;
        return r2 ^ this.zzd;
    }

    public final String toString() {
        return this.zzc + "x" + this.zzd;
    }

    public final int zza() {
        return this.zzd;
    }

    public final int zzb() {
        return this.zzc;
    }
}
