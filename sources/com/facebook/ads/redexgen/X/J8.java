package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class J8 implements InterfaceC3609Ru {
    public J8() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3609Ru
    public final long A4z() {
        return System.nanoTime();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3609Ru
    public final void AGQ(Object r1, long r2) throws InterruptedException {
        r1.wait(r2);
    }
}
