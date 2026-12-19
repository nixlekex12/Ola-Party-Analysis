package com.yy.hiyo.app.web.preload;

import android.content.DialogInterface;
import android.net.Uri;
import android.os.Message;
import android.os.SystemClock;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.appbase.service.h0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.util.i;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.app.web.preload.config.PreloadConfig;
import com.yy.hiyo.app.web.preload.config.ProjectConfigItem;
import com.yy.hiyo.app.web.preload.config.download.WebIncrementItem;
import com.yy.webservice.StatParams;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.preload.ILoadInterceptorCallBack;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b extends k implements com.yy.hiyo.app.web.b, com.yy.hiyo.app.web.preload.config.a.d, com.yy.hiyo.app.web.preload.webresource.b.a, com.yy.hiyo.app.web.preload.downloader.c.g {
    private static String l;
    private h a;
    private HashMap<IWebBusinessHandler, WebBusinessHandlerCallback> b;
    private com.yy.hiyo.app.web.preload.config.a c;
    private com.yy.hiyo.app.web.preload.downloader.c d;
    private com.yy.hiyo.app.web.preload.webresource.b f;
    private JsEvent g;
    private boolean h;
    private String i;
    private ILoadInterceptorCallBack j;
    private WebEnvSettings k;

    class a implements com.yy.appbase.unifyconfig.e<com.yy.appbase.unifyconfig.config.a> {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.unifyconfig.e
        public void le(@Nullable com.yy.appbase.unifyconfig.config.a r3) {
            if (b.tO(this.a) == true) goto L6;
            m.l("Web_Preload", "switch change to ON!", new Object[0]);
            b.uO(this.a).D();
            b.vO(this.a).stop();
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.b$b, reason: collision with other inner class name */
    class C1051b extends WebBusinessHandlerCallback {
        private IWebBusinessHandler a;
        private boolean b;
        final /* synthetic */ IWebBusinessHandler c;
        final /* synthetic */ b d;

        C1051b(b r1, IWebBusinessHandler r2) {
            this.d = r1;
            this.c = r2;
            this.a = r2;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void beforeLoadUrl(String r3) {
            if (this.a != null) goto L5;
            return;
        L5:
            if (d1.g("webprerender", true) == false) goto L22;
            WebEnvSettings r4 = this.a.getWebEnvSettings();
            if (r4 == null) goto L18;
            ProjectConfigItem r0 = b.uO(this.d).q(r4.url);
            if (r0 != null) goto L12;
            return;
        L12:
            if (b.wO(this.d) != null) goto L14;
            return;
        L14:
            if (b.wO(this.d).g() == false) goto L21;
            int r1 = r0.renderMode;
            r4.renderMode = r1;
            this.a.updateRenderMode(r1);
            return;
        L21:
            return;
        L18:
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        @RequiresApi
        public WebResourceResponse shouldInterceptRequest(WebView r6, WebResourceRequest r7) {
            if (r7 != null) goto L5;
            return null;
        L5:
            Uri r8 = r7.getUrl();
            if (r8 != null) goto L9;
            return null;
        L9:
            if (b.tO(this.d) == true) goto L11;
        L36:
            return null;
        L11:
            if (b.uO(this.d) == null) goto L36;
            if (b.uO(this.d).x() == false) goto L36;
            com.yy.hiyo.app.web.preload.webresource.b.C1061b r0 = b.wO(this.d).e(r8, this.a);
            if (r0 == null) goto L34;
            if (r0.a == null) goto L34;
            if (com.yy.hiyo.app.web.preload.c.a() == true) goto L24;
            if (this.b == false) goto L24;
        L29:
            if (r0.a == null) goto L32;
            i.a("WebResIntercept");
        L32:
            return r0.a;
        L24:
            if (this.b == true) goto L26;
            m.d("Web_Preload", "res has intercepted %s!", new Object[]{r8.toString()});
        L27:
            this.b = true;
            goto L29
        L26:
            m.l("Web_Preload", "res has intercepted %s!", new Object[]{r8.toString()});
        L34:
            if (com.yy.base.g.f == false) goto L36;
            m.l("Web_Preload", "res not intercept %s", new Object[]{r8.toString()});
            goto L36
        }
    }

    class c implements JsEvent {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.event.JsEvent
        public void jsCall(@NonNull IWebBusinessHandler r1, @NonNull String r2, @Nullable IJsEventCallback r3) {
            m.l("Web_Preload", "js event update config!", new Object[0]);
            if (b.uO(this.a) == null) goto L6;
            b.uO(this.a).z(0);
            return;
        }

        @Override // com.yy.webservice.event.JsEvent
        @NonNull
        public JsMethod method() {
            return com.yy.appbase.web.c.t;
        }
    }

    class d implements Runnable {
        final /* synthetic */ PreloadConfig a;
        final /* synthetic */ b b;

        d(b r1, PreloadConfig r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.vO(this.b) == null) goto L13;
            PreloadConfig r0 = this.a;
            if (r0 == null) goto L11;
            List<ProjectConfigItem> r1 = r0.projects;
            if (r1 == null) goto L11;
            if (r1.size() <= 0) goto L11;
            b.vO(this.b).XO(this.a.projects);
            return;
        L11:
            b.vO(this.b).stop();
            return;
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ ProjectConfigItem b;
        final /* synthetic */ ILoadInterceptorCallBack c;
        final /* synthetic */ WebEnvSettings d;
        final /* synthetic */ b f;

        class a extends g {
            final /* synthetic */ long c;
            final /* synthetic */ e d;

            a(e r1, ILoadInterceptorCallBack r2, long r3) {
                this.d = r1;
                this.c = r3;
                super(r2);
            }

            @Override // downloader.e
            public void b(downloader.c r4) {
                m.l(b.yO(), "onLoadInterceptor startDownload，iscorejslib:%s!", new Object[]{Boolean.valueOf(this.b)});
            }

            @Override // downloader.e
            public void c(downloader.c r3, long r4, long r6) {
                if (com.yy.base.g.f == true) goto L5;
                return;
            L5:
                m.l(b.yO(), "onLoadInterceptor onProgressChange total:%s, cursize:%s!", new Object[]{String.valueOf(r4), String.valueOf(r6)});
            }

            @Override // downloader.e
            public void d(downloader.c r5, int r6, String r7) {
                m.l(b.yO(), "onLoadInterceptor error，iscorejslib:%s!", new Object[]{Boolean.valueOf(this.b)});
                if (this.a == null) goto L9;
                WebEnvSettings r8 = this.d.d;
                if (r8 == null) goto L7;
                r8.statParams.resDownloadedTimeAfterStartLoad = System.currentTimeMillis();
            L7:
                this.a.continueLoad();
                e r9 = this.d;
                b.AO(r9.f, r9.a, 1, SystemClock.elapsedRealtime() - this.c);
            L9:
                if (b.xO(this.d.f) == null) goto L11;
                b.xO(this.d.f).a();
            L11:
                this.a = null;
            }

            @Override // downloader.e
            public void e(downloader.c r6) {
                boolean r1 = true;
                m.l(b.yO(), "onLoadInterceptor onDownloadCreate downloadType:%d", new Object[]{Integer.valueOf(r6.g())});
                WebEnvSettings r0 = this.d.d;
                if (r0 == null) goto L10;
                StatParams r2 = r0.statParams;
                if (r6.g() == DownloadBussinessGroup.e) goto L8;
                r1 = false;
            L8:
                r2.resPatchDownloadTypeAfterStartLoad = r1;
                return;
            }

            @Override // downloader.e
            public void f(downloader.c r8) {
                m.l(b.yO(), "onLoadInterceptor downloadSuccess，iscorejslib:%s!", new Object[]{Boolean.valueOf(this.b)});
                if (b.uO(this.d.f) == null) goto L15;
                if (this.a == null) goto L15;
                if (this.b == true) goto L15;
                ProjectConfigItem r9 = b.uO(this.d.f).p("corejslib");
                if (r9 == null) goto L15;
                if (com.yy.hiyo.app.web.preload.a.l(r9) == true) goto L15;
                b.zO(this.d.f, r9, this);
                return;
            L15:
                if (this.a == null) goto L21;
                WebEnvSettings r10 = this.d.d;
                if (r10 == null) goto L19;
                r10.statParams.resDownloadedTimeAfterStartLoad = System.currentTimeMillis();
            L19:
                this.a.continueLoad();
                e r11 = this.d;
                b.AO(r11.f, r11.a, 0, SystemClock.elapsedRealtime() - this.c);
            L21:
                if (b.xO(this.d.f) == null) goto L23;
                b.xO(this.d.f).a();
            L23:
                this.a = null;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.b$e$b, reason: collision with other inner class name */
        class RunnableC1052b implements Runnable {
            final /* synthetic */ g a;
            final /* synthetic */ long b;
            final /* synthetic */ e c;

            RunnableC1052b(e r1, g r2, long r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.xO(this.c.f) == null) goto L6;
                b.xO(this.c.f).a();
            L6:
                if (this.a.a == null) goto L15;
                m.l(b.yO(), "onLoadInterceptor timeOut!", new Object[0]);
                WebEnvSettings r0 = this.c.d;
                if (r0 == null) goto L10;
                StatParams r1 = r0.statParams;
                r1.resDownloadedTimeAfterStartLoad = System.currentTimeMillis();
            L10:
                this.a.a.continueLoad();
                this.a.a = null;
                if (b.vO(this.c.f) == null) goto L13;
                b.vO(this.c.f).cP(this.c.b);
            L13:
                e r2 = this.c;
                b.AO(r2.f, r2.a, 2, SystemClock.elapsedRealtime() - this.b);
                return;
            }
        }

        class c implements DialogInterface.OnDismissListener {
            final /* synthetic */ g a;
            final /* synthetic */ long b;
            final /* synthetic */ e c;

            c(e r1, g r2, long r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface r7) {
                if (this.a.a == null) goto L12;
                m.l(b.yO(), "onLoadInterceptor user canceled!", new Object[0]);
                WebEnvSettings r8 = this.c.d;
                if (r8 == null) goto L7;
                StatParams r9 = r8.statParams;
                r9.resDownloadedTimeAfterStartLoad = System.currentTimeMillis();
            L7:
                this.a.a.continueLoad();
                this.a.a = null;
                if (b.vO(this.c.f) == null) goto L10;
                b.vO(this.c.f).cP(this.c.b);
            L10:
                e r10 = this.c;
                b.AO(r10.f, r10.a, 3, SystemClock.elapsedRealtime() - this.b);
                return;
            }
        }

        e(b r1, String r2, ProjectConfigItem r3, ILoadInterceptorCallBack r4, WebEnvSettings r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.xO(this.f) == null) goto L5;
            b.xO(this.f).a();
        L5:
            long r0 = SystemClock.elapsedRealtime();
            String r2 = b.yO();
            ProjectConfigItem r4 = this.b;
            m.l(r2, "onLoadInterceptor start url:%s projectName:%s projectUrl:%s!", new Object[]{this.a, r4.name, r4.zipUrl});
            a r3 = new a(this, this.c, r0);
            b.vO(this.f).YO(this.b, r3);
            u.X(new RunnableC1052b(this, r3, r0), 8000);
            if (this.c.from() == 1) goto L8;
            return;
        L8:
            if (((Boolean) this.d.getBussinessTag("forbidDownloadLoading", Boolean.FALSE)).booleanValue() == true) goto L12;
            b.BO(this.f).x(new m0("", true, false, new c(this, r3, r0)));
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ int c;
        final /* synthetic */ b d;

        f(b r1, String r2, long r3, int r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = this.a;
            if (p1.G(r0) == false) goto L7;
            r0 = r0.replaceFirst("https://", "").replaceFirst("http://", "");
            int r1 = r0.indexOf("?");
            if (r1 <= 0) goto L7;
            r0 = r0.substring(0, r1);
        L7:
            com.yy.yylite.commonbase.hiido.i.I("hyWebInterceptor/" + r0, this.b, String.valueOf(this.c));
        }
    }

    private static abstract class g implements downloader.e {
        ILoadInterceptorCallBack a;
        boolean b;

        g(ILoadInterceptorCallBack r1) {
            this.a = r1;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }
    }

    static {
    }

    public b(com.yy.framework.core.m r1) {
        super(r1);
    }

    static /* synthetic */ void AO(b r0, String r1, int r2, long r3) {
        r0.HO(r1, r2, r3);
    }

    static /* synthetic */ h BO(b r0) {
        return r0.CO();
    }

    private h CO() {
        h r0 = new h(this.mContext);
        this.a = r0;
        return r0;
    }

    private static String DO() {
        if (l != null) goto L6;
        l = "Web_Preload_Interepct";
    L6:
        return l;
    }

    private WebBusinessHandlerCallback EO(IWebBusinessHandler r2) {
        return new C1051b(this, r2);
    }

    private boolean GO() {
        if (com.yy.base.utils.g.e() == false) goto L9;
        if (d1.g(com.yy.appbase.d.k, true) == true) goto L9;
        return false;
    L9:
        if (com.yy.base.g.f == false) goto L12;
        return true;
    L12:
        return d1.g("hywebpre", true);
    }

    private void HO(String r8, int r9, long r10) {
        u.q(new f(this, r8, r10, r9));
    }

    private void IO(ProjectConfigItem r6, g r7) {
        r7.b = true;
        m.l(DO(), "onLoadInterceptor preloadCorelibs start projectName:%s projectUrl:%s!", new Object[]{r6.zipUrl, r6.name});
        this.d.YO(r6, r7);
    }

    static /* synthetic */ boolean tO(b r0) {
        return r0.GO();
    }

    static /* synthetic */ com.yy.hiyo.app.web.preload.config.a uO(b r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.hiyo.app.web.preload.downloader.c vO(b r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.hiyo.app.web.preload.webresource.b wO(b r0) {
        return r0.f;
    }

    static /* synthetic */ h xO(b r0) {
        return r0.a;
    }

    static /* synthetic */ String yO() {
        return DO();
    }

    static /* synthetic */ void zO(b r0, ProjectConfigItem r1, g r2) {
        r0.IO(r1, r2);
    }

    public void FO() {
        if (GO() == true) goto L7;
        m.l("Web_Preload", "switch off!", new Object[0]);
        return;
    L7:
        if (this.h == false) goto L10;
        m.l("Web_Preload", "has inited!", new Object[0]);
        return;
    L10:
        h0 r0 = (h0) getServiceManager().U(h0.class);
        if (r0 != null) goto L14;
        m.w("Web_Preload", "initIfNeed fail, no webService", new Object[0]);
        return;
    L14:
        m.l("Web_Preload", "initIfNeed register web business", new Object[0]);
        r0.Ze(this);
        com.yy.hiyo.app.web.preload.config.a r1 = new com.yy.hiyo.app.web.preload.config.a(this);
        this.c = r1;
        r1.z(0);
        this.d = new com.yy.hiyo.app.web.preload.downloader.c(getEnvironment(), this);
        this.f = new com.yy.hiyo.app.web.preload.webresource.b(this);
        UnifyConfig.INSTANCE.registerListener(BssCode.PERFORMANCE_CONFIG, new a(this));
        this.h = true;
    }

    @Override // com.yy.hiyo.app.web.preload.downloader.c.g
    public WebIncrementItem Lu(ProjectConfigItem r2) {
        com.yy.hiyo.app.web.preload.config.a r0 = this.c;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.s(r2);
    }

    @Override // com.yy.hiyo.app.web.preload.config.a.d
    public void dG() {
        if (p1.G(this.i) == false) goto L19;
        ILoadInterceptorCallBack r0 = this.j;
        if (r0 != null) goto L7;
        return;
    L7:
        if (onLoadInterceptor(this.i, this.k, r0) == false) goto L17;
    L12:
        WebEnvSettings r1 = this.k;
        if (r1 == null) goto L15;
        StatParams r2 = r1.statParams;
        r2.configLoadedTime = System.currentTimeMillis();
    L15:
        this.i = null;
        this.j = null;
        this.k = null;
        return;
    L17:
        this.j.continueLoad();     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.c("Web_Preload", "onConfigLoaded error!", e, new Object[0]);
        goto L12
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r2) {
        if (r2.what != com.yy.hiyo.main.msg.a.O) goto L6;
        FO();
    L6:
        return Boolean.valueOf(this.h);
    }

    @Override // com.yy.hiyo.app.web.b
    public boolean onLoadInterceptor(String r12, WebEnvSettings r13, ILoadInterceptorCallBack r14) {
        if (this.h == true) goto L5;
    L61:
        if (r13 == null) goto L63;
        r13.statParams.configHit = -1;
    L63:
        return false;
    L5:
        if (this.c == null) goto L61;
        long r2 = System.currentTimeMillis();
        if (this.c.v() == true) goto L16;
        if (com.yy.appbase.account.b.n() <= 0) goto L16;
        this.i = r12;
        this.j = r14;
        this.k = r13;
        if (r13 == null) goto L14;
        r13.statParams.configHit = 0;
    L14:
        return true;
    L16:
        if (this.c.v() == false) goto L23;
        if (r13 != null) goto L19;
    L21:
        if (r13 == null) goto L26;
        r13.statParams.configHit = 0;
    L26:
        if (p1.E(r12) == false) goto L28;
        return false;
    L28:
        if (this.c != null) goto L30;
        return false;
    L30:
        if (this.d == null) goto L66;
        if (r14 != null) goto L34;
        return false;
    L34:
        if (d1.g("hywebinterept", true) == true) goto L36;
        return false;
    L36:
        int r0 = r14.from();
        if (r0 == 2) goto L44;
        if (r0 == 1) goto L44;
        if (r0 == 4) goto L44;
        if (d1.g("hywebpendantinterept", true) == true) goto L44;
        return false;
    L44:
        ProjectConfigItem r8 = this.c.y(r12);
        if (r8 != null) goto L49;
        m.l(DO(), "onLoadInterceptor retrun by url not in config!", new Object[0]);
        return false;
    L49:
        if (com.yy.hiyo.app.web.preload.a.l(r8) == true) goto L57;
        e r1 = new e(this, r12, r8, r14, r13);
        if (u.O() == true) goto L53;
        u.W(r1);
    L54:
        if (r13 == null) goto L56;
        r13.statParams.resCacheHitWhenStartLoad = 0;
    L56:
        i.a("WebLoadIntercept");
        return true;
    L53:
        r1.run();
        goto L54
    L57:
        if (r13 == null) goto L59;
        StatParams r15 = r13.statParams;
        r15.resCacheHitWhenStartLoad = 1;
        r15.resDownloadedTimeAfterStartLoad = r2;
    L59:
        m.l(DO(), "onLoadInterceptor not intercepted!", new Object[0]);
        return false;
    L66:
        return false;
    L19:
        if (this.c.w() == true) goto L21;
        StatParams r3 = r13.statParams;
        r3.configHit = 1;
        r3.configLoadedTime = r2;
        goto L26
    L23:
        if (r13 == null) goto L26;
        r13.statParams.configHit = 2;
        goto L26
    }

    @Override // com.yy.webservice.client.IWebBusinessCallBack
    public void onWebBusinessCreated(IWebBusinessHandler r6) {
        if (GO() == true) goto L6;
        m.l("Web_Preload", "onWebBusinessCreated switch off!", new Object[0]);
        return;
    L6:
        if (r6 != null) goto L8;
        return;
    L8:
        if (this.g != null) goto L10;
        this.g = new c(this);
    L10:
        WebBusinessHandlerCallback r0 = EO(r6);
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L13:
        if (this.b != null) goto L15;
        this.b = new HashMap(3);     // Catch: Throwable -> L22
    L15:
        this.b.put(r6, r0);     // Catch: Throwable -> L22
        monitor-exit(this);     // Catch: Throwable -> L22
        r6.addWebViewListener(r0);
        r6.addJsEvent(this.g);
        Object[] r3 = new Object[1];
        if (r6.getWebEnvSettings() == null) goto L20;
        String r7 = r6.getWebEnvSettings().url;
    L21:
        r3[0] = r7;
        m.l("Web_Preload", "onWebBusinessCreated url %s!", r3);
        return;
    L20:
        r7 = "";
        goto L21
    }

    @Override // com.yy.webservice.client.IWebBusinessCallBack
    public void onWebBusinessDestroyed(IWebBusinessHandler r6) {
        if (r6 == null) goto L22;
        JsEvent r0 = this.g;
        if (r0 == null) goto L6;
        r6.removeJsEvent(r0);
    L6:
        WebBusinessHandlerCallback r1 = null;
        monitor-enter(this);
        HashMap<IWebBusinessHandler, WebBusinessHandlerCallback> r2 = this.b;     // Catch: Throwable -> L19
        if (r2 == null) goto L11;
        r1 = r2.get(r6);     // Catch: Throwable -> L19
        this.b.remove(r6);     // Catch: Throwable -> L19
    L11:
        monitor-exit(this);     // Catch: Throwable -> L19
        if (r1 == null) goto L14;
        r6.removeWebViewListener(r1);
    L14:
        Object[] r3 = new Object[1];
        if (r6.getWebEnvSettings() == null) goto L17;
        String r7 = r6.getWebEnvSettings().url;
    L18:
        r3[0] = r7;
        m.l("Web_Preload", "onWebBusinessDestroyed url %s!", r3);
        return;
    L17:
        r7 = "";
    L19:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.app.web.b
    public /* synthetic */ void rx(String r1, WebEnvSettings r2) {
        com.yy.hiyo.app.web.a.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.app.web.preload.config.a.d
    public void t6(PreloadConfig r2) {
        d r0 = new d(this, r2);
        if (u.O() == false) goto L5;
        r0.run();
        return;
    L5:
        u.W(r0);
    }

    @Override // com.yy.hiyo.app.web.preload.webresource.b.a
    public ProjectConfigItem tg(String r2) {
        com.yy.hiyo.app.web.preload.config.a r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.p(r2);
    }
}
