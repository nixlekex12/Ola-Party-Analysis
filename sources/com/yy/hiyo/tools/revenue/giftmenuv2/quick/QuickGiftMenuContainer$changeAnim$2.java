package com.yy.hiyo.tools.revenue.giftmenuv2.quick;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class QuickGiftMenuContainer$changeAnim$2 extends Lambda implements Function0<ObjectAnimator> {
    final /* synthetic */ QuickGiftMenuContainer this$0;

    QuickGiftMenuContainer$changeAnim$2(QuickGiftMenuContainer r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(Ref$BooleanRef r0, QuickGiftMenuContainer r1, ValueAnimator r2) {
        invoke$lambda$0(r0, r1, r2);
    }

    private static final void invoke$lambda$0(Ref$BooleanRef r4, QuickGiftMenuContainer r5, ValueAnimator r6) {
        Intrinsics.checkNotNullParameter(r4, "$isChangeProgress");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "it");
        if (r6.getAnimatedFraction() > 0.5d) goto L5;
        r4.element = false;
        return;
    L5:
        if (r4.element == true) goto L9;
        r4.element = true;
        QuickGiftMenuContainer.B3(r5, QuickGiftMenuContainer.u3(r5));
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final ObjectAnimator invoke() {
        ObjectAnimator r0 = ObjectAnimator.ofPropertyValuesHolder(QuickGiftMenuContainer.s3(this.this$0).k, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 0.5f, 1.0f}), PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.5f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 0.5f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r0, "ofPropertyValuesHolder(\n…, 1f, 0.5f, 1f)\n        )");
        r0.setDuration(500);
        final Ref$BooleanRef r1 = new Ref$BooleanRef();
        final QuickGiftMenuContainer r2 = this.this$0;
        r0.addUpdateListener(new b(r1, r2));
        com.yy.base.ani.a.c(r0, QuickGiftMenuContainer.s3(this.this$0).k, "");
        return r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ ObjectAnimator invoke() {
        return invoke();
    }
}
