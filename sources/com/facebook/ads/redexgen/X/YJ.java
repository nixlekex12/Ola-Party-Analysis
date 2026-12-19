package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class YJ implements InterfaceC31328i {
    public final /* synthetic */ String[] A00;

    public YJ(String[] r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31328i
    public final boolean A2a(String r6) {
        String[] r4 = this.A00;
        int r3 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L8;
        if (r4[r1].equals(r6) == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }
}
