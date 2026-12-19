package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Y0 implements InterfaceC3197Ax {
    public final C3761Xu A00;
    public final C3760Xt A01;
    public final InterfaceC3175Ab[] A02;

    public Y0(InterfaceC3175Ab... r5) {
        InterfaceC3175Ab[] r3 = (InterfaceC3175Ab[]) Arrays.copyOf(r5, r5.length + 2);
        this.A02 = r3;
        C3761Xu r2 = new C3761Xu();
        this.A00 = r2;
        C3760Xt r1 = new C3760Xt();
        this.A01 = r1;
        r3[r5.length] = r2;
        r3[r5.length + 1] = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3197Ax
    public final C31719x A3b(C31719x r5) {
        this.A00.A0B(r5.A02);
        return new C31719x(this.A01.A01(r5.A01), this.A01.A00(r5.A00), r5.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3197Ax
    public final InterfaceC3175Ab[] A64() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3197Ax
    public final long A7O(long r3) {
        return this.A01.A02(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3197Ax
    public final long A80() {
        return this.A00.A0A();
    }
}
