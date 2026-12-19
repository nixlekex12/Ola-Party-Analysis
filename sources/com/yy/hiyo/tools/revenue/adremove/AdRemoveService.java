package com.yy.hiyo.tools.revenue.adremove;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.hgrouter.HgRouter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.config.y4;
import com.yy.base.activity.ActivityLifecycleImpl;
import com.yy.base.logger.m;
import com.yy.base.utils.t1;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.tools.revenue.report.ReportTrack;
import com.yy.socialplatformbase.callback.q;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.webpanel.IWebPanelCallback;
import com.yy.webservice.webpanel.IWebPanelManager;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.matrix.money.api.adsfree.GetEntranceReq;
import net.matrix.money.api.adsfree.GetEntranceRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class AdRemoveService implements com.yy.hiyo.wallet.base.g {

    @NotNull
    public static final b h = null;

    @Nullable
    private GetEntranceRes a;

    @NotNull
    private List<Integer> b;
    private int c;

    @NotNull
    private String d;

    @NotNull
    private final t f;

    @NotNull
    private final c g;

    @SourceDebugExtension
    public static final class a implements ActivityLifecycleImpl.d {
        final /* synthetic */ AdRemoveService a;

        a(AdRemoveService r1) {
            this.a = r1;
        }

        @Override // com.yy.base.activity.ActivityLifecycleImpl.d
        public void a(@Nullable Activity r7, @Nullable ActivityLifecycleImpl.Lifecycle r8) {
            if (r7 == null) goto L47;
            if (r8 == null) goto L50;
            StringBuilder r0 = new StringBuilder();
            r0.append("onActivityLifecycleChanged ");
            r0.append(AdRemoveService.f(this.a));
            r0.append(" show ");
            GetEntranceRes r1 = AdRemoveService.e(this.a);
            Boolean r2 = null;
            if (r1 == null) goto L8;
            Boolean r3 = r1.show;
        L9:
            r0.append(r3);
            r0.append(" lifecycle ");
            r0.append(r8.name());
            r0.append(' ');
            r0.append(r7);
            m.b("AdRemoveService", r0.toString(), new Object[0]);
            q r4 = (q) HgRouter.g(q.class);
            if (r4 == null) goto L12;
            r2 = Boolean.valueOf(r4.fc(r7));
        L12:
            Boolean r5 = Boolean.TRUE;
            if (Intrinsics.c(r2, r5) == true) goto L15;
            return;
        L15:
            GetEntranceRes r6 = AdRemoveService.e(this.a);
            if (r6 == null) goto L18;
            boolean r9 = Intrinsics.c(r6.show, r5);
        L20:
            if (r9 == false) goto L29;
            if (AdRemoveService.f(this.a) <= 0) goto L29;
            if (r8 != ActivityLifecycleImpl.Lifecycle.RESUME) goto L29;
            if (((ViewGroup) r7.findViewById(R.id.ad_remove_container)) != null) goto L29;
            com.yy.hiyo.tools.revenue.adremove.c r10 = new com.yy.hiyo.tools.revenue.adremove.c(r7);
            r10.setId(R.id.ad_remove_container);
            r7.addContentView(r10, new ViewGroup.LayoutParams(-1, -1));
            m.l("AdRemoveService", "onActivityResume " + AdRemoveService.f(this.a), new Object[0]);
            ReportTrack.a.b(String.valueOf(AdRemoveService.f(this.a)), AdRemoveService.d(this.a));
        L29:
            if (r8 != ActivityLifecycleImpl.Lifecycle.DESTROY) goto L48;
            ViewGroup r11 = (ViewGroup) r7.findViewById(R.id.ad_remove_container);
            if (r11 == null) goto L49;
            m.l("AdRemoveService", "onActivityDestroy " + AdRemoveService.f(this.a), new Object[0]);
            if (r11.getParent() != null) goto L35;
        L43:
            AdRemoveService.c(this.a);
            return;
        L35:
            if ((r11.getParent() instanceof ViewGroup) == false) goto L43;
            ViewParent r12 = r11.getParent();     // Catch: Exception -> L38
            Intrinsics.f(r12, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L38
            ((ViewGroup) r12).removeView(r11);     // Catch: Exception -> L38
        L38:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L43;
            throw e;
        L49:
            return;
        L48:
            return;
        L18:
            r9 = false;
            goto L20
        L8:
            r3 = null;
            goto L9
        L50:
            return;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.socialplatformbase.callback.f {
        final /* synthetic */ AdRemoveService a;

        c(AdRemoveService r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.f
        public void a(int r2) {
            AdRemoveService.n(this.a, r2);
        }

        @Override // com.yy.socialplatformbase.callback.f
        public void b(int r1) {
            AdRemoveService.c(this.a);
        }

        @Override // com.yy.socialplatformbase.callback.f
        public void c(int r1, @Nullable com.yy.socialplatformbase.data.a r2) {
            AdRemoveService.n(this.a, r1);
        }

        @Override // com.yy.socialplatformbase.callback.f
        public void d(int r2) {
            AdRemoveService.n(this.a, r2);
        }

        @Override // com.yy.socialplatformbase.callback.f
        public void e(int r1) {
            AdRemoveService.c(this.a);
        }

        @Override // com.yy.socialplatformbase.callback.f
        public void f(int r2) {
            AdRemoveService.n(this.a, r2);
        }

        @Override // com.yy.socialplatformbase.callback.f
        public void g(int r2, @NotNull com.yy.socialplatformbase.data.a r3) {
            Intrinsics.checkNotNullParameter(r3, "adEntity");
            AdRemoveService.n(this.a, r2);
            if (r3.r != AdRemoveService.f(this.a)) goto L6;
            AdRemoveService r4 = this.a;
            String r5 = r3.g();
            Intrinsics.checkNotNullExpressionValue(r5, "adEntity.placementId");
            AdRemoveService.i(r4, r5);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.f
        public void onError(int r1, int r2, @Nullable String r3) {
            if (r1 != AdRemoveService.f(this.a)) goto L6;
            AdRemoveService.c(this.a);
            return;
        }
    }

    public static final class d implements g {
        final /* synthetic */ IWebPanelManager a;

        d(IWebPanelManager r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.tools.revenue.adremove.g
        public boolean dispatchKeyEvent(@NotNull KeyEvent r3) {
            Intrinsics.checkNotNullParameter(r3, "event");
            int r0 = r3.getKeyCode();
            IWebPanelManager r1 = this.a;
            if (r1 == null) goto L5;
            Boolean r4 = Boolean.valueOf(r1.onKeyEvent(r0, r3));
        L7:
            if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L10;
            return true;
        L10:
            return false;
        L5:
            r4 = null;
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class e implements IWebPanelCallback {
        final /* synthetic */ i a;
        final /* synthetic */ ViewGroup b;

        e(i r1, ViewGroup r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.webservice.webpanel.IWebPanelCallback
        public void onExitWebView(@NotNull IWebPanelManager r3) {
            Intrinsics.checkNotNullParameter(r3, "webPanelManager");
            i r4 = this.a;
            if (r4.getParent() != null) goto L5;
        L13:
            ViewGroup r5 = this.b;
            if ((r5 instanceof com.yy.hiyo.tools.revenue.adremove.c) == false) goto L19;
            ((com.yy.hiyo.tools.revenue.adremove.c) r5).t3();
            return;
        L19:
            return;
        L5:
            if ((r4.getParent() instanceof ViewGroup) == false) goto L13;
            ViewParent r0 = r4.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r0).removeView(r4);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L13;
            throw e;
        }
    }

    public static final class f implements com.yy.hiyo.channel.component.act.webact.data.b {
        final /* synthetic */ AdRemoveService a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ ViewGroup c;

        f(AdRemoveService r1, ViewGroup r2, ViewGroup r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.web.b
        @Nullable
        public c0 getService() {
            return ServiceManagerProxy.d();
        }

        @Override // com.yy.hiyo.channel.component.act.webact.data.b
        public void lg(@NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r4, "jumpUrl");
            Intrinsics.checkNotNullParameter(r5, "webId");
            m.l("AdRemoveService", "jumpToUrl", new Object[0]);
            AdRemoveService.h(this.a, this.b, this.c, r4, r5);
        }

        @Override // com.yy.appbase.web.b
        public boolean yl(@NotNull Message r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            v.r().v(r2);
            return true;
        }
    }

    static {
        h = new b(null);
    }

    public AdRemoveService() {
        this.b = r.p(new Integer[]{998, 1020, 1018, 1015, 1019, 1017});
        this.c = -1;
        this.d = "";
        t r0 = new com.yy.hiyo.tools.revenue.adremove.d(this);
        this.f = r0;
        c r1 = new c(this);
        this.g = r1;
        z.i().p(com.yy.framework.core.e.i, r0);
        z.i().p(com.yy.framework.core.e.s, r0);
        z.i().p(com.yy.framework.core.e.r, r0);
        com.yy.hiyo.wallet.base.h r2 = (com.yy.hiyo.wallet.base.h) HgRouter.g(com.yy.hiyo.wallet.base.h.class);
        if (r2 == null) goto L5;
        r2.zD(r1);
    L5:
        ActivityLifecycleImpl.i().r(new a(this));
    }

    public static /* synthetic */ void b(AdRemoveService r0, y r1) {
        t(r0, r1);
    }

    public static final /* synthetic */ void c(AdRemoveService r0) {
        r0.q();
    }

    public static final /* synthetic */ String d(AdRemoveService r0) {
        return r0.d;
    }

    public static final /* synthetic */ GetEntranceRes e(AdRemoveService r0) {
        return r0.a;
    }

    public static final /* synthetic */ int f(AdRemoveService r0) {
        return r0.c;
    }

    public static final /* synthetic */ void h(AdRemoveService r0, ViewGroup r1, ViewGroup r2, String r3, String r4) {
        r0.u(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void i(AdRemoveService r0, String r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void l(AdRemoveService r0, GetEntranceRes r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void n(AdRemoveService r0, int r1) {
        r0.v(r1);
    }

    private final String p(String r3, int r4) {
        HashMap r0 = new HashMap(3);
        r0.put(RemoteMessageConst.FROM, String.valueOf(r4));
        return t1.b(r3, r0);
    }

    private final void q() {
        this.c = -1;
        this.d = "";
    }

    private final IWebPanelManager s(ViewGroup r4, ViewGroup r5) {
        Context r1 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "webContainer.context");
        i r0 = new i(r1);
        r5.addView(r0, new ViewGroup.LayoutParams(-1, -1));
        h0 r6 = (h0) HgRouter.g(h0.class);
        if (r6 == null) goto L5;
        IWebPanelManager r7 = r6.ny(r0, new e(r0, r4));
    L6:
        r0.setCallback(new d(r7));
        return r7;
    L5:
        r7 = null;
        goto L6
    }

    private static final void t(AdRemoveService r5, y r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        boolean r0 = true;
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L9:
        if (r2 == true) goto L25;
        if (r6 != null) goto L12;
    L14:
        boolean r3 = false;
    L15:
        if (r3 == true) goto L25;
        if (r6 != null) goto L19;
    L21:
        r0 = false;
    L22:
        if (r0 == false) goto L29;
        r5.a = null;
        return;
    L29:
        return;
    L19:
        if (r6.a != com.yy.framework.core.e.r) goto L21;
    L12:
        if (r6.a != com.yy.framework.core.e.s) goto L14;
        r3 = true;
    L25:
        if (r6.a != com.yy.framework.core.e.s) goto L27;
        r5.a = null;
    L27:
        com.yy.hiyo.wallet.base.g.a.a(r5, null, 1, null);
        return;
    L5:
        if (r6.a != com.yy.framework.core.e.i) goto L7;
        r2 = true;
        goto L9
    }

    private final void u(ViewGroup r3, ViewGroup r4, String r5, String r6) {
        IWebPanelManager r0 = s(r3, r4);
        if (r0 != null) goto L5;
        return;
    L5:
        IWebBusinessHandler r1 = r0.getWebBussinessHandler();
        if (r1 == null) goto L8;
        r1.setWebId(r6);
    L8:
        new com.yy.hiyo.tools.revenue.adremove.f(r5, r0).i();
        f r7 = new f(this, r3, r4);
        if (r1 == null) goto L11;
        r1.removeJsEvent(new com.yy.hiyo.tools.revenue.adremove.e(r7));
    L11:
        if (r1 == null) goto L13;
        r1.removeJsEvent(new com.yy.hiyo.tools.revenue.adremove.a(r7));
    L13:
        if (r1 == null) goto L15;
        r1.addJsEvent(new com.yy.hiyo.tools.revenue.adremove.a(r7));
    L15:
        if (r1 == null) goto L18;
        r1.addJsEvent(new com.yy.hiyo.tools.revenue.adremove.e(r7));
        return;
    }

    private final void v(int r5) {
        y4.a r0 = y4.b;
        boolean r2 = false;
        if (r0.a() == true) goto L6;
        m.l("AdRemoveService", "setLocationId return enable is false", new Object[0]);
        return;
    L6:
        List<Integer> r1 = r0.d();
        if (r1 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == false) goto L15;
        List<Integer> r4 = this.b;
    L16:
        if (r4 != null) goto L18;
    L20:
        if (r2 == false) goto L23;
        this.c = r5;
        return;
    L23:
        return;
    L18:
        if (r4.contains(Integer.valueOf(r5)) != true) goto L20;
        r2 = true;
        goto L20
    L15:
        r4 = r0.d();
        goto L16
    L9:
        if (r1.isEmpty() == true) goto L12;
        r3 = false;
        goto L13
    }

    @Override // com.yy.hiyo.wallet.base.g
    public void Eo(@NotNull ViewGroup r4, @NotNull ViewGroup r5) {
        Intrinsics.checkNotNullParameter(r4, "adRemoveContainer");
        Intrinsics.checkNotNullParameter(r5, "webContainer");
        if (this.a != null) goto L5;
        return;
    L5:
        ReportTrack.a.a(String.valueOf(this.c), this.d);
        if (y4.b.b() == false) goto L12;
        GetEntranceRes r0 = this.a;
        Intrinsics.e(r0);
        String r1 = r0.jump_url;
        Intrinsics.checkNotNullExpressionValue(r1, "getAdsfreeRes!!.jump_url");
        String r2 = p(r1, 1);
        if (r2 != null) goto L10;
        return;
    L10:
        u(r4, r5, r2, "ad_remove");
        return;
    }

    @Override // com.yy.hiyo.wallet.base.g
    public void P8(int r4) {
        if (this.a != null) goto L5;
        return;
    L5:
        WebEnvSettings r0 = new WebEnvSettings();
        GetEntranceRes r1 = this.a;
        Intrinsics.e(r1);
        String r2 = r1.jump_url;
        Intrinsics.checkNotNullExpressionValue(r2, "getAdsfreeRes!!.jump_url");
        r0.url = p(r2, r4);
        r0.webViewBackgroundColor = 0;
        h0 r5 = (h0) HgRouter.g(h0.class);
        if (r5 == null) goto L9;
        r5.loadUrl(r0);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.g
    public void QI(@Nullable final com.yy.base.callback.a<Boolean> r6) {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        m.d("AdRemoveService", "reqAdRemoveEntrance return", new Object[0]);
        return;
    L6:
        ((net.matrix.money.api.adsfree.a) p0.a.a(net.matrix.money.api.adsfree.a.class)).a(new GetEntranceReq(Long.valueOf(com.yy.appbase.account.b.n()))).a().a(new AdRemoveService$reqAdRemoveEntrance$1(this, r6)).a(new AdRemoveService$reqAdRemoveEntrance$2(r6));
    }

    @Override // com.yy.hiyo.wallet.base.g
    public void UD(@NotNull com.yy.base.callback.a<Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        GetEntranceRes r0 = this.a;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        r2.onResponse(r0.show);
        return;
    L6:
        QI(r2);
    }
}
