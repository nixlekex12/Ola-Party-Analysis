package com.facebook.ads.redexgen.X;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class HY implements RL {
    public final /* synthetic */ C31016x A00;
    public final /* synthetic */ CountDownLatch A01;
    public final /* synthetic */ AtomicReference A02;
    public final /* synthetic */ AtomicReference A03;

    public HY(C31016x r1, AtomicReference r2, AtomicReference r3, CountDownLatch r4) {
        this.A00 = r1;
        this.A03 = r2;
        this.A02 = r3;
        this.A01 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.RL
    public final void AB9(RJ r4) {
        C31016x.A07(r4.A69(), this.A03, this.A02);
        this.A01.countDown();
    }

    @Override // com.facebook.ads.redexgen.X.RL
    public final void ABS(Exception r2) {
        this.A02.set(r2);
        this.A01.countDown();
    }
}
