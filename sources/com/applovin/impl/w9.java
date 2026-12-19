package com.applovin.impl;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class w9 extends m9 {
    public w9(com.applovin.impl.sdk.ad.b r1, Activity r2, com.applovin.impl.sdk.k r3) {
        super(r1, r2, r3);
    }

    public void a(ImageView r4, com.applovin.impl.adview.g r5, com.applovin.impl.adview.g r6, o r7, com.applovin.impl.adview.k r8, AppLovinAdView r9, ViewGroup r10) {
        this.d.addView(r9);
        int r11 = 3;
        if (r5 != null) goto L5;
    L9:
        if (r6 != null) goto L11;
    L15:
        if (r4 == null) goto L17;
        int r12 = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.a.a(oj.z2)).intValue());
        FrameLayout.LayoutParams r13 = new FrameLayout.LayoutParams(r12, r12, ((Integer) this.a.a(oj.B2)).intValue());
        int r14 = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.a.a(oj.A2)).intValue());
        r13.setMargins(r14, r14, r14, r14);
        this.d.addView(r4, r13);
    L17:
        if (r7 == null) goto L19;
        this.d.addView(r7, this.e);
    L19:
        if (r8 == null) goto L21;
        this.d.addView(r8, new ViewGroup.LayoutParams(-1, -1));
    L21:
        if (r10 == null) goto L23;
        r10.addView(this.d);
        return;
    L23:
        this.b.setContentView(this.d);
        return;
    L11:
        if (this.c.y0() == true) goto L14;
        r11 = 5;
    L14:
        int r15 = r11 | 48;
        a(this.c.l(), r15, r6);
        goto L15
    L5:
        if (this.c.E0() == false) goto L7;
        int r1 = 3;
    L8:
        com.applovin.impl.sdk.ad.b.d r2 = this.c.l();
        a(r2, r1 | 48, r5);
        goto L9
    L7:
        r1 = 5;
        goto L8
    }

    @Override // com.applovin.impl.m9
    public /* bridge */ /* synthetic */ void a(com.applovin.impl.adview.g r1) {
        super.a(r1);
    }
}
