package com.yy.hiyo.channel.plugins.radio.bubble.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.yy.hiyo.channel.plugins.radio.bubble.widget.a {

    @NotNull
    public static final a v = null;
    private final int q;
    private final int r;
    private final int s;
    private final int t;
    private final int u;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final c a(@Nullable Context r3, @Nullable com.yy.appbase.callback.f r4) {
            int r0 = w0.d(50.0f);
            FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(r0, r0);
            c r2 = new c(r3, r4);
            r2.setLayoutParams(r1);
            return r2;
        }
    }

    static {
        v = new a(null);
    }

    public c(@Nullable Context r1, @Nullable com.yy.appbase.callback.f r2) {
        super(r1, r2);
        this.q = w0.d(20.0f);
        this.r = w0.d(250.0f);
        this.s = w0.d(100.0f);
        this.t = w0.d(100.0f);
        this.u = w0.d(30.0f);
    }

    public static /* synthetic */ void n(PointF r0, PointF r1, PointF r2, PointF r3, PointF r4, c r5, ValueAnimator r6) {
        o(r0, r1, r2, r3, r4, r5, r6);
    }

    private static final void o(PointF r6, PointF r7, PointF r8, PointF r9, PointF r10, c r11, ValueAnimator r12) {
        Intrinsics.checkNotNullParameter(r6, "$p0");
        Intrinsics.checkNotNullParameter(r7, "$p1");
        Intrinsics.checkNotNullParameter(r8, "$p2");
        Intrinsics.checkNotNullParameter(r9, "$p3");
        Intrinsics.checkNotNullParameter(r10, "$p4");
        Intrinsics.checkNotNullParameter(r11, "this$0");
        Intrinsics.checkNotNullParameter(r12, "it");
        Object r13 = r12.getAnimatedValue();
        Intrinsics.f(r13, "null cannot be cast to non-null type kotlin.Float");
        float r14 = ((Float) r13).floatValue();
        PointF r15 = com.yy.hiyo.channel.plugins.radio.bubble.util.a.a(r14, r6, r7, r8, r9, r10);
        r11.setCurPointF(r15);
        if (e0.i() == false) goto L5;
        float r16 = -r15.x;
    L6:
        r11.setTranslationX(r16);
        r11.setTranslationY(r15.y);
        r11.setAlpha(1.0f);
        if (r14 >= 0.035f) goto L10;
        float r17 = r14 * 40;
    L16:
        r11.setScaleX(r17);
        r11.setScaleY(r17);
        return;
    L10:
        if (r14 >= 0.85f) goto L15;
        float r18 = 1.4f - ((r14 - 0.035f) * 30);
        if (r18 >= 1.0f) goto L14;
        r18 = 1.0f;
    L14:
        r17 = Math.max(1.0f, r18);
        goto L16
    L15:
        r17 = 1 - ((r14 - 0.85f) * 4.0f);
        goto L16
    L5:
        r16 = r15.x;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bubble.widget.g
    public void b(@NotNull String r9, @NotNull PointF r10, @NotNull PointF r11, boolean r12) {
        Intrinsics.checkNotNullParameter(r9, "iconUrl");
        Intrinsics.checkNotNullParameter(r10, "startPoint");
        Intrinsics.checkNotNullParameter(r11, "endPoint");
        com.yy.base.imageloader.g.Q(this, r9);
        int r13 = Random.Default.nextInt(this.u) - (this.u / 2);
        final PointF r1 = new PointF(r10.x + this.q, r10.y);
        float r14 = r13;
        float r3 = 4;
        final PointF r2 = new PointF((r10.x - this.r) + r14, (r10.y * 3) / r3);
        final PointF r15 = new PointF((r10.x + this.s) + r14, r10.y / 2);
        final PointF r4 = new PointF(r10.x - this.t, r10.y / r3);
        ViewParent r16 = getParent();
        Intrinsics.f(r16, "null cannot be cast to non-null type android.view.ViewGroup");
        float r17 = ((ViewGroup) r16).getMeasuredWidth() - (this.t / 2);
        ViewParent r0 = getParent();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        final PointF r5 = new PointF(r17, ((ViewGroup) r0).getMeasuredHeight() - (this.t / 2));
        getValueAnimator().setDuration(3000).addUpdateListener(new b(r1, r2, r15, r4, r5, this));
        com.yy.base.ani.a.c(getValueAnimator(), this, "");
        getValueAnimator().start();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bubble.widget.a, com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
