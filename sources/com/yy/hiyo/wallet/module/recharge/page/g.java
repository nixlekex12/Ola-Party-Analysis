package com.yy.hiyo.wallet.module.recharge.page;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    @NotNull
    public static final g a = null;

    @Nullable
    private static ObjectAnimator b;

    public static final class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            ObjectAnimator r4 = g.a();
            if (r4 == null) goto L6;
            r4.setStartDelay(2000);
        L6:
            ObjectAnimator r5 = g.a();
            if (r5 == null) goto L10;
            r5.start();
            return;
        }
    }

    static {
        a = new g();
    }

    private g() {
    }

    public static final /* synthetic */ ObjectAnimator a() {
        return b;
    }

    private final ObjectAnimator c(View r5) {
        ObjectAnimator r6 = com.yy.base.ani.g.d(r5, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 1.2f, 0.8f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 1.2f, 0.8f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r6, "ofPropertyValuesHolder(v…scaleComboX, scaleComboY)");
        return r6;
    }

    public final void b() {
        ObjectAnimator r0 = b;
        if (r0 == null) goto L21;
        if (r0 == null) goto L6;
        r0.removeAllListeners();
    L6:
        ObjectAnimator r1 = b;
        if (r1 == null) goto L9;
        Object r2 = r1.getTarget();
    L11:
        if ((r2 instanceof View) == false) goto L13;
        View r3 = (View) r2;
    L14:
        if (r3 == null) goto L16;
        r3.clearAnimation();
    L16:
        ObjectAnimator r4 = b;
        if (r4 == null) goto L19;
        r4.end();
    L19:
        b = null;
        return;
    L13:
        r3 = null;
        goto L14
    L9:
        r2 = null;
        goto L11
    }

    public final void d(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        b();
        ObjectAnimator r4 = c(r3);
        b = r4;
        if (r4 == null) goto L5;
        r4.addListener(new a());
    L5:
        ObjectAnimator r5 = b;
        if (r5 == null) goto L9;
        r5.setDuration(800);
    L9:
        ObjectAnimator r6 = b;
        if (r6 == null) goto L13;
        r6.start();
        return;
    }
}
