package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.yy.hiyo.channel.module.recommend.v6.widget.CarouselImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
final class ChannelRecommendMultiVideo$animator$2 extends Lambda implements Function0<ValueAnimator> {
    final /* synthetic */ ChannelRecommendMultiVideo this$0;

    ChannelRecommendMultiVideo$animator$2(ChannelRecommendMultiVideo r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(ChannelRecommendMultiVideo r0, ValueAnimator r1) {
        invoke$lambda$1$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$1$lambda$0(ChannelRecommendMultiVideo r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        CarouselImageView r3 = r1.K().n;
        if (r3 == null) goto L6;
        Object r4 = r2.getAnimatedValue();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Float");
        r3.setOffset(((Float) r4).floatValue());
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ValueAnimator invoke() {
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 1.0f});
        final ChannelRecommendMultiVideo r1 = this.this$0;
        r0.setDuration(5000);
        r0.setInterpolator(new LinearInterpolator());
        r0.setRepeatCount(-1);
        r0.setRepeatMode(1);
        r0.addUpdateListener(new y(r1));
        return r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ ValueAnimator invoke() {
        return invoke();
    }
}
