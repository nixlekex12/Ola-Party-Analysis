package com.hgrouter.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.hgrouter.HgRouter;
import com.hgrouter.StartUpTiming;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class f {

    @NotNull
    public static final f a = null;

    @NotNull
    private static Set<? extends i> b;

    @NotNull
    private static List<Pair<StartUpTiming, a>> c;
    private static volatile boolean d;
    private static volatile boolean e;
    private static volatile boolean f;
    private static volatile boolean g;
    private static volatile boolean h;
    private static volatile boolean i;
    private static volatile boolean j;
    private static volatile boolean k;
    private static volatile boolean l;
    private static volatile boolean m;

    public interface a {
        @NotNull
        h a();
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(Integer.valueOf(((i) r2).getPriority()), Integer.valueOf(((i) r1).getPriority()));
        }
    }

    static {
        a = new f();
        b = new LinkedHashSet();
        c = new ArrayList();
    }

    private f() {
    }

    private static final void A() {
        com.yy.base.g.s = true;
        HgRouter.o("hgroute_app_startup_delay_10s", false, 2, null);
        z.i().l(y.a(com.yy.framework.core.e.l));
    }

    private final void B() {
        if (d == false) goto L5;
        return;
    L5:
        d = true;
        b = r.Z0(r.J0(b, new b()));
    }

    public static /* synthetic */ void a() {
        m();
    }

    public static /* synthetic */ void b() {
        A();
    }

    public static /* synthetic */ void c() {
        y();
    }

    public static /* synthetic */ void d() {
        x();
    }

    public static /* synthetic */ void e() {
        z();
    }

    private final void f() {
        if (com.yy.base.f.o() == true) goto L6;
        com.yy.base.a.c("AppLifeCycleHelper", "AppLifeCycleHelper must run in main thread", new Object[0]);
        return;
    }

    private final List<i> g(StartUpTiming r7) {
        if ((!c.isEmpty()) == false) goto L19;
        List<Pair<StartUpTiming, a>> r0 = c;
        ArrayList r2 = new ArrayList();
        Iterator<T> r1 = r0.iterator();
    L5:
        boolean r4 = false;
        if (r1.hasNext() == false) goto L12;
        Object r3 = r1.next();
        if (((Pair) r3).getFirst() != r7) goto L10;
        r4 = true;
    L10:
        if (r4 == false) goto L5;
        r2.add(r3);
        goto L5
    L12:
        ArrayList r5 = new ArrayList(r.w(r2, 10));
        Iterator r6 = r2.iterator();
    L14:
        if (r6.hasNext() == false) goto L17;
        r5.add(((a) ((Pair) r6.next()).getSecond()).a());
        goto L14
    L17:
        if ((true ^ r5.isEmpty()) == false) goto L27;
        com.yy.base.a.l("AppLifeCycleHelper", "extractAppLifeCycleFromCreator newAppLifeCycles size = " + r5.size() + ", timing = " + r7, new Object[0]);
        return r5;
    L27:
        return r5;
    L19:
        return null;
    }

    private static final void m() {
        c.clear();
    }

    private final void s(boolean r6) {
        f();
        com.yy.base.a.l("AppLifeCycleHelper", "onForegroundChanged", new Object[0]);
        B();
        Iterator<T> r1 = b.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        i r3 = (i) r1.next();
        r3.onForegroundChanged(r6);
        com.yy.base.a.l("AppLifeCycleHelper", r3.name() + " onForegroundChanged ", new Object[0]);
        goto L4
    }

    @JvmStatic
    public static final void u(@NotNull i r1) {
        Intrinsics.checkNotNullParameter(r1, "appLifeCycle");
        if ((r1 instanceof h) == true) goto L6;
        com.yy.base.a.f("AppLifeCycleHelper", r1.getClass().getName() + " must extends DefaultAppLifeCycle");
        return;
    L6:
        b = s0.k(b, r1);
    }

    @JvmStatic
    public static final void v(@NotNull StartUpTiming r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "startUpTiming");
        Intrinsics.checkNotNullParameter(r3, "appLifeCycleCreator");
        c.add(new Pair(r2, r3));
    }

    @JvmStatic
    public static final void w() {
        if (com.yy.base.g.o == false) goto L6;
        com.yy.base.a.q("HgRouter", "reportAppFullLaunch has run", new Object[0]);
        return;
    L6:
        com.yy.base.g.o = true;
        HgRouter.o("hgroute_app_startup", false, 2, null);
        z.i().l(y.a(com.yy.framework.core.e.h));
        com.yy.base.f.h(1000, new com.hgrouter.lifecycle.a());
        com.yy.base.f.h(3000, new com.hgrouter.lifecycle.b());
        com.yy.base.f.h(5000, new c());
        com.yy.base.f.h(10000, new d());
    }

    private static final void x() {
        com.yy.base.g.p = true;
        HgRouter.o("hgroute_app_startup_delay_1s", false, 2, null);
        z.i().l(y.a(com.yy.framework.core.e.i));
    }

    private static final void y() {
        com.yy.base.g.q = true;
        HgRouter.o("hgroute_app_startup_delay_3s", false, 2, null);
        z.i().l(y.a(com.yy.framework.core.e.j));
    }

    private static final void z() {
        com.yy.base.g.r = true;
        HgRouter.o("hgroute_app_startup_delay_5s", false, 2, null);
        z.i().l(y.a(com.yy.framework.core.e.k));
    }

    public final void h() {
        s(false);
    }

    public final void i() {
        f();
        if (e == false) goto L6;
        com.yy.base.a.q("AppLifeCycleHelper", "onAppCreate has run", new Object[0]);
        return;
    L6:
        List<i> r0 = g(StartUpTiming.ON_APP_CREATE);
        if (r0 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == false) goto L14;
        b = s0.j(b, r0);
    L14:
        com.yy.base.a.l("AppLifeCycleHelper", "onAppCreate", new Object[0]);
        B();
        Iterator<T> r1 = b.iterator();
    L16:
        if (r1.hasNext() == false) goto L18;
        i r5 = (i) r1.next();
        com.hgrouter.stat.a.b(r5.name() + ".onAppCreate");
        Context r6 = com.yy.base.g.b;
        Intrinsics.f(r6, "null cannot be cast to non-null type android.app.Application");
        r5.onAppCreateInner((Application) r6);
        com.hgrouter.stat.a.a(r5.name() + ".onAppCreate");
        com.yy.base.a.l("AppLifeCycleHelper", r5.name() + " onAppCreate ", new Object[0]);
        goto L16
    L18:
        e = true;
        return;
    L9:
        if ((!r0.isEmpty()) != true) goto L11;
        r4 = true;
        goto L12
    }

    public final void j() {
        f();
        if (f == false) goto L6;
        com.yy.base.a.q("AppLifeCycleHelper", "onAppDestroy has run", new Object[0]);
        return;
    L6:
        com.yy.base.a.l("AppLifeCycleHelper", "onAppDestroy", new Object[0]);
        B();
        Iterator<T> r0 = b.iterator();
    L8:
        if (r0.hasNext() == false) goto L10;
        i r3 = (i) r0.next();
        r3.onAppDestroyInner();
        com.yy.base.a.l("AppLifeCycleHelper", r3.name() + " onAppDestroy ", new Object[0]);
        goto L8
    L10:
        f = true;
    }

    public final void k() {
        s(true);
    }

    public final void l() {
        f();
        if (g == false) goto L6;
        com.yy.base.a.q("AppLifeCycleHelper", "onAppStartup has run", new Object[0]);
        return;
    L6:
        com.yy.base.a.l("AppLifeCycleHelper", "onAppStartup", new Object[0]);
        List<i> r0 = g(StartUpTiming.ON_APP_STARTUP);
        if (r0 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == false) goto L14;
        b = s0.j(b, r0);
    L14:
        B();
        Iterator<T> r1 = b.iterator();
    L16:
        if (r1.hasNext() == false) goto L18;
        i r5 = (i) r1.next();
        r5.onAppStartupInner();
        com.yy.base.a.l("AppLifeCycleHelper", r5.name() + " onAppStartup ", new Object[0]);
        goto L16
    L18:
        g = true;
        return;
    L9:
        if ((!r0.isEmpty()) != true) goto L11;
        r4 = true;
        goto L12
    }

    public final void n() {
        f();
        if (m == false) goto L6;
        com.yy.base.a.q("AppLifeCycleHelper", "onAppStartupDelay10s has run", new Object[0]);
        return;
    L6:
        com.yy.base.a.l("AppLifeCycleHelper", "onAppStartupDelay10s", new Object[0]);
        List<i> r0 = g(StartUpTiming.ON_APP_STARTUP_DELAY10S);
        if (r0 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == false) goto L14;
        b = s0.j(b, r0);
    L14:
        B();
        Iterator<T> r1 = b.iterator();
    L16:
        if (r1.hasNext() == false) goto L18;
        i r5 = (i) r1.next();
        r5.onAppStartupDelay10sInner();
        com.yy.base.a.l("AppLifeCycleHelper", r5.name() + " onAppStartupDelay10s ", new Object[0]);
        goto L16
    L18:
        m = true;
        com.yy.base.f.l(new e(), 3000);
        return;
    L9:
        if ((!r0.isEmpty()) != true) goto L11;
        r4 = true;
        goto L12
    }

    public final void o() {
        f();
        if (j == false) goto L6;
        com.yy.base.a.q("AppLifeCycleHelper", "onAppStartupDelay1s has run", new Object[0]);
        return;
    L6:
        com.yy.base.a.l("AppLifeCycleHelper", "onAppStartupDelay1s", new Object[0]);
        List<i> r0 = g(StartUpTiming.ON_APP_STARTUP_DELAY1S);
        if (r0 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == false) goto L14;
        b = s0.j(b, r0);
    L14:
        B();
        Iterator<T> r1 = b.iterator();
    L16:
        if (r1.hasNext() == false) goto L18;
        i r5 = (i) r1.next();
        r5.onAppStartupDelay1sInner();
        com.yy.base.a.l("AppLifeCycleHelper", r5.name() + " onAppStartupDelay1s ", new Object[0]);
        goto L16
    L18:
        j = true;
        return;
    L9:
        if ((!r0.isEmpty()) != true) goto L11;
        r4 = true;
        goto L12
    }

    public final void p() {
        f();
        if (k == false) goto L6;
        com.yy.base.a.q("AppLifeCycleHelper", "onAppStartupDelay3s has run", new Object[0]);
        return;
    L6:
        com.yy.base.a.l("AppLifeCycleHelper", "onAppStartupDelay3s", new Object[0]);
        List<i> r0 = g(StartUpTiming.ON_APP_STARTUP_DELAY3S);
        if (r0 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == false) goto L14;
        b = s0.j(b, r0);
    L14:
        B();
        Iterator<T> r1 = b.iterator();
    L16:
        if (r1.hasNext() == false) goto L18;
        i r5 = (i) r1.next();
        r5.onAppStartupDelay3sInner();
        com.yy.base.a.l("AppLifeCycleHelper", r5.name() + " onAppStartupDelay3s ", new Object[0]);
        goto L16
    L18:
        k = true;
        return;
    L9:
        if ((!r0.isEmpty()) != true) goto L11;
        r4 = true;
        goto L12
    }

    public final void q() {
        f();
        if (l == false) goto L6;
        com.yy.base.a.q("AppLifeCycleHelper", "onAppStartupDelay5s has run", new Object[0]);
        return;
    L6:
        com.yy.base.a.l("AppLifeCycleHelper", "onAppStartupDelay5s", new Object[0]);
        List<i> r0 = g(StartUpTiming.ON_APP_STARTUP_DELAY5S);
        if (r0 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == false) goto L14;
        b = s0.j(b, r0);
    L14:
        B();
        Iterator<T> r1 = b.iterator();
    L16:
        if (r1.hasNext() == false) goto L18;
        i r5 = (i) r1.next();
        r5.onAppStartupDelay5sInner();
        com.yy.base.a.l("AppLifeCycleHelper", r5.name() + " onAppStartupDelay5s ", new Object[0]);
        goto L16
    L18:
        l = true;
        return;
    L9:
        if ((!r0.isEmpty()) != true) goto L11;
        r4 = true;
        goto L12
    }

    public final void r() {
        f();
        if (i == false) goto L6;
        com.yy.base.a.q("AppLifeCycleHelper", "onBeforeMainActivityCreate has run", new Object[0]);
        return;
    L6:
        com.yy.base.a.l("AppLifeCycleHelper", "onBeforeMainActivityCreate", new Object[0]);
        List<i> r0 = g(StartUpTiming.ON_BEFORE_MAIN_ACTIVITY_CREATE);
        if (r0 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == false) goto L14;
        b = s0.j(b, r0);
    L14:
        B();
        Iterator<T> r1 = b.iterator();
    L16:
        if (r1.hasNext() == false) goto L18;
        i r5 = (i) r1.next();
        com.hgrouter.stat.a.b(r5.name() + ".onBeforeMainActivityCreate");
        Activity r6 = com.yy.base.g.c;
        Intrinsics.checkNotNullExpressionValue(r6, "sMainActivity");
        r5.onBeforeMainActivityCreateInner(r6);
        com.hgrouter.stat.a.a(r5.name() + ".onBeforeMainActivityCreate");
        com.yy.base.a.l("AppLifeCycleHelper", r5.name() + " onBeforeMainActivityCreate ", new Object[0]);
        goto L16
    L18:
        i = true;
        return;
    L9:
        if ((!r0.isEmpty()) != true) goto L11;
        r4 = true;
        goto L12
    }

    public final void t() {
        f();
        if (h == false) goto L6;
        com.yy.base.a.q("AppLifeCycleHelper", "onMainActivityCreate has run", new Object[0]);
        return;
    L6:
        com.yy.base.a.l("AppLifeCycleHelper", "onMainActivityCreate", new Object[0]);
        List<i> r0 = g(StartUpTiming.ON_MAIN_ACTIVITY_CREATE);
        if (r0 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == false) goto L14;
        b = s0.j(b, r0);
    L14:
        B();
        Iterator<T> r1 = b.iterator();
    L16:
        if (r1.hasNext() == false) goto L18;
        i r5 = (i) r1.next();
        com.hgrouter.stat.a.b(r5.name() + ".onMainActivityCreate");
        Activity r6 = com.yy.base.g.c;
        Intrinsics.checkNotNullExpressionValue(r6, "sMainActivity");
        r5.onMainActivityCreateInner(r6);
        com.hgrouter.stat.a.a(r5.name() + ".onMainActivityCreate");
        com.yy.base.a.l("AppLifeCycleHelper", r5.name() + " onMainActivityCreate ", new Object[0]);
        goto L16
    L18:
        h = true;
        return;
    L9:
        if ((!r0.isEmpty()) != true) goto L11;
        r4 = true;
        goto L12
    }
}
