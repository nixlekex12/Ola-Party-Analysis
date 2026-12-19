package com.yy.hiyo.wallet.prop.common.flash.combo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.ani.f;
import com.yy.base.ani.h;
import com.yy.base.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.wallet.databinding.i;
import com.yy.hiyo.wallet.prop.common.flash.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends YYRelativeLayout implements d {

    @NotNull
    public static final a f = null;

    @NotNull
    private final e a;
    private boolean b;

    @NotNull
    private final i c;

    @NotNull
    private final ValueAnimator.AnimatorUpdateListener d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            c r4 = this.a;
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
            m.e("removeSelfFromParent", e);
            if (g.f == false) goto L18;
            throw e;
        L18:
            return;
        }
    }

    static {
        f = new a(null);
    }

    public c(@NotNull Context r3, @NotNull e r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "animHelper");
        super(r3);
        this.a = r4;
        LayoutInflater r5 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L5
        i r6 = i.b(r5, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …omboViewBinding::inflate)");
        this.c = r6;
        this.d = new com.yy.hiyo.wallet.prop.common.flash.combo.b(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r7 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = i.b(r7, this);
        goto L7
    }

    public static /* synthetic */ void S(Ref$BooleanRef r0, ValueAnimator r1) {
        V(r0, r1);
    }

    public static /* synthetic */ void T(c r0, ValueAnimator r1) {
        U(r0, r1);
    }

    private static final void U(c r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "animator");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        float r4 = ((Float) r3).floatValue();
        r1.c.c.setAlpha(r4);
    }

    private static final void V(Ref$BooleanRef r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r4, "$isNotify");
        Intrinsics.checkNotNullParameter(r5, "it");
        if (r4.element == true) goto L5;
        return;
    L5:
        if (r5.getAnimatedFraction() <= 0.5d) goto L9;
        r4.element = false;
        return;
    }

    private final AnimatorSet getScaleComboNumAnim() {
        m.l("GiftFlashComboView", "starScaleComboNumAnim", new Object[0]);
        AnimatorSet r0 = f.a();
        com.yy.base.ani.a.c(r0, this, "");
        if (this.b == false) goto L5;
        e r1 = this.a;
        YYTextView r3 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.giftComboXNumTv");
        AnimatorSet r2 = r1.b(r3);
    L7:
        if (this.b == false) goto L9;
        e r4 = this.a;
        RecycleImageView r5 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.giftRipple");
        AnimatorSet r6 = r4.c(r5);
    L10:
        if (r2 == null) goto L15;
        if (r6 == null) goto L17;
        r0.play(r2).with(r6);
        return r0;
    L17:
        return null;
    L15:
        return null;
    L9:
        e r7 = this.a;
        RecycleImageView r8 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.giftRipple");
        r6 = r7.f(r8);
        goto L10
    L5:
        e r9 = this.a;
        YYTextView r10 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.giftComboXNumTv");
        YYTextView r11 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.giftCopyTv");
        r2 = r9.d(r10, r11);
        goto L7
    }

    private final ObjectAnimator getScaleNumAnim() {
        m.l("GiftFlashComboView", "startScaleNumAnim", new Object[0]);
        e r0 = this.a;
        YYTextView r1 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.giftComboXImg");
        ObjectAnimator r2 = r0.e(r1);
        if (r2 == null) goto L6;
        r2.setDuration(400);
    L6:
        final Ref$BooleanRef r3 = new Ref$BooleanRef();
        r3.element = true;
        if (r2 == null) goto L9;
        r2.addUpdateListener(new com.yy.hiyo.wallet.prop.common.flash.combo.a(r3));
    L9:
        return r2;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.combo.d
    public void Y1(@NotNull YYFrameLayout r3) {
        Intrinsics.checkNotNullParameter(r3, "llComboContainer");
        if (getParent() != null) goto L5;
    L13:
        r3.addView(this);
        if (this.c.c.getVisibility() != 0) goto L16;
        Animator r4 = getScaleComboNumAnim();
    L17:
        if (r4 == null) goto L22;
        r4.start();
        return;
    L22:
        return;
    L16:
        r4 = getScaleNumAnim();
        goto L17
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L13;
        throw e;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.combo.d
    public void e0() {
        if (this.b == false) goto L6;
        ValueAnimator r0 = h.ofFloat(new float[]{1.0f, 0.0f});
        com.yy.base.ani.a.c(r0, this, "");
        r0.setDuration(200);
        r0.addUpdateListener(this.d);
        r0.addListener(new b(this));
        r0.start();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.combo.d
    public void setRippleUrl(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "comboEffectBgUrl");
        if (this.c.c.getVisibility() != 0) goto L6;
        com.yy.base.imageloader.g.R(this.c.g, CommonExtensionsKt.C(r8, 0, 0, false, 7, null), R.drawable.gift_bg_ripple);
        this.c.g.setVisibility(0);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.combo.d
    public void y2(@Nullable SpannableStringBuilder r3, @Nullable SpannableStringBuilder r4, @Nullable SpannableStringBuilder r5, boolean r6, boolean r7) {
        this.b = r6;
        if (r5 == null) goto L5;
        this.c.f.setText(r5);
        this.c.f.setVisibility(0);
    L6:
        if (r4 == null) goto L12;
        boolean r8 = this.b;
        if (r8 == false) goto L11;
        if (r8 == false) goto L12;
        if (r7 == false) goto L12;
    L11:
        this.c.b.setText(r4);
        this.c.b.setVisibility(0);
    L13:
        if (r3 == null) goto L17;
        this.c.c.setText(r3);
        this.c.c.setVisibility(0);
        if (this.b == true) goto L18;
        this.c.d.setText(r3);
    L18:
        this.c.g.setVisibility(4);
        return;
    L17:
        this.c.c.setVisibility(4);
    L12:
        this.c.b.setVisibility(4);
        goto L13
    L5:
        this.c.f.setVisibility(4);
        goto L6
    }
}
