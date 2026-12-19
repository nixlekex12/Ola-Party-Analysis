package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ED implements Runnable {
    public static byte[] A08;
    public static String[] A09;
    public Thread A00;
    public Throwable A01;
    public final int A02;
    public final int A03;
    public final DownloadAction A04;
    public final EG A05;
    public volatile int A06;
    public volatile EK A07;

    public static String A07(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A08, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] - r6) - 106;
        if (A09[2].length() == 31) goto L9;
        String[] r2 = A09;
        r2[1] = "SxpsrgoFQf8yDU92Sremp";
        r2[3] = "hhSclg15fgRacyt55sjc8";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A0B() {
        A08 = new byte[]{-49, -6, 2, -7, -9, -6, -20, -17, -85, -16, -3, -3, -6, -3, -71, -85, -35, -16, -1, -3, 4, -85, -41, -22, -8, -22, -7, -91, -22, -9, -9, -12, -9, -91, -24, -12, -6, -13, -7, -77, -91, -23, -12, -4, -13, -15, -12, -26, -23, -22, -23, -57, -2, -7, -22, -8, -91, -62, -91, -16, -3, 15, 7, -68, 5, 15, -68, 15, 16, -3, 14, 16, 1, 0};
    }

    static {
        A09 = new String[]{"vVdME5rGh6jSklOQZDzF1wgb5E3MLtgZ", "ZAtMYOp2u1lL6JeMNrwaP", "R18DWjYCOUcwxBcB68CkhMZleZUfd", "BgSMbGv4hkjr6jVDXXRQz", "8IjXA2dWofepF8Qtj8uDFWU0DRTFdV8D", "LaDUpssn4K5d6zhWjZjBpYiMi3dPH9K8", "ss5K9h", "rXtGh46sDhfXdpwUsizJp86LtKfpJH2Z"};
        A0B();
    }

    public ED(int r2, EG r3, DownloadAction r4, int r5) {
        this.A02 = r2;
        this.A05 = r3;
        this.A04 = r4;
        this.A06 = 0;
        this.A03 = r5;
    }

    public /* synthetic */ ED(int r1, EG r2, DownloadAction r3, int r4, E5 r5) {
        this(r1, r2, r3, r4);
    }

    private final float A00() {
        if (this.A07 != null) goto L5;
        return -1.0f;
    L5:
        return this.A07.A6o();
    }

    private int A01() {
        switch(this.A06) {
            case 5: goto L8;
            case 6: goto L6;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        return 1;
    L8:
        return 0;
    L5:
        return this.A06;
    }

    private int A02(int r3) {
        return Math.min((r3 - 1) * 1000, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
    }

    public static /* synthetic */ int A03(ED r0) {
        return r0.A06;
    }

    public static /* synthetic */ int A04(ED r0) {
        return r0.A02;
    }

    private final long A05() {
        if (this.A07 != null) goto L5;
        return 0;
    L5:
        return this.A07.A6p();
    }

    public static /* synthetic */ DownloadAction A06(ED r0) {
        return r0.A04;
    }

    private void A08() {
        if (A0F(0, 5) == false) goto L7;
        EG.A00(this.A05).post(new EA(this));
        return;
    L7:
        if (A0F(1, 6) == false) goto L9;
        A09();
        return;
    }

    private void A09() {
        if (this.A07 == null) goto L5;
        this.A07.cancel();
    L5:
        this.A00.interrupt();
    }

    private void A0A() {
        if (A0F(0, 1) == false) goto L6;
        Thread r0 = new Thread(this);
        this.A00 = r0;
        r0.start();
        return;
    }

    public static /* synthetic */ void A0C(ED r0) {
        r0.A08();
    }

    public static /* synthetic */ void A0D(ED r0) {
        r0.A0A();
    }

    private boolean A0E() {
        if (this.A06 != 0) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean A0F(int r2, int r3) {
        return A0G(r2, r3, null);
    }

    private boolean A0G(int r5, int r6, Throwable r7) {
        boolean r3 = false;
        if (this.A06 == r5) goto L5;
        return false;
    L5:
        this.A06 = r6;
        this.A01 = r7;
        if (this.A06 == A01()) goto L8;
        r3 = true;
    L8:
        if (r3 == true) goto L10;
        EG.A0I(this.A05, this);
    L10:
        return true;
    }

    public static /* synthetic */ boolean A0H(ED r0) {
        return r0.A0E();
    }

    public static /* synthetic */ boolean A0I(ED r0, int r1, int r2) {
        return r0.A0F(r1, r2);
    }

    public static /* synthetic */ boolean A0J(ED r0, int r1, int r2, Throwable r3) {
        return r0.A0G(r1, r2, r3);
    }

    public final EF A0K() {
        int r3 = A01();
        return new EF(this.A02, this.A04, r3, A00(), A05(), this.A01, null);
    }

    public final boolean A0L() {
        if (this.A06 != 5) goto L5;
        return true;
    L5:
        if (this.A06 != 1) goto L7;
        return true;
    L7:
        if (this.A06 != 7) goto L9;
        return true;
    L9:
        if (this.A06 == 6) goto L14;
        return false;
    L14:
        return true;
    }

    public final boolean A0M() {
        if (this.A06 != 4) goto L5;
    L8:
        return true;
    L5:
        if (this.A06 == 2) goto L8;
        if (this.A06 == 3) goto L8;
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L33;
        return;
    L33:
        EG.A0K(A07(59, 15, 50), this);     // Catch: Throwable -> L27
        Throwable finalError = null;
        this.A07 = this.A04.A07(EG.A04(this.A05));     // Catch: Throwable -> L24
        if (this.A04.A03 == false) goto L10;
        this.A07.remove();     // Catch: Throwable -> L24
    L25:
        EG.A00(this.A05).post(new EB(this, finalError));     // Catch: Throwable -> L27
        return;
    L10:
        int r6 = 0;
        long r9 = -1;
    L12:
        if (Thread.interrupted() == true) goto L25;
        this.A07.A5D();     // Catch: IOException -> L14 Throwable -> L24
    L14:
        e = move-exception;
        long r4 = this.A07.A6p();     // Catch: Throwable -> L24
        if (r4 == r9) goto L19;
        EG.A0K(A07(22, 37, 27) + r4, this);     // Catch: Throwable -> L24
        r9 = r4;
        r6 = 0;
    L19:
        if (this.A06 != 1) goto L23;
        r6 = r6 + 1;     // Catch: Throwable -> L24
        if (r6 > this.A03) goto L23;
        EG.A0K(A07(0, 22, 33) + r6, this);     // Catch: Throwable -> L24
        Thread.sleep(A02(r6));     // Catch: Throwable -> L24
    L23:
        throw e;     // Catch: Throwable -> L24
    L24:
        finalError = th;
    L27:
        th = move-exception;
        KL.A00(th, this);
    }

    public final String toString() {
        return super.toString();
    }
}
