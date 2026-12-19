package com.yy.base.taskexecutor;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.hook.ThreadHookHelper;
import com.yy.base.taskexecutor.threadpool.ExecutorTypeEnum;
import com.yy.base.taskexecutor.threadpool.ThreadPoolManager;
import com.yy.base.taskexecutor.threadpool.YYNormalScheduledThreadPoolExecutor;
import com.yy.base.utils.d1;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes5.dex */
public class u {

    @Deprecated
    public static final int a = 0;
    private static final int b = 0;
    public static final int c = 0;
    private static final com.yy.base.taskexecutor.c d = null;
    private static final com.yy.base.taskexecutor.c e = null;
    private static final com.yy.base.taskexecutor.c f = null;
    private static final HashMap<Runnable, f> g = null;
    private static volatile ThreadPoolExecutor h;
    private static volatile ScheduledThreadPoolExecutor i;
    private static volatile ThreadPoolExecutor j;
    private static volatile com.yy.base.taskexecutor.e k;
    private static Thread l;
    private static HandlerThread m;
    private static volatile Handler n;
    private static Object o;
    private static volatile boolean p;
    private static final Object q = null;
    public static volatile com.yy.base.taskexecutor.h r;
    private static Handler s;
    private static HandlerThread t;
    static h u;
    private static g v;

    class a extends com.yy.base.taskexecutor.b {

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.u$a$a, reason: collision with other inner class name */
        class RunnableC0841a implements Runnable {
            final /* synthetic */ Throwable a;
            final /* synthetic */ a b;

            RunnableC0841a(a r1, Throwable r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new RuntimeException(u.J(this.a), this.a);
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            /*  JADX ERROR: Simple mode code generation failed
                java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
                	at java.base/jdk.internal.util.Preconditions.outOfBounds(Unknown Source)
                	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Unknown Source)
                	at java.base/jdk.internal.util.Preconditions.checkIndex(Unknown Source)
                	at java.base/java.util.Objects.checkIndex(Unknown Source)
                	at java.base/java.util.ArrayList.get(Unknown Source)
                	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
                	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:320)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:297)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                */
            /*
                Method dump skipped, instruction units count: 227
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.yy.base.taskexecutor.u.a.run():void");
        }
    }

    class b extends com.yy.base.taskexecutor.b {
        final /* synthetic */ com.yy.base.taskexecutor.b p;

        b(com.yy.base.taskexecutor.b r1) {
            this.p = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.taskexecutor.c r0 = u.a();
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (u.a().h() <= 0) goto L7;
            u.a().f(this);     // Catch: Throwable -> L10
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L10
            u.f(this.p);
        }
    }

    class c implements Runnable {
        final /* synthetic */ Throwable a;

        c(Throwable r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new RuntimeException(u.J(this.a), this.a);
        }
    }

    class d implements com.yy.base.taskexecutor.h {
        d() {
        }

        public void a(Runnable r1, long r2, long r4) {
            u.r(r1, r2);
        }

        @Override // com.yy.base.taskexecutor.h
        public void b(Runnable r1) {
            u.Z(r1);
        }

        @Override // com.yy.base.taskexecutor.h
        public void execute(Runnable r1) {
            u.q(r1);
        }

        @Override // com.yy.base.taskexecutor.h
        public void execute(Runnable r7, long r8) {
            a(r7, r8, 2147483647L);
        }
    }

    class e extends com.yy.base.taskexecutor.b {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.i <= 0) goto L8;
            h r0 = u.u;
            if (r0 == null) goto L8;
            r0.c(this);
        L8:
            if (u.c() == null) goto L18;
            u.c().f(this);
        L18:
            this.a.run();     // Catch: Throwable -> L12
        L14:
            h r1 = u.u;
            if (r1 == null) goto L20;
            r1.g(this);
            return;
        L20:
            return;
        L12:
            th = move-exception;
            com.yy.base.a.d("YYTask", th);
            goto L14
        }
    }

    private static class f implements MessageQueue.IdleHandler {
        private static final MessageQueue c = null;
        private static final Handler d = null;
        private Runnable a;
        private final Runnable b;

        class a implements Runnable {
            final /* synthetic */ f a;

