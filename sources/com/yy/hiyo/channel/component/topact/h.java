package com.yy.hiyo.channel.component.topact;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends YYFrameLayout {

    @NotNull
    public static final a j = null;

    @NotNull
    private ViewGroup a;

    @Nullable
    private ViewGroup.LayoutParams b;
    private int c;
    private int d;
    private int f;
    private int g;

    @Nullable
    private AnimatorSet h;
    private float i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            h.gc(this.a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            h.gc(this.a);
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
        j = new a(null);
    }

    public h(@NotNull Context r3, @NotNull com.yy.hiyo.wallet.base.revenue.gift.param.c r4, @NotNull com.yy.hiyo.wallet.base.revenue.gift.param.c r5, @NotNull ViewGroup r6, @NotNull String r7, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "startLocationParam");
        Intrinsics.checkNotNullParameter(r5, "endLocationParam");
        Intrinsics.checkNotNullParameter(r6, "mLayer");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
        super(r3);
        this.a = r6;
        this.i = 1.0f;
        RecycleImageView r10 = new RecycleImageView(r3);
        addView(r10, new ViewGroup.LayoutParams(-1, -1));
        this.f = w0.j(r3);
        this.g = w0.g(r3);
        this.b = new ViewGroup.LayoutParams(r8, r9);
        int r11 = r8 / 2;
        int r12 = (r5.c() + (r5.b() / 2)) - r11;
        if (e0.i() == false) goto L5;
        r12 = -(this.f - ((r5.c() + (r5.b() / 2)) + r11));
    L5:
        this.c = r12;
        int r13 = r9 / 2;
        this.d = (r5.d() + (r5.a() / 2)) - r13;
        com.yy.base.imageloader.g.R(r10, r7 + x1.s(60), R.drawable.icon_avatar_default_male);
        if (e0.i() == false) goto L8;
        int r14 = -(this.f - ((r4.c() + (r4.b() / 2)) + r11));
    L9:
        int r15 = (r4.d() + (r4.a() / 2)) - r13;
        setTranslationX(r14);
        setTranslationY(r15);
        this.a.addView(this, this.b);
        return;
    L8:
        r14 = (r4.c() + (r4.b() / 2)) - r11;
        goto L9
    }

    public /* synthetic */ h(Context r10, com.yy.hiyo.wallet.base.revenue.gift.param.c r11, com.yy.hiyo.wallet.base.revenue.gift.param.c r12, ViewGroup r13, String r14, int r15, int r16, int r17, DefaultConstructorMarker r18) {
        if ((r17 & 32) == 0) goto L5;
        int r7 = com.yy.appbase.f.g;
    L7:
        if ((r17 & 64) == 0) goto L9;
        int r8 = com.yy.appbase.f.g;
    L10:
        this(r10, r11, r12, r13, r14, r7, r8);
        return;
    L9:
        r8 = r16;
        goto L10
    L5:
        r7 = r15;
        goto L7
    }

    public static final /* synthetic */ void gc(h r0) {
        r0.jc();
    }

    private final void hc() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        this.h = r0;
        com.yy.base.ani.a.c(r0, this, "");
        AnimatorSet r1 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r1, this, "");
        r1.setDuration(2000);
        r1.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r3 = com.yy.base.ani.g.b(this, "translationX", new float[]{this.c});
        ObjectAnimator r4 = com.yy.base.ani.g.b(this, "translationY", new float[]{this.d});
        r1.play(r3).with(r4).with(com.yy.base.ani.g.b(this, "scaleX", new float[]{1.0f, this.i * 0.6f})).with(com.yy.base.ani.g.b(this, "scaleY", new float[]{1.0f, this.i * 0.6f}));
        AnimatorSet r5 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r5, this, "");
        r5.setDuration(500);
        float r6 = this.i;
        ObjectAnimator r2 = com.yy.base.ani.g.b(this, "scaleX", new float[]{r6 * 0.6f, r6 * 0.3f});
        float r7 = this.i;
        r5.play(r2).with(com.yy.base.ani.g.b(this, "scaleY", new float[]{0.6f * r7, r7 * 0.3f}));
        AnimatorSet r8 = this.h;
        Intrinsics.e(r8);
        r8.play(r5).after(r1);
        AnimatorSet r9 = this.h;
        Intrinsics.e(r9);
        r9.addListener(new b(this));
    }

    private final void jc() {
        this.a.removeView(this);
    }

    @NotNull
    public final ViewGroup getMLayer() {
        return this.a;
    }

    public final float getScale() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void lc() {
        hc();
        AnimatorSet r0 = this.h;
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

    public final void setScale(float r1) {
        this.i = r1;
    }
}
