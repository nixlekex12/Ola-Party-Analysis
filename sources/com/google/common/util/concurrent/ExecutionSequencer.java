package com.google.common.util.concurrent;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
public final class ExecutionSequencer {
    private a a;

    static final enum RunningState extends Enum<RunningState> {
        private static final /* synthetic */ RunningState[] $VALUES = null;
        public static final RunningState CANCELLED = null;
        public static final RunningState NOT_RUN = null;
        public static final RunningState STARTED = null;

        private static /* synthetic */ RunningState[] $values() {
            return new RunningState[]{NOT_RUN, CANCELLED, STARTED};
        }

        static {
            NOT_RUN = new RunningState("NOT_RUN", 0);
            CANCELLED = new RunningState("CANCELLED", 1);
            STARTED = new RunningState("STARTED", 2);
            $VALUES = $values();
        }

        private RunningState(String r1, int r2) {
            super(r1, r2);
        }

        public static RunningState valueOf(String r1) {
            return (RunningState) Enum.valueOf(RunningState.class, r1);
        }

        public static RunningState[] values() {
            return (RunningState[]) $VALUES.clone();
        }
    }

    private static final class TaskNonReentrantExecutor extends AtomicReference<RunningState> implements Executor, Runnable {

        @CheckForNull
        Executor delegate;

        @CheckForNull
        ExecutionSequencer sequencer;

        @CheckForNull
        Thread submitting;

        @CheckForNull
        Runnable task;

        private TaskNonReentrantExecutor(Executor r2, ExecutionSequencer r3) {
            super(RunningState.NOT_RUN);
            this.delegate = r2;
            this.sequencer = r3;
        }

        /* synthetic */ TaskNonReentrantExecutor(Executor r1, ExecutionSequencer r2, f r3) {
            this(r1, r2);
        }

        static /* synthetic */ boolean access$200(TaskNonReentrantExecutor r0) {
            return r0.trySetStarted();
        }

        static /* synthetic */ boolean access$400(TaskNonReentrantExecutor r0) {
            return r0.trySetCancelled();
        }

        private boolean trySetCancelled() {
            return compareAndSet(RunningState.NOT_RUN, RunningState.CANCELLED);
        }

        private boolean trySetStarted() {
            return compareAndSet(RunningState.NOT_RUN, RunningState.STARTED);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r5) {
            if (get() != RunningState.CANCELLED) goto L6;
            this.delegate = null;
            this.sequencer = null;
            return;
        L6:
            this.submitting = Thread.currentThread();
            ExecutionSequencer r0 = this.sequencer;     // Catch: Throwable -> L17
            Objects.requireNonNull(r0);     // Catch: Throwable -> L17
            a r1 = ExecutionSequencer.a(r0);     // Catch: Throwable -> L17
            if (r1.a != this.submitting) goto L14;
            this.sequencer = null;     // Catch: Throwable -> L17
            if (r1.b != null) goto L12;
            boolean r2 = true;
        L13:
            com.google.common.base.o.v(r2);     // Catch: Throwable -> L17
            r1.b = r5;     // Catch: Throwable -> L17
            Executor r6 = this.delegate;     // Catch: Throwable -> L17
            Objects.requireNonNull(r6);     // Catch: Throwable -> L17
            r1.c = r6;     // Catch: Throwable -> L17
            this.delegate = null;     // Catch: Throwable -> L17
        L15:
            this.submitting = null;
            return;
        L12:
            r2 = false;
            goto L13
        L14:
            Executor r3 = this.delegate;     // Catch: Throwable -> L17
            Objects.requireNonNull(r3);     // Catch: Throwable -> L17
            this.delegate = null;     // Catch: Throwable -> L17
            this.task = r5;     // Catch: Throwable -> L17
            r3.execute(this);     // Catch: Throwable -> L17
        L17:
            th = move-exception;
            this.submitting = null;
            throw th;
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread r0 = Thread.currentThread();
            f r2 = null;
            if (r0 == this.submitting) goto L6;
            Runnable r1 = this.task;
            Objects.requireNonNull(r1);
            this.task = null;
            r1.run();
            return;
        L6:
            a r3 = new a(r2);
            r3.a = r0;
            ExecutionSequencer r4 = this.sequencer;
            Objects.requireNonNull(r4);
            ExecutionSequencer.b(r4, r3);
            this.sequencer = null;
            Runnable r5 = this.task;     // Catch: Throwable -> L16
            Objects.requireNonNull(r5);     // Catch: Throwable -> L16
            this.task = null;     // Catch: Throwable -> L16
            r5.run();     // Catch: Throwable -> L16
        L8:
            Runnable r6 = r3.b;     // Catch: Throwable -> L16
            if (r6 == null) goto L14;
            Executor r7 = r3.c;     // Catch: Throwable -> L16
            if (r7 == null) goto L14;
            r3.b = null;     // Catch: Throwable -> L16
            r3.c = null;     // Catch: Throwable -> L16
            r7.execute(r6);     // Catch: Throwable -> L16
        L14:
            r3.a = null;
            return;
        L16:
            th = move-exception;
            r3.a = null;
            throw th;
        }
    }

    private static final class a {

        @CheckForNull
        Thread a;

        @CheckForNull
        Runnable b;

        @CheckForNull
        Executor c;

        private a() {
        }

        /* synthetic */ a(f r1) {
            this();
        }
    }

    static /* synthetic */ a a(ExecutionSequencer r0) {
        return r0.a;
    }

    static /* synthetic */ a b(ExecutionSequencer r0, a r1) {
        r0.a = r1;
        return r1;
    }
}
