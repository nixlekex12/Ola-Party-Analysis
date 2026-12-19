package com.applovin.impl;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class vc extends FrameLayout implements View.OnClickListener {
    private a a;

    interface a {
        void a(vc r1);
    }

    public vc(xc r5, Context r6) {
        super(r6);
        setOnClickListener(this);
        com.applovin.impl.adview.i r0 = new com.applovin.impl.adview.i(r6);
        int r1 = AppLovinSdkUtils.dpToPx(r6, r5.e());
        r0.setLayoutParams(new FrameLayout.LayoutParams(r1, r1, 17));
        r0.a(r1);
        addView(r0);
        int r2 = AppLovinSdkUtils.dpToPx(r6, r5.e() + (r5.c() * 2));
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(r2, r2, 8388661);
        int r4 = AppLovinSdkUtils.dpToPx(r6, r5.f());
        int r7 = AppLovinSdkUtils.dpToPx(r6, r5.d());
        r3.setMargins(r7, r4, r7, 0);
        setLayoutParams(r3);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r1) {
        this.a.a(this);
    }

    public void setListener(a r1) {
        this.a = r1;
    }
}
