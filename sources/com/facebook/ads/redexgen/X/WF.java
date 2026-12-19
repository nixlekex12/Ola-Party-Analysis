package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WF implements InterfaceC3300Fo {
    public static String[] A02;
    public final long[] A00;
    public final C3299Fn[] A01;

    static {
        A02 = new String[]{"rC2J7AwmmaBlZB1ox11LDA9ZAB6fxVsC", "FZKyzMmy9TivpD2nKj9z4jyUnxaUeLwM", "SgCjuagBwk99AmsF9yO8OoMMvubs4clZ", "SMyqq5yIGtEsHah", "ZWugu9oJugVg9n7ZMlc8zaFASnxpD2Hj", "S8p9iTCEp8NZOaZR39SQR", "XhPs2dbFqyZTAL6Xfbqo6", "a7gb9qnnbjI1KAE"};
    }

    public WF(C3299Fn[] r1, long[] r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final List<C3299Fn> A6Z(long r6) {
        int r4 = IF.A0B(this.A00, r6, true, false);
        if (r4 == (-1)) goto L11;
        C3299Fn[] r3 = this.A01;
        if (A02[0].charAt(18) != '1') goto L7;
        A02[1] = "utRrKVvY3UrlqyIa0tu41Z4MJfpwxdGA";
        C3299Fn r0 = r3[r4];
        if (r0 == null) goto L11;
        return Collections.singletonList(r0);
    L7:
        throw new RuntimeException();
    L11:
        return Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final long A70(int r3) {
        boolean r1 = true;
        if (r3 < 0) goto L10;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        if (r3 >= this.A00.length) goto L9;
    L7:
        AbstractC3336Ha.A03(r1);
        return this.A00[r3];
    L9:
        r1 = false;
        goto L7
    L10:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A71() {
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A7T(long r3) {
        int r1 = IF.A0A(this.A00, r3, false, false);
        int index = this.A00.length;
        if (r1 >= index) goto L5;
        return r1;
    L5:
        return -1;
    }
}
