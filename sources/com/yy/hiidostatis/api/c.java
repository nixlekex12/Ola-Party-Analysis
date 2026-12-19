package com.yy.hiidostatis.api;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.yy.hiidostatis.defs.controller.l;
import com.yy.hiidostatis.defs.controller.m;
import com.yy.hiidostatis.defs.monitor.ScreenMonitor;
import com.yy.hiidostatis.defs.monitor.TrafficMonitor;
import com.yy.hiidostatis.defs.obj.DoStage;
import com.yy.hiidostatis.inner.AppInfo;
import com.yy.hiidostatis.inner.util.n;
import com.yy.hiidostatis.provider.GlobalProvider;
import com.yy.hiidostatis.testui.FloatingService;
import com.yy.hiidostatis.track.DataTrack;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c implements com.yy.hiidostatis.api.b {
    private static com.yy.hiidostatis.defs.controller.i A;
    private static volatile boolean B;
    private static final c w = null;
    private static com.yy.hiidostatis.api.f x;
    private static volatile boolean y;
    private static com.yy.hiidostatis.defs.b z;
    private int a;
    private volatile com.yy.hiidostatis.api.h b;
    private volatile Context c;
    private final Handler d;
    private final com.yy.hiidostatis.inner.util.b e;
    private volatile com.yy.hiidostatis.inner.util.b.InterfaceC1017b f;
    private volatile com.yy.hiidostatis.api.f g;
    private volatile k h;
    private com.yy.hiidostatis.defs.f i;
    private volatile com.yy.hiidostatis.provider.b j;
    private com.yy.hiidostatis.defs.controller.b k;
    private com.yy.hiidostatis.defs.controller.k l;
    private l m;
    private com.yy.hiidostatis.defs.controller.h n;
    private com.yy.hiidostatis.defs.controller.e o;
    private com.yy.hiidostatis.defs.controller.d p;
    private m q;
    private com.yy.hiidostatis.defs.handler.a r;
    private com.yy.hiidostatis.defs.controller.j s;
    private Map<String, String> t;
    private com.yy.hiidostatis.defs.controller.a u;
    private com.yy.hiidostatis.message.j v;

    class a implements Runnable {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.sleep(1000);     // Catch: InterruptedException -> L5
        L7:
            DataTrack.instance.triggerTrack(true);
            return;
        L5:
            e = move-exception;
            e.printStackTrace();
            goto L7
        }
    }

    class b implements com.yy.hiidostatis.inner.util.b.InterfaceC1017b {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiidostatis.inner.util.b.InterfaceC1017b
        public void a(int r5) {
            long r0 = c.x(this.a).a();
            c r6 = this.a;
            c.G(r6, c.N(r6), r0, DoStage.Heartbeat);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiidostatis.api.c$c, reason: collision with other inner class name */
    class C1010c implements com.yy.hiidostatis.defs.controller.d.b {
        final /* synthetic */ c a;

        /* JADX INFO: renamed from: com.yy.hiidostatis.api.c$c$a */
        class a implements Runnable {
            final /* synthetic */ C1010c a;

            a(C1010c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.H(this.a.a, false);
            }
        }

        C1010c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiidostatis.defs.controller.d.b
        public void a(JSONObject r2) {
            com.yy.hiidostatis.inner.util.l.d().a(new a(this));
        }
    }

    static class d implements com.yy.hiidostatis.api.f {
        d() {
        }

        @Override // com.yy.hiidostatis.defs.interf.c
        public long a() {
            return 0;
        }
    }

    class e implements Runnable {
        final /* synthetic */ c a;

        e(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.t(this.a);
        }
    }

    class f implements Application.ActivityLifecycleCallbacks {
        final /* synthetic */ c a;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ f b;

            a(f r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.E(this.b.a).a(this.a);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ Context b;
            final /* synthetic */ f c;

            b(f r1, String r2, Context r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.E(this.c.a).b(this.a) == true) goto L5;
                return;
            L5:
                if (c.K(this.c.a) == false) goto L11;
                c.L(this.c.a).j();
                if (c.M(this.c.a) == null) goto L12;
                c.M(this.c.a).i(this.b);
                return;
            L12:
                return;
            }
        }

        f(c r1) {
            this.a = r1;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r1, Bundle r2) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity r1) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity r1) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity r3) {
            FloatingService r0 = FloatingService.INSTANCT;
            if (r0.isDebug() == true) goto L5;
            return;
        L5:
            if (r0.isInit() == true) goto L9;
            r0.showFloatingWindow(r3);
            return;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity r5) {
            String r0 = r5.getClass().getName();
            com.yy.hiidostatis.inner.util.l.d().c(new a(this, r0));
            if (r5.getIntent() != null) goto L20;
            return;
        L20:
            Uri r1 = r5.getIntent().getData();     // Catch: Throwable -> L7
            c.J(this.a, r1);     // Catch: Throwable -> L7
        L18:
            Uri r2 = r5.getIntent().getData();     // Catch: Throwable -> L15
            if (r2 != null) goto L12;
            return;
        L12:
            if (r2.getScheme().toLowerCase().startsWith("hiidodct.") == false) goto L24;
            HiidoSDK.f = true;     // Catch: Throwable -> L15
            com.yy.hiidostatis.defs.controller.c.a(r2.toString(), r5);     // Catch: Throwable -> L15
            Toast.makeText(r5.getApplicationContext(), "可以测试了", 1).show();     // Catch: Throwable -> L15
            return;
        L24:
            return;
        L15:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
            return;
        L7:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
            goto L18
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity r4) {
            String r0 = r4.getClass().getName();
            Application r1 = r4.getApplication();
            Activity r5 = r4;
            if (r1 == null) goto L5;
            r5 = r4.getApplication();
        L5:
            com.yy.hiidostatis.inner.util.l.d().c(new b(this, r0, r5));
        }
    }

    class g implements DataTrack.d {
        final /* synthetic */ c a;

        g(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiidostatis.track.DataTrack.d
        public JSONObject a(String r8, long r9, String r11) {
            return c.O().e(c.N(this.a), r8, r11, r9, true);
        }
    }

    class h implements com.yy.hiidostatis.inner.util.log.a.i {
        final /* synthetic */ c a;

        h(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiidostatis.inner.util.log.a.i
        public JSONObject a() {
            return c.O().c(c.N(this.a), true);
        }
    }

    class i implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ c c;

        i(c r1, String r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.K(this.c) == true) goto L6;
            return;
        L6:
            if (HiidoSDK.o().n().b() == null) goto L30;
            if (HiidoSDK.o().n().b().contains(this.a) == false) goto L30;
            return;
        L30:
            com.yy.hiidostatis.inner.util.log.c.x(this, "clearQuitTimer in onResume", new Object[0]);     // Catch: Throwable -> L26
            c.u(this.c).a();     // Catch: Throwable -> L26
            if (c.v(this.c) != 2) goto L14;
        L15:
            com.yy.hiidostatis.inner.util.log.c.n(this, "app enter. it is a new appa begin", new Object[0]);     // Catch: Throwable -> L26
            c r2 = this.c;     // Catch: Throwable -> L26
            c.y(r2, c.N(r2), c.x(this.c));     // Catch: Throwable -> L26
            c.L(this.c).l();     // Catch: Throwable -> L26
            com.yy.hiidostatis.defs.controller.b.C1012b r3 = c.z(this.c);     // Catch: Throwable -> L26
            if (r3 == null) goto L18;
            r3.i();     // Catch: Throwable -> L26
        L18:
            c.w(this.c, 1);     // Catch: Throwable -> L26
        L19:
            c.M(this.c).h(c.N(this.c));     // Catch: Throwable -> L26
            com.yy.hiidostatis.defs.controller.b.c r4 = c.A(this.c);     // Catch: Throwable -> L26
            if (r4 == null) goto L32;
            r4.f(this.b, this.a);     // Catch: Throwable -> L26
        L32:
            com.yy.hiidostatis.inner.util.c.b().h(c.N(this.c), "PREF_CPAGE", this.a);     // Catch: Throwable -> L29
        L24:
            c.C(true);     // Catch: Throwable -> L26
            return;
        L14:
            if (c.v(this.c) != (-1)) goto L19;
        L26:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(this, "onResume exception =%s", new Object[]{th});
        }
    }

    class j implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ HiidoSDK.PageActionReportOption b;
        final /* synthetic */ c c;

        j(c r1, String r2, HiidoSDK.PageActionReportOption r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.K(this.c) == true) goto L6;
            return;
        L6:
            if (HiidoSDK.o().n().b() == null) goto L23;
            if (HiidoSDK.o().n().b().contains(this.a) == false) goto L23;
            return;
        L23:
        L20:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(this, "onPause exception =%s", new Object[]{th});
            return;
        L12:
            if (c.B() == true) goto L14;
            com.yy.hiidostatis.inner.util.log.c.c(this, "call onPause() must call onResume() first", new Object[0]);     // Catch: Throwable -> L20
            return;
        L14:
            if (this.b != HiidoSDK.PageActionReportOption.DO_NOT_REPORT_ON_FUTURE_RESUME) goto L16;
            com.yy.hiidostatis.inner.util.log.c.m(this, " DO_NOT_REPORT_ON_FUTURE_RESUME,Clear current page element on page %s", new Object[]{this.a});     // Catch: Throwable -> L20
            c.A(this.c).b();     // Catch: Throwable -> L20
        L17:
            com.yy.hiidostatis.inner.util.log.c.x(this, "startQuitTimer in onPause", new Object[0]);     // Catch: Throwable -> L20
            c.u(this.c).b();     // Catch: Throwable -> L20
            c.C(false);     // Catch: Throwable -> L20
            c r2 = this.c;     // Catch: Throwable -> L20
            c.F(r2, c.D(r2, c.N(r2))).J(n.p());     // Catch: Throwable -> L20
            return;
        L16:
            c.A(this.c).e(this.a, null);     // Catch: Throwable -> L20
            goto L17
        }
    }

    private class k {
        private final Runnable a;
        final /* synthetic */ c b;

        class a implements Runnable {
            final /* synthetic */ k a;

            a(k r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.H(this.a.b, true);
            }
        }

        private k(c r1) {
            this.b = r1;
            this.a = new a(this);
        }

        /* synthetic */ k(c r1, d r2) {
            this(r1);
        }

        public void a() {
            c.I(this.b).removeCallbacks(this.a);
        }

        public void b() {
            c.I(this.b).postDelayed(this.a, HiidoSDK.o().n().c);
        }
    }

    static {
        w = new c();
        x = new d();
        y = false;
        B = false;
    }

    c() {
        this.a = -1;
        this.b = new com.yy.hiidostatis.api.h();
        Handler r2 = new Handler(Looper.getMainLooper());
        this.d = r2;
        this.e = new com.yy.hiidostatis.inner.util.b(r2, 0, 900000, true);
        this.g = x;
        this.h = new k(this, null);
        this.i = null;
        this.j = null;
        this.t = new HashMap();
        this.u = new com.yy.hiidostatis.defs.controller.a();
    }

    static /* synthetic */ com.yy.hiidostatis.defs.controller.b.c A(c r0) {
        return r0.W();
    }

    static /* synthetic */ boolean B() {
        return y;
    }

    static /* synthetic */ boolean C(boolean r0) {
        y = r0;
        return r0;
    }

    static /* synthetic */ Context D(c r0, Context r1) {
        return r0.V(r1);
    }

    static /* synthetic */ com.yy.hiidostatis.defs.controller.j E(c r0) {
        return r0.s;
    }

    static /* synthetic */ com.yy.hiidostatis.defs.controller.b F(c r0, Context r1) {
        return r0.T(r1);
    }

    static /* synthetic */ void G(c r0, Context r1, long r2, DoStage r4) {
        r0.f0(r1, r2, r4);
    }

    static /* synthetic */ void H(c r0, boolean r1) {
        r0.e0(r1);
    }

    static /* synthetic */ Handler I(c r0) {
        return r0.d;
    }

    static /* synthetic */ void J(c r0, Uri r1) {
        r0.i0(r1);
    }

    static /* synthetic */ boolean K(c r0) {
        return r0.R();
    }

    static /* synthetic */ com.yy.hiidostatis.defs.handler.a L(c r0) {
        return r0.r;
    }

    static /* synthetic */ m M(c r0) {
        return r0.q;
    }

    static /* synthetic */ Context N(c r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.hiidostatis.defs.b O() {
        return z;
    }

    private void Q() {
        ((com.yy.hiidostatis.message.a) GlobalProvider.instance.get(com.yy.hiidostatis.message.a.class, this.j)).a(this.j);     // Catch: Throwable -> L9 Exception -> L11
        this.q = new m(this.c, this.j.i(), this.j.a(), this.j.k(), this.j.r());     // Catch: Throwable -> L9 Exception -> L11
        FloatingService.INSTANCT.setFilterAppkey(this.j.c());     // Catch: Throwable -> L9 Exception -> L11
        AppInfo.INSTANCE.init(this.c);     // Catch: Throwable -> L9 Exception -> L11
        com.yy.hiidostatis.inner.util.log.c.o(this.c);     // Catch: Throwable -> L9 Exception -> L11
        if (n.c(this.j.h()) == false) goto L6;
        this.j.w(com.yy.hiidostatis.inner.util.a.s(this.c, "HIIDO_CHANNEL"));     // Catch: Throwable -> L9 Exception -> L11
    L6:
        if (n.c(this.j.n()) == false) goto L13;
        this.j.D(com.yy.hiidostatis.inner.util.a.K(this.c));     // Catch: Throwable -> L9 Exception -> L11
        this.r.o(this.j.n());     // Catch: Throwable -> L9 Exception -> L11
    L13:
        this.i.B();
        m.f(this.c);
        com.yy.hiidostatis.inner.util.log.c.u(HiidoSDK.o().n().f);
        z = new com.yy.hiidostatis.defs.b(this.c, this.j.c());
        DataTrack.instance.init(this.c, this.b, new g(this));
        this.l = new com.yy.hiidostatis.defs.controller.k(this.i, z);
        this.m = new l(z);
        this.n = new com.yy.hiidostatis.defs.controller.h(this.i);
        this.o = new com.yy.hiidostatis.defs.controller.e(this.i, this.c);
        A = new com.yy.hiidostatis.defs.controller.i(z);
        com.yy.hiidostatis.inner.util.log.c.n(this, "testServer = %s", new Object[]{HiidoSDK.o().n().d});
        com.yy.hiidostatis.inner.util.log.c.n(this, "isAbroad = %b", new Object[]{Boolean.valueOf(HiidoSDK.o().n().h)});
        com.yy.hiidostatis.inner.util.log.c.n(this, "isLogOn = %b", new Object[]{Boolean.valueOf(HiidoSDK.o().n().f)});
        return;
    L9:
        th = move-exception;
        this.i.B();
        throw th;
    L11:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L9
        goto L13
    }

    private boolean R() {
        if (B == true) goto L6;
        com.yy.hiidostatis.inner.util.log.c.z(this, "The SDK is NOT init", new Object[0]);
    L6:
        return B;
    }

    private com.yy.hiidostatis.defs.controller.b.C1012b S() {
        com.yy.hiidostatis.defs.controller.b r0 = T(V(this.c));
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.u();
    }

    private com.yy.hiidostatis.defs.controller.b T(Context r10) {
        Context r1 = V(r10);
        if (r1 != null) goto L6;
        com.yy.hiidostatis.inner.util.log.c.c(this, "Input context is null when getBehaviorCollector", new Object[0]);
        return null;
    L6:
        com.yy.hiidostatis.defs.controller.b r0 = this.k;
        if (r0 == null) goto L9;
        return r0;
    L9:
        monitor-enter(this);
        com.yy.hiidostatis.defs.controller.b r2 = this.k;     // Catch: Throwable -> L15
        if (r2 != null) goto L13;
        com.yy.hiidostatis.inner.util.log.c.a("mOnStatisListener is %s", new Object[]{this.g});     // Catch: Throwable -> L15
        com.yy.hiidostatis.defs.controller.b r11 = new com.yy.hiidostatis.defs.controller.b(r1, this.d, this.g, this.i, HiidoSDK.o().n().c, HiidoSDK.o().n().a, 10);     // Catch: Throwable -> L15
        this.k = r11;     // Catch: Throwable -> L15
        r2 = r11;
    L13:
        monitor-exit(this);     // Catch: Throwable -> L15
        return r2;
    L15:
        th = move-exception;
        throw th;
    }

    private Context V(Context r1) {
        if (r1 == null) goto L4;
        return r1;
    L4:
        return this.c;
    }

    private com.yy.hiidostatis.defs.controller.b.c W() {
        com.yy.hiidostatis.defs.controller.b r0 = T(V(this.c));
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.x();
    }

    private String X(Activity r1) {
        if (r1 != null) goto L4;
        return "";
    L4:
        return r1.getClass().getName();
    }

    private com.yy.hiidostatis.provider.b Y(Context r3, com.yy.hiidostatis.api.h r4, com.yy.hiidostatis.api.f r5) {
        String r0 = r4.b();
        if (n.c(r0) == false) goto L6;
        com.yy.hiidostatis.inner.util.a.s(r3, "HIIDO_APPKEY");
    L6:
        if (n.c(r0) == false) goto L9;
        return null;
    L9:
        com.yy.hiidostatis.provider.b r6 = com.yy.hiidostatis.provider.c.b(r3, r0);
        r6.D(r4.d());
        r6.t(r4.a());
        r6.D(r4.d());
        r6.w(r4.c());
        r6.y(HiidoSDK.o().n().c());
        r6.v(HiidoSDK.o().n().a());
        r6.z(HiidoSDK.o().n().f);
        r6.x(HiidoSDK.o().n().e());
        r6.v(HiidoSDK.o().n().a());
        r6.C(r5);
        r6.A(HiidoSDK.o().n().f());
        return r6;
    }

    private void a0(String r3, HiidoSDK.PageActionReportOption r4) {
        com.yy.hiidostatis.inner.util.l.d().c(new j(this, r3, r4));
    }

    private void b0(boolean r3) {
        if (this.c != null) goto L6;
        com.yy.hiidostatis.inner.util.log.c.c(this, "No context, cannot do quit things properly, data lost.", new Object[0]);
        return;
    L6:
        com.yy.hiidostatis.inner.util.b r0 = this.e;
        if (r0 == null) goto L9;
        r0.d();
    L9:
        this.f = null;
        TrafficMonitor.instance.end();
        com.yy.hiidostatis.defs.controller.b.C1012b r1 = d0();
        if (r1 == null) goto L12;
        r1.j(false, r3);
    L13:
        this.i.x();
        com.yy.hiidostatis.inner.e.a(U(), r3);
        if (r3 == true) goto L16;
        return;
    L16:
        if (U() == null) goto L18;
        com.yy.hiidostatis.inner.e.h(U(), 1800000L);
    L18:
        com.yy.hiidostatis.inner.util.l.d().a(new a(this));
        return;
    L12:
        com.yy.hiidostatis.inner.util.log.c.c(this, "No behavior reporter to report app action, sdk not initialized.", new Object[0]);
        goto L13
    }

    private void c0(long r3, String r5) {
        com.yy.hiidostatis.inner.util.l.d().c(new i(this, r5, r3));
    }

    private com.yy.hiidostatis.defs.controller.b.C1012b d0() {
        com.yy.hiidostatis.defs.controller.b r0 = this.k;
        if (r0 != null) goto L5;
        monitor-enter(this);
        com.yy.hiidostatis.defs.controller.b r1 = this.k;     // Catch: Throwable -> L13
        if (r1 != null) goto L10;
        com.yy.hiidostatis.defs.controller.b.C1012b r2 = null;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
        return r2;
    L10:
        r2 = r1.u();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L5:
        return r0.u();
    }

    private void e0(boolean r7) {
    L17:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "quitApp exception =%s", new Object[]{th});
        return;
    L4:
        if (this.a != 1) goto L22;
        com.yy.hiidostatis.defs.controller.b.c r2 = W();     // Catch: Throwable -> L17
        if (r2 != null) goto L8;
    L15:
        this.r.k();     // Catch: Throwable -> L17
        b0(r7);     // Catch: Throwable -> L17
        this.a = 2;     // Catch: Throwable -> L17
        com.yy.hiidostatis.inner.util.log.c.n(this, "app quit. it is one appa finish. isNormal quit is [%b]。", new Object[]{Boolean.valueOf(r7)});     // Catch: Throwable -> L17
        return;
    L8:
        if (r7 == true) goto L11;
        r2.e(null, null);     // Catch: Throwable -> L17
        y = false;     // Catch: Throwable -> L17
    L11:
        if (this.g != null) goto L13;
        long r4 = 0;
    L14:
        r2.d(r4, null, true);     // Catch: Throwable -> L17
        goto L15
    L13:
        r4 = this.g.a();     // Catch: Throwable -> L17
        goto L14
    }

    private void f0(Context r4, long r5, DoStage r7) {
        this.i.t(r5, r7);     // Catch: Throwable -> L5
        com.yy.hiidostatis.inner.util.log.c.m(this, "report heart beat for %d", new Object[]{Long.valueOf(r5)});     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "report heart beat for %d.exception=%s", new Object[]{Long.valueOf(r5), th});
    }

    private void g0(Context r5, com.yy.hiidostatis.api.f r6) {
        TrafficMonitor r1 = TrafficMonitor.instance;     // Catch: Throwable -> L5
        r1.init(this.c);     // Catch: Throwable -> L5
        r1.start();     // Catch: Throwable -> L5
        ScreenMonitor.instance.reset();     // Catch: Throwable -> L5
        this.m.b(r5);     // Catch: Throwable -> L5
        this.i.y();     // Catch: Throwable -> L5
        S().o();     // Catch: Throwable -> L5
        j0(r5);     // Catch: Throwable -> L5
        f0(r5, r6.a(), DoStage.LAUNCH);     // Catch: Throwable -> L5
        h0(r5, r6.a());     // Catch: Throwable -> L5
        this.o.f(r5, r6.a());     // Catch: Throwable -> L5
        this.q.l(r5);     // Catch: Throwable -> L5
        this.l.e(r5, r6.a());     // Catch: Throwable -> L5
        l0();     // Catch: Throwable -> L5
        com.yy.hiidostatis.inner.e.g(r5);     // Catch: Throwable -> L5
        com.yy.hiidostatis.inner.e.i(r5);     // Catch: Throwable -> L5
        DataTrack.instance.triggerTrack(true);     // Catch: Throwable -> L5
        com.yy.hiidostatis.inner.util.log.a.C(this.c, new h(this));     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "reportOnAppStartLaunch exception =%s", new Object[]{th});
    }

    private void h0(Context r3, long r4) {
        int r0 = this.a;     // Catch: Throwable -> L11
        if (r0 != (-1)) goto L6;
    L9:
        this.i.H(r4);     // Catch: Throwable -> L11
        com.yy.hiidostatis.inner.util.log.c.m(this, "reportRun call", new Object[0]);     // Catch: Throwable -> L11
    L14:
        return;
    L6:
        if (r0 == 2) goto L9;
        com.yy.hiidostatis.inner.util.log.c.y(this, "reportRun has been called, one launch only one call!", new Object[0]);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "reportRun exception=%s", new Object[]{th});
    }

    private void i0(Uri r10) {
        if (r10 != null) goto L5;
        return;
    L5:
        if (R() == true) goto L13;
        return;
    L13:
        String r2 = r10.getScheme();     // Catch: Throwable -> L10
        String r3 = r10.getHost();     // Catch: Throwable -> L10
        int r4 = r10.getPort();     // Catch: Throwable -> L10
        String r5 = r10.getPath();     // Catch: Throwable -> L10
        String r6 = r10.getQuery();     // Catch: Throwable -> L10
        com.yy.hiidostatis.inner.util.log.c.m(this, "URL SCHEME:%s://%s:%d/%s?%s", new Object[]{r2, r3, Integer.valueOf(r4), r5, r6});     // Catch: Throwable -> L10
        this.i.M(r2, r3, r4, r5, r6);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
    }

    private void j0(Context r2) {
        Context r3 = V(r2);
        if (r3 != null) goto L5;
    L12:
        com.yy.hiidostatis.inner.util.log.c.c(this, "Input context is null,sdk is not init?", new Object[0]);
        return;
    L5:
        if (this.n == null) goto L12;
        if (R() == true) goto L10;
        return;
    L10:
        this.n.a(r3);
    }

    private void k0() {
        if (this.j.q() == true) goto L5;
        return;
    L5:
        if (this.p == null) goto L8;
        com.yy.hiidostatis.inner.util.log.c.y(this, "crash monitor has been started.", new Object[0]);
        return;
    L8:
        com.yy.hiidostatis.defs.controller.d r0 = new com.yy.hiidostatis.defs.controller.d(U(), this.i, this.g, new C1010c(this));
        this.p = r0;
        r0.h();
    }

    private void l0() {
        if (this.f == null) goto L6;
        com.yy.hiidostatis.inner.util.log.c.y(this, "heart beat as for mbsdkdo has been started.", new Object[0]);
        return;
    L6:
        b r0 = new b(this);
        this.f = r0;
        this.e.b(r0);
        com.yy.hiidostatis.inner.util.b r1 = this.e;
        r1.c(r1.a());
        com.yy.hiidostatis.inner.util.log.c.m(this, "start heart beat invoker for mbsdkdo.", new Object[0]);
    }

    static /* synthetic */ void t(c r0) {
        r0.Q();
    }

    static /* synthetic */ k u(c r0) {
        return r0.h;
    }

    static /* synthetic */ int v(c r0) {
        return r0.a;
    }

    static /* synthetic */ int w(c r0, int r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiidostatis.api.f x(c r0) {
        return r0.g;
    }

    static /* synthetic */ void y(c r0, Context r1, com.yy.hiidostatis.api.f r2) {
        r0.g0(r1, r2);
    }

    static /* synthetic */ com.yy.hiidostatis.defs.controller.b.C1012b z(c r0) {
        return r0.S();
    }

    public void P(com.yy.hiidostatis.provider.b r13, com.yy.hiidostatis.api.f r14) {
        Application r0 = (Application) r13.d().getApplicationContext();
        this.c = r0;
        com.yy.hiidostatis.message.utils.a.h(r0);
        com.yy.hiidostatis.provider.a.a();
        com.yy.hiidostatis.message.log.a.q(r13.d());
        this.j = r13;
        if (r14 != null) goto L5;
        com.yy.hiidostatis.inner.util.log.c.a("the Input listener is null ,so get the default listener instead", new Object[0]);
        r14 = x;
    L5:
        this.g = r14;
        this.i = new com.yy.hiidostatis.defs.f(r13);
        this.v = (com.yy.hiidostatis.message.j) GlobalProvider.instance.get(com.yy.hiidostatis.message.j.class, r13);
        this.s = new com.yy.hiidostatis.defs.controller.j(this.i, this.c, this.g);
        k0();
        this.r = new com.yy.hiidostatis.defs.handler.a(this.c, r13.c(), r13.n(), r13.h(), r13.b(), HiidoSDK.o().n().a());
        com.yy.hiidostatis.inner.util.l.d().c(new e(this));
        r0.registerActivityLifecycleCallbacks(new f(this));
        B = true;
    }

    public Context U() {
        return this.j.d();
    }

    public void Z(String r2, HiidoSDK.PageActionReportOption r3) {
        if (this.u.a() == false) goto L5;
        return;
    L5:
        a0(r2, r3);
    }

    @Override // com.yy.hiidostatis.api.b
    public void a(int r14, String r15, long r16, String r18, Map<String, String> r19) {
        if (R() == true) goto L6;
        return;
    L6:
        if (this.r.f("DEFAULT_METRICS") == true) goto L8;
        this.r.d("DEFAULT_METRICS", HiidoSDK.o().n().n);
    L8:
        this.r.n("DEFAULT_METRICS", r14, r15, r16, r18, r19);
    }

    @Override // com.yy.hiidostatis.api.b
    public void b(String r2) {
        this.v.b(r2);
    }

    @Override // com.yy.hiidostatis.api.b
    public boolean c(String r2, String r3) {
        return this.v.c(r2, r3);
    }

    @Override // com.yy.hiidostatis.api.b
    public boolean d(String r2, Set<String> r3) {
        return this.v.d(r2, r3);
    }

    @Override // com.yy.hiidostatis.api.b
    public void e(int r13, String r14, String r15, long r16) {
        if (R() == true) goto L6;
        return;
    L6:
        if (this.r.f("DEFAULT_METRICS") == true) goto L8;
        this.r.d("DEFAULT_METRICS", HiidoSDK.o().n().n);
    L8:
        this.r.m("DEFAULT_METRICS", r13, r14, r15, r16);
    }

    @Override // com.yy.hiidostatis.api.b
    public boolean f(String r7, String r8, List<com.yy.hiidostatis.message.module.sessionreport.e> r9, Map<String, String> r10, Map<String, String> r11) {
        return this.v.f(r7, r8, r9, r10, r11);
    }

    @Override // com.yy.hiidostatis.api.b
    public void g(String r7, String r8, long r9, Map<String, Long> r11) {
        this.v.g(r7, r8, r9, r11);
    }

    @Override // com.yy.hiidostatis.api.b
    public void h(Activity r2, HiidoSDK.PageActionReportOption r3) {
        if (this.u.a() == false) goto L5;
        return;
    L5:
        Z(X(r2), r3);
    }

    @Override // com.yy.hiidostatis.api.b
    public void i(String r3, StatisContent r4) {
        if (R() == true) goto L5;
        return;
    L5:
        this.i.L(r3, r4, true, true);
    }

    @Override // com.yy.hiidostatis.api.b
    public void j(long r3) {
        if (R() == true) goto L5;
        return;
    L5:
        this.i.F(r3);
        if (this.a != 1) goto L9;
        this.i.t(r3, DoStage.LOGIN);
        return;
    }

    @Override // com.yy.hiidostatis.api.b
    public void k(Context r2, com.yy.hiidostatis.api.h r3, com.yy.hiidostatis.api.f r4) {
        if (B == false) goto L6;
        com.yy.hiidostatis.inner.util.log.c.y(this, "sdk only be init once", new Object[0]);
        return;
    L6:
        this.j = Y(r2, r3, r4);
        if (this.j != null) goto L9;
        return;
    L9:
        P(this.j, r4);
    }

    @Override // com.yy.hiidostatis.api.b
    public void l(String r4) {
        if (R() == true) goto L5;
        return;
    L5:
        this.i.C(r4);
        if (this.a != 1) goto L13;
        Context r5 = this.c;
        if (this.g != null) goto L10;
        long r0 = 0;
    L11:
        f0(r5, r0, DoStage.Appsflyer);
        return;
    L10:
        r0 = this.g.a();
        goto L11
    }

    @Override // com.yy.hiidostatis.api.b
    public void m(String r4) {
        if (R() == true) goto L5;
        return;
    L5:
        this.i.G(this.g.a(), r4);
    }

    @Override // com.yy.hiidostatis.api.b
    public void n(long r2, String r4) {
        if (this.u.a() == false) goto L5;
        return;
    L5:
        c0(r2, r4);
    }

    @Override // com.yy.hiidostatis.api.b
    public void o(String r3, StatisContent r4) {
        if (R() == true) goto L5;
        return;
    L5:
        this.i.m(r3, r4, true, true);
    }

    @Override // com.yy.hiidostatis.api.b
    public void p(com.yy.hiidostatis.defs.listener.d r2) {
        if (R() == true) goto L5;
        return;
    L5:
        this.i.w(r2);
    }

    @Override // com.yy.hiidostatis.api.b
    public com.yy.hiidostatis.api.f q() {
        return this.g;
    }

    @Override // com.yy.hiidostatis.api.b
    public String r() {
        return this.j.c();
    }

    @Override // com.yy.hiidostatis.api.b
    public void s(long r2, Activity r4) {
        if (this.u.a() == false) goto L5;
        return;
    L5:
        n(r2, X(r4));
    }
}
