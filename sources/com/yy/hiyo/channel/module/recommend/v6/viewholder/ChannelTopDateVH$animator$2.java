package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.animation.AnticipateOvershootInterpolator;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class ChannelTopDateVH$animator$2 extends Lambda implements Function0<ValueAnimator> {
    final /* synthetic */ ChannelTopDateVH this$0;

    public static final class a implements Animator.AnimatorListener {
        final /* synthetic */ ChannelTopDateVH a;

        a(ChannelTopDateVH r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(ChannelTopDateVH r0) {
            b(r0);
        }

        private static final void b(ChannelTopDateVH r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            ChannelTopDateVH.I(r1).start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            if (this.a.x() == true) goto L5;
            return;
        L5:
            if (this.a.K().t == null) goto L9;
            final ChannelTopDateVH r5 = this.a;
            com.yy.base.taskexecutor.u.X(new d0(r5), 2000);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    ChannelTopDateVH$animator$2(ChannelTopDateVH r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(ChannelTopDateVH r0, ValueAnimator r1) {
        invoke$lambda$1$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$1$lambda$0(ChannelTopDateVH r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "a");
        RecycleImageView r0 = r3.K().t;
        if (r0 == null) goto L6;
        Object r2 = r4.getAnimatedValue();
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlin.Float");
        r0.setScaleX(((Float) r2).floatValue());
    L6:
        RecycleImageView r5 = r3.K().t;
        if (r5 == null) goto L11;
        Object r6 = r4.getAnimatedValue();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Float");
        r5.setScaleY(((Float) r6).floatValue());
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ValueAnimator invoke() {
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{1.0f, 1.5f, 1.0f});
        final ChannelTopDateVH r1 = this.this$0;
        r0.setDuration(1000);
        r0.setInterpolator(new AnticipateOvershootInterpolator(4.0f));
        r0.setRepeatCount(0);
        r0.addUpdateListener(new c0(r1));
        r0.addListener(new a(r1));
        com.yy.base.ani.a.c(r0, r1.itemView, "ChannelTopDateVH");
        return r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ ValueAnimator invoke() {
        return invoke();
    }
}
