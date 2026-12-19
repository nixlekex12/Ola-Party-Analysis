package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class Timeout {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final Timeout NONE = null;
    private long deadlineNanoTime;
    private boolean hasDeadline;
    private long timeoutNanos;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public final long minTimeout(long r4, long r6) {
            if (r4 == 0) goto L12;
            if (r6 != 0) goto L9;
            return r4;
        L9:
            if (r4 >= r6) goto L12;
            return r4;
        L12:
            return r6;
        }
    }

    static {
        Companion = new Companion(null);
        NONE = new Timeout$Companion$NONE$1();
    }

    public Timeout() {
    }

    @NotNull
    public Timeout clearDeadline() {
        this.hasDeadline = false;
        return this;
    }

    @NotNull
    public Timeout clearTimeout() {
        this.timeoutNanos = 0;
        return this;
    }

    @NotNull
    public final Timeout deadline(long r4, @NotNull TimeUnit r6) {
        Intrinsics.checkNotNullParameter(r6, "unit");
        if (r4 <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        return deadlineNanoTime(System.nanoTime() + r6.toNanos(r4));
    L10:
        throw new IllegalArgumentException(("duration <= 0: " + r4).toString());
    L5:
        r0 = false;
        goto L6
    }

    public long deadlineNanoTime() {
        if (this.hasDeadline == false) goto L7;
        return this.deadlineNanoTime;
    L7:
        throw new IllegalStateException("No deadline".toString());
    }

    @NotNull
    public Timeout deadlineNanoTime(long r2) {
        this.hasDeadline = true;
        this.deadlineNanoTime = r2;
        return this;
    }

    public boolean hasDeadline() {
        return this.hasDeadline;
    }

    public final <T> T intersectWith(@NotNull Timeout r12, @NotNull Function0<? extends T> r13) {
        Intrinsics.checkNotNullParameter(r12, "other");
        Intrinsics.checkNotNullParameter(r13, "block");
        long r0 = timeoutNanos();
        long r2 = Companion.minTimeout(r12.timeoutNanos(), timeoutNanos());
        TimeUnit r4 = TimeUnit.NANOSECONDS;
        timeout(r2, r4);
        if (hasDeadline() == false) goto L20;
        long r5 = deadlineNanoTime();
        if (r12.hasDeadline() == false) goto L36;
        deadlineNanoTime(Math.min(deadlineNanoTime(), r12.deadlineNanoTime()));
    L36:
        T r14 = r13.invoke();     // Catch: Throwable -> L13
        u.b(1);
        timeout(r0, r4);
        if (r12.hasDeadline() == false) goto L11;
        deadlineNanoTime(r5);
    L11:
        u.a(1);
        return r14;
    L13:
        th = move-exception;
        u.b(1);
        timeout(r0, TimeUnit.NANOSECONDS);
        if (r12.hasDeadline() == false) goto L17;
        deadlineNanoTime(r5);
    L17:
        u.a(1);
        throw th;
    L20:
        if (r12.hasDeadline() == false) goto L34;
        deadlineNanoTime(r12.deadlineNanoTime());
    L34:
        T r15 = r13.invoke();     // Catch: Throwable -> L28
        u.b(1);
        timeout(r0, r4);
        if (r12.hasDeadline() == false) goto L26;
        clearDeadline();
    L26:
        u.a(1);
        return r15;
    L28:
        th = move-exception;
        u.b(1);
        timeout(r0, TimeUnit.NANOSECONDS);
        if (r12.hasDeadline() == false) goto L32;
        clearDeadline();
    L32:
        u.a(1);
        throw th;
    }

    public void throwIfReached() throws IOException {
        if (Thread.currentThread().isInterrupted() == true) goto L13;
        if (this.hasDeadline == true) goto L7;
        return;
    L7:
        if ((this.deadlineNanoTime - System.nanoTime()) <= 0) goto L10;
        return;
    L10:
        throw new InterruptedIOException("deadline reached");
    L13:
        throw new InterruptedIOException("interrupted");
    }

    @NotNull
    public Timeout timeout(long r4, @NotNull TimeUnit r6) {
        Intrinsics.checkNotNullParameter(r6, "unit");
        if (r4 < 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        this.timeoutNanos = r6.toNanos(r4);
        return this;
    L10:
        throw new IllegalArgumentException(("timeout < 0: " + r4).toString());
    L5:
        r0 = false;
        goto L6
    }

    public long timeoutNanos() {
        return this.timeoutNanos;
    }

    public final void waitUntilNotified(@NotNull Object r10) throws InterruptedIOException {
        Intrinsics.checkNotNullParameter(r10, "monitor");
        boolean r0 = hasDeadline();     // Catch: InterruptedException -> L26
        long r1 = timeoutNanos();     // Catch: InterruptedException -> L26
        long r3 = 0;
        if (r0 == false) goto L6;
    L9:
        long r5 = System.nanoTime();     // Catch: InterruptedException -> L26
        if (r0 == true) goto L12;
    L14:
        if (r0 == false) goto L17;
        r1 = deadlineNanoTime() - r5;     // Catch: InterruptedException -> L26
    L17:
        if (r1 <= 0) goto L22;
        long r7 = r1 / 1000000;     // Catch: InterruptedException -> L26
        Long.signum(r7);
        r10.wait(r7, (int) (r1 - (1000000 * r7)));     // Catch: InterruptedException -> L26
        r3 = System.nanoTime() - r5;     // Catch: InterruptedException -> L26
    L22:
        if (r3 >= r1) goto L25;
        return;
    L25:
        throw new InterruptedIOException("timeout");     // Catch: InterruptedException -> L26
    L12:
        if (r1 == 0) goto L14;
        r1 = Math.min(r1, deadlineNanoTime() - r5);     // Catch: InterruptedException -> L26
        goto L17
    L6:
        if (r1 != 0) goto L9;
        r10.wait();     // Catch: InterruptedException -> L26
        return;
    L26:
        Thread.currentThread().interrupt();
        throw new InterruptedIOException("interrupted");
    }
}
