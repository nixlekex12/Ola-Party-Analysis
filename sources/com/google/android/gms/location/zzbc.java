package com.google.android.gms.location;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbc {
    public static int zza(int r4) {
        if (r4 == 0) goto L8;
        if (r4 == 1) goto L8;
        if (r4 != 2) goto L7;
        r4 = 2;
        goto L8
    L7:
        boolean r0 = false;
    L9:
        Preconditions.checkArgument(r0, "granularity %d must be a Granularity.GRANULARITY_* constants", new Object[]{Integer.valueOf(r4)});
        return r4;
    L8:
        r0 = true;
        goto L9
    }

    public static String zzb(int r1) {
        if (r1 != 0) goto L4;
        return "GRANULARITY_PERMISSION_LEVEL";
    L4:
        if (r1 != 1) goto L6;
        return "GRANULARITY_COARSE";
    L6:
        if (r1 != 2) goto L10;
        return "GRANULARITY_FINE";
    L10:
        throw new IllegalArgumentException();
    }
}
