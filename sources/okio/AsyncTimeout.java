package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class AsyncTimeout extends Timeout {

    @NotNull
    public static final Companion Companion = null;
    private static final long IDLE_TIMEOUT_MILLIS = 0;
    private static final long IDLE_TIMEOUT_NANOS = 0;
    private static final int TIMEOUT_WRITE_SIZE = 65536;

    @Nullable
    private static AsyncTimeout head;
    private boolean inQueue;

    @Nullable
    private AsyncTimeout next;
    private long timeoutAt;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ boolean access$cancelScheduledTimeout(Companion r0, AsyncTimeout r1) {
            return r0.cancelScheduledTimeout(r1);
        }

        public static final /* synthetic */ void access$scheduleTimeout(Companion r0, AsyncTimeout r1, long r2, boolean r4) {
            r0.scheduleTimeout(r1, r2, r4);
        }

        private final boolean cancelScheduledTimeout(AsyncTimeout r5) {
            monitor-enter(AsyncTimeout.class);
        L21:
            th = move-exception;
            throw th;
        L6:
            if (AsyncTimeout.access$getInQueue$p(r5) == true) goto L9;
            monitor-exit(AsyncTimeout.class);
            return false;
        L9:
            AsyncTimeout.access$setInQueue$p(r5, false);     // Catch: Throwable -> L21
            AsyncTimeout r1 = AsyncTimeout.access$getHead$cp();     // Catch: Throwable -> L21
        L10:
            if (r1 == null) goto L19;
            if (AsyncTimeout.access$getNext$p(r1) == r5) goto L13;
            r1 = AsyncTimeout.access$getNext$p(r1);     // Catch: Throwable -> L21
            goto L10
        L13:
            AsyncTimeout.access$setNext$p(r1, AsyncTimeout.access$getNext$p(r5));     // Catch: Throwable -> L21
            AsyncTimeout.access$setNext$p(r5, null);     // Catch: Throwable -> L21
            monitor-exit(AsyncTimeout.class);
            return false;
        L19:
            monitor-exit(AsyncTimeout.class);
            return true;
        }

        private final void scheduleTimeout(AsyncTimeout r7, long r8, boolean r10) {
            monitor-enter(AsyncTimeout.class);
        L35:
            th = move-exception;
            throw th;
        L5:
            if ((!AsyncTimeout.access$getInQueue$p(r7)) == false) goto L34;
            AsyncTimeout.access$setInQueue$p(r7, true);     // Catch: Throwable -> L35
            if (AsyncTimeout.access$getHead$cp() != null) goto L9;
            AsyncTimeout.access$setHead$cp(new AsyncTimeout());     // Catch: Throwable -> L35
            com.yy.base.taskexecutor.hook.f.h(new Watchdog(), "\u200bokio.AsyncTimeout$Companion").start();     // Catch: Throwable -> L35
        L9:
            long r1 = System.nanoTime();     // Catch: Throwable -> L35
            if (r8 == 0) goto L14;
            if (r10 == false) goto L14;
            r8 = Math.min(r8, r7.deadlineNanoTime() - r1);     // Catch: Throwable -> L35
        L13:
            AsyncTimeout.access$setTimeoutAt$p(r7, r8 + r1);     // Catch: Throwable -> L35
        L18:
            long r9 = AsyncTimeout.access$remainingNanos(r7, r1);     // Catch: Throwable -> L35
            AsyncTimeout r11 = AsyncTimeout.access$getHead$cp();     // Catch: Throwable -> L35
        L19:
            Intrinsics.e(r11);     // Catch: Throwable -> L35
            if (AsyncTimeout.access$getNext$p(r11) == null) goto L25;
            AsyncTimeout r3 = AsyncTimeout.access$getNext$p(r11);     // Catch: Throwable -> L35
            Intrinsics.e(r3);     // Catch: Throwable -> L35
            if (r9 < AsyncTimeout.access$remainingNanos(r3, r1)) goto L25;
            r11 = AsyncTimeout.access$getNext$p(r11);     // Catch: Throwable -> L35
        L25:
            AsyncTimeout.access$setNext$p(r7, AsyncTimeout.access$getNext$p(r11));     // Catch: Throwable -> L35
            AsyncTimeout.access$setNext$p(r11, r7);     // Catch: Throwable -> L35
            if (r11 != AsyncTimeout.access$getHead$cp()) goto L28;
            AsyncTimeout.class.notify();     // Catch: Throwable -> L35
        L28:
            Unit r12 = Unit.a;     // Catch: Throwable -> L35
            monitor-exit(AsyncTimeout.class);
            return;
        L14:
            if (r8 != 0) goto L13;
            if (r10 == false) goto L32;
            AsyncTimeout.access$setTimeoutAt$p(r7, r7.deadlineNanoTime());     // Catch: Throwable -> L35
            goto L18
        L32:
            throw new AssertionError();     // Catch: Throwable -> L35
        L34:
            throw new IllegalStateException("Unbalanced enter/exit".toString());     // Catch: Throwable -> L35
        }

        @Nullable
        public final AsyncTimeout awaitTimeout$okio() throws InterruptedException {
            AsyncTimeout r1 = AsyncTimeout.access$getHead$cp();
            Intrinsics.e(r1);
            AsyncTimeout r2 = AsyncTimeout.access$getNext$p(r1);
            long r3 = System.nanoTime();
            if (r2 != null) goto L10;
            AsyncTimeout.class.wait(AsyncTimeout.access$getIDLE_TIMEOUT_MILLIS$cp());
            AsyncTimeout r0 = AsyncTimeout.access$getHead$cp();
            Intrinsics.e(r0);
            if (AsyncTimeout.access$getNext$p(r0) == null) goto L7;
            return null;
        L7:
            if ((System.nanoTime() - r3) >= AsyncTimeout.access$getIDLE_TIMEOUT_NANOS$cp()) goto L9;
            return null;
        L9:
            return AsyncTimeout.access$getHead$cp();
        L10:
            long r4 = AsyncTimeout.access$remainingNanos(r2, r3);
            if (r4 <= 0) goto L14;
            long r7 = r4 / 1000000;
            AsyncTimeout.class.wait(r7, (int) (r4 - (1000000 * r7)));
            return null;
        L14:
            AsyncTimeout r5 = AsyncTimeout.access$getHead$cp();
            Intrinsics.e(r5);
            AsyncTimeout.access$setNext$p(r5, AsyncTimeout.access$getNext$p(r2));
            AsyncTimeout.access$setNext$p(r2, null);
            return r2;
        }
    }

    @Metadata
    private static final class Watchdog extends Thread {
        public Watchdog() {
            super(com.yy.base.taskexecutor.hook.f.f("Okio Watchdog", "\u200bokio.AsyncTimeout$Watchdog"));
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
        L17:
            monitor-enter(AsyncTimeout.class);     // Catch: InterruptedException -> L16
            AsyncTimeout r1 = AsyncTimeout.Companion.awaitTimeout$okio();     // Catch: Throwable -> L13
            if (r1 != AsyncTimeout.access$getHead$cp()) goto L9;
            AsyncTimeout.access$setHead$cp(null);     // Catch: Throwable -> L13
            goto L17
        L7:
            monitor-exit(AsyncTimeout.class);     // Catch: InterruptedException -> L16
            return;
        L9:
            Unit r2 = Unit.a;     // Catch: Throwable -> L13
            monitor-exit(AsyncTimeout.class);     // Catch: InterruptedException -> L16
            if (r1 == null) goto L17;
            r1.timedOut();     // Catch: InterruptedException -> L16
        L13:
            th = move-exception;
            throw th;     // Catch: InterruptedException -> L16
        }
    }

    static {
        Companion = new Companion(null);
        long r0 = TimeUnit.SECONDS.toMillis(60);
        IDLE_TIMEOUT_MILLIS = r0;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(r0);
    }

    public AsyncTimeout() {
    }

    public static final /* synthetic */ AsyncTimeout access$getHead$cp() {
        return head;
    }

    public static final /* synthetic */ long access$getIDLE_TIMEOUT_MILLIS$cp() {
        return IDLE_TIMEOUT_MILLIS;
    }

    public static final /* synthetic */ long access$getIDLE_TIMEOUT_NANOS$cp() {
        return IDLE_TIMEOUT_NANOS;
    }

    public static final /* synthetic */ boolean access$getInQueue$p(AsyncTimeout r0) {
        return r0.inQueue;
    }

    public static final /* synthetic */ AsyncTimeout access$getNext$p(AsyncTimeout r0) {
        return r0.next;
    }

    public static final /* synthetic */ long access$remainingNanos(AsyncTimeout r0, long r1) {
        return r0.remainingNanos(r1);
    }

    public static final /* synthetic */ void access$setHead$cp(AsyncTimeout r0) {
        head = r0;
    }

    public static final /* synthetic */ void access$setInQueue$p(AsyncTimeout r0, boolean r1) {
        r0.inQueue = r1;
    }

    public static final /* synthetic */ void access$setNext$p(AsyncTimeout r0, AsyncTimeout r1) {
        r0.next = r1;
    }

    public static final /* synthetic */ void access$setTimeoutAt$p(AsyncTimeout r0, long r1) {
        r0.timeoutAt = r1;
    }

    private final long remainingNanos(long r3) {
        return this.timeoutAt - r3;
    }

    @PublishedApi
    @NotNull
    public final IOException access$newTimeoutException(@Nullable IOException r1) {
        return newTimeoutException(r1);
    }

    public final void enter() {
        long r0 = timeoutNanos();
        boolean r2 = hasDeadline();
        if (r0 != 0) goto L6;
        if (r2 == true) goto L6;
        return;
    L6:
        Companion.access$scheduleTimeout(Companion, this, r0, r2);
    }

    public final boolean exit() {
        return Companion.access$cancelScheduledTimeout(Companion, this);
    }

    @NotNull
    protected IOException newTimeoutException(@Nullable IOException r3) {
        InterruptedIOException r0 = new InterruptedIOException("timeout");
        if (r3 == null) goto L5;
        r0.initCause(r3);
    L5:
        return r0;
    }

    @NotNull
    public final Sink sink(@NotNull final Sink r2) {
        Intrinsics.checkNotNullParameter(r2, "sink");
        return new AnonymousClass1(this, r2);
    }

    @NotNull
    public final Source source(@NotNull final Source r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        return new C40751(this, r2);
    }

    protected void timedOut() {
    }

    public final <T> T withTimeout(@NotNull Function0<? extends T> r3) {
        Intrinsics.checkNotNullParameter(r3, "block");
        enter();
        T r4 = r3.invoke();     // Catch: Throwable -> L10 IOException -> L12
        u.b(1);
        if (exit() == true) goto L9;
        u.a(1);
        return r4;
    L9:
        throw access$newTimeoutException(null);
    L10:
        th = move-exception;
        u.b(1);
        exit();
        u.a(1);
        throw th;
    L12:
        e = move-exception;
        if (exit() == true) goto L17;
        throw e;     // Catch: Throwable -> L10
    L17:
        throw access$newTimeoutException(e);     // Catch: Throwable -> L10
    }
}
