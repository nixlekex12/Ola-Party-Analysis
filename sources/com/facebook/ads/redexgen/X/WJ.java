package com.facebook.ads.redexgen.X;

import android.text.Layout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WJ extends C3299Fn implements Comparable<WJ> {
    public final int A00;

    public WJ(CharSequence r1, Layout.Alignment r2, float r3, int r4, int r5, float r6, int r7, float r8, boolean r9, int r10, int r11) {
        super(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
        this.A00 = r11;
    }

    private final int A00(WJ r3) {
        int r1 = r3.A00;
        int r0 = this.A00;
        if (r1 >= r0) goto L6;
        return -1;
    L6:
        if (r1 <= r0) goto L9;
        return 1;
    L9:
        return 0;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(WJ r2) {
        return A00(r2);
    }
}
