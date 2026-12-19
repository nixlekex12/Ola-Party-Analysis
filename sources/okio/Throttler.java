package okio;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Throttler {
    private long allocatedUntil;
    private long bytesPerSecond;
    private long maxByteCount;
    private long waitByteCount;

    public Throttler() {
        this(System.nanoTime());
    }

    public Throttler(long r1) {
        this.allocatedUntil = r1;
        this.waitByteCount = 8192;
        this.maxByteCount = 262144;
    }

    public static /* synthetic */ void bytesPerSecond$default(Throttler r7, long r8, long r10, long r12, int r14, Object r15) {
        if ((r14 & 2) == 0) goto L5;
        r10 = r7.waitByteCount;
    L5:
        long r3 = r10;
        if ((r14 & 4) == 0) goto L8;
        r12 = r7.maxByteCount;
    L8:
        r7.bytesPerSecond(r8, r3, r12);
    }

    private final long bytesToNanos(long r3) {
        return (r3 * 1000000000) / this.bytesPerSecond;
    }

    private final long nanosToBytes(long r3) {
        return (r3 * this.bytesPerSecond) / 1000000000;
    }

    private final void waitNanos(long r5) {
        long r2 = r5 / 1000000;
        wait(r2, (int) (r5 - (1000000 * r2)));
    }

    public final long byteCountOrWaitNanos$okio(long r10, long r12) {
        if (this.bytesPerSecond != 0) goto L5;
        return r12;
    L5:
        long r0 = Math.max(this.allocatedUntil - r10, 0);
        long r4 = this.maxByteCount - nanosToBytes(r0);
        if (r4 < r12) goto L10;
        r10 = r10 + r0;
        long r1 = bytesToNanos(r12);
    L8:
        this.allocatedUntil = r10 + r1;
        return r12;
    L10:
        long r6 = this.waitByteCount;
        if (r4 < r6) goto L14;
        this.allocatedUntil = r10 + bytesToNanos(this.maxByteCount);
        return r4;
    L14:
        r12 = Math.min(r6, r12);
        long r2 = r0 + bytesToNanos(r12 - this.maxByteCount);
        if (r2 != 0) goto L18;
        r1 = bytesToNanos(this.maxByteCount);
        goto L8
    L18:
        return -r2;
    }

    @JvmOverloads
    public final void bytesPerSecond(long r10) {
        bytesPerSecond$default(this, r10, 0, 0, 6, null);
    }

    @JvmOverloads
    public final void bytesPerSecond(long r10, long r12) {
        bytesPerSecond$default(this, r10, r12, 0, 4, null);
    }

    @JvmOverloads
    public final void bytesPerSecond(long r6, long r8, long r10) {
        monitor-enter(this);
        boolean r2 = true;
        if (r6 < 0) goto L6;
        boolean r4 = true;
    L30:
        if (r4 == false) goto L26;
        if (r8 <= 0) goto L11;
        boolean r0 = true;
    L12:
        if (r0 == false) goto L24;
        if (r10 >= r8) goto L17;
        r2 = false;
    L17:
        if (r2 == false) goto L22;
        this.bytesPerSecond = r6;     // Catch: Throwable -> L27
        this.waitByteCount = r8;     // Catch: Throwable -> L27
        this.maxByteCount = r10;     // Catch: Throwable -> L27
        notifyAll();     // Catch: Throwable -> L27
        Unit r7 = Unit.a;     // Catch: Throwable -> L27
        monitor-exit(this);
        return;
    L22:
        throw new IllegalArgumentException("Failed requirement.".toString());     // Catch: Throwable -> L27
    L24:
        throw new IllegalArgumentException("Failed requirement.".toString());     // Catch: Throwable -> L27
    L11:
        r0 = false;
        goto L12
    L26:
        throw new IllegalArgumentException("Failed requirement.".toString());     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    L6:
        r4 = false;
        goto L30
    }

    @NotNull
    public final Sink sink(@NotNull final Sink r2) {
        Intrinsics.checkNotNullParameter(r2, "sink");
        return new AnonymousClass1(r2, this);
    }

    @NotNull
    public final Source source(@NotNull final Source r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        return new C40781(r2, this);
    }

    public final long take$okio(long r6) {
        if (r6 <= 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L20;
        monitor-enter(this);
    L21:
        long r3 = byteCountOrWaitNanos$okio(System.nanoTime(), r6);     // Catch: Throwable -> L16
        if (r3 >= 0) goto L11;
        waitNanos(-r3);     // Catch: Throwable -> L16
        goto L21
    L11:
        monitor-exit(this);
        return r3;
    L16:
        th = move-exception;
        throw th;
    L20:
        throw new IllegalArgumentException("Failed requirement.".toString());
    L5:
        r2 = false;
        goto L6
    }
}
