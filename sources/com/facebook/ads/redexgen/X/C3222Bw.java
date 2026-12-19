package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.CommentFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.InternalFrame;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3222Bw {
    public static byte[] A02;
    public static String[] A03;
    public static final InterfaceC3251Di A04 = null;
    public static final Pattern A05 = null;
    public int A00;
    public int A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 38);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{87, 41, 82, 57, 36, 48, 104, 36, 111, 72, 36, 79, 84, 114, 49, 116, 41, 33, 82, 57, 36, 48, 104, 36, 111, 72, 36, 79, 84, 114, 49, 116, 32, 41, 33, 82, 57, 36, 48, 104, 36, 111, 72, 36, 79, 84, 114, 49, 116, 32, 74, 70, 68, 7, 72, 89, 89, 69, 76, 7, 64, 125, 92, 71, 76, 90, 43, 22, 55, 44, 17, 15, 18, 0};
    }

    static {
        A03 = new String[]{"I7u5SMwnia1LjR8q2dDSZ1ZxyvAUDNjZ", "lA52iG6YY0NJNsRtQCweAmt1bj2X", "2qXiYNq9KlAFUySgaSTQYzQ4aWQihc1C", "j3GaPat5F4JzB2k2u38FDmanRSccFQ7x", "Rgx4knYMi3WRjmVXMYvkXYj", "jdUpLioS3ej7GnR7zzwjeYlHhGFO", "z8YFUav71iIZ039OmPtsZmkN2j2dK8kW", "CjGTtkLliNi5lySdeHdx4jpczrbS9nvg"};
        A01();
        A04 = new C3751Xk();
        A05 = Pattern.compile(A00(0, 50, 47));
    }

    public C3222Bw() {
        this.A00 = -1;
        this.A01 = -1;
    }

    private boolean A02(String r6) {
        Matcher r4 = A05.matcher(r6);
        if (r4.find() == true) goto L13;
        return false;
    L13:
        int r1 = Integer.parseInt(r4.group(1), 16);     // Catch: NumberFormatException -> L12
        int r0 = Integer.parseInt(r4.group(2), 16);     // Catch: NumberFormatException -> L12
        if (r1 > 0) goto L8;
        if (r0 > 0) goto L8;
        return false;
    L8:
        this.A00 = r1;     // Catch: NumberFormatException -> L12
        this.A01 = r0;     // Catch: NumberFormatException -> L12
        return true;
    L16:
        return false;
    }

    public final boolean A03() {
        if (this.A00 != (-1)) goto L5;
    L8:
        return false;
    L5:
        if (this.A01 == (-1)) goto L8;
        return true;
    }

    public final boolean A04(int r3) {
        int encoderPadding = r3 >> 12;
        int encoderDelay = r3 & 4095;
        if (encoderPadding > 0) goto L5;
        if (encoderDelay > 0) goto L5;
        return false;
    L5:
        this.A00 = encoderPadding;
        this.A01 = encoderDelay;
        return true;
    }

    public final boolean A05(Metadata r9) {
        int r3 = 0;
    L3:
        int i = r9.A00();
        if (r3 >= i) goto L26;
        Metadata.Entry r4 = r9.A01(r3);
        boolean r7 = r4 instanceof CommentFrame;
        String r5 = A00(66, 8, 100);
        if (r7 == false) goto L17;
        CommentFrame r6 = (CommentFrame) r4;
        String[] r2 = A03;
        String r1 = r2[6];
        String r8 = r2[3];
        int r10 = r1.charAt(21);
        int i2 = r8.charAt(21);
        if (r10 != i2) goto L10;
        A03[2] = "qNstZA7UFnX3Ahz0Wj5J3oCW9XwBWpVm";
        if (r5.equals(r6.A00) == false) goto L25;
        if (A02(r6.A02) == false) goto L25;
        return true;
    L25:
        r3 = r3 + 1;
        goto L3
    L10:
        throw new RuntimeException();
    L17:
        if ((r4 instanceof InternalFrame) == false) goto L25;
        InternalFrame r11 = (InternalFrame) r4;
        if (A00(50, 16, 15).equals(r11.A01) == false) goto L25;
        if (r5.equals(r11.A00) == false) goto L25;
        if (A02(r11.A02) == false) goto L25;
        return true;
    L26:
        return false;
    }
}
