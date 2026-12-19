package com.yy.hiyo.module.performancemonitor.perfcollect.thread;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.config.opt.thread.ThreadProxyConfig;
import com.yy.base.taskexecutor.monitor.ThreadPoolMonitor;
import com.yy.base.taskexecutor.monitor.c;
import com.yy.base.taskexecutor.threadpool.ThreadPoolManager;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.module.performancemonitor.perfcollect.thread.monitor.ThreadTaskMonitor;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ThreadMonitorBridge {

    @NotNull
    public static final ThreadMonitorBridge a = null;

    static {
        a = new ThreadMonitorBridge();
    }

    private ThreadMonitorBridge() {
    }

    public static final /* synthetic */ void a(ThreadMonitorBridge r0, int r1, c r2) {
        r0.e(r1, r2);
    }

    @JvmStatic
    public static final void b() {
        ThreadMonitorBridge r0 = a;
        r0.c();
        r0.d();
    }

    private final void c() {
        if (ThreadProxyConfig.a.c().t() == false) goto L6;
        ThreadPoolManager.m().w(new a());
        return;
    }

    private final void d() {
        ThreadPoolMonitor.a.t(new ThreadTaskMonitor(), ThreadMonitorBridge$initThreadPoolMonitor$1.INSTANCE);
    }

    private final void e(int r2, c r3) {
        if (r2 != 1) goto L5;
        String r4 = "thread_pool";
    L12:
        f(r4, r3);
        return;
    L5:
        if (r2 != 2) goto L7;
        r4 = "frequent_task";
        goto L12
    L7:
        if (r2 == 3) goto L9;
        r4 = "thread_monitor_unknown";
        goto L12
    L9:
        r4 = "thread_start_exception";
        goto L12
    }

    public final void f(@NotNull String r4, @NotNull c r5) {
        Intrinsics.checkNotNullParameter(r4, "perfType");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", r4);
        r0.h("sfield", r5.f());
        r0.h("sfieldtwo", r5.g());
        r0.h("sfieldthree", r5.h());
        r0.h("sfieldfour", r5.i());
        r0.h("sfieldfive", r5.j());
        r0.f("ifield", r5.a());
        r0.f("ifieldtwo", r5.b());
        r0.f("ifieldthree", r5.c());
        r0.f("ifieldfour", r5.d());
        r0.f("ifieldfive", r5.e());
        i.M(r0);
    }
}
