package com.yy.hiyo.channel.component.topact;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.LightingColorFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.databinding.j1;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.bubble.RelativePos;
import com.yy.weight.rclayout.RCRelativeLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class f extends RCRelativeLayout {

    @NotNull
    public static final a A = null;
    private final boolean b;

    @NotNull
    private final j1 c;

    @Nullable
    private ObjectAnimator d;
    private int f;
    private String g;

    @Nullable
    private ValueAnimator h;
    private int i;
    private int j;
    private int k;
    private int l;
    private com.yy.weight.bubble.g m;
    private YYTextView n;

    @Nullable
    private String o;
    private boolean p;

    @Nullable
    private com.yy.hiyo.channel.component.topact.bean.b q;

    @Nullable
    private ObjectAnimator r;

    @Nullable
    private ObjectAnimator s;
    private boolean t;

    @Nullable
    private ValueAnimator u;
    private final int v;
    private int w;
    private boolean x;

    @NotNull
    private final e y;

    @NotNull
    private final ValueAnimator.AnimatorUpdateListener z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
            f.Y(this.a).l.setVisibility(0);
            f.Y(this.a).l.A();
        }
    }

    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            f.d0(this.a, true);
            f.c0(this.a);
            f.b0(this.a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r5) {
            Intrinsics.checkNotNullParameter(r5, "animation");
            super.onAnimationStart(r5);
            com.yy.hiyo.channel.component.topact.bean.b r6 = f.Z(this.a);
            String r1 = null;
            if (r6 == null) goto L20;
            com.yy.hiyo.channel.component.topact.bean.b.a r7 = r6.m();
            if (r7 == null) goto L20;
            String r8 = r7.b();
            if (r8 == null) goto L20;
            f r2 = this.a;
            if (r8.length() <= 0) goto L11;
            boolean r9 = true;
        L12:
            if (r9 == false) goto L20;
            RecycleImageView r10 = f.Y(r2).h;
            com.yy.hiyo.channel.component.topact.bean.b r3 = f.Z(r2);
            if (r3 == null) goto L18;
            com.yy.hiyo.channel.component.topact.bean.b.a r4 = r3.m();
            if (r4 == null) goto L18;
            String r11 = r4.b();
        L19:
            com.yy.base.imageloader.g.R(r10, r11, R.drawable.icon_anchor_default);
        L18:
            r11 = null;
            goto L19
        L11:
            r9 = false;
        L20:
            YYTextView r12 = f.Y(this.a).m;
            com.yy.hiyo.channel.component.topact.bean.b r13 = f.Z(this.a);
            if (r13 == null) goto L25;
            com.yy.hiyo.channel.component.topact.bean.b.a r14 = r13.m();
            if (r14 == null) goto L25;
            r1 = r14.c();
        L25:
            r12.setText(r1);
            f.b0(this.a, 4);
            f.d0(this.a, false);
        }
    }

    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ f a;

        d(f r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            ViewGroup.LayoutParams r3 = f.Y(this.a).m.getLayoutParams();
            if (r3 == null) goto L6;
            r3.width = -2;
        L6:
            f.Y(this.a).m.requestLayout();
            f.b0(this.a, 0);
        }
    }

    public static final class e implements com.opensource.svgaplayer.e {
        final /* synthetic */ f a;

        e(f r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            if (f.Y(this.a).l.getVisibility() == 0) goto L6;
            f.Y(this.a).h.setVisibility(0);
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
            f.Y(this.a).h.setVisibility(8);
        }
    }

    static {
        A = new a(null);
    }

    public f(@Nullable Context r4, boolean r5) {
        super(r4);
        this.b = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        j1 r7 = j1.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…EntranceBinding::inflate)");
        this.c = r7;
        this.i = R.drawable.progress_ff2cec_bg;
        this.j = R.drawable.icon_sweep_red;
        this.k = R.drawable.icon_bg;
        this.l = R.drawable.bg_shadow_anchor_mission;
        this.o = "";
        this.v = com.yy.appbase.f.a + com.yy.appbase.f.w;
        setRadius(com.yy.appbase.f.k);
        setOnClickListener(new com.yy.hiyo.channel.component.topact.a(this));
        r7.g.setPaintColorFilter(new LightingColorFilter(16777215, 0));
        setViewVisibility(8);
        j0();
        this.y = new e(this);
        this.z = new com.yy.hiyo.channel.component.topact.b(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = j1.c(r8, this, true);
        goto L7
    }

    private static final void A0(f r3, com.yy.hiyo.channel.component.topact.bean.b r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$mEntranceBroInfo");
        r3.q0(r4.o(), r4.n());
    }

    private final void F0(boolean r3) {
        if (r3 == false) goto L5;
        this.c.b.setVisibility(4);
        this.c.c.setVisibility(4);
        this.c.d.setVisibility(4);
        this.c.j.setVisibility(0);
        return;
    L5:
        this.c.b.setVisibility(0);
        this.c.c.setVisibility(0);
        this.c.d.setVisibility(0);
        this.c.j.setVisibility(4);
    }

    private static final void G0(f r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "animator");
        Object r0 = r5.getAnimatedValue();
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Int");
        int r1 = ((Integer) r0).intValue();
        float r6 = r5.getAnimatedFraction();
        ViewGroup.LayoutParams r2 = r4.c.m.getLayoutParams();
        if (r2 == null) goto L6;
        r2.width = r1;
    L6:
        r4.c.m.requestLayout();
        if (r6 > 0.5d) goto L9;
        r4.p = false;
        return;
    L9:
        if (r4.p == true) goto L13;
        r4.p = true;
        r4.c.m.setText(r4.o);
        return;
    }

    public static /* synthetic */ void S(f r0, ValueAnimator r1) {
        i0(r0, r1);
    }

    public static /* synthetic */ void T(f r0, View r1) {
        r0(r0, r1);
    }

    public static /* synthetic */ void U(f r0, ValueAnimator r1) {
        G0(r0, r1);
    }

    public static /* synthetic */ void V(f r0, View r1) {
        X(r0, r1);
    }

    public static /* synthetic */ void W(f r0, com.yy.hiyo.channel.component.topact.bean.b r1) {
        A0(r0, r1);
    }

    private static final void X(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.k0();
    }

    public static final /* synthetic */ j1 Y(f r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.topact.bean.b Z(f r0) {
        return r0.q;
    }

    public static final /* synthetic */ void b0(f r0, int r1) {
        r0.w = r1;
    }

    public static final /* synthetic */ void c0(f r0) {
        r0.x0();
    }

    public static final /* synthetic */ void d0(f r0, boolean r1) {
        r0.F0(r1);
    }

    private final void e0() {
        com.yy.hiyo.channel.component.topact.bean.b r0 = this.q;
        if (r0 == null) goto L26;
        com.yy.hiyo.channel.component.topact.bean.b.a r1 = r0.m();
        if (r1 == null) goto L27;
        Long r2 = r1.a();
        if (r2 == null) goto L28;
        long r3 = r2.longValue();
        ObjectAnimator r4 = this.d;
        if (r4 == null) goto L11;
        r4.end();
    L11:
        ObjectAnimator r5 = com.yy.base.ani.g.d(this.c.c, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 0.3f, 0.0f})});
        this.d = r5;
        if (r5 == null) goto L15;
        r5.setDuration(1000);
    L15:
        ObjectAnimator r6 = this.d;
        if (r6 == null) goto L19;
        r6.setRepeatCount((int) ((r3 * ((long) 1000)) / 1000));
    L19:
        ObjectAnimator r7 = this.d;
        if (r7 == null) goto L22;
        r7.addListener(new c(this));
    L22:
        ObjectAnimator r8 = this.d;
        if (r8 == null) goto L29;
        r8.start();
        return;
    L29:
        return;
    L28:
        return;
    L27:
        return;
    }

    private final void f0(int r2) {
        if (r2 == 1) goto L30;
        if (r2 == 2) goto L23;
        if (r2 == 3) goto L16;
        if (this.x == false) goto L12;
        int r3 = R.drawable.progress_ff2cec_bg_b;
    L36:
        this.i = r3;
        return;
    L12:
        if (this.b == false) goto L14;
        r3 = R.drawable.progress_ff2cec_2_bg;
        goto L36
    L14:
        r3 = R.drawable.progress_ff2cec_bg;
        goto L36
    L16:
        if (this.x == false) goto L19;
        r3 = R.drawable.progress_a6f8e71c_bg_b;
        goto L36
    L19:
        if (this.b == false) goto L21;
        r3 = R.drawable.progress_a6f8e71c_2_bg;
        goto L36
    L21:
        r3 = R.drawable.progress_a6f8e71c_bg;
        goto L36
    L23:
        if (this.x == false) goto L26;
        r3 = R.drawable.progress_a6ff00dd_bg_b;
        goto L36
    L26:
        if (this.b == false) goto L28;
        r3 = R.drawable.progress_a6ff00dd_2_bg;
        goto L36
    L28:
        r3 = R.drawable.progress_a6ff00dd_bg;
        goto L36
    L30:
        if (this.x == false) goto L33;
        r3 = R.drawable.progress_f8e71c_bg_b;
        goto L36
    L33:
        if (this.b == false) goto L35;
        r3 = R.drawable.progress_f8e71c_2_bg;
        goto L36
    L35:
        r3 = R.drawable.progress_f8e71c_bg;
        goto L36
    }

    private final ObjectAnimator getHeartBeatAnim() {
        PropertyValuesHolder r0 = PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 1.3f, 0.9f, 1.1f, 1.0f});
        PropertyValuesHolder r1 = PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 1.3f, 0.9f, 1.1f, 1.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.d(this.c.h, new PropertyValuesHolder[]{r0, r1});
        Intrinsics.checkNotNullExpressionValue(r2, "ofPropertyValuesHolder(b….iconImg, scaleX, scaleY)");
        r2.setDuration(600);
        r2.setStartDelay(1800);
        return r2;
    }

    private final ObjectAnimator getScaleAnim() {
        PropertyValuesHolder r0 = PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 0.2f, 1.0f});
        PropertyValuesHolder r1 = PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 0.2f, 1.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.d(this.c.h, new PropertyValuesHolder[]{r0, r1});
        Intrinsics.checkNotNullExpressionValue(r2, "ofPropertyValuesHolder(b….iconImg, scaleX, scaleY)");
        r2.addUpdateListener(new com.yy.hiyo.channel.component.topact.c(this));
        r2.setStartDelay(1800);
        r2.setDuration(700);
        return r2;
    }

    private final boolean h0(com.yy.hiyo.channel.component.topact.bean.b r9) {
        if (TextUtils.isEmpty(r9.j()) == false) goto L5;
    L15:
        w0();
        this.g = "";
        this.f = 0;
        m.l("AnchorTaskEntranceView", "checkSvga| reset and stop svga", new Object[0]);
    L16:
        return false;
    L5:
        if (r9.i() == 0) goto L15;
        if (r9.i() <= 0) goto L10;
    L13:
        n0(r9.j(), (int) r9.i());
        return true;
    L10:
        if (r9.i() == (-1)) goto L13;
        this.g = "";
        this.f = 0;
        w0();
        m.l("AnchorTaskEntranceView", "checkSvga| reset", new Object[0]);
        goto L16
    }

    private static final void i0(f r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "animation");
        float r6 = r5.getAnimatedFraction();
        if (r4.t == false) goto L5;
    L11:
        r4.t = false;
        return;
    L5:
        if (r6 <= 0.5d) goto L11;
        r4.t = true;
        RecycleImageView r7 = r4.c.h;
        com.yy.hiyo.channel.component.topact.bean.b r8 = r4.q;
        if (r8 == null) goto L9;
        String r9 = r8.e();
    L10:
        com.yy.base.imageloader.g.R(r7, r9, R.drawable.icon_anchor_default);
        return;
    L9:
        r9 = null;
        goto L10
    }

    private final void j0() {
        com.yy.weight.bubble.g r2 = null;
        View r0 = View.inflate(getContext(), R.layout.anchor_top_pop, null);
        View r1 = r0.findViewById(R.id.tv_tip);
        Intrinsics.checkNotNullExpressionValue(r1, "contentView.findViewById(R.id.tv_tip)");
        this.n = (YYTextView) r1;
        View r3 = r0.findViewById(R.id.anchor_pop_container);
        Intrinsics.checkNotNullExpressionValue(r3, "contentView.findViewById….id.anchor_pop_container)");
        BubbleFrameLayout r4 = (BubbleFrameLayout) r3;
        r4.setFillColor(x0.b(R.color.color_ffc102));
        com.yy.weight.bubble.g r5 = new com.yy.weight.bubble.g(r0, r4);
        this.m = r5;
        r5.k(5000);
        com.yy.weight.bubble.g r6 = this.m;
        if (r6 != null) goto L5;
        Intrinsics.x("popWindow");
    L6:
        r2.m(false);
        return;
    L5:
        r2 = r6;
        goto L6
    }

    private final void k0() {
        com.yy.hiyo.channel.component.topact.bean.b r0 = this.q;
        if (r0 == null) goto L16;
        String r1 = r0.c();
        if (r1 == null) goto L17;
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L11;
        i0 r3 = (i0) r2.U(i0.class);
        if (r3 == null) goto L11;
        r3.nO(r1);
    L11:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.e(this.w);
        com.yy.weight.bubble.g r4 = this.m;
        if (r4 != null) goto L14;
        Intrinsics.x("popWindow");
        r4 = null;
    L14:
        r4.dismiss();
        return;
    L17:
        return;
    }

    private final void n0(String r6, int r7) {
        String r2 = null;
        if (this.c.l.m() == false) goto L16;
        String r0 = this.g;
        if (r0 != null) goto L8;
        Intrinsics.x("lastLoadUrl");
        r0 = null;
    L8:
        if (Intrinsics.c(r0, r6) == false) goto L16;
        if (this.f != (-1)) goto L14;
        if (r7 != (-1)) goto L14;
        m.l("AnchorTaskEntranceView", "playSvga| svga already play", new Object[0]);
        return;
    L14:
        this.f = r7;
        this.c.l.setLoops(r7);
        this.c.l.A();
        m.l("AnchorTaskEntranceView", "playSvga| same svga change loopCount: " + this.f, new Object[0]);
        return;
    L16:
        this.g = r6;
        this.f = r7;
        this.c.l.setLoops(r7);
        this.c.l.setFillMode(SVGAImageView.FillMode.Forward);
        this.c.l.setCallback(this.y);
        YYSvgaImageView r8 = this.c.l;
        String r9 = this.g;
        if (r9 != null) goto L19;
        Intrinsics.x("lastLoadUrl");
        r9 = null;
    L19:
        com.yy.framework.core.ui.svga.i.l(r8, r9, new b(this));
        StringBuilder r10 = new StringBuilder();
        r10.append("playSvga|  load svgaUrl:");
        String r11 = this.g;
        if (r11 != null) goto L22;
        Intrinsics.x("lastLoadUrl");
    L23:
        r10.append(r2);
        r10.append(" lastRepeat: ");
        r10.append(this.f);
        m.l("AnchorTaskEntranceView", r10.toString(), new Object[0]);
        return;
    L22:
        r2 = r11;
        goto L23
    }

    private final void o0(int r11, boolean r12) {
        int r0 = R.drawable.progress_a6f8e71c_2_bg;
        int r4 = R.drawable.progress_a6f8e71c_bg_b;
        if (r12 == false) goto L27;
        boolean r13 = false;
        if (r11 != R.drawable.progress_f8e71c_bg) goto L7;
    L6:
        boolean r5 = true;
    L10:
        if (r5 == false) goto L12;
        r4 = R.drawable.progress_f8e71c_bg_b;
    L26:
        this.i = r4;
    L45:
        int r14 = this.i;
        if (r11 == r14) goto L49;
        this.c.j.setStyle(r14);
        return;
    L49:
        return;
    L12:
        if (r11 != R.drawable.progress_a6ff00dd_bg) goto L14;
    L13:
        boolean r2 = true;
    L17:
        if (r2 == false) goto L19;
        r4 = R.drawable.progress_a6ff00dd_bg_b;
        goto L26
    L19:
        if (r11 != R.drawable.progress_a6f8e71c_bg) goto L21;
    L20:
        r13 = true;
    L23:
        if (r13 == true) goto L26;
        r4 = R.drawable.progress_ff2cec_bg_b;
        goto L26
    L21:
        if (r11 != R.drawable.progress_a6f8e71c_2_bg) goto L23;
    L14:
        if (r11 == R.drawable.progress_a6ff00dd_2_bg) goto L13;
        r2 = false;
        goto L17
    L7:
        if (r11 == R.drawable.progress_f8e71c_2_bg) goto L6;
        r5 = false;
        goto L10
    L27:
        if (r11 == R.drawable.progress_f8e71c_bg_b) goto L29;
        boolean r15 = this.b;
        if (r11 != R.drawable.progress_a6ff00dd_bg_b) goto L37;
        if (r15 == false) goto L36;
        r0 = R.drawable.progress_a6ff00dd_2_bg;
    L44:
        this.i = r0;
        goto L45
    L36:
        r0 = R.drawable.progress_a6ff00dd_bg;
        goto L44
    L37:
        if (r11 != R.drawable.progress_a6f8e71c_bg_b) goto L41;
        if (r15 == true) goto L44;
        r0 = R.drawable.progress_a6f8e71c_bg;
        goto L44
    L41:
        if (r15 == false) goto L43;
        r0 = R.drawable.progress_ff2cec_2_bg;
        goto L44
    L43:
        r0 = R.drawable.progress_ff2cec_bg;
        goto L44
    L29:
        if (this.b == false) goto L31;
        r0 = R.drawable.progress_f8e71c_2_bg;
        goto L44
    L31:
        r0 = R.drawable.progress_f8e71c_bg;
        goto L44
    }

    private final void p0(long r4, long r6) {
        int r5 = (int) r4;
        int r7 = R.drawable.bg_shadow_anchor_f8e71c;
        if (r5 != 1) goto L7;
    L4:
        this.j = R.drawable.icon_sweep_yellow;
        this.k = R.drawable.icon_bg_yellow;
    L5:
        this.l = r7;
        f0(r5);
        if (r6 != 1) goto L13;
        this.j = R.drawable.icon_sweep_white;
    L13:
        this.c.j.V(this.i, this.j);
        this.c.b.setBackground(x0.e(this.k));
        this.c.d.setImageResource(this.l);
        return;
    L7:
        if (r5 == 3) goto L4;
        this.j = R.drawable.icon_sweep_red;
        this.k = R.drawable.icon_bg;
        r7 = R.drawable.bg_shadow_anchor_mission;
        goto L5
    }

    private final void q0(String r9, long r10) {
        m.l("AnchorTaskEntranceView", "showPopWindow " + r10, new Object[0]);
        RelativePos r0 = new RelativePos(0, 2);
        YYTextView r2 = this.n;
        com.yy.weight.bubble.g r5 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("bubbleTextView");
        r2 = null;
    L5:
        r2.setText(r9);
        if (r10 <= 0) goto L8;
        long r11 = r10 * ((long) 1000);
    L9:
        com.yy.weight.bubble.g r12 = this.m;
        if (r12 != null) goto L12;
        Intrinsics.x("popWindow");
        r12 = null;
    L12:
        r12.k(r11);
        com.yy.weight.bubble.g r13 = this.m;
        if (r13 != null) goto L16;
        Intrinsics.x("popWindow");
        r13 = null;
    L16:
        if (r13.isShowing() == false) goto L19;
        m.l("AnchorTaskEntranceView", "showPopWindow return  tipRealExpire " + r11, new Object[0]);
        return;
    L19:
        YYTextView r14 = this.n;
        if (r14 != null) goto L22;
        Intrinsics.x("bubbleTextView");
        r14 = null;
    L22:
        r14.setOnClickListener(new com.yy.hiyo.channel.component.topact.e(this));
        com.yy.weight.bubble.g r15 = this.m;
        if (r15 != null) goto L25;
        Intrinsics.x("popWindow");
    L26:
        r5.s(this, r0, 0, 0);
        return;
    L25:
        r5 = r15;
        goto L26
    L8:
        r11 = 5000;
        goto L9
    }

    private static final void r0(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.weight.bubble.g r2 = r0.m;
        if (r2 != null) goto L5;
        Intrinsics.x("popWindow");
        r2 = null;
    L5:
        r2.dismiss();
        r0.k0();
    }

    private final void t0() {
        ObjectAnimator r0 = this.s;
        if (r0 == null) goto L6;
        r0.end();
    L6:
        if (this.s != null) goto L8;
        this.s = getHeartBeatAnim();
    L8:
        ObjectAnimator r1 = this.s;
        if (r1 == null) goto L12;
        r1.start();
        return;
    }

    private final void u0() {
        ObjectAnimator r0 = this.r;
        if (r0 == null) goto L6;
        r0.end();
    L6:
        if (this.r != null) goto L8;
        this.r = getScaleAnim();
    L8:
        ObjectAnimator r1 = this.r;
        if (r1 == null) goto L12;
        r1.start();
        return;
    }

    private final void v0(String r5) {
        this.o = r5;
        float r6 = (this.c.m.getPaint().measureText(this.o) + this.c.m.getPaddingStart()) + this.c.m.getPaddingEnd();
        int r0 = this.v;
        if (r6 <= r0) goto L5;
        r6 = r0;
    L5:
        Float.valueOf((this.c.m.getPaint().measureText(this.o) + this.c.m.getPaddingStart()) + this.c.m.getPaddingEnd()).floatValue();
        int r1 = com.yy.appbase.f.a;
        int r2 = this.c.m.getWidth();
        ValueAnimator r3 = this.u;
        if (r3 != null) goto L8;
    L10:
        boolean r4 = false;
    L11:
        if (r4 == false) goto L15;
        ValueAnimator r7 = this.u;
        if (r7 == null) goto L15;
        r7.end();
    L15:
        ValueAnimator r8 = com.yy.base.ani.h.ofInt(new int[]{r2, com.yy.appbase.f.a, (int) r6});
        this.u = r8;
        if (r8 == null) goto L18;
        r8.addUpdateListener(this.z);
    L18:
        ValueAnimator r9 = this.u;
        if (r9 == null) goto L21;
        r9.addListener(new d(this));
    L21:
        com.yy.base.ani.a.c(this.u, this.c.m, "AnchorTaskEntranceView_tvContent");
        ValueAnimator r10 = this.u;
        if (r10 == null) goto L25;
        r10.setDuration(1400);
    L25:
        ValueAnimator r11 = this.u;
        if (r11 == null) goto L29;
        r11.setStartDelay(1800);
    L29:
        ValueAnimator r12 = this.u;
        if (r12 == null) goto L33;
        r12.start();
        return;
    L33:
        return;
    L8:
        if (r3.isStarted() != true) goto L10;
        r4 = true;
        goto L11
    }

    private final void w0() {
        this.c.l.setVisibility(4);
        this.c.l.I();
    }

    private final void x0() {
        YYTextView r0 = this.c.m;
        com.yy.hiyo.channel.component.topact.bean.b r1 = this.q;
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.d();
    L6:
        r0.setText(r3);
        RecycleImageView r4 = this.c.h;
        com.yy.hiyo.channel.component.topact.bean.b r5 = this.q;
        if (r5 == null) goto L9;
        r2 = r5.e();
    L9:
        com.yy.base.imageloader.g.R(r4, CommonExtensionsKt.C(r2, 24, 0, false, 6, null), R.drawable.icon_anchor_default);
        return;
    L5:
        r3 = null;
        goto L6
    }

    public final void B0(@NotNull com.yy.hiyo.channel.component.topact.bean.b r2, @Nullable Boolean r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "mEntranceBroInfo");
        if (Intrinsics.c(r2, this.q) == false) goto L6;
        m.d("AnchorTaskEntranceView", "updateEntrance return the same data", new Object[0]);
        return;
    L6:
        this.c.j.X();
        z0(r2, r3, r4);
    }

    public final void E0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "mCurCount");
        this.c.n.setText(r2);
    }

    public void g0(boolean r8) {
        this.x = r8;
        ViewGroup.LayoutParams r0 = this.c.l.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        ViewGroup.LayoutParams r2 = this.c.h.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2;
        ViewGroup.LayoutParams r4 = this.c.k.getLayoutParams();
        ViewGroup.LayoutParams r5 = this.c.i.getLayoutParams();
        if (r8 == false) goto L9;
        int r6 = w0.d(20.0f);
        int r7 = w0.d(8.0f);
        ((ViewGroup.MarginLayoutParams) r1).width = r6;
        ((ViewGroup.MarginLayoutParams) r1).height = r6;
        r1.setMarginStart(r7);
        this.c.l.setLayoutParams(r1);
        ((ViewGroup.MarginLayoutParams) r3).width = r6;
        ((ViewGroup.MarginLayoutParams) r3).height = r6;
        r3.setMarginStart(r7);
        this.c.h.setLayoutParams(r3);
        r4.width = r6;
        this.c.k.setLayoutParams(r4);
        if (r5 == null) goto L8;
        r5.height = r6;
    L8:
        this.c.i.setMinWidth(w0.d(80.0f));
    L14:
        this.c.i.setLayoutParams(r5);
        o0(this.c.j.getProgressDrawableId(), r8);
        return;
    L9:
        ((ViewGroup.MarginLayoutParams) r1).width = w0.d(29.0f);
        ((ViewGroup.MarginLayoutParams) r1).height = w0.d(29.0f);
        r1.setMarginStart(0);
        this.c.l.setLayoutParams(r1);
        ((ViewGroup.MarginLayoutParams) r3).width = w0.d(24.0f);
        ((ViewGroup.MarginLayoutParams) r3).height = w0.d(24.0f);
        r3.setMarginStart(0);
        this.c.h.setLayoutParams(r3);
        r4.width = w0.d(24.0f);
        this.c.k.setLayoutParams(r4);
        if (r5 == null) goto L13;
        r5.height = -2;
    L13:
        this.c.i.setMinWidth(0);
        goto L14
    }

    @Nullable
    public final com.yy.hiyo.wallet.base.revenue.gift.param.c getLeftIconLocationParam() {
        if (getVisibility() == 0) goto L6;
        return null;
    L6:
        int[] r0 = new int[2];
        if (this.c.h.getVisibility() != 0) goto L11;
        View r1 = this.c.h;
        String r2 = "{\n            binding.iconImg\n        }";
    L9:
        Intrinsics.checkNotNullExpressionValue(r1, r2);
    L14:
        r1.getLocationInWindow(r0);
        return com.yy.hiyo.wallet.base.revenue.gift.param.c.e().g(r1.getMeasuredHeight()).h(r1.getMeasuredWidth()).i(r0[0]).j(r0[1]).f();
    L11:
        if (this.c.l.getVisibility() != 0) goto L13;
        r1 = this.c.l;
        r2 = "{\n            binding.svgaImg\n        }";
        goto L9
    L13:
        r1 = this;
        goto L14
    }

    public final boolean getUseNewUi() {
        return this.b;
    }

    @Override // com.yy.weight.rclayout.RCRelativeLayout, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void m0() {
        ObjectAnimator r0 = this.r;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        ValueAnimator r1 = this.u;
        if (r1 == null) goto L8;
        r1.end();
    L8:
        com.yy.weight.bubble.g r2 = this.m;
        if (r2 != null) goto L11;
        Intrinsics.x("popWindow");
        r2 = null;
    L11:
        r2.dismiss();
        ObjectAnimator r3 = this.d;
        if (r3 == null) goto L14;
        r3.end();
    L14:
        ValueAnimator r4 = this.h;
        if (r4 == null) goto L17;
        r4.end();
    L17:
        this.c.j.X();
        this.c.g.g0();
        w0();
    }

    public final void setViewVisibility(int r2) {
        if (this.c.i.getVisibility() == r2) goto L6;
        if (r2 != 0) goto L6;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.x5();
    L6:
        this.c.i.setVisibility(r2);
    }

    public final void z0(@NotNull final com.yy.hiyo.channel.component.topact.bean.b r13, @Nullable Boolean r14, boolean r15) {
        Intrinsics.checkNotNullParameter(r13, "mEntranceBroInfo");
        this.q = r13;
        m.l("AnchorTaskEntranceView", "msg : " + r13.d() + " giftType : " + r13.b() + " curWindowShow " + r15, new Object[0]);
        Long r0 = r13.g();
        if (r0 == null) goto L6;
        p0(r0.longValue(), r13.l());
    L6:
        if (Intrinsics.c(r14, Boolean.TRUE) == false) goto L8;
    L14:
        this.w = 0;
        boolean r16 = h0(r13);
        RecycleImageView r17 = this.c.h;
        if (r16 == false) goto L17;
        int r3 = 4;
    L18:
        r17.setVisibility(r3);
        this.c.k.setVisibility(4);
        long r5 = 0;
        if (r16 == true) goto L30;
        Long r7 = r13.b();
        if (r7 == null) goto L23;
        long r8 = r7.longValue();
    L25:
        if (r8 != 1) goto L30;
        v0(r13.d());
        u0();
        Float r18 = r13.f();
        if (r18 == null) goto L29;
        this.c.j.W(r18.floatValue(), 0);
        F0(true);
    L29:
        this.w = 1;
    L75:
        Long r19 = r13.b();
        if (r19 == null) goto L79;
        r5 = r19.longValue();
    L79:
        if (r5 == 4) goto L82;
        this.c.g.setVisibility(8);
        this.c.g.g0();
        return;
    L82:
        return;
    L23:
        r8 = 0;
    L30:
        if (r16 == true) goto L42;
        Long r9 = r13.b();
        if (r9 == null) goto L34;
        long r10 = r9.longValue();
    L36:
        if (r10 != 2) goto L42;
        v0(r13.d());
        Float r110 = r13.f();
        if (r110 == null) goto L40;
        this.c.j.W(r110.floatValue(), 0);
        F0(true);
    L40:
        t0();
        int r111 = 2;
    L41:
        this.w = r111;
        goto L75
    L34:
        r10 = 0;
    L42:
        if (r16 == true) goto L53;
        Long r112 = r13.b();
        if (r112 == null) goto L46;
        long r11 = r112.longValue();
    L48:
        if (r11 != 3) goto L53;
        Float r113 = r13.f();
        if (r113 == null) goto L52;
        this.c.j.W(r113.floatValue(), 0);
        this.c.b.setVisibility(4);
        this.c.d.setVisibility(4);
        this.c.j.setVisibility(4);
    L52:
        this.c.k.setVisibility(0);
        x0();
        r111 = 3;
        goto L41
    L46:
        r11 = 0;
    L53:
        Long r114 = r13.b();
        if (r114 == null) goto L56;
        long r12 = r114.longValue();
    L58:
        if (r12 != 4) goto L61;
        this.c.g.setVisibility(0);
        this.c.g.f0();
        this.c.b.setVisibility(4);
        this.c.c.setVisibility(4);
        this.c.d.setVisibility(4);
        this.c.j.setVisibility(4);
        goto L75
    L61:
        if (r13.m() == null) goto L71;
        com.yy.hiyo.channel.component.topact.bean.b.a r115 = r13.m();
        if (r115 == null) goto L67;
        Long r116 = r115.a();
        if (r116 == null) goto L67;
        long r20 = r116.longValue();
    L69:
        if (r20 <= 0) goto L71;
        e0();
        this.w = 4;
    L67:
        r20 = 0;
    L71:
        Float r117 = r13.f();
        if (r117 == null) goto L74;
        float r118 = r117.floatValue();
        F0(true);
        this.c.j.W(r118, (int) r13.k());
    L74:
        x0();
        goto L75
    L56:
        r12 = 0;
        goto L58
    L17:
        r3 = 0;
        goto L18
    L8:
        if (TextUtils.isEmpty(r13.o()) == true) goto L14;
        if (r15 == false) goto L14;
        if (this.c.i.getVisibility() != 8) goto L13;
        u.X(new com.yy.hiyo.channel.component.topact.d(this, r13), 500);
        goto L14
    L13:
        q0(r13.o(), r13.n());
        goto L14
    }
}
