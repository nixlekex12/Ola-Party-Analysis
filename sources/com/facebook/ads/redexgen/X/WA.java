package com.facebook.ads.redexgen.X;

import android.text.Layout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WA extends C3299Fn {
    public final long A00;
    public final long A01;

    public WA(long r14, long r16, CharSequence r18) {
        this(r14, r16, r18, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public WA(long r11, long r13, CharSequence r15, Layout.Alignment r16, float r17, int r18, int r19, float r20, int r21, float r22) {
        super(r15, r16, r17, r18, r19, r20, r21, r22);
        this.A01 = r11;
        this.A00 = r13;
    }

    public WA(CharSequence r7) {
        this(0, 0, r7);
    }

    public final boolean A00() {
        if (this.A01 == Float.MIN_VALUE) goto L5;
    L8:
        return false;
    L5:
        if (this.A02 != Float.MIN_VALUE) goto L8;
        return true;
    }
}
