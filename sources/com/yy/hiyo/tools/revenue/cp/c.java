package com.yy.hiyo.tools.revenue.cp;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.f;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends YYFrameLayout {

    @NotNull
    public static final a m = null;

    @NotNull
    private ViewGroup a;
    private final boolean b;

    @NotNull
    private final d.a c;

    @Nullable
    private ViewGroup.LayoutParams d;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;

    @Nullable
    private AnimatorSet l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            c.gc(this.a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            c.gc(this.a);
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

    static {
        m = new a(null);
    }

    public c(@NotNull Context r2, @NotNull com.yy.hiyo.wallet.base.revenue.gift.param.c r3, @NotNull ViewGroup r4, @NotNull String r5, boolean r6, @NotNull d.a r7) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "mLayer");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r7, "listener");
        super(r2);
        this.a = r4;
        this.b = r6;
        this.c = r7;
        if (r6 == false) goto L5;
        CircleImageView r8 = new CircleImageView(r2);
        r8.setBorderColor(-1);
        r8.setBorderWidth(f.a / 10);
        ImageView r9 = r8;
    L6:
        addView(r9, new ViewGroup.LayoutParams(-1, -1));
        this.f = w0.d(61.0f);
        this.g = w0.d(61.0f);
        this.j = w0.j(r2);
        this.k = w0.g(r2);
        this.d = new ViewGroup.LayoutParams(this.f, this.g);
        int r10 = (r3.c() + (r3.b() / 2)) - (this.f / 2);
        if (e0.i() == false) goto L9;
        r10 = -(this.j - ((r3.c() + (r3.b() / 2)) + (this.f / 2)));
    L9:
        this.h = r10;
        this.i = (r3.d() + (r3.a() / 2)) - (this.g / 2);
        g.R(r9, r5 + x1.s(60), R.drawable.icon_avatar_default_male);
        if (e0.i() == false) goto L12;
        float r11 = -((this.j - this.f) / 2);
    L13:
        setTranslationX(r11);
        setTranslationY((this.k - this.g) / 2);
        this.a.addView(this, this.d);
        return;
    L12:
        r11 = (this.j - this.f) / 2;
        goto L13
    L5:
        r9 = new RecycleImageView(r2);
        goto L6
    }

    public static final /* synthetic */ void gc(c r0) {
        r0.jc();
    }

    private final void hc() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        this.l = r0;
        com.yy.base.ani.a.c(r0, this, "");
        AnimatorSet r1 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r1, this, "");
        r1.setDuration(2000);
        r1.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r5 = com.yy.base.ani.g.b(this, "translationX", new float[]{this.h});
        ObjectAnimator r4 = com.yy.base.ani.g.b(this, "translationY", new float[]{this.i});
        r1.play(r5).with(r4).with(com.yy.base.ani.g.b(this, "scaleX", new float[]{1.0f, 0.6f})).with(com.yy.base.ani.g.b(this, "scaleY", new float[]{1.0f, 0.6f}));
        AnimatorSet r6 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r6.setDuration(2000);
        r6.play(com.yy.base.ani.g.b(this, "scaleX", new float[]{0.6f, 0.3f})).with(com.yy.base.ani.g.b(this, "scaleY", new float[]{0.6f, 0.3f}));
        AnimatorSet r2 = this.l;
        Intrinsics.e(r2);
        r2.play(r6).after(r1);
        AnimatorSet r3 = this.l;
        Intrinsics.e(r3);
        r3.addListener(new b(this));
    }

    private final void jc() {
        this.c.a();
        this.a.removeView(this);
        setScaleX(1.0f);
        setScaleY(1.0f);
    }

    @NotNull
    public final d.a getListener() {
        return this.c;
    }

    @NotNull
    public final ViewGroup getMLayer() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void lc() {
        hc();
        AnimatorSet r0 = this.l;
        Intrinsics.e(r0);
        r0.start();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void setMLayer(@NotNull ViewGroup r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
