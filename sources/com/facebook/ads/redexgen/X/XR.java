package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XR implements CL {
    public final int A00;
    public final int A01;
    public final C3361Hz A02;

    public XR(XS r3) {
        C3361Hz r1 = r3.A00;
        this.A02 = r1;
        r1.A0Y(12);
        this.A00 = r1.A0H();
        this.A01 = r1.A0H();
    }

    @Override // com.facebook.ads.redexgen.X.CL
    public final int A7o() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.CL
    public final boolean A93() {
        if (this.A00 == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.CL
    public final int AEN() {
        int r0 = this.A00;
        if (r0 == 0) goto L5;
        return r0;
    L5:
        return this.A02.A0H();
    }
}
