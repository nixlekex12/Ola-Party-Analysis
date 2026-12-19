package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgec {
    public static byte zza(long r5) {
        if ((r5 >> 8) != 0) goto L5;
        boolean r0 = true;
    L6:
        zzfyg.zzg(r0, "out of range: %s", r5);
        return (byte) r5;
    L5:
        r0 = false;
        goto L6
    }
}
