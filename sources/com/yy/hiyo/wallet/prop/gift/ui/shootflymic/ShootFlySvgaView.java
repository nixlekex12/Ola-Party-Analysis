package com.yy.hiyo.wallet.prop.gift.ui.shootflymic;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ShootFlySvgaView extends YYSvgaImageView {

    @NotNull
    public static final a P = null;
    private final int H;

    @NotNull
    private final b I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    private ValueAnimator f1007J;

    @Nullable
    private Runnable K;

    @Nullable
    private AnimatorSet L;
    private boolean M;
    private long N;
    private boolean O;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        P = new a(null);
    }

    public ShootFlySvgaView(@NotNull Context r3, int r4, @NotNull b r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r5, "svgaCallback");
        super(r3);
        this.H = r4;
        this.I = r5;
        this.N = 1000;
        m.l("ShootFlySvgaView", "init fly : " + r4, new Object[0]);
        setLoops(1);
        setClearsAfterStop(false);
        setCallback(new AnonymousClass1(this));
    }

    public static /* synthetic */ void W(int r0, com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a r1, long r2, String r4, ShootFlySvgaView r5) {
        j0(r0, r1, r2, r4, r5);
    }

    public static /* synthetic */ void X(ShootFlySvgaView r0, long r1, int r3, int r4, int r5, int r6, int r7, int r8) {
        l0(r0, r1, r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ void Z(ShootFlySvgaView r0, ValueAnimator r1) {
        h0(r0, r1);
    }

    public static final /* synthetic */ void a0(ShootFlySvgaView r0) {
        r0.g0();
    }

    private final AnimatorSet b0(long r5, int r7, int r8, int r9, int r10, int r11, int r12) {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this, "ShootFlyMic");
        int r13 = r9 - r11;
        if (e0.i() == false) goto L5;
        r13 = -r13;
    L5:
        float r14 = r8;
        float r15 = r7;
        ObjectAnimator r16 = com.yy.base.ani.g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{r13}), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{r10 - r12}), PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{(getScaleX() * r14) / r15}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{(getScaleY() * r14) / r15})});
        Intrinsics.checkNotNullExpressionValue(r16, "ofPropertyValuesHolder(\n…idth.toFloat())\n        )");
        r16.setDuration(r5);
        r0.setDuration(r5);
        r0.play(r16);
        Intrinsics.checkNotNullExpressionValue(r0, "enterAnimSet");
        return r0;
    }

    private final void e0(int r1, int r2, int r3, int r4) {
        if (r3 < r1) goto L5;
        setScaleX(-1.0f);
        return;
    }

    private final void f0(int r5, int r6, int r7, int r8) {
        double r0 = Math.atan(((double) (r8 - r6)) / ((double) (r7 - r5)));
        if (r7 < r5) goto L5;
        setScaleX(-1.0f);
    L5:
        setRotation((float) Math.toDegrees(r0));
    }

    private final void g0() {
        setAlpha(1.0f);
        ValueAnimator r0 = this.f1007J;
        if (r0 == null) goto L5;
        r0.removeAllListeners();
    L5:
        ValueAnimator r1 = this.f1007J;
        if (r1 == null) goto L8;
        r1.end();
    L8:
        ValueAnimator r2 = com.yy.base.ani.h.ofInt(new int[]{100, 0});
        this.f1007J = r2;
        if (r2 == null) goto L11;
        r2.addUpdateListener(new d(this));
    L11:
        com.yy.base.ani.a.c(this.f1007J, this, "ShootFlySvgaView_alpha");
        ValueAnimator r3 = this.f1007J;
        if (r3 == null) goto L15;
        r3.setDuration(1000);
    L15:
        ValueAnimator r4 = this.f1007J;
        if (r4 == null) goto L19;
        r4.start();
        return;
    }

    private static final void h0(ShootFlySvgaView r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "animator");
        Object r6 = r5.getAnimatedValue();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Int");
        r4.setAlpha((float) (((double) ((Integer) r6).intValue()) * 0.01d));
    }

    private static final void j0(int r1, com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a r2, long r3, String r5, ShootFlySvgaView r6) {
        Intrinsics.checkNotNullParameter(r2, "$callback");
        Intrinsics.checkNotNullParameter(r5, "$svgaUrl");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r1 <= 0) goto L5;
        r2.e(r3, r1, r5);
    L5:
        r6.A();
    }

    private static final void l0(ShootFlySvgaView r1, long r2, int r4, int r5, int r6, int r7, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        AnimatorSet r3 = r1.b0(r2, r4, r5, r6, r7, r8, r9);
        r1.L = r3;
        if (r3 == null) goto L5;
        r3.start();
    L5:
        r1.A();
    }

    @Override // com.yy.framework.core.ui.svga.YYSvgaImageView, com.opensource.svgaplayer.SVGAImageView
    public void A() {
        super.A();
        ValueAnimator r0 = this.f1007J;
        if (r0 == null) goto L5;
        r0.removeAllListeners();
    L5:
        ValueAnimator r1 = this.f1007J;
        if (r1 == null) goto L8;
        r1.end();
    L8:
        this.M = true;
        setAlpha(1.0f);
        setVisibility(0);
        m.l("ShootFlySvgaView", "startAnimation isAnim: " + this.M, new Object[0]);
    }

    public final boolean c0() {
        return this.M;
    }

    public final boolean d0() {
        return this.O;
    }

    public final void destroy() {
        u.Z(this.K);
        AnimatorSet r0 = this.L;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        ValueAnimator r1 = this.f1007J;
        if (r1 == null) goto L8;
        r1.removeAllListeners();
    L8:
        ValueAnimator r2 = this.f1007J;
        if (r2 == null) goto L11;
        r2.end();
    L11:
        I();
        this.M = false;
    }

    public final long getDuration() {
        return this.N;
    }

    public final int getFly() {
        return this.H;
    }

    @NotNull
    public final b getSvgaCallback() {
        return this.I;
    }

    public final void i0(int r10, int r11, long r12, int r14, int r15, int r16, int r17, boolean r18, @NotNull final com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a r19, final int r20, final long r21, @NotNull final String r23) {
        Intrinsics.checkNotNullParameter(r19, "callback");
        Intrinsics.checkNotNullParameter(r23, "svgaUrl");
        this.M = true;
        u.Z(this.K);
        setScaleX(1.0f);
        setScaleY(1.0f);
        if (r18 == false) goto L5;
        e0(r16, r17, r14, r15);
    L5:
        ViewGroup.LayoutParams r3 = getLayoutParams();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r4 = (FrameLayout.LayoutParams) r3;
        int r6 = r11 / 2;
        r4.setMarginStart(r14 - r6);
        r4.topMargin = r15 - r6;
        r4.width = r11;
        r4.height = r11;
        setLayoutParams(r4);
        Runnable r8 = new f(r20, r19, r21, r23, this);
        this.K = r8;
        u.X(r8, r12);
    }

    public final void k0(final long r13, final int r15, final int r16, long r17, final int r19, final int r20, final int r21, final int r22, boolean r23) {
        if (this.M == false) goto L6;
        m.l("ShootFlySvgaView", "startFlyAnimationDelay return isAnim: " + this.M, new Object[0]);
        return;
    L6:
        this.M = true;
        setScaleX(1.0f);
        setScaleY(1.0f);
        u.Z(this.K);
        if (r23 == false) goto L9;
        f0(r21, r22, r19, r20);
    L9:
        ViewGroup.LayoutParams r0 = getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0;
        int r2 = r15 / 2;
        r1.setMarginStart(r21 - r2);
        r1.topMargin = r22 - r2;
        r1.width = r15;
        r1.height = r15;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        setLayoutParams(r1);
        AnimatorSet r3 = this.L;
        if (r3 == null) goto L12;
        r3.end();
    L12:
        Runnable r11 = new e(this, r13, r15, r16, r19, r20, r21, r22);
        this.K = r11;
        u.X(r11, r17);
    }

    public final void setAnim(boolean r1) {
        this.M = r1;
    }

    public final void setDuration(long r1) {
        this.N = r1;
    }

    public final void setSendToSelf(boolean r1) {
        this.O = r1;
    }
}