            /* JADX INFO: renamed from: com.yy.base.taskexecutor.u$f$a$a, reason: collision with other inner class name */
            class RunnableC0842a implements Runnable {
                final /* synthetic */ Throwable a;
                final /* synthetic */ a b;

                RunnableC0842a(a r1, Throwable r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    throw new RuntimeException(u.J(this.a), this.a);
                }
            }

            a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (f.b() == null) goto L24;
                f.b().removeIdleHandler(this.a);
            L24:
                f.a(this.a).run();     // Catch: Throwable -> L7
            L12:
                HashMap r0 = u.d();
                monitor-enter(r0);
            L19:
                th = move-exception;
                throw th;
            L15:
                if (u.d().size() <= 0) goto L17;
                u.d().remove(f.a(this.a));     // Catch: Throwable -> L19
            L17:
                monitor-exit(r0);     // Catch: Throwable -> L19
                return;
            L7:
                th = move-exception;
                if (com.yy.base.g.f == false) goto L11;
                u.F().post(new RunnableC0842a(this, th));
            L11:
                com.yy.base.a.d("YYTaskExecutor CustomIdelHandler error:", th);
                Log.e("CustomIdel error:", th.toString());
                goto L12
            }
        }

        class b implements Runnable {
            final /* synthetic */ Throwable a;
            final /* synthetic */ f b;

            b(f r1, Throwable r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new RuntimeException(u.J(this.a), this.a);
            }
        }

        static {
            c = (MessageQueue) com.yy.base.taskexecutor.util.b.a(Looper.getMainLooper(), "mQueue");
            d = new com.yy.base.taskexecutor.e("IdleHandler", Looper.getMainLooper());
        }

        public f(Runnable r2) {
            this.b = new a(this);
            this.a = r2;
        }

        static /* bridge */ /* synthetic */ Runnable a(f r0) {
            return r0.a;
        }

        static /* bridge */ /* synthetic */ MessageQueue b() {
            return c;
        }

        public void c() {
            MessageQueue r0 = c;
            if (r0 == null) goto L7;
            d.postDelayed(this.b, 10000);
            r0.addIdleHandler(this);
            return;
        L7:
            throw new Error("CustomIdelHandler main thread queue is null!");
        }

