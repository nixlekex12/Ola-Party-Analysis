package com.yy.hiyo.channel.plugins.audiopk.pk.contribution;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.widget.SvgaProgressView;
import com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.AudioPkDoubleTimeView;
import com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.AudioSvgaProgress;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.ThemeImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.pk.base.gift.PkGiftActionType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public class m extends YYRelativeLayout {
    private com.yy.hiyo.dyres.inner.d A;
    private long B;
    private long C;
    private boolean D;

    @Nullable
    private Function0<Unit> E;

    @NotNull
    private com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a F;

    @NotNull
    private final RecycleImageView G;

    @NotNull
    private final RecycleImageView H;

    @NotNull
    private final YYTextView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private final YYTextView f953J;

    @NotNull
    private final YYTextView K;

    @NotNull
    private final AudioSvgaProgress L;

    @NotNull
    private final SVGAImageView M;

    @NotNull
    private final ThemeImageView N;

    @NotNull
    private final ThemeImageView O;

    @NotNull
    private final ThemeImageView P;

    @NotNull
    private final ThemeImageView Q;

    @NotNull
    private final ThemeImageView R;

    @NotNull
    private final ThemeImageView S;

    @NotNull
    private final ThemeImageView T;

    @NotNull
    private final AudioPkDoubleTimeView U;

    @NotNull
    private final YYFrameLayout V;

    @NotNull
    private final AudioPkDoubleTimeView W;

    @NotNull
    private final com.yy.hiyo.channel.plugins.audiopk.pk.contribution.b a;

    @NotNull
    private final YYFrameLayout a0;

    @NotNull
    private final Function2<com.yy.hiyo.pk.base.audio.bean.a, Boolean, Unit> b;

    @NotNull
    private final RecycleImageView b0;
    private int c;
    private int c0;
    private int d;
    private boolean d0;
    private long e0;
    private int f;
    private int f0;
    private int g;

    @Nullable
    private com.yy.hiyo.channel.plugins.audiopk.widget.theme.a h;
    private int i;
    private int j;
    private boolean k;
    private int l;
    private int m;

    @Nullable
    private ObjectAnimator n;
    private final int o;
    private final int p;
    private final int q;
    private int r;

    @Nullable
    private com.yy.hiyo.pk.base.audio.bean.c s;

    @Nullable
    private ValueAnimator t;

    @NotNull
    private ValueAnimator.AnimatorUpdateListener u;

    @Nullable
    private ValueAnimator v;

    @Nullable
    private PopupWindow w;
    private com.yy.hiyo.dyres.inner.d x;
    private com.yy.hiyo.dyres.inner.d y;
    private com.yy.hiyo.dyres.inner.d z;

    public static final class a implements com.yy.hiyo.channel.plugins.audiopk.widget.theme.f {
        final /* synthetic */ m a;

        a(m r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.f
        public void a(int r1, boolean r2, @Nullable com.yy.hiyo.dyres.inner.d r3, @Nullable Integer r4) {
            if (r1 != m.Z(this.a)) goto L5;
            return;
        L5:
            m.g0(this.a, r1);
            m r5 = this.a;
            m.h0(r5, m.Z(r5));
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ m a;
        final /* synthetic */ boolean b;

        b(m r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r7) {
            Intrinsics.checkNotNullParameter(r7, "animation");
            m.c0(this.a).setAlpha(1.0f);
            if (this.b == false) goto L5;
            SvgaProgressView.v3(m.c0(this.a), 0, false, 2, null);
            return;
        L5:
            SvgaProgressView.y3(m.c0(this.a), 0, false, 2, null);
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

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ m a;
        final /* synthetic */ int b;

        c(m r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r2) {
            m.d0(this.a, false);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            m.d0(this.a, false);
            m.i0(this.a, this.b);
            m.f0(this.a, this.b);
            m.b0(this.a).A();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(@NotNull Context r9, @NotNull com.yy.hiyo.channel.plugins.audiopk.pk.contribution.b r10, @NotNull Function2<? super com.yy.hiyo.pk.base.audio.bean.a, ? super Boolean, Unit> r11) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "pkCallback");
        Intrinsics.checkNotNullParameter(r11, "onItemListener");
        super(r9);
        this.a = r10;
        this.b = r11;
        this.c = 50;
        this.f = 100;
        this.g = 4;
        this.i = TeamTheme.TEAM_THEME_NONE.getValue();
        this.l = -1;
        this.m = this.c;
        this.u = new h(this);
        this.x = com.yy.hiyo.pk.base.a.r;
        this.y = com.yy.hiyo.pk.base.a.t;
        this.z = com.yy.hiyo.channel.plugins.audiopk.b.G;
        this.A = com.yy.hiyo.channel.plugins.audiopk.b.F;
        this.c0 = 1;
        this.f0 = this.i;
        View.inflate(r9, getLayoutId(), this);
        View r0 = findViewById(R.id.pk_gift_left_flag);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.pk_gift_left_flag)");
        RecycleImageView r1 = (RecycleImageView) r0;
        this.G = r1;
        View r2 = findViewById(R.id.pk_flag_right_view);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.pk_flag_right_view)");
        RecycleImageView r3 = (RecycleImageView) r2;
        this.H = r3;
        View r4 = findViewById(R.id.pk_contribution_owner_score_tv);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.pk_contribution_owner_score_tv)");
        YYTextView r5 = (YYTextView) r4;
        this.I = r5;
        View r6 = findViewById(R.id.pk_contribution_other_score_tv);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.pk_contribution_other_score_tv)");
        YYTextView r7 = (YYTextView) r6;
        this.f953J = r7;
        View r8 = findViewById(R.id.pk_contribution_warning_flag);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.pk_contribution_warning_flag)");
        YYTextView r12 = (YYTextView) r8;
        this.K = r12;
        View r13 = findViewById(R.id.svgaProgress);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.svgaProgress)");
        AudioSvgaProgress r14 = (AudioSvgaProgress) r13;
        this.L = r14;
        View r15 = findViewById(R.id.pk_contribution_center_svga_v);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.pk_contribution_center_svga_v)");
        this.M = (SVGAImageView) r15;
        View r16 = findViewById(R.id.pk_contribution_owner_flag_iv);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.pk_contribution_owner_flag_iv)");
        this.N = (ThemeImageView) r16;
        View r17 = findViewById(R.id.pk_contribution_other_flag_iv);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.pk_contribution_other_flag_iv)");
        this.O = (ThemeImageView) r17;
        View r18 = findViewById(R.id.pk_contribution_owner_bottom_flag_iv);
        Intrinsics.checkNotNullExpressionValue(r18, "findViewById(R.id.pk_con…ion_owner_bottom_flag_iv)");
        this.P = (ThemeImageView) r18;
        View r19 = findViewById(R.id.pk_contribution_other_bottom_flag_iv);
        Intrinsics.checkNotNullExpressionValue(r19, "findViewById(R.id.pk_con…ion_other_bottom_flag_iv)");
        this.Q = (ThemeImageView) r19;
        View r20 = findViewById(R.id.pk_contribution_progress_owner_iv);
        Intrinsics.checkNotNullExpressionValue(r20, "findViewById(R.id.pk_con…bution_progress_owner_iv)");
        this.R = (ThemeImageView) r20;
        View r21 = findViewById(R.id.pk_contribution_progress_other_iv);
        Intrinsics.checkNotNullExpressionValue(r21, "findViewById(R.id.pk_con…bution_progress_other_iv)");
        this.S = (ThemeImageView) r21;
        View r22 = findViewById(R.id.pk_contribution_warning_area);
        Intrinsics.checkNotNullExpressionValue(r22, "findViewById(R.id.pk_contribution_warning_area)");
        this.T = (ThemeImageView) r22;
        View r23 = findViewById(R.id.pk_gift_owner_flag);
        Intrinsics.checkNotNullExpressionValue(r23, "findViewById(R.id.pk_gift_owner_flag)");
        this.U = (AudioPkDoubleTimeView) r23;
        View r24 = findViewById(R.id.leftFlagContainer);
        Intrinsics.checkNotNullExpressionValue(r24, "findViewById(R.id.leftFlagContainer)");
        this.V = (YYFrameLayout) r24;
        View r25 = findViewById(R.id.pk_gift_other_flag);
        Intrinsics.checkNotNullExpressionValue(r25, "findViewById(R.id.pk_gift_other_flag)");
        this.W = (AudioPkDoubleTimeView) r25;
        View r26 = findViewById(R.id.rightFlagContainer);
        Intrinsics.checkNotNullExpressionValue(r26, "findViewById(R.id.rightFlagContainer)");
        this.a0 = (YYFrameLayout) r26;
        View r27 = findViewById(R.id.pkGiftReductionAreaIv);
        Intrinsics.checkNotNullExpressionValue(r27, "findViewById(R.id.pkGiftReductionAreaIv)");
        this.b0 = (RecycleImageView) r27;
        setLayoutParams(new ViewGroup.LayoutParams(-1, w0.d(81.0f)));
        setLayoutDirection(3);
        KeyEvent.Callback r110 = findViewById(R.id.pk_contribution_bottom);
        Intrinsics.checkNotNullExpressionValue(r110, "findViewById<BasePkContr…d.pk_contribution_bottom)");
        com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a r111 = (com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a) r110;
        this.F = r111;
        r111.setOnItemListener(r11);
        r1.setOnClickListener(new i(this));
        r3.setOnClickListener(new j(this));
        FontUtils.FontType r112 = FontUtils.FontType.HagoNumber;
        r5.setTypeface(FontUtils.b(r112));
        r7.setTypeface(FontUtils.b(r112));
        r12.setTypeface(FontUtils.b(r112));
        r14.setDimensionRatio(18.0f);
        this.r = w0.d(16.0f);
        int r28 = w0.j(r9) - (this.r * 2);
        this.o = r28;
        int r29 = (r28 / w0.d(10.0f)) * this.g;
        this.f = r29;
        this.c = r29 / 2;
        this.p = w0.d(120.0f);
        this.q = w0.d(25.0f);
        int r30 = this.c;
        this.m = r30;
        c2(r30);
    }

    private final boolean B0(com.yy.hiyo.pk.base.audio.bean.c r6, com.yy.hiyo.pk.base.audio.bean.c r7) {
        if (r6 == null) goto L5;
        String r1 = r6.e();
    L6:
        if (r7 == null) goto L8;
        String r2 = r7.e();
    L10:
        if (kotlin.text.h.A(r1, r2, false, 2, null) == false) goto L21;
        if (r6 == null) goto L13;
        String r8 = r6.a();
    L14:
        if (r7 == null) goto L16;
        String r9 = r7.a();
    L18:
        if (kotlin.text.h.A(r8, r9, false, 2, null) == false) goto L22;
        return true;
    L22:
        return false;
    L16:
        r9 = null;
        goto L18
    L13:
        r8 = null;
        goto L14
    L21:
        return false;
    L8:
        r2 = null;
        goto L10
    L5:
        r1 = null;
        goto L6
    }

    private final void C1(boolean r5) {
        if (this.L.getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        ObjectAnimator r1 = com.yy.base.ani.g.a(this.L, View.ALPHA, new float[]{1.0f, 0.0f});
        r1.setDuration(1500);
        r1.setRepeatCount(0);
        r1.addListener(new b(this, r5));
        r1.start();
        return;
    L9:
        return;
    L5:
        r0 = false;
        goto L6
    }

    private static final void E0(m r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "animator");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Int");
        int r4 = ((Integer) r3).intValue();
        r1.c2(r4);
        r1.d2(r4);
        r1.Z1(r4);
        r1.m = r4;
    }

    private final void H1() {
        if (this.k == true) goto L5;
    L17:
        this.T.setVisibility(8);
        return;
    L5:
        if (this.m > this.j) goto L17;
        ValueAnimator r0 = this.v;
        if (r0 == null) goto L10;
        Boolean r1 = Boolean.valueOf(r0.isRunning());
    L12:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L15;
        this.T.setVisibility(0);
        return;
    L15:
        this.T.setVisibility(0);
        ObjectAnimator r2 = com.yy.base.ani.g.a(this.T, View.ALPHA, new float[]{0.6f, 1.0f, 0.6f});
        r2.setDuration(1500);
        r2.setRepeatMode(1);
        r2.setRepeatCount(-1);
        this.v = r2;
        Intrinsics.e(r2);
        r2.start();
        return;
    L10:
        r1 = null;
        goto L12
    }

    private static final void N0(m r7, String r8, int r9) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$tips");
        if (r7.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L8;
        r7.n0();
    L8:
        YYTextView r2 = r7.getJoinButtonTV();
        if (r2 != null) goto L11;
        return;
    L11:
        Context r4 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        LayoutInflater r5 = LayoutInflater.from(r4);     // Catch: Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L14
        com.yy.hiyo.channel.plugins.audiopk.databinding.b r0 = com.yy.hiyo.channel.plugins.audiopk.databinding.b.c(r5);     // Catch: Exception -> L14
    L16:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(AudioPkWa…tnBubbleBinding::inflate)");
        r0.c.setText(r8);
        r0.b.setFillColor(r9);
        r0.b.setArrowTo(r2);
        r0.b().requestLayout();
        final PopupWindow r10 = new PopupWindow(r0.b(), -2, -2);
        r10.setOutsideTouchable(true);
        r10.setBackgroundDrawable(new ColorDrawable(0));
        androidx.core.widget.n.c(r10, r2, CommonExtensionsKt.d(-50).intValue(), 0, 81);
        r7.w = r10;
        r7.postDelayed(new l(r10), 10000);
        return;
    L14:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r4, e);
        LayoutInflater r6 = LayoutInflater.from(r4);
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");
        r0 = com.yy.hiyo.channel.plugins.audiopk.databinding.b.c(r6);
        goto L16
    L5:
        r1 = false;
        goto L6
    }

    private static final void O0(PopupWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "$window");
        r1.dismiss();
    }

    private final void O1() {
        this.T.setVisibility(8);
        ValueAnimator r0 = this.v;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    private final void P0(boolean r7, boolean r8, long r9) {
        if (r8 == true) goto L4;
        AudioSvgaProgress r0 = this.L;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.pk.base.a.q;
        Intrinsics.checkNotNullExpressionValue(r1, "pk_progress_freeze_bg");
        Intrinsics.checkNotNullExpressionValue(r1, "pk_progress_freeze_bg");
        r0.z3(r1, r1);
    L9:
        this.L.s3();
        if (r7 == false) goto L14;
        if (r8 == true) goto L13;
        j0(false);
    L13:
        this.L.u3(r9, true);
        return;
    L14:
        if (r8 == true) goto L16;
        j0(true);
    L16:
        this.L.w3(r9, true);
        return;
    L4:
        if (this.i != TeamTheme.TEAM_THEME_FIRE.getValue()) goto L6;
        AudioSvgaProgress r2 = this.L;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.pk.base.a.u;
        Intrinsics.checkNotNullExpressionValue(r3, "pk_progress_red");
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.pk.base.a.j;
        Intrinsics.checkNotNullExpressionValue(r4, "low_pk_progress_red");
        com.yy.hiyo.dyres.inner.d r5 = o0(r3, r4);
        com.yy.hiyo.dyres.inner.d r6 = com.yy.hiyo.pk.base.a.p;
        Intrinsics.checkNotNullExpressionValue(r6, "pk_progress_blue");
        com.yy.hiyo.dyres.inner.d r10 = com.yy.hiyo.pk.base.a.f;
        Intrinsics.checkNotNullExpressionValue(r10, "low_pk_progress_blue");
        com.yy.hiyo.dyres.inner.d r11 = o0(r6, r10);
    L7:
        r2.z3(r5, r11);
        goto L9
    L6:
        r2 = this.L;
        com.yy.hiyo.dyres.inner.d r12 = com.yy.hiyo.pk.base.a.p;
        Intrinsics.checkNotNullExpressionValue(r12, "pk_progress_blue");
        com.yy.hiyo.dyres.inner.d r13 = com.yy.hiyo.pk.base.a.f;
        Intrinsics.checkNotNullExpressionValue(r13, "low_pk_progress_blue");
        r5 = o0(r12, r13);
        com.yy.hiyo.dyres.inner.d r14 = com.yy.hiyo.pk.base.a.u;
        Intrinsics.checkNotNullExpressionValue(r14, "pk_progress_red");
        com.yy.hiyo.dyres.inner.d r15 = com.yy.hiyo.pk.base.a.j;
        Intrinsics.checkNotNullExpressionValue(r15, "low_pk_progress_red");
        r11 = o0(r14, r15);
        goto L7
    }

    public static /* synthetic */ void S(m r0, String r1, int r2) {
        N0(r0, r1, r2);
    }

    private final void S1(int r6) {
        float r0 = 152.0f;
        if (r6 == 1) goto L42;
        if (r6 == 2) goto L35;
        r0 = 228.0f;
        if (r6 == 3) goto L26;
        if (r6 == 4) goto L18;
        if (r6 != 5) goto L54;
        int r7 = this.c0;
        if (r7 != 3) goto L13;
        if (r7 != 4) goto L13;
        return;
    L13:
        SVGAImageView r8 = this.M;
        ViewGroup.LayoutParams r1 = r8.getLayoutParams();
        if (r1 == null) goto L17;
    L45:
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) r1;
        r2.width = w0.d(r0);
        r8.setLayoutParams(r2);
        return;
    L17:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L54:
        return;
    L18:
        int r9 = this.c0;
        if (r9 != 3) goto L21;
        if (r9 != 5) goto L21;
        return;
    L21:
        r8 = this.M;
        r1 = r8.getLayoutParams();
        if (r1 != null) goto L45;
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L26:
        int r10 = this.c0;
        if (r10 != 4) goto L29;
        if (r10 != 5) goto L29;
        return;
    L29:
        r8 = this.M;
        r1 = r8.getLayoutParams();
        if (r1 != null) goto L45;
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L35:
        if (this.c0 == 1) goto L51;
        r8 = this.M;
        r1 = r8.getLayoutParams();
        if (r1 != null) goto L45;
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L51:
        return;
    L42:
        if (this.c0 == 2) goto L52;
        r8 = this.M;
        r1 = r8.getLayoutParams();
        if (r1 != null) goto L45;
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    public static /* synthetic */ void T(PopupWindow r0) {
        O0(r0);
    }

    public static /* synthetic */ void U(m r0, ValueAnimator r1) {
        E0(r0, r1);
    }

    private final void U1(int r3, com.yy.hiyo.dyres.inner.d r4, boolean r5) {
        if (r5 == true) goto L4;
        this.d0 = true;
    L4:
        DyResLoader.a.k(this.M, r4, new c(this, r3));
    }

    public static /* synthetic */ void V(m r0, View r1) {
        Y(r0, r1);
    }

    public static /* synthetic */ void W(m r0, View r1) {
        X(r0, r1);
    }

    private static final void X(m r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.pk.base.audio.bean.c r4 = r2.s;
        String r0 = null;
        if (r4 == null) goto L5;
        String r5 = r4.e();
    L7:
        if (CommonExtensionsKt.k(r5) == false) goto L17;
        c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L18;
        i0 r7 = (i0) r6.U(i0.class);
        if (r7 == null) goto L19;
        com.yy.hiyo.pk.base.audio.bean.c r8 = r2.s;
        if (r8 == null) goto L15;
        r0 = r8.f();
    L15:
        r7.nO(r0);
        return;
    L19:
        return;
    L18:
        return;
    L17:
        return;
    L5:
        r5 = null;
        goto L7
    }

    private static final void Y(m r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.pk.base.audio.bean.c r4 = r2.s;
        String r0 = null;
        if (r4 == null) goto L5;
        String r5 = r4.a();
    L7:
        if (CommonExtensionsKt.k(r5) == false) goto L17;
        c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L18;
        i0 r7 = (i0) r6.U(i0.class);
        if (r7 == null) goto L19;
        com.yy.hiyo.pk.base.audio.bean.c r8 = r2.s;
        if (r8 == null) goto L15;
        r0 = r8.b();
    L15:
        r7.nO(r0);
        return;
    L19:
        return;
    L18:
        return;
    L17:
        return;
    L5:
        r5 = null;
        goto L7
    }

    public static final /* synthetic */ int Z(m r0) {
        return r0.i;
    }

    private final void Z1(int r6) {
        int r7 = p0(r6);
        if (e0.f() == true) goto L6;
        r7 = this.f - r7;
    L6:
        float r0 = this.o * ((r7 - this.c) / this.f);
        ObjectAnimator r8 = this.n;
        if (r8 == null) goto L9;
        r8.end();
    L9:
        ObjectAnimator r9 = com.yy.base.ani.g.d(this.M, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{r0})});
        this.n = r9;
        if (r9 == null) goto L13;
        r9.setDuration(500);
    L13:
        ObjectAnimator r10 = this.n;
        if (r10 == null) goto L17;
        r10.start();
        return;
    }

    public static final /* synthetic */ SVGAImageView b0(m r0) {
        return r0.M;
    }

    public static final /* synthetic */ AudioSvgaProgress c0(m r0) {
        return r0.L;
    }

    private final void c2(int r4) {
        int r5 = p0(r4);
        ViewGroup.LayoutParams r0 = this.R.getLayoutParams();
        int r1 = (int) ((r5 / this.f) * this.o);
        if (r0 != null) goto L5;
        r0 = new RelativeLayout.LayoutParams(r1, w0.d(16.0f));
    L5:
        r0.width = r1;
        this.R.setLayoutParams(r0);
        this.L.C3((r5 * 100) / this.f);
    }

    public static final /* synthetic */ void d0(m r0, boolean r1) {
        r0.d0 = r1;
    }

    private final void d2(int r4) {
        int r0 = this.j;
        if (r0 > 0) goto L5;
        return;
    L5:
        if (r4 < r0) goto L11;
        if (this.T.getVisibility() != 0) goto L16;
        setWarningAreaVisible(false);
        return;
    L16:
        return;
    L11:
        if (this.T.getVisibility() != 0) goto L13;
        return;
    L13:
        if (this.k == false) goto L18;
        setWarningAreaVisible(true);
        int r5 = w0.d(1.0f);
        float r1 = ((this.j / this.f) * this.o) - r5;
        int r2 = this.r + r5;
        ViewGroup.LayoutParams r6 = this.T.getLayoutParams();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) r6;
        r7.width = (int) r1;
        r7.setMarginStart(r2);
        this.T.setLayoutParams(r7);
        return;
    }

    private final void e2(boolean r5) {
        if (this.K.getVisibility() == 0) goto L6;
        return;
    L6:
        if (r5 == false) goto L13;
        if (Intrinsics.c(this.K.getTag(), Integer.valueOf(R.drawable.audio_pk_progress_warning_win_icon)) == true) goto L19;
        this.K.setBackgroundResource(R.drawable.audio_pk_progress_warning_win_icon);
        this.K.setTag(Integer.valueOf(R.drawable.audio_pk_progress_warning_win_icon));
        float r1 = 16.0f;
        if (e0.i() == true) goto L16;
    L17:
        this.K.setPadding(w0.d(r1), this.K.getPaddingTop(), 0, this.K.getPaddingBottom());
        return;
    L16:
        YYTextView r6 = this.K;
        r6.setPadding(0, r6.getPaddingTop(), w0.d(r1), this.K.getPaddingBottom());
        return;
    L19:
        return;
    L13:
        if (Intrinsics.c(this.K.getTag(), Integer.valueOf(R.drawable.audio_pk_progress_warning_lost_icon)) == true) goto L20;
        this.K.setBackgroundResource(R.drawable.audio_pk_progress_warning_lost_icon);
        this.K.setTag(Integer.valueOf(R.drawable.audio_pk_progress_warning_lost_icon));
        r1 = 20.0f;
        if (e0.i() == false) goto L17;
    }

    public static final /* synthetic */ void f0(m r0, int r1) {
        r0.c0 = r1;
    }

    public static final /* synthetic */ void g0(m r0, int r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void h0(m r0, int r1) {
        r0.w(r1);
    }

    public static final /* synthetic */ void i0(m r0, int r1) {
        r0.S1(r1);
    }

    private final void j0(boolean r8) {
        if ((SystemClock.elapsedRealtime() - this.e0) < 500) goto L24;
        int r0 = this.c0;
        if (r0 == 5) goto L24;
        if (r0 == 3) goto L24;
        if (r0 == 4) goto L24;
        if (r0 == 1) goto L20;
        if (r0 == 2) goto L20;
        if (r0 == 3) goto L17;
        if (r0 == 4) goto L17;
        return;
    L17:
        if (r8 == false) goto L19;
        n1(this, 3, false, 2, null);
        return;
    L19:
        n1(this, 4, false, 2, null);
        return;
    L20:
        if (r8 == false) goto L22;
        n1(this, 1, false, 2, null);
        return;
    L22:
        n1(this, 2, false, 2, null);
        return;
    L24:
        com.yy.base.logger.m.l("PkContributionView", "checkSvgaDirection return " + this.c0 + ' ', new Object[0]);
    }

    public static /* synthetic */ void n1(m r0, int r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        r0.V0(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startDirectionSvgaStyle");
    }

    private final com.yy.hiyo.dyres.inner.d o0(com.yy.hiyo.dyres.inner.d r3, com.yy.hiyo.dyres.inner.d r4) {
        if (com.yy.base.g.e < 2) goto L6;
        return r3;
    L6:
        return r4;
    }

    private final int p0(int r4) {
        int r0 = this.g;
        if (r4 <= (r0 * 3)) goto L9;
        int r1 = this.f;
        if (r4 >= (r1 - (r0 * 3))) goto L8;
        return r4;
    L8:
        return r1 - (r0 * 3);
    L9:
        return r0 * 3;
    }

    private final int q0(int r3, float r4) {
        if (r3 != PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L5;
        return R.drawable.room_pk_gift_freeze;
    L5:
        boolean r0 = true;
        if (r4 != 2.0f) goto L8;
        boolean r5 = true;
    L9:
        if (r5 == false) goto L12;
        return R.drawable.icon_x2;
    L12:
        if (r4 == 1.2f) goto L15;
        r0 = false;
    L15:
        if (r0 == false) goto L17;
        return R.drawable.icon_x1;
    L17:
        return R.drawable.icon_pk_speed;
    L8:
        r5 = false;
        goto L9
    }

    private final void setWarningAreaVisible(boolean r4) {
        com.yy.base.logger.m.l("PkContributionView", "setWarningAreaVisible:" + r4, new Object[0]);
        if (r4 == false) goto L5;
        H1();
        return;
    L5:
        k0();
        O1();
    }

    private final void setWarningFlagVisible(boolean r3) {
        if (r3 == false) goto L4;
        this.K.setVisibility(0);
        float r4 = (((this.j / this.f) * this.o) + this.r) - this.q;
        ViewGroup.LayoutParams r0 = this.K.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        r1.setMarginStart((int) r4);
        this.K.setLayoutParams(r1);
        e2(!this.k);
        return;
    L4:
        this.K.setVisibility(8);
    }

    private final void t1(int r6) {
        ValueAnimator r0 = this.t;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        boolean r2 = false;
        ValueAnimator r1 = com.yy.base.ani.h.ofInt(new int[]{this.m, r6});
        this.t = r1;
        com.yy.base.ani.a.c(r1, this, "");
        ValueAnimator r3 = this.t;
        if (r3 == null) goto L9;
        r3.addUpdateListener(this.u);
        r3.setDuration(500);
        r3.start();
    L9:
        if (r6 <= this.c) goto L11;
        r2 = true;
    L11:
        e2(r2);
    }

    private final void w(int r5) {
        this.F.w(r5);
        boolean r1 = true;
        if (r5 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L5;
        this.y = com.yy.hiyo.pk.base.a.r;
        this.x = com.yy.hiyo.pk.base.a.t;
        this.z = com.yy.hiyo.channel.plugins.audiopk.b.F;
        this.A = com.yy.hiyo.channel.plugins.audiopk.b.G;
        boolean r0 = false;
    L7:
        if (e0.i() == false) goto L11;
        if (r0 == false) goto L12;
        r1 = false;
    L12:
        com.yy.base.logger.m.l("PkContributionView", "updateJoinScoreBg theme :" + r5, new Object[0]);
        SVGAImageView r6 = this.M;
        if (r1 == false) goto L15;
        float r2 = -1.0f;
    L16:
        r6.setScaleX(r2);
        z0();
        return;
    L15:
        r2 = 1.0f;
        goto L16
    L11:
        r1 = r0;
        goto L12
    L5:
        this.x = com.yy.hiyo.pk.base.a.r;
        this.y = com.yy.hiyo.pk.base.a.t;
        this.z = com.yy.hiyo.channel.plugins.audiopk.b.G;
        this.A = com.yy.hiyo.channel.plugins.audiopk.b.F;
        r0 = true;
        goto L7
    }

    public final boolean A0() {
        return this.D;
    }

    public final void B(boolean r2, boolean r3, int r4) {
        this.F.B(r2, r3, r4);
    }

    public final void F0(@NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r2, @NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r3) {
        Intrinsics.checkNotNullParameter(r2, "ownThemeBuilder");
        Intrinsics.checkNotNullParameter(r3, "otherThemeBuilder");
        this.P.setThemeBuilder(r2);
        this.Q.setThemeBuilder(r3);
    }

    public final void G() {
        this.F.G();
    }

    public final void G0(@NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r2, @NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r3) {
        Intrinsics.checkNotNullParameter(r2, "ownThemeBuilder");
        Intrinsics.checkNotNullParameter(r3, "otherThemeBuilder");
        this.N.setThemeBuilder(r2);
        this.O.setThemeBuilder(r3);
    }

    public final void H0(@NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r2, @NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r3) {
        Intrinsics.checkNotNullParameter(r2, "ownThemeBuilder");
        Intrinsics.checkNotNullParameter(r3, "otherThemeBuilder");
        this.R.setThemeBuilder(r2);
        this.S.setThemeBuilder(r3);
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.a r4 = r2.a();
        this.h = r4;
        Intrinsics.e(r4);
        r4.a(new a(this));
    }

    public final void I0(long r4, float r6, int r7) {
        if (r4 <= 0) goto L5;
        this.W.setVisibility(0);
        this.a0.setVisibility(4);
        this.O.setVisibility(4);
        this.W.lc(r4, q0(r7, r6));
        return;
    L5:
        v0();
    }

    public final void J0(long r10, int r12, int r13, float r14) {
        if (r12 != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L9;
        if (r10 <= 0) goto L7;
        P0(false, true, r10);
        return;
    L7:
        SvgaProgressView.y3(this.L, 0, false, 2, null);
        return;
    L9:
        if (r12 == PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L11;
        PkGiftActionType r11 = PkGiftActionType.ACTION_TYPE_THAW;
        if (r12 != r11.getValue()) goto L18;
        j0(true);
    L16:
        C1(false);
        return;
    L18:
        if (r12 != r11.getValue()) goto L20;
        return;
    L20:
        if (r12 != PkGiftActionType.ACTION_TYPE_NONE.getValue()) goto L28;
        SvgaProgressView.y3(this.L, 0, false, 2, null);
        return;
    L28:
        return;
    L11:
        if (r10 <= 0) goto L16;
        P0(false, false, r10);
    }

    public final void K0(long r4, float r6, int r7) {
        if (r4 > 0) goto L5;
        w0();
        return;
    L5:
        if (this.U.getVisibility() == 0) goto L9;
        this.U.setVisibility(0);
        if (r7 != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L9;
        this.a.A9();
    L9:
        this.V.setVisibility(4);
        this.N.setVisibility(4);
        this.U.lc(r4, q0(r7, r6));
    }

    public final void L0(long r7, int r9, int r10, float r11) {
        if (r9 != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L9;
        if (r7 <= 0) goto L7;
        P0(true, true, r7);
        return;
    L7:
        SvgaProgressView.v3(this.L, 0, false, 2, null);
        return;
    L9:
        if (r9 != PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L14;
        if (r7 <= 0) goto L16;
        P0(true, false, r7);
        return;
    L16:
        C1(true);
        return;
    L14:
        if (r9 != PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L18;
        j0(true);
        goto L16
    L18:
        if (r9 != PkGiftActionType.ACTION_TYPE_REDUCTION.getValue()) goto L20;
        return;
    L20:
        if (r9 == PkGiftActionType.ACTION_TYPE_NONE.getValue()) goto L7;
    }

    public final void M0(@NotNull final String r5, final int r6) {
        Intrinsics.checkNotNullParameter(r5, "tips");
        StringBuilder r0 = new StringBuilder();
        r0.append("showPopupTips ");
        r0.append(r5);
        r0.append(", ");
        r0.append(r6);
        r0.append(", ");
        if (getVisibility() != 0) goto L5;
        boolean r2 = true;
    L6:
        r0.append(r2);
        r0.append(", ");
        PopupWindow r1 = this.w;
        Boolean r3 = null;
        if (r1 == null) goto L9;
        Boolean r4 = Boolean.valueOf(r1.isShowing());
    L10:
        r0.append(r4);
        com.yy.base.logger.m.l("PkContributionView", r0.toString(), new Object[0]);
        PopupWindow r7 = this.w;
        if (r7 == null) goto L14;
        r3 = Boolean.valueOf(r7.isShowing());
    L14:
        if (com.yy.appbase.extension.a.a(r3) == false) goto L16;
        return;
    L16:
        postDelayed(new k(this, r5, r6), 200);
        return;
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = false;
        goto L6
    }

    public final void P1(@Nullable com.yy.hiyo.pk.base.audio.bean.c r10) {
        boolean r0 = B0(this.s, r10);
        this.s = r10;
        if (r0 == false) goto L5;
        return;
    L5:
        String r1 = null;
        if (r10 == null) goto L8;
        String r2 = r10.e();
    L10:
        if (CommonExtensionsKt.k(r2) == false) goto L16;
        RecycleImageView r3 = this.G;
        StringBuilder r7 = new StringBuilder();
        if (r10 == null) goto L14;
        String r8 = r10.e();
    L15:
        r7.append(r8);
        r7.append(x1.t(75, true));
        com.yy.base.imageloader.g.Q(r3, r7.toString());
        this.G.setVisibility(0);
        this.N.setVisibility(4);
    L17:
        if (r10 == null) goto L19;
        String r4 = r10.a();
    L21:
        if (CommonExtensionsKt.k(r4) == false) goto L26;
        RecycleImageView r5 = this.H;
        StringBuilder r6 = new StringBuilder();
        if (r10 == null) goto L25;
        r1 = r10.a();
    L25:
        r6.append(r1);
        r6.append(x1.t(75, true));
        com.yy.base.imageloader.g.Q(r5, r6.toString());
        this.H.setVisibility(0);
        this.O.setVisibility(4);
        return;
    L26:
        this.H.setVisibility(8);
        this.O.setVisibility(0);
        return;
    L19:
        r4 = null;
        goto L21
    L14:
        r8 = null;
        goto L15
    L16:
        this.G.setVisibility(8);
        this.N.setVisibility(0);
        goto L17
    L8:
        r2 = null;
        goto L10
    }

    public final void Q0(int r3, boolean r4, int r5) {
        if (r3 > 0) goto L4;
        return;
    L4:
        this.k = r4;
        if (r4 == true) goto L8;
        r3 = 100 - r3;
    L8:
        int r6 = (int) ((r3 / 100) * this.f);
        com.yy.base.logger.m.l("PkContributionView", "showWarningArea percent:" + r6, new Object[0]);
        this.j = r6;
        if (this.i != TeamTheme.TEAM_THEME_ICE.getValue()) goto L13;
        ThemeImageView r7 = this.T;
        int r8 = R.drawable.audio_pk_progress_warning_ice;
    L11:
        r7.setImageResource(r8);
    L15:
        if (r5 != 0) goto L17;
        this.M.setVisibility(8);
    L17:
        setWarningFlagVisible(true);
        d2(this.m);
        return;
    L13:
        if (this.i != TeamTheme.TEAM_THEME_FIRE.getValue()) goto L15;
        r7 = this.T;
        r8 = R.drawable.audio_pk_progress_warning_fire;
        goto L11
    }

    public final void Q1(long r12, long r14) {
        int r0 = r0(r12, r14);
        long r1 = r12 - this.B;
        long r3 = r14 - this.C;
        boolean r5 = false;
        if (r1 > 0) goto L5;
    L9:
        if (r1 <= 0) goto L12;
    L14:
        r5 = true;
    L15:
        if (r1 <= 0) goto L17;
    L18:
        j0(r5);
    L20:
        if (this.l == r0) goto L22;
        this.l = r0;
        t1(r0);
    L22:
        this.B = r12;
        this.C = r14;
        return;
    L17:
        if (r3 <= 0) goto L20;
    L12:
        if (r3 <= 0) goto L14;
    L5:
        if (r3 <= 0) goto L9;
        if (r1 < r3) goto L15;
        goto L15
    }

    public final void U0(int r4) {
        n1(this, r4, false, 2, null);
    }

    public final void V0(int r6, boolean r7) {
        if (this.c0 == r6) goto L7;
        if (this.d0 == true) goto L7;
    L10:
        this.f0 = this.i;
        if (r7 == true) goto L14;
        this.e0 = SystemClock.elapsedRealtime();
    L14:
        if (r6 != 1) goto L16;
        com.yy.hiyo.dyres.inner.d r0 = this.A;
        String r3 = "rightNormalHeadSvga";
    L33:
        Intrinsics.checkNotNullExpressionValue(r0, r3);
        U1(r6, r0, r7);
    L34:
        com.yy.base.logger.m.l("PkContributionView", "startDirectionSvgaStyle " + r6, new Object[0]);
        return;
    L16:
        if (r6 != 2) goto L18;
        r0 = this.z;
        r3 = "leftNormalHeadSvga";
        goto L33
    L18:
        if (r6 != 3) goto L20;
        r0 = this.y;
        r3 = "rightHeadSvga";
        goto L33
    L20:
        if (r6 != 4) goto L22;
        r0 = this.x;
        r3 = "leftHeadSvga";
        goto L33
    L22:
        if (r6 != 5) goto L34;
        if (com.yy.base.g.e <= 2) goto L27;
        r0 = com.yy.hiyo.pk.base.a.s;
    L28:
        r3 = "if (RuntimeContext.sPhon…rogress_head_blue_and_red";
        goto L33
    L27:
        r0 = com.yy.hiyo.pk.base.a.h;
    L7:
        if (this.f0 != this.i) goto L10;
        com.yy.base.logger.m.l("PkContributionView", "startDirectionSvgaStyle return style " + r6 + " mLastChangeTheme " + this.f0, new Object[0]);
    }

    @SuppressLint({"SetTextI18n"})
    public final void a2(long r4) {
        YYTextView r0 = this.K;
        StringBuilder r1 = new StringBuilder();
        r1.append(r4);
        r1.append('s');
        r0.setText(r1.toString());
        if (r4 != 0) goto L6;
        this.K.setVisibility(8);
        return;
    }

    public final void e(@NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r2, @NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r3) {
        Intrinsics.checkNotNullParameter(r2, "ownThemeBuilder");
        Intrinsics.checkNotNullParameter(r3, "otherThemeBuilder");
        this.F.e(r2, r3);
    }

    public final void f(@NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r2, @NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r3) {
        Intrinsics.checkNotNullParameter(r2, "ownThemeBuilder");
        Intrinsics.checkNotNullParameter(r3, "otherThemeBuilder");
        this.F.f(r2, r3);
    }

    @Nullable
    public final YYTextView getJoinButtonTV() {
        return this.F.getJoinButtonTV();
    }

    public int getLayoutId() {
        return R.layout.layout_channel_audio_pk_contribution;
    }

    protected final com.yy.hiyo.dyres.inner.d getLeftHeadSvga() {
        return this.x;
    }

    protected final com.yy.hiyo.dyres.inner.d getLeftNormalHeadSvga() {
        return this.z;
    }

    @NotNull
    public final Function2<com.yy.hiyo.pk.base.audio.bean.a, Boolean, Unit> getOnItemListener() {
        return this.b;
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.audiopk.pk.contribution.b getPkCallback() {
        return this.a;
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a getPkContributionBottom() {
        return this.F;
    }

    protected final com.yy.hiyo.dyres.inner.d getRightHeadSvga() {
        return this.y;
    }

    protected final com.yy.hiyo.dyres.inner.d getRightNormalHeadSvga() {
        return this.A;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void k0() {
        if (this.M.m() == true) goto L6;
        this.M.A();
        return;
    }

    public final void m() {
        this.F.m();
    }

    public final void m0() {
        setWarningAreaVisible(false);
        ValueAnimator r0 = this.t;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        this.M.I();
        this.L.t3();
        this.F.F();
    }

    public final void n0() {
        PopupWindow r0 = this.w;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    public final int r0(long r8, long r10) {
        long r0 = r8 + r10;
        int r2 = this.c;
        int r3 = this.d;
        if (r0 > r3) goto L5;
        return r2;
    L5:
        if (r8 > r3) goto L10;
        int r9 = this.f;
        return (int) (((long) r9) - ((r10 * ((long) r9)) / r0));
    L10:
        return (int) ((r8 * ((long) this.f)) / r0);
    }

    public final void s(@NotNull List<com.yy.hiyo.pk.base.audio.bean.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "ownerRankingData");
        this.F.s(r2);
    }

    public final void setJoinButtonVisible(boolean r2) {
        if (r2 == false) goto L7;
        YYTextView r3 = getJoinButtonTV();
        if (r3 == null) goto L14;
        r3.setVisibility(0);
        return;
    L14:
        return;
    L7:
        YYTextView r4 = getJoinButtonTV();
        if (r4 == null) goto L11;
        r4.setVisibility(8);
    L11:
        n0();
    }

    protected final void setLeftHeadSvga(com.yy.hiyo.dyres.inner.d r1) {
        this.x = r1;
    }

    protected final void setLeftNormalHeadSvga(com.yy.hiyo.dyres.inner.d r1) {
        this.z = r1;
    }

    public final void setOtherJoinScore(long r2) {
        this.F.setOtherJoinScore(r2);
    }

    public final void setOtherTotalScore(long r2) {
        this.f953J.setText(String.valueOf(r2));
    }

    public final void setOwnJoinScore(long r2) {
        this.F.setOwnJoinScore(r2);
    }

    public final void setOwnTotalScore(long r2) {
        this.I.setText(String.valueOf(r2));
    }

    public final void setPkContributionBottom(@NotNull com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.F = r2;
    }

    public final void setReductionAnimCallback(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.E = r2;
    }

    protected final void setRightHeadSvga(com.yy.hiyo.dyres.inner.d r1) {
        this.y = r1;
    }

    protected final void setRightNormalHeadSvga(com.yy.hiyo.dyres.inner.d r1) {
        this.A = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 == 0) goto L6;
        x0();
        return;
    }

    public final void t0(int r7) {
        SvgaProgressView.v3(this.L, 0, false, 2, null);
        U0(r7);
    }

    public final void u0(int r7) {
        SvgaProgressView.y3(this.L, 0, false, 2, null);
        U0(r7);
    }

    public final void v0() {
        this.W.setVisibility(4);
        this.W.jc();
        this.a0.setVisibility(0);
        this.O.setVisibility(0);
    }

    public final void w0() {
        this.U.setVisibility(4);
        this.U.jc();
        this.V.setVisibility(0);
        this.N.setVisibility(0);
    }

    public final void x0() {
        com.yy.base.logger.m.l("PkContributionView", "hideWarningArea", new Object[0]);
        this.j = 0;
        this.M.setVisibility(0);
        setWarningFlagVisible(false);
        setWarningAreaVisible(false);
    }

    public final void z(@NotNull List<com.yy.hiyo.pk.base.audio.bean.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "otherRankingData");
        this.F.z(r2);
    }

    public void z0() {
        V0(1, true);
    }
}
