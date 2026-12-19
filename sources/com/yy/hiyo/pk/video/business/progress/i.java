package com.yy.hiyo.pk.video.business.progress;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.LightingColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.widget.ScanAnimLayout;
import com.yy.hiyo.channel.base.widget.SvgaProgressView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.pk.databinding.s;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.show.api.pk.ActionType;
import net.ihago.show.api.pk.PkInfo;
import net.ihago.show.api.pk.PkPhaseInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class i extends YYRelativeLayout {

    @NotNull
    public static final a I = null;
    private final int A;
    private final int B;
    private final int C;
    private final int D;
    private final int E;
    private final int F;

    @NotNull
    private final s G;

    @NotNull
    private ValueAnimator.AnimatorUpdateListener H;

    @Nullable
    private ObjectAnimator a;

    @Nullable
    private ValueAnimator b;
    private final int c;
    private int d;
    private int f;

    @Nullable
    private PkPhaseInfo g;
    private long h;
    private boolean i;

    @Nullable
    private ValueAnimator j;

    @Nullable
    private AnimatorSet k;
    private boolean l;

    @NotNull
    private String m;
    private long n;
    private int o;
    private final int p;
    private final int q;
    private final float r;
    private final int s;
    private boolean t;

    @Nullable
    private Function0<Unit> u;
    private final int v;
    private final int w;
    private final int x;
    private final int y;
    private final int z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r2) {
            if (r2 == null) goto L4;
            r2.printStackTrace();
        L4:
            i.d0(this.a, false);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            if (r3 == null) goto L5;
            i.f0(this.a, r3.w(), r3.s());
            return;
        }
    }

    public static final class c implements Animator.AnimatorListener {
        final /* synthetic */ i a;
        final /* synthetic */ boolean b;

        c(i r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r8) {
            Intrinsics.checkNotNullParameter(r8, "animation");
            i.Y(this.a).o.setAlpha(1.0f);
            if (this.b == false) goto L5;
            SvgaProgressView r1 = i.Y(this.a).o;
            Intrinsics.checkNotNullExpressionValue(r1, "binding.svgaProgress");
            SvgaProgressView.v3(r1, 0, false, 2, null);
            return;
        L5:
            SvgaProgressView r2 = i.Y(this.a).o;
            Intrinsics.checkNotNullExpressionValue(r2, "binding.svgaProgress");
            SvgaProgressView.y3(r2, 0, false, 2, null);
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

    public static final class d implements Animator.AnimatorListener {
        final /* synthetic */ i a;

        d(i r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r5) {
            Intrinsics.checkNotNullParameter(r5, "animation");
            i.t0(this.a, true, false, 2, null);
        }
    }

    public static final class e implements Animator.AnimatorListener {
        final /* synthetic */ i a;

        e(i r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            i.t0(this.a, false, false, 2, null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            i.t0(this.a, false, false, 2, null);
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

    public static final class f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ i a;
        final /* synthetic */ int b;

        f(i r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r2) {
            i.b0(this.a, false);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            i.b0(this.a, false);
            i.g0(this.a, this.b);
            i.c0(this.a, this.b);
            i r4 = this.a;
            i.h0(r4, i.Z(r4), true);
            i.Y(this.a).h.A();
        }
    }

    static {
        I = new a(null);
    }

    public i(@NotNull Context r7) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7);
        this.d = 50;
        this.f = 50;
        this.m = "";
        this.v = CommonExtensionsKt.d(5).intValue();
        this.w = CommonExtensionsKt.d(10).intValue();
        this.x = CommonExtensionsKt.d(15).intValue();
        this.y = CommonExtensionsKt.d(30).intValue();
        this.z = CommonExtensionsKt.d(35).intValue();
        this.A = CommonExtensionsKt.d(40).intValue();
        this.B = CommonExtensionsKt.d(50).intValue();
        this.C = CommonExtensionsKt.d(115).intValue();
        this.D = CommonExtensionsKt.d(120).intValue();
        this.E = CommonExtensionsKt.d(125).intValue();
        this.F = CommonExtensionsKt.d(240).intValue();
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        LayoutInflater r1 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        s r0 = s.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Lay…ressViewBinding::inflate)");
        this.G = r0;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        int r8 = w0.j(r7);
        this.c = r8;
        r0.n.D(false);
        int r2 = this.z;
        this.q = r2;
        this.p = r8 - r2;
        this.r = r2 / r8;
        this.s = (r8 / 2) - r2;
        r0.w.setOnClickListener(new com.yy.hiyo.pk.video.business.progress.e(this));
        r0.u.setOnClickListener(new com.yy.hiyo.pk.video.business.progress.f(this));
        C1(this, 50, false, 2, null);
        A0(1);
        ScanAnimLayout r9 = r0.c;
        r9.setPaintXFermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        r9.setPaintColorFilter(new LightingColorFilter(16777215, 0));
        this.H = new g(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r4 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        r0 = s.b(r4, this);
        goto L7
    }

    private final void A0(int r3) {
        if (this.o != r3) goto L5;
        return;
    L5:
        if (this.t == true) goto L38;
        this.n = SystemClock.elapsedRealtime();
        if (r3 != 1) goto L10;
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.pk.a.k;
        String r1 = "pk_progress_right_direction";
    L35:
        Intrinsics.checkNotNullExpressionValue(r0, r1);
        Q0(r3, r0);
        return;
    L10:
        if (r3 != 2) goto L12;
        r0 = com.yy.hiyo.pk.a.h;
        r1 = "pk_progress_left_direction";
        goto L35
    L12:
        if (r3 == 3) goto L29;
        if (r3 == 4) goto L24;
        if (r3 == 5) goto L19;
        return;
    L19:
        if (com.yy.base.g.e <= 2) goto L21;
        r0 = com.yy.hiyo.pk.base.a.s;
    L22:
        r1 = "if (RuntimeContext.sPhon…rogress_head_blue_and_red";
        goto L35
    L21:
        r0 = com.yy.hiyo.pk.base.a.h;
        goto L22
    L24:
        if (com.yy.base.g.e <= 2) goto L26;
        r0 = com.yy.hiyo.pk.a.i;
    L27:
        r1 = "if (RuntimeContext.sPhon…s_left_direction_gift_low";
        goto L35
    L26:
        r0 = com.yy.hiyo.pk.a.j;
        goto L27
    L29:
        if (com.yy.base.g.e <= 2) goto L31;
        r0 = com.yy.hiyo.pk.a.l;
    L32:
        r1 = "if (RuntimeContext.sPhon…_right_direction_gift_low";
        goto L35
    L31:
        r0 = com.yy.hiyo.pk.a.m;
        goto L32
    }

    private final void B0() {
        if (this.i == false) goto L5;
        return;
    L5:
        this.i = true;
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.G.m;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.pk.a.d;
        Intrinsics.checkNotNullExpressionValue(r2, "pk_last_20s");
        r0.k(r1, r2, new b(this));
    }

    static /* synthetic */ void C1(i r0, int r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.t1(r1, r2);
    }

    private final void E0(int r6) {
        ValueAnimator r0 = this.b;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        int r1 = Math.abs(this.d - r6);
        int r2 = this.c;
        if (r1 <= (r2 / 2)) goto L9;
        long r3 = 800;
    L12:
        ValueAnimator r4 = com.yy.base.ani.h.ofInt(new int[]{this.d, r6});
        this.b = r4;
        com.yy.base.ani.a.c(r4, this, "");
        ValueAnimator r5 = this.b;
        if (r5 == null) goto L16;
        r5.addUpdateListener(this.H);
        r5.setDuration(r3);
        r5.start();
    L16:
        if (this.l == true) goto L18;
    L20:
        G0();
        return;
    L18:
        if (r6 < 50) goto L20;
        this.l = false;
        goto L20
    L9:
        if (r1 <= (r2 / 3)) goto L11;
        r3 = 600;
        goto L12
    L11:
        r3 = 400;
        goto L12
    }

    private final void F0(int r4, String r5) {
        RecycleImageView r0 = this.G.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.activityProgressIconIv");
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        return;
    L8:
        RecycleImageView r2 = this.G.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.activityProgressIconIv");
        k.Y(r2);
        ScanAnimLayout r3 = this.G.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.activityProgressAreaLayout");
        k.Y(r3);
        if (this.k == null) goto L12;
        p0();
    L12:
        if (TextUtils.isEmpty(r5) == true) goto L14;
        com.yy.base.imageloader.g.R(this.G.d, r5, R.drawable.icon_pk_win_point);
    L15:
        ObjectAnimator r6 = com.yy.base.ani.g.a(this.G.b, View.ALPHA, new float[]{0.7f, 1.0f, 0.7f});
        r6.setDuration(1500);
        r6.setRepeatMode(1);
        r6.setRepeatCount(-1);
        this.j = r6;
        Intrinsics.e(r6);
        r6.start();
        U0(r4);
        return;
    L14:
        com.yy.base.imageloader.g.P(this.G.d, R.drawable.icon_pk_win_point);
        goto L15
    L5:
        r1 = false;
        goto L6
    }

    private final void G0() {
        if (com.yy.base.g.e >= 2) goto L5;
        return;
    L5:
        ObjectAnimator r0 = this.a;
        if (r0 == null) goto L8;
        r0.end();
    L8:
        ObjectAnimator r1 = com.yy.base.ani.g.d(this.G.h, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 1.3f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 1.3f, 1.0f})});
        this.a = r1;
        if (r1 == null) goto L12;
        r1.setDuration(300);
    L12:
        ObjectAnimator r2 = this.a;
        if (r2 == null) goto L16;
        r2.start();
        return;
    }

    private final void H0(boolean r5) {
        SvgaProgressView r0 = this.G.o;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.svgaProgress");
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L9;
        ObjectAnimator r2 = com.yy.base.ani.g.a(this.G.o, View.ALPHA, new float[]{1.0f, 0.0f});
        r2.setDuration(1500);
        r2.setRepeatCount(0);
        r2.addListener(new c(this, r5));
        r2.start();
        return;
    L9:
        return;
    L5:
        r1 = false;
        goto L6
    }

    private final void I0(int r8, int r9) {
        long r0 = this.h;
        boolean r3 = false;
        if (1 <= r0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L17;
        this.G.m.setVisibility(0);
        this.G.l.setVisibility(8);
        this.G.m.setLoops(1);
        long r2 = r8;
        long r10 = r2 - (((long) r9) * this.h);
        if (0 <= r10) goto L12;
    L14:
        if (r3 == false) goto L18;
        this.G.m.G((int) r10, true);
        return;
    L18:
        return;
    L12:
        if (r10 >= r2) goto L14;
        r3 = true;
        goto L14
    L17:
        return;
    L5:
        if (r0 >= 21) goto L7;
        r1 = true;
        goto L8
    }

    private final void J0() {
        AnimatorSet r1 = this.k;
        if (r1 == null) goto L8;
        Intrinsics.e(r1);
        if (r1.isRunning() == true) goto L10;
        AnimatorSet r2 = this.k;
        Intrinsics.e(r2);
        r2.start();
        return;
    L10:
        return;
    L8:
        ObjectAnimator r3 = com.yy.base.ani.g.d(this.G.f, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 1.3f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 1.3f}), PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 1.0f})}).setDuration(200);
        Intrinsics.checkNotNullExpressionValue(r3, "ofPropertyValuesHolder(\n…   .setDuration(duration)");
        r3.addListener(new d(this));
        ObjectAnimator r6 = com.yy.base.ani.g.d(this.G.d, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 1.3f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 1.3f}), PropertyValuesHolder.ofFloat(View.ROTATION, new float[]{0.0f, -10.0f})}).setDuration(200);
        Intrinsics.checkNotNullExpressionValue(r6, "ofPropertyValuesHolder(\n…   .setDuration(duration)");
        ObjectAnimator r5 = com.yy.base.ani.g.a(this.G.d, View.ROTATION, new float[]{-10.0f, 10.0f, -10.0f}).setDuration(200);
        Intrinsics.checkNotNullExpressionValue(r5, "ofFloat(binding.activity…   .setDuration(duration)");
        r5.setRepeatCount(4);
        r5.setStartDelay(200);
        ObjectAnimator r11 = com.yy.base.ani.g.d(this.G.d, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f})}).setDuration(200);
        Intrinsics.checkNotNullExpressionValue(r11, "ofPropertyValuesHolder(\n…  ).setDuration(duration)");
        long r13 = ((long) 4) * 200;
        r11.setStartDelay(r13);
        ObjectAnimator r4 = com.yy.base.ani.g.d(this.G.f, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f})}).setDuration(200);
        Intrinsics.checkNotNullExpressionValue(r4, "ofPropertyValuesHolder(\n…  ).setDuration(duration)");
        r4.setStartDelay(r13);
        r4.addListener(new e(this));
        AnimatorSet r7 = com.yy.base.ani.f.a();
        this.k = r7;
        com.yy.base.ani.a.c(r7, this, "");
        AnimatorSet r8 = this.k;
        Intrinsics.e(r8);
        r8.playTogether(new Animator[]{r3, r6, r5, r11, r4});
        r8.start();
    }

    private final void K0() {
        ObjectAnimator r0 = this.a;
        if (r0 == null) goto L6;
        r0.end();
    L6:
        if (this.G.m.m() == false) goto L11;
        this.G.m.I();
        this.G.m.setVisibility(8);
        YYLinearLayout r1 = this.G.l;
        if (r1 == null) goto L11;
        r1.setVisibility(0);
    L11:
        this.i = false;
        L0(true, true);
    }

    private final void L0(boolean r3, boolean r4) {
        ValueAnimator r0 = this.j;
        if (r0 == null) goto L6;
        r0.end();
    L6:
        if (this.G.c.d0() == false) goto L8;
        this.G.c.g0();
    L8:
        ScanAnimLayout r1 = this.G.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.activityProgressAreaLayout");
        k.E(r1);
        if (r3 == false) goto L11;
        r0(false, r4);
        return;
    L11:
        J0();
    }

    static /* synthetic */ void M0(i r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.L0(r1, r2);
    }

    private final void P0(int r6) {
        if (r6 == 1) goto L43;
        if (r6 == 2) goto L36;
        if (r6 == 3) goto L26;
        if (r6 == 4) goto L18;
        if (r6 != 5) goto L56;
        int r7 = this.o;
        if (r7 != 3) goto L13;
        if (r7 != 4) goto L13;
        return;
    L13:
        YYSvgaImageView r8 = this.G.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.lightingSvga");
        ViewGroup.LayoutParams r0 = r8.getLayoutParams();
        if (r0 == null) goto L17;
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        r1.height = this.A;
        int r2 = this.F;
    L32:
        r1.width = r2;
        int r3 = this.w;
    L47:
        r1.topMargin = -r3;
        r8.setLayoutParams(r1);
        return;
    L17:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L56:
        return;
    L18:
        int r9 = this.o;
        if (r9 != 3) goto L21;
        if (r9 != 5) goto L21;
        return;
    L21:
        r8 = this.G.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.lightingSvga");
        ViewGroup.LayoutParams r4 = r8.getLayoutParams();
        if (r4 == null) goto L25;
    L31:
        r1 = (RelativeLayout.LayoutParams) r4;
        r1.height = this.A;
        r2 = this.E;
        goto L32
    L25:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L26:
        int r10 = this.o;
        if (r10 != 4) goto L29;
        if (r10 != 5) goto L29;
        return;
    L29:
        r8 = this.G.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.lightingSvga");
        r4 = r8.getLayoutParams();
        if (r4 != null) goto L31;
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L36:
        if (this.o == 1) goto L53;
        r8 = this.G.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.lightingSvga");
        ViewGroup.LayoutParams r5 = r8.getLayoutParams();
        if (r5 == null) goto L41;
    L46:
        r1 = (RelativeLayout.LayoutParams) r5;
        r1.height = this.y;
        r1.width = this.B;
        r3 = this.v;
        goto L47
    L41:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L53:
        return;
    L43:
        if (this.o == 2) goto L54;
        r8 = this.G.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.lightingSvga");
        r5 = r8.getLayoutParams();
        if (r5 != null) goto L46;
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    private final void Q0(int r4, com.yy.hiyo.dyres.inner.d r5) {
        this.t = true;
        DyResLoader.a.k(this.G.h, r5, new f(this, r4));
    }

    public static /* synthetic */ void S(i r0, View r1) {
        X(r0, r1);
    }

    public static /* synthetic */ void T(i r0) {
        V0(r0);
    }

    public static /* synthetic */ void U(i r0, ValueAnimator r1) {
        n0(r0, r1);
    }

    private final void U0(int r4) {
        ScanAnimLayout r0 = this.G.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.activityProgressAreaLayout");
        int r1 = 0;
        if (r0.getVisibility() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L9;
        return;
    L9:
        if (r4 < 50) goto L12;
        M0(this, false, false, 2, null);
        return;
    L12:
        ViewGroup.LayoutParams r3 = this.G.c.getLayoutParams();
        int r5 = ((int) (((50 - r4) / 100) * this.c)) - this.v;
        if (r5 < 0) goto L19;
        r1 = this.s;
        if (r5 > r1) goto L19;
        r1 = r5;
    L19:
        if (r3 != null) goto L21;
        r3 = new RelativeLayout.LayoutParams(r1, this.w);
    L21:
        r3.width = r1;
        this.G.c.setLayoutParams(r3);
        if (this.G.c.d0() == false) goto L24;
        this.G.c.h0();
        if (r1 > this.w) goto L32;
        this.G.c.g0();
        return;
    L32:
        return;
    L24:
        if (r1 > this.w) goto L26;
        return;
    L26:
        u.W(new h(this));
        return;
    L5:
        r2 = false;
        goto L6
    }

    public static /* synthetic */ void V(i r0, View r1) {
        W(r0, r1);
    }

    private static final void V0(i r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.G.c.f0();
    }

    private static final void W(i r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        PkPhaseInfo r4 = r2.g;
        String r0 = null;
        if (r4 == null) goto L7;
        PkInfo r5 = r4.pk_info;
        if (r5 == null) goto L7;
        String r6 = r5.label_jump;
    L9:
        if (CommonExtensionsKt.k(r6) == false) goto L21;
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L22;
        i0 r8 = (i0) r7.U(i0.class);
        if (r8 == null) goto L23;
        PkPhaseInfo r9 = r2.g;
        if (r9 == null) goto L19;
        PkInfo r10 = r9.pk_info;
        if (r10 == null) goto L19;
        r0 = r10.label_jump;
    L19:
        r8.nO(r0);
        return;
    L23:
        return;
    L22:
        return;
    L21:
        return;
    L7:
        r6 = null;
        goto L9
    }

    private static final void X(i r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        PkPhaseInfo r4 = r2.g;
        String r0 = null;
        if (r4 == null) goto L7;
        PkInfo r5 = r4.other_pk_info;
        if (r5 == null) goto L7;
        String r6 = r5.label_jump;
    L9:
        if (CommonExtensionsKt.k(r6) == false) goto L21;
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L22;
        i0 r8 = (i0) r7.U(i0.class);
        if (r8 == null) goto L23;
        PkPhaseInfo r9 = r2.g;
        if (r9 == null) goto L19;
        PkInfo r10 = r9.other_pk_info;
        if (r10 == null) goto L19;
        r0 = r10.label_jump;
    L19:
        r8.nO(r0);
        return;
    L23:
        return;
    L22:
        return;
    L21:
        return;
    L7:
        r6 = null;
        goto L9
    }

    public static final /* synthetic */ s Y(i r0) {
        return r0.G;
    }

    public static final /* synthetic */ int Z(i r0) {
        return r0.f;
    }

    public static final /* synthetic */ void b0(i r0, boolean r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void c0(i r0, int r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void d0(i r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void f0(i r0, int r1, int r2) {
        r0.I0(r1, r2);
    }

    public static final /* synthetic */ void g0(i r0, int r1) {
        r0.P0(r1);
    }

    public static final /* synthetic */ void h0(i r0, int r1, boolean r2) {
        r0.t1(r1, r2);
    }

    private final void i0(RelativeLayout.LayoutParams r4, boolean r5) {
        if (r5 == false) goto L5;
        r4.addRule(20);
        r4.addRule(21, 0);
        return;
    L5:
        r4.addRule(20, 0);
        r4.addRule(21);
    }

    private final void j0(boolean r6) {
        if ((SystemClock.elapsedRealtime() - this.n) < 500) goto L24;
        int r0 = this.o;
        if (r0 != 5) goto L7;
        return;
    L7:
        if (r0 != 3) goto L9;
        return;
    L9:
        if (r0 != 4) goto L12;
        return;
    L12:
        if (r0 == 1) goto L20;
        if (r0 == 2) goto L20;
        if (r0 == 3) goto L17;
        if (r0 == 4) goto L17;
        return;
    L17:
        if (r6 == false) goto L19;
        A0(3);
        return;
    L19:
        A0(4);
        return;
    L20:
        if (r6 == false) goto L22;
        A0(1);
        return;
    L22:
        A0(2);
        return;
    }

    private final com.yy.hiyo.dyres.inner.d k0(com.yy.hiyo.dyres.inner.d r3, com.yy.hiyo.dyres.inner.d r4) {
        if (com.yy.base.g.e < 2) goto L6;
        return r3;
    L6:
        return r4;
    }

    private final boolean m0(PkPhaseInfo r6, PkPhaseInfo r7) {
        if (r6 == null) goto L7;
        PkInfo r1 = r6.pk_info;
        if (r1 == null) goto L7;
        String r2 = r1.label_icon;
    L9:
        if (kotlin.text.h.A(r2, r7.pk_info.label_icon, false, 2, null) == false) goto L19;
        if (r6 == null) goto L14;
        PkInfo r8 = r6.other_pk_info;
        if (r8 == null) goto L14;
        String r9 = r8.label_icon;
    L16:
        if (kotlin.text.h.A(r9, r7.other_pk_info.label_icon, false, 2, null) == false) goto L20;
        return true;
    L20:
        return false;
    L14:
        r9 = null;
        goto L16
    L19:
        return false;
    L7:
        r2 = null;
        goto L9
    }

    private static final void n0(i r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "animator");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Int");
        int r4 = ((Integer) r3).intValue();
        r1.U0(r4);
        r1.t1(r4, true);
        r1.d = r4;
    }

    private final void o0() {
        int r0 = this.o;
        if (r0 != 5) goto L5;
    L10:
        int r1 = 1;
    L11:
        A0(r1);
        return;
    L5:
        if (r0 == 3) goto L10;
        if (r0 != 4) goto L13;
        r1 = 2;
        goto L11
    }

    private final void p0() {
        boolean r1 = true;
        if (this.G.d.getAlpha() != 1.0f) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L9;
        this.G.d.setAlpha(1.0f);
    L9:
        if (this.G.d.getScaleX() != 1.0f) goto L11;
        boolean r2 = true;
    L12:
        if (r2 == true) goto L15;
        this.G.d.setScaleX(1.0f);
    L15:
        if (this.G.d.getScaleY() != 1.0f) goto L17;
        boolean r3 = true;
    L18:
        if (r3 == true) goto L21;
        this.G.d.setScaleY(1.0f);
    L21:
        if (this.G.d.getRotation() == 0.0f) goto L24;
        r1 = false;
    L24:
        if (r1 == true) goto L27;
        this.G.d.setRotation(0.0f);
        return;
    L27:
        return;
    L17:
        r3 = false;
        goto L18
    L11:
        r2 = false;
        goto L12
    L5:
        r0 = false;
        goto L6
    }

    private final void r0(boolean r4, boolean r5) {
        if (r4 == false) goto L7;
        RecycleImageView r6 = this.G.f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.activityProgressLightIconIv");
        k.Y(r6);
        RecycleImageView r7 = this.G.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.activityProgressIconIv");
        k.Y(r7);
        YYSvgaImageView r8 = this.G.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.lightingSvga");
        k.E(r8);
        if (this.G.h.m() == false) goto L16;
    L6:
        this.G.h.I();
        return;
    L16:
        return;
    L7:
        RecycleImageView r9 = this.G.f;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.activityProgressLightIconIv");
        k.E(r9);
        RecycleImageView r10 = this.G.d;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.activityProgressIconIv");
        k.E(r10);
        YYSvgaImageView r11 = this.G.h;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.lightingSvga");
        k.Y(r11);
        if (r5 == false) goto L10;
    L12:
        if (r5 == true) goto L14;
        return;
    L14:
        if (this.G.h.m() == true) goto L6;
        return;
    L10:
        if (this.G.h.m() == true) goto L12;
        this.G.h.A();
    }

    static /* synthetic */ void t0(i r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.r0(r1, r2);
    }

    private final void t1(int r8, boolean r9) {
        ViewGroup.LayoutParams r0 = this.G.k.getLayoutParams();
        ViewGroup.LayoutParams r1 = this.G.h.getLayoutParams();
        if ((r1 instanceof RelativeLayout.LayoutParams) == false) goto L5;
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) r1;
    L6:
        float r10 = r8;
        int r3 = (int) ((r10 / 100) * this.c);
        if (r0 != null) goto L9;
        r0 = new RelativeLayout.LayoutParams(r3, w0.d(20.0f));
    L9:
        if (r2 != null) goto L11;
        r2 = new RelativeLayout.LayoutParams(this.B, this.y);
    L11:
        int r4 = this.q;
        if (r3 >= r4) goto L14;
    L13:
        r3 = r4;
    L17:
        r0.width = r3;
        this.G.k.setLayoutParams(r0);
        int r5 = this.o;
        int r6 = 0;
        if (r5 != 1) goto L20;
        int r7 = this.z;
    L40:
        i0(r2, true);
        r6 = r3 - r7;
    L27:
        int r11 = 0;
    L41:
        r2.setMarginStart(r6);
        r2.setMarginEnd(r11);
        this.G.h.setLayoutParams(r2);
        if (r9 == false) goto L51;
        float r12 = r10 / 100.0f;
        float r13 = this.r;
        if (r12 >= r13) goto L46;
        r12 = r13;
    L49:
        this.G.o.B3(r12);
        return;
    L46:
        float r14 = 1 - r13;
        if (r12 <= r14) goto L49;
        r12 = r14;
        goto L49
    L51:
        return;
    L20:
        if (r5 != 2) goto L22;
        r7 = this.x;
        goto L40
    L22:
        if (r5 != 3) goto L24;
        r7 = this.C;
        goto L40
    L24:
        if (r5 != 4) goto L26;
        int r15 = this.c;
        int r16 = r15 - r3;
        int r17 = this.C;
        if (r16 >= r17) goto L36;
        r11 = (r15 - r3) - r17;
    L35:
        i0(r2, false);
        goto L41
    L36:
        r7 = this.w;
        goto L40
    L26:
        if (r5 != 5) goto L27;
        int r18 = this.c;
        if ((r18 - r3) >= this.F) goto L31;
        r11 = (r18 - r3) - this.C;
        goto L35
    L31:
        r7 = this.D;
        goto L40
    L14:
        r4 = this.p;
        if (r3 <= r4) goto L17;
    L5:
        r2 = null;
        goto L6
    }

    private final void u0(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        com.yy.base.imageloader.g.P(this.G.u, R.drawable.video_pk_contribution_fire_flag);
        return;
    L5:
        RecycleImageView r0 = this.G.u;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.videoPkOtherFlagIv");
        k.q(r0, r3, 36, 36);
    }

    private final void w0(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        com.yy.base.imageloader.g.P(this.G.w, R.drawable.video_pk_contribution_ice_flag);
        return;
    L5:
        RecycleImageView r0 = this.G.w;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.videoPkOwnerFlagIv");
        k.q(r0, r3, 36, 36);
    }

    private final void z0(boolean r6, boolean r7, long r8) {
        SvgaProgressView r0 = this.G.o;
        if (r7 == false) goto L5;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.pk.a.p;
        Intrinsics.checkNotNullExpressionValue(r1, "video_pk_progress_blue");
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.pk.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "low_video_pk_progress_blue");
        com.yy.hiyo.dyres.inner.d r3 = k0(r1, r2);
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.pk.a.q;
        Intrinsics.checkNotNullExpressionValue(r4, "video_pk_progress_red");
        com.yy.hiyo.dyres.inner.d r5 = com.yy.hiyo.pk.a.c;
        Intrinsics.checkNotNullExpressionValue(r5, "low_video_pk_progress_red");
        r0.z3(r3, k0(r4, r5));
    L6:
        this.G.o.s3();
        if (r6 == false) goto L16;
        if (r7 == true) goto L15;
        int r9 = this.o;
        if (r9 != 3) goto L12;
        A0(1);
    L14:
        j0(false);
        goto L15
    L12:
        if (r9 != 5) goto L14;
        A0(4);
    L15:
        this.G.o.u3(r8, true);
        return;
    L16:
        if (r7 == true) goto L23;
        int r10 = this.o;
        if (r10 != 4) goto L20;
        A0(2);
    L22:
        j0(true);
        goto L23
    L20:
        if (r10 != 5) goto L22;
        A0(3);
    L23:
        this.G.o.w3(r8, true);
        return;
    L5:
        com.yy.hiyo.dyres.inner.d r11 = com.yy.hiyo.pk.base.a.q;
        Intrinsics.checkNotNullExpressionValue(r11, "pk_progress_freeze_bg");
        Intrinsics.checkNotNullExpressionValue(r11, "pk_progress_freeze_bg");
        r0.z3(r11, r11);
        goto L6
    }

    public final void N0(@Nullable PkPhaseInfo r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "ownerLvLabel");
        Intrinsics.checkNotNullParameter(r7, "otherLvLabel");
        if (r5 != null) goto L6;
        this.g = null;
        w0(r6);
        u0(r7);
        return;
    L6:
        boolean r0 = m0(this.g, r5);
        this.g = r5;
        if (r0 == true) goto L9;
        String r1 = r5.pk_info.label_icon;
        boolean r2 = false;
        if (r1 != null) goto L18;
    L21:
        boolean r3 = true;
    L23:
        if (r3 == true) goto L25;
        RecycleImageView r8 = this.G.w;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.videoPkOwnerFlagIv");
        k.q(r8, r5.pk_info.label_icon, 36, 36);
    L26:
        String r9 = r5.other_pk_info.label_icon;
        if (r9 != null) goto L29;
    L30:
        r2 = true;
    L31:
        if (r2 == true) goto L33;
        RecycleImageView r10 = this.G.u;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.videoPkOtherFlagIv");
        k.q(r10, r5.other_pk_info.label_icon, 36, 36);
        return;
    L33:
        u0(r7);
        return;
    L29:
        if (r9.length() != 0) goto L31;
    L25:
        w0(r6);
        goto L26
    L18:
        if (r1.length() == 0) goto L21;
        r3 = false;
        goto L23
    L9:
        if (TextUtils.isEmpty(r5.pk_info.label_icon) == false) goto L12;
        w0(r6);
    L12:
        if (TextUtils.isEmpty(r5.other_pk_info.label_icon) == false) goto L35;
        u0(r7);
        return;
    }

    public final void O0(int r5, @NotNull PkInfo r6, @NotNull PkInfo r7) {
        Intrinsics.checkNotNullParameter(r6, "anthor");
        Intrinsics.checkNotNullParameter(r7, "other");
        Integer r8 = r6.charm;
        Integer r9 = r7.charm;
        boolean r1 = false;
        m.l("PkProgressView", "progress " + r5 + ", charm : " + r8 + " righr " + r9, new Object[0]);
        IntegalView r0 = this.G.g;
        Intrinsics.checkNotNullExpressionValue(r8, "charm");
        int r10 = r0.B(r8.intValue());
        IntegalView r2 = this.G.n;
        Intrinsics.checkNotNullExpressionValue(r9, "charm1");
        int r11 = r2.B(r9.intValue());
        if (r10 <= 0) goto L7;
        if (r11 <= 0) goto L7;
        if (r10 >= r11) goto L11;
    L12:
        if (r10 != 0) goto L14;
        if (r11 != 0) goto L14;
        return;
    L14:
        j0(r1);
        this.f = r5;
        if (r5 == this.d) goto L19;
        E0(r5);
        return;
    L19:
        return;
    L11:
        r1 = true;
    L7:
        if (r10 > 0) goto L11;
        if (r11 <= 0) goto L11;
        goto L11
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void n1(long r7) {
        this.h = r7;
        if (1 <= r7) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L11;
        B0();
    L18:
        if (this.G.m.m() == false) goto L20;
        return;
    L20:
        YYTextView r3 = this.G.p;
        if (r7 <= 30) goto L23;
        int r4 = R.color.color_66ffffff;
    L24:
        r3.setTextColor(x0.b(r4));
        this.G.q.setTextColor(x0.b(r4));
        this.G.r.setTextColor(x0.b(r4));
        this.G.s.setTextColor(x0.b(r4));
        long r5 = 60;
        String r6 = String.valueOf(r7 / r5);
        String r8 = String.valueOf(r7 % r5);
        SpannableStringBuilder r9 = new SpannableStringBuilder(r6);
        if (r9.length() <= 1) goto L27;
        this.G.p.setText(String.valueOf(r9.charAt(0)));
        YYTextView r10 = this.G.q;
        CharSequence r11 = String.valueOf(r9.charAt(1));
    L28:
        r10.setText(r11);
        SpannableStringBuilder r12 = new SpannableStringBuilder(r8);
        if (r12.length() <= 1) goto L31;
        this.G.r.setText(String.valueOf(r12.charAt(0)));
        YYTextView r13 = this.G.s;
        CharSequence r14 = String.valueOf(r12.charAt(1));
    L32:
        r13.setText(r14);
        return;
    L31:
        this.G.r.setText("0");
        r13 = this.G.s;
        r14 = r12;
        goto L32
    L27:
        this.G.p.setText("0");
        r10 = this.G.q;
        r11 = r9;
        goto L28
    L23:
        r4 = R.color.color_ffb717;
        goto L24
    L11:
        if (r7 <= 20) goto L18;
        if (this.i == false) goto L15;
    L16:
        this.i = false;
        this.G.m.setVisibility(8);
        this.G.l.setVisibility(0);
        goto L18
    L15:
        if (this.G.l.getVisibility() == 0) goto L18;
    L5:
        if (r7 >= 21) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.l == false) goto L6;
        F0(this.d, this.m);
    L6:
        if (this.G.h.getVisibility() == 0) goto L8;
        return;
    L8:
        if (this.G.h.m() == true) goto L12;
        this.G.h.A();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        K0();
    }

    public final void q0(boolean r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "iconUrl");
        this.l = r3;
        if (r3 == false) goto L6;
        this.m = r4;
        F0(this.d, r4);
        return;
    L6:
        if (this.f >= 50) goto L8;
        boolean r5 = true;
    L9:
        M0(this, r5, false, 2, null);
        return;
    L8:
        r5 = false;
        goto L9
    }

    public final void setReductionAnimCallback(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.u = r2;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 == 0) goto L6;
        K0();
        return;
    L6:
        if (this.G.h.getVisibility() == 0) goto L8;
        return;
    L8:
        if (this.G.h.m() == true) goto L13;
        this.G.h.A();
        return;
    }

    public final void v0(long r7, int r9, int r10) {
        if (r9 != ActionType.ACTION_TYPE_BONUS.getValue()) goto L16;
        if (r7 <= 0) goto L12;
        if (this.o != 3) goto L9;
        A0(5);
    L10:
        z0(false, true, r7);
        return;
    L9:
        A0(4);
        goto L10
    L12:
        if (this.o != 5) goto L14;
        A0(3);
        return;
    L14:
        o0();
        return;
    L16:
        if (r9 == ActionType.ACTION_TYPE_FREEZE.getValue()) goto L18;
        ActionType r8 = ActionType.ACTION_TYPE_THAW;
        if (r9 != r8.getValue()) goto L25;
        j0(false);
    L23:
        H0(false);
        return;
    L25:
        if (r9 != r8.getValue()) goto L27;
        return;
    L27:
        if (r9 != ActionType.ACTION_TYPE_NONE.getValue()) goto L36;
        o0();
        SvgaProgressView r0 = this.G.o;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.svgaProgress");
        SvgaProgressView.y3(r0, 0, false, 2, null);
        return;
    L36:
        return;
    L18:
        if (r7 <= 0) goto L23;
        z0(false, false, r7);
    }

    public final void x0(long r7, int r9, int r10) {
        if (r9 != ActionType.ACTION_TYPE_BONUS.getValue()) goto L16;
        if (r7 <= 0) goto L12;
        if (this.o != 4) goto L9;
        A0(5);
    L10:
        z0(true, true, r7);
        return;
    L9:
        A0(3);
        goto L10
    L12:
        if (this.o != 5) goto L14;
        A0(4);
        return;
    L14:
        o0();
        return;
    L16:
        if (r9 != ActionType.ACTION_TYPE_FREEZE.getValue()) goto L21;
        if (r7 <= 0) goto L23;
        z0(true, false, r7);
        return;
    L23:
        H0(true);
        return;
    L21:
        if (r9 != ActionType.ACTION_TYPE_THAW.getValue()) goto L25;
        j0(true);
        goto L23
    L25:
        if (r9 != ActionType.ACTION_TYPE_REDUCTION.getValue()) goto L27;
        return;
    L27:
        if (r9 != ActionType.ACTION_TYPE_NONE.getValue()) goto L36;
        o0();
        SvgaProgressView r0 = this.G.o;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.svgaProgress");
        SvgaProgressView.v3(r0, 0, false, 2, null);
        return;
    }
}
