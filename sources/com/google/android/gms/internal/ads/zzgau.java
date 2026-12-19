package com.google.android.gms.internal.ads;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgau {
    static int zza(int r4) {
        return (int) (((long) Integer.rotateLeft((int) (((long) r4) * (-862048943)), 15)) * 461845907);
    }

    static int zzb(@CheckForNull Object r0) {
        if (r0 != null) goto L4;
        int r1 = 0;
    L6:
        return zza(r1);
    L4:
        r1 = r0.hashCode();
        goto L6
    }
}
