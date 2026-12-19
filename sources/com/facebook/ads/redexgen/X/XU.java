package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XU implements InterfaceC3218Bs {
    public static byte[] A0E;
    public static String[] A0F;
    public static final InterfaceC3221Bv A0G = null;
    public static final int A0H = 0;
    public static final int A0I = 0;
    public static final int A0J = 0;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public InterfaceC3220Bu A04;
    public C4 A05;
    public XV A06;
    public Metadata A07;
    public final int A08;
    public final long A09;
    public final C3222Bw A0A;
    public final Bx A0B;
    public final By A0C;
    public final C3361Hz A0D;

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0E, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 31);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A0E = new byte[]{-94, -57, -65, -56, -110, -92, -96, -79, -94, -89, -92, -93, 95, -77, -82, -82, 95, -84, -96, -83, -72, 95, -95, -72, -77, -92, -78, 109, -115, 121, -119, -128, -100, -83, -78, -85};
    }

    static {
        A0F = new String[]{"FKupPKXcsIkycQ3l5ptAH5wluEqc6YoI", "RW", "ogqWAOna8QODFLIqijT7vOYnhApvYyU7", "UAOUtvFDqNmRNLgZ1GU6DrNnbPesxUgh", "z4WGtVpeHmr0jWMfeyoB2cmDzFByDj9w", "gdGWUcFUabEj8aTRXEAi5amp", "tmhvTid", "WDNv6R6VbALBmvSk6DCmHF7NFi0i9puO"};
        A05();
        A0G = new XW();
        A0J = IF.A08(A04(32, 4, 37));
        A0H = IF.A08(A04(0, 4, 58));
        A0I = IF.A08(A04(28, 4, 24));
    }

    public XU() {
        this(0);
    }

    public XU(int r3) {
        this(r3, -9223372036854775807L);
    }

    public XU(int r3, long r4) {
        this.A08 = r3;
        this.A09 = r4;
        this.A0D = new C3361Hz(10);
        this.A0C = new By();
        this.A0A = new C3222Bw();
        this.A02 = -9223372036854775807L;
        this.A0B = new Bx();
    }

    private int A00(InterfaceC3219Bt r13) throws IOException, InterruptedException {
        if (this.A00 != 0) goto L21;
        r13.AFM();
        if (r13.ADw(this.A0D.A00, 0, 4, true) == true) goto L7;
        return -1;
    L7:
        this.A0D.A0Y(0);
        int r2 = this.A0D.A08();
        int sampleHeaderData = this.A01;
        if (A06(r2, sampleHeaderData) == false) goto L11;
        int sampleHeaderData2 = By.A00(r2);
        if (sampleHeaderData2 == (-1)) goto L11;
        By.A04(r2, this.A0C);
        if (this.A02 != (-9223372036854775807L)) goto L20;
        XV r8 = this.A06;
        long r0 = r13.A7i();
        if (A0F[0].charAt(7) == '2') goto L30;
        A0F[5] = "uwsYCHPiCgNXlhDD9rc7dT19";
        this.A02 = r8.A88(r0);
        if (this.A09 == (-9223372036854775807L)) goto L20;
        this.A02 += this.A09 - this.A06.A88(0);
        goto L20
    L30:
        throw new RuntimeException();
    L20:
        int sampleHeaderData3 = this.A0C.A02;
        this.A00 = sampleHeaderData3;
    L11:
        r13.AGP(1);
        this.A01 = 0;
        return 0;
    L21:
        int r1 = this.A05.AFQ(r13, this.A00, true);
        if (r1 != (-1)) goto L24;
        return -1;
    L24:
        int bytesAppended = this.A00 - r1;
        this.A00 = bytesAppended;
        if (bytesAppended <= 0) goto L27;
        return 0;
    L27:
        this.A05.AFS(this.A02 + ((this.A03 * 1000000) / ((long) this.A0C.A03)), 1, this.A0C.A02, 0, null);
        this.A03 += (long) this.A0C.A04;
        this.A00 = 0;
        return 0;
    }

    public static int A01(C3361Hz r4, int r5) {
        if (r4.A07() < (r5 + 4)) goto L14;
        r4.A0Y(r5);
        int r3 = r4.A08();
        String[] r2 = A0F;
        String r1 = r2[4];
        String r6 = r2[3];
        if (r1.charAt(21) == r6.charAt(21)) goto L12;
        String[] r7 = A0F;
        r7[4] = "RZ9mFeyNnV0sPgPCsPCuasZg37Uzdp17";
        r7[3] = "fK9CAyTZYj28knSP6u8xHPIK1qnXYcxa";
        int headerData = A0J;
        if (r3 == headerData) goto L10;
        int headerData2 = A0H;
        if (r3 != headerData2) goto L14;
    L10:
        return r3;
    L12:
        throw new RuntimeException();
    L14:
        if (r4.A07() < 40) goto L18;
        r4.A0Y(36);
        int r8 = r4.A08();
        int r0 = A0I;
        if (r8 != r0) goto L20;
        return r0;
    L20:
        return 0;
    L18:
        return 0;
    }

    private EE A02(InterfaceC3219Bt r7) throws IOException, InterruptedException {
        r7.ADv(this.A0D.A00, 0, 4);
        this.A0D.A0Y(0);
        By.A04(this.A0D.A08(), this.A0C);
        return new EE(r7.A7I(), r7.A7i(), this.A0C);
    }

    private XV A03(InterfaceC3219Bt r12) throws IOException, InterruptedException {
        C3361Hz r10 = new C3361Hz(this.A0C.A02);
        r12.ADv(r10.A00, 0, this.A0C.A02);
        int r3 = 21;
        if ((this.A0C.A05 & 1) == 0) goto L9;
        int r6 = this.A0C.A01;
        if (A0F[5].length() != 24) goto L7;
        String[] r2 = A0F;
        r2[6] = "1a7oiXE";
        r2[1] = "rh";
        if (r6 == 1) goto L15;
        r3 = 36;
    L15:
        int xingBase = A01(r10, r3);
        if (xingBase != A0J) goto L18;
    L19:
        E4 r5 = E4.A01(r12.A7I(), r12.A7i(), this.A0C, r10);
        if (r5 != null) goto L22;
    L24:
        r12.AGP(this.A0C.A02);
        if (r5 != null) goto L27;
        return r5;
    L27:
        if (r5.A9I() == false) goto L29;
        return r5;
    L29:
        if (xingBase == A0H) goto L31;
        return r5;
    L31:
        return A02(r12);
    L22:
        if (this.A0A.A03() == true) goto L24;
        r12.AFM();
        r12.A3W(r3 + 141);
        C3361Hz frame = this.A0D;
        r12.ADv(frame.A00, 0, 3);
        C3361Hz frame2 = this.A0D;
        frame2.A0Y(0);
        C3222Bw r4 = this.A0A;
        C3361Hz frame3 = this.A0D;
        r4.A04(frame3.A0G());
        goto L24
    L18:
        if (xingBase == A0H) goto L19;
        if (xingBase != A0I) goto L36;
        EC r7 = EC.A00(r12.A7I(), r12.A7i(), this.A0C, r10);
        r12.AGP(this.A0C.A02);
        return r7;
    L36:
        r12.AFM();
        return null;
    L7:
        throw new RuntimeException();
    L9:
        if (this.A0C.A01 != 1) goto L15;
        r3 = 13;
        goto L15
    }

    public static boolean A06(int r4, long r5) {
        if (((-128000) & r4) != ((-128000) & r5)) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean A07(InterfaceC3219Bt r14, boolean r15) throws IOException, InterruptedException {
        int frameSize = 0;
        int r7 = 0;
        int searchedBytes = 0;
        int headerData = 0;
        if (r15 == false) goto L64;
        int searchLimitBytes = 16384;
    L5:
        r14.AFM();
        if (r14.A7i() != 0) goto L22;
        int r9 = this.A08;
        String[] r6 = A0F;
        String r1 = r6[4];
        String r8 = r6[3];
        int candidateSynchronizedHeaderData = r1.charAt(21);
        int validFrameCount = r8.charAt(21);
        if (candidateSynchronizedHeaderData == validFrameCount) goto L68;
        String[] r10 = A0F;
        r10[6] = "aodgJ9F";
        r10[1] = "Mh";
        int validFrameCount2 = r9 & 2;
        if (validFrameCount2 == 0) goto L63;
        int validFrameCount3 = 1;
    L12:
        if (validFrameCount3 == 0) goto L62;
        InterfaceC3251Di r2 = C3222Bw.A04;
    L14:
        Metadata r11 = this.A0B.A00(r14, r2);
        this.A07 = r11;
        if (r11 == null) goto L19;
        C3222Bw r12 = this.A0A;
        int candidateSynchronizedHeaderData2 = A0F[5].length();
        if (candidateSynchronizedHeaderData2 == 24) goto L61;
        String[] r13 = A0F;
        r13[2] = "kwUpXSrSJ0NLH72x1DIQc8Fq054MCj03";
        r13[7] = "uritoxjB27zl8eiC6KQaQvgdEg1vP6Ps";
        r12.A05(r11);
        goto L19
    L61:
        A0F[0] = "W2SW3glva3ohlkheP4GgDHO6E3mNlxjo";
        r12.A05(r11);
    L19:
        searchedBytes = (int) r14.A7d();
        if (r15 == true) goto L22;
        r14.AGP(searchedBytes);
        goto L22
    L62:
        r2 = null;
        goto L14
    L63:
        validFrameCount3 = 0;
    L68:
        throw new RuntimeException();
    L22:
        byte[] r16 = this.A0D.A00;
        if (frameSize <= 0) goto L60;
        boolean r17 = true;
    L25:
        String[] r18 = A0F;
        String r3 = r18[4];
        String r19 = r18[3];
        int candidateSynchronizedHeaderData3 = r3.charAt(21);
        int validFrameCount4 = r19.charAt(21);
        if (candidateSynchronizedHeaderData3 == validFrameCount4) goto L37;
        A0F[0] = "F41ajW8QxYjYysO7QQhMOwz5jLXMzQYc";
        if (r14.ADw(r16, 0, 4, r17) == false) goto L29;
    L39:
        this.A0D.A0Y(0);
        int r110 = this.A0D.A08();
        if (r7 != 0) goto L42;
    L43:
        int candidateSynchronizedHeaderData4 = By.A00(r110);
        if (candidateSynchronizedHeaderData4 == (-1)) goto L45;
        frameSize = frameSize + 1;
        if (frameSize != 1) goto L58;
        By.A04(r110, this.A0C);
        r7 = r110;
    L57:
        int validFrameCount5 = candidateSynchronizedHeaderData4 - 4;
        r14.A3W(validFrameCount5);
        goto L22
    L58:
        if (frameSize != 4) goto L57;
    L45:
        int candidateSynchronizedHeaderData5 = headerData + 1;
        if (headerData == searchLimitBytes) goto L47;
        frameSize = 0;
        r7 = 0;
        if (r15 == false) goto L53;
        r14.AFM();
        int validFrameCount6 = searchedBytes + candidateSynchronizedHeaderData5;
        r14.A3W(validFrameCount6);
    L52:
        headerData = candidateSynchronizedHeaderData5;
        goto L22
    L53:
        r14.AGP(1);
        goto L52
    L47:
        if (r15 == false) goto L66;
        return false;
    L66:
        throw new C31699v(A04(4, 24, 32));
    L42:
        if (A06(r110, r7) == false) goto L45;
    L29:
        if (r15 == false) goto L35;
        r14.AGP(searchedBytes + headerData);
    L31:
        this.A01 = r7;
        String[] r4 = A0F;
        String r5 = r4[2];
        String r20 = r4[7];
        int candidateSynchronizedHeaderData6 = r5.charAt(28);
        int validFrameCount7 = r20.charAt(28);
        if (candidateSynchronizedHeaderData6 == validFrameCount7) goto L68;
        A0F[0] = "JRrUIGwZBJczcB1fqhgNVGoVSbza2n0c";
        return true;
    L35:
        r14.AFM();
        goto L31
    L37:
        if (r14.ADw(r16, 0, 4, r17) == true) goto L39;
    L60:
        r17 = false;
        goto L25
    L64:
        searchLimitBytes = 131072;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void A8o(InterfaceC3220Bu r3) {
        this.A04 = r3;
        this.A05 = r3.AGi(0, 1);
        this.A04.A5Y();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final int AEH(InterfaceC3219Bt r20, C3223Bz r21) throws IOException, InterruptedException {
        if (this.A01 != 0) goto L9;
        A07(r20, false);     // Catch: EOFException -> L6
    L6:
        return -1;
    L9:
        if (this.A06 != null) goto L22;
        XV r2 = A03(r20);
        this.A06 = r2;
        if (r2 != null) goto L13;
    L16:
        this.A06 = A02(r20);
    L17:
        this.A04.AFi(this.A06);
        C4 r3 = this.A05;
        String r5 = this.A0C.A06;
        int r9 = this.A0C.A01;
        int r10 = this.A0C.A03;
        int r12 = this.A0A.A00;
        int r13 = this.A0A.A01;
        if ((this.A08 & 2) == 0) goto L23;
        Metadata r4 = null;
    L20:
        r3.A5n(Format.A05(null, r5, null, -1, 4096, r9, r10, -1, r12, r13, null, null, 0, null, r4));
        goto L22
    L23:
        r4 = this.A07;
        goto L20
    L13:
        if (r2.A9I() == true) goto L17;
        if ((this.A08 & 1) == 0) goto L17;
    L22:
        return A00(r20);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void AFh(long r4, long r6) {
        this.A01 = 0;
        this.A02 = -9223372036854775807L;
        this.A03 = 0;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final boolean AGR(InterfaceC3219Bt r2) throws IOException, InterruptedException {
        return A07(r2, true);
    }
}
