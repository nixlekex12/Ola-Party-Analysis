package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class LL extends KT {
    public static String[] A02;
    public final /* synthetic */ int A00;
    public final /* synthetic */ QW A01;

    static {
        A02 = new String[]{"NpaKE5UdtAyMHqvaLPx4AGtZ31wY3C1j", "hZ", "QvlAFGERqyhtEWGueXr2oEhguGRVkueU", "1PB7Q2A0OVus1FFgj1K4N07XZBnviAmq", "QCLV5siYIKSB8enqXDrdMSWnSISBhPag", "u71qdrqstjoPYAgdzxDuhzTAB45rQyDC", "tsgBYsPi1Izoi1wW5rl36QAscdyZX4HE", "imzaDMEG6ltP9AayN9N6Pvq8SnbIyMdS"};
    }

    public LL(QW r1, int r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        if (AnonymousClass86.A00(this.A01.A00.A00) == null) goto L12;
        int r3 = this.A00;
        if (A02[1].length() == 23) goto L11;
        A02[5] = "iSSYmESuchF7uAVhXaEYpov3466pRlYS";
        if (r3 > 0) goto L13;
        AnonymousClass86.A01(this.A01.A00.A00).A0e(false, 9);
        return;
    L13:
        return;
    L11:
        throw new RuntimeException();
    }
}
