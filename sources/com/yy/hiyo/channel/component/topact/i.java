package com.yy.hiyo.channel.component.topact;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends RecycleImageView {

    @NotNull
    public static final a y = null;

    @NotNull
    private final com.yy.hiyo.wallet.base.revenue.gift.param.c m;

    @NotNull
    private final String n;
    private final int o;
    private final int p;

    @Nullable
    private AnimatorListenerAdapter q;
    private int r;
    private int s;
    private float t;
    private float u;
    private int v;
    private int w;

    @Nullable
    private AnimatorSet x;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            ViewParent r0 = this.a.getParent();
            if (r0 == null) goto L5;
            ViewGroup r1 = (ViewGroup) r0;
            r1.removeView(this.a);
        L5:
            AnimatorListenerAdapter r2 = this.a.getAnimListener();
            if (r2 == null) goto L9;
            r2.onAnimationEnd(r3);
            return;
        }
    }

    public static final class c implements com.yy.base.imageloader.g.f {
        final /* synthetic */ i a;

        c(i r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            AnimatorSet r4 = i.n(this.a);
            if (r4 == null) goto L5;
            Boolean r5 = Boolean.valueOf(r4.isRunning());
        L7:
            if (com.yy.appbase.extension.a.a(r5) == false) goto L11;
            AnimatorSet r6 = i.n(this.a);
            if (r6 == null) goto L11;
            r6.end();
        L11:
            AnimatorSet r7 = i.n(this.a);
            if (r7 == null) goto L14;
            r7.start();
        L14:
            com.yy.weight.extensions.k.Y(this.a);
            return;
        L5:
            r5 = null;
            goto L7
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            m.l("FloatingGiftView", "showObtainAnim, load image failed:" + r3, new Object[0]);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    static {
        y = new a(null);
    }

    public i(@NotNull Context r3, @NotNull com.yy.hiyo.wallet.base.revenue.gift.param.c r4, @NotNull com.yy.hiyo.wallet.base.revenue.gift.param.c r5, @NotNull ViewGroup r6, @NotNull String r7, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "startLocationParam");
        Intrinsics.checkNotNullParameter(r5, "endLocationParam");
        Intrinsics.checkNotNullParameter(r6, "layer");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
        super(r3);
        this.m = r5;
        this.n = r7;
        this.o = r8;
        this.p = r9;
        int r10 = w0.j(r3);
        w0.g(r3);
        ViewGroup.LayoutParams r11 = new ViewGroup.LayoutParams(r8, r9);
        if (e0.i() == false) goto L5;
        int r0 = -(r10 - ((r4.c() + (r4.b() / 2)) + (r8 / 2)));
    L6:
        this.r = r0;
        this.s = (r4.d() + (r4.a() / 2)) - (r9 / 2);
        setTranslationX(this.r);
        setTranslationY(this.s);
        r6.addView(this, r11);
        com.yy.weight.extensions.k.J(this);
        this.t = r5.b() / r8;
        this.u = r5.a() / r9;
        if (e0.i() == false) goto L9;
        int r12 = ((r5.c() + (r5.b() / 2)) - r10) + (r8 / 2);
    L10:
        this.v = r12;
        this.w = (r5.d() + (r5.a() / 2)) - (r9 / 2);
        return;
    L9:
        r12 = (r5.c() + (r5.b() / 2)) - (r8 / 2);
        goto L10
    L5:
        r0 = (r4.c() + (r4.b() / 2)) - (r8 / 2);
        goto L6
    }

    public static final /* synthetic */ AnimatorSet n(i r0) {
        return r0.x;
    }

    private final void o() {
        ObjectAnimator r0 = com.yy.base.ani.g.a(this, View.SCALE_X, new float[]{0.0f, 1.2f});
        ObjectAnimator r2 = com.yy.base.ani.g.a(this, View.SCALE_Y, new float[]{0.0f, 1.2f});
        AnimatorSet r3 = com.yy.base.ani.f.a();
        r3.setDuration(600);
        r3.play(r0).with(r2);
        r3.setInterpolator(new AccelerateInterpolator());
        com.yy.base.ani.a.c(r3, this, "");
        ObjectAnimator r4 = com.yy.base.ani.g.a(this, View.SCALE_X, new float[]{1.2f, 1.0f, 1.0f, 1.0f});
        ObjectAnimator r5 = com.yy.base.ani.g.a(this, View.SCALE_Y, new float[]{1.2f, 1.0f, 1.0f, 1.0f});
        r4.setDuration(400);
        r5.setDuration(400);
        AnimatorSet r6 = com.yy.base.ani.f.a();
        r6.play(r4).with(r5).after(r3);
        r6.setInterpolator(new AccelerateDecelerateInterpolator());
        com.yy.base.ani.a.c(r6, this, "");
        ObjectAnimator r7 = com.yy.base.ani.g.a(this, View.SCALE_X, new float[]{1.0f, this.t});
        ObjectAnimator r8 = com.yy.base.ani.g.a(this, View.SCALE_Y, new float[]{1.0f, this.u});
        ObjectAnimator r9 = com.yy.base.ani.g.a(this, View.TRANSLATION_X, new float[]{this.r, this.v});
        ObjectAnimator r1 = com.yy.base.ani.g.a(this, View.TRANSLATION_Y, new float[]{this.s, this.w});
        AnimatorSet r10 = com.yy.base.ani.f.a();
        r10.setDuration(1000);
        r10.play(r7).with(r8);
        com.yy.base.ani.a.c(r10, this, "");
        r9.setDuration(1000);
        r1.setDuration(1000);
        AnimatorSet r11 = com.yy.base.ani.f.a();
        r11.play(r9).with(r1).with(r10).after(r6);
        this.x = r11;
        com.yy.base.ani.a.c(r11, this, "");
        AnimatorSet r12 = this.x;
        if (r12 == null) goto L6;
        r12.addListener(new b(this));
        return;
    }

    @Nullable
    public final AnimatorListenerAdapter getAnimListener() {
        return this.q;
    }

    @NotNull
    public final com.yy.hiyo.wallet.base.revenue.gift.param.c getEndLocationParam() {
        return this.m;
    }

    public final int getH() {
        return this.p;
    }

    @NotNull
    public final String getUrl() {
        return this.n;
    }

    public final int getW() {
        return this.o;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void p() {
        o();
        com.yy.base.imageloader.g.T(this, this.n, -1, -1, new c(this));
    }

    public final void setAnimListener(@Nullable AnimatorListenerAdapter r1) {
        this.q = r1;
    }
}
