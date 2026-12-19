package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3742Xb extends C6 {
    public static byte[] A05;
    public static String[] A06;
    public int A00;
    public int A01;
    public boolean A02;
    public final C3361Hz A03;
    public final C3361Hz A04;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 63);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A05 = new byte[]{71, 120, 117, 116, 126, 49, 119, 126, 99, 124, 112, 101, 49, 127, 126, 101, 49, 98, 100, 97, 97, 126, 99, 101, 116, 117, 43, 49, 39, 56, 53, 52, 62, 126, 48, 39, 50};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.C6
    public final void A0B(C3361Hz r18, long r19) throws C31699v {
        int r5 = r18.A0E();
        long r8 = r19 + (((long) r18.A09()) * 1000);
        if (r5 != 0) goto L9;
        if (this.A02 == true) goto L9;
        C3361Hz r3 = new C3361Hz(new byte[r18.A04()]);
        r18.A0c(r3.A00, 0, r18.A04());
        IH r4 = IH.A00(r3);
        this.A01 = r4.A02;
        Format r2 = Format.A03(null, A00(28, 9, 110), null, -1, -1, r4.A03, r4.A01, -1.0f, r4.A04, -1, r4.A00, null);
        this.A00.A5n(r2);
        this.A02 = true;
        return;
    L9:
        if (r5 == 1) goto L11;
        return;
    L11:
        if (this.A02 == false) goto L22;
        byte[] r6 = this.A03.A00;
        r6[0] = 0;
        r6[1] = 0;
        r6[2] = 0;
        int r7 = 4 - this.A01;
        int r11 = 0;
    L14:
        if (r18.A04() <= 0) goto L16;
        r18.A0c(this.A03.A00, r7, this.A01);
        this.A03.A0Y(0);
        int r9 = this.A03.A0H();
        this.A04.A0Y(0);
        this.A00.AFR(this.A04, 4);
        this.A00.AFR(r18, r9);
        r11 = (r11 + 4) + r9;
        goto L14
    L16:
        C4 r10 = this.A00;
        int r12 = 1;
        if (this.A00 != 1) goto L19;
    L18:
        r10.AFS(r8, r12, r11, 0, null);
        return;
    L19:
        r12 = 0;
        goto L18
    }

    static {
        A06 = new String[]{"S6oix22WW3XrOL6PgcbxfAkEtHdPkPhf", "4OWz7hl1Zq8qyI8tM", "clV1g7mDIxTidmwZ1CuuG8s1lTi1VXAM", "4pPGx9", "ltKNubnfMHDxlo41G", "61sVTIAUswj0oFXzD6", "V6Pb0wOPN8cWCdQmqK9dHxyDUr6EkDd0", "qXRSabgl4tCI0bSRqPqCbhaUnodlSpfB"};
        A01();
    }

    public C3742Xb(C4 r3) {
        super(r3);
        this.A04 = new C3361Hz(AbstractC3357Hv.A03);
        this.A03 = new C3361Hz(4);
    }

    @Override // com.facebook.ads.redexgen.X.C6
    public final boolean A0C(C3361Hz r7) throws C3743Xc {
        int frameType = r7.A0E();
        int header = frameType >> 4;
        int r5 = header & 15;
        int r4 = frameType & 15;
        if (r4 != 7) goto L14;
        this.A00 = r5;
        if (A06[2].charAt(25) == 118) goto L12;
        A06[5] = "9goNtADcrLhK1amHV7";
        if (r5 == 5) goto L10;
        return true;
    L10:
        return false;
    L12:
        throw new RuntimeException();
    L14:
        throw new C3743Xc(A00(0, 28, 46) + r4);
    }
}
