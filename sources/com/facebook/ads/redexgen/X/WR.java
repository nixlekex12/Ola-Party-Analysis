package com.facebook.ads.redexgen.X;

import android.net.Uri;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WR {
    public int A00;
    public int A01;
    public InterfaceC3221Bv A02;
    public Object A03;
    public String A04;
    public boolean A05;
    public final InterfaceC3330Gt A06;

    public WR(InterfaceC3330Gt r2) {
        this.A06 = r2;
        this.A01 = -1;
        this.A00 = 1048576;
    }

    public final WR A00(String r2) {
        AbstractC3336Ha.A04(!this.A05);
        this.A04 = r2;
        return this;
    }

    public final CB A01(Uri r10) {
        this.A05 = true;
        if (this.A02 != null) goto L6;
        this.A02 = new C3753Xm();
    L6:
        return new CB(r10, this.A06, this.A02, this.A01, this.A04, this.A00, this.A03, null);
    }
}
