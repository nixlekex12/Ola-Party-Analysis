package com.yy.hiyo.module.performancemonitor.perfcollect;

import android.app.Application;
import androidx.annotation.Nullable;
import com.opensource.svgaplayer.x;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.y0;
import com.yy.base.env.j;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.h0;
import com.yy.base.utils.t1;
import com.yy.base.utils.x1;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.applicationroute.i;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.module.performancemonitor.perfcollect.global.e;
import com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.f;
import com.yy.hiyo.module.performancemonitor.perfcollect.thread.ThreadMonitorBridge;
import com.yy.hiyo.proto.RPCManagerWrapper;
import com.yy.mobile.http.BaseNetwork;
import com.yy.yylite.commonbase.crash.CrashSdk;

/* JADX INFO: loaded from: classes8.dex */
public class c extends k {
    protected static volatile boolean g;
    private e a;
    private boolean b;
    private DefaultWindow.a c;
    private int d;
    private Runnable f;

    class a implements com.yy.appbase.unifyconfig.e<com.yy.appbase.unifyconfig.config.a> {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.unifyconfig.e
        public void le(@Nullable com.yy.appbase.unifyconfig.config.a r1) {
            c.vO(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.wO(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.c$c, reason: collision with other inner class name */
    class C2131c implements DefaultWindow.a {
        final /* synthetic */ c a;

        C2131c(c r1) {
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
        public void e(DefaultWindow r2) {
            c.xO(this.a, r2);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void f(DefaultWindow r2) {
            c.yO(this.a, r2);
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

    class d implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ c b;

        d(c r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.utils.memory.b.f(this.a);
        }
    }

    static {
    }

    public c(m r1) {
        super(r1);
    }

    private static void AO() {
        if (g.a() != 1) goto L6;
        h0 r0 = h0.a;
        r0.e(false);
        r0.f(false);
        r0.g(false);
        r0.h(false);
        r0.d(false);
        return;
    }

    private static void BO() {
        if (y0.k() <= 0) goto L5;
        x.a.f(y0.k());
        return;
    L5:
        x.a.e();
    }

    public static void CO() {
        com.yy.hiyo.module.performancemonitor.perfcollect.yytask.b.p();
        ThreadMonitorBridge.b();
    }

    private static /* synthetic */ String DO(String r0) {
        return r0;
    }

    private static /* synthetic */ String EO(String r1) {
        if (t1.g(r1) == true) goto L5;
        return r1;
    L5:
        return t1.o(r1);
    }

    private void FO(String r4) {
        Runnable r0 = this.f;
        if (r0 == null) goto L5;
        u.Y(r0);
        this.f = null;
    L5:
        d r1 = new d(this, r4);
        this.f = r1;
        u.X(r1, 10000);
    }

    private void GO() {
        if (this.c == null) goto L5;
        return;
    L5:
        C2131c r0 = new C2131c(this);
        this.c = r0;
        DefaultWindow.addGlobalMonitor(r0);
    }

    public static void HO(Application r1) {
        if (g == false) goto L5;
        return;
    L5:
        g = true;
        f.o(r1);
        com.yy.hiyo.module.performancemonitor.perfcollect.IO.a.b(r1);
        BO();
    }

    private void IO() {
        com.yy.hiyo.module.performancemonitor.perfcollect.ani.a.b();
        j.l();
        this.a.YO();
        i.Q();
        com.yy.hiyo.module.performancemonitor.perfcollect.IO.a.c();
        QO();
        x1.D();
        PO();
        CO();
        com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.d.d();
    }

    private void JO() {
        com.yy.base.logger.m.l("PerfCollecter", "onStartUpFinishedAfterThreeSecond!", new Object[0]);
        com.yy.hiyo.module.performancemonitor.perfcollect.MemOpt.a.b();
        f.p();
        z.i().p(com.yy.framework.core.e.o, this);
        z.i().p(com.yy.framework.core.e.e, this);
    }

    private void KO(AbstractWindow r4) {
        com.yy.base.logger.m.l("PerfCollecter", "pauseAllAni", new Object[0]);
        com.yy.hiyo.module.performancemonitor.perfcollect.ani.svga.a.n(r4);
    }

    private void LO(AbstractWindow r4) {
        com.yy.base.logger.m.l("PerfCollecter", "restartAllAni", new Object[0]);
        com.yy.hiyo.module.performancemonitor.perfcollect.ani.svga.a.r(r4);
    }

    private void NO() {
        if (com.yy.base.utils.g.e() == true) goto L6;
        boolean r0 = g.a;
        return;
    }

    public static void OO() {
        BaseNetwork.a r0 = new com.yy.hiyo.module.performancemonitor.perfcollect.a();
        if (com.yy.base.dynamicswitch.a.a().a() == false) goto L5;
        r0 = new com.yy.hiyo.module.performancemonitor.perfcollect.b();
    L5:
        BaseNetwork.o(r0);
    }

    private void PO() {
        if (ChannelDefine.a == false) goto L6;
        ChannelDefine.a = !d1.g("channellogswitch", false);
        return;
    }

    private void QO() {
        if (d1.g("cdndownloadusehttp", true) == true) goto L6;
        BaseNetwork.o(null);
        return;
    }

    private void onStartUpFinished() {
        this.a.onStartUpFinished();
        AO();
        PO();
        com.yy.hiyo.module.performancemonitor.perfcollect.IO.a.d();
        com.yy.hiyo.module.performancemonitor.perfcollect.crash.a.b();
        u.X(new b(this), 3000);
    }

    public static /* synthetic */ String tO(String r0) {
        return EO(r0);
    }

    public static /* synthetic */ String uO(String r0) {
        return DO(r0);
    }

    static /* synthetic */ void vO(c r0) {
        r0.IO();
    }

    static /* synthetic */ void wO(c r0) {
        r0.JO();
    }

    static /* synthetic */ void xO(c r0, AbstractWindow r1) {
        r0.LO(r1);
    }

    static /* synthetic */ void yO(c r0, AbstractWindow r1) {
        r0.KO(r1);
    }

    private void zO() {
        AbstractWindow r0 = getCurrentWindow();
        Object[] r1 = new Object[2];
        r1[0] = Boolean.valueOf(g.t);
        if (r0 == null) goto L5;
        String r2 = r0.getName();
    L6:
        r1[1] = r2;
        com.yy.base.logger.m.l("PerfCollecter", "handleForegroundChange:%b, curWindow:%s", r1);
        if (g.t == false) goto L10;
        if (r0 == null) goto L18;
        LO(r0);
        r0.onWindowRealVisible();
        return;
    L18:
        return;
    L10:
        if (r0 != null) goto L12;
        return;
    L12:
        if (com.yy.appbase.unifyconfig.config.opt.crash.a.f() == false) goto L15;
        KO(r0);
    L15:
        if (com.yy.appbase.unifyconfig.config.opt.crash.a.e() == false) goto L21;
        r0.onWindowInvisible();
        return;
    L21:
        return;
    L5:
        r2 = "";
        goto L6
    }

    public void MO() {
        if (this.b == false) goto L5;
        return;
    L5:
        this.b = true;
        this.a = new e(getEnvironment());
        com.yy.hiyo.module.performancemonitor.perfcollect.IO.a.a();
        com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.d.b();
        if (com.yy.base.utils.g.e() == false) goto L8;
        MO();
    L8:
        com.yy.hiyo.module.performancemonitor.perfcollect.ani.a.a();
        com.yy.hiyo.module.performancemonitor.perfcollect.generalmonitor.a.a();
        GO();
        if (g.o == true) goto L11;
        z.i().p(com.yy.framework.core.e.i, this);
    L12:
        this.a.cP();
        QO();
        x1.D();
        UnifyConfig.INSTANCE.registerListener(BssCode.PERFORMANCE_CONFIG, new a(this));
        com.yy.hiyo.module.performancemonitor.perfcollect.crash.a.a();
        com.yy.hiyo.module.performancemonitor.perfcollect.ImageLoad.a.e();
        com.yy.hiyo.module.performancemonitor.perfcollect.MemOpt.a.d();
        NO();
        return;
    L11:
        onStartUpFinished();
        goto L12
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r3) {
        if (r3 != null) goto L4;
    L6:
        if (r3 != null) goto L8;
    L10:
        if (r3 != null) goto L12;
        return;
    L12:
        if (r3.a != com.yy.framework.core.e.e) goto L18;
        zO();
        return;
    L18:
        return;
    L8:
        if (r3.a != com.yy.framework.core.e.o) goto L10;
        com.yy.base.logger.m.l("PerfCollecter", "on memory warning!", new Object[0]);
        RPCManagerWrapper.h0();
        this.d++;
        com.yy.hiyo.module.performancemonitor.perfcollect.ImageLoad.a.b();
        FO("onLowMemory");
        CrashSdk.INSTANCE.addExtend("TrimMemoryTimes", String.valueOf(this.d));
        com.yy.base.utils.b.j();
        return;
    L4:
        if (r3.a != com.yy.framework.core.e.i) goto L6;
        onStartUpFinished();
    }
}
