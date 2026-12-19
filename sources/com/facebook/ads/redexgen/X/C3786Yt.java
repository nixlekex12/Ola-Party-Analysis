package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3786Yt extends KT {
    public static byte[] A02;
    public final /* synthetic */ C3785Ys A00;
    public final /* synthetic */ AtomicBoolean A01;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 31);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{117, 87, 85, 94, 83, 22, 80, 87, 95, 90, 24, 77, 111, 109, 102, 107, 46, 125, 123, 109, 109, 107, 125, 125, 32};
    }

    public C3786Yt(C3785Ys r1, AtomicBoolean r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        if (this.A00.A00 != null) goto L5;
        return;
    L5:
        if (this.A01.get() == false) goto L8;
        C30856c.A0G(this.A00.A02, J9.A0H);
        C30886f.A02(C30856c.A07(this.A00.A02), this.A00.A01, C30886f.A00, A00(11, 14, 17), C30856c.A00(this.A00.A02));
        this.A00.A02.A0T();
        this.A00.A00.ABB();
        return;
    L8:
        C30856c.A0G(this.A00.A02, J9.A0G);
        C30886f.A02(C30856c.A07(this.A00.A02), this.A00.A01, C30886f.A04, A00(0, 11, 41), C30856c.A00(this.A00.A02));
        this.A00.A02.A0U();
        this.A00.A00.AB2();
    }
}
