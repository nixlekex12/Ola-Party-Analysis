package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Handler;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CD implements WP, InterfaceC3220Bu, H6<WT>, H9, FA {
    public static byte[] A0c;
    public static String[] A0d;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public C1 A07;
    public WQ A08;
    public TrackGroupArray A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public int[] A0J;
    public WO[] A0K;
    public boolean[] A0L;
    public boolean[] A0M;
    public boolean[] A0N;
    public final int A0O;
    public final long A0P;
    public final Uri A0Q;
    public final Handler A0R;
    public final C3272Ek A0S;
    public final InterfaceC3273El A0T;
    public final F1 A0U;
    public final InterfaceC3323Gm A0V;
    public final InterfaceC3331Gu A0W;
    public final C3708Vq A0X;
    public final C3342Hg A0Y;
    public final Runnable A0Z;
    public final Runnable A0a;
    public final String A0b;

    public static String A07(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0c, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 25);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0B() {
        A0c = new byte[]{78, 109, 99, 102, 103, 112, 56, 71, 122, 118, 112, 99, 97, 118, 109, 112, 79, 103, 102, 107, 99, 82, 103, 112, 107, 109, 102};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.WP
    public final long AFm(InterfaceC3317Gg[] r10, boolean[] r11, FB[] r12, boolean[] r13, long r14) {
        AbstractC3336Ha.A04(this.A0F);
        int r6 = this.A01;
        int r7 = 0;
    L3:
        int r4 = 0;
        if (r7 >= r10.length) goto L18;
        FB r8 = r12[r7];
        String[] r2 = A0d;
        if (r2[4].charAt(19) == r2[5].charAt(19)) goto L16;
        A0d[2] = "mg4ta7ka0nUwB4FGZ9fOP";
        if (r8 == null) goto L14;
        if (r10[r7] != null) goto L12;
    L13:
        int r1 = WS.A00((WS) r12[r7]);
        AbstractC3336Ha.A04(this.A0L[r1]);
        this.A01--;
        this.A0L[r1] = false;
        r12[r7] = null;
        goto L14
    L12:
        if (r11[r7] == false) goto L13;
    L14:
        r7 = r7 + 1;
        goto L3
    L16:
        throw new RuntimeException();
    L18:
        if (this.A0I == false) goto L46;
        if (r6 != 0) goto L48;
    L20:
        boolean r3 = true;
    L21:
        int r9 = 0;
    L23:
        if (r9 >= r10.length) goto L50;
        if (r12[r9] != null) goto L41;
        if (r10[r9] == null) goto L41;
        InterfaceC3317Gg r15 = r10[r9];
        if (r15.length() != 1) goto L44;
        boolean r0 = true;
    L31:
        AbstractC3336Ha.A04(r0);
        if (r15.A7C(0) != 0) goto L43;
        boolean r5 = true;
    L34:
        AbstractC3336Ha.A04(r5);
        int r16 = this.A09.A00(r15.A8A());
        AbstractC3336Ha.A04(!this.A0L[r16]);
        this.A01++;
        this.A0L[r16] = true;
        r12[r9] = new WS(this, r16);
        r13[r9] = true;
        if (r3 == true) goto L41;
        WO r17 = this.A0K[r16];
        r17.A0J();
        if (r17.A0D(r14, true, true) == (-1)) goto L39;
    L42:
        r3 = false;
        goto L41
    L39:
        if (r17.A0B() == 0) goto L42;
        r3 = true;
        goto L41
    L43:
        r5 = false;
        goto L34
    L44:
        r0 = false;
    L41:
        r9 = r9 + 1;
        goto L23
    L50:
        if (this.A01 != 0) goto L59;
        this.A0E = false;
        this.A0D = false;
        if (this.A0X.A08() == false) goto L56;
        WO[] r18 = this.A0K;
        int r19 = r18.length;
    L54:
        if (r4 >= r19) goto L67;
        r18[r4].A0H();
        r4 = r4 + 1;
        goto L54
    L67:
        this.A0X.A05();
    L68:
        this.A0I = true;
        return r14;
    L56:
        WO[] r20 = this.A0K;
        int r21 = r20.length;
    L57:
        if (r4 >= r21) goto L68;
        r20[r4].A0I();
        r4 = r4 + 1;
        goto L57
    L59:
        if (r3 == false) goto L68;
        r14 = AFl(r14);
        int r22 = 0;
    L62:
        if (r22 >= r12.length) goto L68;
        if (r12[r22] == null) goto L66;
        r13[r22] = true;
    L66:
        r22 = r22 + 1;
    L48:
        r3 = false;
        goto L21
    L46:
        if (r14 == 0) goto L48;
        goto L48
    }

    static {
        A0d = new String[]{"uM3", "HhtEoeszujhq2hqW803X6wAUFNr2yIvk", "llgRlYE2HHrDKVr9Tlv1gg4sawaKL", "gd26Zevc0BeMQVnsPvgEWj4kMHitbDqE", "B56DgxYfwXnRdFUWoxgY8ZwWxUmrPQlR", "o6X9hbG4Io42IRbcZylLcsRNIhbJFPRA", "SBfu1SOz9uKNnyoy8", "5PtJb97AhuhjIJJCziWFyl83Esr9CMYA"};
        A0B();
    }

    public CD(Uri r5, InterfaceC3331Gu r6, InterfaceC3218Bs[] r7, int r8, F1 r9, InterfaceC3273El r10, InterfaceC3323Gm r11, String r12, int r13) {
        this.A0Q = r5;
        this.A0W = r6;
        this.A0O = r8;
        this.A0U = r9;
        this.A0T = r10;
        this.A0V = r11;
        this.A0b = r12;
        this.A0P = r13;
        this.A0X = new C3708Vq(A07(0, 27, 27));
        this.A0S = new C3272Ek(r7, this);
        this.A0Y = new C3342Hg();
        this.A0Z = new RunnableC3270Ei(this);
        this.A0a = new RunnableC3271Ej(this);
        this.A0R = new Handler();
        this.A0J = new int[0];
        this.A0K = new WO[0];
        this.A06 = -9223372036854775807L;
        this.A05 = -1;
        this.A03 = -9223372036854775807L;
        if (r8 != (-1)) goto L5;
        r8 = 3;
    L5:
        this.A00 = r8;
        r9.A03();
    }

    private int A00() {
        int r4 = 0;
        WO[] r3 = this.A0K;
        int r2 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r2) goto L5;
        int extractedSamplesCount = r3[r1].A0C();
        r4 = r4 + extractedSamplesCount;
        r1 = r1 + 1;
        goto L3
    L5:
        return r4;
    }

    private final int A01(WT r22, long r23, long r25, IOException r27) {
        boolean isErrorFatal = A0N(r27);
        this.A0U.A0H(WT.A03(r22), 1, -1, null, 0, null, WT.A00(r22), this.A03, r23, r25, WT.A01(r22), r27, isErrorFatal);
        A0E(r22);
        if (isErrorFatal == false) goto L6;
        return 3;
    L6:
        int r4 = A00();
        if (r4 <= this.A02) goto L15;
        boolean madeProgress = true;
    L10:
        if (A0L(r22, r4) == false) goto L14;
        if (madeProgress == false) goto L13;
        return 1;
    L13:
        return 0;
    L14:
        return 2;
    L15:
        madeProgress = false;
        goto L10
    }

    private long A02() {
        long r3 = Long.MIN_VALUE;
        WO[] r6 = this.A0K;
        int r5 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r5) goto L5;
        long largestQueuedTimestampUs = r6[r2].A0F();
        r3 = Math.max(r3, largestQueuedTimestampUs);
        r2 = r2 + 1;
        goto L3
    L5:
        return r3;
    }

    public static /* synthetic */ long A03(CD r1) {
        return r1.A0P;
    }

    public static /* synthetic */ Handler A04(CD r0) {
        return r0.A0R;
    }

    public static /* synthetic */ WQ A05(CD r0) {
        return r0.A08;
    }

    public static /* synthetic */ Runnable A06(CD r0) {
        return r0.A0a;
    }

    public static /* synthetic */ String A08(CD r0) {
        return r0.A0b;
    }

    private void A09() {
        if (this.A0G == false) goto L5;
        return;
    L5:
        if (this.A0F == false) goto L7;
        return;
    L7:
        if (this.A07 != null) goto L9;
        return;
    L9:
        if (this.A0H == false) goto L47;
        WO[] r3 = this.A0K;
        int r2 = r3.length;
        int r1 = 0;
    L12:
        if (r1 >= r2) goto L17;
        if (r3[r1].A0G() == null) goto L15;
        r1 = r1 + 1;
        goto L12
    L15:
        return;
    L17:
        this.A0Y.A01();
        int r6 = this.A0K.length;
        TrackGroup[] r5 = new TrackGroup[r6];
        this.A0N = new boolean[r6];
        this.A0L = new boolean[r6];
        this.A0M = new boolean[r6];
        this.A03 = this.A07.A6r();
        int i = 0;
    L18:
        boolean isAudioVideo = true;
        if (i >= r6) goto L26;
        Format r4 = this.A0K[i].A0G();
        r5[i] = new TrackGroup(new Format[]{r4});
        String r7 = r4.A0O;
        if (AbstractC3354Hs.A0B(r7) == true) goto L24;
        if (AbstractC3354Hs.A09(r7) == true) goto L24;
        isAudioVideo = false;
    L24:
        this.A0N[i] = isAudioVideo;
        this.A0A |= isAudioVideo;
        i = i + 1;
        goto L18
    L26:
        this.A09 = new TrackGroupArray(r5);
        if (this.A0O == (-1)) goto L29;
    L35:
        this.A0F = true;
        this.A0T.AD9(this.A03, this.A07.A9I());
        this.A08.ACj(this);
        return;
    L29:
        if (this.A05 != (-1)) goto L35;
        if (this.A07.A6r() != (-9223372036854775807L)) goto L35;
        String[] r8 = A0d;
        String r9 = r8[4];
        String r10 = r8[5];
        int r11 = r9.charAt(19);
        int trackCount = r10.charAt(19);
        if (r11 == trackCount) goto L38;
        A0d[2] = "7a3gC0RfnKvRSexgB6r2d4KLSEZ";
        this.A00 = 6;
        goto L35
    L38:
        throw new RuntimeException();
    }

    private void A0A() {
        WT r9 = new WT(this, this.A0Q, this.A0W, this.A0S, this.A0Y);
        if (this.A0F == false) goto L11;
        AbstractC3336Ha.A04(A0I());
        long r7 = this.A03;
        if (r7 != (-9223372036854775807L)) goto L7;
    L10:
        r9.A04(this.A07.A7t(this.A06).A00.A00, this.A06);
        this.A06 = -9223372036854775807L;
        goto L11
    L7:
        if (this.A06 < r7) goto L10;
        this.A0B = true;
        this.A06 = -9223372036854775807L;
        return;
    L11:
        this.A02 = A00();
        long r12 = this.A0X.A04(r9, this, this.A00);
        this.A0U.A0E(WT.A03(r9), 1, -1, null, 0, null, WT.A00(r9), this.A03, r12);
    }

    private void A0C(int r9) {
        if (this.A0M[r9] == true) goto L10;
        Format r3 = this.A09.A01(r9).A01(0);
        this.A0U.A06(AbstractC3354Hs.A01(r3.A0O), r3, 0, null, this.A04);
        boolean[] r4 = this.A0M;
        if (A0d[2].length() == 31) goto L9;
        A0d[2] = "eh27oOHcwVOmHzYfi8kDTS";
        r4[r9] = true;
        return;
    L9:
        throw new RuntimeException();
    }

    private void A0D(int r6) {
        if (this.A0E == true) goto L5;
        return;
    L5:
        if (this.A0N[r6] == true) goto L7;
        return;
    L7:
        if (this.A0K[r6].A0M() == true) goto L20;
        String[] r4 = A0d;
        String r1 = r4[7];
        String r5 = r4[1];
        if (r1.charAt(26) != r5.charAt(26)) goto L12;
        String[] r7 = A0d;
        r7[6] = "sgNFiq5UDquEcD4Be";
        r7[0] = "0a9";
        this.A06 = 0;
        int r8 = 0;
        this.A0E = false;
        this.A0D = true;
        this.A04 = 0;
        this.A02 = 0;
        WO[] r2 = this.A0K;
        int r0 = r2.length;
    L14:
        if (r8 >= r0) goto L16;
        r2[r8].A0I();
        r8 = r8 + 1;
        goto L14
    L16:
        this.A08.ABC(this);
        return;
    L12:
        throw new RuntimeException();
    }

    private void A0E(WT r6) {
        if (this.A05 != (-1)) goto L6;
        this.A05 = WT.A02(r6);
        return;
    }

    private final void A0F(WT r21, long r22, long r24) {
        if (this.A03 != (-9223372036854775807L)) goto L8;
        long r5 = A02();
        if (r5 != Long.MIN_VALUE) goto L10;
        long r0 = 0;
    L7:
        this.A03 = r0;
        this.A0T.AD9(r0, this.A07.A9I());
        goto L8
    L10:
        r0 = 10000 + r5;
    L8:
        this.A0U.A0G(WT.A03(r21), 1, -1, null, 0, null, WT.A00(r21), this.A03, r22, r24, WT.A01(r21));
        A0E(r21);
        this.A0B = true;
        this.A08.ABC(this);
    }

    private final void A0G(WT r20, long r21, long r23, boolean r25) {
        this.A0U.A0F(WT.A03(r20), 1, -1, null, 0, null, WT.A00(r20), this.A03, r21, r23, WT.A01(r20));
        if (r25 == true) goto L12;
        A0E(r20);
        WO[] r4 = this.A0K;
        int r3 = r4.length;
        int r2 = 0;
    L5:
        if (r2 >= r3) goto L8;
        r4[r2].A0I();
        r2 = r2 + 1;
        goto L5
    L8:
        if (this.A01 <= 0) goto L13;
        this.A08.ABC(this);
        return;
    L13:
        return;
    }

    public static /* synthetic */ void A0H(CD r0) {
        r0.A09();
    }

    private boolean A0I() {
        if (this.A06 == (-9223372036854775807L)) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean A0J() {
        if (this.A0D == false) goto L5;
    L6:
        return true;
    L5:
        if (A0I() == true) goto L6;
        return false;
    }

    private boolean A0K(long r8) {
        int r6 = this.A0K.length;
        int r5 = 0;
    L3:
        boolean seekInsideQueue = true;
        if (r5 >= r6) goto L19;
        WO r0 = this.A0K[r5];
        r0.A0J();
        int i = r0.A0D(r8, true, false);
        if (i == (-1)) goto L16;
    L7:
        if (seekInsideQueue == true) goto L15;
        if (this.A0N[r5] == true) goto L14;
        boolean r3 = this.A0A;
        String[] r2 = A0d;
        String r1 = r2[4];
        String r4 = r2[5];
        int i2 = r1.charAt(19);
        int trackCount = r4.charAt(19);
        if (i2 == trackCount) goto L18;
        String[] r7 = A0d;
        r7[7] = "iCn5X7g6PoYVWCe4GwpQYWYt9drfTGBT";
        r7[1] = "IDd3eJ2NBG0wgz78gdspZyWtrcrofueQ";
        if (r3 == true) goto L15;
    L18:
        throw new RuntimeException();
    L14:
        return false;
    L15:
        r5 = r5 + 1;
        goto L3
    L16:
        seekInsideQueue = false;
        goto L7
    L19:
        return true;
    }

    private boolean A0L(WT r8, int r9) {
        if (this.A05 != (-1)) goto L8;
        C1 r0 = this.A07;
        if (r0 != null) goto L7;
    L14:
        int r6 = 0;
        if (this.A0F == true) goto L17;
    L20:
        this.A0D = this.A0F;
        this.A04 = 0;
        this.A02 = 0;
        WO[] r4 = this.A0K;
        int r1 = r4.length;
    L21:
        if (r6 >= r1) goto L23;
        r4[r6].A0I();
        r6 = r6 + 1;
        goto L21
    L23:
        r8.A04(0, 0);
        return true;
    L17:
        if (A0J() == true) goto L20;
        this.A0E = true;
        return false;
    L7:
        if (r0.A6r() == (-9223372036854775807L)) goto L14;
    L8:
        this.A02 = r9;
        if (A0d[2].length() == 31) goto L13;
        String[] r2 = A0d;
        r2[6] = "F1SGTXFlfQdsRtCv2";
        r2[0] = "c29";
        return true;
    L13:
        throw new RuntimeException();
    }

    public static /* synthetic */ boolean A0M(CD r0) {
        return r0.A0G;
    }

    public static boolean A0N(IOException r0) {
        return r0 instanceof WM;
    }

    public final int A0O(int r6, long r7) {
        if (A0J() == false) goto L6;
        return 0;
    L6:
        WO r3 = this.A0K[r6];
        if (this.A0B == true) goto L9;
    L15:
        int r4 = r3.A0D(r7, true, true);
        String[] r2 = A0d;
        String r1 = r2[4];
        String r5 = r2[5];
        int skipCount = r1.charAt(19);
        if (skipCount == r5.charAt(19)) goto L21;
        String[] r8 = A0d;
        r8[6] = "NIYG9FQCzFZSe10IE";
        r8[0] = "6cN";
        if (r4 == (-1)) goto L19;
    L11:
        if (r4 <= 0) goto L14;
        A0C(r6);
    L13:
        return r4;
    L14:
        A0D(r6);
        goto L13
    L19:
        r4 = 0;
        goto L11
    L21:
        throw new RuntimeException();
    L9:
        if (r7 <= r3.A0F()) goto L15;
        r4 = r3.A0A();
        goto L11
    }

    public final int A0P(int r11, C31639p r12, C3758Xr r13, boolean r14) {
        if (A0J() == false) goto L5;
        return -3;
    L5:
        int r1 = this.A0K[r11].A0E(r12, r13, r14, this.A0B, this.A04);
        if (r1 != (-4)) goto L9;
        A0C(r11);
    L8:
        return r1;
    L9:
        if (r1 != (-3)) goto L8;
        A0D(r11);
        goto L8
    }

    public final void A0Q() throws IOException {
        this.A0X.A06(this.A00);
    }

    public final void A0R() {
        if (this.A0F == false) goto L7;
        WO[] r3 = this.A0K;
        int r2 = r3.length;
        int r1 = 0;
    L5:
        if (r1 >= r2) goto L7;
        r3[r1].A0H();
        r1 = r1 + 1;
    L7:
        this.A0X.A07(this);
        this.A0R.removeCallbacksAndMessages(null);
        this.A08 = null;
        this.A0G = true;
        this.A0U.A04();
    }

    public final boolean A0S(int r2) {
        if (A0J() == false) goto L5;
    L10:
        return false;
    L5:
        if (this.A0B == false) goto L7;
    L8:
        return true;
    L7:
        if (this.A0K[r2].A0M() == false) goto L10;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final boolean A4T(long r3) {
        if (this.A0B == false) goto L5;
        return false;
    L5:
        if (this.A0E == false) goto L7;
        return false;
    L7:
        if (this.A0F == true) goto L9;
    L12:
        boolean r1 = this.A0Y.A02();
        boolean continuedLoading = this.A0X.A08();
        if (continuedLoading == true) goto L16;
        A0A();
        return true;
    L16:
        return r1;
    L9:
        if (this.A01 != 0) goto L12;
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final void A5A(long r5, boolean r7) {
        int r3 = this.A0K.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L5;
        this.A0K[r2].A0K(r5, r7, this.A0L[r2]);
        r2 = r2 + 1;
        goto L3
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3220Bu
    public final void A5Y() {
        this.A0H = true;
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final long A5x(long r10, AD r12) {
        if (this.A07.A9I() == true) goto L6;
        return 0;
    L6:
        C0 r1 = this.A07.A7t(r10);
        return IF.A0I(r10, r12, r1.A00.A01, r1.A01.A01);
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final long A6D() {
        if (this.A0B == false) goto L6;
        return Long.MIN_VALUE;
    L6:
        if (A0I() == false) goto L14;
        long r3 = this.A06;
        String[] r2 = A0d;
        String r1 = r2[7];
        String r4 = r2[1];
        if (r1.charAt(26) != r4.charAt(26)) goto L10;
        A0d[3] = "ld4wWqv9tK9nTvU7QEEl8vpde5wWqGSi";
        return r3;
    L10:
        throw new RuntimeException();
    L14:
        if (this.A0A == false) goto L21;
        long r5 = Long.MAX_VALUE;
        int i = this.A0K.length;
        int r6 = 0;
    L16:
        if (r6 >= i) goto L23;
        if (this.A0N[r6] == false) goto L20;
        r5 = Math.min(r5, this.A0K[r6].A0F());
    L20:
        r6 = r6 + 1;
    L23:
        if (r5 == Long.MIN_VALUE) goto L25;
        return r5;
    L25:
        return this.A04;
    L21:
        r5 = A02();
        goto L23
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final long A7U() {
        if (this.A01 != 0) goto L7;
        return Long.MIN_VALUE;
    L7:
        return A6D();
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final TrackGroupArray A8B() {
        return this.A09;
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final void AAN() throws IOException {
        A0Q();
    }

    @Override // com.facebook.ads.redexgen.X.H6
    public final /* bridge */ /* synthetic */ void ABz(H8 r8, long r9, long r11, boolean r13) {
        A0G((WT) r8, r9, r11, r13);
    }

    @Override // com.facebook.ads.redexgen.X.H6
    public final /* bridge */ /* synthetic */ void AC1(H8 r7, long r8, long r10) {
        A0F((WT) r7, r8, r10);
    }

    @Override // com.facebook.ads.redexgen.X.H6
    public final /* bridge */ /* synthetic */ int AC2(H8 r8, long r9, long r11, IOException r13) {
        return A01((WT) r8, r9, r11, r13);
    }

    @Override // com.facebook.ads.redexgen.X.H9
    public final void AC6() {
        WO[] r3 = this.A0K;
        int r2 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r2) goto L5;
        r3[r1].A0I();
        r1 = r1 + 1;
        goto L3
    L5:
        this.A0S.A03();
    }

    @Override // com.facebook.ads.redexgen.X.FA
    public final void ADS(Format r3) {
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final void AE4(WQ r2, long r3) {
        this.A08 = r2;
        this.A0Y.A02();
        A0A();
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final long AEL() {
        if (this.A0C == true) goto L5;
        this.A0U.A05();
        this.A0C = true;
    L5:
        boolean r3 = this.A0D;
        String[] r2 = A0d;
        String r1 = r2[6];
        String r0 = r2[0];
        if (r1.length() == r0.length()) goto L18;
        A0d[2] = "";
        if (r3 == true) goto L10;
    L15:
        String[] r4 = A0d;
        String r5 = r4[7];
        String r6 = r4[1];
        if (r5.charAt(26) != r6.charAt(26)) goto L18;
        String[] r7 = A0d;
        r7[4] = "a8TiTKBNhx8jXxPRrcAgh1BUcIw96G2f";
        r7[5] = "NHpS1UqcJuZi4hHtySMRiLK65X8yfSYb";
        return -9223372036854775807L;
    L10:
        if (this.A0B == false) goto L12;
    L13:
        this.A0D = false;
        return this.A04;
    L12:
        if (A00() <= this.A02) goto L15;
    L18:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final void AER(long r1) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3220Bu
    public final void AFi(C1 r3) {
        this.A07 = r3;
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final long AFl(long r6) {
        if (this.A07.A9I() == false) goto L11;
    L4:
        this.A04 = r6;
        int r3 = 0;
        this.A0D = false;
        if (A0I() == true) goto L14;
        boolean r4 = A0K(r6);
        String[] r2 = A0d;
        String r1 = r2[4];
        String r5 = r2[5];
        if (r1.charAt(19) == r5.charAt(19)) goto L13;
        String[] r7 = A0d;
        r7[4] = "4t4h1X84Q9aXzP6i3O1IFqP61fZwJyic";
        r7[5] = "YchhDxV7HDCpyjRy2lVbypcIuIxdt4SR";
        if (r4 == false) goto L14;
        return r6;
    L13:
        throw new RuntimeException();
    L14:
        this.A0E = false;
        this.A06 = r6;
        this.A0B = false;
        if (this.A0X.A08() == false) goto L18;
        this.A0X.A05();
    L17:
        return r6;
    L18:
        WO[] r8 = this.A0K;
        int r9 = r8.length;
    L19:
        if (r3 >= r9) goto L17;
        r8[r3].A0I();
        r3 = r3 + 1;
        goto L19
    L11:
        r6 = 0;
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3220Bu
    public final C4 AGi(int r5, int r6) {
        int r3 = this.A0K.length;
        int i = 0;
    L3:
        if (i >= r3) goto L9;
        int trackCount = this.A0J[i];
        if (trackCount == r5) goto L7;
        i = i + 1;
        goto L3
    L7:
        return this.A0K[i];
    L9:
        WO r2 = new WO(this.A0V);
        r2.A0L(this);
        int trackCount2 = r3 + 1;
        int[] r0 = Arrays.copyOf(this.A0J, trackCount2);
        this.A0J = r0;
        r0[r3] = r5;
        int trackCount3 = r3 + 1;
        WO[] r1 = (WO[]) Arrays.copyOf(this.A0K, trackCount3);
        this.A0K = r1;
        r1[r3] = r2;
        return r2;
    }
}
