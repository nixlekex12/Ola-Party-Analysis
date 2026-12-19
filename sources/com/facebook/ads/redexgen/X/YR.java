package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class YR implements InterfaceC31107i {
    public final C31087f A00;

    public YR(C31087f r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31107i
    public final Map<String, String> A4n() {
        return C31278d.A01(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31107i
    public final Map<String, String> A61() {
        return C8J.A02();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31107i
    public final String A7F() {
        return C8J.A00();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31107i
    public final String A7H() {
        return C6E.A00().A03();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31107i
    public final boolean A94() {
        return C3422Kp.A00().A03();
    }
}
