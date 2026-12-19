package com.yy.base.taskexecutor.monitor;

import android.os.Handler;
import android.os.Looper;
import com.hgrouter.HgRouter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.threadpool.ThreadPoolManager;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.r;
import java.io.File;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ThreadPoolMonitor implements com.yy.base.taskexecutor.monitor.a {

    @NotNull
    public static final ThreadPoolMonitor a = null;

    @Nullable
    private static k b;

    @NotNull
    private static final kotlin.j c = null;

    @NotNull
    private static final kotlin.j d = null;

    @NotNull
    private static final kotlin.j e = null;

    @Nullable
    private static Function2<? super Integer, ? super c, Unit> f;

    @NotNull
    private static final kotlin.j g = null;

    @Nullable
    private static b h;

    public static final class a implements i {
        a() {
        }

        @Override // com.yy.base.taskexecutor.monitor.i
        public void a() {
            ThreadPoolMonitor.k(ThreadPoolMonitor.a);
        }

        @Override // com.yy.base.taskexecutor.monitor.i
        public void b(@NotNull ThreadPoolDetail r8) {
            Intrinsics.checkNotNullParameter(r8, "detail");
            ThreadPoolMonitor r0 = ThreadPoolMonitor.a;
            ThreadPoolDetail r1 = (ThreadPoolDetail) ThreadPoolMonitor.h(r0).get(r8.j());
            if (r1 == null) goto L5;
            ThreadPoolDetail r2 = ThreadPoolMonitor.i(r0, r1, r8);
        L6:
            if (r1 != null) goto L8;
        L9:
            ThreadPoolMonitor.j(r0, r2);
        L10:
            r2.s((System.currentTimeMillis() - r2.p()) / ((long) 1000));
            ThreadPoolMonitor.h(r0).put(r8.j(), r2);
            return;
        L8:
            if (r8.h() <= r1.h()) goto L10;
        L5:
            r2 = r8;
            goto L6
        }
    }

    static {
        a = new ThreadPoolMonitor();
        c = kotlin.k.b(ThreadPoolMonitor$peakPools$2.INSTANCE);
        d = kotlin.k.b(ThreadPoolMonitor$gsonType$2.INSTANCE);
        e = kotlin.k.b(ThreadPoolMonitor$filePath$2.INSTANCE);
        g = kotlin.k.b(ThreadPoolMonitor$sampleSwitch$2.INSTANCE);
    }

    private ThreadPoolMonitor() {
    }

    private final void A(Collection<ThreadPoolDetail> r3) {
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ThreadPoolDetail r0 = (ThreadPoolDetail) r4.next();
        a.B(r0);
        goto L4
    }

    private final void B(ThreadPoolDetail r14) {
        Function2<? super Integer, ? super c, Unit> r0 = f;
        if (r0 == null) goto L13;
        c r1 = new c();
        String r2 = com.yy.base.utils.json.a.o(r14);
        String r7 = "-1";
        if (r14.g() <= 0) goto L7;
        String r3 = p1.p("%.2f", new Object[]{Float.valueOf(r14.d() / r14.g())});
    L9:
        if (r14.q() <= 0) goto L11;
        r7 = p1.p("%.2f", new Object[]{Float.valueOf(r14.d() / r14.q())});
    L11:
        r1.k((int) (r14.l() * 100));
        r1.l((int) r14.o());
        r1.m(r14.r());
        r1.n(r14.h());
        r1.o(r14.m());
        r1.p(r14.j());
        r1.q(String.valueOf(com.yy.base.g.a()));
        Intrinsics.checkNotNullExpressionValue(r3, "throughput");
        r1.r(r3);
        Intrinsics.checkNotNullExpressionValue(r7, "complete");
        r1.s(r7);
        Intrinsics.checkNotNullExpressionValue(r2, "json");
        r1.t(r2);
        r0.invoke(1, r1);
        return;
    L7:
        r3 = "-1";
        goto L9
    }

    private final void C(String r6, Throwable r7) {
        Function2<? super Integer, ? super c, Unit> r0 = f;
        if (r0 == null) goto L31;
        c r1 = new c();
        int r2 = 0;
        ThreadGroup r3 = Looper.getMainLooper().getThread().getThreadGroup();     // Catch: Throwable -> L24
        if (r3 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue(r3, "threadGroup");     // Catch: Throwable -> L24
        int r4 = r3.activeCount();     // Catch: Throwable -> L24
        ThreadGroup r5 = r3.getParent();     // Catch: Throwable -> L12
        if (r5 == null) goto L11;
        r2 = r5.activeCount();     // Catch: Throwable -> L12
    L11:
        int r8 = r2;
        r2 = r4;
    L27:
        ThreadGroup r9 = Looper.getMainLooper().getThread().getThreadGroup();     // Catch: Throwable -> L23
        if (r9 == null) goto L21;
        ThreadGroup r10 = r9.getParent();     // Catch: Throwable -> L23
        if (r10 == null) goto L21;
        r10.activeCount();     // Catch: Throwable -> L23
    L21:
        r1.k(r2);
        r1.l(r8);
        r1.m(com.yy.base.g.a());
        r1.p(r6);
        String r11 = r7.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(r11, "exception.javaClass.name");
        r1.q(r11);
        r1.r(String.valueOf(r7.getMessage()));
        r1.s(n());
        r0.invoke(3, r1);
        return;
    L12:
        r2 = r4;
        goto L20
    L13:
        r8 = 0;
    L20:
        r8 = 0;
        goto L21
    }

    private final void D(ThreadPoolDetail r7) {
        AbstractWindow r0 = m();     // Catch: Throwable -> L19
        if (r0 == null) goto L22;
        String r1 = r0.getName();     // Catch: Throwable -> L19
        if ((r0 instanceof r) == false) goto L7;
        r r2 = (r) r0;     // Catch: Throwable -> L19
    L8:
        long r3 = 0;
        if (r2 == null) goto L13;
        r.b r4 = r2.getWindowMonitor();     // Catch: Throwable -> L19
        if (r4 == null) goto L13;
        long r5 = r4.a();     // Catch: Throwable -> L19
    L15:
        if (r5 <= 0) goto L17;
        r3 = (System.currentTimeMillis() - r5) / ((long) 1000);     // Catch: Throwable -> L19
    L17:
        Intrinsics.checkNotNullExpressionValue(r1, "windowName");     // Catch: Throwable -> L19
        r7.t(r1);     // Catch: Throwable -> L19
        r7.u(r3);     // Catch: Throwable -> L19
        return;
    L13:
        r5 = 0;
        goto L15
    L7:
        r2 = null;
        goto L8
    L22:
        return;
    }

    private final void E() {
        String r0 = p();
        monitor-enter(r0);
        ThreadPoolMonitor r1 = a;     // Catch: Throwable -> L7
        com.yy.base.utils.json.a.q(r1.p(), r1.r().values(), r1.q());     // Catch: Throwable -> L7
        Unit r2 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void d() {
        u();
    }

    public static /* synthetic */ void e(String r0, Throwable r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void f(String r0, Runnable r1, ThreadPoolExecutor r2, long r3) {
        z(r0, r1, r2, r3);
    }

    public static /* synthetic */ void g() {
        v();
    }

    public static final /* synthetic */ Map h(ThreadPoolMonitor r0) {
        return r0.r();
    }

    public static final /* synthetic */ ThreadPoolDetail i(ThreadPoolMonitor r0, ThreadPoolDetail r1, ThreadPoolDetail r2) {
        return r0.y(r1, r2);
    }

    public static final /* synthetic */ void j(ThreadPoolMonitor r0, ThreadPoolDetail r1) {
        r0.D(r1);
    }

    public static final /* synthetic */ void k(ThreadPoolMonitor r0) {
        r0.E();
    }

    private final void l() {
        String r0 = p();
        monitor-enter(r0);
        ThreadPoolMonitor r2 = a;     // Catch: Throwable -> L24
        File r1 = new File(r2.p());     // Catch: Throwable -> L24
        if (r1.exists() == true) goto L9;
        com.yy.base.logger.m.l("ThreadPoolMonitor", "checkRecordFile had no record", new Object[0]);     // Catch: Throwable -> L24
        monitor-exit(r0);
        return;
    L9:
        Collection<ThreadPoolDetail> r3 = (Collection) com.yy.base.utils.json.a.h(r1.getAbsolutePath(), r2.q());     // Catch: Throwable -> L24
        if (r3 != null) goto L12;
    L15:
        boolean r5 = true;
    L16:
        if (r5 == false) goto L18;
        com.yy.base.logger.m.d("ThreadPoolMonitor", "checkRecordFile pools is empty", new Object[0]);     // Catch: Throwable -> L24
    L27:
        r1.delete();     // Catch: Exception -> L21 Throwable -> L24
    L22:
        monitor-exit(r0);
        return;
    L21:
        Unit r4 = Unit.a;     // Catch: Throwable -> L24
        goto L22
    L18:
        r2.A(r3);     // Catch: Throwable -> L24
        goto L27
    L12:
        if (r3.isEmpty() == true) goto L15;
        r5 = false;
    L24:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    @Nullable
    public static final AbstractWindow m() {
        if (com.yy.base.env.l.P == true) goto L6;
        return null;
    L6:
        com.yy.framework.service.g r1 = (com.yy.framework.service.g) HgRouter.h().l(com.yy.framework.service.g.class);     // Catch: Throwable -> L14
        if (r1 == null) goto L17;
        com.yy.framework.core.m r2 = r1.getEnv();     // Catch: Throwable -> L14
        if (r2 == null) goto L18;
        com.yy.framework.core.ui.f r3 = r2.k2();     // Catch: Throwable -> L14
        if (r3 == null) goto L19;
        return r3.f();
    L19:
        return null;
    L18:
        return null;
    L17:
        return null;
    L20:
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String n() {
        AbstractWindow r0 = m();
        if (r0 == null) goto L5;
        String r1 = r0.getName();
    L6:
        if (r1 != null) goto L9;
        return "";
    L9:
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    private final boolean o() {
        boolean r0 = s().a();
        com.yy.base.logger.m.l("ThreadPoolMonitor", "enable switch open and hit: " + r0, new Object[0]);
        return r0;
    }

    private final String p() {
        return (String) e.getValue();
    }

    private final Type q() {
        return (Type) d.getValue();
    }

    private final Map<String, ThreadPoolDetail> r() {
        return (Map) c.getValue();
    }

    private final d s() {
        return (d) g.getValue();
    }

    private static final void u() {
        k r0 = b;     // Catch: Throwable -> L11
        if (r0 == null) goto L5;
        com.yy.base.taskexecutor.monitor.loop.a.e(r0, false, false, 0, 7, null);     // Catch: Throwable -> L11
    L5:
        k r1 = b;     // Catch: Throwable -> L11
        if (r1 == null) goto L14;
        Handler r2 = r1.b();     // Catch: Throwable -> L11
        if (r2 == null) goto L15;
        r2.post(new h());     // Catch: Throwable -> L11
        return;
    L15:
        return;
    L14:
        return;
    }

    private static final void v() {
        a.l();     // Catch: Throwable -> L4
        return;
    }

    private final void w() {
        if (o() == false) goto L6;
        b = new k(new a());
        ThreadPoolManager.m().x(this);
        return;
    }

    private static final void x(String r1, Throwable r2) {
        Intrinsics.checkNotNullParameter(r1, "$tag");
        Intrinsics.checkNotNullParameter(r2, "$exception");
        a.C(r1, r2);
    }

    private final ThreadPoolDetail y(ThreadPoolDetail r28, ThreadPoolDetail r29) {
        if (r28.p() != r29.p()) goto L7;
        return ThreadPoolDetail.b(r28, null, 0, Math.max(r28.c(), r28.c()), Math.max(r28.q(), r29.q()), Math.max(r28.d(), r29.d()), Math.max(r28.r(), r29.r()), r29.m(), Math.max(r28.e(), r29.e()), Math.max(r28.i(), r29.i()), Math.max(r28.h(), r29.h()), Math.max(r28.o(), r29.o()), Math.max(r28.f(), r29.f()), Math.max(r28.l(), r29.l()), r28.k() | r29.k(), r28.n() | r29.n(), 3, null);
    L7:
        if (r28.h() >= r29.h()) goto L10;
        return r29;
    L10:
        return r28;
    }

    private static final void z(String r7, Runnable r8, ThreadPoolExecutor r9, long r10) {
        Intrinsics.checkNotNullParameter(r7, "$threadPoolName");
        Intrinsics.checkNotNullParameter(r8, "$task");
        Intrinsics.checkNotNullParameter(r9, "$executor");
        b r1 = h;     // Catch: Throwable -> L7
        if (r1 == null) goto L10;
        r1.a(r7, r8, r9, r10);     // Catch: Throwable -> L7
        return;
    L10:
        return;
    }

    @Override // com.yy.base.taskexecutor.monitor.a
    public void a(@NotNull final String r9, @NotNull final Runnable r10, @NotNull final ThreadPoolExecutor r11, final long r12) {
        Intrinsics.checkNotNullParameter(r9, "threadPoolName");
        Intrinsics.checkNotNullParameter(r10, "task");
        Intrinsics.checkNotNullParameter(r11, "executor");
        k r0 = b;
        if (r0 == null) goto L8;
        Handler r1 = r0.b();
        if (r1 == null) goto L9;
        r1.post(new g(r9, r10, r11, r12));
        return;
    L9:
        return;
    }

    @Override // com.yy.base.taskexecutor.monitor.a
    public void b(@NotNull final String r3, @NotNull final Throwable r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r4, "exception");
        k r0 = b;
        if (r0 == null) goto L8;
        Handler r1 = r0.b();
        if (r1 == null) goto L9;
        r1.post(new e(r3, r4));
        return;
    L9:
        return;
    }

    @Override // com.yy.base.taskexecutor.monitor.a
    public void c(@NotNull ThreadPoolExecutor r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "pool");
        Intrinsics.checkNotNullParameter(r3, "name");
        k r0 = b;
        if (r0 == null) goto L6;
        r0.g(r2, r3);
        return;
    }

    public final void t(@NotNull b r2, @Nullable Function2<? super Integer, ? super c, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "taskMonitor");
        h = r2;
        f = r3;
        w();
        u.A().execute(new f());
    }
}
