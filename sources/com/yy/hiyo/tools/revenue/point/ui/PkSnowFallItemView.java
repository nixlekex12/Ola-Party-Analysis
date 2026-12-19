package com.yy.hiyo.tools.revenue.point.ui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class PkSnowFallItemView extends RecycleImageView {

    @NotNull
    private static final a o = null;
    private static final int p = 0;
    private static final int q = 0;

    @NotNull
    private static final Random.Default r = null;
    private static final int s = 0;

    @NotNull
    private static final Rect t = null;

    @NotNull
    private static final List<Integer> u = null;

    @NotNull
    private static final List<Integer> v = null;

    @NotNull
    private static final kotlin.j<List<String>> w = null;
    private boolean m;
    private boolean n;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final List<String> a() {
            return (List) PkSnowFallItemView.p().getValue();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ PkSnowFallItemView a;
        final /* synthetic */ Function1 b;

        public b(PkSnowFallItemView r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PkSnowFallItemView r0 = this.a;
            if (r0.getParent() != null) goto L5;
        L13:
            this.b.invoke(this.a);
            return;
        L5:
            if ((r0.getParent() instanceof ViewGroup) == false) goto L13;
            ViewParent r1 = r0.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            com.yy.base.logger.m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L13;
            throw e;
        }
    }

    static {
        o = new a(null);
        float r0 = 64;
        p = w0.d(r0);
        int r1 = w0.d(r0);
        q = r1;
        r = Random.Default;
        int r2 = w0.i();
        s = r2;
        float r3 = 8;
        t = new Rect(w0.d(r3), -r1, r2 - w0.d(r3), w0.f() + r1);
        Integer r4 = Integer.valueOf(R.drawable.pk_point_luck_box_1);
        Integer r5 = Integer.valueOf(R.drawable.pk_point_luck_box_2);
        Integer r6 = Integer.valueOf(R.drawable.pk_point_luck_box_3);
        u = kotlin.collections.r.p(new Integer[]{r4, r5, r6, r4, r5, r6});
        Integer r7 = Integer.valueOf(R.drawable.icon_pk_ranking_right_first);
        Integer r8 = Integer.valueOf(R.drawable.icon_pk_ranking_left_first);
        v = kotlin.collections.r.p(new Integer[]{r7, r8, r7, r7, r8, r8});
        w = kotlin.k.b(PkSnowFallItemView$Companion$remoteIcons$2.INSTANCE);
    }

    @JvmOverloads
    public PkSnowFallItemView(boolean r2, @NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.m = r2;
        setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    public /* synthetic */ PkSnowFallItemView(boolean r1, Context r2, AttributeSet r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = 0;
    L8:
        this(r1, r2, r3, r4);
    }

    public static /* synthetic */ void n(View.OnClickListener r0, PkSnowFallItemView r1, View r2) {
        s(r0, r1, r2);
    }

    public static /* synthetic */ void o(PkSnowFallItemView r0, int r1, int r2, int r3, ValueAnimator r4, Function1 r5, ValueAnimator r6) {
        u(r0, r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ kotlin.j p() {
        return w;
    }

    private final void q(Animator r1, String r2) {
        com.yy.base.ani.a.c(r1, this, r2);
    }

    private static final void s(View.OnClickListener r1, PkSnowFallItemView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 == null) goto L5;
        r1.onClick(r3);
    L5:
        r2.n = true;
    }

    private static final void u(PkSnowFallItemView r2, int r3, int r4, int r5, ValueAnimator r6, Function1 r7, ValueAnimator r8) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$onEnd");
        Intrinsics.checkNotNullParameter(r8, "it");
        Object r0 = r8.getAnimatedValue();
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Float");
        float r1 = ((Float) r0).floatValue();
        if (r2.n == true) goto L6;
        r2.setTranslationY(r3 + (t.height() * r1));
        r2.setTranslationX(r4 + (r5 * r1));
    L6:
        if (Intrinsics.c(r8.getAnimatedValue(), Float.valueOf(1.0f)) == false) goto L8;
    L9:
        com.yy.weight.extensions.k.J(r2);
        r6.cancel();
        com.yy.base.taskexecutor.u.X(new b(r2, r7), 0);
    L11:
        if (r2.isAttachToWindow() == true) goto L14;
        r6.cancel();
        return;
    L14:
        return;
    L8:
        if (r2.n == false) goto L11;
        goto L9
    }

    public final void r(boolean r1) {
        this.m = r1;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable final View.OnClickListener r2) {
        super.setOnClickListener(new t(r2, this));
    }

    public final void t(@NotNull final Function1<? super PkSnowFallItemView, Unit> r13) {
        Intrinsics.checkNotNullParameter(r13, "onEnd");
        this.n = false;
        com.yy.weight.extensions.k.J(this);
        Random.Default r1 = r;
        long r2 = r1.nextLong(200, 400);
        a r4 = o;
        if (r4.a().isEmpty() == true) goto L5;
        com.yy.weight.extensions.k.s(this, r4.a().get(r1.nextInt(0, r4.a().size())));
    L10:
        float r0 = r1.nextInt(100, 125) / 100.0f;
        int r5 = r1.nextInt(-45, 40);
        Rect r6 = t;
        final int r7 = r1.nextInt(r6.left, r6.right - p);
        final int r8 = r6.top;
        long r9 = r1.nextLong(2500, 3500);
        setTranslationX(r7);
        setTranslationY(r8);
        setScaleX(r0);
        setScaleY(r0);
        setRotation(r5);
        final int r10 = r1.nextInt(w0.d(-32), w0.d(32));
        final ValueAnimator r11 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 1.0f});
        com.yy.weight.extensions.k.Y(this);
        r11.setStartDelay(r2);
        r11.setInterpolator(new AccelerateInterpolator(1.0f));
        r11.setDuration(r9);
        r11.addUpdateListener(new u(this, r8, r7, r10, r11, r13));
        Intrinsics.checkNotNullExpressionValue(r11, "this");
        q(r11, "");
        r11.start();
        return;
    L5:
        if (this.m == false) goto L7;
        List<Integer> r12 = u;
    L8:
        com.yy.weight.extensions.k.r(this, r12.get(r1.nextInt(0, r12.size())).intValue());
        goto L10
    L7:
        r12 = v;
        goto L8
    }
}
