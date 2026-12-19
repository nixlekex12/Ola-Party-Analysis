package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C30414j {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    public C30414j() {
    }

    private final C30414j A00(AnonymousClass56 r3, int r4) {
        View r1 = r3.A0H;
        this.A01 = r1.getLeft();
        this.A03 = r1.getTop();
        this.A02 = r1.getRight();
        this.A00 = r1.getBottom();
        return this;
    }

    public final C30414j A01(AnonymousClass56 r2) {
        return A00(r2, 0);
    }
}
