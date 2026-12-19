package com.yy.appbase.kvomodule;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class e {
    private static c0 a;
    private static m b;
    private static final Map<Class<? extends d>, d> c = null;
    private static final Map<Class<? extends d>, b> d = null;
    private static final List<d> e = null;
    private static volatile boolean f;
    private static volatile boolean g;
    private static ArrayList<a> h;

    public interface a {
        void a();
    }

    public interface b<Module extends d> {
        Module a();
    }

    static {
        c = new HashMap();
        d = new HashMap();
        e = new ArrayList();
        f = false;
        g = false;
        h = null;
    }

    public static void a(a r1) {
        e();
        if (r1 != null) goto L6;
        return;
    L6:
        if (o() == false) goto L9;
        r1.a();
        return;
    L9:
        if (h != null) goto L11;
        h = new ArrayList();
    L11:
        h.add(r1);
    }

    public static void b(Class<? extends d> r1, Object r2) {
        e();
        if (r1 != null) goto L5;
        return;
    L5:
        d r3 = i(r1);
        if (r3 == null) goto L11;
        Object r4 = r3.getData();
        if ((r4 instanceof com.yy.base.event.kvo.e) == false) goto L12;
        com.yy.base.event.kvo.a.c((com.yy.base.event.kvo.e) r4, r2);
        return;
    L12:
        return;
    }

    private static void c() {
        if (f == false) goto L5;
        return;
    L5:
        if (g.f == false) goto L10;
        com.yy.base.logger.m.d("KvoModuleManager", "checkInit fail", new Object[0]);
        throw new IllegalStateException("call init first");
    }

    private static void d() {
        if (g == false) goto L5;
        return;
    L5:
        if (g.f == false) goto L10;
        com.yy.base.logger.m.d("KvoModuleManager", "checkInitEnv fail", new Object[0]);
        throw new IllegalStateException("call initEnv first");
    }

    private static void e() {
        if (u.O() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("should call in UI thread");
    }

    public static void f() {
        monitor-enter(com.yy.appbase.kvomodule.module.c.class);
        ((com.yy.appbase.kvomodule.module.c) j(com.yy.appbase.kvomodule.module.c.class, false)).s(a, b);     // Catch: Throwable -> L8
        monitor-exit(com.yy.appbase.kvomodule.module.c.class);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static void g() {
        e();
        f = false;
        a = null;
        b = null;
        Iterator<d> r1 = c.values().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next().onDestroy();
        goto L4
    L6:
        c.clear();
        d.clear();
        List<d> r2 = e;
        monitor-enter(r2);
        r2.clear();     // Catch: Throwable -> L14
        monitor-exit(r2);     // Catch: Throwable -> L14
        ArrayList<a> r3 = h;
        if (r3 == null) goto L20;
        r3.clear();
        h = null;
        return;
    L20:
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private static void h(d r5) {
        List<d> r0 = e;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r0.contains(r5) == false) goto L7;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L7:
        if (l.E() == false) goto L10;
        com.yy.base.logger.m.d("KvoModuleManager", "ensureInitEnv module : %s", new Object[]{r5});     // Catch: Throwable -> L15
    L10:
        if (a != null) goto L12;
        a = ServiceManagerProxy.d();     // Catch: Throwable -> L15
    L12:
        r5.s(a, b);     // Catch: Throwable -> L15
        r0.add(r5);     // Catch: Throwable -> L15
        goto L13
    }

    public static <Module extends d> Module i(Class<Module> r1) {
        return (Module) j(r1, true);
    }

    private static <Module extends d> Module j(Class<Module> r4, boolean r5) {
        monitor-enter(r4);
        c();     // Catch: Throwable -> L27
        if (r5 == true) goto L6;
    L8:
        Map<Class<? extends d>, d> r6 = c;     // Catch: Throwable -> L27
        if (r6.containsKey(r4) == false) goto L15;
        d r0 = r6.get(r4);     // Catch: Throwable -> L27
        if (r0 == null) goto L15;
        h(r0);     // Catch: Throwable -> L27
        Module r1 = (Module) r0;     // Catch: Throwable -> L27
        monitor-exit(r4);     // Catch: Throwable -> L27
        return r1;
    L15:
        b r2 = d.get(r4);     // Catch: Throwable -> L27
        if (r2 == null) goto L20;
        Module r3 = (Module) r2.a();
        h(r3);     // Catch: Throwable -> L27
        r6.put((Class<? extends d>) r4, r3);     // Catch: Throwable -> L27
        monitor-exit(r4);     // Catch: Throwable -> L27
        return r3;
    L20:
        com.yy.base.logger.m.d("KvoModuleManager", "getModule fetcher is null: %s", new Object[]{r4});     // Catch: Throwable -> L27
        if (g.f == true) goto L26;
        monitor-exit(r4);     // Catch: Throwable -> L27
        return null;
    L26:
        throw new IllegalStateException(String.format("fetcher is null: %s , please call registerModule first", new Object[]{r4}));     // Catch: Throwable -> L27
    L6:
        if (r4 == com.yy.appbase.kvomodule.module.c.class) goto L8;
        d();     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    }

    public static com.yy.base.event.kvo.e k(Class<? extends d> r1) {
        d r2 = i(r1);
        if (r2 != null) goto L5;
        return null;
    L5:
        if ((r2 instanceof com.yy.appbase.kvomodule.b) == true) goto L7;
        return null;
    L7:
        return ((com.yy.appbase.kvomodule.b) r2).x0();
    }

    public static void l(c0 r3, m r4) {
        e();
        if (f == false) goto L6;
        com.yy.base.logger.m.l("KvoModuleManager", "KvoModuleManger has init ", new Object[0]);
        return;
    L6:
        a = r3;
        b = r4;
        com.yy.base.logger.m.l("KvoModuleManager", "KvoModuleManger init", new Object[0]);
        f = true;
    }

    public static void m() {
        e();
        c();
        if (g == false) goto L7;
        com.yy.base.logger.m.l("KvoModuleManager", "KvoModuleManger has initEnv ", new Object[0]);
        return;
    L7:
        if (a != null) goto L9;
    L19:
        g = true;
        ArrayList<a> r0 = h;
        if (r0 == null) goto L25;
        Iterator<a> r1 = r0.iterator();
    L23:
        if (r1.hasNext() == false) goto L32;
        r1.next().a();
        goto L23
    L32:
        return;
    L25:
        return;
    L9:
        if (b == null) goto L19;
        Iterator<Class<? extends d>> r2 = d.keySet().iterator();
    L12:
        if (r2.hasNext() == false) goto L19;
        d r4 = j(r2.next(), false);
        if (r4 == null) goto L12;
        if (l.E() == false) goto L18;
        com.yy.base.logger.m.l("KvoModuleManager", "initEnv:  %s", new Object[]{r4});
    L18:
        h(r4);
        goto L12
    }

    public static boolean n() {
        if (f == true) goto L5;
    L7:
        return false;
    L5:
        if (g == false) goto L7;
        return true;
    }

    public static boolean o() {
        return g;
    }

    public static <T extends d> void p(Class<T> r2, b<T> r3) {
        e();
        if (r2 == null) goto L9;
        if (r3 == null) goto L10;
        Map<Class<? extends d>, b> r0 = d;
        if (r0.containsKey(r2) == true) goto L11;
        r0.put(r2, r3);
        return;
    L11:
        return;
    L10:
        return;
    }
}
