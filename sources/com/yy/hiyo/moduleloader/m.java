package com.yy.hiyo.moduleloader;

import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.c1;
import com.yy.base.utils.d1;
import com.yy.hiidostatis.api.StatisContent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements com.yy.hiyo.main.base.c {

    @NotNull
    private final com.yy.hiyo.main.base.b a;

    @NotNull
    private final f b;
    private final boolean c;
    private boolean d;
    private long e;

    public m(@NotNull com.yy.hiyo.main.base.b r4, @NotNull f r5) {
        Intrinsics.checkNotNullParameter(r4, "loaderManager");
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.a = r4;
        this.b = r5;
        if (com.yy.appbase.account.b.n() <= 0) goto L5;
        boolean r6 = true;
    L6:
        this.d = r6;
        return;
    L5:
        r6 = false;
        goto L6
    }

    public static /* synthetic */ void a(RuntimeException r0) {
        n(r0);
    }

    public static /* synthetic */ void b(RuntimeException r0) {
        e(r0);
    }

    public static /* synthetic */ void c(RuntimeException r0) {
        g(r0);
    }

    private final void d(int r4, Class<?> r5) {
        if (com.yy.base.utils.g.e() == true) goto L5;
        return;
    L5:
        if (DeepLinkService.a.s() == null) goto L7;
        return;
    L7:
        if (this.b.a() == true) goto L17;
        StringBuilder r1 = new StringBuilder();
        r1.append("在基础服务和环境还未初始化完成，为啥使用了!!! ensureModuleLoadBy:");
        r1.append(r4);
        r1.append(",service:");
        if (r5 == null) goto L12;
        String r6 = r5.toString();
        if (r6 == null) goto L12;
    L13:
        r1.append(r6);
        final RuntimeException r0 = new RuntimeException(r1.toString());
        u.W(new j(r0));
        return;
    L12:
        r6 = "";
        goto L13
    }

    private static final void e(RuntimeException r1) {
        Intrinsics.checkNotNullParameter(r1, "$exception");
        throw r1;
    }

    private final void f(int r3, Class<?> r4) {
        if (com.yy.base.g.f == true) goto L5;
        return;
    L5:
        if (this.c == true) goto L7;
        return;
    L7:
        if (DeepLinkService.a.s() == null) goto L9;
        return;
    L9:
        if (com.yy.base.g.p == true) goto L18;
        if (r3 <= 0) goto L12;
        final RuntimeException r5 = new RuntimeException("msg " + r3 + " handler not finded!");
    L13:
        u.X(new l(r5), 100);
        return;
    L12:
        r5 = new RuntimeException("service " + r4 + " not finded!");
        goto L13
    }

    private static final void g(RuntimeException r1) {
        Intrinsics.checkNotNullParameter(r1, "$fException");
        throw r1;
    }

    private final synchronized void h(int r7, Class<?> r8) {
        monitor-enter(this);
    L62:
        th = move-exception;
        throw th;
    L4:
        if (this.b.b() == false) goto L13;
        Object[] r3 = new Object[2];     // Catch: Throwable -> L62
        r3[0] = Integer.valueOf(r7);     // Catch: Throwable -> L62
        if (r8 == null) goto L9;
        String r9 = r8.toString();     // Catch: Throwable -> L62
        if (r9 == null) goto L9;
    L10:
        r3[1] = r9;     // Catch: Throwable -> L62
        com.yy.base.logger.m.d("ModuleNotFoundHandle", "ensureModuleLoadBy:%d,service:%s", r3);     // Catch: Throwable -> L62
        monitor-exit(this);
        return;
    L9:
        r9 = "";
        goto L10
    L13:
        Object[] r4 = new Object[2];     // Catch: Throwable -> L62
        r4[0] = Integer.valueOf(r7);     // Catch: Throwable -> L62
        if (r8 == null) goto L17;
        String r2 = r8.toString();     // Catch: Throwable -> L62
        if (r2 == null) goto L17;
    L18:
        r4[1] = r2;     // Catch: Throwable -> L62
        com.yy.base.logger.m.w("ModuleNotFoundHandle", "ensureModuleLoadBy:%d,service:%s", r4);     // Catch: Throwable -> L62
        if (com.yy.base.env.l.F() == true) goto L21;
    L29:
        k(r8);     // Catch: Throwable -> L62
        d(r7, r8);     // Catch: Throwable -> L62
        this.a.afterEnvInit();     // Catch: Throwable -> L62
        if (i(r7, r8) == false) goto L34;
        m("AfterEnvInit", r7, r8);     // Catch: Throwable -> L62
        monitor-exit(this);
        return;
    L34:
        this.a.initModuleAfterStartup();     // Catch: Throwable -> L62
        if (i(r7, r8) == false) goto L39;
        m("Startup", r7, r8);     // Catch: Throwable -> L62
        monitor-exit(this);
        return;
    L39:
        this.a.initModuleAfterStartupOneSecond();     // Catch: Throwable -> L62
        if (i(r7, r8) == false) goto L44;
        m("StartupOneSecond", r7, r8);     // Catch: Throwable -> L62
        monitor-exit(this);
        return;
    L44:
        this.a.initModuleAfterStartupThreeSecond();     // Catch: Throwable -> L62
        if (i(r7, r8) == false) goto L49;
        m("StartupThreeSecond", r7, r8);     // Catch: Throwable -> L62
        monitor-exit(this);
        return;
    L49:
        this.a.initModuleAfterStartupFiveSecond();     // Catch: Throwable -> L62
        if (i(r7, r8) == false) goto L54;
        m("StartupFiveSecond", r7, r8);     // Catch: Throwable -> L62
        monitor-exit(this);
        return;
    L54:
        this.a.initModuleAfterStartupTenSecond();     // Catch: Throwable -> L62
        if (i(r7, r8) == false) goto L59;
        m("StartupTenSecond", r7, r8);     // Catch: Throwable -> L62
        monitor-exit(this);
        return;
    L59:
        f(r7, r8);     // Catch: Throwable -> L62
        monitor-exit(this);
        return;
    L21:
        if (com.yy.base.g.o == true) goto L29;
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L62
        r1.append("ensureModuleLoadBy:");     // Catch: Throwable -> L62
        r1.append(r7);     // Catch: Throwable -> L62
        r1.append(",service:");     // Catch: Throwable -> L62
        if (r8 == null) goto L26;
        String r10 = r8.toString();     // Catch: Throwable -> L62
        if (r10 == null) goto L26;
    L27:
        r1.append(r10);     // Catch: Throwable -> L62
        throw new RuntimeException(r1.toString());     // Catch: Throwable -> L62
    L26:
        r10 = "";
    L17:
        r2 = "";
        goto L18
    }

    private final synchronized boolean i(int r1, Class<?> r2) {
        monitor-enter(this);
        if (r1 <= 0) goto L5;
        boolean r3 = ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).r2(r1);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r3;
    L5:
        c0 r4 = ServiceManagerProxy.d();     // Catch: Throwable -> L8
        Intrinsics.e(r4);     // Catch: Throwable -> L8
        r3 = r4.b(r2);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    private final boolean j() {
        if (com.yy.base.utils.g.e() == false) goto L5;
    L19:
        return false;
    L5:
        if (com.yy.base.g.e == 1) goto L19;
        if (d1.g("server_not_found_enable_2", false) == false) goto L19;
        if (c1.d() == true) goto L13;
        com.yy.base.logger.m.l("ModuleNotFoundHandle", "statError：MetricSwitch Off", new Object[0]);
        return false;
    L13:
        long r3 = System.currentTimeMillis();
        long r5 = this.e;
        if (r5 > 0) goto L16;
    L17:
        this.e = System.currentTimeMillis();
        return true;
    L16:
        if ((r5 - r3) <= 5000) goto L19;
        goto L17
    }

    private final void l(Class<?> r4) {
        if (r4 == null) goto L12;
    L7:
        e = move-exception;
        com.yy.base.logger.m.e("ModuleNotFoundHandle", e);
        return;
    L4:
        if (j() == false) goto L13;
        StatisContent r0 = new StatisContent();     // Catch: Exception -> L7
        r0.h("act", "hagoperf");     // Catch: Exception -> L7
        r0.h("perftype", "module_loader_error");     // Catch: Exception -> L7
        r0.f("ifield", com.yy.base.g.e);     // Catch: Exception -> L7
        r0.h("sfield", r4.getName());     // Catch: Exception -> L7
        com.yy.yylite.commonbase.hiido.i.M(r0);     // Catch: Exception -> L7
        return;
    L13:
        return;
    }

    private final void m(String r6, int r7, Class<?> r8) {
        if (com.yy.base.g.f == true) goto L5;
        return;
    L5:
        if (this.d == true) goto L7;
        return;
    L7:
        if (com.yy.appbase.account.b.n() > 0) goto L9;
        return;
    L9:
        if (d1.g("profile_" + com.yy.appbase.account.b.n(), false) == true) goto L11;
        return;
    L11:
        if (this.c == false) goto L17;
        StringBuilder r1 = new StringBuilder();
        r1.append("pre load modules that should be load ");
        r1.append(r6);
        r1.append(",StartUp finished:");
        r1.append(com.yy.base.g.o);
        r1.append(",reason:");
        if (r7 <= 0) goto L15;
        Object r9 = Integer.valueOf(r7);
    L16:
        r1.append(r9);
        r1.append('!');
        final RuntimeException r0 = new RuntimeException(r1.toString());
        u.X(new k(r0), 100);
        return;
    L15:
        r9 = String.valueOf(r8);
        goto L16
    L17:
        StatisContent r2 = new StatisContent();
        r2.h("act", "hagoperf");
        if (com.yy.base.g.o == false) goto L20;
        String r3 = "1";
    L21:
        r2.h("ifield", r3);
        r2.f("ifieldtwo", r7);
        if (r8 == null) goto L24;
        String r10 = r8.getName();
    L25:
        r2.h("sfield", r10);
        r2.h("sfieldtwo", r6);
        r2.h("perftype", "moduleload");
        com.yy.yylite.commonbase.hiido.i.M(r2);
        return;
    L24:
        r10 = "";
        goto L25
    L20:
        r3 = "0";
        goto L21
    }

    private static final void n(RuntimeException r1) {
        Intrinsics.checkNotNullParameter(r1, "$exception");
        throw r1;
    }

    public final void k(@Nullable Class<?> r1) {
        l(r1);
    }

    @Override // com.yy.hiyo.main.base.c
    public void onMsgHanderNotFind(int r2) {
        h(r2, null);
    }

    @Override // com.yy.hiyo.main.base.c
    public void onServiceNotFind(@Nullable Class<?> r2) {
        h(-1, r2);
    }
}
