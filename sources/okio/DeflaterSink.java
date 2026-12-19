package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class DeflaterSink implements Sink {
    private boolean closed;

    @NotNull
    private final Deflater deflater;

    @NotNull
    private final BufferedSink sink;

    public DeflaterSink(@NotNull BufferedSink r2, @NotNull Deflater r3) {
        Intrinsics.checkNotNullParameter(r2, "sink");
        Intrinsics.checkNotNullParameter(r3, "deflater");
        this.sink = r2;
        this.deflater = r3;
    }

    public DeflaterSink(@NotNull Sink r2, @NotNull Deflater r3) {
        Intrinsics.checkNotNullParameter(r2, "sink");
        Intrinsics.checkNotNullParameter(r3, "deflater");
        this(Okio.buffer(r2), r3);
    }

    @IgnoreJRERequirement
    private final void deflate(boolean r8) {
        Buffer r0 = this.sink.getBuffer();
    L3:
        Segment r1 = r0.writableSegment$okio(1);
        Deflater r2 = this.deflater;
        byte[] r3 = r1.data;
        int r4 = r1.limit;
        int r5 = 8192 - r4;
        if (r8 == false) goto L6;
        int r6 = r2.deflate(r3, r4, r5, 2);
    L7:
        if (r6 > 0) goto L8;
        if (this.deflater.needsInput() == false) goto L3;
        if (r1.pos != r1.limit) goto L21;
        r0.head = r1.pop();
        SegmentPool.recycle(r1);
        return;
    L21:
        return;
    L8:
        r1.limit += r6;
        r0.setSize$okio(r0.size() + ((long) r6));
        this.sink.emitCompleteSegments();
        goto L3
    L6:
        r6 = r2.deflate(r3, r4, r5);
        goto L7
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed == false) goto L5;
        return;
    L5:
        Throwable th = null;
        finishDeflate$okio();     // Catch: Throwable -> L8
    L23:
        this.deflater.end();     // Catch: Throwable -> L11
    L27:
        this.sink.close();     // Catch: Throwable -> L16
    L19:
        this.closed = true;
        if (th != null) goto L22;
        return;
    L22:
        throw th;
    L16:
        th = move-exception;
        if (th != null) goto L19;
        th = th;
    L11:
        th = move-exception;
        if (th != null) goto L27;
        th = th;
    L8:
        th = th;
        goto L23
    }

    public final void finishDeflate$okio() {
        this.deflater.finish();
        deflate(false);
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        deflate(true);
        this.sink.flush();
    }

    @Override // okio.Sink
    @NotNull
    public Timeout timeout() {
        return this.sink.timeout();
    }

    @NotNull
    public String toString() {
        return "DeflaterSink(" + this.sink + ')';
    }

    @Override // okio.Sink
    public void write(@NotNull Buffer r8, long r9) throws IOException {
        Intrinsics.checkNotNullParameter(r8, "source");
        _UtilKt.checkOffsetAndCount(r8.size(), 0, r9);
    L4:
        if (r9 <= 0) goto L9;
        Segment r0 = r8.head;
        Intrinsics.e(r0);
        int r2 = (int) Math.min(r9, r0.limit - r0.pos);
        this.deflater.setInput(r0.data, r0.pos, r2);
        deflate(false);
        long r5 = r2;
        r8.setSize$okio(r8.size() - r5);
        int r1 = r0.pos + r2;
        r0.pos = r1;
        if (r1 != r0.limit) goto L8;
        r8.head = r0.pop();
        SegmentPool.recycle(r0);
    L8:
        r9 = r9 - r5;
        goto L4
    }
}
