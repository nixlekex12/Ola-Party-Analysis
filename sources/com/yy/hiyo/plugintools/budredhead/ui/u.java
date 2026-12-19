package com.yy.hiyo.plugintools.budredhead.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class u extends YYConstraintLayout {
    private final int d;
    private final int f;

    @NotNull
    private final com.yy.hiyo.plugintools.common.callback.b g;
    private final boolean h;

    @NotNull
    private final com.yy.hiyo.plugintools.databinding.n i;

    public static final class a extends com.yy.appbase.callback.f {
        final /* synthetic */ u a;

        a(u r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            com.yy.weight.extensions.k.E(this.a);
            if (this.a.getNormalAnim() == false) goto L5;
            com.yy.weight.extensions.k.E(this.a);
        L5:
            this.a.getCallback().Ca(this.a.getSeatIndex(), this.a.getNormalAnim());
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationStart(r2);
            YYImageView r3 = u.r3(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.bgRotateImg");
            com.yy.weight.extensions.k.E(r3);
            com.yy.weight.extensions.k.Y(this.a);
        }
    }

    public static final class b extends com.yy.appbase.callback.f {
        final /* synthetic */ u a;

        b(u r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            this.a.getCallback().n2(this.a.getSeatIndex());
            com.yy.weight.extensions.k.E(this.a);
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationStart(r2);
            com.yy.weight.extensions.k.Y(this.a);
            this.a.setAlpha(1.0f);
            YYImageView r3 = u.r3(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.bgRotateImg");
            com.yy.weight.extensions.k.Y(r3);
        }
    }

    public u(@NotNull Context r4, int r5, int r6, @NotNull com.yy.hiyo.plugintools.common.callback.b r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r7, "callback");
        super(r4);
        this.d = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.plugintools.databinding.n r11 = com.yy.hiyo.plugintools.databinding.n.b(r10, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Lay…AnimViewBinding::inflate)");
        this.i = r11;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r11 = com.yy.hiyo.plugintools.databinding.n.b(r12, this);
        goto L7
    }

    private final ObjectAnimator getAlphaAnim() {
        ObjectAnimator r0 = com.yy.base.ani.g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f})});
        Intrinsics.checkNotNullExpressionValue(r0, "ofPropertyValuesHolder(this, values)");
        r0.addListener(new a(this));
        r0.setDuration(700);
        r0.setStartDelay(this.f);
        return r0;
    }

    private final AnimatorSet getRotateAnim() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this, "SeatSelectAnimView");
        PropertyValuesHolder r1 = PropertyValuesHolder.ofFloat(View.ROTATION, new float[]{0.0f, 360.0f, 0.0f, 360.0f});
        PropertyValuesHolder r2 = PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 1.2f, 0.7f, 1.1f, 0.8f, 1.0f, 0.9f, 1.0f});
        PropertyValuesHolder r3 = PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 1.2f, 0.7f, 1.1f, 0.8f, 1.0f, 0.9f, 1.0f});
        ObjectAnimator r4 = com.yy.base.ani.g.d(this.i.d, new PropertyValuesHolder[]{r2, r3});
        Intrinsics.checkNotNullExpressionValue(r4, "ofPropertyValuesHolder(b…dheadImg, scaleX, scaleY)");
        ObjectAnimator r5 = com.yy.base.ani.g.d(this.i.c, new PropertyValuesHolder[]{r1});
        Intrinsics.checkNotNullExpressionValue(r5, "ofPropertyValuesHolder(b…ding.bgRotateImg, values)");
        r0.setDuration(1700);
        r0.play(r4).with(r5);
        r0.addListener(new b(this));
        return r0;
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.databinding.n r3(u r0) {
        return r0.i;
    }

    @NotNull
    public final com.yy.hiyo.plugintools.common.callback.b getCallback() {
        return this.g;
    }

    public final int getDelayTime() {
        return this.f;
    }

    public final boolean getNormalAnim() {
        return this.h;
    }

    public final int getSeatIndex() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s3() {
        com.yy.weight.extensions.k.E(this);
        getAlphaAnim().start();
    }

    public final void setTagBackgroundResource(int r2) {
        this.i.d.setImageResource(r2);
    }

    public final void t3() {
        com.yy.weight.extensions.k.E(this);
        AnimatorSet r0 = getRotateAnim();
        if (r0 == null) goto L6;
        r0.start();
        return;
    }
}
