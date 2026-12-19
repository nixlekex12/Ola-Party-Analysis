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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class l extends BaseFlashView {

    @NotNull
    public static final a z = null;
    private long y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ l a;
        final /* synthetic */ com.yy.hiyo.wallet.prop.common.flash.combo.d b;
        final /* synthetic */ RecycleImageView c;

        b(l r1, com.yy.hiyo.wallet.prop.common.flash.combo.d r2, RecycleImageView r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            this.a.setShow(true);
            l.b0(this.a, this.b, this.c);
            this.a.getMUiCallBack().f(l.Y(this.a));
            com.yy.base.logger.m.l("MyComboFlashView", " getStartEnterAnim  onAnimationEnd", new Object[0]);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationStart(r2);
            this.a.setVisibility(0);
        }
    }

    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ l a;

        c(l r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            super.onAnimationEnd(r4);
            com.yy.base.logger.m.l("MyComboFlashView", " getExitAnim  onAnimationEnd", new Object[0]);
            this.a.setShow(false);
            YYFrameLayout r5 = this.a.getLlGiftSweepContainer();
            if (r5 == null) goto L5;
            r5.removeAllViews();
        L5:
            this.a.N(true);
        }
    }

    static {
        z = new a(null);
    }

    public l(@NotNull i r2, @NotNull Context r3, int r4, int r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r2, "mUiCallBack");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r2, r3, r4, r5, r6);
        this.y = 1600;
    }

    public static /* synthetic */ void V(l r0) {
        f0(r0);
    }

    public static /* synthetic */ void X(l r0, ValueAnimator r1) {
        g0(r0, r1);
    }

    public static final /* synthetic */ long Y(l r2) {
        return r2.y;
    }

    public static final /* synthetic */ void b0(l r0, com.yy.hiyo.wallet.prop.common.flash.combo.d r1, RecycleImageView r2) {
        r0.e0(r1, r2);
    }

    private final void c0(long r3) {
        com.yy.base.logger.m.l("MyComboFlashView", "postNextDelay " + r3, new Object[0]);
        getMUiCallBack().b();
    }

    static /* synthetic */ void d0(l r0, long r1, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = r0.y;
    L5:
        r0.c0(r1);
    }

    private final void e0(com.yy.hiyo.wallet.prop.common.flash.combo.d r3, RecycleImageView r4) {
        P(r3);
        h0(r4);
        if (getSvgaBoxGift() == true) goto L6;
        u.X(new k(this), 500);
        return;
    }

    private static final void f0(l r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        d0(r4, 0, 1, null);
    }

    private static final void g0(l r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        float r4 = ((Float) r3).floatValue();
        RecycleImageView r0 = r1.getGiftImg();
        if (r0 == null) goto L6;
        r0.setAlpha(r4);
    L6:
        HeadFrameImageView r5 = r1.getAvatarImg();
        if (r5 == null) goto L10;
        r5.setAlpha(r4);
    L10:
        YYTextView r6 = r1.getGiftSendNameTv();
        if (r6 == null) goto L14;
        r6.setAlpha(r4);
    L14:
        YYTextView r7 = r1.getAvatarReceiveNameTv();
        if (r7 == null) goto L18;
        r7.setAlpha(r4);
    L18:
        YYTextView r8 = r1.getSent();
        if (r8 == null) goto L22;
        r8.setAlpha(r4);
    L22:
        RecycleImageView r9 = r1.getAvatarBorderImg();
        if (r9 == null) goto L27;
        r9.setAlpha(r4);
        return;
    }

    private final void h0(RecycleImageView r4) {
        com.yy.base.logger.m.l("MyComboFlashView", "startSweepAnim", new Object[0]);
        AnimatorSet r0 = getMUiCallBack().a().h(r4, getTranslationWidth());
        if (r0 != null) goto L5;
        return;
    L5:
        if (getLlGiftSweepContainer() == null) goto L9;
        getLlGiftSweepContainer().addView(r4);
        r0.start();
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.BaseFlashView
    public void J() {
        com.yy.base.logger.m.l("MyComboFlashView", "loadGiftIconFinish", new Object[0]);
        d0(this, 0, 1, null);
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.BaseFlashView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.BaseFlashView, com.yy.hiyo.wallet.prop.common.flash.g
    public void n(@Nullable com.yy.hiyo.wallet.base.revenue.gift.bean.d r5, @Nullable GiftItemInfo r6, @NotNull RecycleImageView r7, @NotNull com.yy.hiyo.wallet.prop.common.flash.combo.d r8) {
        Intrinsics.checkNotNullParameter(r7, "flashSweepImg");
        Intrinsics.checkNotNullParameter(r8, "flashComboView");
        super.n(r5, r6, r7, r8);
        com.yy.base.logger.m.l("MyComboFlashView", "startEnterAnim", new Object[0]);
        if (r6 == null) goto L5;
        this.y = 2300;
    L5:
        getMUiCallBack().c();
        if (D() == false) goto L11;
        e0(r8, r7);
        if (getSvgaBoxGift() == false) goto L10;
        this.y += (long) 1000;
    L10:
        getMUiCallBack().f(this.y);
        com.yy.base.logger.m.l("MyComboFlashView", "isShow exitDelay:" + this.y, new Object[0]);
        return;
    L11:
        ObjectAnimator r9 = getMUiCallBack().a().g(this, getTranslationWidth());
        r9.addListener(new b(this, r8, r7));
        r9.start();
        RecycleImageView r10 = getGiftImg();
        if (r10 == null) goto L15;
        r10.setAlpha(1.0f);
    L15:
        HeadFrameImageView r11 = getAvatarImg();
        if (r11 == null) goto L19;
        r11.setAlpha(1.0f);
    L19:
        YYTextView r12 = getGiftSendNameTv();
        if (r12 == null) goto L23;
        r12.setAlpha(1.0f);
    L23:
        YYTextView r13 = getAvatarReceiveNameTv();
        if (r13 == null) goto L27;
        r13.setAlpha(1.0f);
    L27:
        YYTextView r14 = getSent();
        if (r14 == null) goto L31;
        r14.setAlpha(1.0f);
    L31:
        RecycleImageView r15 = getAvatarBorderImg();
        if (r15 == null) goto L37;
        r15.setAlpha(1.0f);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.BaseFlashView, com.yy.hiyo.wallet.prop.common.flash.g
    public void p() {
        com.yy.base.logger.m.l("MyComboFlashView", "startExitAnim", new Object[0]);
        getMUiCallBack().c();
        AnimatorSet r0 = getMUiCallBack().a().a(this, getTranslationWidth(), new j(this));
        r0.addListener(new c(this));
        r0.start();
    }
}
