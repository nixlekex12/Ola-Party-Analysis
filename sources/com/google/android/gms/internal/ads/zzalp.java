package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzalp {
    public static void zza(zzalq r8, zzalu r9, zzev r10) {
        int r11 = 0;
    L4:
        if (r11 >= r8.zza()) goto L16;
        long r3 = r8.zzb(r11);
        List r2 = r8.zzc(r3);
        if (r2.isEmpty() == true) goto L13;
        if (r11 == (r8.zza() - 1)) goto L15;
        long r5 = r8.zzb(r11 + 1) - r8.zzb(r11);
        if (r5 <= 0) goto L13;
        r10.zza(new zzaln(r2, r3, r5));
        goto L13
    L15:
        throw new IllegalStateException();
    L13:
        r11 = r11 + 1;
        goto L4
    }
}
