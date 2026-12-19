package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class F8 {
    public static String[] A0I;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public long A07;
    public Format A08;
    public boolean A09;
    public boolean A0A;
    public int[] A0B;
    public int[] A0C;
    public int[] A0D;
    public long[] A0E;
    public long[] A0F;
    public Format[] A0G;
    public C3[] A0H;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized int A09(C31639p r6, C3758Xr r7, boolean r8, boolean r9, Format r10, F7 r11) {
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L4:
        if (A0I() == true) goto L18;
        if (r9 == false) goto L9;
        r7.A02(4);     // Catch: Throwable -> L32
        monitor-exit(this);
        return -4;
    L9:
        Format r0 = this.A08;     // Catch: Throwable -> L32
        if (r0 == null) goto L16;
        if (r8 == true) goto L13;
        if (r0 == r10) goto L16;
    L13:
        r6.A00 = r0;     // Catch: Throwable -> L32
        monitor-exit(this);
        return -5;
    L16:
        monitor-exit(this);
        return -3;
    L18:
        int r2 = A00(this.A03);     // Catch: Throwable -> L32
        if (r8 == false) goto L21;
    L22:
        r6.A00 = this.A0G[r2];     // Catch: Throwable -> L32
        monitor-exit(this);
        return -5;
    L21:
        if (this.A0G[r2] != r10) goto L22;
        if (r7.A0B() == false) goto L29;
        monitor-exit(this);
        return -3;
    L29:
        r7.A00 = this.A0F[r2];     // Catch: Throwable -> L32
        r7.A02(this.A0B[r2]);     // Catch: Throwable -> L32
        r11.A00 = this.A0C[r2];     // Catch: Throwable -> L32
        r11.A01 = this.A0E[r2];     // Catch: Throwable -> L32
        r11.A02 = this.A0H[r2];     // Catch: Throwable -> L32
        this.A03++;     // Catch: Throwable -> L32
        monitor-exit(this);
        return -4;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0G(long r14, int r16, long r17, int r19, C3 r20) {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (this.A0A == false) goto L12;
        if ((r16 & 1) != 0) goto L10;
        monitor-exit(this);
        return;
    L10:
        this.A0A = false;     // Catch: Throwable -> L20
    L12:
        if (this.A09 == true) goto L14;
        boolean r0 = true;
    L15:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L20
        A04(r14);     // Catch: Throwable -> L20
        int r3 = A00(this.A02);     // Catch: Throwable -> L20
        this.A0F[r3] = r14;     // Catch: Throwable -> L20
        long[] r1 = this.A0E;     // Catch: Throwable -> L20
        r1[r3] = r17;     // Catch: Throwable -> L20
        this.A0C[r3] = r19;     // Catch: Throwable -> L20
        this.A0B[r3] = r16;     // Catch: Throwable -> L20
        this.A0H[r3] = r20;     // Catch: Throwable -> L20
        this.A0G[r3] = this.A08;     // Catch: Throwable -> L20
        this.A0D[r3] = this.A05;     // Catch: Throwable -> L20
        int r2 = this.A02 + 1;     // Catch: Throwable -> L20
        this.A02 = r2;     // Catch: Throwable -> L20
        int r11 = this.A01;     // Catch: Throwable -> L20
        if (r2 != r11) goto L18;
        int r10 = r11 + 1000;     // Catch: Throwable -> L20
        int[] r9 = new int[r10];     // Catch: Throwable -> L20
        long[] r8 = new long[r10];     // Catch: Throwable -> L20
        long[] r7 = new long[r10];     // Catch: Throwable -> L20
        int[] r6 = new int[r10];     // Catch: Throwable -> L20
        int[] r4 = new int[r10];     // Catch: Throwable -> L20
        C3[] r5 = new C3[r10];     // Catch: Throwable -> L20
        Format[] r12 = new Format[r10];     // Catch: Throwable -> L20
        int r13 = this.A04;     // Catch: Throwable -> L20
        int r15 = r11 - r13;     // Catch: Throwable -> L20
        System.arraycopy(r1, r13, r8, 0, r15);     // Catch: Throwable -> L20
        System.arraycopy(this.A0F, this.A04, r7, 0, r15);     // Catch: Throwable -> L20
        System.arraycopy(this.A0B, this.A04, r6, 0, r15);     // Catch: Throwable -> L20
        System.arraycopy(this.A0C, this.A04, r4, 0, r15);     // Catch: Throwable -> L20
        System.arraycopy(this.A0H, this.A04, r5, 0, r15);     // Catch: Throwable -> L20
        System.arraycopy(this.A0G, this.A04, r12, 0, r15);     // Catch: Throwable -> L20
        System.arraycopy(this.A0D, this.A04, r9, 0, r15);     // Catch: Throwable -> L20
        int r18 = this.A04;     // Catch: Throwable -> L20
        System.arraycopy(this.A0E, 0, r8, r15, r18);     // Catch: Throwable -> L20
        System.arraycopy(this.A0F, 0, r7, r15, r18);     // Catch: Throwable -> L20
        System.arraycopy(this.A0B, 0, r6, r15, r18);     // Catch: Throwable -> L20
        System.arraycopy(this.A0C, 0, r4, r15, r18);     // Catch: Throwable -> L20
        System.arraycopy(this.A0H, 0, r5, r15, r18);     // Catch: Throwable -> L20
        System.arraycopy(this.A0G, 0, r12, r15, r18);     // Catch: Throwable -> L20
        System.arraycopy(this.A0D, 0, r9, r15, r18);     // Catch: Throwable -> L20
        this.A0E = r8;     // Catch: Throwable -> L20
        this.A0F = r7;     // Catch: Throwable -> L20
        this.A0B = r6;     // Catch: Throwable -> L20
        this.A0C = r4;     // Catch: Throwable -> L20
        this.A0H = r5;     // Catch: Throwable -> L20
        this.A0G = r12;     // Catch: Throwable -> L20
        this.A0D = r9;     // Catch: Throwable -> L20
        this.A04 = 0;     // Catch: Throwable -> L20
        this.A02 = this.A01;     // Catch: Throwable -> L20
        this.A01 = r10;     // Catch: Throwable -> L20
    L18:
        monitor-exit(this);
        return;
    L14:
        r0 = false;
        goto L15
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized boolean A0J(long r7) {
        monitor-enter(this);
        boolean r4 = false;
        if (this.A02 != 0) goto L11;
        if (r7 <= this.A06) goto L8;
        r4 = true;
    L8:
        monitor-exit(this);
        return r4;
    L11:
        if (Math.max(this.A06, A03(this.A03)) < r7) goto L14;
        monitor-exit(this);
        return false;
    L14:
        int r5 = this.A02;     // Catch: Throwable -> L25
        int r3 = A00(r5 - 1);     // Catch: Throwable -> L25
    L16:
        if (r5 <= this.A03) goto L22;
        if (this.A0F[r3] < r7) goto L22;
        r5 = r5 - 1;     // Catch: Throwable -> L25
        r3 = r3 - 1;     // Catch: Throwable -> L25
        if (r3 != (-1)) goto L16;
        r3 = this.A01 - 1;     // Catch: Throwable -> L25
    L22:
        A0C(this.A00 + r5);     // Catch: Throwable -> L25
        monitor-exit(this);
        return true;
    L25:
        th = move-exception;
        throw th;
    }

    static {
        A0I = new String[]{"AXNp2q2PpEahITHLh", "xQEpoEpGgC2eanPxpW7aZYHhG9yms2rq", "3j6TAof", "i8THqobYCLYXuqAnsJGXzeKTVyKCbEfb", "ggw9auSRsP4B09On0iatBfmdaYF861sQ", "10OfiNQ0BRtOqE95ZnYZi1qGxLNxD1sx", "iFzh6NRuyiOyJdjYiPViJ2RhowiTnlD0", "JJpEbWQFS8eJaCoVgzG8fIG9CRI9jzfg"};
    }

    public F8() {
        this.A01 = 1000;
        this.A0D = new int[1000];
        this.A0E = new long[1000];
        this.A0F = new long[1000];
        this.A0B = new int[1000];
        this.A0C = new int[1000];
        this.A0H = new C3[1000];
        this.A0G = new Format[1000];
        this.A06 = Long.MIN_VALUE;
        this.A07 = Long.MIN_VALUE;
        this.A09 = true;
        this.A0A = true;
    }

    private int A00(int r3) {
        int r1 = this.A04 + r3;
        int relativeIndex = this.A01;
        if (r1 >= relativeIndex) goto L6;
        return r1;
    L6:
        return r1 - relativeIndex;
    }

    private int A01(int r6, int r7, long r8, boolean r10) {
        int r4 = -1;
        int r3 = 0;
    L3:
        if (r3 >= r7) goto L14;
        if (this.A0F[r6] > r8) goto L14;
        if (r10 == false) goto L9;
        int sampleCountToTarget = this.A0B[r6];
        if ((sampleCountToTarget & 1) != 0) goto L9;
    L10:
        r6 = r6 + 1;
        int sampleCountToTarget2 = this.A01;
        if (r6 != sampleCountToTarget2) goto L13;
        r6 = 0;
    L13:
        r3 = r3 + 1;
    L9:
        r4 = r3;
    L14:
        return r4;
    }

    private long A02(int r5) {
        this.A06 = Math.max(this.A06, A03(r5));
        int r2 = this.A02 - r5;
        this.A02 = r2;
        this.A00 += r5;
        int r0 = this.A04 + r5;
        this.A04 = r0;
        int r1 = this.A01;
        if (r0 < r1) goto L5;
        this.A04 = r0 - r1;
    L5:
        int r3 = this.A03 - r5;
        this.A03 = r3;
        if (r3 >= 0) goto L8;
        this.A03 = 0;
    L8:
        if (r2 != 0) goto L15;
        int r4 = this.A04;
        if (r4 != 0) goto L13;
    L11:
        int r6 = r1 - 1;
        return this.A0E[r6] + ((long) this.A0C[r6]);
    L13:
        r1 = r4;
        goto L11
    L15:
        return this.A0E[this.A04];
    }

    private long A03(int r8) {
        if (r8 != 0) goto L5;
        return Long.MIN_VALUE;
    L5:
        long r1 = Long.MIN_VALUE;
        int r0 = A00(r8 - 1);
        int r5 = 0;
    L6:
        if (r5 >= r8) goto L9;
        r1 = Math.max(r1, this.A0F[r0]);
        int i = this.A0B[r0];
        if ((i & 1) != 0) goto L9;
        r0 = r0 - 1;
        if (r0 != (-1)) goto L15;
        int r6 = this.A01;
        String[] r4 = A0I;
        if (r4[6].charAt(24) == r4[3].charAt(24)) goto L17;
        String[] r7 = A0I;
        r7[2] = "ogUh654";
        r7[5] = "2cGjVSXzBWiJJ6u2fOJU9D000d34dgjx";
        r0 = r6 - 1;
        goto L15
    L17:
        throw new RuntimeException();
    L15:
        r5 = r5 + 1;
    L9:
        return r1;
    }

    private final synchronized void A04(long r3) {
        monitor-enter(this);
        this.A07 = Math.max(this.A07, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final int A05() {
        return this.A00 + this.A03;
    }

    public final int A06() {
        return this.A00 + this.A02;
    }

    public final synchronized int A07() {
        monitor-enter(this);
        int skipCount = this.A02;     // Catch: Throwable -> L6
        int r0 = skipCount - this.A03;     // Catch: Throwable -> L6
        this.A03 = skipCount;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized int A08(long r11, boolean r13, boolean r14) {
        monitor-enter(this);
        int r5 = A00(this.A03);     // Catch: Throwable -> L19
        if (A0I() == true) goto L6;
    L10:
        monitor-exit(this);
        return -1;
    L6:
        if (r11 < this.A0F[r5]) goto L10;
        if (r11 <= this.A07) goto L12;
        if (r14 == false) goto L10;
    L12:
        int r6 = this.A02;     // Catch: Throwable -> L19
        int relativeReadIndex = this.A03;     // Catch: Throwable -> L19
        int offset = A01(r5, r6 - relativeReadIndex, r11, r13);     // Catch: Throwable -> L19
        if (offset != (-1)) goto L16;
        monitor-exit(this);
        return -1;
    L16:
        int relativeReadIndex2 = this.A03;     // Catch: Throwable -> L19
        this.A03 = relativeReadIndex2 + offset;     // Catch: Throwable -> L19
        monitor-exit(this);
        return offset;
    L19:
        th = move-exception;
        throw th;
    }

    public final synchronized long A0A() {
        monitor-enter(this);
        int r0 = this.A02;     // Catch: Throwable -> L11
        if (r0 != 0) goto L8;
        monitor-exit(this);
        return -1;
    L8:
        long r1 = A02(r0);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L11:
        th = move-exception;
        throw th;
    }

    public final synchronized long A0B() {
        monitor-enter(this);
        long r0 = this.A07;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final long A0C(int r6) {
        int r2 = A06() - r6;
        if (r2 < 0) goto L11;
        int r1 = this.A02;
        int discardCount = this.A03;
        if (r2 > (r1 - discardCount)) goto L11;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A03(r0);
        int discardCount2 = this.A02 - r2;
        this.A02 = discardCount2;
        this.A07 = Math.max(this.A06, A03(discardCount2));
        int discardCount3 = this.A02;
        if (discardCount3 != 0) goto L12;
        return 0;
    L12:
        int relativeLastWriteIndex = A00(discardCount3 - 1);
        return this.A0E[relativeLastWriteIndex] + ((long) this.A0C[relativeLastWriteIndex]);
    L11:
        r0 = false;
        goto L7
    }

    public final synchronized long A0D(long r12, boolean r14, boolean r15) {
        monitor-enter(this);
        int r7 = this.A02;     // Catch: Throwable -> L21
        if (r7 == 0) goto L19;
        long[] r0 = this.A0F;     // Catch: Throwable -> L21
        int searchLength = this.A04;     // Catch: Throwable -> L21
        if (r12 < r0[searchLength]) goto L19;
        if (r15 == false) goto L12;
        int r1 = this.A03;     // Catch: Throwable -> L21
        if (r1 == r7) goto L12;
        r7 = r1 + 1;     // Catch: Throwable -> L21
    L12:
        int r2 = A01(searchLength, r7, r12, r14);     // Catch: Throwable -> L21
        if (r2 != (-1)) goto L16;
        monitor-exit(this);
        return -1;
    L16:
        long r3 = A02(r2);     // Catch: Throwable -> L21
        monitor-exit(this);
        return r3;
    L19:
        monitor-exit(this);
        return -1;
    L21:
        th = move-exception;
        throw th;
    }

    public final synchronized Format A0E() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A09 == true) goto L7;
        Format r0 = this.A08;     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return r0;
    L7:
        r0 = null;
        goto L8
    }

    public final synchronized void A0F() {
        monitor-enter(this);
        this.A03 = 0;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void A0H(boolean r4) {
        this.A02 = 0;
        this.A00 = 0;
        this.A04 = 0;
        this.A03 = 0;
        this.A0A = true;
        this.A06 = Long.MIN_VALUE;
        this.A07 = Long.MIN_VALUE;
        if (r4 == false) goto L6;
        this.A08 = null;
        this.A09 = true;
        return;
    }

    public final synchronized boolean A0I() {
        monitor-enter(this);
        if (this.A03 != this.A02) goto L7;
        boolean r0 = false;
    L8:
        monitor-exit(this);
        return r0;
    L7:
        r0 = true;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean A0K(Format r4) {
        monitor-enter(this);
        if (r4 != null) goto L8;
        this.A09 = true;     // Catch: Throwable -> L15
        monitor-exit(this);
        return false;
    L8:
        this.A09 = false;     // Catch: Throwable -> L15
        if (IF.A0g(r4, this.A08) == false) goto L12;
        monitor-exit(this);
        return false;
    L12:
        this.A08 = r4;     // Catch: Throwable -> L15
        monitor-exit(this);
        return true;
    L15:
        th = move-exception;
        throw th;
    }
}
