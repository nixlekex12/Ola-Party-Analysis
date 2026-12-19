package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzgdv {
    static long zza(String r3, long r4) {
        if (r4 < 0) goto L6;
        return r4;
    L6:
        throw new IllegalArgumentException(r3 + " (" + r4 + ") must be >= 0");
    }

    static void zzb(boolean r1) {
        if (r1 == false) goto L5;
        return;
    L5:
        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
    }
}
