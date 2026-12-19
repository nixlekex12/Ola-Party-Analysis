package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgea extends zzgeb {
    static /* bridge */ /* synthetic */ int zza(int[] r1, int r2, int r3, int r4) {
    L2:
        if (r3 >= r4) goto L7;
        if (r1[r3] == r2) goto L11;
        r3 = r3 + 1;
        goto L2
    L11:
        return r3;
    L7:
        return -1;
    }

    public static int zzb(long r4) {
        int r0 = (int) r4;
        if (r0 != r4) goto L5;
        boolean r1 = true;
    L6:
        zzfyg.zzg(r1, "Out of range: %s", r4);
        return r0;
    L5:
        r1 = false;
        goto L6
    }

    public static int zzc(int r2, int r3, int r4) {
        zzfyg.zzh(true, "min (%s) must be less than or equal to max (%s)", r3, 1073741823);
        return Math.min(Math.max(r2, r3), 1073741823);
    }

    public static int zzd(byte[] r6) {
        int r0 = r6.length;
        if (r0 < 4) goto L5;
        boolean r4 = true;
    L6:
        zzfyg.zzh(r4, "array too small: %s < %s", r0, 4);
        int r1 = r6[0] << 24;
        int r2 = r6[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r3 = r6[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return (r6[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r1 | (r2 << 16)) | (r3 << 8));
    L5:
        r4 = false;
        goto L6
    }

    public static int zze(long r3) {
        if (r3 <= 2147483647L) goto L7;
        return Integer.MAX_VALUE;
    L7:
        if (r3 >= (-2147483648L)) goto L11;
        return Integer.MIN_VALUE;
    L11:
        return (int) r3;
    }

    public static List zzf(int... r3) {
        int r0 = r3.length;
        if (r0 != 0) goto L7;
        return Collections.emptyList();
    L7:
        return new zzgdz(r3, 0, r0);
    }

    public static int[] zzg(Collection r4) {
        Object[] r5 = r4.toArray();
        int r0 = r5.length;
        int[] r1 = new int[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        Object r3 = r5[r2];
        r3.getClass();
        r1[r2] = ((Number) r3).intValue();
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }
}
