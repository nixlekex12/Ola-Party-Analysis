package com.yy.hiyo.wallet.prop.common.flash;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class o extends BaseFlashView {

    @NotNull
    public static final a y = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ o a;
        final /* synthetic */ Ref$LongRef b;
        final /* synthetic */ com.yy.hiyo.wallet.prop.common.flash.combo.d c;

        b(o r1, Ref$LongRef r2, com.yy.hiyo.wallet.prop.common.flash.combo.d r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            com.yy.base.logger.m.l("NewGiftFlashView", " getStartEnterAnim  onAnimationEnd", new Object[0]);
            this.a.getMUiCallBack().f(this.b.element);
            this.a.P(this.c);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationStart(r2);
            this.a.setVisibility(0);
        }
    }

    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ o a;

        c(o r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            super.onAnimationEnd(r4);
            com.yy.base.logger.m.l("NewGiftFlashView", " getExitAnim  onAnimationEnd", new Object[0]);
            YYFrameLayout r0 = this.a.getLlGiftSweepContainer();
            if (r0 == null) goto L5;
            r0.removeAllViews();
        L5:
            this.a.N(false);
        }
    }

    static {
        y = new a(null);
    }

    public o(@NotNull i r2, @NotNull Context r3, int r4, int r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r2, "mUiCallBack");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void V(o r0, RecycleImageView r1) {
        Y(r0, r1);
    }

    public static /* synthetic */ void X(o r0, ValueAnimator r1) {
        b0(r0, r1);
    }

    private static final void Y(o r1, RecycleImageView r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$flashSweepImg");
        r1.c0(r2);
    }

    private static final void b0(o r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "it");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Float");
        float r6 = ((Float) r5).floatValue();
        com.yy.base.logger.m.l("NewGiftFlashView", "getExitAnim = %s", new Object[]{Float.valueOf(r6)});
        RecycleImageView r0 = r3.getGiftImg();
        if (r0 == null) goto L6;
        r0.setAlpha(r6);
    L6:
        HeadFrameImageView r1 = r3.getAvatarImg();
        if (r1 == null) goto L10;
        r1.setAlpha(r6);
    L10:
        YYTextView r2 = r3.getGiftSendNameTv();
        if (r2 == null) goto L14;
        r2.setAlpha(r6);
    L14:
        YYTextView r7 = r3.getAvatarReceiveNameTv();
        if (r7 == null) goto L18;
        r7.setAlpha(r6);
    L18:
        YYTextView r8 = r3.getSent();
        if (r8 == null) goto L22;
        r8.setAlpha(r6);
    L22:
        RecycleImageView r9 = r3.getAvatarBorderImg();
        if (r9 == null) goto L27;
        r9.setAlpha(r6);
        return;
    }

    private final void c0(RecycleImageView r4) {
        com.yy.base.logger.m.l("NewGiftFlashView", "startSweepAnim", new Object[0]);
        if (getLlGiftSweepContainer() == null) goto L11;
        AnimatorSet r0 = getMUiCallBack().a().h(r4, getTranslationWidth());
        if (r0 == null) goto L12;
        YYFrameLayout r1 = getLlGiftSweepContainer();
        if (r1 == null) goto L9;
        r1.addView(r4);
    L9:
        r0.start();
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.BaseFlashView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.BaseFlashView, com.yy.hiyo.wallet.prop.common.flash.g
    public void n(@Nullable com.yy.hiyo.wallet.base.revenue.gift.bean.d r3, @Nullable GiftItemInfo r4, @NotNull final RecycleImageView r5, @NotNull com.yy.hiyo.wallet.prop.common.flash.combo.d r6) {
        Intrinsics.checkNotNullParameter(r5, "flashSweepImg");
        Intrinsics.checkNotNullParameter(r6, "flashComboView");
        super.n(r3, r4, r5, r6);
        com.yy.base.logger.m.l("NewGiftFlashView", "startEnterAnim", new Object[0]);
        Ref$LongRef r7 = new Ref$LongRef();
        r7.element = 1600;
        if (r4 == null) goto L5;
        r7.element = 2300;
    L5:
        ObjectAnimator r8 = getMUiCallBack().a().g(this, getTranslationWidth());
        r8.addListener(new b(this, r7, r6));
        r8.start();
        u.X(new m(this, r5), 166);
        RecycleImageView r9 = getGiftImg();
        if (r9 == null) goto L9;
        r9.setAlpha(1.0f);
    L9:
        HeadFrameImageView r10 = getAvatarImg();
        if (r10 == null) goto L13;
        r10.setAlpha(1.0f);
    L13:
        YYTextView r11 = getGiftSendNameTv();
        if (r11 == null) goto L17;
        r11.setAlpha(1.0f);
    L17:
        YYTextView r12 = getAvatarReceiveNameTv();
        if (r12 == null) goto L21;
        r12.setAlpha(1.0f);
    L21:
        YYTextView r13 = getSent();
        if (r13 == null) goto L25;
        r13.setAlpha(1.0f);
    L25:
        RecycleImageView r14 = getAvatarBorderImg();
        if (r14 == null) goto L30;
        r14.setAlpha(1.0f);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.BaseFlashView, com.yy.hiyo.wallet.prop.common.flash.g
    public void p() {
        com.yy.base.logger.m.l("NewGiftFlashView", "startExitAnim", new Object[0]);
        AnimatorSet r0 = getMUiCallBack().a().a(this, getTranslationWidth(), new n(this));
        r0.addListener(new c(this));
        r0.start();
    }
}
