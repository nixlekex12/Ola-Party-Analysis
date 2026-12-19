package com.yy.hiyo.wallet.prop.common.pannel.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelHelper;
import com.yy.hiyo.wallet.prop.common.pannel.w;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class a extends YYLinearLayout {

    @NotNull
    public static final C2510a l = null;

    @NotNull
    private final GiftPanelData a;

    @JvmField
    @Nullable
    public com.yy.hiyo.wallet.prop.common.pannel.b b;

    @Nullable
    private GiftPanelHelper c;

    @JvmField
    @Nullable
    public ViewGroup d;

    @JvmField
    public boolean f;

    @JvmField
    public boolean g;
    private boolean h;

    @JvmField
    public boolean i;

    @Nullable
    private AnimatorSet j;

    @Nullable
    private AnimatorSet k;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.common.pannel.ui.a$a, reason: collision with other inner class name */
    public static final class C2510a {
        private C2510a() {
        }

        public /* synthetic */ C2510a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.f = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            a.r(this.a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            a.s(this.a);
        }
    }

    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            a r3 = this.a;
            r3.f = false;
            r3.g = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            a.u(this.a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            a.z(this.a);
        }
    }

    static {
        l = new C2510a(null);
    }

    public a(@NotNull GiftPanelData r2, @NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.a = r2;
    }

    private final void A() {
        D();
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.b;
        if (r0 == null) goto L6;
        r0.onPanelHidden();
        return;
    }

    private final void D() {
        ViewGroup r0 = this.d;
        if (r0 == null) goto L6;
        r0.removeView(this);
        return;
    }

    private final void F() {
        this.f = false;
        setMIsShowWithoutAnim(true);
        this.i = true;
        com.yy.hiyo.wallet.prop.common.pannel.b r2 = this.b;
        if (r2 == null) goto L9;
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r3 = getGiftPanelButtonView();
        if (r3 == null) goto L7;
        boolean r4 = r3.getActivityViewVisible();
    L8:
        r2.b7(r4, p1.k(this.a.getCurrentTabType(), "packet"), this.a.getCurrentTabType());
        goto L9
    L7:
        r4 = false;
    L9:
        com.yy.base.logger.m.l("BaseGiftPanel", "mPanelInSet, onAnimationEnd mIsShowWithoutAnim=%s", new Object[]{Boolean.valueOf(getMIsShowWithoutAnim())});
        M();
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.yy.hiyo.wallet.base.expiration.a r1 = (com.yy.hiyo.wallet.base.expiration.a) r0.U(com.yy.hiyo.wallet.base.expiration.a.class);
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r5 = getGiftPanelButtonView();
        if (r5 == null) goto L12;
        View r6 = r5.getSendView();
    L13:
        r1.oD(r6, this.d);
        return;
    L12:
        r6 = null;
        goto L13
    }

    private final void H() {
        getGiftPanelHelper().i(true);
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r0 = getGiftPanelButtonView();
        if (r0 == null) goto L6;
        r0.setMIsConsumeGuideShown(false);
    L6:
        this.f = true;
        com.yy.base.logger.m.l("BaseGiftPanel", "mPanelInSet, onAnimationStart mIsAnimating=%s", new Object[]{true});
    }

    private final void J() {
        this.f = false;
        this.g = false;
        A();
        com.yy.base.logger.m.l("BaseGiftPanel", "mPanelOutSet, onAnimationEnd mIsShowWithAnim=%s", new Object[]{Boolean.valueOf(this.g)});
    }

    private final void K() {
        getGiftPanelHelper().i(false);
        this.f = true;
        com.yy.base.logger.m.l("BaseGiftPanel", "mPanelOutSet, onAnimationStart mIsAnimating=%s", new Object[]{true});
    }

    private final void M() {
        String r0 = this.a.getCurrentTabType();
        if (TextUtils.isEmpty(r0) == true) goto L8;
        w r1 = this.a.getGiftItemPanelList().get(r0);
        if (r1 == null) goto L9;
        r1.onPageShow();
        return;
    L9:
        return;
    }

    public static final /* synthetic */ void r(a r0) {
        r0.F();
    }

    public static final /* synthetic */ void s(a r0) {
        r0.H();
    }

    public static final /* synthetic */ void u(a r0) {
        r0.J();
    }

    public static final /* synthetic */ void z(a r0) {
        r0.K();
    }

    public final void B() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        this.j = r0;
        com.yy.base.ani.a.c(r0, this, "");
        AnimatorSet r1 = com.yy.base.ani.f.a();
        this.k = r1;
        com.yy.base.ani.a.c(r1, this, "");
        AnimatorSet r2 = this.j;
        if (r2 == null) goto L6;
        r2.setDuration(300);
    L6:
        AnimatorSet r3 = this.k;
        if (r3 == null) goto L10;
        r3.setDuration(300);
    L10:
        AnimatorSet r4 = this.j;
        if (r4 == null) goto L14;
        r4.setInterpolator(new AccelerateDecelerateInterpolator());
    L14:
        AnimatorSet r5 = this.k;
        if (r5 == null) goto L18;
        r5.setInterpolator(new AccelerateDecelerateInterpolator());
    L18:
        ObjectAnimator r6 = ObjectAnimator.ofFloat(this, "translationY", new float[]{0.0f});
        Intrinsics.checkNotNullExpressionValue(r6, "ofFloat(\n               …         0f\n            )");
        ObjectAnimator r7 = ObjectAnimator.ofFloat(this, "translationY", new float[]{a1.f().e()});
        Intrinsics.checkNotNullExpressionValue(r7, "ofFloat(this, \"translati…).heightPixels.toFloat())");
        ObjectAnimator r8 = com.yy.base.ani.g.b(this, "alpha", new float[]{0.0f, 1.0f});
        Intrinsics.checkNotNullExpressionValue(r8, "ofFloat(this, \"alpha\", 0f, 1f)");
        ObjectAnimator r9 = com.yy.base.ani.g.b(this, "alpha", new float[]{1.0f, 0.0f});
        Intrinsics.checkNotNullExpressionValue(r9, "ofFloat(this, \"alpha\", 1f, 0f)");
        AnimatorSet r10 = this.j;
        if (r10 == null) goto L23;
        AnimatorSet.Builder r11 = r10.play(r6);
        if (r11 == null) goto L23;
        r11.with(r8);
    L23:
        AnimatorSet r12 = this.k;
        if (r12 == null) goto L28;
        AnimatorSet.Builder r13 = r12.play(r7);
        if (r13 == null) goto L28;
        r13.with(r9);
    L28:
        AnimatorSet r14 = this.j;
        if (r14 == null) goto L31;
        r14.addListener(new b(this));
    L31:
        AnimatorSet r15 = this.k;
        if (r15 == null) goto L35;
        r15.addListener(new c(this));
        return;
    }

    public final void C(@NotNull ViewGroup r2) {
        Intrinsics.checkNotNullParameter(r2, "layer");
        this.d = r2;
    }

    public final void E() {
        if (this.d != null) goto L5;
        return;
    L5:
        if (getParent() != null) goto L9;
        this.g = true;
        ViewGroup r0 = this.d;
        Intrinsics.e(r0);
        r0.addView(this);
        AnimatorSet r1 = this.j;
        Intrinsics.e(r1);
        r1.start();
        return;
    }

    public final void L() {
        if (this.d != null) goto L5;
        return;
    L5:
        if (this.g == false) goto L9;
        AnimatorSet r0 = this.k;
        Intrinsics.e(r0);
        r0.start();
        return;
    }

    @NotNull
    public final GiftPanelData getData() {
        return this.a;
    }

    @Nullable
    public com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b getGiftPanelButtonView() {
        return null;
    }

    @NotNull
    public GiftPanelHelper getGiftPanelHelper() {
        if (this.c != null) goto L5;
        this.c = new GiftPanelHelper(this.b);
    L5:
        GiftPanelHelper r0 = this.c;
        Intrinsics.e(r0);
        return r0;
    }

    @Nullable
    public final GiftPanelHelper getMGiftPanelHelper() {
        return this.c;
    }

    public boolean getMIsShowWithoutAnim() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setMGiftPanelHelper(@Nullable GiftPanelHelper r1) {
        this.c = r1;
    }

    public void setMIsShowWithoutAnim(boolean r1) {
        this.h = r1;
    }

    public void setPresenter(@Nullable com.yy.hiyo.wallet.prop.common.pannel.b r1) {
        this.b = r1;
    }
}
