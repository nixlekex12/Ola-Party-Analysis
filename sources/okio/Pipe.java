package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Pipe {

    @NotNull
    private final Buffer buffer;
    private boolean canceled;

    @Nullable
    private Sink foldedSink;
    private final long maxBufferSize;

    @NotNull
    private final Sink sink;
    private boolean sinkClosed;

    @NotNull
    private final Source source;
    private boolean sourceClosed;

    public Pipe(long r4) {
        this.maxBufferSize = r4;
        this.buffer = new Buffer();
        if (r4 < 1) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        this.sink = new AnonymousClass1(this);
        this.source = new C40771(this);
        return;
    L10:
        throw new IllegalArgumentException(("maxBufferSize < 1: " + r4).toString());
    L5:
        r0 = false;
        goto L6
    }

    private final void forward(Sink r14, Function1<? super Sink, Unit> r15) {
        Timeout r0 = r14.timeout();
        Timeout r1 = sink().timeout();
        long r2 = r0.timeoutNanos();
        long r4 = Timeout.Companion.minTimeout(r1.timeoutNanos(), r0.timeoutNanos());
        TimeUnit r6 = TimeUnit.NANOSECONDS;
        r0.timeout(r4, r6);
        if (r0.hasDeadline() == false) goto L18;
        long r7 = r0.deadlineNanoTime();
        if (r1.hasDeadline() == false) goto L34;
        r0.deadlineNanoTime(Math.min(r0.deadlineNanoTime(), r1.deadlineNanoTime()));
    L34:
        r15.invoke(r14);     // Catch: Throwable -> L11
        Unit r16 = Unit.a;     // Catch: Throwable -> L11
        u.b(1);
        r0.timeout(r2, r6);
        if (r1.hasDeadline() == false) goto L24;
        r0.deadlineNanoTime(r7);
    L24:
        u.a(1);
        return;
    L11:
        th = move-exception;
        u.b(1);
        r0.timeout(r2, TimeUnit.NANOSECONDS);
        if (r1.hasDeadline() == false) goto L15;
        r0.deadlineNanoTime(r7);
    L15:
        u.a(1);
        throw th;
    L18:
        if (r1.hasDeadline() == false) goto L32;
        r0.deadlineNanoTime(r1.deadlineNanoTime());
    L32:
        r15.invoke(r14);     // Catch: Throwable -> L26
        Unit r17 = Unit.a;     // Catch: Throwable -> L26
        u.b(1);
        r0.timeout(r2, r6);
        if (r1.hasDeadline() == false) goto L24;
        r0.clearDeadline();
    L26:
        th = move-exception;
        u.b(1);
        r0.timeout(r2, TimeUnit.NANOSECONDS);
        if (r1.hasDeadline() == false) goto L30;
        r0.clearDeadline();
    L30:
        u.a(1);
        throw th;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_sink, reason: not valid java name */
    public final Sink m998deprecated_sink() {
        return this.sink;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_source, reason: not valid java name */
    public final Source m999deprecated_source() {
        return this.source;
    }

    public final void cancel() {
        Buffer r0 = this.buffer;
        monitor-enter(r0);
        this.canceled = true;     // Catch: Throwable -> L8
        this.buffer.clear();     // Catch: Throwable -> L8
        this.buffer.notifyAll();     // Catch: Throwable -> L8
        Unit r1 = Unit.a;     // Catch: Throwable -> L8
        monitor-exit(r0);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void fold(@NotNull Sink r8) throws IOException {
        Intrinsics.checkNotNullParameter(r8, "sink");
    L3:
        Buffer r0 = this.buffer;
        monitor-enter(r0);
    L37:
        th = move-exception;
        throw th;
    L6:
        if (this.foldedSink != null) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L36;
        if (this.canceled == true) goto L33;
        if (this.buffer.exhausted() == true) goto L14;
        boolean r2 = this.sinkClosed;     // Catch: Throwable -> L37
        Buffer r3 = new Buffer();     // Catch: Throwable -> L37
        Buffer r4 = this.buffer;     // Catch: Throwable -> L37
        r3.write(r4, r4.size());     // Catch: Throwable -> L37
        this.buffer.notifyAll();     // Catch: Throwable -> L37
        Unit r5 = Unit.a;     // Catch: Throwable -> L37
        monitor-exit(r0);
        r8.write(r3, r3.size());     // Catch: Throwable -> L24
        if (r2 == true) goto L21;
        r8.flush();     // Catch: Throwable -> L24
        goto L3
    L21:
        r8.close();     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        monitor-enter(this.buffer);
        this.sourceClosed = true;     // Catch: Throwable -> L30
        this.buffer.notifyAll();     // Catch: Throwable -> L30
        Unit r6 = Unit.a;     // Catch: Throwable -> L30
        throw th;
    L30:
        th = move-exception;
        throw th;
    L14:
        this.sourceClosed = true;     // Catch: Throwable -> L37
        this.foldedSink = r8;     // Catch: Throwable -> L37
        monitor-exit(r0);
        return;
    L33:
        this.foldedSink = r8;     // Catch: Throwable -> L37
        throw new IOException("canceled");     // Catch: Throwable -> L37
    L36:
        throw new IllegalStateException("sink already folded".toString());     // Catch: Throwable -> L37
    L8:
        r1 = false;
        goto L9
    }

    @NotNull
    public final Buffer getBuffer$okio() {
        return this.buffer;
    }

    public final boolean getCanceled$okio() {
        return this.canceled;
    }

    @Nullable
    public final Sink getFoldedSink$okio() {
        return this.foldedSink;
    }

    public final long getMaxBufferSize$okio() {
        return this.maxBufferSize;
    }

    public final boolean getSinkClosed$okio() {
        return this.sinkClosed;
    }

    public final boolean getSourceClosed$okio() {
        return this.sourceClosed;
    }

    public final void setCanceled$okio(boolean r1) {
        this.canceled = r1;
    }

    public final void setFoldedSink$okio(@Nullable Sink r1) {
        this.foldedSink = r1;
    }

    public final void setSinkClosed$okio(boolean r1) {
        this.sinkClosed = r1;
    }

    public final void setSourceClosed$okio(boolean r1) {
        this.sourceClosed = r1;
    }

    @JvmName
    @NotNull
    public final Sink sink() {
        return this.sink;
    }

    @JvmName
    @NotNull
    public final Source source() {
        return this.source;
    }
}
