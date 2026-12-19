package com.yy.hiyo.app.web;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.BackupHostConfig;
import com.yy.appbase.unifyconfig.config.WebViewLayerConfig;
import com.yy.appbase.unifyconfig.config.f3;
import com.yy.appbase.unifyconfig.config.p6;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.v5;
import com.yy.appbase.unifyconfig.config.y0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.v1;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.module.webbussiness.ui.t0;
import com.yy.webservice.StatParams;
import com.yy.webservice.WebConfigure;
import com.yy.webservice.WebController;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessCallBack;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.client.IWebServiceCallBack;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.NotifyJs;
import com.yy.webservice.event.parqam.BaseJsParam;
import com.yy.webservice.preload.ILoadInterceptor;
import com.yy.webservice.preload.ILoadInterceptorCallBack;
import com.yy.webservice.webpanel.IWebPanelCallback;
import com.yy.webservice.webpanel.IWebPanelManager;
import com.yy.webservice.webpanel.WebPanelManager;
import com.yy.webservice.webwindow.webview.IWebIntentFilter;
import com.yy.webservice.webwindow.webview.IWebViewPermissionCallback;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import com.yy.webservice.webwindow.webview.WebViewController;
import com.yy.webservice.webwindow.webview.base.WebViewSettings;
import com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy;
import com.yy.yylite.commonbase.crash.CrashSdk;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;

/* JADX INFO: loaded from: classes5.dex */
public class j extends com.yy.framework.core.k implements ILoadInterceptor {
    private WebController a;
    private com.yy.hiyo.app.web.request.b b;
    private final ArrayList<WeakReference<IWebBusinessCallBack>> c;
    private final List<IWebBusinessHandler> d;
    private final List<JsEvent> f;
    private boolean g;
    private boolean h;
    private volatile boolean i;
    private boolean j;
    private com.yy.hiyo.module.webbussiness.nativeapp.a k;
    private int l;
    private final Runnable m;

    class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ j b;

