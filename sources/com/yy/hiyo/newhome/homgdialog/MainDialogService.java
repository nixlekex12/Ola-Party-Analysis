package com.yy.hiyo.newhome.homgdialog;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.deeplink.data.DeepLinkParam;
import com.yy.appbase.growth.l;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.a0;
import com.yy.framework.core.m;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.newhome.homgdialog.ad.ADDialogService;
import com.yy.hiyo.newhome.homgdialog.nps.NPSService;
import com.yy.hiyo.newhome.homgdialog.rate.RateGuideController;
import com.yy.hiyo.newhome.v5.HomeData;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.NaviItemV5;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MainDialogService implements com.yy.hiyo.newhome.v5.dialog.d, com.yy.hiyo.home.base.b, t {

    @NotNull
    private static final a s = null;

    @NotNull
    private final m a;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h b;

    @Nullable
    private com.yy.hiyo.newhome.homgdialog.b c;

    @Nullable
    private ADDialogService d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    @Nullable
    private com.yy.hiyo.game.source.b i;

    @Nullable
    private RateGuideController j;

    @NotNull
    private final j k;

    @NotNull
    private final j l;
    private boolean m;
    private boolean n;
    private boolean o;

    @Nullable
    private HomeNaviType p;

    @NotNull
    private final Runnable q;

    @NotNull
    private final com.yy.base.event.kvo.helper.a r;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[HomeNaviType.values().length];
            r0[HomeNaviType.CHANNEL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[HomeNaviType.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[HomeNaviType.DISCOVER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class c<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public c(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            z.i().l(y.a(a0.x));
        }
    }

    public static final class e implements DefaultWindow.a {
        final /* synthetic */ MainDialogService a;

        e(MainDialogService r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void e(@Nullable DefaultWindow r2) {
            q.i(this, r2);
            if (r2 == null) goto L5;
            String r3 = r2.getName();
        L7:
            if (Intrinsics.c(r3, "HomePageNew") == false) goto L10;
            MainDialogService.s(this.a, false);
            return;
        L10:
            return;
        L5:
            r3 = null;
            goto L7
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void f(@Nullable DefaultWindow r2) {
            q.f(this, r2);
            if (r2 == null) goto L5;
            String r3 = r2.getName();
        L7:
            if (Intrinsics.c(r3, "HomePageNew") == false) goto L10;
            MainDialogService.q(this.a, false);
            return;
        L10:
            return;
        L5:
            r3 = null;
            goto L7
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void n(DefaultWindow r1) {
            q.d(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            q.j(this, r1);
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ MainDialogService a;

        public f(MainDialogService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            z.i().p(com.yy.framework.core.e.s, this.a);
            z.i().p(com.yy.framework.core.e.e, this.a);
            final MainDialogService r1 = this.a;
            ServiceManagerProxy.b(new c(new MainDialogService$1$1(r1)));
            MainDialogService.p(this.a);
        }
    }

    static {
        s = new a(null);
    }

    public MainDialogService(@NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        this.a = r3;
        this.b = ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).sq();
        this.f = k.b(new MainDialogService$mRechargeWarningDialogPresenter$2(this));
        this.g = k.b(new MainDialogService$mWebDialogPresenter$2(this));
        this.h = k.b(new MainDialogService$mGoldAwardPresenter$2(this));
        this.k = k.b(new MainDialogService$mSocialMediaRewardDialogPresenter$2(this));
        this.l = k.b(new MainDialogService$npsService$2(this));
        this.o = true;
        this.q = new com.yy.hiyo.newhome.homgdialog.d(this);
        this.r = new com.yy.base.event.kvo.helper.a(this);
        u.X(new f(this), 0);
    }

    private final com.yy.hiyo.newhome.homgdialog.gold.c A() {
        return (com.yy.hiyo.newhome.homgdialog.gold.c) this.h.getValue();
    }

    private final boolean C() {
        AbstractWindow r0 = this.a.k2().f();
        if (r0 == null) goto L5;
        String r1 = r0.getName();
    L7:
        return Intrinsics.c(r1, "HomePageNew");
    L5:
        r1 = null;
        goto L7
    }

    private final com.yy.hiyo.newhome.homgdialog.prompt.b D() {
        return (com.yy.hiyo.newhome.homgdialog.prompt.b) this.f.getValue();
    }

    private final com.yy.hiyo.newhome.homgdialog.socialmedia.e E() {
        return (com.yy.hiyo.newhome.homgdialog.socialmedia.e) this.k.getValue();
    }

    private final h H() {
        return (h) this.g.getValue();
    }

    private final NPSService J() {
        return (NPSService) this.l.getValue();
    }

    private final void K() {
        com.yy.base.logger.m.l("MainDialogService", "hideAllDialog", new Object[0]);
        this.b.a();
    }

    private final boolean N() {
        if (com.yy.base.g.o == true) goto L5;
        return false;
    L5:
        Object r0 = v.r().i(l.a0);
        if ((r0 instanceof Boolean) == false) goto L8;
        Boolean r1 = (Boolean) r0;
    L9:
        com.yy.base.logger.m.l("MainDialogService", "HomeDialog panel is showing: " + r1, new Object[0]);
        if (r1 != null) goto L12;
        return false;
    L12:
        return r1.booleanValue();
    L8:
        r1 = null;
        goto L9
    }

    private final void O() {
        DefaultWindow.addGlobalMonitor(new e(this));
    }

    private final void R() {
        com.yy.base.logger.m.l("MainDialogService", "onChannelTabHide", new Object[0]);
        g0();
        this.m = true;
        com.yy.hiyo.newhome.homgdialog.b r0 = this.c;
        if (r0 == null) goto L5;
        r0.onHomeMainHidden();
    L5:
        D().e();
        com.yy.hiyo.game.source.b r1 = this.i;
        if (r1 == null) goto L8;
        r1.b();
    L8:
        RateGuideController r2 = this.j;
        if (r2 == null) goto L11;
        r2.onHomeMainHidden();
    L11:
        K();
    }

    private final void S() {
        if (this.o == false) goto L5;
        this.o = false;
        t();
    L5:
        com.yy.hiyo.newhome.homgdialog.applistreadremind.e.b.b(this.b);
        com.yy.hiyo.newhome.homgdialog.b r0 = this.c;
        if (r0 == null) goto L8;
        r0.zO();
    L8:
        D().f();
        H().i();
        if (com.yy.hiyo.game.source.a.a(this.b) == false) goto L21;
        if (this.i != null) goto L17;
        IGameService r1 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        if (r1 == null) goto L15;
        com.yy.hiyo.game.source.b r2 = r1.L3(this.b);
    L16:
        this.i = r2;
        goto L17
    L15:
        r2 = null;
    L17:
        com.yy.hiyo.game.source.b r3 = this.i;
        if (r3 == null) goto L21;
        r3.a();
    L21:
        if (this.m == false) goto L23;
        E().a();
    L23:
        u();
        if (com.yy.base.g.o == true) goto L26;
        return;
    L26:
        if (c(true) == false) goto L28;
        u.X(new com.yy.hiyo.newhome.homgdialog.e(), 3000);
        return;
    L28:
        com.yy.hiyo.wallet.base.h r4 = (com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class);
        if (r4 == null) goto L35;
        r4.uJ(false);
        return;
    }

    private static final void T() {
        com.yy.hiyo.wallet.base.h r1 = (com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class);
        boolean r2 = true;
        if (r1 != null) goto L5;
    L7:
        r2 = false;
    L8:
        if (r2 == false) goto L13;
        com.yy.hiyo.wallet.base.h r0 = (com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class);
        if (r0 == null) goto L14;
        r0.Mt(300, null);
        return;
    L14:
        return;
    L13:
        return;
    L5:
        if (r1.wN() != true) goto L7;
        goto L7
    }

    private final void X() {
        g0();
    }

    private final void Y() {
        z();
        u();
    }

    private final void Z(boolean r1) {
        if (r1 == true) goto L4;
        K();
    L4:
        h0(this.p);
    }

    private final void d0(boolean r1) {
        NaviItemV5 r2 = ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).M().getSelectedItem();
        if (r2 == null) goto L5;
        HomeNaviType r3 = r2.getType();
    L6:
        this.p = r3;
        i0(r3);
        return;
    L5:
        r3 = null;
        goto L6
    }

    public static /* synthetic */ void e() {
        y();
    }

    public static /* synthetic */ void f() {
        T();
    }

    private final void g0() {
        u.Y(this.q);
    }

    public static /* synthetic */ void h(MainDialogService r0, Boolean r1) {
        x(r0, r1);
    }

    private final void h0(HomeNaviType r3) {
        if (r3 != null) goto L4;
        int r0 = -1;
    L6:
        if (r0 != 1) goto L8;
        R();
    L15:
        if (r3 == null) goto L21;
        ADDialogService r1 = this.d;
        if (r1 == null) goto L19;
        r1.g(r3);
    L19:
        J().r(r3);
        return;
    L21:
        return;
    L8:
        if (r0 != 2) goto L10;
        X();
        goto L15
    L10:
        if (r0 != 3) goto L15;
        g0();
        goto L15
    L4:
        r0 = b.a[r3.ordinal()];
        goto L6
    }

    public static /* synthetic */ void i(MainDialogService r0) {
        v(r0);
    }

    private final void i0(HomeNaviType r3) {
        this.p = r3;
        if (r3 != null) goto L5;
        int r0 = -1;
    L7:
        if (r0 != 1) goto L9;
        S();
    L16:
        z();
        ADDialogService r1 = this.d;
        if (r1 == null) goto L19;
        r1.h(r3);
    L19:
        J().s(r3);
        return;
    L9:
        if (r0 != 2) goto L11;
        Y();
        goto L16
    L11:
        if (r0 != 3) goto L16;
        u();
        goto L16
    L5:
        r0 = b.a[r3.ordinal()];
        goto L7
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h l(MainDialogService r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a n(MainDialogService r0) {
        return r0.r;
    }

    @KvoMethodAnnotation(name = "selectedItem", sourceClass = HomeData.class, thread = 1)
    private final void onTabSelected(com.yy.base.event.kvo.b r1) {
        if (((NaviItemV5) r1.o()) == null) goto L6;
        Z(true);
        d0(true);
        return;
    }

    public static final /* synthetic */ void p(MainDialogService r0) {
        r0.O();
    }

    public static final /* synthetic */ void q(MainDialogService r0, boolean r1) {
        r0.Z(r1);
    }

    public static final /* synthetic */ void s(MainDialogService r0, boolean r1) {
        r0.d0(r1);
    }

    private final void t() {
        com.yy.base.logger.m.l("MainDialogService", "channelTabFirstShow", new Object[0]);
        u.X(new d(), 2000);
    }

    private final void u() {
        if (this.j == null) goto L5;
    L7:
        u.X(this.q, 1000);
        return;
    L5:
        if (com.yy.base.env.l.Z == true) goto L7;
        this.j = new RateGuideController(this.a, this);
        goto L7
    }

    private static final void v(final MainDialogService r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        RateGuideController r0 = r2.j;
        if (r0 == null) goto L6;
        r0.MO(new com.yy.hiyo.newhome.homgdialog.f(r2));
        return;
    }

    private static final void x(MainDialogService r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.c(false) == true) goto L5;
        return;
    L5:
        if (r2.m == true) goto L7;
        return;
    L7:
        if (r3.booleanValue() == true) goto L12;
        u.X(new g(), 500);
        return;
    }

    private static final void y() {
        com.yy.appbase.service.t r0 = (com.yy.appbase.service.t) ServiceManagerProxy.getService(com.yy.appbase.service.t.class);
        if (r0 == null) goto L6;
        r0.Ke();
        return;
    }

    private final void z() {
        if (this.d != null) goto L6;
        this.d = new ADDialogService(this);
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.dialog.d
    public void F4() {
        com.yy.base.logger.m.l("MainDialogService", "showPromptDialog", new Object[0]);
        D().g();
    }

    @Override // com.yy.hiyo.newhome.v5.dialog.d
    public void Jb(@NotNull DeepLinkParam r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        if (this.c != null) goto L6;
        this.c = new com.yy.hiyo.newhome.homgdialog.b(this.a, this);
    L6:
        if (b(HomeNaviType.CHANNEL) == false) goto L10;
        com.yy.hiyo.newhome.homgdialog.b r0 = this.c;
        if (r0 == null) goto L10;
        r0.zO();
    L10:
        com.yy.hiyo.newhome.homgdialog.b r1 = this.c;
        if (r1 == null) goto L14;
        r1.yO(r3);
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.dialog.d
    public void K0() {
        ADDialogService r0 = this.d;
        if (r0 == null) goto L6;
        r0.f();
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.dialog.d
    public void T7() {
        com.yy.base.logger.m.l("MainDialogService", "showBirthUpdateDialog", new Object[0]);
        com.yy.hiyo.newhome.homgdialog.birthupdate.a.a.a(this.b);
    }

    @Override // com.yy.hiyo.home.base.b
    @NotNull
    public com.yy.framework.core.ui.dialog.frame.h W() {
        return this.b;
    }

    @Override // com.yy.hiyo.home.base.b
    public boolean b(@NotNull HomeNaviType r2) {
        Intrinsics.checkNotNullParameter(r2, "tabType");
        NaviItemV5 r0 = ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).M().getSelectedItem();
        if (r0 == null) goto L5;
        HomeNaviType r1 = r0.getType();
    L6:
        if (r1 != r2) goto L8;
        return true;
    L8:
        return false;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.home.base.b
    public boolean c(boolean r6) {
        c0 r1 = ServiceManagerProxy.d();
        if (r1 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L13;
        if (((com.yy.hiyo.newhome.v5.b) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.b.class)).J5() == false) goto L13;
        return false;
    L13:
        if (C() == true) goto L17;
        com.yy.base.logger.m.l("MainDialogService", "canShowDialog: main page is not showing", new Object[0]);
        return false;
    L17:
        if (com.yy.base.env.l.w0 == false) goto L21;
        com.yy.base.logger.m.l("MainDialogService", "canShowDialog: splash is showing", new Object[0]);
        return false;
    L21:
        if (com.yy.framework.core.ui.dialog.frame.YYDialog.b.hasDialogShowing() == false) goto L24;
        com.yy.base.logger.m.l("MainDialogService", "canShowDialog: other dialog is showing", new Object[0]);
        return false;
    L24:
        if (r6 == true) goto L26;
    L29:
        boolean r7 = true;
    L30:
        com.yy.base.logger.m.l("MainDialogService", "canShowDialog: canShow=" + r7, new Object[0]);
        if (r7 == true) goto L34;
        return false;
    L34:
        return !N();
    L26:
        if (this.n == false) goto L29;
        r7 = false;
        goto L30
    L5:
        if (r1.b(com.yy.hiyo.newhome.v5.b.class) != true) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.home.base.b
    public void d(int r1) {
        this.n = true;
    }

    @Override // com.yy.hiyo.newhome.v5.dialog.d
    public void lH() {
        com.yy.base.logger.m.l("MainDialogService", "showGoldAwardDialog", new Object[0]);
        A().b();
    }

    @Override // com.yy.hiyo.newhome.v5.dialog.d
    public void ni(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        com.yy.base.logger.m.l("MainDialogService", "showWebDialog", new Object[0]);
        boolean r0 = b(HomeNaviType.CHANNEL);
        H().l(r4, r0);
        if (r0 == false) goto L6;
        H().i();
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.NOTIFICATION);
        int r0 = r5.a;
        if (r0 != com.yy.framework.core.e.s) goto L8;
        this.d = null;
        if (com.yy.appbase.account.b.n() <= 0) goto L19;
        z();
        return;
    L19:
        return;
    L8:
        if (r0 != com.yy.framework.core.e.e) goto L21;
        Object r6 = r5.b;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Boolean");
        boolean r7 = ((Boolean) r6).booleanValue();
        if (r7 == true) goto L12;
    L14:
        com.yy.base.logger.m.l("MainDialogService", "onForegroundChange: isForeground=" + r7, new Object[0]);
        if (r7 == false) goto L17;
        d0(false);
        return;
    L17:
        Z(false);
        return;
    L12:
        if (b(HomeNaviType.CHANNEL) == false) goto L14;
        E().a();
        goto L14
    }
}
