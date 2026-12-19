package com.tp.adx.sdk.ui.views;

import android.animation.ValueAnimator;
import com.tp.adx.open.TPInnerAdListener;

/* JADX INFO: loaded from: classes4.dex */
public class a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ CountDownAnimiView a;

    public a(CountDownAnimiView r1) {
        this.a = r1;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator r4) {
        float r5 = Float.valueOf(String.valueOf(r4.getAnimatedValue())).floatValue();
        CountDownAnimiView r0 = this.a;
        int r6 = (int) ((r5 / 100.0f) * 360.0f);
        r0.i = r6;
        CountDownAnimiView.a r2 = r0.j;
        if (r2 == null) goto L14;
        int r1 = r0.h;
        int r3 = r1 - ((int) ((r6 / 360.0f) * r1));
        d r7 = (d) r2;
        c r8 = r7.a;
        if (r3 == r8.n) goto L9;
        r8.n = r3;
        TPInnerAdListener r9 = r8.k;
        if (r9 == null) goto L9;
        r9.onCountDown(r3);
    L9:
        c r10 = r7.a;
        if ((r10.f - r10.i) < r3) goto L14;
        if (r10.j == true) goto L14;
        c.d(r10, true);
    L14:
        this.a.invalidate();
    }
}
