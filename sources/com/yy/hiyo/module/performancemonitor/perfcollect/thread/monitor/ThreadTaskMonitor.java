package com.yy.hiyo.module.performancemonitor.perfcollect.thread.monitor;

import com.inmobi.commons.core.configs.AdConfig;
import com.yy.appbase.unifyconfig.config.opt.thread.ThreadProxyConfig;
import com.yy.base.g;
import com.yy.base.taskexecutor.monitor.ThreadPoolMonitor;
import com.yy.base.taskexecutor.monitor.c;
import com.yy.base.taskexecutor.monitor.m;
import com.yy.base.taskexecutor.threadpool.ThreadPoolManager;
import com.yy.hiyo.module.performancemonitor.perfcollect.thread.ThreadMonitorBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ThreadTaskMonitor implements com.yy.base.taskexecutor.monitor.b {

    @NotNull
    public static final a b = null;

    @NotNull
    private final j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(Integer.valueOf(-((Number) ((Map.Entry) r1).getValue()).intValue()), Integer.valueOf(-((Number) ((Map.Entry) r2).getValue()).intValue()));
        }
    }

    static {
        b = new a(null);
    }

    public ThreadTaskMonitor() {
        this.a = k.b(ThreadTaskMonitor$rejectTasks$2.INSTANCE);
    }

    private final void b(String r3, Runnable r4, ThreadPoolExecutor r5) {
        int r6 = ThreadProxyConfig.a.c().e().c();
        BlockingQueue<Runnable> r7 = r5.getQueue();
        Intrinsics.checkNotNullExpressionValue(r7, "executor.queue");
        List r8 = r.U0(r7);
        ArrayList r0 = new ArrayList(r.w(r8, 10));
        Iterator r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        r0.add(((Runnable) r9.next()).getClass().getName());
        goto L4
    L6:
        List<Map.Entry<String, Integer>> r10 = f(r0);
        int r1 = 0;
        Map.Entry r2 = (Map.Entry) r.k0(r10, 0);
        if (r2 == null) goto L9;
        r1 = ((Number) r2.getValue()).intValue();
    L9:
        if (r1 < r6) goto L13;
        e(r3, 1, r10);
        return;
    }

    private final void c(String r8, m<String> r9, ThreadPoolExecutor r10) {
        ThreadProxyConfig.b r0 = ThreadProxyConfig.a;
        int r1 = r0.c().e().d();
        int r2 = r0.c().e().b();
        if (r9.c() < r0.c().e().a()) goto L5;
    L6:
        List<String> r3 = r.X0(r9.b());
        r3.addAll(g(r10.getQueue()));
        List<Map.Entry<String, Integer>> r11 = f(r3);
        int r4 = 0;
        Map.Entry r5 = (Map.Entry) r.k0(r11, 0);
        if (r5 == null) goto L9;
        r4 = ((Number) r5.getValue()).intValue();
    L9:
        if (r4 < r1) goto L13;
        e(r8, 2, r11);
        r9.a();
        d().remove(r8);
        return;
    L13:
        return;
    L5:
        if (r9.e() >= r2) goto L6;
    }

    private final Map<String, m<String>> d() {
        return (Map) this.a.getValue();
    }

    private final void e(String r2, int r3, List<? extends Map.Entry<String, Integer>> r4) {
        c r0 = new c();
        r0.k(r3);
        r0.l(g.a());
        r0.p(r2);
        r0.q(ThreadPoolMonitor.n());
        Map.Entry r5 = (Map.Entry) r.k0(r4, 0);
        if (r5 == null) goto L5;
        r0.m(((Number) r5.getValue()).intValue());
        r0.r((String) r5.getKey());
    L5:
        Map.Entry r6 = (Map.Entry) r.k0(r4, 1);
        if (r6 == null) goto L8;
        r0.n(((Number) r6.getValue()).intValue());
        r0.s((String) r6.getKey());
    L8:
        Map.Entry r7 = (Map.Entry) r.k0(r4, 2);
        if (r7 == null) goto L11;
        r0.o(((Number) r7.getValue()).intValue());
        r0.t((String) r7.getKey());
    L11:
        ThreadMonitorBridge.a.f("frequent_task", r0);
    }

    private final List<Map.Entry<String, Integer>> f(List<String> r4) {
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L11;
        String r1 = (String) r5.next();
        Integer r2 = (Integer) r0.get(r1);
        if (r2 == null) goto L8;
        int r3 = r2.intValue();
    L9:
        r0.put(r1, Integer.valueOf(r3 + 1));
        goto L4
    L8:
        r3 = 0;
        goto L9
    L11:
        return r.J0(r0.entrySet(), new b());
    }

    private final Collection<String> g(Collection<? extends Runnable> r3) {
        if (r3 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == true) goto L10;
        ArrayList r1 = new ArrayList(r3.size());
        Iterator<? extends Runnable> r4 = r3.iterator();
    L13:
        if (r4.hasNext() == false) goto L15;
        r1.add(ThreadPoolManager.s(r4.next()).getClass().getName());
        goto L13
    L15:
        return r1;
    L10:
        return r.m();
    L4:
        if (r3.isEmpty() == true) goto L7;
        r0 = false;
        goto L8
    }

    @Override // com.yy.base.taskexecutor.monitor.b
    public void a(@NotNull String r4, @NotNull Runnable r5, @NotNull ThreadPoolExecutor r6, long r7) {
        Intrinsics.checkNotNullParameter(r4, "threadPoolName");
        Intrinsics.checkNotNullParameter(r5, "task");
        Intrinsics.checkNotNullParameter(r6, "executor");
        if (r7 != 1) goto L5;
        b(r4, r5, r6);
    L5:
        Map<String, m<String>> r8 = d();
        m<String> r9 = r8.get(r4);
        if (r9 != null) goto L8;
        ThreadProxyConfig.FrequentTaskMonitorConfig r10 = ThreadProxyConfig.a.c().e();
        m<String> r0 = new m(r10.a(), r10.b() + AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        r8.put(r4, r0);
        r9 = r0;
    L8:
        m<String> r11 = r9;
        String r12 = r5.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(r12, "task.javaClass.name");
        r11.d(r12);
        c(r4, r11, r6);
    }
}
