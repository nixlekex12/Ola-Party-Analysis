package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZZ extends AbstractC30514t {
    public static String[] A02;
    public boolean A00;
    public final /* synthetic */ ZY A01;

    static {
        A02 = new String[]{"mAEXsU", "ynqBxBOImfiaim2rOjt4gNln3IJjMmAs", "wywpOwDcOClPwSqhh8hqnS4LzA6xmBGs", "SzqLf2", "g6", "3b", "2rYsw0AU9P5CKqqKD8yWz2y811Q4TNqs", "g7NtZwf9Cfcv4ky8xJWe0WMsxKKUH5F1"};
    }

    public ZZ(ZY r2) {
        this.A01 = r2;
        this.A00 = false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30514t
    public final void A0L(C3263Eb r2, int r3) {
        super.A0L(r2, r3);
        if (r3 == 0) goto L5;
        return;
    L5:
        if (this.A00 == false) goto L9;
        this.A00 = false;
        this.A01.A0F();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30514t
    public final void A0M(C3263Eb r5, int r6, int r7) {
        if (r6 != 0) goto L4;
        if (r7 != 0) goto L4;
        return;
    L4:
        String[] r2 = A02;
        String r1 = r2[5];
        String r0 = r2[3];
        if (r1.length() == r0.length()) goto L9;
        A02[1] = "WMOmT1QQvzwg3wEMb9eL1K1wBJkCMN2D";
        this.A00 = true;
        return;
    L9:
        throw new RuntimeException();
    }
}
