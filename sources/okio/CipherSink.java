package okio;

import java.io.IOException;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class CipherSink implements Sink {
    private final int blockSize;

    @NotNull
    private final Cipher cipher;
    private boolean closed;

    @NotNull
    private final BufferedSink sink;

    public CipherSink(@NotNull BufferedSink r2, @NotNull Cipher r3) {
        Intrinsics.checkNotNullParameter(r2, "sink");
        Intrinsics.checkNotNullParameter(r3, "cipher");
        this.sink = r2;
        this.cipher = r3;
        int r4 = r3.getBlockSize();
        this.blockSize = r4;
        if (r4 <= 0) goto L5;
        boolean r5 = true;
    L6:
        if (r5 == false) goto L9;
        return;
    L9:
        throw new IllegalArgumentException(("Block cipher required " + r3).toString());
    L5:
        r5 = false;
        goto L6
    }

    private final Throwable doFinal() {
        int r0 = this.cipher.getOutputSize(0);
        Throwable th = null;
        if (r0 != 0) goto L6;
        return null;
    L6:
        if (r0 > 8192) goto L19;
        Buffer r2 = this.sink.getBuffer();
        Segment r1 = r2.writableSegment$okio(r0);
        int r3 = this.cipher.doFinal(r1.data, r1.limit);     // Catch: Throwable -> L14
        r1.limit += r3;     // Catch: Throwable -> L14
        r2.setSize$okio(r2.size() + ((long) r3));     // Catch: Throwable -> L14
    L16:
        if (r1.pos != r1.limit) goto L18;
        r2.head = r1.pop();
        SegmentPool.recycle(r1);
    L18:
        return th;
    L14:
        th = th;
        goto L16
    L19:
        BufferedSink r4 = this.sink;     // Catch: Throwable -> L9
        byte[] r5 = this.cipher.doFinal();     // Catch: Throwable -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "cipher.doFinal()");     // Catch: Throwable -> L9
        r4.write(r5);     // Catch: Throwable -> L9
        return null;
    L9:
        th = move-exception;
        return th;
    }

    private final int update(Buffer r11, long r12) {
        Segment r0 = r11.head;
        Intrinsics.e(r0);
        int r2 = (int) Math.min(r12, r0.limit - r0.pos);
        Buffer r1 = this.sink.getBuffer();
    L3:
        int r3 = this.cipher.getOutputSize(r2);
        if (r3 <= 8192) goto L10;
        int r4 = this.blockSize;
        if (r2 <= r4) goto L7;
        r2 = r2 - r4;
        goto L3
    L7:
        BufferedSink r5 = this.sink;
        byte[] r13 = this.cipher.update(r11.readByteArray(r12));
        Intrinsics.checkNotNullExpressionValue(r13, "cipher.update(source.readByteArray(remaining))");
        r5.write(r13);
        return (int) r12;
    L10:
        Segment r14 = r1.writableSegment$okio(r3);
        int r15 = this.cipher.update(r0.data, r0.pos, r2, r14.data, r14.limit);
        r14.limit += r15;
        r1.setSize$okio(r1.size() + ((long) r15));
        if (r14.pos != r14.limit) goto L13;
        r1.head = r14.pop();
        SegmentPool.recycle(r14);
    L13:
        this.sink.emitCompleteSegments();
        r11.setSize$okio(r11.size() - ((long) r2));
        int r16 = r0.pos + r2;
        r0.pos = r16;
        if (r16 != r0.limit) goto L16;
        r11.head = r0.pop();
        SegmentPool.recycle(r0);
    L16:
        return r2;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed == false) goto L5;
        return;
    L5:
        this.closed = true;
        Throwable r0 = doFinal();
        this.sink.close();     // Catch: Throwable -> L8
    L11:
        if (r0 != null) goto L13;
        return;
    L13:
        throw r0;
    L8:
        th = move-exception;
        if (r0 != null) goto L11;
        r0 = th;
        goto L11
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() {
        this.sink.flush();
    }

    @NotNull
    public final Cipher getCipher() {
        return this.cipher;
    }

    @Override // okio.Sink
    @NotNull
    public Timeout timeout() {
        return this.sink.timeout();
    }

    @Override // okio.Sink
    public void write(@NotNull Buffer r8, long r9) throws IOException {
        Intrinsics.checkNotNullParameter(r8, "source");
        _UtilKt.checkOffsetAndCount(r8.size(), 0, r9);
        if ((!this.closed) == false) goto L9;
    L5:
        if (r9 <= 0) goto L7;
        r9 = r9 - ((long) update(r8, r9));
        goto L5
    L7:
        return;
    L9:
        throw new IllegalStateException("closed".toString());
    }
}
