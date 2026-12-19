package com.yy.hiyo.app.startup;

import com.yy.appbase.kvomodule.e;
import com.yy.base.g;
import com.yy.framework.core.m;
import com.yy.hiyo.app.ServiceManager;
import com.yy.hiyo.home.base.startup.StartUpBridgeHelper;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static com.yy.hiyo.module.unifyconfig.b b;
    m a;

    public a(m r1) {
        this.a = r1;
    }

    private static synchronized void b(m r5) {
        monitor-enter(a.class);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (b == null) goto L9;
        monitor-exit(a.class);
        return;
    L9:
        if (g.f == false) goto L11;
        com.yy.base.logger.m.l("StepInitBaseEnv", "initBaseEnv start", new Object[0]);     // Catch: Throwable -> L16
    L11:
        b = new com.yy.hiyo.module.unifyconfig.b(r5);     // Catch: Throwable -> L16
        c(r5);     // Catch: Throwable -> L16
        ServiceManager.v().P();     // Catch: Throwable -> L16
        com.yy.appbase.useractionstat.a.d();     // Catch: Throwable -> L16
        if (g.f == false) goto L14;
        com.yy.base.logger.m.l("StepInitBaseEnv", "initBaseEnv end", new Object[0]);     // Catch: Throwable -> L16
    L14:
        monitor-exit(a.class);
    }

    private static void c(m r4) {
        com.yy.base.logger.m.l("StepInitBaseEnv", "init kvo module", new Object[0]);
        StartUpBridgeHelper.a.b().onBeforeInitKvoModule();
        e.l(ServiceManager.v(), r4);
        com.yy.base.logger.m.l("StepInitBaseEnv", "init kvo module finish", new Object[0]);
    }

    public void a() {
        b(this.a);
    }
}
