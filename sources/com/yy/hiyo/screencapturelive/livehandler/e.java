package com.yy.hiyo.screencapturelive.livehandler;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.p;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.base.service.z;
import com.yy.hiyo.channel.cbase.publicscreen.msg.BigFaceMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.profile.entranceshow.EntranceShowPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.InterceptPublicScreenPresenter;
import com.yy.hiyo.component.publicscreen.PublicScreenPresenter;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.screencapturelive.views.ScreenCaptureAudienceLandContainer;
import com.yy.hiyo.screenlive.base.ScreenLivePresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e extends com.yy.hiyo.screenlive.base.c implements com.yy.hiyo.screenlive.base.g {

    @NotNull
    public static final a t = null;

    @Nullable
    private ViewGroup c;

    @Nullable
    private View d;

    @Nullable
    private View f;
    private int g;
    private int h;
    private int i;
    private int j;

    @Nullable
    private ScreenCaptureAudienceLandContainer k;

    @Nullable
    private Runnable l;

    @NotNull
    private final c m;

    @NotNull
    private final d n;

    @NotNull
    private final C2308e o;

    @NotNull
    private final j1 p;

    @NotNull
    private final Runnable q;

    @NotNull
    private final ViewTreeObserver.OnGlobalLayoutListener r;

    @NotNull
    private final b s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.live.a {
        b() {
        }
    }

    public static final class c implements ScreenCaptureAudienceLandContainer.a {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        public static /* synthetic */ void e(e r0) {
            f(r0);
        }

        private static final void f(e r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            TopPresenter r2 = (TopPresenter) r1.d(TopPresenter.class);
            if (r2 == null) goto L6;
            r2.rg();
            return;
        }

        @Override // com.yy.hiyo.screencapturelive.views.ScreenCaptureAudienceLandContainer.a
        public void a() {
            this.a.l();
        }

        @Override // com.yy.hiyo.screencapturelive.views.ScreenCaptureAudienceLandContainer.a
        public void b() {
            final e r0 = this.a;
            e.j(r0, new com.yy.hiyo.screencapturelive.livehandler.f(r0));
            this.a.l();
        }

        @Override // com.yy.hiyo.screencapturelive.views.ScreenCaptureAudienceLandContainer.a
        public void c() {
            BottomPresenter r0 = (BottomPresenter) this.a.d(BottomPresenter.class);
            if (r0 == null) goto L6;
            r0.Zf();
            return;
        }

        @Override // com.yy.hiyo.screencapturelive.views.ScreenCaptureAudienceLandContainer.a
        public void d() {
            BottomPresenter r0 = (BottomPresenter) this.a.d(BottomPresenter.class);
            if (r0 == null) goto L6;
            r0.li(false);
            r0.Yf();
            return;
        }
    }

    public static final class d implements y.b {
        final /* synthetic */ e a;

        d(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public void Hc(@Nullable String r2, long r3) {
            com.yy.hiyo.channel.base.service.j r0 = this.a.c();
            if (r0 == null) goto L5;
            String r1 = r0.e();
        L7:
            if (Intrinsics.c(r2, r1) == false) goto L12;
            ScreenCaptureAudienceLandContainer r4 = e.i(this.a);
            if (r4 == null) goto L13;
            r4.P3(r3);
            return;
        L13:
            return;
        L12:
            return;
        L5:
            r1 = null;
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void aa(String r1, String r2) {
            z.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void e4(String r1, List r2) {
            z.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public void g5(@Nullable String r2, @Nullable ChannelDetailInfo r3) {
            com.yy.hiyo.channel.base.service.j r0 = this.a.c();
            if (r0 == null) goto L5;
            String r1 = r0.e();
        L7:
            if (Intrinsics.c(r2, r1) == false) goto L10;
            e.k(this.a, r3);
            return;
        L10:
            return;
        L5:
            r1 = null;
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void g9(String r1, p r2, List r3, List r4, ThemeItemBean r5) {
            z.e(this, r1, r2, r3, r4, r5);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.screencapturelive.livehandler.e$e, reason: collision with other inner class name */
    public static final class C2308e implements com.yy.hiyo.channel.cbase.publicscreen.callback.f {
        C2308e() {
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.f
        public boolean a(@NotNull BaseImMsg r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            if ((r3 instanceof PureTextMsg) == false) goto L5;
        L9:
            return false;
        L5:
            if ((r3 instanceof BigFaceMsg) == true) goto L9;
            com.yy.base.logger.m.l("AudienceLandLiveHandler", "intercept msg :" + r3, new Object[0]);
            return true;
        }
    }

    public static final class f implements SeatPresenter.o {
        final /* synthetic */ e a;

        f(e r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(e r0, SeatItem r1) {
            e(r0, r1);
        }

        public static /* synthetic */ void c(e r0, SeatItem r1) {
            d(r0, r1);
        }

        private static final void d(e r1, SeatItem r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            SeatPresenter r3 = (SeatPresenter) r1.d(SeatPresenter.class);
            if (r3 == null) goto L6;
            r3.a1(r2);
            return;
        }

        private static final void e(e r1, SeatItem r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            SeatPresenter r3 = (SeatPresenter) r1.d(SeatPresenter.class);
            if (r3 == null) goto L6;
            r3.og(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.component.seat.SeatPresenter.o
        public boolean a(@Nullable final SeatItem r3) {
            final e r0 = this.a;
            e.j(r0, new h(r0, r3));
            this.a.l();
            return true;
        }

        @Override // com.yy.hiyo.channel.component.seat.SeatPresenter.o
        public boolean a1(@Nullable final SeatItem r3) {
            final e r0 = this.a;
            e.j(r0, new com.yy.hiyo.screencapturelive.livehandler.g(r0, r3));
            this.a.l();
            return true;
        }
    }

    public static final class g implements PublicScreenPresenter.a {
        final /* synthetic */ e a;

        g(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter.a
        public void a(@NotNull Runnable r2) {
            Intrinsics.checkNotNullParameter(r2, "clickAvatarAction");
            e.j(this.a, r2);
            this.a.l();
        }
    }

    static {
        t = new a(null);
    }

    public e() {
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.m = new c(this);
        this.n = new d(this);
        this.o = new C2308e();
        this.p = new com.yy.hiyo.screencapturelive.livehandler.a(this);
        this.q = new com.yy.hiyo.screencapturelive.livehandler.b(this);
        this.r = new com.yy.hiyo.screencapturelive.livehandler.c(this);
        this.s = new b();
    }

    public static /* synthetic */ void e(e r0) {
        u(r0);
    }

    public static /* synthetic */ void f(e r0, int r1, int r2) {
        o(r0, r1, r2);
    }

    public static /* synthetic */ void g(e r0) {
        m(r0);
    }

    public static /* synthetic */ void h(e r0, List r1) {
        n(r0, r1);
    }

    public static final /* synthetic */ ScreenCaptureAudienceLandContainer i(e r0) {
        return r0.k;
    }

    public static final /* synthetic */ void j(e r0, Runnable r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void k(e r0, ChannelDetailInfo r1) {
        r0.t(r1);
    }

    private static final void m(e r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.h != (-1)) goto L5;
        return;
    L5:
        if (r4.g == (-1)) goto L37;
        ScreenCaptureAudienceLandContainer r0 = r4.k;
        boolean r1 = true;
        int r2 = 0;
        if (r0 != null) goto L9;
    L11:
        boolean r3 = false;
    L12:
        if (r3 == true) goto L38;
        ScreenCaptureAudienceLandContainer r5 = r4.k;
        if (r5 != null) goto L16;
    L18:
        r1 = false;
    L19:
        if (r1 == true) goto L39;
        StringBuilder r6 = new StringBuilder();
        r6.append("mGlobalListener w:");
        ScreenCaptureAudienceLandContainer r7 = r4.k;
        Integer r8 = null;
        if (r7 == null) goto L23;
        Integer r9 = Integer.valueOf(r7.getWidth());
    L24:
        r6.append(r9);
        r6.append(", h:");
        ScreenCaptureAudienceLandContainer r10 = r4.k;
        if (r10 == null) goto L27;
        r8 = Integer.valueOf(r10.getHeight());
    L27:
        r6.append(r8);
        r6.append(", mLastRW:");
        r6.append(r4.i);
        r6.append(", mLastRH:");
        r6.append(r4.j);
        com.yy.base.logger.m.l("AudienceLandLiveHandler", r6.toString(), new Object[0]);
        ScreenCaptureAudienceLandContainer r11 = r4.k;
        if (r11 == null) goto L30;
        int r12 = r11.getHeight();
    L31:
        r4.j = r12;
        ScreenCaptureAudienceLandContainer r13 = r4.k;
        if (r13 == null) goto L34;
        r2 = r13.getWidth();
    L34:
        r4.i = r2;
        u.Y(r4.q);
        u.W(r4.q);
        return;
    L30:
        r12 = 0;
        goto L31
    L23:
        r9 = null;
        goto L24
    L39:
        return;
    L16:
        if (r5.getHeight() != r4.j) goto L18;
    L38:
        return;
    L9:
        if (r0.getWidth() != r4.i) goto L11;
        r3 = true;
        goto L12
    }

    private static final void n(e r0, List r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.s();
    }

    private static final void o(e r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ScreenCaptureAudienceLandContainer r4 = r1.k;
        if (r4 == null) goto L6;
        r4.R3(r2, r3);
        return;
    }

    private final void s() {
        com.yy.hiyo.channel.base.service.j r0 = c();
        Long r1 = null;
        if (r0 == null) goto L7;
        h1 r2 = r0.T2();
        if (r2 == null) goto L7;
        Boolean r3 = Boolean.valueOf(r2.W8());
    L9:
        if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L27;
        com.yy.hiyo.channel.base.service.j r4 = c();
        if (r4 == null) goto L15;
        h1 r5 = r4.T2();
        if (r5 == null) goto L15;
        r1 = Long.valueOf(r5.H(com.yy.appbase.account.b.n()));
    L15:
        if (r1 != null) goto L19;
        ScreenCaptureAudienceLandContainer r6 = this.k;
        if (r6 == null) goto L31;
    L29:
        r6.O3(ScreenCaptureAudienceLandContainer.MicState.GONE);
        return;
    L31:
        return;
    L19:
        boolean r7 = e0.f(r1.longValue());
        boolean r8 = e0.e(r1.longValue());
        ScreenCaptureAudienceLandContainer r9 = this.k;
        if (r9 == null) goto L32;
        if (r7 == false) goto L23;
        ScreenCaptureAudienceLandContainer.MicState r10 = ScreenCaptureAudienceLandContainer.MicState.OPEN;
    L26:
        r9.O3(r10);
        return;
    L23:
        if (r8 == false) goto L25;
        r10 = ScreenCaptureAudienceLandContainer.MicState.BAND;
        goto L26
    L25:
        r10 = ScreenCaptureAudienceLandContainer.MicState.CLOSE;
        goto L26
    L32:
        return;
    L27:
        r6 = this.k;
        if (r6 != null) goto L29;
        return;
    L7:
        r3 = null;
        goto L9
    }

    private final void t(ChannelDetailInfo r3) {
        ScreenCaptureAudienceLandContainer r0 = this.k;
        if (r0 == null) goto L10;
        if (r3 == null) goto L8;
        ChannelInfo r1 = r3.baseInfo;
        if (r1 == null) goto L8;
        String r2 = r1.name;
    L9:
        r0.Q3(r2);
    L8:
        r2 = null;
    L10:
        ScreenCaptureAudienceLandContainer r4 = this.k;
        if (r4 == null) goto L19;
        if (r3 == null) goto L16;
        ChannelInfo r5 = r3.baseInfo;
        if (r5 == null) goto L16;
        boolean r6 = r5.isLock();
    L17:
        r4.N3(r6);
        return;
    L16:
        r6 = false;
        goto L17
    }

    private static final void u(e r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("AudienceLandLiveHandler", "real update size:" + r3.g + ", " + r3.h, new Object[0]);
        ScreenCaptureAudienceLandContainer r0 = r3.k;
        if (r0 == null) goto L6;
        r0.R3(r3.g, r3.h);
        return;
    }

    @Override // com.yy.hiyo.screenlive.base.c, com.yy.hiyo.screenlive.base.f
    public boolean a() {
        com.yy.base.logger.m.l("AudienceLandLiveHandler", "handleBack", new Object[0]);
        l();
        return true;
    }

    @Override // com.yy.hiyo.screenlive.base.c, com.yy.hiyo.screenlive.base.f
    public void b(@NotNull com.yy.hiyo.channel.base.service.j r4, @Nullable ScreenLivePresenter r5, @NotNull View r6) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        Intrinsics.checkNotNullParameter(r6, "holder");
        super.b(r4, r5, r6);
        if (this.k != null) goto L14;
        Activity r1 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.context");
        ScreenCaptureAudienceLandContainer r7 = new ScreenCaptureAudienceLandContainer(r1);
        this.k = r7;
        r7.B3(this.c);
        ScreenCaptureAudienceLandContainer r8 = this.k;
        if (r8 == null) goto L9;
        r8.setListener(this.m);
    L9:
        if ((r6 instanceof YYPlaceHolderView) == false) goto L11;
        ScreenCaptureAudienceLandContainer r9 = this.k;
        Intrinsics.e(r9);
        ((YYPlaceHolderView) r6).c(r9);
    L11:
        ViewGroup r10 = this.c;
        Intrinsics.e(r10);
        final int r11 = r10.getWidth();
        ViewGroup r12 = this.c;
        Intrinsics.e(r12);
        final int r13 = r12.getHeight();
        this.g = r11;
        this.h = r13;
        ScreenCaptureAudienceLandContainer r2 = this.k;
        if (r2 == null) goto L14;
        r2.post(new com.yy.hiyo.screencapturelive.livehandler.d(this, r11, r13));
    L14:
        r4.x().c5(this.n);
        r4.T2().o2(this.p);
        y r14 = r4.x();
        if (r14 == null) goto L21;
        ChannelDetailInfo r15 = r14.a1();
        if (r15 == null) goto L21;
        t(r15);
        ScreenCaptureAudienceLandContainer r16 = this.k;
        if (r16 == null) goto L21;
        r16.P3(r15.dynamicInfo.onlines);
    L21:
        View r17 = this.d;
        if (r17 == null) goto L36;
        PublicScreenPresenter r18 = (PublicScreenPresenter) d(PublicScreenPresenter.class);
        if (r18 != null) goto L26;
    L33:
        ScreenCaptureAudienceLandContainer r19 = this.k;
        if (r19 == null) goto L36;
        r19.y3(r17);
        goto L36
    L26:
        if ((r18 instanceof InterceptPublicScreenPresenter) == false) goto L28;
        InterceptPublicScreenPresenter r20 = (InterceptPublicScreenPresenter) r18;
    L29:
        if (r20 == null) goto L32;
        r20.oh(this.o);
    L32:
        r18.cg();
        goto L33
    L28:
        r20 = null;
    L36:
        View r21 = this.f;
        if (r21 == null) goto L41;
        ScreenCaptureAudienceLandContainer r22 = this.k;
        if (r22 == null) goto L41;
        r22.z3(r21);
    L41:
        SeatPresenter r23 = (SeatPresenter) d(SeatPresenter.class);
        if (r23 == null) goto L44;
        r23.Ag(new f(this));
    L44:
        PublicScreenPresenter r24 = (PublicScreenPresenter) d(PublicScreenPresenter.class);
        if (r24 == null) goto L48;
        r24.hh(new g(this));
    L48:
        EntranceShowPresenter r25 = (EntranceShowPresenter) d(EntranceShowPresenter.class);
        if (r25 == null) goto L51;
        r25.Qf(true);
    L51:
        ScreenCaptureAudienceLandContainer r26 = this.k;
        if (r26 == null) goto L57;
        ViewTreeObserver r27 = r26.getViewTreeObserver();
        if (r27 == null) goto L58;
        r27.addOnGlobalLayoutListener(this.r);
        return;
    L58:
        return;
    }

    public final void l() {
        com.yy.base.logger.m.l("AudienceLandLiveHandler", "exit full screen", new Object[0]);
        ScreenCaptureAudienceLandContainer r0 = this.k;
        if (r0 == null) goto L7;
        ViewTreeObserver r1 = r0.getViewTreeObserver();
        if (r1 == null) goto L7;
        r1.removeOnGlobalLayoutListener(this.r);
    L7:
        ScreenCaptureAudienceLandContainer r2 = this.k;
        if (r2 != null) goto L10;
    L20:
        com.yy.hiyo.channel.base.service.j r3 = c();
        if (r3 == null) goto L23;
        Activity r4 = r3.getContext();
    L24:
        if (r4 == null) goto L30;
        r4.setRequestedOrientation(1);
        return;
    L30:
        return;
    L23:
        r4 = null;
        goto L24
    L10:
        if (r2.getParent() == null) goto L20;
        if ((r2.getParent() instanceof ViewGroup) == false) goto L20;
        ViewParent r5 = r2.getParent();     // Catch: Exception -> L15
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L15
        ((ViewGroup) r5).removeView(r2);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L20;
        throw e;
    }

    @Override // com.yy.hiyo.screenlive.base.f
    public void onDestroy() {
        com.yy.base.logger.m.l("AudienceLandLiveHandler", "onDestroy", new Object[0]);
        SeatPresenter r2 = (SeatPresenter) d(SeatPresenter.class);
        if (r2 == null) goto L5;
        r2.Ag(null);
    L5:
        BasePresenter r3 = d(PublicScreenPresenter.class);
        if ((r3 instanceof InterceptPublicScreenPresenter) == false) goto L8;
        InterceptPublicScreenPresenter r4 = (InterceptPublicScreenPresenter) r3;
    L9:
        if (r4 == null) goto L12;
        r4.oh(null);
    L12:
        EntranceShowPresenter r5 = (EntranceShowPresenter) d(EntranceShowPresenter.class);
        if (r5 == null) goto L15;
        r5.Qf(false);
    L15:
        PublicScreenPresenter r0 = (PublicScreenPresenter) d(PublicScreenPresenter.class);
        if (r0 == null) goto L19;
        r0.hh(null);
    L19:
        BottomPresenter r1 = (BottomPresenter) d(BottomPresenter.class);
        if (r1 == null) goto L22;
        r1.li(true);
    L22:
        ScreenCaptureAudienceLandContainer r6 = this.k;
        if (r6 == null) goto L27;
        ViewTreeObserver r7 = r6.getViewTreeObserver();
        if (r7 == null) goto L27;
        r7.removeOnGlobalLayoutListener(this.r);
    L27:
        ScreenCaptureAudienceLandContainer r8 = this.k;
        if (r8 != null) goto L30;
    L40:
        ScreenCaptureAudienceLandContainer r9 = this.k;
        if (r9 == null) goto L43;
        r9.destroy();
    L43:
        this.k = null;
        com.yy.hiyo.channel.base.service.j r10 = c();
        if (r10 == null) goto L48;
        y r11 = r10.x();
        if (r11 == null) goto L48;
        r11.U3(this.n);
    L48:
        com.yy.hiyo.channel.base.service.j r12 = c();
        if (r12 == null) goto L53;
        h1 r13 = r12.T2();
        if (r13 == null) goto L53;
        r13.Q6(this.p);
    L53:
        Runnable r14 = this.l;
        if (r14 == null) goto L56;
        r14.run();
    L56:
        this.l = null;
        return;
    L30:
        if (r8.getParent() == null) goto L40;
        if ((r8.getParent() instanceof ViewGroup) == false) goto L40;
        ViewParent r15 = r8.getParent();     // Catch: Exception -> L35
        Intrinsics.f(r15, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L35
        ((ViewGroup) r15).removeView(r8);     // Catch: Exception -> L35
    L35:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L40;
        throw e;
    L8:
        r4 = null;
        goto L9
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void onPause() {
        com.yy.hiyo.channel.base.service.j r0 = c();
        if (r0 == null) goto L11;
        y r1 = r0.x();
        if (r1 == null) goto L11;
        ChannelDetailInfo r2 = r1.a1();
        if (r2 == null) goto L11;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L11;
        String r4 = r3.roomAvatar;
    L12:
        r(true, r4);
        return;
    L11:
        r4 = null;
        goto L12
    }

    @Override // com.yy.hiyo.screenlive.base.c, com.yy.hiyo.screenlive.base.f, com.yy.hiyo.screenlive.base.g
    public void onStop() {
        r(false, "");
    }

    public final void p() {
    }

    public void q(@NotNull j r3) {
        Intrinsics.checkNotNullParameter(r3, "viewHelper");
        View r0 = r3.b("PLAYVIEW");
        if ((r0 instanceof ViewGroup) == false) goto L5;
        ViewGroup r1 = (ViewGroup) r0;
    L6:
        this.c = r1;
        this.d = r3.b("CHATVIEW");
        this.f = r3.b("SEATVIEW");
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void r(boolean r2, @Nullable String r3) {
        ScreenCaptureAudienceLandContainer r0 = this.k;
        if (r0 == null) goto L6;
        r0.M3(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void setPlayContainer(@NotNull ViewGroup r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        if (r3.getParent() != null) goto L5;
    L13:
        ScreenCaptureAudienceLandContainer r0 = this.k;
        if (r0 == null) goto L19;
        r0.B3(r3);
        return;
    L19:
        return;
    L5:
        if ((r3.getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r1 = r3.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r1).removeView(r3);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void v() {
        r(false, "");
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void w(int r1, int r2) {
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void w2(int r2, int r3) {
        this.g = r2;
        this.h = r3;
        ScreenCaptureAudienceLandContainer r0 = this.k;
        if (r0 == null) goto L6;
        r0.R3(r2, r3);
        return;
    }
}
