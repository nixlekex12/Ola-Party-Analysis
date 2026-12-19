package com.facebook.ads.redexgen.X;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RF {
    public float A00;
    public C0Q A01;
    public Map<String, String> A02;

    public RF(C0Q r2) {
        this(r2, 0.0f);
    }

    public RF(C0Q r2, float r3) {
        this(r2, r3, null);
    }

    public RF(C0Q r2, float r3, Map<String, String> windowParams) {
        this.A01 = r2;
        this.A00 = r3;
        if (windowParams == null) goto L6;
        this.A02 = windowParams;
        return;
    L6:
        this.A02 = new HashMap();
    }

    public final float A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01.A02();
    }

    public final C0Q A02() {
        return this.A01;
    }

    public final Map<String, String> A03() {
        return this.A02;
    }

    public final boolean A04() {
        if (this.A01 != C0Q.A0J) goto L6;
        return true;
    L6:
        return false;
    }
}
