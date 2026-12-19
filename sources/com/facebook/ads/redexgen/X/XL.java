package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XL implements InterfaceC3218Bs, C1 {
    public static byte[] A0J;
    public static String[] A0K;
    public static final InterfaceC3221Bv A0L = null;
    public static final int A0M = 0;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public InterfaceC3220Bu A09;
    public C3361Hz A0A;
    public boolean A0B;
    public CY[] A0C;
    public long[][] A0D;
    public final int A0E;
    public final C3361Hz A0F;
    public final C3361Hz A0G;
    public final C3361Hz A0H;
    public final ArrayDeque<XT> A0I;

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0J, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 32);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A0J = new byte[]{107, 94, 69, 71, 10, 89, 67, 80, 79, 10, 70, 79, 89, 89, 10, 94, 66, 75, 68, 10, 66, 79, 75, 78, 79, 88, 10, 70, 79, 68, 77, 94, 66, 10, 2, 95, 68, 89, 95, 90, 90, 69, 88, 94, 79, 78, 3, 4, 104, 109, 57, 57};
    }

    static {
        A0K = new String[]{"NMENm2VVY4CjFU7qkzTmTxviYk7AnS7Z", "JBVFfjWytxpjUnZZ6lInsU7tzfFzOPaX", "YaevPinMBRqhVFzNm59vwI8bFO4cI8AD", "52TqclTutshaaFkrwJ4nyJTeA2xWvRpu", "JGseDZtum4mqdbq3nSxMUnsGXrSMUYmk", "xuKwDkc3QqvJvTm3i1k9vAbPWWVSjov2", "2GdyUNwnHd6eSNq3THJOdF5Wjs3u7UdX", "VVA8bJ0ju0kVaqoWpNH4VPWsYewebzZE"};
        A07();
        A0L = new XM();
        A0M = IF.A08(A04(48, 4, 57));
    }

    public XL() {
        this(0);
    }

    public XL(int r3) {
        this.A0E = r3;
        this.A0F = new C3361Hz(16);
        this.A0I = new ArrayDeque();
        this.A0H = new C3361Hz(AbstractC3357Hv.A03);
        this.A0G = new C3361Hz(4);
        this.A06 = -1;
    }

    private int A00(long r20) {
        long sampleAccumulatedBytes = Long.MAX_VALUE;
        int r6 = 1;
        int r16 = -1;
        long r14 = Long.MAX_VALUE;
        long r12 = Long.MAX_VALUE;
        int trackIndex = 1;
        int minAccumulatedBytesTrackIndex = -1;
        int r5 = 0;
    L3:
        CY[] r1 = this.A0C;
        if (r5 >= r1.length) goto L28;
        CY r2 = r1[r5];
        int r3 = r2.A00;
        if (r3 == r2.A03.A01) goto L7;
        long r8 = r2.A03.A06[r3];
        String[] r4 = A0K;
        String r7 = r4[2];
        String r9 = r4[4];
        if (r7.charAt(0) == r9.charAt(0)) goto L26;
        A0K[7] = "SNUxNBsUQVazn7VwiZNUPsjETt3vlrb9";
        long r10 = this.A0D[r5][r3];
        long r11 = r8 - r20;
        if (r11 >= 0) goto L13;
    L14:
        int r13 = 1;
    L15:
        if (r13 != 0) goto L17;
        if (r6 == 0) goto L17;
    L20:
        r6 = r13;
        sampleAccumulatedBytes = r11;
        r16 = r5;
        r14 = r10;
    L22:
        if (r10 >= r12) goto L7;
        r12 = r10;
        trackIndex = r13;
        minAccumulatedBytesTrackIndex = r5;
    L17:
        if (r13 != r6) goto L22;
        if (r11 >= sampleAccumulatedBytes) goto L22;
    L13:
        if (r11 >= 262144) goto L14;
        r13 = 0;
        goto L15
    L26:
        throw new RuntimeException();
    L7:
        r5 = r5 + 1;
        goto L3
    L28:
        if (r12 == Long.MAX_VALUE) goto L32;
        if (trackIndex == 0) goto L39;
        long preferredSkipAmount = 10485760 + r12;
        if (r14 >= preferredSkipAmount) goto L41;
        return r16;
    L41:
        return minAccumulatedBytesTrackIndex;
    L39:
        return r16;
    L32:
        return r16;
    }

    private int A01(InterfaceC3219Bt r21, C3223Bz r22) throws IOException, InterruptedException {
        long r4 = r21.A7i();
        if (this.A06 != (-1)) goto L7;
        int r0 = A00(r4);
        this.A06 = r0;
        if (r0 != (-1)) goto L7;
        return -1;
    L7:
        CY r2 = this.A0C[this.A06];
        C4 trackOutput = r2.A01;
        int r9 = r2.A00;
        long r6 = r2.A03.A06[r9];
        int r8 = r2.A03.A05[r9];
        long r1 = (r6 - r4) + ((long) this.A04);
        if (r1 >= 0) goto L10;
    L11:
        r22.A00 = r6;
        return 1;
    L10:
        if (r1 >= 262144) goto L11;
        if (r2.A02.A02 != 1) goto L16;
        r1 = r1 + 8;
        r8 = r8 - 8;
    L16:
        r21.AGP((int) r1);
        int sampleSize = r2.A02.A01;
        String[] r5 = A0K;
        if (r5[5].charAt(6) == r5[3].charAt(6)) goto L39;
        String[] r7 = A0K;
        r7[2] = "Kr0RNkXRcq3MKFcdyeDViEL730qvS1Or";
        r7[4] = "dsHpYadjIesMKkl8nKWo5Xy2zI1EHMvq";
        if (sampleSize == 0) goto L28;
        byte[] r10 = this.A0G.A00;
        r10[0] = 0;
        r10[1] = 0;
        r10[2] = 0;
        int nalUnitLengthFieldLength = r2.A02.A01;
        int r11 = 4 - r2.A02.A01;
    L22:
        if (this.A04 >= r8) goto L27;
        int r3 = this.A05;
        if (r3 == 0) goto L25;
        int r12 = trackOutput.AFQ(r21, r3, false);
        this.A04 += r12;
        this.A05 -= r12;
        goto L22
    L25:
        r21.readFully(this.A0G.A00, r11, nalUnitLengthFieldLength);
        this.A0G.A0Y(0);
        this.A05 = this.A0G.A0H();
        this.A0H.A0Y(0);
        trackOutput.AFR(this.A0H, 4);
        this.A04 += 4;
        r8 = r8 + r11;
        goto L22
    L27:
        int r13 = 0;
    L32:
        long[] r14 = r2.A03.A07;
        String[] r15 = A0K;
        if (r15[0].charAt(11) == r15[1].charAt(11)) goto L36;
        A0K[6] = "rOKgrdqhHdXOkXubOIefZGVtdh7cvyNY";
        trackOutput.AFS(r14[r9], r2.A03.A04[r9], r8, 0, null);
        r2.A00 += 0;
        this.A06 = -1;
        this.A04 = r13;
        this.A05 = r13;
        return r13;
    L36:
        A0K[6] = "wHchi0wLq1ErSeSpKTFcZRDvkUCQV0RS";
        trackOutput.AFS(r14[r9], r2.A03.A04[r9], r8, 0, null);
        r2.A00++;
        this.A06 = -1;
        this.A04 = r13;
        this.A05 = r13;
        return r13;
    L28:
        int r16 = this.A04;
        if (r16 >= r8) goto L31;
        int r17 = trackOutput.AFQ(r21, r8 - r16, false);
        this.A04 += r17;
        this.A05 -= r17;
        goto L28
    L31:
        r13 = 0;
        goto L32
    L39:
        throw new RuntimeException();
    }

    public static int A02(C3230Ch r2, long r3) {
        int r1 = r2.A00(r3);
        if (r1 == (-1)) goto L5;
        return r1;
    L5:
        return r2.A01(r3);
    }

    public static long A03(C3230Ch r2, long r3, long r5) {
        int r1 = A02(r2, r3);
        if (r1 != (-1)) goto L5;
        return r5;
    L5:
        long r4 = Math.min(r2.A06[r1], r5);
        if (A0K[6].charAt(20) == 'b') goto L10;
        String[] r6 = A0K;
        r6[5] = "p3vbyKglgBhvg6ga7RihuDYjPakbSwaT";
        r6[3] = "aiiDKqFmbgCXZZv8uVJN0mXFbRvDRlE6";
        return r4;
    L10:
        throw new RuntimeException();
    }

    private ArrayList<C3230Ch> A05(XT r13, C3222Bw r14, boolean r15) throws C31699v {
        ArrayList<C3230Ch> r3 = new ArrayList();
        int r2 = 0;
    L4:
        if (r2 >= r13.A01.size()) goto L15;
        XT r5 = r13.A01.get(r2);
        int i = r5.A00;
        if (i != CJ.A1M) goto L7;
        C3227Ce r4 = CO.A0C(r5, r13.A07(CJ.A0o), -9223372036854775807L, null, r15, this.A0B);
        if (r4 == null) goto L7;
        C3230Ch r1 = CO.A0E(r4, r5.A06(CJ.A0e).A06(CJ.A0i).A06(CJ.A17), r14);
        if (r1.A01 == 0) goto L7;
        r3.add(r1);
    L7:
        r2 = r2 + 1;
        goto L4
    L15:
        return r3;
    }

    private void A06() {
        this.A03 = 0;
        this.A00 = 0;
    }

    private void A08(long r6) throws C31699v {
    L2:
        boolean r4 = this.A0I.isEmpty();
        if (A0K[7].charAt(14) == 'r') goto L19;
        String[] r2 = A0K;
        r2[0] = "xKK31fned0mjTVppOAxzoNj9viNrlryO";
        r2[1] = "3HkC7zoZl6jjTlZPcBHC3lXiUTtQlSXh";
        if (r4 == true) goto L15;
        if (this.A0I.peek().A00 != r6) goto L15;
        XT r3 = this.A0I.pop();
        if (r3.A00 == CJ.A0k) goto L10;
        if (this.A0I.isEmpty() == true) goto L2;
        XT containerAtom = this.A0I.peek();
        containerAtom.A08(r3);
        goto L2
    L10:
        A0A(r3);
        this.A0I.clear();
        this.A03 = 2;
    L15:
        if (this.A03 == 2) goto L30;
        A06();
        return;
    L30:
        return;
    L19:
        throw new RuntimeException();
    }

    private void A09(long r8) {
        CY[] r5 = this.A0C;
        int r4 = r5.length;
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L12;
        CY r6 = r5[r3];
        C3230Ch r2 = r6.A03;
        int r1 = r2.A00(r8);
        if (r1 != (-1)) goto L7;
        r1 = r2.A01(r8);
    L7:
        r6.A00 = r1;
        if (A0K[6].charAt(20) == 'b') goto L11;
        String[] r7 = A0K;
        r7[5] = "MNnvCsSYuz9FkO9KQczdYnABN7zTLwyu";
        r7[3] = "oflUn1lXrJVPIzwz3GYNJmaWxDOTuoWv";
        r3 = r3 + 1;
        goto L3
    L11:
        throw new RuntimeException();
    }

    private void A0A(XT r19) throws C31699v {
        int trackCount = -1;
        long r3 = -9223372036854775807L;
        ArrayList r10 = new ArrayList();
        Metadata r11 = null;
        C3222Bw r9 = new C3222Bw();
        XS r1 = r19.A07(CJ.A1Q);
        if (r1 == null) goto L8;
        r11 = CO.A0F(r1, this.A0B);
        if (r11 == null) goto L8;
        r9.A05(r11);
    L8:
        if ((this.A0E & 1) == 0) goto L10;
        boolean r0 = true;
    L34:
        ArrayList<C3230Ch> r8 = A05(r19, r9, r0);     // Catch: XP -> L12
    L13:
        int r7 = r8.size();
        int r5 = 0;
    L14:
        if (r5 >= r7) goto L32;
        C3230Ch r15 = r8.get(r5);
        C3227Ce r13 = r15.A03;
        CY r2 = new CY(r13, r15, this.A09.AGi(r5, r13.A03));
        int r4 = r15.A00 + 30;
        Format r6 = r13.A07.A0F(r4);
        if (r13.A03 == 1) goto L18;
    L22:
        r2.A01.A5n(r6);
        if (r13.A04 == (-9223372036854775807L)) goto L31;
        long r12 = r13.A04;
    L25:
        r3 = Math.max(r3, r12);
        if (r13.A03 != 2) goto L30;
        if (trackCount != (-1)) goto L30;
        trackCount = r10.size();
    L30:
        r10.add(r2);
        r5 = r5 + 1;
        goto L14
    L31:
        r12 = r15.A02;
        goto L25
    L18:
        if (r9.A03() == false) goto L20;
        r6 = r6.A0G(r9.A00, r9.A01);
    L20:
        if (r11 == null) goto L22;
        r6 = r6.A0J(r11);
        goto L22
    L32:
        this.A02 = trackCount;
        this.A08 = r3;
        CY[] r14 = (CY[]) r10.toArray(new CY[r10.size()]);
        this.A0C = r14;
        this.A0D = A0G(r14);
        this.A09.A5Y();
        this.A09.AFi(this);
        return;
    L12:
        r9 = new C3222Bw();
        r8 = A05(r19, r9, true);
        goto L13
    L10:
        r0 = false;
        goto L34
    }

    public static boolean A0B(int r1) {
        if (r1 != CJ.A0k) goto L5;
    L14:
        return true;
    L5:
        if (r1 == CJ.A1M) goto L14;
        if (r1 == CJ.A0e) goto L14;
        if (r1 == CJ.A0i) goto L14;
        if (r1 == CJ.A17) goto L14;
        if (r1 == CJ.A0O) goto L14;
        return false;
    }

    public static boolean A0C(int r4) {
        if (r4 != CJ.A0d) goto L5;
    L38:
        return true;
    L5:
        if (r4 == CJ.A0o) goto L38;
        int r3 = CJ.A0W;
        String[] r2 = A0K;
        String r1 = r2[2];
        String r5 = r2[4];
        if (r1.charAt(0) == r5.charAt(0)) goto L45;
        A0K[7] = "Lbfp0NvNFR61AEm901fhAiQEZdUAojSN";
        if (r4 == r3) goto L38;
        if (r4 == CJ.A1B) goto L38;
        if (r4 == CJ.A1E) goto L38;
        if (r4 == CJ.A1C) goto L38;
        int r6 = CJ.A0D;
        String[] r7 = A0K;
        String r8 = r7[0];
        String r9 = r7[1];
        if (r8.charAt(11) == r9.charAt(11)) goto L41;
        String[] r10 = A0K;
        r10[2] = "AcWpjtb96ZMDu8ZbPmw7y3S9ldwHNTMG";
        r10[4] = "liNDCAzQcSMqwn5YpITrjlM20opaDBZf";
        if (r4 == r6) goto L38;
    L21:
        if (r4 == CJ.A0P) goto L38;
        if (r4 == CJ.A1A) goto L38;
        if (r4 == CJ.A1D) goto L38;
        if (r4 == CJ.A1F) goto L38;
        if (r4 == CJ.A18) goto L38;
        if (r4 == CJ.A0C) goto L38;
        if (r4 == CJ.A1K) goto L38;
        if (r4 == CJ.A0V) goto L38;
        if (r4 == CJ.A1Q) goto L38;
        return false;
    L41:
        A0K[6] = "Et4fiiNPrE1ktHaAFcacRxoSMiMckR7G";
        if (r4 == r6) goto L38;
    L45:
        throw new RuntimeException();
    }

    private boolean A0D(InterfaceC3219Bt r12) throws IOException, InterruptedException {
        if (this.A00 == 0) goto L5;
    L8:
        long endPosition = this.A07;
        if (endPosition != 1) goto L33;
        r12.readFully(this.A0F.A00, 8, 8);
        int headerBytesRemaining = this.A00;
        this.A00 = headerBytesRemaining + 8;
        this.A07 = this.A0F.A0N();
    L12:
        if (this.A07 < this.A00) goto L52;
        if (A0B(this.A01) == false) goto L21;
        long r3 = (r12.A7i() + this.A07) - ((long) this.A00);
        this.A0I.push(new XT(this.A01, r3));
        if (this.A07 != this.A00) goto L19;
        A08(r3);
    L18:
        return true;
    L19:
        A06();
        goto L18
    L21:
        if (A0C(this.A01) == true) goto L23;
        this.A0A = null;
        this.A03 = 1;
        goto L18
    L23:
        if (this.A00 != 8) goto L30;
        boolean r0 = true;
    L25:
        AbstractC3336Ha.A04(r0);
        if (this.A07 > 2147483647L) goto L29;
        boolean r1 = true;
    L28:
        AbstractC3336Ha.A04(r1);
        this.A0A = new C3361Hz((int) this.A07);
        System.arraycopy(this.A0F.A00, 0, this.A0A.A00, 0, 8);
        this.A03 = 1;
        goto L18
    L29:
        r1 = false;
        goto L28
    L30:
        r0 = false;
        goto L25
    L52:
        throw new C31699v(A04(0, 48, 10));
    L33:
        if (endPosition != 0) goto L12;
        long r2 = r12.A7I();
        if (r2 == (-1)) goto L37;
    L43:
        String[] r7 = A0K;
        if (r7[0].charAt(11) == r7[1].charAt(11)) goto L48;
        String[] r8 = A0K;
        r8[2] = "ugTmpqu3zmSn1kJoBPr5aOxqvcpaMzJE";
        r8[4] = "H3dhpZSJ1Chdl4exfdGGuKA1AJd0x5s1";
        if (r2 == (-1)) goto L12;
    L47:
        this.A07 = (r2 - r12.A7i()) + ((long) this.A00);
        goto L12
    L48:
        String[] r9 = A0K;
        r9[5] = "kSEId9swLLOilCfe7rS6ohoMdmP2xe9n";
        r9[3] = "aRADAydnlpBl2XluL5U3tUuHw5s08YEm";
        if (r2 == (-1)) goto L12;
    L37:
        if (this.A0I.isEmpty() == true) goto L43;
        XT r4 = this.A0I.peek();
        String[] r5 = A0K;
        if (r5[0].charAt(11) != r5[1].charAt(11)) goto L41;
        String[] r6 = A0K;
        r6[2] = "Y6YGZv93ZuaTG8VKRMqoKTcHxa4CyU5s";
        r6[4] = "FFKbnBThmWx8ffVkKuWdFuDu950VBi9q";
        r2 = r4.A00;
        goto L43
    L41:
        throw new RuntimeException();
    L5:
        if (r12.AEM(this.A0F.A00, 0, 8, true) == true) goto L7;
        return false;
    L7:
        this.A00 = 8;
        this.A0F.A0Y(0);
        this.A07 = this.A0F.A0M();
        this.A01 = this.A0F.A08();
        goto L8
    }

    private boolean A0E(InterfaceC3219Bt r10, C3223Bz r11) throws IOException, InterruptedException {
        long r4 = this.A07 - ((long) this.A00);
        long atomEndPosition = r10.A7i() + r4;
        boolean r8 = false;
        C3361Hz r0 = this.A0A;
        if (r0 == null) goto L18;
        r10.readFully(r0.A00, this.A00, (int) r4);
        if (this.A01 != CJ.A0V) goto L15;
        this.A0B = A0F(this.A0A);
    L7:
        A08(atomEndPosition);
        if (r8 == true) goto L10;
    L13:
        return false;
    L10:
        if (this.A03 == 2) goto L13;
        return true;
    L15:
        if (this.A0I.isEmpty() == true) goto L7;
        this.A0I.peek().A09(new XS(this.A01, this.A0A));
        goto L7
    L18:
        if (r4 >= 262144) goto L20;
        r10.AGP((int) r4);
        goto L7
    L20:
        long atomPayloadSize = r10.A7i();
        r11.A00 = atomPayloadSize + r4;
        r8 = true;
        goto L7
    }

    public static boolean A0F(C3361Hz r5) {
        r5.A0Y(8);
        int r1 = r5.A08();
        int majorBrand = A0M;
        if (r1 != majorBrand) goto L5;
        return true;
    L5:
        r5.A0Z(4);
    L6:
        int r3 = r5.A04();
        String[] r2 = A0K;
        String r4 = r2[0];
        String r6 = r2[1];
        int r7 = r4.charAt(11);
        int majorBrand2 = r6.charAt(11);
        if (r7 != majorBrand2) goto L9;
        String[] r8 = A0K;
        r8[5] = "HZNBHqeXKlwJLRyY4R1ZazClo3jLxgS8";
        r8[3] = "ULnGw1bPzwMM6OF7GcjqoSbIBNnkFp5Y";
        if (r3 <= 0) goto L15;
        int r9 = r5.A08();
        int majorBrand3 = A0M;
        if (r9 != majorBrand3) goto L6;
        return true;
    L15:
        return false;
    L9:
        throw new RuntimeException();
    }

    public static long[][] A0G(CY[] r14) {
        long[][] r7 = new long[r14.length][];
        int[] r6 = new int[r14.length];
        long[] r5 = new long[r14.length];
        boolean[] r4 = new boolean[r14.length];
        int r2 = 0;
    L4:
        if (r2 >= r14.length) goto L6;
        r7[r2] = new long[r14[r2].A03.A01];
        r5[r2] = r14[r2].A03.A07[0];
        r2 = r2 + 1;
        goto L4
    L6:
        long r12 = 0;
        int r3 = 0;
    L7:
        int r8 = r14.length;
        String[] r9 = A0K;
        String r1 = r9[0];
        String r10 = r9[1];
        if (r1.charAt(11) != r10.charAt(11)) goto L10;
        String[] r11 = A0K;
        r11[5] = "yJ2jD62HfH2jQTY3DSfm8DixkPqWTM6R";
        r11[3] = "ERCQlGdy7dAXpXma9fK0CLCiAFSx2az3";
        if (r3 >= r8) goto L26;
        long r13 = Long.MAX_VALUE;
        int minTimeTrackIndex = -1;
        int r15 = 0;
    L15:
        if (r15 >= r14.length) goto L22;
        if (r4[r15] == true) goto L21;
        if (r5[r15] > r13) goto L21;
        minTimeTrackIndex = r15;
        r13 = r5[r15];
    L21:
        r15 = r15 + 1;
        goto L15
    L22:
        int r16 = r6[minTimeTrackIndex];
        r7[minTimeTrackIndex][r16] = r12;
        r12 = r12 + ((long) r14[minTimeTrackIndex].A03.A05[r16]);
        int r17 = r16 + 1;
        r6[minTimeTrackIndex] = r17;
        if (r17 < r7[minTimeTrackIndex].length) goto L24;
        r4[minTimeTrackIndex] = true;
        r3 = r3 + 1;
        goto L7
    L24:
        r5[minTimeTrackIndex] = r14[minTimeTrackIndex].A03.A07[r17];
        goto L7
    L26:
        return r7;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final long A6r() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final C0 A7t(long r16) {
        CY[] r1 = this.A0C;
        if (r1.length == 0) goto L5;
        long r5 = -9223372036854775807L;
        long r3 = -1;
        int r0 = this.A02;
        if (r0 == (-1)) goto L20;
        C3230Ch r13 = r1[r0].A03;
        int r12 = A02(r13, r16);
        if (r12 == (-1)) goto L11;
        long r7 = r13.A07[r12];
        long r2 = r13.A06[r12];
        if (r7 < r16) goto L15;
    L21:
        int secondSampleIndex = 0;
    L22:
        CY[] r9 = this.A0C;
        if (secondSampleIndex >= r9.length) goto L30;
        if (secondSampleIndex == this.A02) goto L29;
        C3230Ch r10 = r9[secondSampleIndex].A03;
        r2 = A03(r10, r7, r2);
        if (r5 == (-9223372036854775807L)) goto L29;
        r3 = A03(r10, r5, r3);
    L29:
        secondSampleIndex = secondSampleIndex + 1;
        goto L22
    L30:
        C2 r4 = new C2(r7, r2);
        if (r5 != (-9223372036854775807L)) goto L35;
        return new C0(r4);
    L35:
        return new C0(r4, new C2(r5, r3));
    L15:
        if (r12 >= (r13.A01 - 1)) goto L21;
        int r11 = r13.A01(r16);
        if (r11 == (-1)) goto L21;
        if (r11 == r12) goto L21;
        r5 = r13.A07[r11];
        r3 = r13.A06[r11];
        goto L21
    L11:
        return new C0(C2.A03);
    L20:
        r7 = r16;
        r2 = Long.MAX_VALUE;
        goto L21
    L5:
        return new C0(C2.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void A8o(InterfaceC3220Bu r1) {
        this.A09 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final boolean A9I() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final int AEH(InterfaceC3219Bt r2, C3223Bz r3) throws IOException, InterruptedException {
    L3:
        switch(this.A03) {
            case 0: goto L11;
            case 1: goto L7;
            case 2: goto L15;
            default: goto L5;
        };
    L5:
        throw new IllegalStateException();
    L11:
        if (A0D(r2) == true) goto L3;
        return -1;
    L15:
        return A01(r2, r3);
    L7:
        if (A0E(r2, r3) == false) goto L3;
        return 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void AFh(long r4, long r6) {
        this.A0I.clear();
        this.A00 = 0;
        this.A06 = -1;
        this.A04 = 0;
        this.A05 = 0;
        if (r4 != 0) goto L7;
        A06();
        return;
    L7:
        if (this.A0C == null) goto L9;
        A09(r6);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final boolean AGR(InterfaceC3219Bt r2) throws IOException, InterruptedException {
        return AbstractC3226Cc.A04(r2);
    }
}
