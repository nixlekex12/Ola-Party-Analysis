package com.yy.hiyo.channel.plugins.radio.bubble.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.google.android.gms.location.LocationRequest;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class f extends com.yy.hiyo.channel.plugins.radio.bubble.widget.a {

    @NotNull
    public static final a r = null;
    private long q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final f a(@Nullable Context r3, @Nullable com.yy.appbase.callback.f r4) {
            int r0 = com.scwang.smartrefresh.layout.util.b.b(40.0f);
            FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(r0, r0);
            f r2 = new f(r3, r4);
            r2.setLayoutParams(r1);
            return r2;
        }
    }

    static {
        r = new a(null);
    }

    public f(@Nullable Context r1, @Nullable com.yy.appbase.callback.f r2) {
        super(r1, r2);
    }

    public static /* synthetic */ void n(PointF[] r0, f r1, ValueAnimator r2) {
        p(r0, r1, r2);
    }

    private final PointF[] o(boolean r13) {
        int r0 = Random.Default.nextInt(5);
        int r2 = (a1.f().e() * 3) / 5;
        int r4 = CommonExtensionsKt.d(50).intValue();
        if (r13 == false) goto L5;
        int r14 = SystemUtils.m(getContext());
    L6:
        PointF r6 = new PointF((a1.f().m() - CommonExtensionsKt.d(50).intValue()) - r4, (a1.f().e() - CommonExtensionsKt.d(70).intValue()) + r14);
        if (r0 == 0) goto L19;
        if (r0 == 1) goto L25;
        if (r0 == 2) goto L24;
        if (r0 == 3) goto L23;
        if (r0 == 4) goto L22;
        return new PointF[]{new PointF(r6.x + r4, r6.y), new PointF(r6.x + CommonExtensionsKt.d(95).floatValue(), r6.y - ((r2 * 450) / 1200)), new PointF(r6.x + CommonExtensionsKt.d(55).floatValue(), r6.y - ((r2 * 1010) / 1200)), new PointF(r6.x + CommonExtensionsKt.d(62).floatValue(), r6.y - r2)};
    L22:
        return new PointF[]{new PointF(r6.x + r4, r6.y), new PointF(r6.x + CommonExtensionsKt.d(95).floatValue(), r6.y - ((r2 * 450) / 1200)), new PointF(r6.x + CommonExtensionsKt.d(55).floatValue(), r6.y - ((r2 * 1010) / 1200)), new PointF(r6.x + CommonExtensionsKt.d(62).floatValue(), r6.y - r2)};
    L23:
        return new PointF[]{new PointF(r6.x + r4, r6.y), new PointF(r6.x, r6.y - ((r2 * 370) / 1200)), new PointF(r6.x + CommonExtensionsKt.d(90).floatValue(), r6.y - ((r2 * 720) / 1200)), new PointF(r6.x + CommonExtensionsKt.d(42).floatValue(), r6.y - ((r2 * 1150) / 1200))};
    L24:
        return new PointF[]{new PointF(r6.x + r4, r6.y), new PointF(r6.x + CommonExtensionsKt.d(35).floatValue(), r6.y - ((r2 * 370) / 1200)), new PointF(r6.x + CommonExtensionsKt.d(25).floatValue(), r6.y - ((r2 * 880) / 1200)), new PointF(r6.x + CommonExtensionsKt.d(55).floatValue(), r6.y - r2)};
    L25:
        return new PointF[]{new PointF(r6.x + r4, r6.y), new PointF(r6.x + CommonExtensionsKt.d(Integer.valueOf(LocationRequest.PRIORITY_NO_POWER)).floatValue(), r6.y - ((r2 * 490) / 1200)), new PointF(r6.x, r6.y - ((r2 * 820) / 1200)), new PointF(r6.x + CommonExtensionsKt.d(60).floatValue(), r6.y - r2)};
    L19:
        float r5 = r4;
        return new PointF[]{new PointF(r6.x + r5, r6.y), new PointF(r6.x, r6.y - ((r2 * 500) / 1200)), new PointF(r6.x + CommonExtensionsKt.d(110).floatValue(), r6.y - ((r2 * 790) / 1200)), new PointF(r6.x + r5, r6.y - r2)};
    L5:
        r14 = 0;
        goto L6
    }

    private static final void p(PointF[] r4, f r5, ValueAnimator r6) {
        Intrinsics.checkNotNullParameter(r4, "$bezierPoint");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "it");
        Object r7 = r6.getAnimatedValue();
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Float");
        float r8 = ((Float) r7).floatValue();
        PointF r9 = com.yy.hiyo.channel.plugins.radio.bubble.util.a.b(r8, r4[0], r4[1], r4[2], r4[3]);
        r5.setCurPointF(r9);
        Intrinsics.checkNotNullExpressionValue(r9, "point");
        r5.q(r8, r9);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bubble.widget.g
    public void b(@NotNull String r2, @NotNull PointF r3, @NotNull PointF r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "iconUrl");
        Intrinsics.checkNotNullParameter(r3, "startPoint");
        Intrinsics.checkNotNullParameter(r4, "endPoint");
        com.yy.base.imageloader.g.Q(this, r2);
        final PointF[] r6 = o(r5);
        getValueAnimator().setDuration(2500).addUpdateListener(new e(r6, this));
        getValueAnimator().setInterpolator(new DecelerateInterpolator(0.5f));
        com.yy.base.ani.a.c(getValueAnimator(), this, "");
        getValueAnimator().start();
        this.q = System.currentTimeMillis();
    }

    public final long getStartTime() {
        return this.q;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bubble.widget.a, com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected void q(float r5, @NotNull PointF r6) {
        Intrinsics.checkNotNullParameter(r6, "point");
        if (e0.i() == false) goto L5;
        float r0 = -r6.x;
    L6:
        setTranslationX(r0);
        setTranslationY(r6.y);
        float r1 = 1.0f;
        if (r5 >= 0.128f) goto L10;
        float r7 = 1.0f;
    L13:
        setAlpha(r7);
        if (r5 >= 0.02f) goto L17;
        r1 = 0.3f;
        float r2 = 0.7f;
    L16:
        float r8 = ((r5 * r2) / 0.02f) + r1;
    L24:
        setScaleX(r8);
        setScaleY(r8);
        return;
    L17:
        r2 = 0.5f;
        if (r5 >= 0.04f) goto L21;
        r5 = r5 - 0.02f;
        goto L16
    L21:
        if (r5 >= 0.16f) goto L23;
        r8 = 1.5f - (((r5 - 0.04f) * 0.5f) / 0.12f);
        goto L24
    L23:
        r8 = 1.0f - (((r5 - 0.16f) * 0.39999998f) / 0.84000003f);
        goto L24
    L10:
        if (r5 >= 0.8f) goto L12;
        r7 = 1.0f - ((r5 - 0.128f) / 0.8f);
        goto L13
    L12:
        r7 = 0.0f;
        goto L13
    L5:
        r0 = r6.x;
        goto L6
    }

    public final void setStartTime(long r1) {
        this.q = r1;
    }
}
