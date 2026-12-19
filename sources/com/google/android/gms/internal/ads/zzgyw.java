package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgyw {
    public static byte[] zza(String r6) {
        if ((r6.length() % 2) != 0) goto L14;
        int r0 = r6.length() / 2;
        byte[] r1 = new byte[r0];
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L12;
        int r3 = r2 + r2;
        int r4 = Character.digit(r6.charAt(r3), 16);
        int r5 = Character.digit(r6.charAt(r3 + 1), 16);
        if (r4 == (-1)) goto L11;
        if (r5 == (-1)) goto L11;
        r1[r2] = (byte) ((r4 * 16) + r5);
        r2 = r2 + 1;
    L11:
        throw new IllegalArgumentException("input is not hexadecimal");
    L12:
        return r1;
    L14:
        throw new IllegalArgumentException("Expected a string of even length");
    }
}
