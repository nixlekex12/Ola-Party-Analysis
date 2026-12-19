package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31358l {
    public static C31358l A00;

    static {
        A00 = new C31358l();
    }

    public C31358l() {
    }

    public static C31358l A00() {
        return A00;
    }

    public final YI A01(C31087f r3, boolean r4) {
        return new YI(r3, r4, new C6S());
    }

    public final Map<String, String> A02(C31087f r3) {
        return A01(r3, false).A05();
    L5:
        th = move-exception;
        r3.A07().A3c(th);
        return C31278d.A01(r3);
    }
}
