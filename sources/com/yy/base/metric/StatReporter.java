package com.yy.base.metric;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.logger.m;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class StatReporter {

    @NotNull
    public static final StatReporter a = null;

    @Nullable
    private static e b;

    @Nullable
    private static g c;

    @Nullable
    private static d d;

    @Nullable
    private static f e;

    @NotNull
    private static final AtomicBoolean f = null;

    @NotNull
    private static final CopyOnWriteArrayList<h> g = null;

    @NotNull
    private static final kotlin.j h = null;

    @NotNull
    private static final Runnable i = null;

    static {
        a = new StatReporter();
        f = new AtomicBoolean(false);
        g = new CopyOnWriteArrayList();
        h = kotlin.k.b(StatReporter$mTaskExecutor$2.INSTANCE);
        i = new l();
    }

    private StatReporter() {
    }

    public static /* synthetic */ void a() {
        g();
    }

    private final synchronized void b() {
        monitor-enter(this);
        AtomicBoolean r0 = f;     // Catch: Throwable -> L19
        boolean r2 = true;
        if (r0.get() == false) goto L11;
        if (c == null) goto L11;
        if ((!g.isEmpty()) == false) goto L17;
        d().execute(i);     // Catch: Throwable -> L19
    L17:
        monitor-exit(this);
        return;
    L11:
        if (com.yy.base.g.f == false) goto L17;
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L19
        r3.append("can not handle cache task, configAvailable: ");     // Catch: Throwable -> L19
        r3.append(r0.get());     // Catch: Throwable -> L19
        r3.append(", reportDelegate null: ");     // Catch: Throwable -> L19
        if (c == null) goto L16;
        r2 = false;
    L16:
        r3.append(r2);     // Catch: Throwable -> L19
        m.l("StatReporter", r3.toString(), new Object[0]);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    private final synchronized e c() {
        monitor-enter(this);
        e r0 = b;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    private final com.yy.base.taskexecutor.g d() {
        Object r0 = h.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mTaskExecutor>(...)");
        return (com.yy.base.taskexecutor.g) r0;
    }

    private final synchronized f e() {
        monitor-enter(this);
        f r0 = e;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    private final synchronized g f() {
        monitor-enter(this);
        g r0 = c;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    private static final void g() {
        StatReporter r0 = a;
        monitor-enter(r0);
        CopyOnWriteArrayList<h> r1 = g;     // Catch: Throwable -> L12
        List r2 = r.U0(r1);     // Catch: Throwable -> L12
        r1.clear();     // Catch: Throwable -> L12
        Unit r3 = Unit.a;     // Catch: Throwable -> L12
        monitor-exit(r0);
        if ((!r2.isEmpty()) == false) goto L17;
        g r4 = r0.f();
        if (r4 == null) goto L18;
        r4.zb(new k(r2));
        return;
    L18:
        return;
    L17:
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final void h(@NotNull String r1, @Nullable Object r2) {
        Intrinsics.checkNotNullParameter(r1, "id");
        f r0 = a.e();
        if (r0 == null) goto L6;
        r0.Fd(r1, r2);
        return;
    }

    @JvmStatic
    public static final synchronized void i(@Nullable h r2) {
        monitor-enter(StatReporter.class);
        if (r2 != null) goto L13;
        monitor-exit(StatReporter.class);
        return;
    L13:
        g.add(r2);     // Catch: Throwable -> L10
        a.b();     // Catch: Throwable -> L10
        monitor-exit(StatReporter.class);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    @Nullable
    public static final com.yy.base.iboss.a j(@NotNull com.yy.base.iboss.b r1) {
        Intrinsics.checkNotNullParameter(r1, HiAnalyticsConstant.Direction.REQUEST);
        e r0 = a.c();
        if (r0 == null) goto L7;
        com.yy.base.iboss.a r2 = r0.a6(r1);
        if (r2 == null) goto L7;
        return r2;
    L7:
        return null;
    }

    @JvmStatic
    public static final synchronized void k(@Nullable d r1) {
        monitor-enter(StatReporter.class);
        d = r1;     // Catch: Throwable -> L7
        monitor-exit(StatReporter.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final synchronized void l(@Nullable e r1) {
        monitor-enter(StatReporter.class);
        b = r1;     // Catch: Throwable -> L7
        monitor-exit(StatReporter.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final synchronized void m(@Nullable f r1) {
        monitor-enter(StatReporter.class);
        e = r1;     // Catch: Throwable -> L7
        monitor-exit(StatReporter.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final synchronized void n(@Nullable g r4) {
        monitor-enter(StatReporter.class);
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L11
        r2.append("setReportDelegate: ");     // Catch: Throwable -> L11
        if (r4 == null) goto L7;
        String r3 = r4.getClass().getName();     // Catch: Throwable -> L11
    L8:
        r2.append(r3);     // Catch: Throwable -> L11
        m.b("StatReporter", r2.toString(), new Object[0]);     // Catch: Throwable -> L11
        c = r4;     // Catch: Throwable -> L11
        a.b();     // Catch: Throwable -> L11
        monitor-exit(StatReporter.class);
        return;
    L7:
        r3 = null;
    L11:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final void o() {
        if (f.compareAndSet(false, true) == false) goto L6;
        a.b();
        return;
    }
}
