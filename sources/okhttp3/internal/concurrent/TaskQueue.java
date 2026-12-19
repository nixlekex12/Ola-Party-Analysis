package okhttp3.internal.concurrent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class TaskQueue {

    @Nullable
    private Task activeTask;
    private boolean cancelActiveTask;

    @NotNull
    private final List<Task> futureTasks;

    @NotNull
    private final String name;
    private boolean shutdown;

    @NotNull
    private final TaskRunner taskRunner;

    @Metadata
    private static final class AwaitIdleTask extends Task {

        @NotNull
        private final CountDownLatch latch;

        public AwaitIdleTask() {
            super(Intrinsics.o(Util.okHttpName, " awaitIdle"), false);
            this.latch = new CountDownLatch(1);
        }

        @NotNull
        public final CountDownLatch getLatch() {
            return this.latch;
        }

        @Override // okhttp3.internal.concurrent.Task
        public long runOnce() {
            this.latch.countDown();
            return -1;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.concurrent.TaskQueue$execute$1, reason: invalid class name */
    @Metadata
    public static final class AnonymousClass1 extends Task {
        final /* synthetic */ Function0<Unit> $block;
        final /* synthetic */ boolean $cancelable;
        final /* synthetic */ String $name;

        public AnonymousClass1(String r1, boolean r2, Function0<Unit> r3) {
            this.$name = r1;
            this.$cancelable = r2;
            this.$block = r3;
            super(r1, r2);
        }

        @Override // okhttp3.internal.concurrent.Task
        public long runOnce() {
            this.$block.invoke();
            return -1;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.concurrent.TaskQueue$schedule$2, reason: invalid class name */
    @Metadata
    public static final class AnonymousClass2 extends Task {
        final /* synthetic */ Function0<Long> $block;
        final /* synthetic */ String $name;

        public AnonymousClass2(String r3, Function0<Long> r4) {
            this.$name = r3;
            this.$block = r4;
            super(r3, false, 2, null);
        }

        @Override // okhttp3.internal.concurrent.Task
        public long runOnce() {
            return this.$block.invoke().longValue();
        }
    }

    public TaskQueue(@NotNull TaskRunner r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "taskRunner");
        Intrinsics.checkNotNullParameter(r3, "name");
        this.taskRunner = r2;
        this.name = r3;
        this.futureTasks = new ArrayList();
    }

    public static /* synthetic */ void execute$default(TaskQueue r0, String r1, long r2, boolean r4, Function0 r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r4 = true;
    L8:
        Intrinsics.checkNotNullParameter(r1, "name");
        Intrinsics.checkNotNullParameter(r5, "block");
        r0.schedule(new AnonymousClass1(r1, r4, r5), r2);
    }

    public static /* synthetic */ void schedule$default(TaskQueue r0, String r1, long r2, Function0 r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L5;
        r2 = 0;
    L5:
        Intrinsics.checkNotNullParameter(r1, "name");
        Intrinsics.checkNotNullParameter(r4, "block");
        r0.schedule(new AnonymousClass2(r1, r4), r2);
    }

    public static /* synthetic */ void schedule$default(TaskQueue r0, Task r1, long r2, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = 0;
    L5:
        r0.schedule(r1, r2);
    }

    public final void cancelAll() {
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        TaskRunner r0 = this.taskRunner;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L12:
        if (cancelAllAndDecide$okhttp() == false) goto L14;
        getTaskRunner$okhttp().kickCoordinator$okhttp(this);     // Catch: Throwable -> L17
    L14:
        Unit r1 = Unit.a;     // Catch: Throwable -> L17
        monitor-exit(r0);
        return;
    L5:
        if (Thread.holdsLock(this) == false) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final boolean cancelAllAndDecide$okhttp() {
        Task r0 = this.activeTask;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (r0.getCancelable() == false) goto L7;
        this.cancelActiveTask = true;
    L7:
        boolean r1 = false;
        int r2 = this.futureTasks.size() - 1;
        if (r2 < 0) goto L18;
    L9:
        int r3 = r2 - 1;
        if (this.futureTasks.get(r2).getCancelable() == false) goto L15;
        Task r4 = this.futureTasks.get(r2);
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE) == false) goto L14;
        TaskLoggerKt.access$log(r4, this, "canceled");
    L14:
        this.futureTasks.remove(r2);
        r1 = true;
    L15:
        if (r3 < 0) goto L18;
        r2 = r3;
    L18:
        return r1;
    }

    public final void execute(@NotNull String r2, long r3, boolean r5, @NotNull Function0<Unit> r6) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r6, "block");
        schedule(new AnonymousClass1(r2, r5, r6), r3);
    }

    @Nullable
    public final Task getActiveTask$okhttp() {
        return this.activeTask;
    }

    public final boolean getCancelActiveTask$okhttp() {
        return this.cancelActiveTask;
    }

    @NotNull
    public final List<Task> getFutureTasks$okhttp() {
        return this.futureTasks;
    }

    @NotNull
    public final String getName$okhttp() {
        return this.name;
    }

    @NotNull
    public final List<Task> getScheduledTasks() {
        TaskRunner r0 = this.taskRunner;
        monitor-enter(r0);
        List<Task> r1 = r.U0(getFutureTasks$okhttp());     // Catch: Throwable -> L7
        monitor-exit(r0);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean getShutdown$okhttp() {
        return this.shutdown;
    }

    @NotNull
    public final TaskRunner getTaskRunner$okhttp() {
        return this.taskRunner;
    }

    @NotNull
    public final CountDownLatch idleLatch() {
        TaskRunner r0 = this.taskRunner;
        monitor-enter(r0);
    L30:
        th = move-exception;
        throw th;
    L5:
        if (getActiveTask$okhttp() == null) goto L7;
    L11:
        Task r1 = getActiveTask$okhttp();     // Catch: Throwable -> L30
        if ((r1 instanceof AwaitIdleTask) == false) goto L16;
        CountDownLatch r2 = ((AwaitIdleTask) r1).getLatch();     // Catch: Throwable -> L30
        monitor-exit(r0);
        return r2;
    L16:
        Iterator<Task> r3 = getFutureTasks$okhttp().iterator();     // Catch: Throwable -> L30
    L18:
        if (r3.hasNext() == false) goto L24;
        Task r4 = r3.next();     // Catch: Throwable -> L30
        if ((r4 instanceof AwaitIdleTask) == false) goto L18;
        CountDownLatch r5 = ((AwaitIdleTask) r4).getLatch();     // Catch: Throwable -> L30
        monitor-exit(r0);
        return r5;
    L24:
        AwaitIdleTask r6 = new AwaitIdleTask();     // Catch: Throwable -> L30
        if (scheduleAndDecide$okhttp(r6, 0, false) == false) goto L27;
        getTaskRunner$okhttp().kickCoordinator$okhttp(this);     // Catch: Throwable -> L30
    L27:
        CountDownLatch r7 = r6.getLatch();     // Catch: Throwable -> L30
        monitor-exit(r0);
        return r7;
    L7:
        if (getFutureTasks$okhttp().isEmpty() == false) goto L11;
        CountDownLatch r8 = new CountDownLatch(0);     // Catch: Throwable -> L30
        monitor-exit(r0);
        return r8;
    }

    public final void schedule(@NotNull String r2, long r3, @NotNull Function0<Long> r5) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r5, "block");
        schedule(new AnonymousClass2(r2, r5), r3);
    }

    public final void schedule(@NotNull Task r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "task");
        TaskRunner r0 = this.taskRunner;
        monitor-enter(r0);
    L24:
        th = move-exception;
        throw th;
    L5:
        if (getShutdown$okhttp() == false) goto L19;
        if (r3.getCancelable() == false) goto L14;
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE) == false) goto L11;
        TaskLoggerKt.access$log(r3, this, "schedule canceled (queue is shutdown)");     // Catch: Throwable -> L24
    L11:
        monitor-exit(r0);
        return;
    L14:
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE) == false) goto L17;
        TaskLoggerKt.access$log(r3, this, "schedule failed (queue is shutdown)");     // Catch: Throwable -> L24
    L17:
        throw new RejectedExecutionException();     // Catch: Throwable -> L24
    L19:
        if (scheduleAndDecide$okhttp(r3, r4, false) == false) goto L21;
        getTaskRunner$okhttp().kickCoordinator$okhttp(this);     // Catch: Throwable -> L24
    L21:
        Unit r5 = Unit.a;     // Catch: Throwable -> L24
        monitor-exit(r0);
    }

    public final boolean scheduleAndDecide$okhttp(@NotNull Task r11, long r12, boolean r14) {
        Intrinsics.checkNotNullParameter(r11, "task");
        r11.initQueue$okhttp(this);
        long r0 = this.taskRunner.getBackend().nanoTime();
        long r2 = r0 + r12;
        int r4 = this.futureTasks.indexOf(r11);
        if (r4 != (-1)) goto L5;
    L11:
        r11.setNextExecuteNanoTime$okhttp(r2);
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE) == false) goto L18;
        long r3 = r2 - r0;
        if (r14 == false) goto L16;
        String r15 = TaskLoggerKt.formatDuration(r3);
        String r5 = "run again after ";
    L17:
        TaskLoggerKt.access$log(r11, this, Intrinsics.o(r5, r15));
        goto L18
    L16:
        r15 = TaskLoggerKt.formatDuration(r3);
        r5 = "scheduled after ";
    L18:
        Iterator<Task> r16 = this.futureTasks.iterator();
        int r6 = 0;
    L20:
        if (r16.hasNext() == false) goto L28;
        if ((r16.next().getNextExecuteNanoTime$okhttp() - r0) <= r12) goto L24;
        boolean r7 = true;
    L25:
        if (r7 == true) goto L29;
        r6 = r6 + 1;
    L29:
        if (r6 != (-1)) goto L31;
        r6 = this.futureTasks.size();
    L31:
        this.futureTasks.add(r6, r11);
        if (r6 != 0) goto L37;
        return true;
    L37:
        return false;
    L24:
        r7 = false;
        goto L25
    L28:
        r6 = -1;
        goto L29
    L5:
        if (r11.getNextExecuteNanoTime$okhttp() <= r2) goto L7;
        this.futureTasks.remove(r4);
        goto L11
    L7:
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE) == false) goto L9;
        TaskLoggerKt.access$log(r11, this, "already scheduled");
    L9:
        return false;
    }

    public final void setActiveTask$okhttp(@Nullable Task r1) {
        this.activeTask = r1;
    }

    public final void setCancelActiveTask$okhttp(boolean r1) {
        this.cancelActiveTask = r1;
    }

    public final void setShutdown$okhttp(boolean r1) {
        this.shutdown = r1;
    }

    public final void shutdown() {
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        TaskRunner r0 = this.taskRunner;
        monitor-enter(r0);
        setShutdown$okhttp(true);     // Catch: Throwable -> L18
        if (cancelAllAndDecide$okhttp() == false) goto L15;
        getTaskRunner$okhttp().kickCoordinator$okhttp(this);     // Catch: Throwable -> L18
    L15:
        Unit r1 = Unit.a;     // Catch: Throwable -> L18
        monitor-exit(r0);
        return;
    L18:
        th = move-exception;
        throw th;
    L5:
        if (Thread.holdsLock(this) == false) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    @NotNull
    public String toString() {
        return this.name;
    }
}
