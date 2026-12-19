package com.yy.hiyo.module.performancemonitor.perfcollect.network;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.service.h0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.network.g;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.ui.f;
import com.yy.hiyo.app.ServiceManager;
import com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy;
import com.yy.yylite.commonbase.hiido.i;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class NetTester {

    @NotNull
    private final String a;

    @NotNull
    private final WeakReference<m> b;

    @NotNull
    private AtomicBoolean c;
    private long d;

    @Nullable
    private com.yy.appbase.service.web.a e;

    @Nullable
    private WebView f;

    @Nullable
    private YYFrameLayout g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    public static final class a extends u.i {
        final /* synthetic */ NetTester a;

        /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.network.NetTester$a$a, reason: collision with other inner class name */
        public static final class C2139a extends u.i {
            final /* synthetic */ NetTester a;

            C2139a(NetTester r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NetTester.e(this.a).compareAndSet(false, true) == false) goto L6;
                NetTester.g(this.a);
                return;
            }
        }

        a(NetTester r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.N(com.yy.base.g.b) == true) goto L6;
            return;
        L6:
            if (NetTester.e(this.a).get() == false) goto L8;
            return;
        L8:
            boolean r0 = g.Z("m.facebook.com");
            boolean r1 = g.Z("www.google.com");
            if (r0 == false) goto L13;
            if (r1 == false) goto L14;
            u.W(new C2139a(this.a));
            return;
        L14:
            return;
        }
    }

    public static final class b implements com.yy.appbase.service.web.b {
        final /* synthetic */ NetTester a;
        final /* synthetic */ h b;

        b(NetTester r1, h r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.web.b
        public void a() {
        }

        @Override // com.yy.appbase.service.web.b
        public int from() {
            return 0;
        }

        @Override // com.yy.appbase.service.web.b
        @Nullable
        public Activity getActivity() {
            m r0 = (m) NetTester.d(this.a).get();
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.getActivity();
        }

        @Override // com.yy.appbase.service.web.b
        public void hideStatusView() {
        }

        @Override // com.yy.appbase.service.web.b
        public boolean nativeGetGameIsInstall(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "gameId");
            return false;
        }

        @Override // com.yy.appbase.service.web.b
        public void onRefreshComplete(@Nullable String r1, @Nullable String r2) {
        }

        @Override // com.yy.appbase.service.web.b
        public void showLoading() {
        }

        @Override // com.yy.appbase.service.web.b
        public void showNetError(@NotNull String r1, int r2, @NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r1, "originUrl");
            Intrinsics.checkNotNullParameter(r3, "description");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        }
    }

    public static final class c extends u.i {
        final /* synthetic */ NetTester a;

        public static final class a extends u.i {
            final /* synthetic */ NetTester a;

            a(NetTester r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                NetTester.c(this.a);
            }
        }

        c(NetTester r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.service.web.a r0 = NetTester.f(this.a);
            if (r0 == null) goto L5;
            r0.loadUrl("https://www.google.cn");
        L5:
            u.X(new a(this.a), 10000);
        }
    }

    public NetTester(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = "NetTester";
        this.b = new WeakReference(r2);
        this.c = new AtomicBoolean(false);
        this.h = k.b(NetTester$mErrTimesJudger$2.INSTANCE);
        this.i = k.b(NetTester$mTaskExecutor$2.INSTANCE);
    }

    public static /* synthetic */ void a(NetTester r0, String r1, boolean r2, long r3) {
        i(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(NetTester r0, String r1, boolean r2, long r3) {
        j(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void c(NetTester r0) {
        r0.l();
    }

    public static final /* synthetic */ WeakReference d(NetTester r0) {
        return r0.b;
    }

    public static final /* synthetic */ AtomicBoolean e(NetTester r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.appbase.service.web.a f(NetTester r0) {
        return r0.e;
    }

    public static final /* synthetic */ void g(NetTester r0) {
        r0.q();
    }

    private static final void i(final NetTester r7, final String r8, final boolean r9, final long r10) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (g.Z("m.facebook.com") == true) goto L5;
        return;
    L5:
        u.W(new com.yy.hiyo.module.performancemonitor.perfcollect.network.c(r7, r8, r9, r10));
    }

    private static final void j(NetTester r1, String r2, boolean r3, long r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1.o(r2, r3, r4);
    }

    private final void l() {
        com.yy.appbase.service.web.a r0 = this.e;
        if (r0 == null) goto L5;
        r0.onPause();
    L5:
        com.yy.appbase.service.web.a r1 = this.e;
        if (r1 == null) goto L8;
        r1.destroy();
    L8:
        this.e = null;
        YYFrameLayout r2 = this.g;
        if (r2 == null) goto L15;
        m r3 = this.b.get();
        if (r3 == null) goto L15;
        f r4 = r3.k2();
        if (r4 == null) goto L15;
        r4.t(r2);
    L15:
        this.g = null;
        this.f = null;
    }

    private final com.yy.hiyo.module.performancemonitor.perfcollect.network.a m() {
        return (com.yy.hiyo.module.performancemonitor.perfcollect.network.a) this.h.getValue();
    }

    private final com.yy.base.taskexecutor.j n() {
        return (com.yy.base.taskexecutor.j) this.i.getValue();
    }

    private final synchronized void o(String r7, boolean r8, long r9) {
        monitor-enter(this);
        if (r8 == false) goto L13;
    L5:
        m().a(r7, r8, r9, null);     // Catch: Throwable -> L10
        if (m().e() == false) goto L8;
        k();     // Catch: Throwable -> L10
        p();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L8:
        monitor-exit(this);
        return;
    L13:
        m().c(r7);     // Catch: Throwable -> L10
        goto L5
    }

    private final synchronized void p() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.c.get() == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        u.q(new a(this));     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    private final void q() {
        m r0 = this.b.get();
        if (r0 == null) goto L5;
        Context r1 = r0.getContext();
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        this.f = WebViewXReuseProxy.obtainWebView(r1);
        this.g = new YYFrameLayout(r1);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(5, 5);
        YYFrameLayout r3 = this.g;
        if (r3 == null) goto L11;
        r3.removeAllViews();
    L11:
        YYFrameLayout r4 = this.g;
        if (r4 == null) goto L14;
        r4.addView(this.f, r2);
    L14:
        m r5 = this.b.get();
        if (r5 == null) goto L19;
        f r6 = r5.k2();
        if (r6 == null) goto L19;
        r6.a(this.g);
    L19:
        h r7 = new h(r1);
        com.yy.appbase.service.web.a r8 = ((h0) ServiceManager.v().U(h0.class)).ku(new b(this, r7), this.f);
        this.e = r8;
        if (r8 == null) goto L22;
        r8.loadUrl("https://cdn.dns-detect.alicdn.com/https/doc.html");
    L22:
        com.yy.appbase.service.web.a r9 = this.e;
        if (r9 == null) goto L25;
        r9.onResume();
    L25:
        u.X(new c(this), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        i.I("hyNetCheck/", 0, "1");
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final synchronized void h(@Nullable final String r10, @Nullable String r11, final boolean r12) {
        monitor-enter(this);
    L76:
        th = move-exception;
        throw th;
    L4:
        if (this.c.get() == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        boolean r2 = true;
        if (r12 == true) goto L20;
        if (r10 != null) goto L11;
    L14:
        boolean r4 = true;
    L15:
        if (r4 == false) goto L17;
    L18:
        monitor-exit(this);
        return;
    L17:
        if (kotlin.text.h.P(r10, "http", false, 2, null) == true) goto L20;
    L11:
        if (r10.length() == 0) goto L14;
        r4 = false;
    L20:
        if (r11 != null) goto L22;
    L25:
        boolean r5 = true;
    L26:
        if (r5 == false) goto L30;
        monitor-exit(this);
        return;
    L30:
        if (com.yy.base.g.f == false) goto L36;
        if (g.N(com.yy.base.g.b) == true) goto L41;
        monitor-exit(this);
        return;
    L41:
        if (kotlin.text.h.U(r11, "java.net.ConnectException", false, 2, null) == false) goto L44;
    L56:
        if (r2 == true) goto L59;
        monitor-exit(this);
        return;
    L59:
        final long r7 = SystemClock.uptimeMillis();     // Catch: Throwable -> L76
        if (r7 >= 0) goto L64;
        monitor-exit(this);
        return;
    L64:
        long r3 = this.d;     // Catch: Throwable -> L76
        if (r3 > 0) goto L68;
    L71:
        this.d = r7;     // Catch: Throwable -> L76
        n().execute(new com.yy.hiyo.module.performancemonitor.perfcollect.network.b(this, r10, r12, r7), 0);     // Catch: Throwable -> L76
        monitor-exit(this);
        return;
    L68:
        if ((r7 - r3) >= 200) goto L71;
        monitor-exit(this);
        return;
    L44:
        if (kotlin.text.h.U(r11, "java.net.SocketTimeoutException", false, 2, null) == true) goto L56;
        if (kotlin.text.h.U(r11, "java.io.EOFException", false, 2, null) == true) goto L56;
        if (kotlin.text.h.U(r11, "SSLException", false, 2, null) == true) goto L56;
        if (kotlin.text.h.U(r11, "javax.net.ssl.SSLHandshakeException", false, 2, null) == true) goto L56;
        r2 = false;
        goto L56
    L36:
        if (d1.g("network_diagnosis", false) == true) goto L38;
    L74:
        monitor-exit(this);
        return;
    L38:
        if (g.N(com.yy.base.g.b) == true) goto L41;
    L22:
        if (r11.length() == 0) goto L25;
        r5 = false;
        goto L26
    }

    public final synchronized void k() {
        monitor-enter(this);
        m().b();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
