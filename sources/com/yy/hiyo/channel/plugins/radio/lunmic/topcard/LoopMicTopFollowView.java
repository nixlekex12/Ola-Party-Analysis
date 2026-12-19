package com.yy.hiyo.channel.plugins.radio.lunmic.topcard;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import biz.ChannelCarouselType;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.l7;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.widget.NinePatchImageView;
import com.yy.hiyo.channel.base.widget.ScanAnimLayout;
import com.yy.hiyo.channel.follow.room.RoomFollowData;
import com.yy.hiyo.channel.plugins.radio.lunmic.utils.LoopMicReportTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LoopMicTopFollowView extends YYConstraintLayout {

    @NotNull
    public static final b u = null;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.lunmic.topcard.b d;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.lunmic.topcard.a f;
    private boolean g;
    private boolean h;

    @Nullable
    private ObjectAnimator i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final kotlin.j p;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c q;

    @NotNull
    private final Function0<Unit> r;

    @NotNull
    private final Runnable s;

    @Nullable
    private RoomFollowData t;

    public static final class a implements com.yy.hiyo.channel.base.widget.e {
        final /* synthetic */ LoopMicTopFollowView a;

        a(LoopMicTopFollowView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.widget.e
        public void a() {
        }

        @Override // com.yy.hiyo.channel.base.widget.e
        public void b() {
        }

        @Override // com.yy.hiyo.channel.base.widget.e
        public void onAnimationCancel() {
        }

        @Override // com.yy.hiyo.channel.base.widget.e
        public void onAnimationEnd() {
            this.a.setFollowGuiding(false);
            LoopMicTopFollowView.H3(this.a);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c extends com.yy.appbase.callback.f {
        final /* synthetic */ LoopMicTopFollowView a;

        c(LoopMicTopFollowView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            LoopMicTopFollowView.D3(this.a).setVisibility(8);
        }
    }

    static {
        u = new b(null);
    }

    public LoopMicTopFollowView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attr");
        super(r2, r3);
        this.j = kotlin.k.b(new LoopMicTopFollowView$kvoBinder$2(this));
        this.k = kotlin.k.b(new LoopMicTopFollowView$followTv$2(this));
        this.l = kotlin.k.b(new LoopMicTopFollowView$bgView$2(this));
        this.m = kotlin.k.b(new LoopMicTopFollowView$followIcon$2(this));
        this.n = kotlin.k.b(new LoopMicTopFollowView$scanAnimLayout$2(this));
        this.o = kotlin.k.b(new LoopMicTopFollowView$loadingIcon$2(this));
        this.p = kotlin.k.b(new LoopMicTopFollowView$container$2(this));
        this.r = new LoopMicTopFollowView$sweepGuideRunnable$1(this);
        this.s = new j(this);
        View.inflate(r2, R.layout.layout_loop_mic_follow, this);
        getScanAnimLayout().setOnClickListener(new k(this));
        getScanAnimLayout().setOnAnimationListener(new a(this));
    }

    private static final void B3(LoopMicTopFollowView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.K3();
    }

    public static final /* synthetic */ YYConstraintLayout C3(LoopMicTopFollowView r0) {
        return r0.getContainer();
    }

    public static final /* synthetic */ YYImageView D3(LoopMicTopFollowView r0) {
        return r0.getLoadingIcon();
    }

    public static final /* synthetic */ void H3(LoopMicTopFollowView r0) {
        r0.S3();
    }

    private final void K3() {
        if (this.g == false) goto L5;
        return;
    L5:
        int r0 = 0;
        this.h = false;
        getScanAnimLayout().g0();
        final Function0<Unit> r1 = this.r;
        u.Z(new m(r1));
        this.g = true;
        if (getFollowTv().getVisibility() != 0) goto L9;
        getFollowTv().setVisibility(4);
    L11:
        getLoadingIcon().setVisibility(0);
        if (this.i != null) goto L20;
        ObjectAnimator r2 = com.yy.base.ani.g.b(getLoadingIcon(), "rotation", new float[]{360.0f});
        this.i = r2;
        if (r2 == null) goto L17;
        r2.setRepeatCount(-1);
    L17:
        ObjectAnimator r3 = this.i;
        if (r3 == null) goto L20;
        r3.addListener(new c(this));
    L20:
        ObjectAnimator r4 = this.i;
        if (r4 == null) goto L23;
        r4.start();
    L23:
        u.Z(this.s);
        u.X(this.s, 5000);
        com.yy.hiyo.channel.plugins.radio.lunmic.topcard.a r5 = this.f;
        String r6 = "";
        if (r5 == null) goto L31;
        RoomFollowData r7 = this.t;
        if (r7 == null) goto L29;
        String r8 = r7.getCid();
        if (r8 == null) goto L29;
    L30:
        r5.d(r8);
    L29:
        r8 = "";
    L31:
        LoopMicReportTrack r9 = LoopMicReportTrack.a;
        com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c r10 = this.q;
        if (r10 == null) goto L34;
        r0 = r10.d();
    L34:
        com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c r11 = this.q;
        if (r11 == null) goto L40;
        String r12 = r11.a();
        if (r12 == null) goto L40;
        r6 = r12;
    L40:
        r9.v(r0, r6);
        return;
    L9:
        if (getFollowIcon().getVisibility() != 0) goto L11;
        getFollowIcon().setVisibility(4);
        goto L11
    }

    private static final void L3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void M3(LoopMicTopFollowView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        RoomFollowData r0 = r1.t;
        if (r0 == null) goto L6;
        r1.V3(r0.getFollowStatus());
        return;
    }

    private static final void O3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void P3() {
        if (getScanAnimLayout().d0() == false) goto L6;
        com.yy.base.logger.m.l("LoopMicTopFollowView", "return startFollowGuideAnim isScanAnimating", new Object[0]);
        return;
    L6:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOOP_MIC_FOLLOW_ROOM);
        long r2 = 60;
        if ((r0 instanceof l7) == false) goto L11;
        l7.b r1 = ((l7) r0).a();
        if (r1 == null) goto L11;
        r2 = r1.b();
    L11:
        final Function0<Unit> r3 = this.r;
        u.Z(new g(r3));
        final Function0<Unit> r4 = this.r;
        u.X(new h(r4), r2 * ((long) 1000));
    }

    private static final void Q3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void R3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void S3() {
        if (com.yy.appbase.util.u.j(this) == false) goto L6;
        return;
    L6:
        if (this.q != null) goto L8;
        return;
    L8:
        if (getContainer().getVisibility() != 0) goto L35;
        com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c r0 = this.q;
        Intrinsics.e(r0);
        if (r0.d() != ChannelCarouselType.CCT_OFFICIAL.getValue()) goto L17;
        NinePatchImageView r1 = getBgView();
        if (this.h == false) goto L15;
        int r2 = R.drawable.icon_follow_room_guide_offcial;
    L16:
        r1.setBackground(x0.e(r2));
        ScanAnimLayout r3 = getScanAnimLayout();
        int r4 = R.drawable.icon_follow_offcial_sweep;
    L22:
        r3.setScanMaskDrawable(r4);
        if (this.h == false) goto L28;
        getFollowIcon().setVisibility(8);
        getFollowTv().setVisibility(0);
        com.yy.hiyo.channel.plugins.radio.lunmic.topcard.b r5 = this.d;
        if (r5 == null) goto L27;
        r5.a(0, true);
    L27:
        u.X(new i(this), 500);
        return;
    L28:
        getFollowIcon().setVisibility(0);
        getFollowTv().setVisibility(8);
        com.yy.hiyo.channel.plugins.radio.lunmic.topcard.b r6 = this.d;
        if (r6 == null) goto L34;
        r6.a(0, false);
        return;
    L34:
        return;
    L15:
        r2 = R.drawable.icon_follow_offcial_bg;
        goto L16
    L17:
        NinePatchImageView r7 = getBgView();
        if (this.h == false) goto L20;
        int r8 = R.drawable.icon_follow_room_guide_union_bg;
    L21:
        r7.setBackground(x0.e(r8));
        r3 = getScanAnimLayout();
        r4 = R.drawable.icon_follow_union_sweep;
        goto L22
    L20:
        r8 = R.drawable.icon_follow_union_bg;
        goto L21
    }

    private static final void T3(LoopMicTopFollowView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getScanAnimLayout().f0();
    }

    private final void V3(int r5) {
        u.Z(this.s);
        ObjectAnimator r0 = this.i;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        int r1 = 0;
        this.g = false;
        getLoadingIcon().setVisibility(8);
        if (r5 != 1) goto L8;
        YYConstraintLayout r6 = getContainer();
        Intrinsics.checkNotNullExpressionValue(r6, "container");
        com.yy.weight.extensions.k.E(r6);
        getScanAnimLayout().g0();
        this.h = false;
        getFollowIcon().setVisibility(8);
        com.yy.hiyo.channel.plugins.radio.lunmic.topcard.b r7 = this.d;
        if (r7 == null) goto L25;
        r7.a(8, true);
    L25:
        final Function0<Unit> r8 = this.r;
        u.Z(new f(r8));
        return;
    L8:
        if (r5 == 2) goto L11;
        return;
    L11:
        if (getContainer().getVisibility() == 0) goto L21;
        YYConstraintLayout r9 = getContainer();
        Intrinsics.checkNotNullExpressionValue(r9, "container");
        com.yy.weight.extensions.k.Y(r9);
        LoopMicReportTrack r10 = LoopMicReportTrack.a;
        com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c r2 = this.q;
        if (r2 == null) goto L15;
        r1 = r2.d();
    L15:
        com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c r3 = this.q;
        if (r3 == null) goto L19;
        String r4 = r3.a();
        if (r4 == null) goto L19;
    L20:
        r10.w(r1, r4);
    L19:
        r4 = "";
    L21:
        S3();
    }

    private static final void W3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final NinePatchImageView getBgView() {
        return (NinePatchImageView) this.l.getValue();
    }

    private final YYConstraintLayout getContainer() {
        return (YYConstraintLayout) this.p.getValue();
    }

    private final YYImageView getFollowIcon() {
        return (YYImageView) this.m.getValue();
    }

    private final YYTextView getFollowTv() {
        return (YYTextView) this.k.getValue();
    }

    private final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return (com.yy.base.event.kvo.helper.a) this.j.getValue();
    }

    private final YYImageView getLoadingIcon() {
        return (YYImageView) this.o.getValue();
    }

    private final ScanAnimLayout getScanAnimLayout() {
        return (ScanAnimLayout) this.n.getValue();
    }

    public static /* synthetic */ void r3(LoopMicTopFollowView r0) {
        M3(r0);
    }

    public static /* synthetic */ void s3(Function0 r0) {
        Q3(r0);
    }

    public static /* synthetic */ void t3(Function0 r0) {
        R3(r0);
    }

    public static /* synthetic */ void u3(Function0 r0) {
        L3(r0);
    }

    public static /* synthetic */ void v3(Function0 r0) {
        O3(r0);
    }

    public static /* synthetic */ void w3(LoopMicTopFollowView r0, View r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void y3(Function0 r0) {
        W3(r0);
    }

    public static /* synthetic */ void z3(LoopMicTopFollowView r0) {
        T3(r0);
    }

    public final void J3(@NotNull com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        this.q = r4;
        RoomFollowData r1 = ((com.yy.hiyo.channel.follow.room.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.follow.room.a.class)).d7(r4.a());
        this.t = r1;
        boolean r2 = false;
        if (r1 != null) goto L5;
    L7:
        if (r2 == false) goto L9;
        com.yy.hiyo.channel.follow.room.a.C1391a.b((com.yy.hiyo.channel.follow.room.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.follow.room.a.class), r4.a(), null, 2, null);
    L9:
        ObjectAnimator r5 = this.i;
        if (r5 == null) goto L12;
        r5.end();
    L12:
        u.Z(this.s);
        getKvoBinder().d(this.t);
        S3();
        P3();
        return;
    L5:
        if (r1.getFollowStatus() != 0) goto L7;
        r2 = true;
        goto L7
    }

    public final boolean N3() {
        return this.h;
    }

    @Nullable
    public final com.yy.hiyo.channel.plugins.radio.lunmic.topcard.a getClickListener() {
        return this.f;
    }

    public final int getContainerVisibility() {
        return getContainer().getVisibility();
    }

    @Nullable
    public final com.yy.hiyo.channel.plugins.radio.lunmic.topcard.b getRoomFollowListener() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        final Function0<Unit> r0 = this.r;
        u.Z(new l(r0));
        u.Z(this.s);
        getKvoBinder().a();
        getScanAnimLayout().g0();
        ObjectAnimator r1 = this.i;
        if (r1 == null) goto L5;
        r1.end();
    L5:
        this.g = false;
        this.h = false;
    }

    @KvoMethodAnnotation(name = "isFollowedRoom", sourceClass = RoomFollowData.class)
    public final void onFollowStateChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoSource");
        Integer r3 = (Integer) r2.o();
        if (r3 == null) goto L6;
        V3(r3.intValue());
        return;
    }

    public final void setClickListener(@Nullable com.yy.hiyo.channel.plugins.radio.lunmic.topcard.a r1) {
        this.f = r1;
    }

    public final void setFollowGuiding(boolean r1) {
        this.h = r1;
    }

    public final void setRoomFollowListener(@Nullable com.yy.hiyo.channel.plugins.radio.lunmic.topcard.b r1) {
        this.d = r1;
    }
}
