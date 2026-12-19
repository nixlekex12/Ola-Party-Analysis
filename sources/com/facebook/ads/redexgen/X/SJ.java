package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SJ implements InterfaceC3592Rd {
    public static String[] A01;
    public final /* synthetic */ Q7 A00;

    static {
        A01 = new String[]{"uB1RC", "E7rLPB8klTW5J9FjuULp7NzB4AWE19Zm", "BGfRoGqubHgomR1aknLAm7BQoVqY9Rjo", "2aqRDajB7mkFiu8JUeuEjEkcXKsGj4gd", "YPIu8FWl8tmTV", "O2dNNTCX3dr0fdBVB7HhwqWACslxe6aK", "WKmspm9NaQlidgYEldSczPSkp8W1cJlS", "CDbKVWoo3Luj5aOlcVCk0HC1kDrFWNgV"};
    }

    public SJ(Q7 r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3592Rd
    public final void AEA() {
        if (Q7.A00(this.A00) == null) goto L10;
        Q7 r3 = this.A00;
        if (A01[3].charAt(8) == 'm') goto L9;
        A01[3] = "G62o5XZ8JRlbj2NUyH9KkdSeUCUXeXTA";
        Q7.A00(r3).A43(Q7.A01(this.A00).A7w());
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3592Rd
    public final void AEC(C3594Rf r6) {
        if (Q7.A00(this.A00) != null) goto L5;
        return;
    L5:
        if (r6 != null) goto L7;
    L12:
        Q7.A00(this.A00).A43(Q7.A01(this.A00).A7w());
        return;
    L7:
        if (r6.A00() == false) goto L12;
        MC r4 = Q7.A00(this.A00);
        Q7 r3 = this.A00;
        if (A01[5].length() == 14) goto L14;
        A01[1] = "MYgqySdSEunU6EGhIZ8lv2VKjJmAUpiH";
        r4.A43(Q7.A01(r3).A7x());
        return;
    L14:
        throw new RuntimeException();
    }
}
