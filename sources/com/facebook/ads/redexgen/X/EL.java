package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EL {
    public static byte[] A05;
    public static String[] A06;
    public final InterfaceC3328Gr A00;
    public final InterfaceC3330Gt A01;
    public final InterfaceC3330Gt A02;
    public final HK A03;
    public final I3 A04;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A05, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] - r6) - 26;
        String[] r2 = A06;
        if (r2[1].length() != r2[6].length()) goto L8;
        A06[5] = "z6hEl1VDyGriGJRg";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A05 = new byte[]{126, -115, -128, 124, -113, -128, 95, 124, -113, 124, 110, -124, -119, -122};
    }

    static {
        A06 = new String[]{"ys79rflcZR", "JvXVVVa5NcPDQ", "Q89GAQFZPNwANkfCdiKH1gvUr6", "fZOyMOuChjfI9gOKYd90JCIRk18sz1rD", "OOW8UfRJew081BUdbBG5Pxzf0VO", "xPmLQSFy3SjaACTv6gu", "e8kFvK5VJCM4F", "4YvHW6"};
        A01();
    }

    public EL(HK r7, InterfaceC3330Gt r8) {
        this(r7, r8, null, null, null);
    }

    public EL(HK r1, InterfaceC3330Gt r2, InterfaceC3330Gt r3, InterfaceC3328Gr r4, I3 r5) {
        AbstractC3336Ha.A01(r2);
        this.A03 = r1;
        this.A02 = r2;
        this.A01 = r3;
        this.A00 = r4;
        this.A04 = r5;
    }

    public final HK A02() {
        return this.A03;
    }

    public final C3702Vk A03(boolean r12) {
        InterfaceC3330Gt r0 = this.A01;
        if (r0 == null) goto L8;
        InterfaceC3331Gu r3 = r0.A4X();
    L5:
        if (r12 == false) goto L10;
        return new C3702Vk(this.A03, C3715Vx.A02, r3, null, 1, null);
    L10:
        if (0 != 0) goto L12;
        C3703Vl r8 = new C3703Vl(this.A03, 2097152);
        InterfaceC3331Gu r6 = this.A02.A4X();
        I3 r2 = this.A04;
        if (r2 != null) goto L17;
    L15:
        InterfaceC3331Gu upstream = r3;
        return new C3702Vk(this.A03, r6, upstream, r8, 1, null);
    L17:
        r6 = new C3707Vp(r6, r2, -1000);
        goto L15
    L12:
        throw new NullPointerException(A00(0, 14, 1));
    L8:
        r3 = new C3714Vw();
        goto L5
    }

    public final I3 A04() {
        I3 r0 = this.A04;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new I3();
    }
}