        a(j r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebViewXReuseProxy.releaseCachedWebs(this.a);
            if (j.yO(this.b) == null) goto L6;
            j.yO(this.b).releaseCachedWebs(this.a);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ WebEnvSettings a;
        final /* synthetic */ j b;

        b(j r1, WebEnvSettings r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.AO(this.b, this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ WebEnvSettings a;
        final /* synthetic */ j b;

        c(j r1, WebEnvSettings r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (j.OO(this.b) == true) goto L5;
            j.BO(this.b, 0);
        L5:
            j.CO(this.b);
            j.DO(this.b);
            WebEnvSettings r0 = this.a;
            if (r0 == null) goto L8;
            String r1 = r0.url;
        L10:
            if (r1.startsWith("https://payouts.payoneer.com/") == false) goto L12;
        L13:
            this.a.disablePullRefresh = true;
        L14:
            WebEnvSettings r2 = this.a;
            r2.forceEnableSwLayer = j.EO(this.b, com.yy.base.g.b);
            j.FO(this.b).loadUrl(this.a);
            return;
        L12:
            if (r1.startsWith("http://payouts.payoneer.com/") == false) goto L14;
        L8:
            r1 = "";
            goto L10
        }
    }

    class d implements ILoadInterceptorCallBack {
        final /* synthetic */ Runnable a;
        final /* synthetic */ j b;

        d(j r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.webservice.preload.ILoadInterceptorCallBack
        public void cancel() {
            com.yy.base.logger.m.l("WebManager", "load url canceled by Interceptor!", new Object[0]);
        }

        @Override // com.yy.webservice.preload.ILoadInterceptorCallBack
        public void continueLoad() {
            if (u.O() == false) goto L5;
            this.a.run();
            return;
        L5:
            u.W(this.a);
        }

        @Override // com.yy.webservice.preload.ILoadInterceptorCallBack
        public int from() {
            return 1;
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ NotifyJs b;
        final /* synthetic */ String c;
        final /* synthetic */ j d;

        e(j r1, String r2, NotifyJs r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.GO(this.d, this.a, this.b.notifyName(), this.c);
        }
    }

    class f implements IWebBusinessCallBack {
        final /* synthetic */ j a;

        f(j r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.client.IWebBusinessCallBack
        public void onWebBusinessCreated(IWebBusinessHandler r2) {
            j.JO(this.a, r2);
            com.yy.hiyo.app.web.c.d(r2);
        }

        @Override // com.yy.webservice.client.IWebBusinessCallBack
        public void onWebBusinessDestroyed(IWebBusinessHandler r2) {
            j.LO(this.a, r2);
            com.yy.hiyo.app.web.c.e(r2);
        }
    }

    class g extends WebBusinessHandlerCallback {
        final /* synthetic */ IWebBusinessHandler a;
        final /* synthetic */ j b;

        g(j r1, IWebBusinessHandler r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onPageFinished(WebView r2, String r3) {
            super.onPageFinished(r2, r3);
            this.a.loadNotifyJs(com.yy.appbase.web.h.n.notifyName(), "onFinishLoad");
        }
    }

    class h implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ IWebViewPermissionCallback a;
        final /* synthetic */ j b;

        h(j r1, IWebViewPermissionCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        @RequiresApi
        public void a(@NonNull String[] r3) {
            j.IO(this.b, r3, this.a);
        }

        @Override // com.yy.appbase.permission.helper.a
        @RequiresApi
        public void b(@NonNull String[] r3) {
            j.HO(this.b, r3, this.a);
        }
    }

    class i implements ILoadInterceptorCallBack {
        final /* synthetic */ String a;
        final /* synthetic */ WebEnvSettings b;
        final /* synthetic */ ILoadInterceptorCallBack c;
        final /* synthetic */ j d;

        i(j r1, String r2, WebEnvSettings r3, ILoadInterceptorCallBack r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.webservice.preload.ILoadInterceptorCallBack
        public void cancel() {
            this.c.cancel();
        }

        @Override // com.yy.webservice.preload.ILoadInterceptorCallBack
        public void continueLoad() {
            ArrayList r0 = j.KO(this.d);
            monitor-enter(r0);
            Iterator r1 = j.KO(this.d).iterator();     // Catch: Throwable -> L15
        L6:
            if (r1.hasNext() == false) goto L12;
            IWebBusinessCallBack r2 = (IWebBusinessCallBack) ((WeakReference) r1.next()).get();     // Catch: Throwable -> L15
            if (r2 == null) goto L6;
            if ((r2 instanceof com.yy.hiyo.app.web.b) == false) goto L6;
            ((com.yy.hiyo.app.web.b) r2).rx(this.a, this.b);     // Catch: Throwable -> L15
            goto L6
        L12:
            monitor-exit(r0);     // Catch: Throwable -> L15
            this.c.continueLoad();
            return;
        L15:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.webservice.preload.ILoadInterceptorCallBack
        public int from() {
            return this.c.from();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.app.web.j$j, reason: collision with other inner class name */
    class RunnableC1049j implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ WebEnvSettings b;
        final /* synthetic */ ILoadInterceptorCallBack c;
        final /* synthetic */ j d;

        /* JADX INFO: renamed from: com.yy.hiyo.app.web.j$j$a */
        class a implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ RunnableC1049j b;

            a(RunnableC1049j r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == true) goto L6;
                this.b.c.continueLoad();
                return;
            }
        }

        RunnableC1049j(j r1, String r2, WebEnvSettings r3, ILoadInterceptorCallBack r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = j.KO(this.d);
            monitor-enter(r0);
            Iterator r1 = j.KO(this.d).iterator();     // Catch: Throwable -> L16
            boolean r2 = false;
        L6:
            if (r1.hasNext() == false) goto L13;
            IWebBusinessCallBack r3 = (IWebBusinessCallBack) ((WeakReference) r1.next()).get();     // Catch: Throwable -> L16
            if (r3 == null) goto L6;
            if ((r3 instanceof com.yy.hiyo.app.web.b) == false) goto L6;
            r2 = ((com.yy.hiyo.app.web.b) r3).onLoadInterceptor(this.a, this.b, this.c);     // Catch: Throwable -> L16
            if (r2 == false) goto L6;
        L13:
            monitor-exit(r0);     // Catch: Throwable -> L16
            u.W(new a(this, r2));
            return;
        L16:
            th = move-exception;
            throw th;
        }
    }

    class k implements WebViewController.IWebInterceptor {
        final /* synthetic */ j a;

        k(j r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.IWebInterceptor
        public boolean isOurHost(String r1) {
            return t1.h(r1);
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.IWebInterceptor
        public boolean isOurUrl(String r1) {
            return t1.i(r1);
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.IWebInterceptor
        public String replaceUrl(String r3) {
            String r0 = com.yy.hiyo.url.a.g(r3);
            Pair<String, String> r1 = v5.b.a(r0);
            if (r1 != null) goto L5;
        L7:
            String r4 = t1.p(r3);
        L9:
            if (BackupHostConfig.k == true) goto L11;
            return r4;
        L11:
            return t1.l(r4);
        L5:
            if (p1.G(r1.getSecond()) == false) goto L7;
            r4 = r3.replace(r1.getFirst(), r1.getSecond());
            goto L9
        }
    }

    class l implements WebViewXReuseProxy.WebViewReuseCallBack {
        final /* synthetic */ j a;

        l(j r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy.WebViewReuseCallBack
        public boolean canCacheNow() {
            return !((com.yy.hiyo.game.service.f) this.a.getServiceManager().U(com.yy.hiyo.game.service.f.class)).isPlaying();
        }

        @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy.WebViewReuseCallBack
        public boolean isSwitchOn() {
            return true;
        }

        @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy.WebViewReuseCallBack
        public void onWebReused() {
            com.yy.appbase.util.i.a("WebReuse");
        }
    }

    class m implements Runnable {
        final /* synthetic */ j a;

        class a implements Runnable {
            final /* synthetic */ m a;

            a(m r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (WebViewXReuseProxy.preCreateWebView(j.wO(this.a.a)) == false) goto L6;
                com.yy.appbase.util.i.a("WebPreCreate");
                return;
            }
        }

        m(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.U(new a(this));
        }
    }

    class n implements IWebServiceCallBack {
        final /* synthetic */ j a;

        n(j r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.client.IWebServiceCallBack
        public String appInfo() {
            if (j.xO(this.a) != null) goto L6;
            j.zO(this.a, new com.yy.hiyo.module.webbussiness.nativeapp.a());
        L6:
            return j.xO(this.a).a();
        }

        @Override // com.yy.webservice.client.IWebServiceCallBack
        @Nullable
        public IWebIntentFilter getIntentFilter(String r2) {
            return IntentFilterManager.a.b(r2);
        }

        @Override // com.yy.webservice.client.IWebServiceCallBack
        public String myselfUserInfo() {
            UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
            return com.yy.appbase.data.f.e().f("uid", Long.valueOf(r0.uid)).f("nickname", r0.nick).a();
        }

        @Override // com.yy.webservice.client.IWebServiceCallBack
        public boolean nativeGetGameIsInstall(String r4) {
            if (this.a.getServiceManager().U(IGameService.class) != null) goto L5;
            return false;
        L5:
            if (this.a.getServiceManager().U(com.yy.hiyo.game.service.i.class) == null) goto L10;
            GameInfo r5 = ((com.yy.hiyo.game.service.i) this.a.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r4);
            return ((IGameService) this.a.getServiceManager().U(IGameService.class)).ry(r5);
        L10:
            return false;
        }

        @Override // com.yy.webservice.client.IWebServiceCallBack
        public void onPermissionRequested(String r2, IWebViewPermissionCallback r3) {
            this.a.fP(r2, r3);
        }

        @Override // com.yy.webservice.client.IWebServiceCallBack
        public void onWebBusinessCreated(IWebBusinessHandler r3) {
            if (r3 == null) goto L4;
            r3.loadNotifyJs(com.yy.appbase.web.h.n.notifyName(), "onCreate");
        L4:
            j.JO(this.a, r3);
            com.yy.hiyo.app.web.c.d(r3);
        }

        @Override // com.yy.webservice.client.IWebServiceCallBack
        public void onWebBusinessDestroyed(IWebBusinessHandler r3) {
            if (r3 == null) goto L4;
            r3.loadNotifyJs(com.yy.appbase.web.h.n.notifyName(), "onDestroy");
        L4:
            j.LO(this.a, r3);
            com.yy.hiyo.app.web.c.e(r3);
        }

        @Override // com.yy.webservice.client.IWebServiceCallBack
        public void onWebHidden(IWebBusinessHandler r3) {
            if (r3 == null) goto L5;
            r3.loadNotifyJs(com.yy.appbase.web.h.n.notifyName(), "onPause");
            return;
        }

        @Override // com.yy.webservice.client.IWebServiceCallBack
        public void onWebShown(IWebBusinessHandler r4, boolean r5) {
            if (r4 == null) goto L7;
            NotifyJs r0 = com.yy.appbase.web.h.n;
            r4.loadNotifyJs(r0.notifyName(), "onResume");
            if (r5 == false) goto L8;
            r4.loadNotifyJs(r0.notifyName(), "webWindowFromCache");
            return;
        L8:
            return;
        }

        @Override // com.yy.webservice.client.IWebServiceCallBack
        public String userToken() {
            AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
            if (r0 != null) goto L7;
            return "";
        L7:
            return r0.token;
        }
    }

    class o implements Runnable {
        final /* synthetic */ j a;

        o(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebViewXReuseProxy.preCreateWebView(j.MO(this.a));
        }
    }

    class p implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ j b;

        p(j r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == false) goto L5;
            BaseJsParam.DataBuilder r0 = BaseJsParam.builder();
            Boolean r2 = Boolean.TRUE;
        L6:
            BaseJsParam r1 = r0.put("isAppear", r2).build();
            j.NO(this.b, "", com.yy.appbase.web.h.a, r1.toJson());
            return;
        L5:
            r0 = BaseJsParam.builder();
            r2 = Boolean.FALSE;
            goto L6
        }
    }

    class q implements ValueCallback<Boolean> {
        final /* synthetic */ String a;
        final /* synthetic */ j b;

        q(j r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Boolean r5) {
            if (r5.booleanValue() == true) goto L6;
            com.yy.base.logger.m.d("Web_WebServiceWrapperController", "setCookieValue onReceiveValue: %b, length: %d", new Object[]{r5, Integer.valueOf(this.a.length())});
        L6:
            if (r5.booleanValue() == false) goto L8;
            return;
        L8:
            if (this.a.length() <= 50) goto L12;
            j.PO(this.b, false);
            j.QO(this.b);
            j.RO(this.b, com.yy.appbase.account.b.n(), 3, this.a);
            return;
        }

        @Override // android.webkit.ValueCallback
        public /* bridge */ /* synthetic */ void onReceiveValue(Boolean r1) {
            a(r1);
        }
    }

    class r implements Runnable {
        final /* synthetic */ j a;

        r(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.SO(this.a);
        }
    }

    class s implements Runnable {
        final /* synthetic */ j a;

        s(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
            if ((r0 instanceof q2) == true) goto L5;
            return;
        L5:
            if (((q2) r0).a().o1 == false) goto L13;
            PackageInfo r1 = v1.a.a(com.yy.base.g.b);
            if (r1 != null) goto L9;
            return;
        L9:
            if (TextUtils.isEmpty(r1.versionName) == true) goto L15;
            CrashSdk r2 = CrashSdk.INSTANCE;
            r2.addExtend("WebViewPackage", r1.packageName);
            r2.addExtend("WebViewVersion", r1.versionName);
            return;
        L15:
            return;
        }
    }

    public j(com.yy.framework.core.m r2) {
        super(r2);
        this.c = new ArrayList(5);
        this.d = new CopyOnWriteArrayList();
        this.f = new CopyOnWriteArrayList();
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = false;
        this.l = 0;
        this.m = new com.yy.hiyo.app.web.g(this);
        z.i().p(com.yy.framework.core.e.o, this);
        z.i().p(a0.t0, this);
        boolean r3 = com.yy.base.g.a;
        WebViewController.setInterceptor(new k(this));
        if (com.yy.base.utils.g.e() == true) goto L5;
    L6:
        u.q(new com.yy.hiyo.app.web.h(this));
        return;
    L5:
        if (d1.g(com.yy.appbase.d.k, true) == true) goto L6;
    }

    static /* synthetic */ void AO(j r0, WebEnvSettings r1) {
        r0.iP(r1);
    }

    private void Ai(@NonNull JsEvent r3) {
        YO();
        if (this.f.contains(r3) == false) goto L5;
        return;
    L5:
        this.f.add(r3);
        if (com.yy.base.utils.r.f(this.d) == false) goto L8;
        return;
    L8:
        Iterator<IWebBusinessHandler> r0 = this.d.iterator();
    L10:
        if (r0.hasNext() == false) goto L12;
        r0.next().addJsEvent(r3);
        goto L10
    }

    static /* synthetic */ int BO(j r0, int r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ void CO(j r0) {
        r0.YO();
    }

    static /* synthetic */ void DO(j r0) {
        r0.uP();
    }

    static /* synthetic */ boolean EO(j r0, Context r1) {
        return r0.tP(r1);
    }

    static /* synthetic */ WebController FO(j r0) {
        return r0.aP();
    }

    static /* synthetic */ void GO(j r0, String r1, String r2, String r3) {
        r0.jP(r1, r2, r3);
    }

    static /* synthetic */ void HO(j r0, String[] r1, IWebViewPermissionCallback r2) {
        r0.mP(r1, r2);
    }

    static /* synthetic */ void IO(j r0, String[] r1, IWebViewPermissionCallback r2) {
        r0.lP(r1, r2);
    }

    private void Ih(String r2, NotifyJs r3, String r4) {
        if (com.yy.base.utils.r.f(this.d) == false) goto L5;
        return;
    L5:
        YO();
        if (u.O() == false) goto L8;
        u.q(new e(this, r2, r3, r4));
        return;
    L8:
        jP(r2, r3.notifyName(), r4);
    }

    static /* synthetic */ void JO(j r0, IWebBusinessHandler r1) {
        r0.dP(r1);
    }

    static /* synthetic */ ArrayList KO(j r0) {
        return r0.c;
    }

    static /* synthetic */ void LO(j r0, IWebBusinessHandler r1) {
        r0.eP(r1);
    }

    static /* synthetic */ Context MO(j r0) {
        return r0.mContext;
    }

    static /* synthetic */ void NO(j r0, String r1, NotifyJs r2, String r3) {
        r0.Ih(r1, r2, r3);
    }

    static /* synthetic */ boolean OO(j r0) {
        return r0.h;
    }

    static /* synthetic */ boolean PO(j r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ void QO(j r0) {
        r0.rP();
    }

    static /* synthetic */ void RO(j r0, long r1, int r3, String r4) {
        r0.qP(r1, r3, r4);
    }

    static /* synthetic */ void SO(j r0) {
        r0.gP();
    }

    private void TO(JsEvent[] r4) {
        YO();
        if (com.yy.base.utils.r.j(r4) == false) goto L5;
        return;
    L5:
        int r0 = r4.length;
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L8;
        Ai(r4[r1]);
        r1 = r1 + 1;
        goto L6
    }

    private static String UO() {
        EnvSettingType r0 = com.yy.appbase.envsetting.a.j().h();
        if (r0 != EnvSettingType.Dev) goto L5;
    L8:
        String r1 = "Preview";
    L9:
        StringBuilder r2 = new StringBuilder();
        r2.append(" Environment/");
        r2.append(r1);
        r2.append(" NetType/");
        r2.append(com.yy.base.utils.network.g.F(com.yy.base.g.b));
        r2.append(" UserMode/");
        if (com.yy.appbase.account.b.r() == false) goto L12;
        String r3 = "Guest";
    L13:
        r2.append(r3);
        return r2.toString();
    L12:
        r3 = "Registered";
        goto L13
    L5:
        if (r0 == EnvSettingType.Test) goto L8;
        r1 = "Online";
        goto L9
    }

    private void VO(CookieManager r9) {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        com.yy.base.logger.m.l("Web_WebServiceWrapperController", "not login", new Object[0]);
        return;
    L6:
        String r10 = r9.getCookie(t1.k(".ihago.net"));
        if (TextUtils.isEmpty(r10) == false) goto L10;
        qP(com.yy.appbase.account.b.n(), 1, "");
        this.h = false;
        rP();
        return;
    L10:
        String[] r0 = r10.split(";");
        int r4 = r0.length;
        int r5 = 0;
    L11:
        if (r5 >= r4) goto L18;
        String r6 = r0[r5];
        if (r6.contains("uaasCookie=") == false) goto L17;
        if (r6.length() <= 50) goto L17;
        boolean r1 = true;
    L19:
        if (r1 == true) goto L26;
        com.yy.base.logger.m.d("Web_WebServiceWrapperController", "checkCookie %s", new Object[]{r10});
        this.h = false;
        rP();
        qP(com.yy.appbase.account.b.n(), 2, r10);
        return;
    L26:
        return;
    L17:
        r5 = r5 + 1;
        goto L11
    L18:
        r1 = false;
        goto L19
    }

    private com.yy.appbase.service.web.a WO(com.yy.appbase.service.web.b r9, WebView r10, @Nullable WebViewSettings r11) {
        z.i().l(y.a(com.yy.appbase.notify.a.w0));
        YO();
        uP();
        com.yy.hiyo.app.web.e r0 = new com.yy.hiyo.app.web.e(r9, r10, bP(), r11, new f(this));
        r0.J(this);
        return r0;
    }

    private IWebServiceCallBack XO() {
        return new n(this);
    }

    private void YO() {
        if (this.i == false) goto L5;
        return;
    L5:
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L7:
        if (this.i == false) goto L9;
    L17:
        monitor-exit(this);     // Catch: Throwable -> L19
        return;
    L9:
        if (this.j == true) goto L17;
        this.j = true;     // Catch: Throwable -> L19
        TO(new com.yy.hiyo.module.webbussiness.base.f(getEnvironment()).tO());     // Catch: Throwable -> L19
        TO(new t0(getEnvironment()).tO());     // Catch: Throwable -> L19
        TO(new com.yy.hiyo.module.webbussiness.yy.g(getEnvironment()).tO());     // Catch: Throwable -> L19
        if (com.yy.appbase.account.b.n() <= 0) goto L14;
        TO(((com.yy.hiyo.matchlistbase.b) ServiceManagerProxy.getService(com.yy.hiyo.matchlistbase.b.class)).F(getEnvironment()));     // Catch: Throwable -> L19
        TO(((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).yc(getEnvironment()));     // Catch: Throwable -> L19
        TO(((com.yy.hiyo.bbs.base.service.j) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.j.class)).WB(getEnvironment()));     // Catch: Throwable -> L19
        TO(((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).F(getEnvironment()));     // Catch: Throwable -> L19
        TO(((com.yy.hiyo.home.base.d) ServiceManagerProxy.getService(com.yy.hiyo.home.base.d.class)).qC(getEnvironment()));     // Catch: Throwable -> L19
        TO(((m1) ServiceManagerProxy.getService(m1.class)).F(getEnvironment()));     // Catch: Throwable -> L19
    L14:
        this.i = true;     // Catch: Throwable -> L19
        this.j = false;     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L19
    }

    private WebConfigure ZO() {
        WebConfigure r0 = new WebConfigure();
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.WEB_INTENT_FILTER);
        if ((r1 instanceof p6) == false) goto L5;
        r0.setIgnoreOverrideBlack(((p6) r1).b());
    L5:
        return r0;
    }

    private void Ze(IWebBusinessCallBack r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        ArrayList<WeakReference<IWebBusinessCallBack>> r0 = this.c;
        monitor-enter(r0);
        Iterator<WeakReference<IWebBusinessCallBack>> r1 = this.c.iterator();     // Catch: Throwable -> L16
    L8:
        if (r1.hasNext() == false) goto L13;
        if (r1.next().get() != r4) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L13:
        this.c.add(new WeakReference(r4));     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    private WebController aP() {
        if (this.a != null) goto L6;
        this.a = new WebController(getEnvironment(), bP(), ZO(), XO());
    L6:
        return this.a;
    }

    private static String bP() {
        return " Platform/Android" + Build.VERSION.RELEASE + " APP/yym-olaparty-and" + VersionUtils.g() + " Channel/(" + com.yy.base.utils.a.d(com.yy.base.g.b) + ") Model/" + Build.MODEL + " Browser/Default Language/" + CommonHttpHeader.getLang() + " " + UO();
    }

    private void cP() {
        if (com.yy.base.env.l.I() == false) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r0 == true) goto L10;
        return;
    L10:
        if (d1.g("webviewreusev2", true) == true) goto L12;
        return;
    L12:
        if (com.yy.appbase.abtest.newab.a.f.equals(com.yy.appbase.abtest.newab.d.p.getTest()) == false) goto L17;
        u.W(new com.yy.hiyo.app.web.i(this));
        return;
    L17:
        return;
    L5:
        if (f3.b.c() == true) goto L7;
        r0 = true;
        goto L8
    }

    private void dP(IWebBusinessHandler r4) {
        ((IGameService) getServiceManager().U(IGameService.class)).on("webView");
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.d.contains(r4) == true) goto L33;
        this.d.add(r4);
        r4.addWebViewListener(new g(this, r4));
        ArrayList<WeakReference<IWebBusinessCallBack>> r0 = this.c;
        monitor-enter(r0);
        Iterator<WeakReference<IWebBusinessCallBack>> r1 = this.c.iterator();     // Catch: Throwable -> L21
    L11:
        if (r1.hasNext() == false) goto L15;
        IWebBusinessCallBack r2 = r1.next().get();     // Catch: Throwable -> L21
        if (r2 == null) goto L11;
        r2.onWebBusinessCreated(r4);     // Catch: Throwable -> L21
        goto L11
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L21
        Iterator<JsEvent> r3 = this.f.iterator();
    L18:
        if (r3.hasNext() == false) goto L20;
        r4.addJsEvent(r3.next());
        goto L18
    L20:
        return;
    L21:
        th = move-exception;
        throw th;
    }

    private void eP(IWebBusinessHandler r4) {
        ((IGameService) getServiceManager().U(IGameService.class)).Ou("webView");
        if (r4 != null) goto L5;
        return;
    L5:
        this.d.remove(r4);
        Iterator<JsEvent> r0 = this.f.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        r4.removeJsEvent(r0.next());
        goto L7
    L9:
        ArrayList<WeakReference<IWebBusinessCallBack>> r1 = this.c;
        monitor-enter(r1);
        Iterator<WeakReference<IWebBusinessCallBack>> r2 = this.c.iterator();     // Catch: Throwable -> L19
    L13:
        if (r2.hasNext() == false) goto L17;
        IWebBusinessCallBack r3 = r2.next().get();     // Catch: Throwable -> L19
        if (r3 == null) goto L13;
        r3.onWebBusinessDestroyed(r4);     // Catch: Throwable -> L19
        goto L13
    L17:
        monitor-exit(r1);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        throw th;
    }

    private void gP() {
        if (this.b != null) goto L5;
        this.b = new com.yy.hiyo.app.web.request.b(getEnvironment());
    L5:
        sendMessageSync(com.yy.hiyo.main.msg.a.O);
        sendMessageSync(com.yy.hiyo.main.msg.a.P);
    }

    private /* synthetic */ void hP() {
        if (this.l >= 3) goto L6;
        uP();
        return;
    }

    private void iP(WebEnvSettings r4) {
        gP();
        if (r4 == null) goto L5;
        StatParams r0 = r4.statParams;
        r0.startLoadPageTime = System.currentTimeMillis();
    L5:
        c r1 = new c(this, r4);
        onLoadInterceptor(r4.url, r4, new d(this, r1));
    }

    private void jP(String r6, String r7, String r8) {
        if (r8 != null) goto L4;
        r8 = "";
    L4:
        boolean r0 = TextUtils.isEmpty(r6);
        Iterator<IWebBusinessHandler> r1 = this.d.iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        IWebBusinessHandler r2 = r1.next();
        String r3 = r2.getWeId();
        if (r0 == true) goto L15;
        if (TextUtils.isEmpty(r3) == true) goto L15;
        if (p1.k(r6, r3) == true) goto L15;
        com.yy.base.logger.m.d("Web_WebServiceWrapperController", "can not found equal webId toWebId： %s, notifyName: %s", new Object[]{r6, r7});
    L15:
        r2.loadNotifyJs(r7, r8);
        goto L6
    }

    private void kP(boolean r2) {
        if (this.a == null) goto L6;
        u.q(new p(this, r2));
        return;
    }

    @RequiresApi
    private void lP(String[] r2, IWebViewPermissionCallback r3) {
        Arrays.sort(r2);
        String[] r0 = com.yy.appbase.permission.e.g;
        Arrays.sort(r0);
        if (Arrays.equals(r2, r0) == false) goto L6;
        r3.onDeny("android.webkit.resource.VIDEO_CAPTURE");
        return;
    }

    private void loadPureJs(String r3) {
        YO();
        if (com.yy.base.utils.r.f(this.d) == false) goto L5;
        return;
    L5:
        Iterator<IWebBusinessHandler> r0 = this.d.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        r0.next().loadPureJs(r3);
        goto L7
    }

    private void loadUrl(WebEnvSettings r3) {
        z.i().l(y.a(com.yy.appbase.notify.a.w0));
        if (u.O() == false) goto L5;
        iP(r3);
        return;
    L5:
        u.W(new b(this, r3));
    }

    @RequiresApi
    private void mP(String[] r2, IWebViewPermissionCallback r3) {
        Arrays.sort(r2);
        String[] r0 = com.yy.appbase.permission.e.g;
        Arrays.sort(r0);
        if (Arrays.equals(r2, r0) == false) goto L6;
        r3.onGrant("android.webkit.resource.VIDEO_CAPTURE");
        return;
    }

    private void nP() {
        com.yy.base.logger.m.l("Web_WebServiceWrapperController", "enable webview reuse!", new Object[0]);
        WebViewXReuseProxy.setCallBack(new l(this));
        if (d1.g("webviewprecreate", false) == false) goto L6;
        u.X(new m(this), 10000);
        return;
    }

    private IWebPanelManager ny(ViewGroup r9, @Nullable IWebPanelCallback r10) {
        z.i().l(y.a(com.yy.appbase.notify.a.w0));
        YO();
        uP();
        WebPanelManager r0 = new WebPanelManager(r9, bP(), ZO(), XO(), r10);
        r0.setLoadInterceptor(this);
        return r0;
    }

    private void oP(int r2) {
        if (u.O() == false) goto L7;
        WebViewXReuseProxy.releaseCachedWebs(r2);
        WebController r0 = this.a;
        if (r0 == null) goto L11;
    L9:
        r0.releaseCachedWebs(r2);
        return;
    L11:
        return;
    L7:
        u.W(new a(this, r2));
        r0 = this.a;
        if (r0 != null) goto L9;
    }

    private void pP(@NonNull JsEvent r3) {
        if (this.f.contains(r3) == true) goto L5;
        return;
    L5:
        this.f.remove(r3);
        if (com.yy.base.utils.r.f(this.d) == false) goto L8;
        return;
    L8:
        Iterator<IWebBusinessHandler> r0 = this.d.iterator();
    L10:
        if (r0.hasNext() == false) goto L12;
        r0.next().removeJsEvent(r3);
        goto L10
    }

    private void qP(long r4, int r6, String r7) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "webview_not_token");
        r0.h("sfield", "" + r4);
        r0.h("sfieldtwo", String.valueOf(SystemClock.uptimeMillis() - com.yy.base.g.g));
        String r5 = "1";
        if (com.yy.base.g.o == false) goto L5;
        String r8 = "1";
    L6:
        r0.h("ifield", r8);
        if (com.yy.base.env.l.K() == true) goto L10;
        r5 = "0";
    L10:
        r0.h("ifieldtwo", r5);
        r0.f("ifieldthree", this.l);
        r0.f("ifieldfour", r6);
        r0.h("sfieldthree", r7);
        com.yy.yylite.commonbase.hiido.i.M(r0);
        return;
    L5:
        r8 = "0";
        goto L6
    }

    private void rP() {
        int r0 = this.l;
        if (r0 >= 5) goto L6;
        int r1 = r0 + 1;
        this.l = r1;
        u.X(this.m, r1 * 1000);
        return;
    }

    private void sP(CookieManager r6, String r7, String... r8) {
        if (r6 != null) goto L4;
        return;
    L4:
        int r0 = r8.length;
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L12;
        String r2 = r8[r1];
        if (Build.VERSION.SDK_INT < 31) goto L11;
        if (y0.l() == true) goto L11;
        r2 = r2 + "; SameSite=Lax";
    L11:
        r6.setCookie(r7, r2, new q(this, r2));
        r1 = r1 + 1;
        goto L5
    }

    private void sw(String r2, String r3) {
        YO();
        uP();
        if (p1.E(r2) == false) goto L5;
        return;
    L5:
        WebEnvSettings r0 = WebEnvSettings.obtain();
        r0.url = r2;
        r0.title = r3;
        if (r2.startsWith("https://payouts.payoneer.com/") == false) goto L8;
    L9:
        r0.disablePullRefresh = true;
    L10:
        loadUrl(r0);
        return;
    L8:
        if (r2.startsWith("http://payouts.payoneer.com/") == false) goto L10;
        goto L9
    }

    public static /* synthetic */ void tO(j r0) {
        r0.cP();
    }

    private boolean tP(Context r5) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.WEBVIEW_LAYER_CONFIG);
        if ((r0 instanceof WebViewLayerConfig) == false) goto L25;
        WebViewLayerConfig.WebViewLayerConfigData r1 = ((WebViewLayerConfig) r0).a();
        if (r1 != null) goto L7;
        return false;
    L7:
        if (r1.getConfigs() != null) goto L9;
        return false;
    L9:
        if (r1.getConfigs().isEmpty() == true) goto L37;
        int r2 = Build.VERSION.SDK_INT;
        PackageInfo r6 = v1.a.a(r5);
        if (r6 != null) goto L13;
        return false;
    L13:
        if (TextUtils.isEmpty(r6.versionName) == true) goto L39;
        String r7 = r6.versionName;
        Iterator<WebViewLayerConfig.b> r3 = r1.getConfigs().iterator();
    L16:
        if (r3.hasNext() == false) goto L40;
        WebViewLayerConfig.b r4 = r3.next();
        if (r4.b() != r2) goto L16;
        if (r4.a() != 0) goto L16;
        if (r7.equals(r4.c()) == false) goto L16;
        return true;
    L40:
        return false;
    L39:
        return false;
    L37:
        return false;
    L25:
        return false;
    }

    private UserInfoKS u3(long r2) {
        return ((g0) ServiceManagerProxy.getService(g0.class)).u3(r2);
    }

    public static /* synthetic */ void uO(j r0) {
        r0.nP();
    }

    private void uP() {
        if (this.g == true) goto L5;
    L37:
        CookieSyncManager.createInstance(com.yy.base.g.b);     // Catch: Exception -> L34
        CookieManager r1 = CookieManager.getInstance();     // Catch: Exception -> L34
        r1.setAcceptCookie(true);     // Catch: Exception -> L34
        r1.removeSessionCookies(null);     // Catch: Exception -> L34
        String r3 = "uaasCookie=";
        String r4 = "hagouid=";
        String r5 = "username=";
        AccountInfo r6 = com.yy.hiyo.login.account.m.q().n();     // Catch: Exception -> L34
        if (r6 == null) goto L22;
        long r10 = r6.uuid;     // Catch: Exception -> L34
        String r7 = r6.token;     // Catch: Exception -> L34
        if (r10 > 0) goto L12;
    L17:
        this.h = true;     // Catch: Exception -> L34
        u.Z(this.m);     // Catch: Exception -> L34
    L18:
        r3 = "uaasCookie=" + r7;     // Catch: Exception -> L34
        if (y0.j() == true) goto L21;
        r3 = r3 + "; HttpOnly";     // Catch: Exception -> L34
    L21:
        r4 = "hagouid=" + String.valueOf(r10);     // Catch: Exception -> L34
        com.yy.base.logger.m.o();     // Catch: Exception -> L34
    L24:
        if (com.yy.appbase.account.b.n() <= 0) goto L28;
        UserInfoKS r8 = u3(com.yy.appbase.account.b.n());     // Catch: Exception -> L34
        if (r8 == null) goto L28;
        r5 = "username=" + URLEncoder.encode(r8.nick, "UTF-8");     // Catch: Exception -> L34
    L28:
        Iterator<String> r9 = t1.e().iterator();     // Catch: Exception -> L34
    L30:
        if (r9.hasNext() == false) goto L32;
        sP(r1, r9.next(), new String[]{r3, r4, r5});     // Catch: Exception -> L34
        goto L30
    L32:
        r1.flush();     // Catch: Exception -> L34
        VO(r1);     // Catch: Exception -> L34
        this.g = true;     // Catch: Exception -> L34
        return;
    L12:
        if (TextUtils.isEmpty(r7) == false) goto L17;
        IllegalArgumentException r12 = new IllegalArgumentException("syncSetCookie token is empty " + r10);     // Catch: Exception -> L34
        if (com.yy.base.g.f == true) goto L16;
        com.yy.base.logger.m.e("Web_WebServiceWrapperController", r12);     // Catch: Exception -> L34
        qP(r10, 0, "");     // Catch: Exception -> L34
        rP();     // Catch: Exception -> L34
        goto L18
    L16:
        throw r12;     // Catch: Exception -> L34
    L22:
        rP();     // Catch: Exception -> L34
    L34:
        e = move-exception;
        com.yy.base.logger.m.e("Web_WebServiceWrapperController", e);
        return;
    L5:
        if (this.h == false) goto L37;
    }

    public static /* synthetic */ void vO(j r0) {
        r0.hP();
    }

    private void vP(IWebBusinessCallBack r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        ArrayList<WeakReference<IWebBusinessCallBack>> r0 = this.c;
        monitor-enter(r0);
        Iterator<WeakReference<IWebBusinessCallBack>> r1 = this.c.iterator();     // Catch: Throwable -> L14
    L8:
        if (r1.hasNext() == false) goto L12;
        WeakReference<IWebBusinessCallBack> r2 = r1.next();     // Catch: Throwable -> L14
        if (r2.get() != r5) goto L8;
        this.c.remove(r2);     // Catch: Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ Context wO(j r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.hiyo.module.webbussiness.nativeapp.a xO(j r0) {
        return r0.k;
    }

    static /* synthetic */ WebController yO(j r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.module.webbussiness.nativeapp.a zO(j r0, com.yy.hiyo.module.webbussiness.nativeapp.a r1) {
        r0.k = r1;
        return r1;
    }

    public void fP(String r2, IWebViewPermissionCallback r3) {
        if (r2.equals("android.webkit.resource.VIDEO_CAPTURE") == false) goto L6;
        com.yy.appbase.permission.helper.e.D(getActivity(), new h(this, r3));
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r8) {
        int r0 = com.yy.hiyo.main.msg.a.E;
        int r1 = r8.what;
        IWebPanelCallback r5 = null;
        WebViewSettings r6 = null;
        r6 = null;
        if (r0 != r1) goto L14;
        Object r9 = r8.obj;
        if ((r9 instanceof String[]) == false) goto L10;
        if (((String[]) r9).length != 2) goto L10;
        String[] r10 = (String[]) r9;
        sw(r10[0], r10[1]);
    L12:
        return null;
    L10:
        if ((r9 instanceof WebEnvSettings) == false) goto L12;
        loadUrl((WebEnvSettings) r9);
        goto L12
    L14:
        if (com.yy.hiyo.main.msg.a.K != r1) goto L20;
        Object r11 = r8.obj;
        if ((r11 instanceof IWebBusinessCallBack) == false) goto L89;
        vP((IWebBusinessCallBack) r11);
        return null;
    L89:
        return null;
    L20:
        if (com.yy.hiyo.main.msg.a.G != r1) goto L26;
        Object r12 = r8.obj;
        if ((r12 instanceof JsEvent) == false) goto L89;
        pP((JsEvent) r12);
        return null;
    L26:
        if (com.yy.hiyo.main.msg.a.I != r1) goto L32;
        Object r13 = r8.obj;
        if ((r13 instanceof IWebBusinessCallBack) == false) goto L89;
        Ze((IWebBusinessCallBack) r13);
        return null;
    L32:
        if (com.yy.hiyo.main.msg.a.f989J != r1) goto L38;
        Object r14 = r8.obj;
        if ((r14 instanceof String) == false) goto L89;
        loadPureJs((String) r14);
        return null;
    L38:
        if (com.yy.hiyo.main.msg.a.H != r1) goto L48;
        Object r15 = r8.obj;
        if ((r15 instanceof Object[]) == false) goto L89;
        Object[] r16 = (Object[]) r15;
        if (r16.length != 3) goto L89;
        Object r2 = r16[1];
        if ((r2 instanceof NotifyJs) == false) goto L89;
        Ih((String) r16[0], (NotifyJs) r2, (String) r16[2]);
        return null;
    L48:
        if (com.yy.hiyo.main.msg.a.L != r1) goto L65;
        Object r17 = r8.obj;
        if ((r17 instanceof Object[]) == false) goto L89;
        Object[] r18 = (Object[]) r17;
        if (r18.length < 2) goto L89;
        Object r3 = r18[0];
        if ((r3 instanceof com.yy.appbase.service.web.b) == false) goto L89;
        Object r4 = r18[1];
        if ((r4 instanceof WebView) == false) goto L89;
        if (r18.length < 3) goto L63;
        Object r19 = r18[2];
        if ((r19 instanceof WebViewSettings) == false) goto L63;
        r6 = (WebViewSettings) r19;
    L63:
        return WO((com.yy.appbase.service.web.b) r3, (WebView) r4, r6);
    L65:
        if (com.yy.hiyo.main.msg.a.M != r1) goto L81;
        Object r20 = r8.obj;
        if ((r20 instanceof Object[]) == false) goto L89;
        Object[] r21 = (Object[]) r20;
        if (r21.length < 2) goto L89;
        Object r7 = r21[0];
        if ((r7 instanceof ViewGroup) == false) goto L89;
        Object r22 = r21[1];
        if (r22 != null) goto L75;
    L76:
        if (r22 == null) goto L79;
        r5 = (IWebPanelCallback) r22;
    L79:
        return ny((ViewGroup) r7, r5);
    L75:
        if ((r22 instanceof IWebPanelCallback) == false) goto L89;
    L81:
        if (com.yy.hiyo.main.msg.a.F != r1) goto L87;
        Object r23 = r8.obj;
        if ((r23 instanceof JsEvent) == false) goto L89;
        Ai((JsEvent) r23);
        return null;
    L87:
        if (com.yy.hiyo.main.msg.a.N != r1) goto L89;
        u.U(new o(this));
        goto L89
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r4) {
        super.notify(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        int r0 = r4.a;
        if (r0 != com.yy.framework.core.e.e) goto L9;
        kP(((Boolean) r4.b).booleanValue());
        return;
    L9:
        if (r0 != com.yy.framework.core.e.q) goto L15;
        if (this.g == false) goto L13;
        this.g = false;
        this.l = 0;
        this.h = false;
    L13:
        uP();
        return;
    L15:
        if (r0 != com.yy.framework.core.e.j) goto L21;
        if (com.yy.base.env.l.K() == false) goto L19;
        u.X(new r(this), 5000);
        return;
    L19:
        gP();
        return;
    L21:
        if (com.yy.framework.core.e.r != r0) goto L25;
        this.g = false;
        this.l = 0;
        this.h = false;
        int r5 = 1;
    L23:
        oP(r5);
        return;
    L25:
        if (r0 != com.yy.framework.core.e.o) goto L28;
        r5 = 2;
        goto L23
    L28:
        if (r0 != com.yy.framework.core.e.l) goto L31;
        u.q(new s(this));
        return;
    L31:
        if (r0 != a0.t0) goto L46;
        Object r6 = r4.b;
        if ((r6 instanceof WebEnvSettings) == false) goto L47;
        String r7 = (String) ((WebEnvSettings) r6).getBussinessTag("backUrl", null);
        if (TextUtils.isEmpty(r7) == true) goto L48;
        i0 r1 = (i0) ServiceManagerProxy.d().U(i0.class);
        if (r1 == null) goto L49;
        r1.nO(r7);
        return;
    L49:
        return;
    L48:
        return;
    L47:
        return;
    }

    @Override // com.yy.webservice.preload.ILoadInterceptor
    public void onLoadInterceptor(String r3, WebEnvSettings r4, ILoadInterceptorCallBack r5) {
        u.s(new RunnableC1049j(this, r3, r4, new i(this, r3, r4, r5)), 0, u.a);
    }
}
