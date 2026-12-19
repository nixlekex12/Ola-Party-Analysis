package com.applovin.impl;

import android.app.Activity;
import android.view.ViewGroup;
import com.applovin.adview.AppLovinAdView;

/* JADX INFO: loaded from: classes.dex */
public class p9 extends m9 {
    public p9(com.applovin.impl.sdk.ad.b r1, Activity r2, com.applovin.impl.sdk.k r3) {
        super(r1, r2, r3);
    }

    @Override // com.applovin.impl.m9
    public /* bridge */ /* synthetic */ void a(com.applovin.impl.adview.g r1) {
        super.a(r1);
    }

    public void a(com.applovin.impl.adview.g r2, com.applovin.impl.adview.k r3, AppLovinAdView r4, ViewGroup r5) {
        this.d.addView(r4);
        if (r2 != null) goto L5;
    L9:
        if (r3 == null) goto L11;
        this.d.addView(r3, this.e);
    L11:
        if (r5 == null) goto L13;
        r5.addView(this.d);
        return;
    L13:
        this.b.setContentView(this.d);
        return;
    L5:
        if (this.c.y0() == false) goto L7;
        int r6 = 3;
    L8:
        com.applovin.impl.sdk.ad.b.d r0 = this.c.l();
        a(r0, r6 | 48, r2);
        goto L9
    L7:
        r6 = 5;
        goto L8
    }
}
