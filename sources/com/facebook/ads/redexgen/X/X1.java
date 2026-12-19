package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X1 implements InterfaceC3244Cy {
    public static byte[] A0E;
    public static String[] A0F;
    public long A00;
    public long A01;
    public C4 A02;
    public D2 A03;
    public String A04;
    public boolean A05;
    public final D4 A06;
    public final D4 A07;
    public final D4 A08;
    public final D7 A09;
    public final C3361Hz A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean[] A0D;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0E, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 73);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A0E = new byte[]{-47, -60, -65, -64, -54, -118, -68, -47, -66};
    }

    static {
        A0F = new String[]{"FmtBUqGmzQvxm47AtoGl5GE", "5iXLyJPyDLcaPMUjk1v5bxBpoPhfo", "hif1Xiw3z0OLVixA8K1yUZiszA96", "VzETX2BwbL5Y", "rXQDE7FzOjIY2cTlxG1EbFIaNFkq3NBz", "hyxBaGmEw9nsGl9VO3HFyZpkQthqrgGl", "hfnp76HvDzKR", "cXQxcUyRSwddwq1B1B5vUbLw26Cn"};
        A01();
    }

    public X1(D7 r4, boolean r5, boolean r6) {
        this.A09 = r4;
        this.A0B = r5;
        this.A0C = r6;
        this.A0D = new boolean[3];
        this.A08 = new D4(7, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
        this.A06 = new D4(8, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
        this.A07 = new D4(6, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
        this.A0A = new C3361Hz();
    }

    private void A02(long r22, int r24, int r25, long r26) {
        if (this.A05 == true) goto L5;
    L6:
        this.A08.A04(r25);
        this.A06.A04(r25);
        if (this.A05 == true) goto L21;
        if (this.A08.A03() == true) goto L11;
    L14:
        if (this.A07.A04(r25) == false) goto L18;
        D4 r3 = this.A07;
        String[] r2 = A0F;
        String r1 = r2[4];
        String r4 = r2[5];
        if (r1.charAt(26) == r4.charAt(26)) goto L27;
        String[] r5 = A0F;
        r5[4] = "MYiVFEqyRoVR8PpaQvBVtWO0d80axIUe";
        r5[5] = "WESehlM6UD3i8IXgr5ZdByrcv93bSxFf";
        int unescapedLength = AbstractC3357Hv.A02(r3.A01, this.A07.A00);
        this.A0A.A0b(this.A07.A01, unescapedLength);
        this.A0A.A0Y(4);
        this.A09.A02(r26, this.A0A);
        goto L18
    L27:
        throw new RuntimeException();
    L18:
        this.A03.A02(r22, r24);
        return;
    L11:
        if (this.A06.A03() == false) goto L14;
        ArrayList r6 = new ArrayList();
        r6.add(Arrays.copyOf(this.A08.A01, this.A08.A00));
        r6.add(Arrays.copyOf(this.A06.A01, this.A06.A00));
        C3356Hu spsData = AbstractC3357Hv.A06(this.A08.A01, 3, this.A08.A00);
        C3355Ht r7 = AbstractC3357Hv.A05(this.A06.A01, 3, this.A06.A00);
        this.A02.A5n(Format.A03(this.A04, A00(0, 9, 18), null, -1, -1, spsData.A06, spsData.A02, -1.0f, r6, -1, spsData.A00, null));
        this.A05 = true;
        this.A03.A05(spsData);
        this.A03.A04(r7);
        this.A08.A00();
        this.A06.A00();
        goto L14
    L21:
        if (this.A08.A03() == false) goto L24;
        C3356Hu r8 = AbstractC3357Hv.A06(this.A08.A01, 3, this.A08.A00);
        this.A03.A05(r8);
        this.A08.A00();
        goto L14
    L24:
        if (this.A06.A03() == false) goto L14;
        C3355Ht r9 = AbstractC3357Hv.A05(this.A06.A01, 3, this.A06.A00);
        this.A03.A04(r9);
        this.A06.A00();
        goto L14
    L5:
        if (this.A03.A07() == false) goto L14;
        goto L6
    }

    private void A03(long r7, int r9, long r10) {
        if (this.A05 == true) goto L5;
    L6:
        this.A08.A01(r9);
        this.A06.A01(r9);
    L7:
        this.A07.A01(r9);
        this.A03.A03(r7, r9, r10);
        return;
    L5:
        if (this.A03.A07() == false) goto L7;
        goto L6
    }

    private void A04(byte[] r2, int r3, int r4) {
        if (this.A05 == true) goto L5;
    L6:
        this.A08.A02(r2, r3, r4);
        this.A06.A02(r2, r3, r4);
    L7:
        this.A07.A02(r2, r3, r4);
        this.A03.A06(r2, r3, r4);
        return;
    L5:
        if (this.A03.A07() == false) goto L7;
        goto L6
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4R(C3361Hz r18) {
        int r8 = r18.A06();
        int r4 = r18.A07();
        byte[] r3 = r18.A00;
        long r6 = this.A01;
        int offset = r18.A04();
        this.A01 = r6 + ((long) offset);
        C4 r1 = this.A02;
        int offset2 = r18.A04();
        r1.AFR(r18, offset2);
    L3:
        int r2 = AbstractC3357Hv.A04(r3, r8, r4, this.A0D);
        if (r2 == r4) goto L5;
        int lengthToNalUnit = AbstractC3357Hv.A01(r3, r2);
        int r7 = r2 - r8;
        String[] r9 = A0F;
        String r5 = r9[3];
        String r0 = r9[6];
        if (r5.length() != r0.length()) goto L10;
        String[] r10 = A0F;
        r10[3] = "lQl99M6qnQlq";
        r10[6] = "jJKIbaSVKHql";
        if (r7 <= 0) goto L14;
        A04(r3, r8, r2);
    L14:
        int r11 = r4 - r2;
        long r12 = this.A01 - ((long) r11);
        if (r7 >= 0) goto L21;
        int offset3 = -r7;
        String[] r13 = A0F;
        String r14 = r13[7];
        String r15 = r13[2];
        if (r14.length() == r15.length()) goto L20;
        String[] r16 = A0F;
        r16[7] = "CFaupTF247UissJwn80OFqAOj9Vx";
        r16[2] = "5OzpI30ijAeJlsq8Y1OyIdlDADpj";
    L19:
        A02(r12, r11, offset3, this.A00);
        A03(r12, lengthToNalUnit, this.A00);
        r8 = r2 + 3;
        goto L3
    L20:
        String[] r17 = A0F;
        r17[1] = "eqTKDwhJaRXE4qM7uaf5ert1lQX8N";
        r17[0] = "XXULpdZ36j09HmRAAM7fCX7";
        goto L19
    L21:
        offset3 = 0;
        goto L19
    L10:
        throw new RuntimeException();
    L5:
        A04(r3, r8, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4p(InterfaceC3220Bu r5, DC r6) {
        r6.A05();
        this.A04 = r6.A04();
        C4 r3 = r5.AGi(r6.A03(), 2);
        this.A02 = r3;
        this.A03 = new D2(r3, this.A0B, this.A0C);
        this.A09.A03(r5, r6);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADs() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADt(long r1, boolean r3) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void AFg() {
        AbstractC3357Hv.A0B(this.A0D);
        this.A08.A00();
        this.A06.A00();
        this.A07.A00();
        this.A03.A01();
        this.A01 = 0;
    }
}
