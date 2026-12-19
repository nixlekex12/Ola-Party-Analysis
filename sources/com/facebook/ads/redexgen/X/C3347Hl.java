package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3347Hl implements InterfaceC3604Rp {
    public static boolean A03;
    public static byte[] A04;
    public static final InterfaceC3602Rn A05 = null;
    public static final String A06 = null;
    public long A00;
    public final InterfaceC3603Ro A01;
    public final InterfaceC3609Ru A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 53);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A04 = new byte[]{127, -88, -85, -100, -94, -89, -96, 89, -89, -98, -79, -83, 89, -84, -78, -89, -100, 89, -102, -83, 89, -77, -57, -40, -47, -122, -57, -39, -122, -44, -43, -122, -39, -33, -44, -55, -50, -40, -43, -44, -49, -32, -57, -38, -49, -43, -44, -122, -39, -55, -50, -53, -54, -37, -46, -53, -54, -108, -122, -78, -57, -39, -38, -122, -39, -33, -44, -55, -122, -57, -38, -122, -117, -54, -108, -122, -76, -53, -34, -38, -122, -39, -33, -44, -55, -122, -57, -38, -122, -117, -54, -108, -51, -26, -33, -33, -22, -102, -32, -23, -20, -102, -97, -34, -102, -25, -29, -26, -26, -29, -19, -88, -14, -15, -43, -8, -15, -55, -20, -15, -20, -10, -21, -24, -25};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC3604Rp
    public final synchronized void A5k(int r8) {
        monitor-enter(this);
        long r2 = ((long) r8) * 1000000;
    L15:
        th = move-exception;
        throw th;
    L5:
        if (A03 == false) goto L7;
        int r0 = 1;
    L8:
        long r3 = r2 * ((long) r0);     // Catch: Throwable -> L15
        long r5 = this.A02.A4z() + r3;     // Catch: Throwable -> L15
        long r4 = this.A00;     // Catch: Throwable -> L15
        if (r4 != 0) goto L11;
    L12:
        this.A00 = r5;     // Catch: Throwable -> L15
        notifyAll();     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L11:
        if (r4 <= r5) goto L13;
    L7:
        r0 = 1000;
        goto L8
    }

    static {
        A02();
        A06 = C3347Hl.class.getSimpleName();
        A05 = new C3350Ho();
        A03 = false;
    }

    public C3347Hl(InterfaceC3603Ro r3, InterfaceC3609Ru r4) {
        this.A01 = r3;
        this.A02 = r4;
        this.A00 = 0;
        Thread scheduler = new Thread(new RunnableC3605Rq(this));
        scheduler.start();
    }

    private void A01() {
    L2:
        monitor-enter(this);
        if (this.A00 != 0) goto L8;
        wait();     // Catch: InterruptedException -> L35 Throwable -> L31
    L6:
        monitor-exit(this);     // Catch: Throwable -> L31
        goto L2
    L8:
        long r1 = this.A02.A4z();     // Catch: Throwable -> L31
        long r8 = this.A00;     // Catch: Throwable -> L31
        if (r1 >= r8) goto L16;
        int millisToSleep = (int) ((r8 - r1) / 1000000);     // Catch: Throwable -> L31
        if (millisToSleep < 1) goto L16;
        String.format(Locale.US, A00(92, 20, 69), new Object[]{Integer.valueOf(millisToSleep)});     // Catch: Throwable -> L31
        long current = millisToSleep;
        this.A02.AGQ(this, current);     // Catch: InterruptedException -> L34 Throwable -> L31
    L14:
        monitor-exit(this);     // Catch: Throwable -> L31
    L16:
        this.A00 = 0;     // Catch: Throwable -> L31
        monitor-exit(this);     // Catch: Throwable -> L31
        this.A01.AFP();
        long r9 = this.A02.A4z();
        if (0 != 0) goto L21;
        monitor-enter(this);
        if (this.A00 >= r9) goto L26;
        String.format(Locale.US, A00(21, 71, 49), new Object[]{Long.valueOf(r9), Long.valueOf(this.A00)});     // Catch: Throwable -> L28
        this.A00 = 0;     // Catch: Throwable -> L28
    L26:
        monitor-exit(this);     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;
    L21:
        throw new NullPointerException(A00(112, 13, 78));
    L31:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void A03(C3347Hl r0) {
        r0.A01();
        throw null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3604Rp
    public final synchronized void A5l() {
        monitor-enter(this);
        this.A00 = this.A02.A4z();     // Catch: Throwable -> L6
        String r0 = A00(0, 21, 4) + this.A00;     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
