package com.facebook.ads.redexgen.X;

import android.media.MediaFormat;
import com.facebook.ads.internal.exoplayer2.thirdparty.video.ColorInfo;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class DS {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 116);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{45, 57, 54, 57, 60, -9, 60, 43, 56, 49, 47, -11, 1, -2, 1, 4, -65, 5, 6, -13, 0, -10, -13, 4, -10, 18, 30, 27, 30, 33, -36, 35, 33, 16, 29, 34, 21, 20, 33, 3, 19, 4, -51, -14, -18, -4, -73, -3, -2, -21, -2, -13, -19, -73, -13, -8, -16, -7};
    }

    static {
        A01 = new String[]{"baVHNJzNANFnY1sXkXZczBpKXzzSELDJ", "FJDCDULbybk31yXIvavqVvo2MicyH1aO", "K5IelWz6", "FdTbrt0ZL", "L8wW0lj5Otl6fi1MjRxzAQsIUgUke571", "mk5Gt8c3oV5jI8LyKcE86", "7JcRYM5esVvDeFOwjRyEQKpjADMcRwiD", "vrbl2XRh5nY8mdFWk2TMR4MRI9Bh0"};
        A01();
    }

    public static void A02(MediaFormat r3, ColorInfo r4) {
        if (r4 == null) goto L5;
        A04(r3, A00(25, 14, 59), r4.A03);
        A04(r3, A00(11, 14, 30), r4.A02);
        A04(r3, A00(0, 11, 86), r4.A01);
        A05(r3, A00(43, 15, 22), r4.A04);
        return;
    }

    public static void A03(MediaFormat r1, String r2, float r3) {
        if (r3 == (-1.0f)) goto L6;
        r1.setFloat(r2, r3);
        return;
    }

    public static void A04(MediaFormat r1, String r2, int r3) {
        if (r3 == (-1)) goto L6;
        r1.setInteger(r2, r3);
        return;
    }

    public static void A05(MediaFormat r1, String r2, byte[] r3) {
        if (r3 == null) goto L5;
        r1.setByteBuffer(r2, ByteBuffer.wrap(r3));
        return;
    }

    public static void A06(MediaFormat r5, List<byte[]> r6) {
        int r4 = 0;
    L3:
        int r3 = r6.size();
        if (A01[2].length() != 8) goto L6;
        A01[0] = "5g98DeOKXRonF2SHWvMVynJwaAQ3gOVI";
        if (r4 >= r3) goto L10;
        r5.setByteBuffer(A00(39, 4, 44) + r4, ByteBuffer.wrap(r6.get(r4)));
        r4 = r4 + 1;
        goto L3
    L10:
        return;
    L6:
        throw new RuntimeException();
    }
}
