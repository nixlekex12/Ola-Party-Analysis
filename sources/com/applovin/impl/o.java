package com.applovin.impl;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class o extends RelativeLayout {
    private final ProgressBar a;

    public o(Context r4, int r5, int r6) {
        super(r4);
        setClickable(false);
        ProgressBar r1 = new ProgressBar(r4, null, r6);
        this.a = r1;
        r1.setIndeterminate(true);
        r1.setClickable(false);
        if (r5 != (-2)) goto L5;
    L8:
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(r5, r5);
    L9:
        r7.addRule(13);
        r1.setLayoutParams(r7);
        addView(r1);
        return;
    L5:
        if (r5 == (-1)) goto L8;
        int r8 = AppLovinSdkUtils.dpToPx(r4, r5);
        r7 = new RelativeLayout.LayoutParams(r8, r8);
        goto L9
    }

    public void a() {
        setVisibility(0);
    }

    public void b() {
        setVisibility(8);
    }

    public void setColor(int r3) {
        this.a.getIndeterminateDrawable().setColorFilter(r3, PorterDuff.Mode.SRC_IN);
    }
}
