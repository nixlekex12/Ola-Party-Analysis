package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W2 implements InterfaceC3323Gm {
    public static byte[] A08;
    public int A00;
    public int A01;
    public int A02;
    public C3322Gl[] A03;
    public final int A04;
    public final boolean A05;
    public final byte[] A06;
    public final C3322Gl[] A07;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A08, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 19);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A08 = new byte[]{100, 104, 40, 19, 24, 5, 13, 24, 30, 9, 24, 25, 93, 28, 17, 17, 18, 30, 28, 9, 20, 18, 19, 71, 93};
    }

    public W2(boolean r2, int r3) {
        this(r2, r3, 0);
    }

    public W2(boolean r7, int r8, int r9) {
        boolean r1 = false;
        if (r8 <= 0) goto L13;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        if (r9 < 0) goto L8;
        r1 = true;
    L8:
        AbstractC3336Ha.A03(r1);
        this.A05 = r7;
        this.A04 = r8;
        this.A01 = r9;
        this.A03 = new C3322Gl[r9 + 100];
        if (r9 <= 0) goto L14;
        this.A06 = new byte[r9 * r8];
        int r4 = 0;
    L11:
        if (r4 >= r9) goto L15;
        C3322Gl[] r2 = this.A03;
        byte[] r3 = this.A06;
        r2[r4] = new C3322Gl(r3, r4 * r8);
        r4 = r4 + 1;
    L15:
        this.A07 = new C3322Gl[1];
        return;
    L14:
        this.A06 = null;
        goto L15
    L13:
        r0 = false;
        goto L5
    }

    public final synchronized int A02() {
        monitor-enter(this);
        int r1 = this.A00 * this.A04;
        monitor-exit(this);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void A03() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.A05 == false) goto L6;
        A04(0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public final synchronized void A04(int r2) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (r2 >= this.A02) goto L6;
        boolean targetBufferSizeReduced = true;
    L7:
        this.A02 = r2;     // Catch: Throwable -> L12
        if (targetBufferSizeReduced == false) goto L10;
        AGj();     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L6:
        targetBufferSizeReduced = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3323Gm
    public final synchronized C3322Gl A3X() {
        monitor-enter(this);
        this.A00++;     // Catch: Throwable -> L9
        int r0 = this.A01;     // Catch: Throwable -> L9
        if (r0 <= 0) goto L6;
        C3322Gl[] r3 = this.A03;     // Catch: Throwable -> L9
        int r2 = r0 - 1;     // Catch: Throwable -> L9
        this.A01 = r2;     // Catch: Throwable -> L9
        C3322Gl r1 = r3[r2];     // Catch: Throwable -> L9
        r3[r2] = null;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r1;
    L6:
        r1 = new C3322Gl(new byte[this.A04], 0);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3323Gm
    public final int A7D() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3323Gm
    public final synchronized void AEW(C3322Gl r3) {
        monitor-enter(this);
        C3322Gl[] r1 = this.A07;     // Catch: Throwable -> L6
        r1[0] = r3;     // Catch: Throwable -> L6
        AEX(r1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3323Gm
    public final synchronized void AEX(C3322Gl[] r7) {
        monitor-enter(this);
        int r3 = this.A01;     // Catch: Throwable -> L18
        int r1 = r7.length + r3;     // Catch: Throwable -> L18
        C3322Gl[] r2 = this.A03;     // Catch: Throwable -> L18
        if (r1 < r2.length) goto L6;
        this.A03 = (C3322Gl[]) Arrays.copyOf(r2, Math.max(r2.length * 2, r3 + r7.length));     // Catch: Throwable -> L18
    L6:
        int r5 = r7.length;     // Catch: Throwable -> L18
        int r4 = 0;
    L7:
        if (r4 >= r5) goto L15;
        C3322Gl r6 = r7[r4];     // Catch: Throwable -> L18
        if (r6.A01 == this.A06) goto L12;
        if (r6.A01.length == this.A04) goto L12;
        throw new IllegalArgumentException(A00(2, 23, 110) + System.identityHashCode(r6.A01) + A00(0, 2, 91) + System.identityHashCode(this.A06) + A00(0, 2, 91) + r6.A01.length + A00(0, 2, 91) + this.A04);     // Catch: Throwable -> L18
    L12:
        C3322Gl[] r8 = this.A03;     // Catch: Throwable -> L18
        int r9 = this.A01;     // Catch: Throwable -> L18
        this.A01 = r9 + 1;     // Catch: Throwable -> L18
        r8[r9] = r6;     // Catch: Throwable -> L18
        r4 = r4 + 1;     // Catch: Throwable -> L18
        goto L7
    L15:
        this.A00 -= r7.length;     // Catch: Throwable -> L18
        notifyAll();     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3323Gm
    public final synchronized void AGj() {
        monitor-enter(this);
        int r1 = IF.A04(this.A02, this.A04);     // Catch: Throwable -> L25
        int targetAllocationCount = this.A00;     // Catch: Throwable -> L25
        int highIndex = Math.max(0, r1 - targetAllocationCount);     // Catch: Throwable -> L25
        int targetAvailableCount = this.A01;     // Catch: Throwable -> L25
        if (highIndex < targetAvailableCount) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.A06 == null) goto L22;
        int lowIndex = 0;
        int r6 = targetAvailableCount - 1;     // Catch: Throwable -> L25
    L10:
        if (lowIndex > r6) goto L18;
        C3322Gl highAllocation = this.A03[lowIndex];     // Catch: Throwable -> L25
        if (highAllocation.A01 == this.A06) goto L13;
        C3322Gl lowAllocation = this.A03[r6];     // Catch: Throwable -> L25
        if (lowAllocation.A01 != this.A06) goto L16;
        C3322Gl[] r2 = this.A03;     // Catch: Throwable -> L25
        r2[lowIndex] = lowAllocation;     // Catch: Throwable -> L25
        int targetAllocationCount2 = r6 - 1;     // Catch: Throwable -> L25
        r2[r6] = highAllocation;     // Catch: Throwable -> L25
        r6 = targetAllocationCount2;
        lowIndex = lowIndex + 1;     // Catch: Throwable -> L25
        goto L10
    L16:
        r6 = r6 - 1;     // Catch: Throwable -> L25
        goto L10
    L13:
        lowIndex = lowIndex + 1;     // Catch: Throwable -> L25
        goto L10
    L18:
        highIndex = Math.max(highIndex, lowIndex);     // Catch: Throwable -> L25
        int targetAllocationCount3 = this.A01;     // Catch: Throwable -> L25
        if (highIndex < targetAllocationCount3) goto L22;
        monitor-exit(this);
        return;
    L22:
        Arrays.fill(this.A03, highIndex, this.A01, null);     // Catch: Throwable -> L25
        this.A01 = highIndex;     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L25:
        th = move-exception;
        throw th;
    }
}
