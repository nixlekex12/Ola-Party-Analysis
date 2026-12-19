package com.yy.hiyo.wallet.prop.common.flash;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.SceneOptConfigItem;
import com.yy.base.utils.e0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    @SourceDebugExtension
    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ View a;

        a(View r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            View r4 = this.a;
            if (r4.getParent() != null) goto L5;
            return;
        L5:
            if ((r4.getParent() instanceof ViewGroup) == false) goto L16;
            ViewParent r0 = r4.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r0).removeView(r4);     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            com.yy.base.logger.m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L18;
            throw e;
        L18:
            return;
        }
    }

    public e() {
    }

    private final boolean i() {
        com.yy.appbase.degrade.a r0 = (com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class);
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.j5() == false) goto L16;
        SceneOptConfigItem r1 = r0.PA("gift_flash");
        if (r1 != null) goto L9;
    L11:
        boolean r2 = false;
    L12:
        if (r2 == false) goto L17;
        return true;
    L17:
        return false;
    L9:
        if (r1.isSimpleAnim != true) goto L11;
        r2 = true;
        goto L12
    L16:
        return false;
    }

    @NotNull
    public final AnimatorSet a(@NotNull View r11, int r12, @NotNull ValueAnimator.AnimatorUpdateListener r13) {
        Intrinsics.checkNotNullParameter(r11, "rootView");
        Intrinsics.checkNotNullParameter(r13, "listener");
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r11, "GiftFlashAnim");
        PropertyValuesHolder r2 = PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f});
        if (e0.i() == false) goto L5;
        PropertyValuesHolder r14 = PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{0.0f, r12 >> 1});
    L6:
        Intrinsics.checkNotNullExpressionValue(r14, "{\n            PropertyVa…r 1).toFloat())\n        }");
        ObjectAnimator r15 = com.yy.base.ani.g.d(r11, new PropertyValuesHolder[]{r14, r2});
        Intrinsics.checkNotNullExpressionValue(r15, "ofPropertyValuesHolder(r…mExitAnimator, mAnimator)");
        r15.setInterpolator(new LinearInterpolator());
        r15.setStartDelay(150);
        r15.setDuration(400);
        ValueAnimator r3 = com.yy.base.ani.h.ofFloat(new float[]{1.0f, 0.0f});
        com.yy.base.ani.a.c(r3, r11, "GiftFlashAnim");
        r3.addUpdateListener(r13);
        r3.setDuration(200);
        r0.play(r15).with(r3);
        Intrinsics.checkNotNullExpressionValue(r0, "animatorSet");
        return r0;
    L5:
        r14 = PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{0.0f, -(r12 >> 1)});
        goto L6
    }

    @Nullable
    public final AnimatorSet b(@NotNull View r10) {
        Intrinsics.checkNotNullParameter(r10, "giftComboNumTv");
        if (i() == false) goto L6;
        return null;
    L6:
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r10, "GiftFlashAnim");
        ObjectAnimator r2 = com.yy.base.ani.g.d(r10, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{3.5f, 1.26f, 1.8f, 1.46f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{3.5f, 1.26f, 1.8f, 1.46f})});
        Intrinsics.checkNotNullExpressionValue(r2, "ofPropertyValuesHolder(\n…f, 1.8f, 1.46f)\n        )");
        r2.setDuration(500);
        ObjectAnimator r3 = com.yy.base.ani.g.d(r10, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.46f, 1.6f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.46f, 1.6f})});
        Intrinsics.checkNotNullExpressionValue(r3, "ofPropertyValuesHolder(\n…Y, 1.46f, 1.6f)\n        )");
        r3.setDuration(300);
        ObjectAnimator r1 = com.yy.base.ani.g.d(r10, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.6f, 1.5f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.6f, 1.5f})});
        Intrinsics.checkNotNullExpressionValue(r1, "ofPropertyValuesHolder(\n…_Y, 1.6f, 1.5f)\n        )");
        r1.setDuration(400);
        r10.setPivotX(com.yy.appbase.f.a);
        r10.setPivotY(com.yy.appbase.f.r);
        r0.play(r3).before(r1).after(r2);
        return r0;
    }

    @Nullable
    public final AnimatorSet c(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "giftRippleBg");
        if (i() == false) goto L6;
        return null;
    L6:
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r7, "GiftFlashAnim");
        ObjectAnimator r8 = ObjectAnimator.ofPropertyValuesHolder(r7, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.1f, 1.85f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.1f, 1.85f}), PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f})});
        Intrinsics.checkNotNullExpressionValue(r8, "ofPropertyValuesHolder(\n…HA, 1f, 0f)\n            )");
        r8.setDuration(400);
        r0.play(r8);
        return r0;
    }

    @Nullable
    public final AnimatorSet d(@NotNull View r8, @NotNull View r9) {
        Intrinsics.checkNotNullParameter(r8, "giftComboNumTv");
        Intrinsics.checkNotNullParameter(r9, "giftCnCopyTv");
        if (i() == false) goto L6;
        return null;
    L6:
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r8, "GiftFlashAnim");
        ObjectAnimator r10 = com.yy.base.ani.g.d(r8, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{3.0f, 0.76f, 1.18f, 0.96f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{3.0f, 0.76f, 1.18f, 0.96f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r10, "ofPropertyValuesHolder(\n…18f, 0.96f, 1f)\n        )");
        ObjectAnimator r2 = com.yy.base.ani.g.d(r9, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{0.76f, 2.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{0.76f, 2.0f}), PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f})});
        Intrinsics.checkNotNullExpressionValue(r2, "ofPropertyValuesHolder(\n….ALPHA, 1f, 0f)\n        )");
        ObjectAnimator r11 = com.yy.base.ani.g.d(r9, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f})});
        Intrinsics.checkNotNullExpressionValue(r11, "ofPropertyValuesHolder(\n….ALPHA, 1f, 0f)\n        )");
        r11.setStartDelay(333);
        r11.setDuration(467);
        r2.setDuration(333);
        r2.setStartDelay(200);
        r10.setDuration(800);
        r10.setStartDelay(33);
        r0.play(r10).with(r2).with(r11);
        return r0;
    }

    @Nullable
    public final ObjectAnimator e(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "giftComboX");
        if (i() == false) goto L7;
        return null;
    L7:
        return com.yy.base.ani.g.d(r5, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{3.0f, 0.76f, 1.18f, 0.96f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{3.0f, 0.76f, 1.18f, 0.96f, 1.0f})});
    }

    @Nullable
    public final AnimatorSet f(@NotNull View r9) {
        Intrinsics.checkNotNullParameter(r9, "giftRippleBg");
        if (i() == false) goto L6;
        return null;
    L6:
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r9, "GiftFlashAnim");
        ObjectAnimator r1 = ObjectAnimator.ofPropertyValuesHolder(r9, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{0.6f, 1.35f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{0.6f, 1.35f}), PropertyValuesHolder.ofFloat(View.ROTATION, new float[]{0.15f})});
        Intrinsics.checkNotNullExpressionValue(r1, "ofPropertyValuesHolder(\n…ION, 0.15f)\n            )");
        ObjectAnimator r10 = ObjectAnimator.ofPropertyValuesHolder(r9, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f})});
        Intrinsics.checkNotNullExpressionValue(r10, "ofPropertyValuesHolder(\n…HA, 1f, 0f)\n            )");
        r10.setDuration(434);
        r1.setDuration(400);
        r1.setStartDelay(100);
        r0.play(r1).before(r10);
        return r0;
    }

    @NotNull
    public final ObjectAnimator g(@NotNull View r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "rootView");
        if (e0.i() == false) goto L5;
        PropertyValuesHolder r9 = PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{-(r8 >> 1), 0.0f});
    L6:
        ObjectAnimator r10 = com.yy.base.ani.g.d(r7, new PropertyValuesHolder[]{r9, PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r10, "ofPropertyValuesHolder(r…tAnimator, alphaAnimator)");
        r10.setInterpolator(new LinearInterpolator());
        r10.setDuration(330);
        return r10;
    L5:
        r9 = PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{r8 >> 1, 0.0f});
        goto L6
    }

    @Nullable
    public final AnimatorSet h(@NotNull View r9, int r10) {
        Intrinsics.checkNotNullParameter(r9, "giftSweepView");
        if (i() == false) goto L6;
        return null;
    L6:
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r9, "GiftFlashAnim");
        if (e0.i() == false) goto L9;
        ObjectAnimator r11 = com.yy.base.ani.g.d(r9, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{0.0f, (r10 >> 1) + com.yy.appbase.f.f})});
    L10:
        Intrinsics.checkNotNullExpressionValue(r11, "if (LanguageUtils.isRtl(…)\n            )\n        }");
        ObjectAnimator r1 = com.yy.base.ani.g.d(r9, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f})});
        Intrinsics.checkNotNullExpressionValue(r1, "ofPropertyValuesHolder(\n….ALPHA, 1f, 0f)\n        )");
        r11.setDuration(500);
        r1.setDuration(300);
        r0.play(r1).after(r11);
        r0.addListener(new a(r9));
        return r0;
    L9:
        r11 = com.yy.base.ani.g.d(r9, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{0.0f, (-(r10 >> 1)) - com.yy.appbase.f.f})});
        goto L10
    }
}
