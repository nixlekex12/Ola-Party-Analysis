package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgyd {
    public static final void zza(ByteBuffer r3, ByteBuffer r4, ByteBuffer r5, int r6) {
        if (r6 < 0) goto L14;
        if (r4.remaining() < r6) goto L14;
        if (r5.remaining() < r6) goto L14;
        if (r3.remaining() < r6) goto L14;
        int r0 = 0;
    L10:
        if (r0 >= r6) goto L12;
        r3.put((byte) (r4.get() ^ r5.get()));
        r0 = r0 + 1;
        goto L10
    L12:
        return;
    L14:
        throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
    }

    public static byte[] zzb(byte[]... r7) throws GeneralSecurityException {
        int r1 = 0;
        int r2 = 0;
    L3:
        int r3 = r7.length;
        if (r1 >= r3) goto L10;
        int r4 = r7[r1].length;
        if (r2 > (Integer.MAX_VALUE - r4)) goto L9;
        r2 = r2 + r4;
        r1 = r1 + 1;
        goto L3
    L9:
        throw new GeneralSecurityException("exceeded size limit");
    L10:
        byte[] r5 = new byte[r2];
        int r6 = 0;
        int r8 = 0;
    L11:
        if (r6 >= r3) goto L13;
        byte[] r9 = r7[r6];
        int r10 = r9.length;
        System.arraycopy(r9, 0, r5, r8, r10);
        r8 = r8 + r10;
        r6 = r6 + 1;
        goto L11
    L13:
        return r5;
    }

    public static final byte[] zzc(byte[] r2, byte[] r3) {
        int r0 = r2.length;
        if (r0 != r3.length) goto L7;
        return zzd(r2, 0, r3, 0, r0);
    L7:
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    public static final byte[] zzd(byte[] r4, int r5, byte[] r6, int r7, int r8) {
        if ((r4.length - r8) < r5) goto L11;
        if ((r6.length - r8) < r7) goto L11;
        byte[] r0 = new byte[r8];
        int r1 = 0;
    L7:
        if (r1 >= r8) goto L9;
        r0[r1] = (byte) (r4[r1 + r5] ^ r6[r1 + r7]);
        r1 = r1 + 1;
        goto L7
    L9:
        return r0;
    L11:
        throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
    }
}
