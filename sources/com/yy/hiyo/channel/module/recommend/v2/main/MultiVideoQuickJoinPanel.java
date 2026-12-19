package com.yy.hiyo.channel.module.recommend.v2.main;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import androidx.core.view.ViewCompat;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.module.recommend.databinding.a2;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MultiVideoQuickJoinPanel extends YYConstraintLayout {

    @NotNull
    public static final a m = null;

    @NotNull
    private final a2 d;
    private boolean f;
    private boolean g;

    @NotNull
    private SVGADynamicEntity h;

    @Nullable
    private com.opensource.svgaplayer.z i;

    @Nullable
    private a0 j;
    private final ObjectAnimator k;
    private final ObjectAnimator l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ MultiVideoQuickJoinPanel a;

        b(MultiVideoQuickJoinPanel r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            this.a.setPlayAnimation(false);
            this.a.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            this.a.setPlayAnimation(true);
        }
    }

    public static final class c implements Animation.AnimationListener {
        final /* synthetic */ MultiVideoQuickJoinPanel a;

        c(MultiVideoQuickJoinPanel r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r3) {
            MultiVideoQuickJoinPanel.r3(this.a).c.setVisibility(8);
            com.yy.base.logger.m.l("MultiVideoQuickJoinPanel", "playHideAnim onAnimationEnd", new Object[0]);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r1) {
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ MultiVideoQuickJoinPanel a;

        d(MultiVideoQuickJoinPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            com.yy.base.logger.m.d("MultiVideoQuickJoinPanel", "loadSvga err " + r3, new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r4) {
            com.yy.base.logger.m.l("MultiVideoQuickJoinPanel", "loadSvga success", new Object[0]);
            this.a.setSvgaVideoEntity(r4);
            MultiVideoQuickJoinPanel.s3(this.a);
        }
    }

    public static final class e implements Animator.AnimatorListener {
        final /* synthetic */ MultiVideoQuickJoinPanel a;

        e(MultiVideoQuickJoinPanel r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            this.a.setPlayAnimation(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            this.a.setVisibility(0);
            this.a.setPlayAnimation(true);
        }
    }

    static {
        m = new a(null);
    }

    public MultiVideoQuickJoinPanel(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "cxt");
        this(r2, r3, 0);
    }

    public MultiVideoQuickJoinPanel(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "cxt");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        a2 r8 = a2.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…oinPanelBinding::inflate)");
        this.d = r8;
        this.h = new SVGADynamicEntity();
        ObjectAnimator r9 = com.yy.base.ani.g.a(this, ViewGroup.ALPHA, new float[]{0.0f, 1.0f});
        r9.setDuration(800);
        r9.addListener(new e(this));
        this.k = r9;
        ObjectAnimator r10 = com.yy.base.ani.g.a(this, ViewGroup.ALPHA, new float[]{1.0f, 0.0f});
        r10.setDuration(800);
        r10.addListener(new b(this));
        this.l = r10;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = a2.b(r11, this);
        goto L7
    }

    private final void B3() {
        if (this.i != null) goto L5;
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.d.c;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.module.recommend.v.x;
        Intrinsics.checkNotNullExpressionValue(r2, "multi_video_quick_join_head");
        r0.k(r1, r2, new d(this));
        return;
    L5:
        v3();
    }

    private final void C3() {
        ObjectAnimator r0 = com.yy.base.ani.g.a(this.d.b, View.SCALE_X, new float[]{0.0f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.a(this.d.b, View.SCALE_Y, new float[]{0.0f, 1.0f});
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, this, "");
        r2.setDuration(300);
        r2.play(r0).with(r1);
        r2.start();
    }

    public static final /* synthetic */ a2 r3(MultiVideoQuickJoinPanel r0) {
        return r0.d;
    }

    public static final /* synthetic */ void s3(MultiVideoQuickJoinPanel r0) {
        r0.v3();
    }

    public static final /* synthetic */ void t3(MultiVideoQuickJoinPanel r0, List r1) {
        r0.w3(r1);
    }

    private final void v3() {
        this.d.c.setVisibility(0);
        this.d.c.x(this.i, this.h);
        this.d.c.A();
        z3();
        a0 r0 = this.j;
        if (r0 == null) goto L6;
        r0.e();
        return;
    }

    private final void w3(List<Bitmap> r9) {
        if (ViewCompat.a0(this) == true) goto L5;
        return;
    L5:
        if ((!r9.isEmpty()) == false) goto L15;
        this.h = new SVGADynamicEntity();
        int r0 = r9.size();
        if (r0 != 1) goto L9;
        this.h.n(r9.get(0), "img_322");
        return;
    L9:
        if (r0 == 2) goto L11;
        this.h.n(r9.get(0), "img_322");
        this.h.n(r9.get(1), "img_324");
        this.h.n(r9.get(2), "img_326");
        return;
    L11:
        this.h.n(r9.get(0), "img_322");
        this.h.n(r9.get(1), "img_324");
        return;
    }

    private final void y3() {
        ScaleAnimation r9 = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        r9.setDuration(300);
        r9.setAnimationListener(new c(this));
        this.d.c.startAnimation(r9);
        C3();
    }

    private final void z3() {
        ObjectAnimator r0 = com.yy.base.ani.g.a(this.d.b, View.SCALE_X, new float[]{1.0f, 0.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.a(this.d.b, View.SCALE_Y, new float[]{1.0f, 0.0f});
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, this, "");
        r2.setDuration(300);
        r2.play(r0).with(r1);
        r2.start();
    }

    @NotNull
    public final SVGADynamicEntity getEntity() {
        return this.h;
    }

    @Nullable
    public final com.opensource.svgaplayer.z getSvgaVideoEntity() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hide() {
        if (this.l.isRunning() == false) goto L5;
        return;
    L5:
        if (this.l.isStarted() == true) goto L10;
        this.k.cancel();
        this.l.start();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a0 r0 = this.j;
        if (r0 == null) goto L7;
        r0.f(null);
        return;
    }

    public final void setEntity(@NotNull SVGADynamicEntity r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void setPlayAnimation(boolean r1) {
        this.g = r1;
    }

    public final void setShowHead(boolean r1) {
        this.f = r1;
    }

    public final void setShowMode(boolean r4) {
        if (getVisibility() != 8) goto L5;
        return;
    L5:
        if (this.g == false) goto L7;
        return;
    L7:
        if (r4 == this.f) goto L17;
        com.yy.base.logger.m.l("MultiVideoQuickJoinPanel", "setShowMode showHead: " + r4 + ", isPlayAnimation: " + this.g + ", isShowHead: " + this.f, new Object[0]);
        this.f = r4;
        if (r4 == false) goto L12;
        B3();
        return;
    L12:
        y3();
        return;
    }

    public final void setSvgaVideoEntity(@Nullable com.opensource.svgaplayer.z r1) {
        this.i = r1;
    }

    public final void show() {
        if (this.k.isRunning() == false) goto L5;
        return;
    L5:
        if (this.k.isStarted() == true) goto L10;
        this.l.cancel();
        this.k.start();
        return;
    }

    public final void u3() {
        setVisibility(4);
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        a0 r0 = new a0(r1);
        r0.f(new MultiVideoQuickJoinPanel$initialize$1$1(this));
        this.j = r0;
        r0.b();
    }
}
