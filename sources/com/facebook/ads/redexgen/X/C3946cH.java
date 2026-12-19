package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3946cH {
    public static C3946cH A02;
    public final C3958cT A00;
    public final C3956cR A01;

    static {
        A02 = null;
    }

    public C3946cH(AbstractC3962cY r3, C3956cR r4, C3958cT r5) {
        this.A00 = r5;
        this.A01 = r4;
        r3.A02(new H2(r4, null));
    }

    public static C3946cH A00(AbstractC3962cY r7, InterfaceC3966cc r8, HB r9) {
        C3946cH localsTestInstance = A02;
        if (localsTestInstance == null) goto L5;
        return localsTestInstance;
    L5:
        C3958cT r5 = new C3958cT();
        return new C3946cH(r7, new C3956cR(r8, new HL(), r9, r5, new Handler(Looper.getMainLooper())), r5);
    }

    public final void A01(cX r2) {
        this.A01.A09(r2);
    }

    public final void A02(InterfaceC3960cV r2) {
        this.A01.A0A(r2);
    }

    public final void A03(InterfaceC3945cG r2) {
        this.A00.A01(r2);
    }

    public final void A04(InterfaceC3945cG r2, C3964ca r3) {
        this.A00.A02(r2, r3);
    }
}
