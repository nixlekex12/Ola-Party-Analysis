package com.hiyo.netquality.monitor;

import com.hiyo.grace.a0;
import com.hiyo.grace.c0;
import com.hiyo.grace.n0;
import com.hiyo.grace.o0;
import com.hiyo.grace.v0;
import com.hiyo.netquality.diagno.model.CheckNetworkType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a implements n0.a, com.hiyo.netquality.monitor.c {

    @NotNull
    public static final C0512a h = null;

    @NotNull
    private final com.hiyo.netquality.api.c a;

    @NotNull
    private final List<com.hiyo.netquality.monitor.b> b;

    @NotNull
    private final LinkedBlockingDeque<b> c;

    @NotNull
    private final AtomicBoolean d;

    @NotNull
    private final ConcurrentHashMap<String, Long> e;

    @Nullable
    private c f;

    @NotNull
    private final ConcurrentHashMap<String, d<Long>> g;

    /* JADX INFO: renamed from: com.hiyo.netquality.monitor.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0512a {
        private C0512a() {
        }

        public /* synthetic */ C0512a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public final class b implements Runnable {

        @NotNull
        private final com.hiyo.netquality.api.c a;

        @NotNull
        private final String b;

        @Nullable
        private final String c;
        final /* synthetic */ a d;

        public b(@NotNull a r2, @NotNull com.hiyo.netquality.api.c r3, @Nullable String r4, String r5) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, "host");
            this.d = r2;
            this.a = r3;
            this.b = r4;
            this.c = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            a r0 = this.d;
            Result.a r1 = Result.Companion;     // Catch: Throwable -> L8
            a.g(r0, "start network checker, host=" + this.b);     // Catch: Throwable -> L8
            com.hiyo.netquality.monitor.helper.c r2 = new com.hiyo.netquality.detect.a(this.a, r.g(new String[]{this.b}), r.g(new CheckNetworkType[]{CheckNetworkType.NS_LOOKUP, CheckNetworkType.PING, CheckNetworkType.TRACE_ROUTE, CheckNetworkType.VPN})).g();     // Catch: Throwable -> L8
            a.g(r0, "network checker finish, host=" + this.b + ", result: " + r2);     // Catch: Throwable -> L8
            c r3 = a.e(r0);     // Catch: Throwable -> L8
            if (r3 == null) goto L6;
            r3.onResult(this.b, r2, this.c);     // Catch: Throwable -> L8
        L6:
            a.f(r0);     // Catch: Throwable -> L8
            Object r4 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L8
        L10:
            a r5 = this.d;
            Throwable r6 = Result.m829exceptionOrNullimpl(r4);
            if (r6 == null) goto L16;
            a.g(r5, "network checker fail: " + r6);
            return;
        L16:
            return;
        L8:
            th = move-exception;
            Result.a r7 = Result.Companion;
            r4 = Result.m826constructorimpl(n.a(th));
            goto L10
        }
    }

    @Metadata
    public interface c {
        void onResult(@NotNull String r1, @NotNull com.hiyo.netquality.monitor.helper.c r2, @Nullable String r3);
    }

    static {
        h = new C0512a(null);
    }

    public a(@NotNull com.hiyo.netquality.api.c r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = new CopyOnWriteArrayList();
        this.c = new LinkedBlockingDeque();
        this.d = new AtomicBoolean(false);
        this.e = new ConcurrentHashMap();
        this.g = new ConcurrentHashMap();
    }

    public static final /* synthetic */ c e(a r0) {
        return r0.f;
    }

    public static final /* synthetic */ void f(a r0) {
        r0.o();
    }

    public static final /* synthetic */ void g(a r0, String r1) {
        r0.p(r1);
    }

    private final synchronized void j(com.hiyo.netquality.monitor.b r7, String r8) {
        monitor-enter(this);
        String r0 = r7.b();     // Catch: Throwable -> L23
        d<Long> r1 = this.g.get(r0);     // Catch: Throwable -> L23
        if (r1 != null) goto L6;
        r1 = new d(r7.a());     // Catch: Throwable -> L23
        this.g.put(r0, r1);     // Catch: Throwable -> L23
    L6:
        r1.e(Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L23
        p("host: " + r0 + " currentTime: " + r1.f() + ", get error: " + r8);     // Catch: Throwable -> L23
        if (r1.f() != r7.a()) goto L18;
        if (r1.b() == true) goto L18;
        if ((r1.c().longValue() - r1.a().longValue()) >= r7.c()) goto L14;
        q(r0, r8);     // Catch: Throwable -> L23
    L21:
        monitor-exit(this);
        return;
    L14:
        if (this.a.a() == false) goto L21;
        com.hiyo.netquality.api.c r9 = this.a;     // Catch: Throwable -> L23
        String r2 = "NetQualityRequestMonitor";
        String r10 = "host: " + r0 + " detect ignore because last - first is greater " + r7.c();     // Catch: Throwable -> L23
    L16:
        r9.d(r2, r10);     // Catch: Throwable -> L23
    L18:
        if (this.a.a() == false) goto L21;
        r9 = this.a;     // Catch: Throwable -> L23
        r2 = "NetQualityRequestMonitor";
        r10 = "host: " + r0 + " detect ignore because times is less than: " + r7.a();     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }

    private final void l(b r4) {
        if (this.d.compareAndSet(false, true) == false) goto L7;
        c0 r0 = this.a.pool();
        if (r0 == null) goto L9;
        r0.execute(0, r4);
        return;
    L9:
        return;
    L7:
        this.c.add(r4);
    }

    private final void n(String r4, String r5) {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(r4, ((com.hiyo.netquality.monitor.b) r1).b()) == false) goto L4;
    L9:
        com.hiyo.netquality.monitor.b r2 = (com.hiyo.netquality.monitor.b) r1;
        if (r2 == null) goto L16;
        j(r2, r5);
        return;
    L16:
        return;
    L8:
        r1 = null;
        goto L9
    }

    private final void o() {
        b r0 = this.c.poll();
        if (r0 == null) goto L7;
        c0 r1 = this.a.pool();
        if (r1 == null) goto L9;
        r1.execute(0, r0);
        return;
    L9:
        return;
    L7:
        this.d.set(false);
    }

    private final void p(String r4) {
        this.a.e("NetQualityRequestMonitor", r4, null);
    }

    private final synchronized void q(String r6, String r7) {
        monitor-enter(this);
        Long r0 = this.e.get(r6);     // Catch: Throwable -> L16
        if (r0 != null) goto L6;
        this.e.put(r6, Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L16
    L13:
        l(new b(this, this.a, r6, r7));     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L6:
        if ((System.currentTimeMillis() - r0.longValue()) >= 600000) goto L13;
        if (this.a.a() == false) goto L10;
        this.a.d("NetQualityRequestMonitor", "host: " + r6 + " detect ignore because last detect time is less than: 600000");     // Catch: Throwable -> L16
    L10:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.hiyo.netquality.monitor.c
    public void a(@Nullable c r1) {
        this.f = r1;
    }

    @Override // com.hiyo.grace.n0.a
    public void b(@NotNull a0 r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "host");
    }

    @Override // com.hiyo.netquality.monitor.c
    public void c(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "host");
        i(new com.hiyo.netquality.monitor.b(r5, this.a.t().getRequestMonitorConfig().getTriggerTime(), this.a.t().getRequestMonitorConfig().getErrorTime()));
    }

    @Override // com.hiyo.netquality.monitor.c
    public void d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "host");
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((com.hiyo.netquality.monitor.b) r1).b(), r4) == false) goto L4;
    L9:
        com.hiyo.netquality.monitor.b r2 = (com.hiyo.netquality.monitor.b) r1;
        if (r2 == null) goto L16;
        this.b.remove(r2);
        return;
    L16:
        return;
    L8:
        r1 = null;
        goto L9
    }

    public void i(@NotNull com.hiyo.netquality.monitor.b r5) {
        Intrinsics.checkNotNullParameter(r5, "hostConfig");
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((com.hiyo.netquality.monitor.b) r1).b(), r5.b()) == false) goto L4;
    L10:
        if (((com.hiyo.netquality.monitor.b) r1) != null) goto L16;
        this.b.add(r5);
        return;
    L16:
        return;
    L8:
        r1 = null;
        goto L10
    }

    @Override // com.hiyo.grace.n0.a
    public void m(@NotNull a0 r3, @NotNull String r4, @NotNull String r5, @NotNull Throwable r6, long r7) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, "host");
        Intrinsics.checkNotNullParameter(r6, "e");
        if (r7 != 99) goto L5;
    L14:
        n(r5, r6.getMessage());
        return;
    L5:
        if (v0.d(v0.a, null, 1, null) == false) goto L10;
        if (o0.a.e(r6) == false) goto L14;
    L10:
        if (r3.isDebuggable() == false) goto L16;
        com.hago.kmmbase.g r8 = r3.logger();
        if (r8 == null) goto L17;
        r8.d("NetQualityRequestMonitor", "host: " + r5 + " detect ignore because not match, code: " + r7 + ", reason: " + r6);
        return;
    L17:
        return;
    }
}
