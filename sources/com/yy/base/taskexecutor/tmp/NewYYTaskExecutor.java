package com.yy.base.taskexecutor.tmp;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import com.yy.base.g;
import com.yy.base.taskexecutor.n;
import com.yy.base.taskexecutor.u;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class NewYYTaskExecutor {
    private static Handler a;
    protected static final Map<Integer, ExecutorService> b = null;
    private static final Map<Runnable, b> c = null;
    private static final Map<Runnable, Runnable> d = null;
    private static final Map<a, b> e = null;
    private static final Map<a, Runnable> f = null;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ExecutorType {
    }

    public interface a<T> {
        T a() throws Throwable;

        void b(Throwable r1);

        void onSuccess(T r1);
    }

    public static class b<T> implements Runnable, n, Comparable<n> {
        private static volatile int m = 1;
        private static final Object n = null;
        private static int o;
        private static b p;
        private final AtomicInteger a;
        private volatile boolean b;
        private volatile Thread c;
        private long d;
        private f f;
        private a<T> g;
        private Runnable h;
        private b i;
        private int j;
        private int k;
        private final Runnable l;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.f() == false) goto L5;
                return;
            L5:
                if (b.b(this.a) == null) goto L9;
                b.c(this.a);
                b.b(this.a).a();
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.tmp.NewYYTaskExecutor$b$b, reason: collision with other inner class name */
        class RunnableC0840b implements Runnable {
            final /* synthetic */ Object a;
            final /* synthetic */ b b;

            RunnableC0840b(b r1, Object r2) {
                this.b = r1;
                this.a = r2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                b.a(this.b).onSuccess(this.a);
            }
        }

        class c implements Runnable {
            final /* synthetic */ Object a;
            final /* synthetic */ b b;

            c(b r1, Object r2) {
                this.b = r1;
                this.a = r2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                b.a(this.b).onSuccess(this.a);
                this.b.g();
            }
        }

        class d implements Runnable {
            final /* synthetic */ Throwable a;
            final /* synthetic */ b b;

            d(b r1, Throwable r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.a(this.b).b(this.a);
                this.b.g();
            }
        }

        class e implements Runnable {
            final /* synthetic */ Throwable a;
            final /* synthetic */ b b;

            e(b r1, Throwable r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new RuntimeException(this.a);
            }
        }

        public interface f {
            void a();
        }

        static {
            n = new Object();
        }

        public b() {
            this.a = new AtomicInteger(0);
            this.l = new a(this);
            o();
        }

        static /* bridge */ /* synthetic */ a a(b r0) {
            return r0.g;
        }

        static /* bridge */ /* synthetic */ f b(b r0) {
            return r0.f;
        }

        static /* bridge */ /* synthetic */ void c(b r0) {
            r0.p();
        }

        private void i() {
            this.g = null;
            this.h = null;
            this.b = false;
            this.c = null;
            this.a.set(0);
            this.j = 10;
            o();
            this.d = 0;
        }

        private void o() {
            monitor-enter(b.class);
            this.k = m;     // Catch: Throwable -> L7
            m++;     // Catch: Throwable -> L7
            monitor-exit(b.class);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        private void p() {
            if (this.c == null) goto L5;
            com.yy.base.a.q("YYTaskExecutor.Task", "thread [%s] timeout", new Object[]{this.c.getName()});
        L6:
            AtomicInteger r0 = this.a;
            monitor-enter(r0);
        L19:
            th = move-exception;
            throw th;
        L9:
            if (this.a.get() <= 1) goto L12;
            monitor-exit(r0);     // Catch: Throwable -> L19
            return;
        L12:
            this.a.set(6);     // Catch: Throwable -> L19
            monitor-exit(r0);     // Catch: Throwable -> L19
            if (this.c == null) goto L17;
            this.c.interrupt();
        L17:
            g();
            return;
        L5:
            com.yy.base.a.q("YYTaskExecutor.Task", "thread timeout", new Object[0]);
            goto L6
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(n r1) {
            return d(r1);
        }

        public int d(n r2) {
            return r2.getPriority() - this.j;
        }

        public Runnable e() {
            return this.h;
        }

        public boolean f() {
            if (this.a.get() <= 1) goto L5;
            return true;
        L5:
            if (this.h == null) goto L7;
        L9:
            return false;
        L7:
            if (this.g != null) goto L9;
            return true;
        }

        protected void g() {
            NewYYTaskExecutor.c().removeCallbacks(this.l);
            this.f = null;
            h();
        }

        @Override // com.yy.base.taskexecutor.n
        public int getPriority() {
            return this.j;
        }

        void h() {
            i();
            Object r0 = n;
            monitor-enter(r0);
            int r1 = o;     // Catch: Throwable -> L9
            if (r1 >= 100) goto L7;
            this.i = p;     // Catch: Throwable -> L9
            p = this;     // Catch: Throwable -> L9
            o = r1 + 1;     // Catch: Throwable -> L9
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        public int hashCode() {
            return this.k;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.g != null) goto L11;
            if (this.h != null) goto L11;
            if (g.f == false) goto L81;
            com.yy.base.a.q("YYTaskExecutor.Task", "task null can not run !!", new Object[0]);
            return;
        L81:
            return;
        L11:
            if (this.b == true) goto L13;
            NewYYTaskExecutor.a(this.g);
            NewYYTaskExecutor.b(this.h);
            if (this.a.compareAndSet(0, 1) == true) goto L26;
            return;
        L26:
            this.c = Thread.currentThread();
            if (this.f == null) goto L80;
            NewYYTaskExecutor.c().postDelayed(this.l, this.d);
        L80:
        L76:
            this.a.compareAndSet(4, 5);
            return;
        L61:
            th = move-exception;
            if (this.a.compareAndSet(1, 2) == true) goto L66;
            return;
        L66:
            if (this.c == null) goto L69;
            com.yy.base.a.c("YYTaskExecutor.Task", "thread [%s] fail, error:", new Object[]{this.c.getName(), th.getMessage()});
        L69:
            if (this.g == null) goto L71;
            u.W(new d(this, th));
        L72:
            boolean r1 = g.f;
            if (r1 == true) goto L75;
            if (r1 == true) goto L75;
            return;
        L75:
            u.W(new e(this, th));
            return;
        L71:
            g();
            goto L72
        L31:
            if (this.j != (-9999)) goto L78;
        L38:
            a<T> r0 = this.g;     // Catch: Throwable -> L61 InterruptedException -> L76
            if (r0 == null) goto L51;
            T r2 = r0.a();     // Catch: Throwable -> L61 InterruptedException -> L76
            if (this.b == false) goto L48;
            if (this.a.get() == 1) goto L45;
            return;
        L45:
            Runnable r3 = new RunnableC0840b(this, r2);     // Catch: Throwable -> L61 InterruptedException -> L76
        L46:
            u.W(r3);     // Catch: Throwable -> L61 InterruptedException -> L76
            return;
        L48:
            if (this.a.compareAndSet(1, 3) == true) goto L50;
            return;
        L50:
            r3 = new c(this, r2);     // Catch: Throwable -> L61 InterruptedException -> L76
            goto L46
        L51:
            Runnable r4 = this.h;     // Catch: Throwable -> L61 InterruptedException -> L76
            if (r4 == null) goto L59;
            r4.run();     // Catch: Throwable -> L61 InterruptedException -> L76
            if (this.b == false) goto L56;
            return;
        L56:
            if (this.a.compareAndSet(1, 3) == true) goto L58;
            return;
        L58:
            g();     // Catch: Throwable -> L61 InterruptedException -> L76
            return;
        L59:
            com.yy.base.a.q("YYTaskExecutor.Task", "task null can not run !!", new Object[0]);     // Catch: Throwable -> L61 InterruptedException -> L76
            return;
        L78:
            int r5 = Process.getThreadPriority(Process.myTid());     // Catch: Throwable -> L36
            int r6 = com.yy.base.taskexecutor.util.a.a(this.j, true);     // Catch: Throwable -> L36
            if (r5 == r6) goto L38;
            Process.setThreadPriority(r6);     // Catch: Throwable -> L36
        L36:
            th = move-exception;
            com.yy.base.a.c("YYTaskExecutor.Task", "setThreadPriority threw caught throwable", new Object[]{th});     // Catch: Throwable -> L61 InterruptedException -> L76
            goto L38
        L13:
            if (this.c != null) goto L21;
            if (this.a.compareAndSet(0, 1) == true) goto L17;
            return;
        L17:
            this.c = Thread.currentThread();
            if (this.f == null) goto L80;
            com.yy.base.a.q("YYTaskExecutor.Task", "Scheduled task doesn't support timeout.", new Object[0]);
            goto L80
        L21:
            if (this.a.get() == 1) goto L80;
        }
    }

    static {
        b = new HashMap();
        c = new ConcurrentHashMap();
        d = new ConcurrentHashMap();
        e = new ConcurrentHashMap();
        f = new ConcurrentHashMap();
    }

    static /* bridge */ /* synthetic */ void a(a r0) {
        d(r0);
    }

    static /* bridge */ /* synthetic */ void b(Runnable r0) {
        e(r0);
    }

    protected static Handler c() {
        if (a != null) goto L6;
        HandlerThread r0 = new HandlerThread("YYNewTask-scheduled", -2);
        r0.start();
        a = new Handler(r0.getLooper());
    L6:
        return a;
    }

    private static void d(a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Map<a, b> r0 = e;
        if (r0.containsKey(r3) == true) goto L7;
        return;
    L7:
        r0.remove(r3);
        Map<a, Runnable> r1 = f;
        if (r1.containsKey(r3) == false) goto L14;
        Runnable r2 = r1.get(r3);
        if (r2 == null) goto L12;
        c().removeCallbacks(r2);
    L12:
        r1.remove(r3);
        return;
    }

    private static void e(Runnable r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Map<Runnable, b> r0 = c;
        if (r0.containsKey(r3) == true) goto L7;
        return;
    L7:
        r0.remove(r3);
        Map<Runnable, Runnable> r1 = d;
        if (r1.containsKey(r3) == false) goto L14;
        Runnable r2 = r1.get(r3);
        if (r2 == null) goto L12;
        c().removeCallbacks(r2);
    L12:
        r1.remove(r3);
        return;
    }
}
