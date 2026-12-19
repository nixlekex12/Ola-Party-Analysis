package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class zzcf {
    public final int zza;

    public zzcf(int r1, int r2) {
        this.zza = r2;
    }

    public final int zza() {
        int r0 = this.zza;
        if (r0 != 2) goto L5;
        return 10;
    L5:
        if (r0 != 5) goto L7;
        return 11;
    L7:
        if (r0 != 29) goto L9;
        return 12;
    L9:
        if (r0 != 42) goto L11;
        return 16;
    L11:
        if (r0 != 22) goto L13;
        return 1073741824;
    L13:
        if (r0 == 23) goto L16;
        return 0;
    L16:
        return 15;
    }
}
