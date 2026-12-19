package com.facebook.ads.redexgen.X;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XJ implements InterfaceC3234Cl {
    public static byte[] A0C;
    public static String[] A0D;
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public final long A08;
    public final long A09;
    public final C3233Ck A0A;
    public final AbstractC3237Co A0B;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final long A01(long r15, InterfaceC3219Bt r17) throws IOException, InterruptedException {
        long r12 = 2;
        if (this.A04 == this.A01) goto L5;
        long r1 = r17.A7i();
        if (A0D(r17, this.A01) == true) goto L13;
        long r3 = this.A04;
        if (r3 == r1) goto L12;
        return r3;
    L12:
        throw new IOException(A09(0, 25, 22));
    L13:
        this.A0A.A03(r17, false);
        r17.AFM();
        long r16 = r15 - this.A0A.A05;
        int r9 = this.A0A.A01 + this.A0A.A00;
        if (r16 < 0) goto L18;
        if (r16 > 72000) goto L18;
        r17.AGP(r9);
        return -(this.A0A.A05 + 2);
    L18:
        if (r16 >= 0) goto L26;
        this.A01 = r1;
        this.A02 = this.A0A.A05;
    L20:
        long r4 = this.A01;
        long r2 = this.A04;
        String[] r6 = A0D;
        if (r6[4].charAt(12) == r6[0].charAt(12)) goto L36;
        A0D[3] = "zvKF8WQUI0SajHpo4Xv9v8DHT9e2MTPL";
        if ((r4 - r2) >= 100000) goto L30;
        this.A01 = r2;
        return r2;
    L30:
        long r5 = r9;
        if (r16 > 0) goto L34;
    L32:
        long r7 = r17.A7i();
        long r8 = this.A01;
        long r10 = this.A04;
        return Math.min(Math.max((r7 - (r5 * r12)) + (((r8 - r10) * r16) / (this.A02 - this.A05)), r10), this.A01 - 1);
    L34:
        r12 = 1;
        goto L32
    L36:
        throw new RuntimeException();
    L26:
        this.A04 = r17.A7i() + ((long) r9);
        this.A05 = this.A0A.A05;
        if (((this.A01 - this.A04) + ((long) r9)) >= 100000) goto L20;
        r17.AGP(r9);
        return -(this.A05 + 2);
    L5:
        return -(this.A05 + 2);
    }

    public static String A09(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0C, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 78);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0A() {
        A0C = new byte[]{22, 55, 120, 55, Utf8.REPLACEMENT_BYTE, Utf8.REPLACEMENT_BYTE, 120, 40, 57, Utf8.REPLACEMENT_BYTE, 61, 120, 59, 57, 54, 120, 58, 61, 120, 62, 55, 45, 54, 60, 118};
    }

    static {
        A0D = new String[]{"qlUqm53dx2wRFYI19yFYkvkmPQFopPfK", "kfzPj4jiKhQrTstJ9wOtTomcMDMJFI2R", "tio4jxSpdKgrcMNksdh3F2ai0PxCizyi", "S5qskWqDqPkhPpuUuuvRcKySD9vc4n0H", "X67UodKHNvmZa3DnASt4fZlpL2cJMcNV", "01LnOYH7rGQp5f5o2UGBiyg7bnJQxBa8", "qDTiiMVukWANjWrPbJo4riKeblMOo1tu", "5dAWhKcmsHilqUXjq3PFXu2GkNxyPnDG"};
        A0A();
    }

    public XJ(long r5, long r7, AbstractC3237Co r9, int r10, long r11) {
        this.A0A = new C3233Ck();
        if (r5 >= 0) goto L5;
    L12:
        boolean r0 = false;
    L7:
        AbstractC3336Ha.A03(r0);
        this.A0B = r9;
        this.A09 = r5;
        this.A08 = r7;
        if (r10 != (r7 - r5)) goto L11;
        this.A07 = r11;
        this.A00 = 3;
        return;
    L11:
        this.A00 = 0;
        return;
    L5:
        if (r7 <= r5) goto L12;
        r0 = true;
        goto L7
    }

    private long A00(long r9, long r11, long r13) {
        long r2 = this.A08;
        long r0 = this.A09;
        long r10 = r9 + ((((r2 - r0) * r11) / this.A07) - r13);
        if (r10 >= r0) goto L6;
        r10 = this.A09;
    L6:
        if (r10 >= r2) goto L8;
        return r10;
    L8:
        return r2 - 1;
    }

    private final long A02(InterfaceC3219Bt r6) throws IOException, InterruptedException {
        A0C(r6);
        this.A0A.A02();
    L3:
        int r3 = this.A0A.A04;
        String[] r2 = A0D;
        String r1 = r2[4];
        String r4 = r2[0];
        if (r1.charAt(12) == r4.charAt(12)) goto L13;
        String[] r5 = A0D;
        r5[1] = "8L7HD1AI4we5ropKbStlQEIIPOmJrEUL";
        r5[2] = "xLnKc6RM4Edpr9DSdPLSxPAMnW98GKHb";
        if ((r3 & 4) == 4) goto L11;
        if (r6.A7i() >= this.A08) goto L11;
        this.A0A.A03(r6, false);
        r6.AGP(this.A0A.A01 + this.A0A.A00);
    L11:
        return this.A0A.A05;
    L13:
        throw new RuntimeException();
    }

    private final long A03(InterfaceC3219Bt r5, long r6, long r8) throws IOException, InterruptedException {
        this.A0A.A03(r5, false);
    L4:
        if (this.A0A.A05 >= r6) goto L6;
        r5.AGP(this.A0A.A01 + this.A0A.A00);
        r8 = this.A0A.A05;
        this.A0A.A03(r5, false);
        goto L4
    L6:
        r5.AFM();
        return r8;
    }

    public static /* synthetic */ long A04(XJ r1) {
        return r1.A09;
    }

    public static /* synthetic */ long A05(XJ r1) {
        return r1.A07;
    }

    public static /* synthetic */ long A06(XJ r0, long r1, long r3, long r5) {
        return r0.A00(r1, r3, r5);
    }

    private final XK A07() {
        C3231Ci r1 = null;
        if (this.A07 != 0) goto L5;
        return null;
    L5:
        return new XK(this, r1);
    }

    public static /* synthetic */ AbstractC3237Co A08(XJ r0) {
        return r0.A0B;
    }

    private final void A0B() {
        this.A04 = this.A09;
        this.A01 = this.A08;
        this.A05 = 0;
        this.A02 = this.A07;
    }

    private final void A0C(InterfaceC3219Bt r3) throws IOException, InterruptedException {
        if (A0D(r3, this.A08) == false) goto L6;
        return;
    L6:
        throw new EOFException();
    }

    private final boolean A0D(InterfaceC3219Bt r10, long r11) throws IOException, InterruptedException {
        long r7 = Math.min(3 + r11, this.A08);
        byte[] r3 = new byte[2048];
        int i = r3.length;
    L4:
        if ((r10.A7i() + ((long) i)) <= r7) goto L8;
        i = (int) (r7 - r10.A7i());
        if (i >= 4) goto L8;
        return false;
    L8:
        r10.ADw(r3, 0, i, false);
        int r4 = 0;
    L10:
        if (r4 >= (i - 3)) goto L22;
        int peekLength = r3[r4];
        if (peekLength != 79) goto L21;
        if (r3[r4 + 1] != 103) goto L21;
        if (r3[r4 + 2] != 103) goto L21;
        int peekLength2 = r3[r4 + 3];
        if (peekLength2 != 83) goto L21;
        r10.AGP(r4);
        return true;
    L21:
        r4 = r4 + 1;
        goto L10
    L22:
        r10.AGP(i - 3);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3234Cl
    public final /* bridge */ /* synthetic */ C1 A4m() {
        return A07();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3234Cl
    public final long AEI(InterfaceC3219Bt r14) throws IOException, InterruptedException {
        switch(this.A00) {
            case 0: goto L21;
            case 1: goto L29;
            case 2: goto L8;
            case 3: goto L6;
            default: goto L5;
        };
    L6:
        return -1;
    L8:
        long currentGranule = this.A06;
        if (A0D[3].charAt(18) != 'v') goto L11;
        A0D[3] = "5HAo5Th3dlJMt4bYi9vd99sok2AKRnDx";
        if (currentGranule != 0) goto L17;
        long currentGranule2 = 0;
    L15:
        this.A00 = 3;
        return -(2 + currentGranule2);
    L17:
        long position = A01(currentGranule, r14);
        if (position < 0) goto L20;
        return position;
    L20:
        currentGranule2 = A03(r14, this.A06, -(position + 2));
        goto L15
    L11:
        throw new RuntimeException();
    L21:
        long r3 = r14.A7i();
        this.A03 = r3;
        this.A00 = 1;
        long r1 = this.A08;
        if (A0D[5].charAt(14) == 'E') goto L26;
        String[] r7 = A0D;
        r7[1] = "y7O6pPdi4ZltSjD6KADDWtfh1EQ3ypYE";
        r7[2] = "PCOWfrd56ab6qHMTUxzEVaAjhpd6ZxlM";
        long r2 = r1 - 65307;
        if (r2 <= r3) goto L29;
    L25:
        return r2;
    L26:
        String[] r8 = A0D;
        r8[4] = "CYddPgWATLyxqxIaeTkpx7ccDiEA63Cn";
        r8[0] = "yHXSkk2QTXaOjUGCO1LifWaF4YjGjaVe";
        r2 = r1 - 65307;
        if (r2 > r3) goto L25;
    L29:
        this.A07 = A02(r14);
        this.A00 = 3;
        return this.A03;
    L5:
        throw new IllegalStateException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3234Cl
    public final long AGX(long r5) {
        int r1 = this.A00;
        if (r1 == 3) goto L5;
        if (r1 == 2) goto L5;
        boolean r0 = false;
    L6:
        AbstractC3336Ha.A03(r0);
        long r2 = 0;
        if (r5 != 0) goto L10;
    L8:
        this.A06 = r2;
        this.A00 = 2;
        A0B();
        return this.A06;
    L10:
        r2 = this.A0B.A04(r5);
    L5:
        r0 = true;
        goto L6
    }
}
