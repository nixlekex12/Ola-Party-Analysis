package com.facebook.ads.redexgen.X;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3708Vq {
    public H7<? extends H8> A00;
    public IOException A01;
    public final ExecutorService A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final <T extends H8> long A04(T r11, H6<T> r12, int r13) {
        Looper r4 = Looper.myLooper();
        if (r4 == null) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A01 = null;
        long r8 = SystemClock.elapsedRealtime();
        new H7(this, r4, r11, r12, r13, r8).A06(0);
        return r8;
    L7:
        r0 = false;
        goto L5
    }

    public C3708Vq(String r2) {
        this.A02 = IF.A0T(r2);
    }

    public static /* synthetic */ H7 A00(C3708Vq r0) {
        return r0.A00;
    }

    public static /* synthetic */ H7 A01(C3708Vq r0, H7 r1) {
        r0.A00 = r1;
        return r1;
    }

    public static /* synthetic */ IOException A02(C3708Vq r0, IOException r1) {
        r0.A01 = r1;
        return r1;
    }

    public static /* synthetic */ ExecutorService A03(C3708Vq r0) {
        return r0.A02;
    }

    public final void A05() {
        this.A00.A07(false);
    }

    public final void A06(int r3) throws IOException {
        IOException r0 = this.A01;
        if (r0 != null) goto L11;
        H7<? extends H8> r1 = this.A00;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r3 != Integer.MIN_VALUE) goto L9;
        r3 = r1.A03;
    L9:
        r1.A05(r3);
        return;
    L11:
        throw r0;
    }

    public final void A07(H9 r3) {
        H7<? extends H8> r1 = this.A00;
        if (r1 == null) goto L5;
        r1.A07(true);
    L5:
        if (r3 == null) goto L7;
        this.A02.execute(new HA(r3));
    L7:
        this.A02.shutdown();
    }

    public final boolean A08() {
        if (this.A00 == null) goto L6;
        return true;
    L6:
        return false;
    }
}
