package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X0 implements InterfaceC3244Cy {
    public static byte[] A0E;
    public static String[] A0F;
    public long A00;
    public long A01;
    public C4 A02;
    public D3 A03;
    public String A04;
    public boolean A05;
    public final D4 A06;
    public final D4 A07;
    public final D4 A08;
    public final D4 A09;
    public final D4 A0A;
    public final D7 A0B;
    public final C3361Hz A0C;
    public final boolean[] A0D;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0E, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 41);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        String[] r2 = A0F;
        String r1 = r2[4];
        String r0 = r2[2];
        if (r1.length() == r0.length()) goto L7;
        A0F[3] = "YNSDJ1";
        A0E = new byte[]{121, 3, 7, 4, 99, 84, 80, 85, 84, 67, 126, 69, 78, 83, 91, 78, 72, 95, 78, 79, 11, 74, 88, 91, 78, 72, 95, 116, 89, 74, 95, 66, 68, 116, 66, 79, 72, 11, 93, 74, 71, 94, 78, 17, 11, 78, 81, 92, 93, 87, 23, 80, 93, 78, 91};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0F = new String[]{"NvpEV7R7ZS5uNQ5TFb57EvhjwIZCTQku", "DdUDSiCrGQUoEviiVingxcQFfwNbDa", "hetlnsRY2wqGSQpiRITV", "h6jp2Z", "H3YUjFwBN5I", "HDGGogJPAHFPfOUxVzLcmHcfpTDLo", "fvYnB4Gz7ZvwaQ8Y4EtF6ZMgsdzNJKEV", "DcduA0DmY9P8nwkm6XpLf73k0ckt"};
        A02();
    }

    public X0(D7 r4) {
        this.A0B = r4;
        this.A0D = new boolean[3];
        this.A0A = new D4(32, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
        this.A08 = new D4(33, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
        this.A06 = new D4(34, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
        this.A07 = new D4(39, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
        this.A09 = new D4(40, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
        this.A0C = new C3361Hz();
    }

    public static Format A00(String r17, D4 r18, D4 r19, D4 r20) {
        byte[] r4 = new byte[(r18.A00 + r19.A00) + r20.A00];
        System.arraycopy(r18.A01, 0, r4, 0, r18.A00);
        System.arraycopy(r19.A01, 0, r4, r18.A00, r19.A00);
        System.arraycopy(r20.A01, 0, r4, r18.A00 + r19.A00, r20.A00);
        I0 r3 = new I0(r19.A01, 0, r19.A00);
        r3.A07(44);
        int maxSubLayersMinus1 = r3.A05(3);
        r3.A06();
        r3.A07(88);
        r3.A07(8);
        int r2 = 0;
        int r1 = 0;
    L3:
        if (r1 >= maxSubLayersMinus1) goto L11;
        if (r3.A0A() == false) goto L8;
        r2 = r2 + 89;
    L8:
        if (r3.A0A() == false) goto L10;
        r2 = r2 + 8;
    L10:
        r1 = r1 + 1;
        goto L3
    L11:
        r3.A07(r2);
        if (maxSubLayersMinus1 <= 0) goto L14;
        r3.A07((8 - maxSubLayersMinus1) * 2);
    L14:
        r3.A04();
        int r8 = r3.A04();
        if (r8 != 3) goto L17;
        r3.A06();
    L17:
        int picHeightInLumaSamples = r3.A04();
        int confWinLeftOffset = r3.A04();
        if (A0F[1].length() == 12) goto L74;
        String[] r5 = A0F;
        r5[4] = "a8PzOvYW3xW";
        r5[2] = "i4yWj6LgSPQERWLdQfta";
        if (r3.A0A() == false) goto L28;
        int chromaFormatIdc = r3.A04();
        int r10 = r3.A04();
        int toSkip = r3.A04();
        int r6 = r3.A04();
        int r7 = 1;
        if (r8 == 1) goto L24;
        if (r8 == 2) goto L24;
        int r0 = 1;
    L25:
        if (r8 != 1) goto L27;
        r7 = 2;
    L27:
        picHeightInLumaSamples = picHeightInLumaSamples - ((chromaFormatIdc + r10) * r0);
        confWinLeftOffset = confWinLeftOffset - ((toSkip + r6) * r7);
    L24:
        r0 = 2;
    L28:
        r3.A04();
        r3.A04();
        int r9 = r3.A04();
        if (r3.A0A() == false) goto L33;
        int r11 = 0;
    L31:
        if (r11 > maxSubLayersMinus1) goto L35;
        r3.A04();
        r3.A04();
        r3.A04();
        r11 = r11 + 1;
        goto L31
    L35:
        r3.A04();
        r3.A04();
        r3.A04();
        r3.A04();
        r3.A04();
        r3.A04();
        if (r3.A0A() == true) goto L38;
    L40:
        r3.A07(2);
        if (r3.A0A() == false) goto L43;
        r3.A07(8);
        r3.A04();
        r3.A04();
        r3.A06();
    L43:
        A06(r3);
        if (r3.A0A() == false) goto L49;
        int r12 = 0;
    L47:
        if (r12 >= r3.A04()) goto L49;
        r3.A07((r9 + 4) + 1);
        r12 = r12 + 1;
    L49:
        r3.A07(2);
        float r13 = 1.0f;
        if (r3.A0A() == true) goto L52;
    L59:
        String r14 = A01(45, 10, 17);
        List r15 = Collections.singletonList(r4);
        if (A0F[3].length() == 6) goto L69;
        String[] r16 = A0F;
        r16[7] = "REKIidOCsv4ptzsgivtfnGOww6JG";
        r16[5] = "T94vPaWVm7jdMSWQElc8luWGTOlSo";
        return Format.A03(r17, r14, null, -1, -1, picHeightInLumaSamples, confWinLeftOffset, -1.0f, r15, -1, r13, null);
    L69:
        String[] r21 = A0F;
        r21[7] = "W2GdBlThEFkhmpYhDIzNH9YY1BaI";
        r21[5] = "0yDCfDeoWht2juYgXJKTHBbNY9ana";
        return Format.A03(r17, r14, null, -1, -1, picHeightInLumaSamples, confWinLeftOffset, -1.0f, r15, -1, r13, null);
    L52:
        if (r3.A0A() == false) goto L59;
        int picWidthInLumaSamples = r3.A05(8);
        if (picWidthInLumaSamples != 255) goto L63;
        int r22 = r3.A05(16);
        int r23 = r3.A05(16);
        if (r22 == 0) goto L59;
        if (r23 == 0) goto L59;
        r13 = r22 / r23;
        goto L59
    L63:
        float[] r24 = AbstractC3357Hv.A04;
        String[] r25 = A0F;
        if (r25[4].length() == r25[2].length()) goto L72;
        String[] r26 = A0F;
        r26[4] = "Mq8kmMTSiz0";
        r26[2] = "TBAE07oWZ5Khy7farxDr";
        if (picWidthInLumaSamples >= r24.length) goto L68;
        r13 = AbstractC3357Hv.A04[picWidthInLumaSamples];
        goto L59
    L68:
        Log.w(A01(0, 10, 24), A01(10, 35, 2) + picWidthInLumaSamples);
        goto L59
    L72:
        throw new RuntimeException();
    L38:
        if (r3.A0A() == false) goto L40;
        A05(r3);
        goto L40
    L33:
        r11 = maxSubLayersMinus1;
        goto L31
    L74:
        throw new RuntimeException();
    }

    private void A03(long r6, int r8, int r9, long r10) {
        if (this.A05 == false) goto L14;
        this.A03.A02(r6, r8);
    L6:
        if (this.A07.A04(r9) == false) goto L11;
        D4 r4 = this.A07;
        if (A0F[1].length() == 12) goto L22;
        A0F[3] = "Yba7mj";
        int r2 = AbstractC3357Hv.A02(r4.A01, this.A07.A00);
        this.A0C.A0b(this.A07.A01, r2);
        this.A0C.A0Z(5);
        this.A0B.A02(r10, this.A0C);
        goto L11
    L22:
        throw new RuntimeException();
    L11:
        if (this.A09.A04(r9) == false) goto L23;
        int r3 = AbstractC3357Hv.A02(this.A09.A01, this.A09.A00);
        this.A0C.A0b(this.A09.A01, r3);
        this.A0C.A0Z(5);
        this.A0B.A02(r10, this.A0C);
        return;
    L23:
        return;
    L14:
        this.A0A.A04(r9);
        this.A08.A04(r9);
        this.A06.A04(r9);
        if (this.A0A.A03() == false) goto L6;
        if (this.A08.A03() == false) goto L6;
        if (this.A06.A03() == false) goto L6;
        this.A02.A5n(A00(this.A04, this.A0A, this.A08, this.A06));
        this.A05 = true;
        goto L6
    }

    private void A04(long r8, int r10, int r11, long r12) {
        if (this.A05 == false) goto L7;
        this.A03.A03(r8, r10, r11, r12);
    L5:
        this.A07.A01(r11);
        this.A09.A01(r11);
        return;
    L7:
        this.A0A.A01(r11);
        this.A08.A01(r11);
        this.A06.A01(r11);
        goto L5
    }

    public static void A05(I0 r6) {
        int i = 0;
    L4:
        if (i >= 4) goto L22;
        int r3 = 0;
    L7:
        if (r3 >= 6) goto L21;
        int matrixId = 1;
        if (r6.A0A() == true) goto L15;
        r6.A04();
    L12:
        if (i != 3) goto L14;
        matrixId = 3;
    L14:
        r3 = r3 + matrixId;
        goto L7
    L15:
        int sizeId = i << 1;
        int r1 = Math.min(64, 1 << (sizeId + 4));
        if (i <= 1) goto L18;
        r6.A03();
    L18:
        int sizeId2 = 0;
    L19:
        if (sizeId2 >= r1) goto L12;
        r6.A03();
        sizeId2 = sizeId2 + 1;
        goto L19
    L21:
        i = i + 1;
        goto L4
    }

    public static void A06(I0 r7) {
        int r6 = r7.A04();
        boolean r5 = false;
        int numNegativePics = 0;
        int stRpsIdx = 0;
    L3:
        if (stRpsIdx >= r6) goto L20;
        if (stRpsIdx == 0) goto L6;
        r5 = r7.A0A();
    L6:
        if (r5 == false) goto L13;
        r7.A06();
        r7.A04();
        int r1 = 0;
    L8:
        if (r1 > numNegativePics) goto L19;
        if (r7.A0A() == false) goto L12;
        r7.A06();
    L12:
        r1 = r1 + 1;
    L19:
        stRpsIdx = stRpsIdx + 1;
        goto L3
    L13:
        int previousNumDeltaPocs = r7.A04();
        int r2 = r7.A04();
        numNegativePics = previousNumDeltaPocs + r2;
        int numShortTermRefPicSets = 0;
    L14:
        if (numShortTermRefPicSets >= previousNumDeltaPocs) goto L16;
        r7.A04();
        r7.A06();
        numShortTermRefPicSets = numShortTermRefPicSets + 1;
        goto L14
    L16:
        int numShortTermRefPicSets2 = 0;
    L17:
        if (numShortTermRefPicSets2 >= r2) goto L19;
        r7.A04();
        r7.A06();
        numShortTermRefPicSets2 = numShortTermRefPicSets2 + 1;
        goto L17
    }

    private void A07(byte[] r2, int r3, int r4) {
        if (this.A05 == false) goto L7;
        this.A03.A04(r2, r3, r4);
    L5:
        this.A07.A02(r2, r3, r4);
        this.A09.A02(r2, r3, r4);
        return;
    L7:
        this.A0A.A02(r2, r3, r4);
        this.A08.A02(r2, r3, r4);
        this.A06.A02(r2, r3, r4);
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4R(C3361Hz r19) {
    L3:
        int r5 = r19.A04();
        if (A0F[1].length() == 12) goto L23;
        String[] r2 = A0F;
        r2[0] = "AvzYB124iDQiX3hdxqfkLksaQ25q0Ga1";
        r2[6] = "Nv2bR4D3VQ28suo5ivBlL2099SuCEJEb";
        if (r5 <= 0) goto L21;
        int limit = r19.A06();
        int r6 = r19.A07();
        byte[] r7 = r19.A00;
        long r8 = this.A01;
        int offset = r19.A04();
        this.A01 = r8 + ((long) offset);
        C4 r1 = this.A02;
        int offset2 = r19.A04();
        r1.AFR(r19, offset2);
    L8:
        if (limit >= r6) goto L3;
        int r4 = AbstractC3357Hv.A04(r7, limit, r6, this.A0D);
        if (r4 == r6) goto L11;
        int bytesWrittenPastPosition = AbstractC3357Hv.A00(r7, r4);
        int r3 = r4 - limit;
        if (r3 <= 0) goto L16;
        A07(r7, limit, r4);
    L16:
        int r10 = r6 - r4;
        long r9 = this.A01 - ((long) r10);
        if (r3 >= 0) goto L20;
        int offset3 = -r3;
    L19:
        A03(r9, r10, offset3, this.A00);
        long absolutePosition = this.A00;
        A04(r9, r10, bytesWrittenPastPosition, absolutePosition);
        limit = r4 + 3;
        goto L8
    L20:
        offset3 = 0;
        goto L19
    L11:
        A07(r7, limit, r6);
        return;
    L21:
        return;
    L23:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4p(InterfaceC3220Bu r3, DC r4) {
        r4.A05();
        this.A04 = r4.A04();
        C4 r1 = r3.AGi(r4.A03(), 2);
        this.A02 = r1;
        this.A03 = new D3(r1);
        this.A0B.A03(r3, r4);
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
        this.A0A.A00();
        this.A08.A00();
        this.A06.A00();
        this.A07.A00();
        this.A09.A00();
        this.A03.A01();
        this.A01 = 0;
    }
}
