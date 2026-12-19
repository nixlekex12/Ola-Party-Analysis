package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgsz {
    public static byte[] zza(byte[] r7) {
        if (r7.length != 16) goto L14;
        byte[] r0 = new byte[16];
        int r3 = 0;
    L6:
        if (r3 >= 16) goto L11;
        int r5 = r3 + 1;
        byte r6 = r7[r3];
        byte r8 = (byte) ((r6 + r6) & 254);
        r0[r3] = r8;
        if (r3 >= 15) goto L10;
        r0[r3] = (byte) (((r7[r5] >> 7) & 1) | r8);
    L10:
        r3 = r5;
        goto L6
    L11:
        byte r1 = r0[15];
        r0[15] = (byte) (((byte) ((r7[0] >> 7) & 135)) ^ r1);
        return r0;
    L14:
        throw new IllegalArgumentException("value must be a block.");
    }
}
