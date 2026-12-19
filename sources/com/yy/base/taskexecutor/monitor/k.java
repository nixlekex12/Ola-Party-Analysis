package com.yy.base.taskexecutor.monitor;

import com.yy.base.taskexecutor.threadpool.ThreadPoolManager;
import com.yy.base.utils.d1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class k extends com.yy.base.taskexecutor.monitor.loop.a {

    @Nullable
    private i d;

    @NotNull
    private Map<ThreadPoolExecutor, l> f;
    private long g;

    public k(@Nullable i r6) {
        this.d = r6;
        this.f = new LinkedHashMap();
        this.g = 120000;
        if (com.yy.base.env.l.F() == false) goto L6;
        long r0 = 10000;
    L5:
        this.g = r0;
        return;
    L6:
        Long r7 = Long.valueOf(d1.n("key_thread_load_monitor_loop_interval", 0));
        if (r7.longValue() <= 0) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == true) goto L13;
        r7 = null;
    L13:
        if (r7 == null) goto L16;
        r0 = r7.longValue();
        goto L5
    L16:
        return;
    L9:
        r1 = false;
        goto L10
    }

    public static /* synthetic */ void f(k r0, ThreadPoolExecutor r1, String r2) {
        h(r0, r1, r2);
    }

    private static final void h(k r4, ThreadPoolExecutor r5, String r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$pool");
        Intrinsics.checkNotNullParameter(r6, "$name");
        boolean r0 = r4.f.containsKey(r5);
        com.yy.base.logger.m.l("ThreadPoolMonitorTask", "addThreadPool name: " + r6 + ", had: " + r0, new Object[0]);
        if (r0 == true) goto L6;
        r4.f.put(r5, new l(r6));
        return;
    }

    private final com.yy.base.taskexecutor.monitor.loop.a.b j() {
        String r0 = "format(format, *args)";
        String r3 = "ThreadPoolMonitorTask";
        Iterator<Map.Entry<ThreadPoolExecutor, l>> r5 = this.f.entrySet().iterator();     // Catch: Exception -> L49
    L5:
        if (r5.hasNext() == false) goto L51;
        Map.Entry<ThreadPoolExecutor, l> r6 = r5.next();     // Catch: Exception -> L49
        ThreadPoolExecutor r7 = r6.getKey();     // Catch: Exception -> L49
        String r8 = r6.getValue().a();     // Catch: Exception -> L49
        long r11 = r6.getValue().b();     // Catch: Exception -> L49
        boolean r9 = r7.isTerminated();     // Catch: Exception -> L49
        boolean r14 = r7.isShutdown();     // Catch: Exception -> L49
        long r15 = r7.getTaskCount();     // Catch: Exception -> L49
        long r17 = r7.getCompletedTaskCount();     // Catch: Exception -> L49
        int r13 = r7.getActiveCount();     // Catch: Exception -> L49
        int r10 = r7.getQueue().size();     // Catch: Exception -> L49
        int r12 = r7.getPoolSize();     // Catch: Exception -> L49
        int r20 = r7.getCorePoolSize();     // Catch: Exception -> L49
        int r4 = r7.getMaximumPoolSize();     // Catch: Exception -> L49
        String r29 = r3;
        int r16 = r7.getLargestPoolSize();     // Catch: Exception -> L47
        r7.isTerminating();     // Catch: Exception -> L47
        float r18 = r12 * 1.0f;     // Catch: Exception -> L47
        float r19 = r4;
        float r25 = r18 / r19;     // Catch: Exception -> L47
        float r26 = (r16 * 1.0f) / r19;     // Catch: Exception -> L47
        if (r25 < 0.9f) goto L11;
        boolean r27 = true;
    L12:
        long r22 = -1;
        if (d1.g("key_thread_pool_opt", true) == false) goto L20;
        AtomicLong r21 = ThreadPoolManager.m().n(r8);     // Catch: Exception -> L47
        ThreadPoolManager.m().f(r8);     // Catch: Exception -> L47
        if (r21 == null) goto L17;
        r22 = r21.get();     // Catch: Exception -> L47
    L18:
        boolean r23 = ThreadPoolManager.m().r(r8);     // Catch: Exception -> L47
    L25:
        boolean r28 = r23;
        long r24 = r22;
    L32:
        if (r27 == true) goto L34;
        if (r28 == true) goto L34;
    L35:
        String r30 = r0;
        ThreadPoolDetail r31 = new ThreadPoolDetail(r8, r11, r13, r15, r17, r10, r12, r20, r4, r16, r24, r25, r26, r27, r28);     // Catch: Exception -> L47
        i r32 = this.d;     // Catch: Exception -> L47
        if (r32 == null) goto L38;
        r32.b(r31);     // Catch: Exception -> L47
    L38:
        if (r9 == true) goto L43;
        if (r14 == true) goto L43;
        r3 = r29;
    L42:
        r0 = r30;
    L43:
        r5.remove();     // Catch: Exception -> L47
        r3 = r29;
        com.yy.base.logger.m.l(r3, "getLoadInfo pool close, name: " + r8 + ", isTerminated: " + r9 + ", isShutdown:" + r14, new Object[0]);     // Catch: Exception -> L49
    L34:
        d0 r33 = d0.a;     // Catch: Exception -> L47
        Intrinsics.checkNotNullExpressionValue(String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(r25)}, 1)), r0);     // Catch: Exception -> L47
        Intrinsics.checkNotNullExpressionValue(String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(r26)}, 1)), r0);     // Catch: Exception -> L47
        goto L35
    L17:
        r22 = 0;
        goto L18
    L20:
        if (Intrinsics.c(r8, com.yy.base.taskexecutor.threadpool.f.a) == false) goto L27;
        if (r10 < 40) goto L24;
    L23:
        r23 = true;
    L24:
        r23 = false;
        goto L25
    L27:
        if (Intrinsics.c(r8, com.yy.base.taskexecutor.threadpool.f.b) == true) goto L29;
        r24 = -1;
        r28 = false;
        goto L32
    L29:
        if (r10 < 15) goto L24;
    L11:
        r27 = false;
    L47:
        e = e;
        r3 = r29;
    L50:
        com.yy.base.logger.m.c(r3, "getLoadInfo error", e, new Object[0]);
    L51:
        i r1 = this.d;
        if (r1 == null) goto L55;
        r1.a();
    L55:
        return com.yy.base.taskexecutor.monitor.loop.a.b.C0834a.a;
    L49:
        e = e;
        goto L50
    }

    @Override // com.yy.base.taskexecutor.monitor.loop.a
    protected long c() {
        return this.g;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ com.yy.base.taskexecutor.monitor.loop.a.b call() {
        return i();
    }

    public final void g(@NotNull final ThreadPoolExecutor r3, @NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r3, "pool");
        Intrinsics.checkNotNullParameter(r4, "name");
        b().post(new j(this, r3, r4));
    }

    @NotNull
    public com.yy.base.taskexecutor.monitor.loop.a.b i() {
        return j();
    }
}
