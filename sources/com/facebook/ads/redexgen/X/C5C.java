package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C5C {
    public static InterfaceC30062z<C5C> A03;
    public int A00;
    public C30414j A01;
    public C30414j A02;

    static {
        A03 = new C3820a4(20);
    }

    public C5C() {
    }

    public static C5C A00() {
        C5C record = A03.A2b();
        if (record == null) goto L5;
        return record;
    L5:
        return new C5C();
    }

    public static void A01() {
    L3:
        if (A03.A2b() != null) goto L3;
    }

    public static void A02(C5C r1) {
        r1.A00 = 0;
        r1.A02 = null;
        r1.A01 = null;
        A03.AEY(r1);
    }
}
