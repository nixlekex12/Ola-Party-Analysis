package okio;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
class InputStreamSource implements Source {

    @NotNull
    private final InputStream input;

    @NotNull
    private final Timeout timeout;

    public InputStreamSource(@NotNull InputStream r2, @NotNull Timeout r3) {
        Intrinsics.checkNotNullParameter(r2, "input");
        Intrinsics.checkNotNullParameter(r3, "timeout");
        this.input = r2;
        this.timeout = r3;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.input.close();
    }

    @Override // okio.Source
    public long read(@NotNull Buffer r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "sink");
        if (r5 != 0) goto L6;
        return 0;
    L6:
        if (r5 < 0) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L26;
        this.timeout.throwIfReached();     // Catch: AssertionError -> L19
        Segment r0 = r4.writableSegment$okio(1);     // Catch: AssertionError -> L19
        int r6 = this.input.read(r0.data, r0.limit, (int) Math.min(r5, 8192 - r0.limit));     // Catch: AssertionError -> L19
        if (r6 == (-1)) goto L13;
        r0.limit += r6;     // Catch: AssertionError -> L19
        long r7 = r6;
        r4.setSize$okio(r4.size() + r7);     // Catch: AssertionError -> L19
        return r7;
    L13:
        if (r0.pos != r0.limit) goto L28;
        r4.head = r0.pop();     // Catch: AssertionError -> L19
        SegmentPool.recycle(r0);     // Catch: AssertionError -> L19
        return -1;
    L28:
        return -1;
    L19:
        e = move-exception;
        if (Okio.isAndroidGetsocknameError(e) == true) goto L23;
        throw e;
    L23:
        throw new IOException(e);
    L26:
        throw new IllegalArgumentException(("byteCount < 0: " + r5).toString());
    L8:
        r1 = false;
        goto L9
    }

    @Override // okio.Source
    @NotNull
    public Timeout timeout() {
        return this.timeout;
    }

    @NotNull
    public String toString() {
        return "source(" + this.input + ')';
    }
}
