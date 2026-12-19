package com.applovin.impl.adview;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class g extends FrameLayout {
    private e a;
    private int b;

    public g(e.a r2, Activity r3) {
        super(r3);
        setBackgroundColor(0);
        e r4 = e.a(r2, r3);
        this.a = r4;
        addView(r4);
    }

    public void a(int r2, int r3, int r4, int r5) {
        this.b = r2;
        int r6 = (r3 + r2) + r4;
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 == null) goto L5;
        r0.height = r6;
        r0.width = r6;
    L6:
        FrameLayout.LayoutParams r7 = new FrameLayout.LayoutParams(r2, r2, r5);
        r7.setMargins(r4, r4, r4, 0);
        this.a.setLayoutParams(r7);
        this.a.a(r2);
        return;
    L5:
        setLayoutParams(new FrameLayout.LayoutParams(r6, r6));
        goto L6
    }

    public void a(e.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3 == this.a.getStyle()) goto L9;
        ViewGroup.LayoutParams r0 = this.a.getLayoutParams();
        removeView(this.a);
        e r4 = e.a(r3, getContext());
        this.a = r4;
        addView(r4);
        this.a.setLayoutParams(r0);
        this.a.a(this.b);
        return;
    }
}
