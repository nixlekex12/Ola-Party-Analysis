package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgze {
    private final byte[] zza;

    private zzgze(byte[] r2, int r3, int r4) {
        byte[] r5 = new byte[r4];
        this.zza = r5;
        System.arraycopy(r2, 0, r5, 0, r4);
    }

    public static zzgze zzb(byte[] r3) {
        if (r3 == null) goto L6;
        return new zzgze(r3, 0, r3.length);
    L6:
        throw new NullPointerException("data must be non-null");
    }

    public final boolean equals(Object r2) {
        if ((r2 instanceof zzgze) == true) goto L7;
        return false;
    L7:
        return Arrays.equals(((zzgze) r2).zza, this.zza);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zza);
    }

    public final String toString() {
        byte[] r0 = this.zza;
        int r1 = r0.length;
        StringBuilder r2 = new StringBuilder(r1 + r1);
        int r3 = 0;
    L4:
        if (r3 >= r0.length) goto L7;
        int r4 = r0[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r2.append("0123456789abcdef".charAt(r4 >> 4));
        r2.append("0123456789abcdef".charAt(r4 & 15));
        r3 = r3 + 1;
        goto L4
    L7:
        return "Bytes(" + r2.toString() + ")";
    }

    public final int zza() {
        return this.zza.length;
    }

    public final byte[] zzc() {
        byte[] r0 = this.zza;
        int r1 = r0.length;
        byte[] r2 = new byte[r1];
        System.arraycopy(r0, 0, r2, 0, r1);
        return r2;
    }
}
