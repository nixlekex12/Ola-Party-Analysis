package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ve, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3696Ve implements InterfaceC3352Hq {
    public long A00;
    public long A01;
    public C31719x A02;
    public boolean A03;
    public final InterfaceC3339Hd A04;

    public C3696Ve(InterfaceC3339Hd r2) {
        this.A04 = r2;
        this.A02 = C31719x.A04;
    }

    public final void A00() {
        if (this.A03 == true) goto L6;
        this.A00 = this.A04.A5T();
        this.A03 = true;
        return;
    }

    public final void A01() {
        if (this.A03 == false) goto L6;
        A02(A7k());
        this.A03 = false;
        return;
    }

    public final void A02(long r3) {
        this.A01 = r3;
        if (this.A03 == false) goto L6;
        this.A00 = this.A04.A5T();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3352Hq
    public final C31719x A7h() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3352Hq
    public final long A7k() {
        long elapsedSinceBaseMs = this.A01;
        if (this.A03 == false) goto L9;
        long r4 = this.A04.A5T();
        long positionUs = this.A00;
        long r5 = r4 - positionUs;
        if (this.A02.A01 != 1.0f) goto L8;
        long positionUs2 = C9W.A00(r5);
        return elapsedSinceBaseMs + positionUs2;
    L8:
        long positionUs3 = this.A02.A00(r5);
        return elapsedSinceBaseMs + positionUs3;
    L9:
        return elapsedSinceBaseMs;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3352Hq
    public final C31719x AGA(C31719x r3) {
        if (this.A03 == false) goto L5;
        A02(A7k());
    L5:
        this.A02 = r3;
        return r3;
    }
}
