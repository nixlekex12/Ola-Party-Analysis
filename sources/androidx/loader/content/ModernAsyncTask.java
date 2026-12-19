package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
abstract class ModernAsyncTask<Params, Progress, Result> {
    private static final ThreadFactory g = null;
    private static final BlockingQueue<Runnable> h = null;
    public static final Executor i = null;
    private static f j;
    private static volatile Executor k;
    private final g<Params, Result> a;
    private final FutureTask<Result> b;
    private volatile Status c;
    final AtomicBoolean d;
    final AtomicBoolean f;

    public static final enum Status extends Enum<Status> {
        private static final /* synthetic */ Status[] $VALUES = null;
        public static final Status FINISHED = null;
        public static final Status PENDING = null;
        public static final Status RUNNING = null;

        static {
            Status r0 = new Status("PENDING", 0);
            PENDING = r0;
            Status r1 = new Status("RUNNING", 1);
            RUNNING = r1;
            Status r3 = new Status("FINISHED", 2);
            FINISHED = r3;
            $VALUES = new Status[]{r0, r1, r3};
        }

        private Status(String r1, int r2) {
            super(r1, r2);
        }

        public static Status valueOf(String r1) {
            return (Status) Enum.valueOf(Status.class, r1);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    static class a implements ThreadFactory {
        private final AtomicInteger a;

        a() {
            this.a = new AtomicInteger(1);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r5) {
            return new com.yy.base.taskexecutor.hook.f(r5, "ModernAsyncTask #" + this.a.getAndIncrement(), "\u200bandroidx.loader.content.ModernAsyncTask$1", "androidx.loader.content.ModernAsyncTask$1#newThread");
        }
    }

    class b extends g<Params, Result> {
        final /* synthetic */ ModernAsyncTask b;

        b(ModernAsyncTask r1) {
            this.b = r1;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.concurrent.Callable
        public Result call() throws Exception {
            this.b.f.set(true);
            Result r2 = null;
            Process.setThreadPriority(10);     // Catch: Throwable -> L6
            r2 = (Result) this.b.b(this.a);
            Binder.flushPendingCommands();     // Catch: Throwable -> L6
            this.b.l(r2);
            return r2;
        L6:
            th = move-exception;
            this.b.d.set(true);     // Catch: Throwable -> L9
            throw th;     // Catch: Throwable -> L9
        L9:
            th = move-exception;
            this.b.l(r2);
            throw th;
        }
    }

    class c extends FutureTask<Result> {
        final /* synthetic */ ModernAsyncTask a;

        c(ModernAsyncTask r1, Callable r2) {
            this.a = r1;
            super(r2);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            Result r1 = get();     // Catch: Throwable -> L5 CancellationException -> L8 ExecutionException -> L9 InterruptedException -> L12
            this.a.m(r1);     // Catch: Throwable -> L5 CancellationException -> L8 ExecutionException -> L9 InterruptedException -> L12
        L18:
            return;
        L12:
            e = move-exception;
            Log.w("AsyncTask", e);
            return;
        L8:
            this.a.m(null);
            return;
        L9:
            e = move-exception;
            throw new RuntimeException("An error occurred while executing doInBackground()", e.getCause());
        L5:
            th = move-exception;
            throw new RuntimeException("An error occurred while executing doInBackground()", th);
        }
    }

    static /* synthetic */ class d {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Status.values().length];
            a = r0;
            r0[Status.RUNNING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[Status.FINISHED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    private static class e<Data> {
        final ModernAsyncTask a;
        final Data[] b;

        e(ModernAsyncTask r1, Data... r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private static class f extends Handler {
        f() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            e r0 = (e) r3.obj;
            int r4 = r3.what;
            if (r4 != 1) goto L5;
            r0.a.d(r0.b[0]);
            return;
        L5:
            if (r4 != 2) goto L11;
            r0.a.k(r0.b);
            return;
        }
    }

    private static abstract class g<Params, Result> implements Callable<Result> {
        Params[] a;

        g() {
        }
    }

    static {
        a r7 = new a();
        g = r7;
        LinkedBlockingQueue r6 = new LinkedBlockingQueue(10);
        h = r6;
        com.yy.base.taskexecutor.hook.g r10 = new com.yy.base.taskexecutor.hook.g(5, TJ.FLAG_FORCESSE3, 1, TimeUnit.SECONDS, r6, r7, "\u200bandroidx.loader.content.ModernAsyncTask", "androidx.loader.content.ModernAsyncTask#<clinit>");
        i = r10;
        k = r10;
    }

    ModernAsyncTask() {
        this.c = Status.PENDING;
        this.d = new AtomicBoolean();
        this.f = new AtomicBoolean();
        b r0 = new b(this);
        this.a = r0;
        this.b = new c(this, r0);
    }

    private static Handler e() {
        monitor-enter(ModernAsyncTask.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (j != null) goto L7;
        j = new f();     // Catch: Throwable -> L10
    L7:
        f r1 = j;     // Catch: Throwable -> L10
        monitor-exit(ModernAsyncTask.class);     // Catch: Throwable -> L10
        return r1;
    }

    public final boolean a(boolean r3) {
        this.d.set(true);
        return this.b.cancel(r3);
    }

    protected abstract Result b(Params... r1);

    public final ModernAsyncTask<Params, Progress, Result> c(Executor r3, Params... r4) {
        if (this.c == Status.PENDING) goto L14;
        int r5 = d.a[this.c.ordinal()];
        if (r5 == 1) goto L13;
        if (r5 == 2) goto L11;
        throw new IllegalStateException("We should never reach this state");
    L11:
        throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
    L13:
        throw new IllegalStateException("Cannot execute task: the task is already running.");
    L14:
        this.c = Status.RUNNING;
        j();
        this.a.a = r4;
        r3.execute(this.b);
        return this;
    }

    void d(Result r2) {
        if (f() == false) goto L5;
        h(r2);
    L6:
        this.c = Status.FINISHED;
        return;
    L5:
        i(r2);
        goto L6
    }

    public final boolean f() {
        return this.d.get();
    }

    protected void g() {
    }

    protected void h(Result r1) {
        g();
    }

    protected void i(Result r1) {
    }

    protected void j() {
    }

    protected void k(Progress... r1) {
    }

    Result l(Result r6) {
        e().obtainMessage(1, new e(this, new Object[]{r6})).sendToTarget();
        return r6;
    }

    void m(Result r2) {
        if (this.f.get() == true) goto L6;
        l(r2);
        return;
    }
}
