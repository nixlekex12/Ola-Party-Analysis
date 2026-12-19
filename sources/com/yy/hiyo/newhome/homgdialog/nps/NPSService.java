package com.yy.hiyo.newhome.homgdialog.nps;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.t1;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.game.service.f;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.proto.p0;
import com.yy.webservice.WebEnvSettings;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.text.h;
import net.ihago.base.srv.questionnaire.GetNpsReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NPSService {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.home.base.b a;
    private boolean b;

    @NotNull
    private String c;
    private int d;

    @NotNull
    private final j e;

    @NotNull
    private final j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public NPSService(@NotNull com.yy.hiyo.home.base.b r2) {
        Intrinsics.checkNotNullParameter(r2, "dialogCallback");
        this.a = r2;
        this.c = "";
        this.e = k.b(new NPSService$gameLifecycleListener$2(this));
        this.f = k.b(new NPSService$channelLifecycleListener$2(this));
    }

    private final void A() {
        t();
    }

    private final void B() {
        f r0 = (f) ServiceManagerProxy.c().U(f.class);
        if (r0 == null) goto L5;
        r0.unRegisterGameLifecycle(n());
    L5:
        l r1 = (l) ServiceManagerProxy.c().U(l.class);
        if (r1 == null) goto L9;
        r1.Pt(m());
        return;
    }

    public static /* synthetic */ void a(NPSService r0, l r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void b(NPSService r0, f r1) {
        u(r0, r1);
    }

    public static final /* synthetic */ long c(NPSService r2) {
        return r2.l();
    }

    public static final /* synthetic */ void d(NPSService r0) {
        r0.p();
    }

    public static final /* synthetic */ void e(NPSService r0) {
        r0.x();
    }

    public static final /* synthetic */ void f(NPSService r0, String r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void g(NPSService r0, int r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void h(NPSService r0) {
        r0.A();
    }

    private final void i() {
        if (this.b == false) goto L5;
        return;
    L5:
        this.b = true;
        boolean r0 = o();
        boolean r1 = q();
        boolean r3 = false;
        boolean r2 = d1.g("NPS-KEY_HAD_SHOW", false);
        m.l("NPSService", "checkInit nextGap: " + r1 + ", hadShow: " + r2 + ", h5Url: " + this.c, new Object[0]);
        if (r1 == false) goto L8;
        x();
    L11:
        if (r0 == false) goto L16;
        if (r1 == true) goto L16;
        if (r3 == true) goto L18;
        A();
        return;
    L18:
        return;
    L16:
        w();
        return;
    L8:
        if (r2 == false) goto L10;
        return;
    L10:
        r3 = r2;
        goto L11
    }

    private final boolean j(int r2) {
        if (d1.k(y(r2)) < 3) goto L5;
        return true;
    L5:
        return false;
    }

    private final void k() {
        if (this.d > 0) goto L6;
        return;
    L6:
        if (o() == true) goto L10;
        m.l("NPSService", "checkShowNps had no Qualification h5Url: " + this.c, new Object[0]);
        return;
    L10:
        if (this.a.c(true) == true) goto L13;
        m.l("NPSService", "checkShowNps other dialog had show, lastScene: " + this.d, new Object[0]);
        this.d = 0;
        return;
    L13:
        boolean r0 = j(this.d);
        m.l("NPSService", "checkShowNps show: " + r0 + ", lastScene: " + this.d + ", h5Url: " + this.c, new Object[0]);
        if (r0 == false) goto L17;
        z(this.d);
        return;
    }

    private final long l() {
        if (com.yy.base.env.l.F() == false) goto L7;
        return System.currentTimeMillis();
    L7:
        return s1.k();
    }

    private final NPSService$channelLifecycleListener$2.a m() {
        return (NPSService$channelLifecycleListener$2.a) this.f.getValue();
    }

    private final NPSService$gameLifecycleListener$2.a n() {
        return (NPSService$gameLifecycleListener$2.a) this.e.getValue();
    }

    private final boolean o() {
        String r0 = d1.o("NPS-KEY_NPS_URL");
        Intrinsics.checkNotNullExpressionValue(r0, "getStringValue(KEY_NPS_URL)");
        this.c = r0;
        return CommonExtensionsKt.k(r0);
    }

    private final void p() {
        d1.r(y(this.d));
    }

    private final boolean q() {
        long r3 = d1.n("NPS-KEY_START_TIME", 0);
        if (r3 > 0) goto L7;
        d1.x("NPS-KEY_START_TIME", l());
        return true;
    L7:
        if ((l() - r3) > 1209600000) goto L11;
        return false;
    L11:
        return true;
    }

    private final void t() {
        ServiceManagerProxy.c().d(f.class, new com.yy.hiyo.newhome.homgdialog.nps.a(this));
        ServiceManagerProxy.c().d(l.class, new b(this));
    }

    private static final void u(NPSService r1, f r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.registerGameLifecycle(r1.n());
    }

    private static final void v(NPSService r1, l r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.bw(r1.m());
    }

    private final void w() {
        GetNpsReq r0 = new GetNpsReq.Builder().build();
        net.ihago.base.srv.questionnaire.a r1 = (net.ihago.base.srv.questionnaire.a) p0.a.a(net.ihago.base.srv.questionnaire.a.class);
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).a().a(new NPSService$reqConfig$1(this)).a(NPSService$reqConfig$2.INSTANCE);
    }

    private final void x() {
        m.l("NPSService", "resetData", new Object[0]);
        d1.t("NPS-KEY_HAD_SHOW");
        d1.t(y(1));
        d1.t(y(2));
        d1.t(y(3));
        d1.t(y(4));
    }

    private final String y(int r3) {
        String r4 = p1.p("NPS-KEY_SCENE_COUNT-%d", new Object[]{Integer.valueOf(r3)});
        Intrinsics.checkNotNullExpressionValue(r4, "formatWitUSLocal(KEY_SCENE_COUNT, scene)");
        return r4;
    }

    private final void z(int r6) {
        this.d = 0;
        d1.u("NPS-KEY_HAD_SHOW", true);
        B();
        m.l("NPSService", "showNps scene: " + r6 + ", h5Url: " + this.c, new Object[0]);
        String r7 = t1.a(this.c, "source", String.valueOf(r6));
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.Notification.URL);
        if (h.P(r7, "http", false, 2, null) == false) goto L5;
        WebEnvSettings r1 = new WebEnvSettings();
        r1.url = r7;
        r1.isShowBackBtn = false;
        r1.isFullScreen = true;
        r1.disablePullRefresh = true;
        r1.usePageTitle = false;
        r1.webViewBackgroundColor = 0;
        r1.webWindowAnimator = false;
        r1.hideLastWindow = false;
        c0 r8 = ServiceManagerProxy.d();
        Intrinsics.e(r8);
        ((h0) r8.U(h0.class)).loadUrl(r1);
        return;
    L5:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r7);
    }

    public void r(@NotNull HomeNaviType r2) {
        Intrinsics.checkNotNullParameter(r2, "tabType");
    }

    public void s(@Nullable HomeNaviType r6) {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        m.d("NPSService", "onTabShow no login", new Object[0]);
        return;
    L6:
        i();
        if (r6 != HomeNaviType.CHANNEL) goto L10;
        k();
        return;
    }
}
