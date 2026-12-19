package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C6 {
    public final C4 A00;

    public abstract void A0B(C3361Hz r1, long r2) throws C31699v;

    public abstract boolean A0C(C3361Hz r1) throws C31699v;

    public C6(C4 r1) {
        this.A00 = r1;
    }

    public final void A00(C3361Hz r2, long r3) throws C31699v {
        if (A0C(r2) == false) goto L6;
        A0B(r2, r3);
        return;
    }
}
