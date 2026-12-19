package com.yy.appbase.service;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class ServiceManagerProxy {
    private static final ArrayList<com.yy.base.callback.a<c0>> a = null;
    private static volatile a b;

    public interface a {
        c0 getServiceManager();
    }

    static {
        a = new ArrayList();
    }

    public ServiceManagerProxy() {
    }

    public static /* synthetic */ void a(com.yy.base.callback.a r0, a r1) {
        f(r0, r1);
    }

    public static void b(com.yy.base.callback.a<c0> r1) {
        if (b != null) goto L12;
        ArrayList<com.yy.base.callback.a<c0>> r0 = a;
        monitor-enter(r0);
        r0.add(r1);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L12:
        r1.onResponse(b.getServiceManager());
    }

    public static c0 c() {
        return d();
    }

    @Nullable
    public static c0 d() {
        if (b != null) goto L11;
        com.yy.base.logger.m.e("ServiceManagerProxy", new IllegalStateException("can not user serviceManager before init"));
        if (com.yy.base.g.f == true) goto L9;
        return null;
    L9:
        throw new IllegalStateException("can not user serviceManager before init");
    L11:
        return b.getServiceManager();
    }

    public static boolean e() {
        if (b != null) goto L5;
    L7:
        return false;
    L5:
        if (b.getServiceManager() == null) goto L7;
        return true;
    }

    private static /* synthetic */ void f(com.yy.base.callback.a r0, a r1) {
        r0.onResponse(r1.getServiceManager());
    }

    public static void g(final a r6) {
        b = r6;
        ArrayList<com.yy.base.callback.a<c0>> r0 = a;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList(r0);     // Catch: Throwable -> L11
        r0.clear();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        com.yy.base.logger.m.l("ServiceManagerProxy", "setCreator, run %d tasks", new Object[]{Integer.valueOf(r1.size())});
        Iterator r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        final com.yy.base.callback.a r3 = (com.yy.base.callback.a) r2.next();
        com.yy.base.taskexecutor.u.W(new m0(r3, r6));
        goto L8
    L10:
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public static <T extends com.hgrouter.service.b> T getService(Class<T> r1) {
        c0 r0 = d();
        if (r0 != null) goto L5;
        return null;
    L5:
        return (T) r0.U(r1);
    }
}
