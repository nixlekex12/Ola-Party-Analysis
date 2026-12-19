package com.duowan.sword.plugin.javaoom.watcher;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import com.duowan.sword.plugin.Plugin;
import com.duowan.sword.plugin.SwordExecutor;
import com.duowan.sword.plugin.d;
import com.duowan.sword.plugin.f;
import com.duowan.sword.plugin.h;
import com.duowan.sword.plugin.javaoom.JavaLeakConfig;
import com.duowan.sword.plugin.javaoom.JavaLeakPlugin;
import com.duowan.sword.plugin.javaoom.PluginConstants;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.duowan.sword.plugin.u;
import com.duowan.sword.utils.i;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public class b extends u<JavaLeakPlugin> {
    private final HandlerThread b;
    private final Handler c;
    private final RetryableTaskExecutor d;
    private final int f;
    private long g;
    private long h;
    private final ConcurrentLinkedQueue<com.duowan.sword.plugin.javaoom.watcher.a> i;
    private com.duowan.sword.plugin.javaoom.watcher.c j;
    private final RetryableTaskExecutor.RetryableTask k;

    class a implements com.duowan.sword.plugin.javaoom.watcher.c {
        final /* synthetic */ b a;

        /* JADX INFO: renamed from: com.duowan.sword.plugin.javaoom.watcher.b$a$a, reason: collision with other inner class name */
        class RunnableC0303a implements Runnable {
            final /* synthetic */ a a;

            RunnableC0303a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.a.o();
            }
        }

        a(b r1) {
            this.a = r1;
        }

        @Override // com.duowan.sword.plugin.javaoom.watcher.c
        public void a(@NotNull Object r4) {
            b.j(this.a, r4);
            b.g(this.a).postDelayed(new RunnableC0303a(this), 2000);
        }
    }

    /* JADX INFO: renamed from: com.duowan.sword.plugin.javaoom.watcher.b$b, reason: collision with other inner class name */
    class C0304b implements h {
        final /* synthetic */ b a;

        C0304b(b r1) {
            this.a = r1;
        }

        @Override // com.duowan.sword.plugin.h
        public void a(Context r5, boolean r6) {
            if (r6 == false) goto L5;
            s.f("DestroyedObjRefWatcher", "we are in foreground, modify scan time[%sms].", new Object[]{Long.valueOf(b.f(this.a))});
            b.e(this.a).b();
            b.e(this.a).e(b.f(this.a));
            b.e(this.a).c(b.i(this.a));
            return;
        L5:
            s.f("DestroyedObjRefWatcher", "we are in background, modify scan time[%sms].", new Object[]{Long.valueOf(b.c(this.a))});
            b.e(this.a).e(b.c(this.a));
        }
    }

    class c implements RetryableTaskExecutor.RetryableTask {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.duowan.sword.plugin.javaoom.watcher.RetryableTaskExecutor.RetryableTask
        public RetryableTaskExecutor.RetryableTask.Status execute() {
            if (b.d(this.a).isEmpty() == false) goto L18;
            s.f("DestroyedObjRefWatcher", "DestroyedObjInfo is empty! wait...", new Object[0]);
            ConcurrentLinkedQueue r0 = b.d(this.a);
            monitor-enter(r0);
        L43:
            if (b.d(this.a).isEmpty() == false) goto L41;
            b.d(this.a).wait();     // Catch: Throwable -> L40
        L41:
            monitor-exit(r0);     // Catch: Throwable -> L14
            s.f("DestroyedObjRefWatcher", "DestroyedObjInfo is NOT empty! resume check", new Object[0]);
        L13:
            return RetryableTaskExecutor.RetryableTask.Status.RETRY;
        L14:
            th = move-exception;
            throw th;
        L18:
            if (com.duowan.sword.utils.a.a.i() == false) goto L20;
            s.i("DestroyedObjRefWatcher", "debugger is connected, to avoid fake result, detection was delayed.", new Object[0]);
            goto L13
        L20:
            this.a.o();
            this.a.o();
            this.a.o();
            Iterator r1 = b.d(this.a).iterator();
        L22:
            if (r1.hasNext() == false) goto L39;
            com.duowan.sword.plugin.javaoom.watcher.a r2 = (com.duowan.sword.plugin.javaoom.watcher.a) r1.next();
            f r3 = t.h;
            if (r3 != null) goto L26;
        L28:
            this.a.o();
            if (r2.c.get() == null) goto L30;
            int r4 = r2.d + 1;
            r2.d = r4;
            if (r4 < b.h(this.a)) goto L34;
            s.f("DestroyedObjRefWatcher", "Object with key [%s] was suspected to be a leaked instance. ", new Object[]{r2.a});
            this.a.o();
            r1.remove();
            JavaLeakPlugin.a r5 = JavaLeakPlugin.Companion;
            if (r5.a() == true) goto L37;
            r5.b(true);
            PluginConstants r6 = PluginConstants.a;
            r6.i(true);
            r6.h(r2.b);
            ((JavaLeakPlugin) b.k(this.a)).dumpAndAnalysis(true);
            s.f("DestroyedObjRefWatcher", "the leaked Object [%s] with key [%s] has been processed. stop polling", new Object[]{r2.b, r2.a});
            goto L22
        L37:
            s.i("DestroyedObjRefWatcher", "Memory Analyze  is In Process, detection was delayed.", new Object[0]);
            goto L22
        L34:
            s.f("DestroyedObjRefWatcher", "Object with key [%s] should be recycled but actually still exists in %s times, wait for next detection to confirm.", new Object[]{r2.a, Integer.valueOf(r2.d)});
            this.a.o();
            goto L22
        L30:
            s.h("DestroyedObjRefWatcher", "Object with key [%s] was already recycled.", new Object[]{r2.a});
        L31:
            r1.remove();
            goto L22
        L26:
            if (r3.c(r2.b) == false) goto L28;
            s.h("DestroyedObjRefWatcher", "object with key [%s] was already published.", new Object[]{r2.b});
            goto L31
        L39:
            this.a.o();
            goto L13
        }
    }

    public b(@NonNull JavaLeakPlugin r8) {
        super(r8);
        this.j = new a(this);
        this.k = new c(this);
        this.i = new ConcurrentLinkedQueue();
        HandlerThread r0 = SwordExecutor.a.o("destroyed_watcher", 10);
        this.b = r0;
        this.c = new Handler(r0.getLooper());
        this.g = ((JavaLeakConfig) r8.config).getBgScanIntervalMillis();
        this.f = ((JavaLeakConfig) r8.config).getMaxRedetectTimes();
        this.h = ((JavaLeakConfig) r8.config).getScanIntervalMillis();
        if (i.a("leak_canary_open", t.e()) == false) goto L5;
        s.f("DestroyedObjRefWatcher", "leakcanary_monitor is true, start watcher", new Object[0]);
        this.h = ((long) i.f("leak_scan_threshold", 60)) * 1000;
        this.g = ((long) i.f("leak_scan_threshold", 60)) * 1000;
    L6:
        this.d = new RetryableTaskExecutor(((JavaLeakConfig) r8.config).getScanIntervalMillis(), r0);
        d r9 = t.f;
        if (r9 == null) goto L10;
        r9.c(new C0304b(this));
        return;
    L10:
        return;
    L5:
        s.f("DestroyedObjRefWatcher", "leakcanary_monitor is false, stop watcher", new Object[0]);
        goto L6
    }

    static /* bridge */ /* synthetic */ long c(b r2) {
        return r2.g;
    }

    static /* bridge */ /* synthetic */ ConcurrentLinkedQueue d(b r0) {
        return r0.i;
    }

    static /* bridge */ /* synthetic */ RetryableTaskExecutor e(b r0) {
        return r0.d;
    }

    static /* bridge */ /* synthetic */ long f(b r2) {
        return r2.h;
    }

    static /* bridge */ /* synthetic */ Handler g(b r0) {
        return r0.c;
    }

    static /* bridge */ /* synthetic */ int h(b r0) {
        return r0.f;
    }

    static /* bridge */ /* synthetic */ RetryableTaskExecutor.RetryableTask i(b r0) {
        return r0.k;
    }

    static /* bridge */ /* synthetic */ void j(b r0, Object r1) {
        r0.l(r1);
    }

    static /* synthetic */ Plugin k(b r0) {
        return r0.b();
    }

    private void l(Object r8) {
        String r0 = r8.getClass().getName();
        f r1 = t.h;
        if (r1 != null) goto L5;
    L8:
        UUID r2 = UUID.randomUUID();
        this.i.add(new com.duowan.sword.plugin.javaoom.watcher.a("DESTROYED_OBJ_REFKEY_" + r0 + '_' + Long.toHexString(r2.getMostSignificantBits()) + Long.toHexString(r2.getLeastSignificantBits()), r8, r0));
        ConcurrentLinkedQueue<com.duowan.sword.plugin.javaoom.watcher.a> r9 = this.i;
        monitor-enter(r9);
        this.i.notifyAll();     // Catch: Throwable -> L14
        monitor-exit(r9);     // Catch: Throwable -> L14
        s.a("DestroyedObjRefWatcher", "mDestroyedObjInfos add %s", new Object[]{r0});
        return;
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r1.c(r0) == false) goto L8;
        s.f("DestroyedObjRefWatcher", "object leak with name %s had published, just ignore", new Object[]{r0});
    }

    private void m() {
        this.d.c(this.k);
    }

    private void n() {
        b().setObjectDestroyedListener(null);
        p();
    }

    private void p() {
        this.d.b();
        this.i.clear();
    }

    public void o() {
        s.a("DestroyedObjRefWatcher", "triggering gc...", new Object[0]);
        Runtime.getRuntime().gc();
        Thread.sleep(100);     // Catch: InterruptedException -> L5
    L7:
        Runtime.getRuntime().runFinalization();
        s.a("DestroyedObjRefWatcher", "gc was triggered.", new Object[0]);
        return;
    L5:
        e = move-exception;
        s.c("DestroyedObjRefWatcher", e, "", new Object[0]);
        goto L7
    }

    public void q() {
        n();
        b().setObjectDestroyedListener(this.j);
        m();
        s.f("DestroyedObjRefWatcher", "watcher is started.", new Object[0]);
    }
}
