package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3a, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C30073a extends ViewGroup.LayoutParams {
    public float A00;
    public int A01;
    public int A02;
    public boolean A03;
    public int A04;
    public boolean A05;

    public C30073a() {
        super(-1, -1);
        this.A00 = 0.0f;
    }

    public C30073a(Context r4, AttributeSet r5) {
        super(r4, r5);
        this.A00 = 0.0f;
        TypedArray r2 = r4.obtainStyledAttributes(r5, C30143h.A0u);
        this.A04 = r2.getInteger(0, 48);
        r2.recycle();
    }
}
