package com.yy.hiyo.app;

import android.app.Application;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.hgrouter.HgRouter;
import com.yy.hiyo.aab.DFMService;
import com.yy.hiyo.aab.IDFMService;
import com.yy.hiyo.home.base.startup.StartUpBridgeHelper;

/* JADX INFO: loaded from: classes5.dex */
public class u {
    private static Application a;
    private static com.yy.hiyo.core.register.a0 b;
    private static com.yy.framework.service.h c;
    private static a d;

    private static class a extends com.yy.framework.core.k {
        private com.yy.hiyo.main.base.startup.a a;

        public a(com.yy.framework.core.m r2) {
            super(r2);
            com.yy.hiyo.main.base.startup.a r3 = StartUpBridgeHelper.a.b();
            this.a = r3;
            r3.onModuleLoaderCreated(DFMService.c());
            registerMessage(com.yy.hiyo.main.msg.a.q);
            registerMessage(com.yy.hiyo.main.msg.a.r);
            registerMessage(com.yy.framework.core.d.ON_MSG_HANDLER_NOT_FIND);
        }

        static /* synthetic */ com.yy.hiyo.main.base.startup.a tO(a r0) {
            return r0.a;
        }

        @Override // com.yy.framework.core.b
        public Object handleMessageSync(Message r4) {
            int r0 = com.yy.hiyo.main.msg.a.q;
            int r1 = r4.what;
            if (r0 != r1) goto L10;
            com.yy.hiyo.main.base.startup.a r2 = this.a;
            Object r5 = r4.obj;
            if ((r5 instanceof Class) == false) goto L7;
            Class<?> r6 = (Class) r5;
        L8:
            r2.onServiceNotFind(r6);
        L15:
            return null;
        L7:
            r6 = null;
            goto L8
        L10:
            if (com.yy.hiyo.main.msg.a.r != r1) goto L13;
            this.a.initModuleDeforeStartup();
            goto L15
        L13:
            if (com.yy.framework.core.d.ON_MSG_HANDLER_NOT_FIND != r1) goto L15;
            this.a.onMsgHanderNotFind(r4.arg1);
            goto L15
        }
    }

    public static /* synthetic */ IDFMService a(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return d(r0, r1);
    }

    public static com.yy.hiyo.main.base.startup.a b() {
        return a.tO(d);
    }

    public static synchronized com.yy.framework.service.h c(Application r2) {
        monitor-enter(u.class);
        com.yy.framework.service.h r1 = c;     // Catch: Throwable -> L11
        if (r1 == null) goto L8;
        monitor-exit(u.class);
        return r1;
    L8:
        a = r2;     // Catch: Throwable -> L11
        b = new com.yy.hiyo.core.register.a0(((com.yy.framework.service.e) HgRouter.g(com.yy.framework.service.e.class)).et());     // Catch: Throwable -> L11
        f();     // Catch: Throwable -> L11
        b.d();     // Catch: Throwable -> L11
        c = (com.yy.framework.service.h) ((com.yy.framework.service.g) HgRouter.g(com.yy.framework.service.g.class)).getEnv();     // Catch: Throwable -> L11
        d = new a(c);     // Catch: Throwable -> L11
        com.yy.framework.service.h r3 = c;     // Catch: Throwable -> L11
        monitor-exit(u.class);
        return r3;
    L11:
        th = move-exception;
        throw th;
    }

    private static /* synthetic */ IDFMService d(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return DFMService.c();
    }

    public static synchronized void e(FragmentActivity r1) {
        monitor-enter(u.class);
        c(r1.getApplication());     // Catch: Throwable -> L7
        monitor-exit(u.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void f() {
        ServiceManager.v().a(IDFMService.class, new t());
    }

    public static void g() {
        b.p();
    }
}
