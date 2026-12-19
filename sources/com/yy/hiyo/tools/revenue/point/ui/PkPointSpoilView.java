package com.yy.hiyo.tools.revenue.point.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.mvp.base.x;
import com.yy.hiyo.tools.revenue.databinding.d0;
import com.yy.hiyo.tools.revenue.point.GrabResult;
import com.yy.hiyo.tools.revenue.point.GrabReward;
import com.yy.hiyo.tools.revenue.point.PkPointContext;
import com.yy.hiyo.tools.revenue.point.PkPointViewModel;
import com.yy.hiyo.tools.revenue.report.ReportTrack;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PkPointSpoilView extends YYFrameLayout {

    @NotNull
    private static final a k = null;

    @NotNull
    private final SVGAImageView a;

    @NotNull
    private final SVGAImageView b;

    @NotNull
    private final SVGAImageView c;

    @NotNull
    private final LinkedList<GrabResult> d;

    @NotNull
    private final PkPointRingView f;
    private boolean g;

    @NotNull
    private final d0 h;
    private boolean i;
    private long j;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ PkPointSpoilView a;

        b(PkPointSpoilView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            PkPointSpoilView.xc(this.a);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ PkPointSpoilView a;

        public c(PkPointSpoilView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PkPointSpoilView r0 = this.a;
            if (r0.getParent() != null) goto L5;
            return;
        L5:
            if ((r0.getParent() instanceof ViewGroup) == false) goto L16;
            ViewParent r1 = r0.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            com.yy.base.logger.m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L18;
            throw e;
        L18:
            return;
        }
    }

    static {
        k = new a(null);
    }

    @JvmOverloads
    public PkPointSpoilView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkPointSpoilView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.d = new LinkedList();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        d0 r8 = d0.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, PkPointSpoilBinding::inflate)");
        this.h = r8;
        View r9 = findViewById(R.id.boxGuideSvga);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.boxGuideSvga)");
        this.a = (SVGAImageView) r9;
        View r10 = findViewById(R.id.boxSvga);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.boxSvga)");
        this.b = (SVGAImageView) r10;
        View r11 = findViewById(R.id.grabBtn);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.grabBtn)");
        this.c = (SVGAImageView) r11;
        View r12 = findViewById(R.id.ringView);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.ringView)");
        this.f = (PkPointRingView) r12;
        setOnClickListener(new k());
        this.i = true;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r13 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r8 = d0.c(r13, this, true);
        goto L7
    }

    public /* synthetic */ PkPointSpoilView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void Ac(PkPointSpoilView r0) {
        r0.stop();
    }

    private final void Bc(GrabResult r4) {
        com.yy.base.logger.m.l("PkPointSpoilView", "appendGrabOneAnim queue size " + this.d.size() + ", result " + r4, new Object[0]);
        if (r4.getHasGrab() == false) goto L5;
        this.d.addFirst(r4);
        return;
    L5:
        this.d.addLast(r4);
    }

    private final void Cc() {
        if (this.g == false) goto L6;
        com.yy.base.logger.m.l("PkPointSpoilView", "isShowing Result", new Object[0]);
        return;
    L6:
        this.j = System.currentTimeMillis();
        GrabResult r0 = this.d.pollFirst();
        String r3 = null;
        if (r0 != null) goto L9;
        r0 = new GrabResult(false, null, 2, null);
    L9:
        com.yy.base.logger.m.l("PkPointSpoilView", "playQueueAnim isEmpty " + this.d.isEmpty() + ", " + r0, new Object[0]);
        this.h.d.setClearsAfterStop(false);
        this.h.d.setFillMode(SVGAImageView.FillMode.Forward);
        if (r0.getHasGrab() == false) goto L21;
        YYSvgaImageView r5 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.boxSvga");
        if (this.i == false) goto L14;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.tools.revenue.a.q;
    L15:
        com.yy.hiyo.dyres.inner.d r6 = r1;
        Intrinsics.checkNotNullExpressionValue(r6, "if (isFirstOpen) DR.pk_p…open else DR.pk_point_box");
        GrabReward r2 = (GrabReward) kotlin.collections.r.k0(r0.getRewards(), 0);
        if (r2 == null) goto L18;
        r3 = r2.getIcon();
    L18:
        if (r3 != null) goto L20;
        r3 = "";
    L20:
        Function0 r12 = null;
        String r8 = CommonExtensionsKt.C(r3, TJ.FLAG_FORCESSE3, TJ.FLAG_FORCESSE3, false, 4, null);
        boolean r9 = false;
        float r4 = TJ.FLAG_FORCESSE3;
        com.yy.weight.span.d r10 = com.yy.weight.span.d.a(w0.d(r4), w0.d(r4));
        int r11 = 0;
        int r13 = 96;
        Object r14 = null;
        String r7 = "img_86";
    L26:
        PkPointAnimKt.h(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
        this.i = false;
        return;
    L14:
        r1 = com.yy.hiyo.tools.revenue.a.m;
        goto L15
    L21:
        r5 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.boxSvga");
        if (this.i == false) goto L24;
        com.yy.hiyo.dyres.inner.d r15 = com.yy.hiyo.tools.revenue.a.t;
    L25:
        r6 = r15;
        Intrinsics.checkNotNullExpressionValue(r6, "if (isFirstOpen) DR.pk_p…else DR.pk_point_box_miss");
        r9 = false;
        r10 = null;
        r11 = 0;
        r12 = null;
        r13 = 120;
        r14 = null;
        r7 = "";
        r8 = "";
        goto L26
    L24:
        r15 = com.yy.hiyo.tools.revenue.a.s;
        goto L25
    }

    private static final void Ec(PkPointSpoilView r3, com.yy.hiyo.tools.revenue.point.ui.a r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$viewModel");
        r3.stop();
        com.yy.hiyo.mvp.base.h r6 = r4.getMvpContext();
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.tools.revenue.point.PkPointContext");
        com.yy.hiyo.tools.revenue.point.a r7 = ((PkPointContext) r6).h();
        ReportTrack.a.e(r7.c(), r7.b(), r7.a());
    }

    private static final boolean Fc(final PkPointSpoilView r3, Ref$LongRef r4, long r5, long r7, com.yy.hiyo.tools.revenue.point.ui.a r9, View r10, MotionEvent r11) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$lastUpAt");
        Intrinsics.checkNotNullParameter(r9, "$this_with");
        int r12 = r11.getAction();
        if (r12 == 0) goto L18;
        if (r12 != 1) goto L6;
        r3.post(new p(r3));
        long r13 = System.currentTimeMillis() - r4.element;
        if (r13 <= r5) goto L12;
    L15:
        r4.element = System.currentTimeMillis();
        r9.L7().Y0().j(r9.mo770getLifeCycleOwner(), new q(r3));
        r3.Cc();
    L16:
        r3.h.g.performClick();
    L23:
        return true;
    L12:
        if (r3.h.d.m() == true) goto L16;
        if (r13 <= r7) goto L16;
    L6:
        if (r12 != 3) goto L23;
        YYSvgaImageView r6 = r3.h.g;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.grabBtn");
        com.yy.hiyo.dyres.inner.d r8 = com.yy.hiyo.tools.revenue.a.o;
        Intrinsics.checkNotNullExpressionValue(r8, "pk_point_box_btn");
        ViewExtensionsKt.k(r6, r8);
        goto L23
    L18:
        if (r3.h.d.m() == true) goto L20;
    L21:
        YYSvgaImageView r14 = r3.h.g;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.grabBtn");
        r3.Nc(r14);
    L22:
        com.yy.weight.extensions.k.E(r3.a);
        r3.a.I();
        goto L23
    L20:
        if ((System.currentTimeMillis() - r4.element) <= r5) goto L22;
        goto L21
    }

    private static final void Ic(PkPointSpoilView r1, GrabResult r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.Bc(r2);
    }

    private static final void Jc(PkPointSpoilView r2, com.yy.hiyo.tools.revenue.point.ui.a r3, Map r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$viewModel");
        com.yy.hiyo.mvp.base.e r0 = r3.getViewModel(PkPointViewModel.class);
        Intrinsics.checkNotNullExpressionValue(r0, "viewModel.getViewModel(P…intViewModel::class.java)");
        View r5 = r3.getGiftIcon();
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r2.Kc((com.yy.hiyo.tools.revenue.point.f) r0, r5, r4);
    }

    private final void Kc(final com.yy.hiyo.tools.revenue.point.f r12, View r13, final Map<String, ? extends List<GrabReward>> r14) {
        com.yy.base.logger.m.l("PkPointSpoilView", "showResult " + kotlin.collections.r.r0(r14.values(), null, null, null, 0, null, null, 63, null), new Object[0]);
        this.g = true;
        this.d.clear();
        if (r14.isEmpty() == false) goto L6;
        com.yy.base.logger.m.w("PkPointSpoilView", "showResult rewards empty", new Object[0]);
        stop();
        return;
    L6:
        YYSvgaImageView r0 = this.h.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.grabBtn");
        com.yy.weight.extensions.k.J(r0);
        YYSvgaImageView r1 = this.h.k;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.vipSvga");
        com.yy.weight.extensions.k.J(r1);
        YYTextView r2 = this.h.j;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.vipName");
        com.yy.weight.extensions.k.J(r2);
        YYSvgaImageView r3 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.boxSvga");
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.tools.revenue.a.m;
        Intrinsics.checkNotNullExpressionValue(r4, "pk_point_box");
        PkPointAnimKt.i(r3, r4, kotlin.collections.r.p(new String[]{"img_283", "img_86", "img_289"}), kotlin.collections.r.m(), 60, null, 16, null);
        ((PkPointGiftResultView) findViewById(R.id.spoilGiftContainer)).hc(r12, r13, r14, new PkPointSpoilView$showResult$1(this), new PkPointSpoilView$showResult$2(this, r14, r12));
    }

    private final void Nc(SVGAImageView r10) {
        YYSvgaImageView r0 = this.h.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.grabBtn");
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.tools.revenue.a.o;
        Intrinsics.checkNotNullExpressionValue(r1, "pk_point_box_btn");
        float r11 = 150;
        PkPointAnimKt.g(r0, r1, "button", Integer.valueOf(R.drawable.pk_point_box_btn_pressed), com.yy.weight.span.d.a(w0.d(r11), w0.d(r11)), 0, null, 48, null);
    }

    private final void Oc(com.yy.hiyo.tools.revenue.point.ui.a r4) {
        com.yy.base.logger.m.l("PkPointSpoilView", "startGrabBtnRingAnim duration " + r4.getData().getDuration() + " ms", new Object[0]);
        this.h.h.c((long) r4.getData().getDuration(), PkPointSpoilView$startGrabBtnRingAnim$1.INSTANCE);
    }

    private final void Sc() {
        boolean r0 = d1.g("SHOW_GUIDE_PK_POINT" + com.yy.appbase.account.b.n(), true);
        com.yy.base.logger.m.l("PkPointSpoilView", "startGrabGuideAnim " + r0, new Object[0]);
        if (r0 == false) goto L6;
        SVGAImageView r1 = this.a;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.tools.revenue.a.r;
        Intrinsics.checkNotNullExpressionValue(r2, "pk_point_box_guide");
        ViewExtensionsKt.k(r1, r2);
        d1.u("SHOW_GUIDE_PK_POINT" + com.yy.appbase.account.b.n(), false);
        return;
    }

    private static final void Tc(PkPointSpoilView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.taskexecutor.u.X(new c(r3), 0);
    }

    public static /* synthetic */ void gc(PkPointSpoilView r0, GrabResult r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void hc(View r0) {
        uc(r0);
    }

    public static /* synthetic */ boolean jc(PkPointSpoilView r0, Ref$LongRef r1, long r2, long r4, com.yy.hiyo.tools.revenue.point.ui.a r6, View r7, MotionEvent r8) {
        return Fc(r0, r1, r2, r4, r6, r7, r8);
    }

    public static /* synthetic */ void lc(PkPointSpoilView r0) {
        Tc(r0);
    }

    public static /* synthetic */ void mc(PkPointSpoilView r0) {
        setViewModel$lambda$8$lambda$6$lambda$5$lambda$3(r0);
    }

    public static /* synthetic */ void pc(PkPointSpoilView r0, com.yy.hiyo.tools.revenue.point.ui.a r1, View r2) {
        Ec(r0, r1, r2);
    }

    public static /* synthetic */ void qc(PkPointSpoilView r0, com.yy.hiyo.tools.revenue.point.ui.a r1, Map r2) {
        Jc(r0, r1, r2);
    }

    private static final void setViewModel$lambda$8$lambda$6$lambda$5$lambda$3(PkPointSpoilView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        YYSvgaImageView r3 = r2.h.g;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.grabBtn");
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.tools.revenue.a.o;
        Intrinsics.checkNotNullExpressionValue(r0, "pk_point_box_btn");
        ViewExtensionsKt.k(r3, r0);
    }

    private final void stop() {
        com.yy.base.logger.m.l("PkPointSpoilView", "stop", new Object[0]);
        ViewCompat.e(this).b(0.0f).r(new o(this)).o();
    }

    private static final void uc(View r0) {
    }

    public static final /* synthetic */ d0 wc(PkPointSpoilView r0) {
        return r0.h;
    }

    public static final /* synthetic */ void xc(PkPointSpoilView r0) {
        r0.Sc();
    }

    public final void Mc() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this, "");
        ObjectAnimator r2 = com.yy.base.ani.g.b(this, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r4 = com.yy.base.ani.g.b(findViewById(R.id.vipSvga), "translationY", new float[]{w0.d(-100), 0.0f});
        ObjectAnimator r5 = com.yy.base.ani.g.b(findViewById(R.id.vipName), "alpha", new float[]{0.0f, 1.0f});
        AnimatorSet r3 = com.yy.base.ani.f.a();
        r3.setStartDelay(200);
        r3.playTogether(new Animator[]{r4, r5, com.yy.base.ani.g.b(findViewById(R.id.boxSvga), "alpha", new float[]{0.0f, 1.0f})});
        Unit r1 = Unit.a;
        r0.playTogether(new Animator[]{r2, r3});
        r0.addListener(new b(this));
        r0.start();
        YYSvgaImageView r6 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.boxSvga");
        com.yy.hiyo.dyres.inner.d r7 = com.yy.hiyo.tools.revenue.a.p;
        Intrinsics.checkNotNullExpressionValue(r7, "pk_point_box_enter");
        ViewExtensionsKt.k(r6, r7);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setViewModel(@NotNull final com.yy.hiyo.tools.revenue.point.ui.a r13) {
        Intrinsics.checkNotNullParameter(r13, "viewModel");
        x.c.a(this).E0(Lifecycle.Event.ON_RESUME);
        findViewById(R.id.closeBtn).setOnClickListener(new l(this, r13));
        View r0 = findViewById(R.id.vipSvga);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById<SVGAImageView>(R.id.vipSvga)");
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.tools.revenue.a.x;
        Intrinsics.checkNotNullExpressionValue(r3, "pk_point_vip_user");
        PkPointAnimKt.h((SVGAImageView) r0, r3, "img_287", CommonExtensionsKt.C(r13.getData().getVip().getAvatar(), 70, 70, false, 4, null), false, null, 0, null, 120, null);
        ((TextView) findViewById(R.id.vipName)).setText(x0.l(R.string.short_tips_pk_point_vip_tips, new Object[]{r13.getData().getVip().getName()}));
        SVGAImageView r1 = (SVGAImageView) findViewById(R.id.grabBtn);
        final Ref$LongRef r4 = new Ref$LongRef();
        final long r5 = 700;
        final long r6 = 10;
        this.h.g.setOnTouchListener(new m(this, r4, r5, r6, r13));
        YYSvgaImageView r2 = this.h.g;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.grabBtn");
        com.yy.hiyo.dyres.inner.d r7 = com.yy.hiyo.tools.revenue.a.o;
        Intrinsics.checkNotNullExpressionValue(r7, "pk_point_box_btn");
        ViewExtensionsKt.k(r2, r7);
        r13.L7().Z0().j(r13.mo770getLifeCycleOwner(), new n(this, r13));
        Oc(r13);
        com.yy.hiyo.mvp.base.h r14 = r13.getMvpContext();
        Intrinsics.f(r14, "null cannot be cast to non-null type com.yy.hiyo.tools.revenue.point.PkPointContext");
        com.yy.hiyo.tools.revenue.point.a r15 = ((PkPointContext) r14).h();
        ReportTrack.a.s(r15.c(), r15.b(), r15.a());
    }
}