        public void d() {
            MessageQueue r0 = c;
            if (r0 == null) goto L6;
            r0.removeIdleHandler(this);
            d.removeCallbacks(this.b);
            return;
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            d.removeCallbacks(this.b);
            this.a.run();     // Catch: Throwable -> L5
        L10:
            HashMap r0 = u.d();
            monitor-enter(r0);
        L18:
            th = move-exception;
            throw th;
        L13:
            if (u.d().size() <= 0) goto L15;
            u.d().remove(this.a);     // Catch: Throwable -> L18
        L15:
            monitor-exit(r0);     // Catch: Throwable -> L18
            return false;
        L5:
            th = move-exception;
            if (com.yy.base.g.f == false) goto L9;
            u.F().post(new b(this, th));
        L9:
            com.yy.base.a.d("YYTaskExecutor CustomIdelHandler error:", th);
            Log.e("CustomIdel error:", th.toString());
            goto L10
        }
    }

    public interface g {
        com.yy.base.taskexecutor.h a(String r1);
    }

    public interface h {
        void a(Throwable r1, com.yy.base.taskexecutor.b r2);

        void b(@Nullable Runnable r1, int r2, int r3);

        void c(com.yy.base.taskexecutor.b r1);

        void d(com.yy.base.taskexecutor.b r1, @Nullable ThreadPoolExecutor r2);

        void e(com.yy.base.taskexecutor.b r1, @Nullable ThreadPoolExecutor r2);

        void f();

        void g(com.yy.base.taskexecutor.b r1);
    }

    public static abstract class i implements Runnable {
        private Object mArg;
        public boolean needStat;

        public i() {
            this.needStat = true;
        }

        public Object getArg() {
            return this.mArg;
        }

        public void setArg(Object r1) {
            this.mArg = r1;
        }
    }

    static {
        a = q.a;
        if (com.yy.base.utils.u.f() > 4) goto L5;
    L7:
        int r0 = 15;
    L8:
        b = r0;
        c = G();
        d = new com.yy.base.taskexecutor.c();
        e = new com.yy.base.taskexecutor.c();
        if (P() == false) goto L11;
        com.yy.base.taskexecutor.c r1 = new com.yy.base.taskexecutor.c();
    L12:
        f = r1;
        g = new HashMap();
        h = null;
        i = null;
        j = null;
        l = null;
        m = null;
        n = null;
        o = new Object();
        p = true;
        q = new Object();
        r = null;
        v = null;
        return;
    L11:
        r1 = null;
        goto L12
    L5:
        if (com.yy.base.g.c() == true) goto L7;
        r0 = 20;
        goto L8
    }

    public u() {
    }

    public static com.yy.base.taskexecutor.h A() {
        if (r == null) goto L7;
        return r;
    L7:
        monitor-enter(u.class);
    L14:
        th = move-exception;
        throw th;
    L9:
        if (r != null) goto L11;
        r = i("YYTask_DefaultIdle");     // Catch: Throwable -> L14
    L11:
        com.yy.base.taskexecutor.h r1 = r;     // Catch: Throwable -> L14
        monitor-exit(u.class);     // Catch: Throwable -> L14
        return r1;
    }

    static Handler B() {
        if (n != null) goto L5;
        Object r0 = o;
        monitor-enter(r0);
    L19:
        th = move-exception;
        throw th;
    L9:
        if (n == null) goto L14;
        Handler r1 = n;     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        return r1;
    L14:
        if (m != null) goto L16;
        HandlerThread r2 = new HandlerThread("DelayExecuteQueueThread", a);     // Catch: Throwable -> L19
        m = r2;     // Catch: Throwable -> L19
        r2.start();     // Catch: Throwable -> L19
        n = new Handler(m.getLooper());     // Catch: Throwable -> L19
    L16:
        Handler r3 = n;     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        return r3;
    L5:
        return n;
    }

    public static ExecutorService C() {
        return ThreadPoolManager.m().p(ExecutorTypeEnum.HIGH_EXECUTOR.getType());
    }

    public static synchronized Handler D() {
        monitor-enter(u.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (s != null) goto L7;
        HandlerThread r1 = new HandlerThread("YYTaskSubThreadHandler");     // Catch: Throwable -> L10
        t = r1;     // Catch: Throwable -> L10
        r1.start();     // Catch: Throwable -> L10
        s = new Handler(t.getLooper());     // Catch: Throwable -> L10
    L7:
        Handler r2 = s;     // Catch: Throwable -> L10
        monitor-exit(u.class);
        return r2;
    }

    public static ThreadPoolExecutor E() {
        return ThreadPoolManager.m().p(ExecutorTypeEnum.LOW_EXECUTOR.getType());
    }

    protected static com.yy.base.taskexecutor.e F() {
        if (k != null) goto L6;
        k = new com.yy.base.taskexecutor.e("MainThreadHandler", Looper.getMainLooper());
    L6:
        return k;
    }

    private static int G() {
        int r1 = 30;
        if (d1.q() == true) goto L5;
        int r0 = -1;
    L13:
        if (r0 < b) goto L15;
        return r0;
    L15:
        if (com.yy.base.utils.u.f() > 4) goto L17;
    L19:
        r1 = 20;
    L21:
        return r1;
    L17:
        if (com.yy.base.g.c() == true) goto L19;
    L5:
        if (com.yy.base.g.c() == false) goto L7;
    L10:
        r0 = d1.l("maxthreadnum_lowphone", 20);
        goto L13
    L7:
        if (com.yy.base.utils.u.f() <= 0) goto L10;
        r0 = d1.l("maxthreadnum", 30);
        goto L13
    }

    public static ExecutorService H() {
        return ThreadPoolManager.m().p(ExecutorTypeEnum.NORMAL_EXECUTOR.getType());
    }

    static ScheduledThreadPoolExecutor I() {
        if (i != null) goto L6;
        N();
    L6:
        return i;
    }

    static String J(Throwable r0) {
        return Log.getStackTraceString(r0);
    }

    public static int K() {
        return e.h();
    }

    private static ThreadPoolExecutor L() {
        if (h != null) goto L6;
        N();
    L6:
        return h;
    }

    private static ThreadPoolExecutor M() {
        if (j == null) goto L7;
        return j;
    L7:
        monitor-enter(u.class);
    L16:
        th = move-exception;
        throw th;
    L9:
        if (j == null) goto L13;
        ThreadPoolExecutor r1 = j;     // Catch: Throwable -> L16
        monitor-exit(u.class);     // Catch: Throwable -> L16
        return r1;
    L13:
        j = ThreadPoolManager.m().p(com.yy.base.taskexecutor.threadpool.f.b);     // Catch: Throwable -> L16
        ThreadPoolExecutor r2 = j;     // Catch: Throwable -> L16
        monitor-exit(u.class);     // Catch: Throwable -> L16
        return r2;
    }

    private static void N() {
        if (h != null) goto L5;
    L7:
        Object r0 = q;
        monitor-enter(r0);
    L25:
        th = move-exception;
        throw th;
    L10:
        if (h != null) goto L13;
        h = ThreadPoolManager.m().p(com.yy.base.taskexecutor.threadpool.f.a);     // Catch: Throwable -> L25
    L13:
        if (i != null) goto L23;
        ThreadPoolExecutor r1 = ThreadPoolManager.m().p(ExecutorTypeEnum.NORMAL_SCHEDULE.getType());     // Catch: Throwable -> L25
        if ((r1 instanceof ScheduledThreadPoolExecutor) == false) goto L19;
        ScheduledThreadPoolExecutor r2 = (ScheduledThreadPoolExecutor) r1;     // Catch: Throwable -> L25
    L17:
        i = r2;     // Catch: Throwable -> L25
        goto L23
    L19:
        if (com.yy.base.g.f == false) goto L21;
        YYNormalScheduledThreadPoolExecutor.UncaughtThrowableStrategy r3 = YYNormalScheduledThreadPoolExecutor.UncaughtThrowableStrategy.THROW;     // Catch: Throwable -> L25
    L22:
        r2 = new YYNormalScheduledThreadPoolExecutor(4, r3, "YYScheduledExecutor");     // Catch: Throwable -> L25
        goto L17
    L21:
        r3 = YYNormalScheduledThreadPoolExecutor.UncaughtThrowableStrategy.LOG;     // Catch: Throwable -> L25
    L23:
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L5:
        if (i == null) goto L7;
    }

    public static boolean O() {
        Thread r0 = Thread.currentThread();
        if (l != null) goto L8;
        Looper r1 = Looper.getMainLooper();
        if (r1 == null) goto L8;
        l = r1.getThread();
    L8:
        if (l != r0) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean P() {
        return false;
    }

    public static ExecutorService Q() {
        return L();
    }

    static void R(Throwable r1, com.yy.base.taskexecutor.b r2) {
        h r0 = u;
        if (r0 == null) goto L6;
        r0.a(r1, r2);
        return;
    }

    public static void S(Runnable r3) {
        T(r3, 0, 10);
    }

    public static void T(Runnable r6, long r7, int r9) {
        w(r6, null, r7, r9, true);
    }

    public static void U(Runnable r2) {
        f r0 = new f(r2);
        HashMap<Runnable, f> r1 = g;
        monitor-enter(r1);
        r1.put(r2, r0);     // Catch: Throwable -> L8
        monitor-exit(r1);     // Catch: Throwable -> L8
        r0.c();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static void V(long r0, Runnable r2) {
        X(r2, r0);
    }

    public static void W(Runnable r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        X(r2, 0);
    }

    public static void X(Runnable r4, long r5) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (u != null) goto L7;
    L19:
        F().postDelayed(r4, r5);
        return;
    L7:
        if (P() == false) goto L19;
        com.yy.base.taskexecutor.b r0 = com.yy.base.taskexecutor.b.f();
        if (r0 != null) goto L11;
        r0 = new e();
    L11:
        r0.a = r4;
        r0.i = r5;
        long r1 = SystemClock.uptimeMillis();
        if (r5 > 0) goto L14;
        r0.g = r1;
        u.c(r0);
    L15:
        com.yy.base.taskexecutor.c r2 = f;
        if (r2 == null) goto L18;
        r2.d(r4, r0);
    L18:
        F().postDelayed(r0, r5);
        return;
    L14:
        r0.g = r1 + r5;
        goto L15
    }

    public static void Y(Runnable r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        F().removeCallbacks(r4);
        f r0 = null;
        HashMap<Runnable, f> r1 = g;
        monitor-enter(r1);
    L19:
        th = move-exception;
        throw th;
    L7:
        if (r1.size() <= 0) goto L9;
        r0 = r1.remove(r4);     // Catch: Throwable -> L19
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L19
        com.yy.base.taskexecutor.c r2 = f;
        if (r2 == null) goto L16;
        com.yy.base.taskexecutor.b r3 = r2.b(r4);
        if (r3 == null) goto L15;
        F().removeCallbacks(r3);
    L15:
        r2.g(r4);
    L16:
        if (r0 == null) goto L24;
        r0.d();
        return;
    }

    public static void Z(Runnable r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.yy.base.taskexecutor.c r0 = d;
        monitor-enter(r0);
        com.yy.base.taskexecutor.b r2 = null;
        if (r0.h() <= 0) goto L9;
        com.yy.base.taskexecutor.b r1 = r0.g(r3);     // Catch: Throwable -> L32
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L32
        if (r1 != null) goto L13;
    L16:
        com.yy.base.taskexecutor.c r4 = e;
        monitor-enter(r4);
    L29:
        th = move-exception;
        throw th;
    L19:
        if (r4.h() <= 0) goto L21;
        r2 = r4.g(r3);     // Catch: Throwable -> L29
    L21:
        monitor-exit(r4);     // Catch: Throwable -> L29
        Y(r3);
        if (r2 == null) goto L42;
        if (h == null) goto L27;
        h.remove(r2);     // Catch: Throwable -> L35
    L27:
        M().remove(r2);     // Catch: Throwable -> L35
        return;
    L43:
        return;
    L42:
        return;
    L13:
        if (n == null) goto L15;
        B().removeCallbacks(r1);
    L15:
        F().removeCallbacks(r1);
        goto L16
    L9:
        r1 = null;
    L32:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ com.yy.base.taskexecutor.c a() {
        return d;
    }

    public static void a0(g r1) {
        if (v == null) goto L6;
        if (r1 == null) goto L6;
        return;
    L6:
        v = r1;
        monitor-enter(u.class);
        r = i("YYTask_DefaultIdle");     // Catch: Throwable -> L11
        monitor-exit(u.class);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ com.yy.base.taskexecutor.c b() {
        return e;
    }

    public static void b0(h r0) {
        u = r0;
    }

    static /* bridge */ /* synthetic */ com.yy.base.taskexecutor.c c() {
        return f;
    }

    public static synchronized void c0() {
        monitor-enter(u.class);
        monitor-exit(u.class);
    }

    static /* bridge */ /* synthetic */ HashMap d() {
        return g;
    }

    static /* bridge */ /* synthetic */ ThreadPoolExecutor e() {
        return h;
    }

    static /* bridge */ /* synthetic */ void f(com.yy.base.taskexecutor.b r0) {
        p(r0);
    }

    public static com.yy.base.taskexecutor.g g(long r2, j r4) {
        return new com.yy.base.taskexecutor.d(r2, false, r4);
    }

    public static com.yy.base.taskexecutor.g h(long r1, boolean r3) {
        return new com.yy.base.taskexecutor.d(r1, r3);
    }

    public static com.yy.base.taskexecutor.h i(String r1) {
        g r0 = v;
        if (r0 == null) goto L7;
        return r0.a(r1);
    L7:
        return new d();
    }

    public static com.yy.base.taskexecutor.i j(Runnable r1, int r2, boolean r3) {
        return new m(r1, r2, r3);
    }

    public static j k() {
        return new o(L());
    }

    public static j l(boolean r3) {
        return new o(L(), r3, true);
    }

    public static j m(boolean r2, boolean r3) {
        return new o(L(), r2, r3);
    }

    public static j n(boolean r1, boolean r2) {
        if (r1 == false) goto L12;
        if (ThreadHookHelper.j() == false) goto L12;
        if (r2 == false) goto L10;
        return new o(ThreadPoolManager.m().p(ExecutorTypeEnum.LOW_SCHEDULE.getType()));
    L10:
        return new o(E());
    L12:
        return k();
    }

    static boolean o() {
        return p;
    }

    private static void p(com.yy.base.taskexecutor.b r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.a != null) goto L7;
        return;
    L7:
        if (h != null) goto L38;
        N();
    L38:
    L30:
        th = move-exception;
        if (com.yy.base.g.f == false) goto L34;
        F().post(new c(th));
    L34:
        com.yy.base.a.d("YYTaskExecutor execute error two:", th);
        return;
    L10:
        if (h.isShutdown() == true) goto L40;
        com.yy.base.taskexecutor.c r0 = e;     // Catch: Throwable -> L30
        monitor-enter(r0);     // Catch: Throwable -> L30
        r0.d(r3.a, r3);     // Catch: Throwable -> L27
        if (u == null) goto L20;
        r3.g = SystemClock.uptimeMillis();     // Catch: Throwable -> L27
        if (com.yy.base.g.f == false) goto L20;
        if (r0.c() == false) goto L20;
        u.f();     // Catch: Throwable -> L27
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L27
    L22:
        if (r3.c != a) goto L25;
        ThreadPoolExecutor r1 = M();     // Catch: Throwable -> L30
    L24:
        r1.execute(r3);     // Catch: Throwable -> L30
        return;
    L25:
        r1 = h;     // Catch: Throwable -> L30
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L30
    }

    public static void q(Runnable r2) {
        r(r2, 0);
    }

    public static void r(Runnable r2, long r3) {
        v(r2, null, r3, 10);
    }

    public static void s(Runnable r1, long r2, int r4) {
        v(r1, null, r2, r4);
    }

    public static void t(Runnable r2, Runnable r3) {
        u(r2, r3, 0);
    }

    public static void u(Runnable r1, Runnable r2, long r3) {
        v(r1, r2, r3, 10);
    }

    public static void v(Runnable r6, Runnable r7, long r8, int r10) {
        w(r6, r7, r8, r10, false);
    }

    public static void w(Runnable r6, Runnable r7, long r8, int r10, boolean r11) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.a.b("YYTaskExecuter", "execute task~: %s", new Object[]{r6.toString()});
    L5:
        if (r6 != null) goto L8;
        return;
    L8:
        if (r8 >= 0) goto L10;
        r8 = 0;
    L10:
        if (r11 == true) goto L24;
        if (r8 > 0) goto L24;
        if (O() == true) goto L24;
        if (ThreadHookHelper.a() == false) goto L24;
        r6.run();
        if (com.yy.base.g.f == false) goto L20;
        com.yy.base.a.b("YYTaskExecuter", "execute task finish in current thread: %s", new Object[]{r6.toString()});
    L20:
        if (r7 == null) goto L51;
        W(r7);
        return;
    L51:
        return;
    L24:
        if (r10 == a) goto L26;
        r10 = 10;
    L26:
        com.yy.base.taskexecutor.b r12 = com.yy.base.taskexecutor.b.f();
        if (r12 != null) goto L29;
        r12 = new a();
    L29:
        r12.a = r6;
        r12.b = r7;
        r12.c = r10;
        if (com.yy.base.g.f == false) goto L35;
        if ((r6 instanceof com.yy.base.taskexecutor.b) == false) goto L35;
        r12.j = false;
    L35:
        if (r8 <= 0) goto L47;
        b r9 = new b(r12);
        r9.a = r6;
        com.yy.base.taskexecutor.c r13 = d;
        monitor-enter(r13);
        r13.d(r6, r9);     // Catch: Throwable -> L44
        monitor-exit(r13);     // Catch: Throwable -> L44
        if (o() == true) goto L43;
        B().postDelayed(r9, r8);
        return;
    L43:
        X(r9, r8);
        return;
    L44:
        th = move-exception;
        throw th;
    L47:
        p(r12);
    }

    public static void x(Runnable r4) {
        v(r4, null, 0, q.a);
    }

    public static void y(Runnable r1) {
        E().execute(r1);
    }

    @Deprecated
    public static void z(Runnable r4) {
        v(r4, null, 0, 10);
    }
}
