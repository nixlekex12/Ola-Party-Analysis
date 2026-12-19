package okhttp3.internal.concurrent;

import com.huawei.hms.android.HwBuildEx;
import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.hook.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class TaskRunner {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final TaskRunner INSTANCE = null;

    @NotNull
    private static final Logger logger = null;

    @NotNull
    private final Backend backend;

    @NotNull
    private final List<TaskQueue> busyQueues;
    private boolean coordinatorWaiting;
    private long coordinatorWakeUpAt;
    private int nextQueueName;

    @NotNull
    private final List<TaskQueue> readyQueues;

    @NotNull
    private final Runnable runnable;

    @Metadata
    public interface Backend {
        void beforeTask(@NotNull TaskRunner r1);

        void coordinatorNotify(@NotNull TaskRunner r1);

        void coordinatorWait(@NotNull TaskRunner r1, long r2);

        void execute(@NotNull Runnable r1);

        long nanoTime();
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final Logger getLogger() {
            return TaskRunner.access$getLogger$cp();
        }
    }

    @Metadata
    public static final class RealBackend implements Backend {

        @NotNull
        private final ThreadPoolExecutor executor;

        public RealBackend(@NotNull ThreadFactory r12) {
            Intrinsics.checkNotNullParameter(r12, "threadFactory");
            this.executor = new g(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), r12, "\u200bokhttp3.internal.concurrent.TaskRunner$RealBackend", "okhttp3.internal.concurrent.TaskRunner$RealBackend#<init>");
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.Backend
        public void beforeTask(@NotNull TaskRunner r2) {
            Intrinsics.checkNotNullParameter(r2, "taskRunner");
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.Backend
        public void coordinatorNotify(@NotNull TaskRunner r2) {
            Intrinsics.checkNotNullParameter(r2, "taskRunner");
            r2.notify();
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.Backend
        public void coordinatorWait(@NotNull TaskRunner r8, long r9) throws InterruptedException {
            Intrinsics.checkNotNullParameter(r8, "taskRunner");
            long r2 = r9 / 1000000;
            long r0 = r9 - (1000000 * r2);
            if (r2 <= 0) goto L5;
        L6:
            r8.wait(r2, (int) r0);
            return;
        L5:
            if (r9 > 0) goto L6;
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.Backend
        public void execute(@NotNull Runnable r2) {
            Intrinsics.checkNotNullParameter(r2, "runnable");
            this.executor.execute(r2);
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.Backend
        public long nanoTime() {
            return System.nanoTime();
        }

        public final void shutdown() {
            this.executor.shutdown();
        }
    }

    static {
        Companion = new Companion(null);
        INSTANCE = new TaskRunner(new RealBackend(Util.threadFactory(Intrinsics.o(Util.okHttpName, " TaskRunner"), true)));
        Logger r0 = Logger.getLogger(TaskRunner.class.getName());
        Intrinsics.checkNotNullExpressionValue(r0, "getLogger(TaskRunner::class.java.name)");
        logger = r0;
    }

    public TaskRunner(@NotNull Backend r2) {
        Intrinsics.checkNotNullParameter(r2, "backend");
        this.backend = r2;
        this.nextQueueName = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        this.busyQueues = new ArrayList();
        this.readyQueues = new ArrayList();
        this.runnable = new TaskRunner$runnable$1(this);
    }

    public static final /* synthetic */ Logger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ void access$runTask(TaskRunner r0, Task r1) {
        r0.runTask(r1);
    }

    private final void afterRun(Task r7, long r8) {
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        TaskQueue r0 = r7.getQueue$okhttp();
        Intrinsics.e(r0);
        if (r0.getActiveTask$okhttp() != r7) goto L12;
        boolean r1 = true;
    L13:
        if (r1 == false) goto L25;
        boolean r2 = r0.getCancelActiveTask$okhttp();
        r0.setCancelActiveTask$okhttp(false);
        r0.setActiveTask$okhttp(null);
        this.busyQueues.remove(r0);
        if (r8 == (-1)) goto L21;
        if (r2 == true) goto L21;
        if (r0.getShutdown$okhttp() == true) goto L21;
        r0.scheduleAndDecide$okhttp(r7, r8, true);
    L21:
        if ((!r0.getFutureTasks$okhttp().isEmpty()) == false) goto L26;
        this.readyQueues.add(r0);
        return;
    L26:
        return;
    L25:
        throw new IllegalStateException("Check failed.".toString());
    L12:
        r1 = false;
        goto L13
    L5:
        if (Thread.holdsLock(this) == true) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    private final void beforeRun(Task r3) {
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        r3.setNextExecuteNanoTime$okhttp(-1);
        TaskQueue r0 = r3.getQueue$okhttp();
        Intrinsics.e(r0);
        r0.getFutureTasks$okhttp().remove(r3);
        this.readyQueues.remove(r0);
        r0.setActiveTask$okhttp(r3);
        this.busyQueues.add(r0);
        return;
    L5:
        if (Thread.holdsLock(this) == true) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    private final void runTask(Task r6) {
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        Thread r0 = Thread.currentThread();
        String r1 = r0.getName();
        r0.setName(f.f(r6.getName(), "\u200bokhttp3.internal.concurrent.TaskRunner"));
        long r2 = r6.runOnce();     // Catch: Throwable -> L19
        monitor-enter(this);
        afterRun(r6, r2);     // Catch: Throwable -> L16
        Unit r7 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(this);
        r0.setName(f.f(r1, "\u200bokhttp3.internal.concurrent.TaskRunner"));
        return;
    L16:
        th = move-exception;
        throw th;
    L19:
        th = move-exception;
        monitor-enter(this);
        afterRun(r6, -1);     // Catch: Throwable -> L25
        Unit r8 = Unit.a;     // Catch: Throwable -> L25
        r0.setName(f.f(r1, "\u200bokhttp3.internal.concurrent.TaskRunner"));
        throw th;
    L25:
        th = move-exception;
        throw th;
    L5:
        if (Thread.holdsLock(this) == false) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    @NotNull
    public final List<TaskQueue> activeQueues() {
        monitor-enter(this);
        List<TaskQueue> r0 = r.A0(this.busyQueues, this.readyQueues);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final Task awaitTaskToRun() {
        if (Util.assertionsEnabled == false) goto L10;
        if (Thread.holdsLock(this) == true) goto L10;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    L10:
        if (this.readyQueues.isEmpty() == true) goto L11;
        long r2 = this.backend.nanoTime();
        long r4 = Long.MAX_VALUE;
        Iterator<TaskQueue> r0 = this.readyQueues.iterator();
        Task r6 = null;
    L14:
        if (r0.hasNext() == false) goto L21;
        Task r7 = r0.next().getFutureTasks$okhttp().get(0);
        long r10 = Math.max(0, r7.getNextExecuteNanoTime$okhttp() - r2);
        if (r10 > 0) goto L17;
        if (r6 != null) goto L19;
        r6 = r7;
        goto L14
    L19:
        boolean r1 = true;
    L22:
        if (r6 != null) goto L23;
        if (this.coordinatorWaiting == true) goto L34;
        this.coordinatorWaiting = true;
        this.coordinatorWakeUpAt = r2 + r4;
        this.backend.coordinatorWait(this, r4);     // Catch: Throwable -> L40 InterruptedException -> L42
    L39:
        this.coordinatorWaiting = false;
    L42:
        cancelAll();     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        this.coordinatorWaiting = false;
        throw th;
    L34:
        if (r4 >= (this.coordinatorWakeUpAt - r2)) goto L36;
        this.backend.coordinatorNotify(this);
    L36:
        return null;
    L23:
        beforeRun(r6);
        if (r1 == false) goto L26;
    L29:
        this.backend.execute(this.runnable);
    L30:
        return r6;
    L26:
        if (this.coordinatorWaiting == true) goto L30;
        if ((!this.readyQueues.isEmpty()) == false) goto L30;
    L17:
        r4 = Math.min(r10, r4);
        goto L14
    L21:
        r1 = false;
        goto L22
    L11:
        return null;
    }

    public final void cancelAll() {
        int r0 = this.busyQueues.size() - 1;
        if (r0 < 0) goto L8;
    L4:
        int r1 = r0 - 1;
        this.busyQueues.get(r0).cancelAllAndDecide$okhttp();
        if (r1 < 0) goto L8;
        r0 = r1;
    L8:
        int r2 = this.readyQueues.size() - 1;
        if (r2 < 0) goto L16;
    L10:
        int r3 = r2 - 1;
        TaskQueue r4 = this.readyQueues.get(r2);
        r4.cancelAllAndDecide$okhttp();
        if (r4.getFutureTasks$okhttp().isEmpty() == false) goto L13;
        this.readyQueues.remove(r2);
    L13:
        if (r3 < 0) goto L19;
        r2 = r3;
        goto L10
    L19:
        return;
    }

    @NotNull
    public final Backend getBackend() {
        return this.backend;
    }

    public final void kickCoordinator$okhttp(@NotNull TaskQueue r3) {
        Intrinsics.checkNotNullParameter(r3, "taskQueue");
        if (Util.assertionsEnabled == false) goto L10;
        if (Thread.holdsLock(this) == true) goto L10;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    L10:
        if (r3.getActiveTask$okhttp() != null) goto L16;
        if ((!r3.getFutureTasks$okhttp().isEmpty()) == false) goto L14;
        Util.addIfAbsent(this.readyQueues, r3);
        goto L16
    L14:
        this.readyQueues.remove(r3);
    L16:
        if (this.coordinatorWaiting == false) goto L18;
        this.backend.coordinatorNotify(this);
        return;
    L18:
        this.backend.execute(this.runnable);
    }

    @NotNull
    public final TaskQueue newQueue() {
        monitor-enter(this);
        int r0 = this.nextQueueName;     // Catch: Throwable -> L7
        this.nextQueueName = r0 + 1;     // Catch: Throwable -> L7
        monitor-exit(this);
        return new TaskQueue(this, Intrinsics.o("Q", Integer.valueOf(r0)));
    L7:
        th = move-exception;
        throw th;
    }
}
