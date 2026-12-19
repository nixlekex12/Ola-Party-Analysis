package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzil extends zzik {
    zzil(char r1) {
    }

    public final String toString() {
        char[] r0 = {'\\', 'u', 0, 0, 0, 0};
        int r1 = 0;
        int r2 = 46;
    L4:
        if (r1 >= 4) goto L7;
        r0[5 - r1] = "0123456789ABCDEF".charAt(r2 & 15);
        r2 = r2 >> 4;
        r1 = r1 + 1;
        goto L4
    L7:
        return "CharMatcher.is('" + String.copyValueOf(r0) + "')";
    }
}
