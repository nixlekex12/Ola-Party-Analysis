package com.yy.hiyo.wallet.prop.gift.ui.svgaflymic;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.base.ani.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends YYConstraintLayout {

    @NotNull
    public static final b t = null;

    @NotNull
    private final com.yy.hiyo.wallet.prop.gift.ui.svgaflymic.d<f> d;

    @NotNull
    private final String f;
    private final boolean g;

    @NotNull
    private final e h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private float o;

    @NotNull
    private final YYTextView p;

    @NotNull
    private final YYSvgaImageView q;
    private final int r;
    private final int s;

    public static final class a implements com.opensource.svgaplayer.e {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            this.a.getFlyMicCallback().f(this.a);
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            m.e("BigEffectView", r2);
            this.a.getFlyMicCallback().f(this.a);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r5) {
            Intrinsics.checkNotNullParameter(r5, "entity");
            AnimatorSet r0 = f.r3(this.a);
            if (r0 != null) goto L11;
            YYSvgaImageView r6 = f.t3(this.a);
            if (r6 == null) goto L7;
            r6.A();
        L7:
            this.a.getFlyMicCallback().a(this.a);
            AnimatorSet r7 = f.s3(this.a);
            if (r7 == null) goto L19;
            r7.start();
            return;
        L19:
            return;
        L11:
            h r2 = new h(r5, new SVGADynamicEntity());
            YYSvgaImageView r8 = f.t3(this.a);
            if (r8 == null) goto L14;
            r8.setImageDrawable(r2);
        L14:
            YYSvgaImageView r9 = f.t3(this.a);
            if (r9 == null) goto L17;
            r9.H(0.0d, false);
        L17:
            r0.start();
        }
    }

    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ f a;

        d(f r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            m.l("SvgaFlyMicView", "onAnimationEnd", new Object[0]);
            f.t3(this.a).A();
            this.a.getFlyMicCallback().a(this.a);
            AnimatorSet r4 = f.s3(this.a);
            if (r4 == null) goto L6;
            r4.start();
            return;
        }
    }

    static {
        t = new b(null);
    }

    public f(@NotNull Context r5, @NotNull com.yy.hiyo.wallet.prop.gift.ui.svgaflymic.d<f> r6, @NotNull FacePoint r7, @NotNull FacePoint r8, @NotNull String r9, int r10, boolean r11, @NotNull e r12) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "flyMicCallback");
        Intrinsics.checkNotNullParameter(r7, "sendPoint");
        Intrinsics.checkNotNullParameter(r8, "recvPoint");
        Intrinsics.checkNotNullParameter(r9, "giftIcon");
        Intrinsics.checkNotNullParameter(r12, "flyMicInfo");
        super(r5);
        this.d = r6;
        this.f = r9;
        this.g = r11;
        this.h = r12;
        LayoutInflater.from(r5).inflate(R.layout.layout_svga_fly_mic_view, this);
        if (r7.getWidth() <= 0) goto L5;
        int r13 = (int) (((double) r7.getWidth()) * 1.5d);
    L6:
        this.r = r13;
        if (r8.getWidth() <= 0) goto L9;
        int r14 = (int) (((double) r8.getWidth()) * 1.5d);
    L10:
        this.s = r14;
        View r15 = findViewById(R.id.tv_combo);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById<YYTextView>(R.id.tv_combo)");
        YYTextView r16 = (YYTextView) r15;
        this.p = r16;
        View r17 = findViewById(R.id.fly_img);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById<YYSvgaImageView>(R.id.fly_img)");
        YYSvgaImageView r18 = (YYSvgaImageView) r17;
        this.q = r18;
        r18.setLoops(1);
        this.n = w0.g(r5);
        this.m = w0.j(r5);
        this.j = ((Point) r8).x + v3(r8, r12);
        this.k = ((Point) r8).y + v3(r8, r12);
        this.l = ((Point) r7).x;
        this.i = ((Point) r7).y;
        setLayoutParams(new FrameLayout.LayoutParams(r13, r13));
        ViewGroup.LayoutParams r19 = getLayoutParams();
        Intrinsics.f(r19, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r20 = (FrameLayout.LayoutParams) r19;
        r20.setMarginStart(this.l - (r13 / 2));
        r20.topMargin = this.i - (r13 / 2);
        r18.setCallback(new a(this));
        if (r10 > 1) goto L13;
        return;
    L13:
        if (r8.getWidth() <= 0) goto L15;
        int r21 = (int) (((double) r8.getWidth()) * 0.3d);
    L17:
        if (r21 <= 49) goto L19;
        r21 = 49;
    L21:
        m.l("SvgaFlyMicView", "textSize " + r21, new Object[0]);
        r16.setText(com.yy.hiyo.wallet.prop.gift.utils.b.a.c(String.valueOf(r10), 4, r21, (int) (((double) r21) * 1.34d)));
        return;
    L19:
        if (r21 >= 25) goto L21;
        r21 = 25;
        goto L21
    L15:
        r21 = 39;
        goto L17
    L9:
        r14 = w0.d(80.0f);
        goto L10
    L5:
        r13 = w0.d(80.0f);
        goto L6
    }

    private final AnimatorSet getAnim() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this, "");
        this.o = -com.yy.appbase.f.h;
        ObjectAnimator r1 = g.d(this.q, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(ViewGroup.SCALE_X, new float[]{1.0f, 1.2f, 1.0f}), PropertyValuesHolder.ofFloat(ViewGroup.SCALE_Y, new float[]{1.0f, 1.2f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r1, "ofPropertyValuesHolder(\n…, 1f, 1.2f, 1f)\n        )");
        ObjectAnimator r3 = g.d(this.q, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(ViewGroup.ALPHA, new float[]{0.0f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r3, "ofPropertyValuesHolder(\n…(ALPHA, 0f, 1f)\n        )");
        int r4 = this.j - this.l;
        if (e0.i() == false) goto L5;
        r4 = -r4;
    L5:
        int r8 = this.k - this.i;
        if (r4 != 0) goto L10;
        if (r8 != 0) goto L10;
        return null;
    L10:
        ObjectAnimator r2 = g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{r4}), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{r8}), PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{this.s / this.r}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{this.s / this.r})});
        Intrinsics.checkNotNullExpressionValue(r2, "ofPropertyValuesHolder(\n…idth.toFloat())\n        )");
        r1.setDuration(600);
        r2.setDuration(400);
        r3.setDuration(200);
        r2.setStartDelay(200);
        r0.play(r2).with(r1).with(r3);
        r0.addListener(new d(this));
        return r0;
    }

    private final AnimatorSet getComboAnim() {
        if (this.p != null) goto L6;
        return null;
    L6:
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this, "");
        ObjectAnimator r1 = g.d(this.p, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(ViewGroup.SCALE_X, new float[]{0.8f, 1.2f, 1.0f}), PropertyValuesHolder.ofFloat(ViewGroup.SCALE_Y, new float[]{0.8f, 1.2f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r1, "ofPropertyValuesHolder(\n…0.8f, 1.2f, 1f)\n        )");
        ObjectAnimator r2 = g.d(this.p, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(ViewGroup.ALPHA, new float[]{0.0f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r2, "ofPropertyValuesHolder(\n…(ALPHA, 0f, 1f)\n        )");
        r1.setDuration(550);
        r2.setDuration(200);
        r0.play(r1).with(r2);
        YYTextView r3 = this.p;
        r3.setPivotY(r3.getMeasuredHeight());
        this.p.setPivotX(0.0f);
        return r0;
    }

    public static final /* synthetic */ AnimatorSet r3(f r0) {
        return r0.getAnim();
    }

    public static final /* synthetic */ AnimatorSet s3(f r0) {
        return r0.getComboAnim();
    }

    public static final /* synthetic */ YYSvgaImageView t3(f r0) {
        return r0.q;
    }

    private final int v3(FacePoint r5, e r6) {
        i r0 = r6.a().o();
        if (r0 == null) goto L5;
        int r1 = r0.b();
    L7:
        if (r1 > 1) goto L9;
        return 0;
    L9:
        GiftItemInfo r7 = r6.a().p();
        if (r7 == null) goto L17;
        GiftItemInfo.SvgaFlyConfig r8 = r7.getSvgaFlyConfig();
        if (r8 == null) goto L17;
        if (r8.isJitter() == false) goto L17;
        return (int) ((Math.random() * ((double) r5.getWidth())) - (((double) r5.getWidth()) * 0.5d));
    L17:
        return 0;
    L5:
        r1 = 0;
        goto L7
    }

    @NotNull
    public final com.yy.hiyo.wallet.prop.gift.ui.svgaflymic.d<f> getFlyMicCallback() {
        return this.d;
    }

    @NotNull
    public final e getFlyMicInfo() {
        return this.h;
    }

    @NotNull
    public final String getGiftIcon() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final boolean getWithOutAudio() {
        return this.g;
    }

    public final void u3() {
        com.yy.appbase.resource.file.e r9 = new com.yy.appbase.resource.file.e(this.f, "", null, -1, null, 16, null);
        ResPersistUtils.m(this.q, ResPersistUtils.Dir.GIFT_SVGA, r9, new c(this), this.g);
    }
}
