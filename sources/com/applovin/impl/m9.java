package com.applovin.impl;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
abstract class m9 {
    final com.applovin.impl.sdk.k a;
    final Activity b;
    final com.applovin.impl.sdk.ad.b c;
    final ViewGroup d;
    final FrameLayout.LayoutParams e;

    m9(com.applovin.impl.sdk.ad.b r4, Activity r5, com.applovin.impl.sdk.k r6) {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1, 17);
        this.e = r0;
        this.c = r4;
        this.a = r6;
        this.b = r5;
        FrameLayout r7 = new FrameLayout(r5);
        this.d = r7;
        r7.setBackgroundColor(-16777216);
        r7.setLayoutParams(r0);
    }

    public void a(View r2) {
        this.d.removeView(r2);
    }

    public void a(com.applovin.impl.adview.g r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getParent() == null) goto L6;
        return;
    L6:
        if (this.c.y0() == false) goto L8;
        int r0 = 3;
    L9:
        com.applovin.impl.sdk.ad.b.d r1 = this.c.l();
        a(r1, r0 | 48, r3);
        return;
    L8:
        r0 = 5;
        goto L9
    }

    void a(com.applovin.impl.sdk.ad.b.d r4, int r5, com.applovin.impl.adview.g r6) {
        r6.a(r4.a, r4.e, r4.d, r5);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(r6.getLayoutParams());
        int r1 = r4.c;
        r0.setMargins(r1, r4.b, r1, 0);
        r0.gravity = r5;
        this.d.addView(r6, r0);
    }
}
