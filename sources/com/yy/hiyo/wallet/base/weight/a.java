package com.yy.hiyo.wallet.base.weight;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a extends YYFrameLayout {

    @NotNull
    public static final C2470a m = null;

    @NotNull
    private ViewGroup a;
    private final boolean b;

    @Nullable
    private ViewGroup.LayoutParams c;
    private int d;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;

    @Nullable
    private AnimatorSet k;

    @NotNull
    private RecycleImageView l;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.weight.a$a, reason: collision with other inner class name */
    public static final class C2470a {
        private C2470a() {
        }

        public /* synthetic */ C2470a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.callback.f {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2, r3);
            com.yy.base.imageloader.g.P(a.gc(this.a), R.drawable.icon_box_circle);
        }
    }

    public static final class c implements Animator.AnimatorListener {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            a.hc(this.a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            a.hc(this.a);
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
        m = new C2470a(null);
    }

    public a(@NotNull Context r2, @NotNull com.yy.hiyo.wallet.base.revenue.gift.param.c r3, @NotNull ViewGroup r4, @NotNull String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "mLayer");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        super(r2);
        this.a = r4;
        this.b = r6;
        if (r6 == false) goto L5;
        CircleImageView r7 = new CircleImageView(r2);
        r7.setBorderColor(-1);
        r7.setBorderWidth(com.yy.appbase.f.a / 10);
        RecycleImageView r8 = r7;
    L6:
        this.l = r8;
        addView(this.l, new ViewGroup.LayoutParams(-1, -1));
        this.d = w0.d(61.0f);
        this.f = w0.d(61.0f);
        this.i = w0.j(r2);
        this.j = w0.g(r2);
        this.c = new ViewGroup.LayoutParams(this.d, this.f);
        int r9 = (r3.c() + (r3.b() / 2)) - (this.d / 2);
        if (e0.i() == false) goto L9;
        r9 = -(this.i - ((r3.c() + (r3.b() / 2)) + (this.d / 2)));
    L9:
        this.g = r9;
        this.h = (r3.d() + (r3.a() / 2)) - (this.f / 2);
        if (StatusBarManager.INSTANCE.isTranslucent() == true) goto L12;
        this.h -= SystemUtils.m(com.yy.base.g.b);
    L12:
        float r10 = 60;
        com.yy.base.imageloader.g.C(this.l, r5, w0.d(r10), w0.d(r10));
        if (e0.i() == false) goto L15;
        float r11 = -((this.i - this.d) / 2);
    L16:
        setTranslationX(r11);
        setTranslationY((this.j - this.f) / 2);
        this.a.addView(this, this.c);
        return;
    L15:
        r11 = (this.i - this.d) / 2;
        goto L16
    L5:
        r8 = new RecycleImageView(r2);
        goto L6
    }

    public /* synthetic */ a(Context r7, com.yy.hiyo.wallet.base.revenue.gift.param.c r8, ViewGroup r9, String r10, boolean r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 16) == 0) goto L5;
        boolean r5 = false;
    L6:
        this(r7, r8, r9, r10, r5);
        return;
    L5:
        r5 = r11;
        goto L6
    }

    public static final /* synthetic */ RecycleImageView gc(a r0) {
        return r0.l;
    }

    public static final /* synthetic */ void hc(a r0) {
        r0.lc();
    }

    private final void jc() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        this.k = r0;
        com.yy.base.ani.a.c(r0, this, "");
        AnimatorSet r1 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r1, this, "");
        r1.setDuration(588);
        r1.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r3 = com.yy.base.ani.g.b(this, "translationX", new float[]{this.g});
        ObjectAnimator r2 = com.yy.base.ani.g.b(this, "translationY", new float[]{this.h});
        r1.play(r3).with(r2).with(com.yy.base.ani.g.b(this, "scaleX", new float[]{1.0f, 0.2f})).with(com.yy.base.ani.g.b(this, "scaleY", new float[]{1.0f, 0.2f}));
        r1.addListener(new b(this));
        AnimatorSet r4 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r4, this, "");
        r4.setDuration(288);
        r4.play(com.yy.base.ani.g.b(this, "scaleX", new float[]{0.2f, 0.7f})).with(com.yy.base.ani.g.b(this, "scaleY", new float[]{0.2f, 0.7f}));
        AnimatorSet r5 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r5, this, "");
        r5.play(com.yy.base.ani.g.b(this, "alpha", new float[]{1.0f, 0.0f}));
        r5.setDuration(208);
        r5.setStartDelay(668);
        AnimatorSet r6 = this.k;
        Intrinsics.e(r6);
        r6.play(r1).before(r4).with(r5);
        AnimatorSet r7 = this.k;
        Intrinsics.e(r7);
        r7.addListener(new c(this));
    }

    private final void lc() {
        if (getParent() != null) goto L5;
    L13:
        setScaleX(1.0f);
        setScaleY(1.0f);
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    @NotNull
    public final ViewGroup getMLayer() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void mc() {
        jc();
        AnimatorSet r0 = this.k;
        Intrinsics.e(r0);
        r0.start();
    }

    public final void setMLayer(@NotNull ViewGroup r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
