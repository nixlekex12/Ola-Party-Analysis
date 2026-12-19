package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class q {
    private static final String f = null;
    private final ThreadFactory a;
    private final ScheduledExecutorService b;
    final Map<String, c> c;
    final Map<String, b> d;
    final Object e;

    class a implements ThreadFactory {
        private int a;
        final /* synthetic */ q b;

        a(q r1) {
            this.b = r1;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r4) {
            Thread r5 = com.yy.base.taskexecutor.hook.a.a("\u200bandroidx.work.impl.utils.WorkTimer$1").newThread(r4);
            r5.setName(com.yy.base.taskexecutor.hook.f.f("WorkManager-WorkTimer-thread-" + this.a, "\u200bandroidx.work.impl.utils.WorkTimer$1"));
            this.a = this.a + 1;
            return r5;
        }
    }

    @RestrictTo
    public interface b {
        void b(@NonNull String r1);
    }

    @RestrictTo
    public static class c implements Runnable {
        private final q a;
        private final String b;

        c(@NonNull q r1, @NonNull String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = this.a.e;
            monitor-enter(r0);
        L12:
            th = move-exception;
            throw th;
        L5:
            if (this.a.c.remove(this.b) == null) goto L9;
            b r1 = this.a.d.remove(this.b);     // Catch: Throwable -> L12
            if (r1 == null) goto L10;
            r1.b(this.b);     // Catch: Throwable -> L12
        L10:
            monitor-exit(r0);     // Catch: Throwable -> L12
            return;
        L9:
            androidx.work.j.c().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", new Object[]{this.b}), new Throwable[0]);     // Catch: Throwable -> L12
            goto L10
        }
    }

    static {
        f = androidx.work.j.f("WorkTimer");
    }

    public q() {
        a r0 = new a(this);
        this.a = r0;
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new Object();
        this.b = com.yy.base.taskexecutor.hook.a.k(r0, "\u200bandroidx.work.impl.utils.WorkTimer", "androidx.work.impl.utils.WorkTimer#<init>");
    }

    public void a() {
        if (this.b.isShutdown() == true) goto L6;
        this.b.shutdownNow();
        return;
    }

    public void b(@NonNull String r7, long r8, @NonNull b r10) {
        Object r0 = this.e;
        monitor-enter(r0);
        androidx.work.j.c().a(f, String.format("Starting timer for %s", new Object[]{r7}), new Throwable[0]);     // Catch: Throwable -> L7
        c(r7);     // Catch: Throwable -> L7
        c r1 = new c(this, r7);     // Catch: Throwable -> L7
        this.c.put(r7, r1);     // Catch: Throwable -> L7
        this.d.put(r7, r10);     // Catch: Throwable -> L7
        this.b.schedule(r1, r8, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void c(@NonNull String r7) {
        Object r0 = this.e;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.c.remove(r7) == null) goto L7;
        androidx.work.j.c().a(f, String.format("Stopping timer for %s", new Object[]{r7}), new Throwable[0]);     // Catch: Throwable -> L9
        this.d.remove(r7);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }
}
