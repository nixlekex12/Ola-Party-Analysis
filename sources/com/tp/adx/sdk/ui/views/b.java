package com.tp.adx.sdk.ui.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes4.dex */
public class b extends AnimatorListenerAdapter {
    public final /* synthetic */ CountDownAnimiView a;

    public b(CountDownAnimiView r1) {
        this.a = r1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator r2) {
        super.onAnimationEnd(r2);
        CountDownAnimiView.a r3 = this.a.j;
        if (r3 == null) goto L5;
        ((d) r3).a.a();
    L5:
        this.a.setClickable(true);
    }
}
