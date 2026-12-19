package com.yy.hiyo.channel.plugins.audiopk.room.seat;

import android.animation.ValueAnimator;
import android.view.View;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
final class AudioPkSeatItemView$alphaAnimator$2 extends Lambda implements Function0<ValueAnimator> {
    final /* synthetic */ AudioPkSeatItemView this$0;

    AudioPkSeatItemView$alphaAnimator$2(AudioPkSeatItemView r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(AudioPkSeatItemView r0, ValueAnimator r1) {
        invoke$lambda$1$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$1$lambda$0(AudioPkSeatItemView r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "it");
        HeadFrameImageView r0 = AudioPkSeatItemView.v3(r3).b;
        Object r1 = r4.getAnimatedValue();
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Float");
        r0.setAlpha(((Float) r1).floatValue());
        YYTextView r2 = AudioPkSeatItemView.v3(r3).i;
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Float");
        r2.setAlpha(((Float) r5).floatValue());
        View r6 = AudioPkSeatItemView.w3(r3);
        Object r7 = r4.getAnimatedValue();
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Float");
        r6.setAlpha(((Float) r7).floatValue());
        YYTextView r8 = AudioPkSeatItemView.v3(r3).l;
        Object r9 = r4.getAnimatedValue();
        Intrinsics.f(r9, "null cannot be cast to non-null type kotlin.Float");
        r8.setAlpha(((Float) r9).floatValue());
        if (Intrinsics.c(r4.getAnimatedValue(), Float.valueOf(0.0f)) == false) goto L10;
        StringBuilder r10 = new StringBuilder();
        r10.append("hide profile ");
        SeatItem r11 = AudioPkSeatItemView.y3(r3);
        if (r11 == null) goto L7;
        Integer r12 = Integer.valueOf(r11.index);
    L8:
        r10.append(r12);
        com.yy.base.logger.m.b("FTAPkAudioPkSeatItemView", r10.toString(), new Object[0]);
        HeadFrameImageView r13 = AudioPkSeatItemView.v3(r3).b;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.avatar");
        com.yy.weight.extensions.k.E(r13);
        YYTextView r14 = AudioPkSeatItemView.v3(r3).i;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.nickName");
        com.yy.weight.extensions.k.E(r14);
        com.yy.weight.extensions.k.E(AudioPkSeatItemView.w3(r3));
        YYTextView r15 = AudioPkSeatItemView.v3(r3).l;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.seatIndex");
        com.yy.weight.extensions.k.E(r15);
        return;
    L7:
        r12 = null;
        goto L8
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ValueAnimator invoke() {
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{1.0f, 0.0f});
        final AudioPkSeatItemView r1 = this.this$0;
        r0.setRepeatCount(0);
        r0.setDuration(1200);
        r0.addUpdateListener(new d(r1));
        return r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ ValueAnimator invoke() {
        return invoke();
    }
}
