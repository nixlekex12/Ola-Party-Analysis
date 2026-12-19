package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EC implements XV {
    public static byte[] A03;
    public final long A00;
    public final long[] A01;
    public final long[] A02;

    static {
        A02();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 1);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A03 = new byte[]{71, 75, 29, 9, 25, 2, 107, 47, 42, Utf8.REPLACEMENT_BYTE, 42, 107, 56, 34, 49, 46, 107, 38, 34, 56, 38, 42, Utf8.REPLACEMENT_BYTE, 40, 35, 113, 107, 0, 52, 36, Utf8.REPLACEMENT_BYTE, 5, 51, 51, 61, 51, 36};
    }

    public EC(long[] r1, long[] r2, long r3) {
        this.A02 = r1;
        this.A01 = r2;
        this.A00 = r3;
    }

    public static EC A00(long r17, long r19, By r21, C3361Hz r22) {
        long r2 = r19;
        r22.A0Z(10);
        int numFrames = r22.A08();
        if (numFrames > 0) goto L5;
        return null;
    L5:
        int sampleRate = r21.A03;
        long r7 = numFrames;
        if (sampleRate < 32000) goto L19;
        int r0 = 1152;
    L8:
        long r6 = IF.A0F(r7, ((long) r0) * 1000000, sampleRate);
        int r13 = r22.A0I();
        int numFrames2 = r22.A0I();
        int r15 = r22.A0I();
        r22.A0Z(2);
        long r4 = r2 + ((long) r21.A02);
        long[] r12 = new long[r13];
        long[] r11 = new long[r13];
        int scale = 0;
    L9:
        if (scale >= r13) goto L21;
        r12[scale] = (((long) scale) * r6) / ((long) r13);
        r11[scale] = Math.max(r2, r4);
        switch(r15) {
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L15;
            case 4: goto L14;
            default: goto L12;
        };
    L14:
        int r1 = r22.A0H();
    L18:
        r2 = r2 + ((long) (r1 * numFrames2));
        scale = scale + 1;
        goto L9
    L15:
        r1 = r22.A0G();
        goto L18
    L16:
        r1 = r22.A0I();
        goto L18
    L17:
        r1 = r22.A0E();
        goto L18
    L12:
        return null;
    L21:
        if (r17 == (-1)) goto L26;
        if (r17 == r2) goto L26;
        Log.w(A01(27, 10, 87), A01(2, 25, 74) + r17 + A01(0, 2, 106) + r2);
    L26:
        return new EC(r12, r11, r6);
    L19:
        r0 = 576;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final long A6r() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final C0 A7t(long r9) {
        int r7 = IF.A0B(this.A02, r9, true, true);
        C2 r6 = new C2(this.A02[r7], this.A01[r7]);
        if (r6.A01 >= r9) goto L7;
        int tableIndex = this.A02.length;
        if (r7 == (tableIndex - 1)) goto L7;
        int tableIndex2 = r7 + 1;
        long r4 = this.A02[tableIndex2];
        int tableIndex3 = r7 + 1;
        C2 nextSeekPoint = new C2(r4, this.A01[tableIndex3]);
        return new C0(r6, nextSeekPoint);
    L7:
        return new C0(r6);
    }

    @Override // com.facebook.ads.redexgen.X.XV
    public final long A88(long r4) {
        return this.A02[IF.A0B(this.A01, r4, true, true)];
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final boolean A9I() {
        return true;
    }
}
