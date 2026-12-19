package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class JZ {
    public long A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final JX A0B;
    public final String A0C;
    public final List<JY> A0D;
    public final boolean A0E;
    public final boolean A0F;

    public JZ(C31087f r8, JX r9) {
        this.A0C = JZ.class.getSimpleName();
        this.A07 = 101;
        this.A0A = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
        this.A08 = 103;
        this.A03 = LocationRequest.PRIORITY_LOW_POWER;
        this.A09 = LocationRequest.PRIORITY_NO_POWER;
        this.A02 = 106;
        this.A04 = 107;
        this.A05 = 108;
        this.A06 = 109;
        this.A01 = 110;
        boolean r6 = false;
        this.A0E = false;
        this.A00 = -1;
        this.A0D = new LinkedList();
        int nativeViewabilityHistorySamplingRate = Ij.A0D(r8);
        if (nativeViewabilityHistorySamplingRate >= 1) goto L8;
        this.A0F = false;
    L5:
        this.A0B = r9;
        return;
    L8:
        if (r8.A08().A00() >= (1.0d / ((double) nativeViewabilityHistorySamplingRate))) goto L10;
        r6 = true;
    L10:
        this.A0F = r6;
        goto L5
    }

    private int A00() {
        return this.A0B.A6c();
    }

    private int A01() {
        if (this.A00 > 0) goto L5;
        return -1;
    L5:
        return (int) (System.currentTimeMillis() - this.A00);
    }

    public static /* synthetic */ List A02(JZ r0) {
        return r0.A0D;
    }

    private void A03(JY r3) {
        List<JY> r1 = this.A0D;
        monitor-enter(r1);
        this.A0D.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r1);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void A04() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new JY(A01(), 110, A00(), null));
    }

    public final void A05() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new JY(A01(), 106, A00(), null));
    }

    public final void A06() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new JY(A01(), LocationRequest.PRIORITY_LOW_POWER, A00(), null));
    }

    public final void A07() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new JY(A01(), 109, -1, null));
    }

    public final void A08() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new JY(A01(), 108, A00(), null));
    }

    public final void A09() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        this.A00 = System.currentTimeMillis();
        A03(new JY(0, 101, -1, null));
    }

    public final void A0A() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new JY(A01(), LocationRequest.PRIORITY_NO_POWER, A00(), null));
    }

    public final void A0B() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new JY(A01(), LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, A00(), null));
    }

    public final void A0C(C31087f r6, String r7) {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new JY(A01(), 103, A00(), null));
        ExecutorC3452Lt.A06.execute(new JW(this, r7, r6));
    }
}
