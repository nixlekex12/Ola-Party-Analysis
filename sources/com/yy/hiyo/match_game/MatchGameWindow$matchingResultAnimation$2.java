package com.yy.hiyo.match_game;

import android.animation.ValueAnimator;
import android.view.animation.OvershootInterpolator;
import com.yy.base.memoryrecycle.views.YYImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
final class MatchGameWindow$matchingResultAnimation$2 extends Lambda implements Function0<ValueAnimator> {
    final /* synthetic */ MatchGameWindow this$0;

    MatchGameWindow$matchingResultAnimation$2(MatchGameWindow r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(MatchGameWindow r0, ValueAnimator r1) {
        invoke$lambda$1$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$1$lambda$0(MatchGameWindow r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "it");
        YYImageView r0 = MatchGameWindow.Oc(r3);
        if (r0 == null) goto L6;
        Object r2 = r4.getAnimatedValue();
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlin.Float");
        r0.setScaleX(((Float) r2).floatValue());
    L6:
        YYImageView r5 = MatchGameWindow.Oc(r3);
        if (r5 == null) goto L11;
        Object r6 = r4.getAnimatedValue();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Float");
        r5.setScaleY(((Float) r6).floatValue());
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ValueAnimator invoke() {
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 1.0f});
        final MatchGameWindow r1 = this.this$0;
        r0.setInterpolator(new OvershootInterpolator());
        r0.setDuration(500);
        r0.setRepeatCount(0);
        r0.addUpdateListener(new l(r1));
        com.yy.base.ani.a.c(r0, MatchGameWindow.Kc(r1), "");
        return r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ ValueAnimator invoke() {
        return invoke();
    }
}
