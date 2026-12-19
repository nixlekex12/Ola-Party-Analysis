package com.yy.hiyo.home.base.startup;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.r0;
import com.yy.hiyo.game.service.IGameService;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class j {
    private com.yy.hiyo.home.base.startup.n a;
    private b b;
    private com.yy.base.startup.b c;
    private ArrayList<com.yy.base.startup.b.a> d;
    private ArrayList<com.yy.base.startup.b.a> e;
    private ArrayList<com.yy.base.startup.b.a> f;
    private ArrayList<com.yy.base.startup.b.a> g;
    private com.yy.hiyo.main.base.startup.a h;
    private Runnable i;

    class a implements Runnable {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (j.b(this.a).size() > 0) goto L5;
            return;
        L5:
            Iterator r0 = j.b(this.a).iterator();
        L7:
            if (r0.hasNext() == false) goto L9;
            com.yy.base.startup.b.a r1 = (com.yy.base.startup.b.a) r0.next();
            j.c(this.a).a(r1);
            goto L7
        }
    }

    public interface b {
        void cn();

        Activity getActivity();

        void he();

        void jE();

        void onFinished();
    }

    private class c extends f {
        final /* synthetic */ j b;

        private c(j r1) {
            this.b = r1;
            super(null);
        }

        /* synthetic */ c(j r1, a r2) {
            this(r1);
        }

        @Override // com.yy.base.startup.b.a
        public void a() {
            j.d(this.b).cn();
            com.yy.appbase.useractionstat.a.d();
        }

        @Override // com.yy.base.startup.b.a
        public String b() {
            return "InitBaseEnv";
        }

        @Override // com.yy.base.startup.b.a
        protected boolean c() {
            return true;
        }
    }

    private class d extends f {
        final /* synthetic */ j b;

        private d(j r1) {
            this.b = r1;
            super(null);
        }

        /* synthetic */ d(j r1, a r2) {
            this(r1);
        }

        @Override // com.yy.base.startup.b.a
        public void a() {
            com.yy.appbase.useractionstat.a.i();
            j.d(this.b).he();
            com.yy.appbase.useractionstat.a.j();
        }

        @Override // com.yy.base.startup.b.a
        public String b() {
            return "InitServicesEnv";
        }

        @Override // com.yy.base.startup.b.a
        protected boolean c() {
            return true;
        }
    }

    private class e extends f {
        final /* synthetic */ j b;

        private e(j r1) {
            this.b = r1;
            super(null);
        }

        /* synthetic */ e(j r1, a r2) {
            this(r1);
        }

        @Override // com.yy.base.startup.b.a
        public void a() {
            new com.yy.hiyo.app.startup.b().a();
        }

        @Override // com.yy.base.startup.b.a
        public String b() {
            return "InitUtils";
        }
    }

    private static abstract class f extends com.yy.base.startup.b.a {
        private f() {
        }

        /* synthetic */ f(a r1) {
            this();
        }

        @Override // com.yy.base.startup.b.a, java.lang.Runnable
        public final void run() {
            super.run();
            com.yy.base.timing.b.a("startup", b());
        }
    }

    private class g extends f {
        final /* synthetic */ j b;

        private g(j r1) {
            this.b = r1;
            super(null);
        }

        /* synthetic */ g(j r1, a r2) {
            this(r1);
        }

        @Override // com.yy.base.startup.b.a
        public void a() {
            j.d(this.b).jE();
        }

        @Override // com.yy.base.startup.b.a
        public String b() {
            return "ShowSplash";
        }

        @Override // com.yy.base.startup.b.a
        protected boolean c() {
            return true;
        }
    }

    private class h extends f {
        final /* synthetic */ j b;

        private h(j r1) {
            this.b = r1;
            super(null);
        }

        /* synthetic */ h(j r1, a r2) {
            this(r1);
        }

        @Override // com.yy.base.startup.b.a
        public void a() {
            if (com.yy.base.env.l.D() == false) goto L5;
            return;
        L5:
            StartUpBridgeHelper r0 = StartUpBridgeHelper.a;
            r0.b().onAudienceInit();
            r0.b().fbSdkInitialize((Application) com.yy.base.g.b);
        }

        @Override // com.yy.base.startup.b.a
        public String b() {
            return "StepAudience";
        }
    }

    private class i extends f {
        final /* synthetic */ j b;

        private i(j r1) {
            this.b = r1;
            super(null);
        }

        /* synthetic */ i(j r1, a r2) {
            this(r1);
        }

        @Override // com.yy.base.startup.b.a
        public void a() {
            if (com.yy.base.env.l.D() == false) goto L5;
            return;
        L5:
            u.q(new com.yy.hiyo.home.base.startup.k());
        }

        @Override // com.yy.base.startup.b.a
        public String b() {
            return "StepInitCrash";
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.home.base.startup.j$j, reason: collision with other inner class name */
    private class C1944j extends f {
        final /* synthetic */ j b;

        private C1944j(j r1) {
            this.b = r1;
            super(null);
        }

        /* synthetic */ C1944j(j r1, a r2) {
            this(r1);
        }

        @Override // com.yy.base.startup.b.a
        public void a() {
            downloader.b.E(new com.yy.hiyo.module.download.a());
        }

        @Override // com.yy.base.startup.b.a
        public String b() {
            return "StepInitDownload";
        }
    }

    private static class k extends f {

        class a implements Runnable {
            final /* synthetic */ k a;

            a(k r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.l("MyApplication", "packgename:%s, CurProcessName %s, sIsDebuggable %d, phoneType %d, Cpu arch: %s, Device: %s", new Object[]{com.yy.base.g.m, com.yy.base.g.n, Integer.valueOf(com.yy.base.g.f ? 1 : 0), Integer.valueOf(com.yy.base.g.a()), com.yy.base.utils.u.e(), Build.BRAND + "_" + Build.DEVICE});
                com.yy.base.logger.m.l("MyApplication", "network is connect %d type %d", new Object[]{Integer.valueOf(com.yy.base.utils.network.g.N(com.yy.base.g.b) ? 1 : 0), Integer.valueOf(com.yy.base.utils.network.g.G(com.yy.base.g.b))});
            }
        }

        private k() {
            super(null);
        }

        /* synthetic */ k(a r1) {
            this();
        }

        @Override // com.yy.base.startup.b.a
        public void a() {
            u.A().execute(new a(this), 10000);
        }

        @Override // com.yy.base.startup.b.a
        public String b() {
            return "StepLazyLog";
        }
    }

    private class l extends f {
        final /* synthetic */ j b;

        private l(j r1) {
            this.b = r1;
            super(null);
        }

        /* synthetic */ l(j r1, a r2) {
            this(r1);
        }

        public static /* synthetic */ void d() {
            e();
        }

        private static /* synthetic */ void e() {
            com.yy.hiyo.home.base.startup.c.d();
            if (com.yy.base.g.a() <= 2) goto L6;
            ((IGameService) ServiceManagerProxy.getService(IGameService.class)).X6();
            return;
        }

        @Override // com.yy.base.startup.b.a
        public void a() {
            if (com.yy.base.env.l.D() == false) goto L5;
            return;
        L5:
            u.q(new com.yy.hiyo.home.base.startup.l());
        }

        @Override // com.yy.base.startup.b.a
        public String b() {
            return "StepLoadCocosSo";
        }
    }

    private static class m extends f {
        private m() {
            super(null);
        }

        /* synthetic */ m(a r1) {
            this();
        }

        public static /* synthetic */ void d() {
            e();
        }

        private static /* synthetic */ void e() {
            r0.a(com.yy.base.g.b);
        }

        @Override // com.yy.base.startup.b.a
        public void a() {
            if (com.yy.base.env.l.D() == false) goto L5;
            return;
        L5:
            u.A().execute(new com.yy.hiyo.home.base.startup.m(), 8000);
        }

        @Override // com.yy.base.startup.b.a
        public String b() {
            return "StepAfterFinish";
        }
    }

    private class n extends f {
        final /* synthetic */ j b;

        private n(j r1) {
            this.b = r1;
            super(null);
        }

        /* synthetic */ n(j r1, a r2) {
            this(r1);
        }

        private void d() {
            StartUpBridgeHelper.a.b().onRequestHomepageData();
        }

        @Override // com.yy.base.startup.b.a
        public void a() {
            d();
        }

        @Override // com.yy.base.startup.b.a
        public String b() {
            return "StepRequestLiveNavData";
        }

        @Override // com.yy.base.startup.b.a
        protected boolean c() {
            return true;
        }
    }

    private class o extends f {
        final /* synthetic */ j b;

        private o(j r1) {
            this.b = r1;
            super(null);
        }

        /* synthetic */ o(j r1, a r2) {
            this(r1);
        }

        @Override // com.yy.base.startup.b.a
        public void a() {
            j.d(this.b).onFinished();
        }

        @Override // com.yy.base.startup.b.a
        public String b() {
            return "StepStartUpFinish";
        }

        @Override // com.yy.base.startup.b.a
        protected boolean c() {
            return true;
        }
    }

    private class p extends f {
        private final com.yy.appbase.e.c b;
        final /* synthetic */ j c;

        class a implements com.yy.location.d.c {
            final /* synthetic */ p a;

            /* JADX INFO: renamed from: com.yy.hiyo.home.base.startup.j$p$a$a, reason: collision with other inner class name */
            class C1945a implements com.yy.appbase.permission.helper.a {
                final /* synthetic */ com.yy.location.d.b a;
                final /* synthetic */ a b;

                C1945a(a r1, com.yy.location.d.b r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // com.yy.appbase.permission.helper.a
                public void a(@NonNull String[] r1) {
                    com.yy.location.d.b r2 = this.a;
                    if (r2 == null) goto L6;
                    r2.b();
                    return;
                }

                @Override // com.yy.appbase.permission.helper.a
                public void b(@NonNull String[] r1) {
                    com.yy.location.d.b r2 = this.a;
                    if (r2 == null) goto L6;
                    r2.a();
                    return;
                }
            }

            a(p r1) {
                this.a = r1;
            }

            @Override // com.yy.location.d.c
            public void a(com.yy.location.d.b r3) {
                com.yy.appbase.permission.helper.e.H(j.d(this.a.c).getActivity(), new C1945a(this, r3), false);
            }

            @Override // com.yy.location.d.c
            public boolean b() {
                return com.yy.appbase.permission.helper.e.v(j.d(this.a.c).getActivity());
            }
        }

        p(j r1, com.yy.appbase.e.c r2) {
            this.c = r1;
            super(null);
            this.b = r2;
        }

        private void d() {
            com.yy.location.d.k(new com.yy.location.inner.m());
            com.yy.location.d.l(new a(this));
        }

        private void e() {
            com.yy.appbase.e.j(this.b, j.d(this.c).getActivity());
        }

        @Override // com.yy.base.startup.b.a
        public void a() {
            if (com.yy.base.env.l.D() == false) goto L6;
            this.b.onFinished();
            return;
        L6:
            d1.u("hasstorageper", true);
            e();
            com.yy.base.env.j.h();
            d();
        }

        @Override // com.yy.base.startup.b.a
        public String b() {
            return "StepStorageCheck";
        }

        @Override // com.yy.base.startup.b.a
        protected boolean c() {
            return true;
        }
    }

    public j(b r4) {
        this.c = new com.yy.base.startup.b();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.i = new a(this);
        this.b = r4;
        this.h = com.yy.hiyo.app.u.b();
        a r1 = null;
        this.d.add(new e(this, r1));
        this.d.add(new c(this, r1));
        this.d.add(new g(this, r1));
        this.e.add(new i(this, r1));
        this.e.add(new p(this, new com.yy.hiyo.home.base.startup.i(this)));
        this.f.add(new d(this, r1));
        this.f.add(new n(this, r1));
        this.f.add(new C1944j(this, r1));
        this.f.add(new o(this, r1));
        this.g.add(new l(this, r1));
        this.g.add(new k(r1));
        this.g.add(new m(r1));
        this.g.add(new h(this, r1));
    }

    public static /* synthetic */ void a(j r0) {
        r0.k();
    }

    static /* synthetic */ ArrayList b(j r0) {
        return r0.g;
    }

    static /* synthetic */ com.yy.base.startup.b c(j r0) {
        return r0.c;
    }

    static /* synthetic */ b d(j r0) {
        return r0.b;
    }

    private /* synthetic */ void k() {
        if (com.yy.base.env.l.D() == false) goto L8;
        Iterator<com.yy.base.startup.b.a> r0 = this.f.iterator();
    L6:
        if (r0.hasNext() == false) goto L12;
        r0.next().run();
        goto L6
    L12:
        return;
    L8:
        Iterator<com.yy.base.startup.b.a> r1 = this.f.iterator();
    L10:
        if (r1.hasNext() == false) goto L15;
        com.yy.base.startup.b.a r2 = r1.next();
        this.c.a(r2);
        goto L10
    }

    private void r() {
        Iterator<com.yy.base.startup.b.a> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().run();
        goto L4
    }

    public void e() {
        this.h.afterEnvInit();
        this.h.ensureKvoModuleRegister();
    }

    public void f() {
        this.h.initModuleAfterStartup();
    }

    public void g() {
        this.h.initModuleAfterStartupFiveSecond();
    }

    public void h() {
        this.h.initModuleAfterStartupOneSecond();
    }

    public void i() {
        this.h.initModuleAfterStartupTenSecond();
    }

    public void j() {
        this.h.initModuleAfterStartupThreeSecond();
    }

    public void l(int r2, int r3, Intent r4) {
        this.h.onActivityResult(r2, r3, r4);
    }

    public void m(FragmentActivity r2) {
        this.h.onMainActivityCreate(r2);
    }

    public void n() {
        this.h.onMainActivityCreated();
    }

    public void o() {
        this.h.onMainActivityDestroy();
    }

    public void p() {
        if (com.yy.base.env.l.D() == false) goto L8;
        Iterator<com.yy.base.startup.b.a> r0 = this.e.iterator();
    L6:
        if (r0.hasNext() == false) goto L12;
        r0.next().run();
        goto L6
    L12:
        return;
    L8:
        Iterator<com.yy.base.startup.b.a> r1 = this.e.iterator();
    L10:
        if (r1.hasNext() == false) goto L15;
        com.yy.base.startup.b.a r2 = r1.next();
        this.c.a(r2);
        goto L10
    }

    public void q() {
        u.Z(this.i);
        com.yy.hiyo.home.base.startup.n r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        Runnable r1 = this.i;
        long r2 = 600;
    L8:
        u.X(r1, r2);
        return;
    L5:
        if (r0.a() == 1) goto L7;
        r1 = this.i;
        r2 = 200;
        goto L8
    }

    public void s(com.yy.hiyo.home.base.startup.n r3) {
        com.yy.base.timing.b.a("startup", "StartUpManager start");
        this.a = r3;
        r();
    }
}
