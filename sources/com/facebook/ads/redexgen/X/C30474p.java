package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4p, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C30474p extends ViewGroup.MarginLayoutParams {
    public AnonymousClass56 A00;
    public boolean A01;
    public boolean A02;
    public final Rect A03;

    public C30474p(int r2, int r3) {
        super(r2, r3);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C30474p(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C30474p(ViewGroup.LayoutParams r2) {
        super(r2);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C30474p(ViewGroup.MarginLayoutParams r2) {
        super(r2);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C30474p(C30474p r2) {
        super(r2);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public final int A00() {
        return this.A00.A0I();
    }

    public final boolean A01() {
        return this.A00.A0d();
    }

    public final boolean A02() {
        return this.A00.A0a();
    }

    public final boolean A03() {
        return this.A00.A0Z();
    }
}
