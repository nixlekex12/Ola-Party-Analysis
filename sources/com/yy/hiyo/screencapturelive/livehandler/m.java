package com.yy.hiyo.screencapturelive.livehandler;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.IBinder;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.screencapturelive.presenters.MovieScreenLivePresenter;
import com.yy.hiyo.screencapturelive.views.ScreenCaptureAnchorContainer;
import com.yy.hiyo.screencapturelive.views.StartLiveGuideView;
import com.yy.hiyo.screenlive.base.ScreenLiveDataPresenter;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class m implements com.yy.hiyo.screenlive.base.d {

    @NotNull
    public static final a o = null;

    @NotNull
    private BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> a;

    @NotNull
    private final e0 b;

    @Nullable
    private ScreenCaptureAnchorContainer c;

    @Nullable
    private StartLiveGuideView d;

    @NotNull
    private String e;
    private boolean f;
    private boolean g;

    @Nullable
    private MovieScreenLiveGuardService.b h;

    @Nullable
    private Integer i;

    @Nullable
    private ServiceConnection j;

    @NotNull
    private final c k;

    @NotNull
    private final t l;

    @NotNull
    private final d m;

    @NotNull
    private final e n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ Activity a;

        b(Activity r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.base.logger.m.l("MovieScreenLiveAnchorPresenter", "checkShowOverlayPermissionDialog on cancel", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.base.logger.m.l("MovieScreenLiveAnchorPresenter", "checkShowOverlayPermissionDialog ok", new Object[0]);
            this.a.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + this.a.getPackageName())), 0);
        }
    }

    public static final class c implements com.yy.hiyo.screencapturelive.views.a {
        final /* synthetic */ m a;

        c(m r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.screencapturelive.views.a
        public void onClick() {
            com.yy.base.logger.m.l("MovieScreenLiveAnchorPresenter", "onClick data:" + m.e(this.a), new Object[0]);
            Integer r1 = m.e(this.a);
            if (r1 != null) goto L6;
        L10:
            ScreenLiveDataPresenter r0 = (ScreenLiveDataPresenter) this.a.s().getPresenter(ScreenLiveDataPresenter.class);
            if (r0 == null) goto L15;
        L12:
            r0.Nf(null);
            return;
        L15:
            return;
        L6:
            if (r1.intValue() != 1) goto L10;
            r0 = (ScreenLiveDataPresenter) this.a.s().getPresenter(ScreenLiveDataPresenter.class);
            if (r0 != null) goto L12;
        }
    }

    public static final class d implements ScreenCaptureAnchorContainer.b {
        final /* synthetic */ m a;

        d(m r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.screencapturelive.views.ScreenCaptureAnchorContainer.b
        public void a() {
            if (m.d(this.a) == false) goto L6;
            return;
        L6:
            if (m.j(this.a) == null) goto L8;
            return;
        L8:
            BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r0 = this.a.s();
            if (r0 == null) goto L15;
            e0 r1 = r0.getChannel();
            if (r1 == null) goto L15;
            Activity r2 = r1.getContext();
            if (r2 == null) goto L15;
            m.n(this.a, new StartLiveGuideView(r2));
        L15:
            StartLiveGuideView r3 = m.j(this.a);
            if (r3 == null) goto L18;
            r3.setOnGuideCallback(m.k(this.a));
        L18:
            AbsChannelWindow r4 = this.a.s().ef();
            if (r4 == null) goto L24;
            RelativeLayout r5 = r4.getExtLayer();
            if (r5 == null) goto L25;
            StartLiveGuideView r6 = m.j(this.a);
            Intrinsics.e(r6);
            r5.addView(r6);
            return;
        L25:
            return;
        }

        @Override // com.yy.hiyo.screencapturelive.views.ScreenCaptureAnchorContainer.b
        public void b() {
            com.yy.base.logger.m.l("MovieScreenLiveAnchorPresenter", "pauseLive", new Object[0]);
            ScreenLiveDataPresenter r0 = (ScreenLiveDataPresenter) this.a.s().getPresenter(ScreenLiveDataPresenter.class);
            if (r0 == null) goto L6;
            r0.Jf(null);
            return;
        }

        @Override // com.yy.hiyo.screencapturelive.views.ScreenCaptureAnchorContainer.b
        public void c() {
            com.yy.base.logger.m.l("MovieScreenLiveAnchorPresenter", "continueLive", new Object[0]);
            if (m.d(this.a) == false) goto L5;
            return;
        L5:
            ScreenLiveDataPresenter r0 = (ScreenLiveDataPresenter) this.a.s().getPresenter(ScreenLiveDataPresenter.class);
            if (r0 == null) goto L9;
            r0.tf(null);
            return;
        }

        @Override // com.yy.hiyo.screencapturelive.views.ScreenCaptureAnchorContainer.b
        public void stopLive() {
            com.yy.base.logger.m.l("MovieScreenLiveAnchorPresenter", "stopLive", new Object[0]);
            ScreenLiveDataPresenter r0 = (ScreenLiveDataPresenter) this.a.s().getPresenter(ScreenLiveDataPresenter.class);
            if (r0 == null) goto L6;
            r0.Nf(null);
            return;
        }
    }

    public static final class e implements com.yy.hiyo.screencapturelive.views.c {
        final /* synthetic */ m a;

        public static final class a implements com.yy.appbase.service.callback.m {
            final /* synthetic */ m a;

            /* JADX INFO: renamed from: com.yy.hiyo.screencapturelive.livehandler.m$e$a$a, reason: collision with other inner class name */
            public static final class C2309a implements com.yy.appbase.service.oos.b {
                final /* synthetic */ m a;

                C2309a(m r1) {
                    this.a = r1;
                }

                @Override // com.yy.appbase.service.oos.b
                public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
                    com.yy.base.logger.m.d("MovieScreenLiveAnchorPresenter", "onFailure code:" + r3 + ", e:" + r4, new Object[0]);
                    StartLiveGuideView r5 = m.j(this.a);
                    if (r5 == null) goto L5;
                    r5.O3("");
                L5:
                    m.m(this.a, "");
                    ToastUtils.l(com.yy.base.g.b, R.string.upload_failed);
                }

                @Override // com.yy.appbase.service.oos.b
                public /* synthetic */ boolean c() {
                    return com.yy.appbase.service.oos.a.a(this);
                }

                @Override // com.yy.appbase.service.oos.b
                public void d(@Nullable UploadObjectRequest r5) {
                    StringBuilder r0 = new StringBuilder();
                    r0.append("onClickChooseAvatar upload success!!!,req:");
                    String r1 = null;
                    if (r5 == null) goto L5;
                    String r2 = r5.mUrl;
                L6:
                    r0.append(r2);
                    com.yy.base.logger.m.l("MovieScreenLiveAnchorPresenter", r0.toString(), new Object[0]);
                    m r3 = this.a;
                    if (r5 == null) goto L9;
                    r1 = r5.mUrl;
                L9:
                    if (r1 != null) goto L11;
                    r1 = "";
                L11:
                    m.m(r3, r1);
                    StartLiveGuideView r6 = m.j(this.a);
                    if (r6 == null) goto L14;
                    r6.N3(true);
                L14:
                    StartLiveGuideView r7 = m.j(this.a);
                    if (r7 == null) goto L18;
                    r7.M3(true);
                    return;
                L18:
                    return;
                L5:
                    r2 = null;
                    goto L6
                }
            }

            a(m r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.m
            public void L5(@Nullable String r5) {
                com.yy.base.logger.m.l("MovieScreenLiveAnchorPresenter", "onClickChooseAvatar on chose path:" + r5, new Object[0]);
                StartLiveGuideView r0 = m.j(this.a);
                if (r0 == null) goto L5;
                r0.N3(false);
            L5:
                StartLiveGuideView r1 = m.j(this.a);
                if (r1 == null) goto L8;
                r1.O3(r5);
            L8:
                y r2 = (y) ServiceManagerProxy.getService(y.class);
                if (r2 == null) goto L15;
                if (r5 == null) goto L12;
                Integer r3 = Integer.valueOf(r5.hashCode());
            L13:
                r2.bf(String.valueOf(r3), r5, new C2309a(this.a));
                return;
            L12:
                r3 = null;
                goto L13
            }

            @Override // com.yy.appbase.service.callback.m
            public /* synthetic */ void j8() {
                com.yy.appbase.service.callback.l.b(this);
            }

            @Override // com.yy.appbase.service.callback.m
            public /* synthetic */ void onBackPress() {
                com.yy.appbase.service.callback.l.a(this);
            }
        }

        e(m r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.screencapturelive.views.c
        public void a() {
            com.yy.base.logger.m.l("MovieScreenLiveAnchorPresenter", "onClickChooseAvatar click", new Object[0]);
            ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).xx("BbsTagCreate", new a(this.a), 3);
        }

        @Override // com.yy.hiyo.screencapturelive.views.c
        public void b() {
            StartLiveGuideView r0 = m.j(this.a);
            if (r0 == null) goto L11;
            MovieScreenLivePresenter r1 = (MovieScreenLivePresenter) this.a.s().getPresenter(MovieScreenLivePresenter.class);
            if (r1 == null) goto L11;
            AbsChannelWindow r2 = r1.ef();
            if (r2 == null) goto L11;
            RelativeLayout r3 = r2.getExtLayer();
            if (r3 == null) goto L11;
            r3.removeView(r0);
        L11:
            m.n(this.a, null);
        }

        @Override // com.yy.hiyo.screencapturelive.views.c
        public void c() {
            com.yy.base.logger.m.l("MovieScreenLiveAnchorPresenter", "onClickStartLive", new Object[0]);
            m.o(this.a, true);
            ScreenLiveDataPresenter r0 = (ScreenLiveDataPresenter) this.a.s().getPresenter(ScreenLiveDataPresenter.class);
            if (r0 == null) goto L6;
            r0.Mf(m.h(this.a), null);
            return;
        }
    }

    public static final class f implements ServiceConnection {
        final /* synthetic */ m a;

        f(m r1) {
            this.a = r1;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(@Nullable ComponentName r2, @Nullable IBinder r3) {
            m r4 = this.a;
            if ((r3 instanceof MovieScreenLiveGuardService.b) == false) goto L5;
            MovieScreenLiveGuardService.b r5 = (MovieScreenLiveGuardService.b) r3;
        L6:
            m.l(r4, r5);
            MovieScreenLiveGuardService.b r6 = m.g(this.a);
            if (r6 == null) goto L9;
            r6.b(m.i(this.a));
        L9:
            MovieScreenLiveGuardService.b r7 = m.g(this.a);
            if (r7 == null) goto L13;
            r7.c(true);
            return;
        L13:
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(@Nullable ComponentName r2) {
            m.l(this.a, null);
        }
    }

    static {
        o = new a(null);
    }

    public m(@NotNull BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.a = r2;
        this.b = r2.getChannel();
        this.e = "";
        this.g = true;
        this.k = new c(this);
        this.l = new l(this);
        this.m = new d(this);
        this.n = new e(this);
    }

    public static /* synthetic */ void a(m r0, com.yy.framework.core.y r1) {
        t(r0, r1);
    }

    public static final /* synthetic */ boolean d(m r0) {
        return r0.p();
    }

    public static final /* synthetic */ Integer e(m r0) {
        return r0.i;
    }

    public static final /* synthetic */ MovieScreenLiveGuardService.b g(m r0) {
        return r0.h;
    }

    public static final /* synthetic */ String h(m r0) {
        return r0.e;
    }

    public static final /* synthetic */ c i(m r0) {
        return r0.k;
    }

    public static final /* synthetic */ StartLiveGuideView j(m r0) {
        return r0.d;
    }

    public static final /* synthetic */ e k(m r0) {
        return r0.n;
    }

    public static final /* synthetic */ void l(m r0, MovieScreenLiveGuardService.b r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void m(m r0, String r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void n(m r0, StartLiveGuideView r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void o(m r0, boolean r1) {
        r0.f = r1;
    }

    private final boolean p() {
        return false;
    }

    private final void q() {
        Activity r0 = this.b.getContext();
        boolean r3 = d1.g("key_screencap_dialog_first_show", false);
        com.yy.base.logger.m.l("MovieScreenLiveAnchorPresenter", "checkShowOverlayPermissionDialog show:" + this.f + ", activity:" + r0 + ", firstShow:" + r3, new Object[0]);
        if (this.f == false) goto L11;
        if (r0 == null) goto L11;
        if (r3 == true) goto L7;
    L8:
        f0 r1 = f0.b().e(x0.k(R.string.title_open_float_window)).d(new b(r0)).a();
        com.yy.framework.core.ui.dialog.frame.h r2 = this.a.getMvpContext().getDialogLinkManager();
        if (r2 == null) goto L11;
        r2.x(r1);
        goto L11
    L7:
        if (com.yy.appbase.permission.helper.e.u(r0) == false) goto L8;
    L11:
        d1.u("key_screencap_dialog_first_show", true);
    }

    private final void r() {
        if (this.j == null) goto L6;
        MovieScreenLiveGuardService.c.d();
        this.j = null;
        return;
    }

    private static final void t(m r3, com.yy.framework.core.y r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L15;
        Object r5 = r4.b;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r5).booleanValue() == true) goto L11;
        r3.u();
        return;
    L11:
        if (r3.g == false) goto L16;
        r3.r();
        return;
    L16:
        return;
    L15:
        return;
    L5:
        if (r4.a != com.yy.framework.core.e.e) goto L7;
        r0 = true;
        goto L7
    }

    private final void u() {
        Integer r0 = this.i;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.intValue() == 1) goto L8;
        return;
    L8:
        if (this.j != null) goto L21;
        String r1 = null;
        this.h = null;
        this.j = new f(this);
        MovieScreenLiveGuardService.a r2 = MovieScreenLiveGuardService.c;
        e0 r3 = this.b;
        if (r3 == null) goto L18;
        com.yy.hiyo.channel.base.service.y r4 = r3.x();
        if (r4 == null) goto L18;
        ChannelDetailInfo r5 = r4.a1();
        if (r5 == null) goto L18;
        ChannelInfo r6 = r5.baseInfo;
        if (r6 == null) goto L18;
        r1 = r6.name;
    L18:
        ServiceConnection r7 = this.j;
        Intrinsics.e(r7);
        r2.c(r1, r7);
        return;
    }

    @Override // com.yy.hiyo.screenlive.base.d
    public void K0() {
        this.g = true;
        r();
    }

    @Override // com.yy.hiyo.screenlive.base.d
    public void b(@NotNull com.yy.hiyo.channel.base.service.j r3, @NotNull View r4) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r4, "holder");
        if (this.c == null) goto L5;
    L7:
        ScreenCaptureAnchorContainer r5 = this.c;
        if (r5 == null) goto L11;
        r5.setListener(this.m);
    L11:
        z.i().p(com.yy.framework.core.e.e, this.l);
        return;
    L5:
        if ((r4 instanceof YYPlaceHolderView) == false) goto L7;
        Activity r6 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "channel.context");
        ScreenCaptureAnchorContainer r0 = new ScreenCaptureAnchorContainer(r6);
        this.c = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r4).c(r0);
        goto L7
    }

    @Override // com.yy.hiyo.screenlive.base.d
    public void c(int r2) {
        this.i = Integer.valueOf(r2);
        ScreenCaptureAnchorContainer r0 = this.c;
        if (r0 == null) goto L6;
        r0.B3(r2);
    L6:
        if (r2 != 1) goto L8;
        e r3 = this.n;
        if (r3 == null) goto L16;
        r3.b();
    L16:
        MovieScreenLiveGuardService.b r4 = this.h;
        if (r4 == null) goto L19;
        r4.c(true);
    L19:
        q();
        return;
    L8:
        if (r2 != 2) goto L23;
        MovieScreenLiveGuardService.b r5 = this.h;
        if (r5 == null) goto L21;
        r5.c(false);
        return;
    L21:
        return;
    }

    @Override // com.yy.hiyo.screenlive.base.d
    public void f() {
        this.g = false;
        u();
    }

    @Override // com.yy.hiyo.screenlive.base.d
    public void onDestroy() {
        z.i().t(com.yy.framework.core.e.e, this.l);
        r();
    }

    @NotNull
    public final BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> s() {
        return this.a;
    }
}
