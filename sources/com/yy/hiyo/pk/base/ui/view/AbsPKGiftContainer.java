package com.yy.hiyo.pk.base.ui.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.ani.f;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.pk.base.gift.PkGiftActionType;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbsPKGiftContainer extends YYConstraintLayout {
    private int d;
    private int f;
    private final int g;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ boolean a;
        final /* synthetic */ AbsPKGiftContainer b;
        final /* synthetic */ YYTextView c;
        final /* synthetic */ YYTextView d;
        final /* synthetic */ float e;
        final /* synthetic */ SVGAImageView f;

        a(boolean r1, AbsPKGiftContainer r2, YYTextView r3, YYTextView r4, float r5, SVGAImageView r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            if (this.a == false) goto L8;
            if (this.b.getCurLeftGiftType() == PkGiftActionType.ACTION_TYPE_REDUCTION.getValue()) goto L8;
            return;
        L8:
            if (this.a == false) goto L10;
        L12:
            if (r4 == null) goto L14;
            this.f.A();
        L14:
            AbsPKGiftContainer.s3(this.b, this.c, this.d, this.e);
            return;
        L10:
            if (this.b.getCurRightGiftType() == PkGiftActionType.ACTION_TYPE_REDUCTION.getValue()) goto L12;
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SVGAImageView a;

        b(SVGAImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            m.l("PKGiftContainer", "onShowRightAddBgSvga onFailed", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r1) {
            this.a.A();
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ d b;
        final /* synthetic */ int c;
        final /* synthetic */ AbsPKGiftContainer d;

        c(SVGAImageView r1, d r2, int r3, AbsPKGiftContainer r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            m.l("PKGiftContainer", "onShowFreezeBgSvga onFailed", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r5) {
            this.a.setCallback(this.b);
            int r0 = this.c;
            if (r0 == (-1)) goto L11;
            BitmapDrawable r1 = g.j(r0, new com.yy.base.imageloader.d(AbsPKGiftContainer.r3(this.d), AbsPKGiftContainer.r3(this.d)));
            if (r1 == null) goto L7;
            Bitmap r2 = r1.getBitmap();
        L8:
            if (r5 == null) goto L13;
            if (r2 == null) goto L14;
            SVGADynamicEntity r3 = new SVGADynamicEntity();
            r3.n(r2, "yuyin");
            this.a.x(r5, r3);
            goto L11
        L14:
            return;
        L13:
            return;
        L7:
            r2 = null;
        L11:
            this.a.A();
        }
    }

    public static final class d implements com.opensource.svgaplayer.e {
        final /* synthetic */ Function1<Boolean, Unit> a;
        final /* synthetic */ boolean b;
        final /* synthetic */ SVGAImageView c;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super Boolean, Unit> r1, boolean r2, SVGAImageView r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            this.a.invoke(Boolean.valueOf(this.b));
            this.c.setCallback(null);
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class e implements Animator.AnimatorListener {
        final /* synthetic */ YYTextView a;
        final /* synthetic */ YYTextView b;

        e(YYTextView r1, YYTextView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            k.E(this.a);
            k.E(this.b);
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

    public AbsPKGiftContainer(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        PkGiftActionType r3 = PkGiftActionType.ACTION_TYPE_NONE;
        this.d = r3.getValue();
        this.f = r3.getValue();
        this.g = CommonExtensionsKt.d(100).intValue();
    }

    public static /* synthetic */ void B3(AbsPKGiftContainer r6, SVGAImageView r7, com.yy.hiyo.dyres.inner.d r8, boolean r9, int r10, Function1 r11, int r12, Object r13) {
        if (r13 != null) goto L10;
        if ((r12 & 8) == 0) goto L6;
        int r4 = -1;
    L7:
        r6.z3(r7, r8, r9, r4, r11);
        return;
    L6:
        r4 = r10;
        goto L7
    L10:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startGiftSvga");
    }

    private final void C3(YYTextView r11, YYTextView r12, float r13) {
        r11.clearAnimation();
        StringBuilder r0 = new StringBuilder();
        r0.append('-');
        r0.append(r13);
        r11.setText(r0.toString());
        k.Y(r11);
        r12.clearAnimation();
        StringBuilder r1 = new StringBuilder();
        r1.append('-');
        r1.append(r13);
        r12.setText(r1.toString());
        k.Y(r12);
        ObjectAnimator r2 = com.yy.base.ani.g.d(r11, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{2.5f, 0.8f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{2.5f, 0.8f}), PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 1.0f})}).setDuration(200);
        Intrinsics.checkNotNullExpressionValue(r2, "ofPropertyValuesHolder(v…       .setDuration(200L)");
        ObjectAnimator r3 = com.yy.base.ani.g.a(r11, View.ALPHA, new float[]{0.8f, 1.0f}).setDuration(200);
        Intrinsics.checkNotNullExpressionValue(r3, "ofFloat(view,\n          …       .setDuration(200L)");
        r3.setStartDelay(200);
        ObjectAnimator r7 = com.yy.base.ani.g.d(r12, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{0.8f, 2.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{0.8f, 2.0f}), PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f})}).setDuration(600);
        Intrinsics.checkNotNullExpressionValue(r7, "ofPropertyValuesHolder(s…       .setDuration(600L)");
        r7.setStartDelay(200);
        ObjectAnimator r5 = com.yy.base.ani.g.a(r11, View.ALPHA, new float[]{1.0f, 0.0f}).setDuration(400);
        Intrinsics.checkNotNullExpressionValue(r5, "ofFloat(view,\n          …       .setDuration(400L)");
        r5.setStartDelay(1600);
        AnimatorSet r6 = f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r6.addListener(new e(r11, r12));
        r6.playTogether(new Animator[]{r2, r3, r7, r5});
        r6.start();
    }

    public static final /* synthetic */ int r3(AbsPKGiftContainer r0) {
        return r0.g;
    }

    public static final /* synthetic */ void s3(AbsPKGiftContainer r0, YYTextView r1, YYTextView r2, float r3) {
        r0.C3(r1, r2, r3);
    }

    protected final int getCurLeftGiftType() {
        return this.d;
    }

    protected final int getCurRightGiftType() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected final void setCurLeftGiftType(int r1) {
        this.d = r1;
    }

    protected final void setCurRightGiftType(int r1) {
        this.f = r1;
    }

    protected final void t3(@NotNull final SVGAImageView r8, @NotNull SVGAImageView r9, @NotNull com.yy.hiyo.dyres.inner.d r10, int r11, boolean r12, @NotNull final Function0<Unit> r13) {
        Intrinsics.checkNotNullParameter(r8, "bgView");
        Intrinsics.checkNotNullParameter(r9, "giftView");
        Intrinsics.checkNotNullParameter(r10, "giftResource");
        Intrinsics.checkNotNullParameter(r13, "callback");
        if (com.yy.base.g.e != 1) goto L7;
        m.l("PKGiftContainer", "onShowFreezeBgSvga return PHONE_LOW", new Object[0]);
        return;
    L7:
        if (r8.m() == false) goto L9;
        r8.I();
    L9:
        z3(r9, r10, r12, r11, new AbsPKGiftContainer$onShowFreezeBgSvga$1(r13, r8));
    }

    protected final void u3(@NotNull final SVGAImageView r9, @NotNull SVGAImageView r10, @NotNull final com.yy.hiyo.dyres.inner.d r11, @NotNull com.yy.hiyo.dyres.inner.d r12, @NotNull final Function0<Unit> r13) {
        Intrinsics.checkNotNullParameter(r9, "bgView");
        Intrinsics.checkNotNullParameter(r10, "giftView");
        Intrinsics.checkNotNullParameter(r11, "bgDResource");
        Intrinsics.checkNotNullParameter(r12, "giftResource");
        Intrinsics.checkNotNullParameter(r13, "callback");
        if (com.yy.base.g.e != 1) goto L6;
        m.l("PKGiftContainer", "onShowLeftAddBgSvga return PHONE_LOW", new Object[0]);
        return;
    L6:
        B3(this, r10, r12, true, 0, new AbsPKGiftContainer$onShowLeftAddBgSvga$1(r13, r9, r11), 8, null);
    }

    protected final void v3(boolean r13, float r14, int r15, @NotNull final SVGAImageView r16, @NotNull SVGAImageView r17, @NotNull com.yy.hiyo.dyres.inner.d r18, @NotNull YYTextView r19, @NotNull YYTextView r20) {
        Intrinsics.checkNotNullParameter(r16, "bgView");
        Intrinsics.checkNotNullParameter(r17, "giftView");
        Intrinsics.checkNotNullParameter(r18, "giftResource");
        Intrinsics.checkNotNullParameter(r19, "textView");
        Intrinsics.checkNotNullParameter(r20, "shadowTextView");
        if (com.yy.base.g.e != 1) goto L6;
        m.l("PKGiftContainer", "onShowReduceBgSvga return PHONE_LOW", new Object[0]);
        return;
    L6:
        m.l("PKGiftContainer", "onShowReduceBgSvga:" + r13 + ", value:" + r14, new Object[0]);
        k.Y(r16);
        final a r11 = new a(r13, this, r19, r20, r14, r16);
        z3(r17, r18, r13, r15, new AbsPKGiftContainer$onShowReduceBgSvga$1(r16, r11));
    }

    protected final void w3(@NotNull SVGAImageView r3, @NotNull com.yy.hiyo.dyres.inner.d r4) {
        Intrinsics.checkNotNullParameter(r3, "bgView");
        Intrinsics.checkNotNullParameter(r4, "pkGiftRightBg");
        if (com.yy.base.g.e != 1) goto L6;
        m.l("PKGiftContainer", "onShowRightAddBgSvga return PHONE_LOW", new Object[0]);
        return;
    L6:
        k.Y(r3);
        DyResLoader.a.k(r3, r4, new b(r3));
    }

    protected final void y3(@NotNull final SVGAImageView r10, @NotNull SVGAImageView r11, @NotNull com.yy.hiyo.dyres.inner.d r12, int r13, final boolean r14, @NotNull final Function0<Unit> r15) {
        Intrinsics.checkNotNullParameter(r10, "bgView");
        Intrinsics.checkNotNullParameter(r11, "giftView");
        Intrinsics.checkNotNullParameter(r12, "giftResource");
        Intrinsics.checkNotNullParameter(r15, "callback");
        if (com.yy.base.g.e != 1) goto L6;
        m.l("PKGiftContainer", "onShowThawGift return PHONE_LOW", new Object[0]);
        return;
    L6:
        m.l("PKGiftContainer", "onShowThawGift:" + r14, new Object[0]);
        z3(r11, r12, r14, r13, new AbsPKGiftContainer$onShowThawGift$1(r15, r10, r14, this));
    }

    protected final void z3(@NotNull SVGAImageView r2, @NotNull com.yy.hiyo.dyres.inner.d r3, boolean r4, int r5, @NotNull Function1<? super Boolean, Unit> r6) {
        Intrinsics.checkNotNullParameter(r2, "giftView");
        Intrinsics.checkNotNullParameter(r3, "giftResource");
        Intrinsics.checkNotNullParameter(r6, "onEnd");
        c r7 = new c(r2, new d(r6, r4, r2), r5, this);
        DyResLoader.a.k(r2, r3, r7);
    }
}
