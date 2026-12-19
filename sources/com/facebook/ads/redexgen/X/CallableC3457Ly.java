package com.facebook.ads.redexgen.X;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ly, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class CallableC3457Ly implements Callable<Void> {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int[] A06;

    public CallableC3457Ly(int[] r1, int r2, int r3, int r4, int r5, int r6, int r7) {
        this.A06 = r1;
        this.A05 = r2;
        this.A01 = r3;
        this.A02 = r4;
        this.A04 = r5;
        this.A00 = r6;
        this.A03 = r7;
    }

    private final Void A00() throws Exception {
        C3667Ua.A01(this.A06, this.A05, this.A01, this.A02, this.A04, this.A00, this.A03);
        return null;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Void call() throws Exception {
        return A00();
    }
}
