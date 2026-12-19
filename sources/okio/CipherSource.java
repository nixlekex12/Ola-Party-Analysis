package okio;

import java.io.IOException;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class CipherSource implements Source {
    private final int blockSize;

    @NotNull
    private final Buffer buffer;

    @NotNull
    private final Cipher cipher;
    private boolean closed;

    /* JADX INFO: renamed from: final, reason: not valid java name */
    private boolean f800final;

    @NotNull
    private final BufferedSource source;

    public CipherSource(@NotNull BufferedSource r2, @NotNull Cipher r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "cipher");
        this.source = r2;
        this.cipher = r3;
        int r4 = r3.getBlockSize();
        this.blockSize = r4;
        this.buffer = new Buffer();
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

    private final void doFinal() {
        int r0 = this.cipher.getOutputSize(0);
        if (r0 != 0) goto L5;
        return;
    L5:
        Segment r1 = this.buffer.writableSegment$okio(r0);
        int r2 = this.cipher.doFinal(r1.data, r1.pos);
        r1.limit += r2;
        Buffer r3 = this.buffer;
        r3.setSize$okio(r3.size() + ((long) r2));
        if (r1.pos != r1.limit) goto L9;
        this.buffer.head = r1.pop();
        SegmentPool.recycle(r1);
        return;
    }

    private final void refill() {
    L3:
        if (this.buffer.size() != 0) goto L14;
        if (this.f800final == true) goto L15;
        if (this.source.exhausted() == true) goto L8;
        update();
        goto L3
    L8:
        this.f800final = true;
        doFinal();
        return;
    L15:
        return;
    }

    private final void update() {
        Segment r0 = this.source.getBuffer().head;
        Intrinsics.e(r0);
        int r1 = r0.limit;
        int r2 = r0.pos;
    L3:
        r1 = r1 - r2;
        int r3 = this.cipher.getOutputSize(r1);
        if (r3 <= 8192) goto L9;
        r2 = this.blockSize;
        if (r1 > r2) goto L3;
        this.f800final = true;
        Buffer r4 = this.buffer;
        byte[] r5 = this.cipher.doFinal(this.source.readByteArray());
        Intrinsics.checkNotNullExpressionValue(r5, "cipher.doFinal(source.readByteArray())");
        r4.write(r5);
        return;
    L9:
        Segment r6 = this.buffer.writableSegment$okio(r3);
        int r7 = this.cipher.update(r0.data, r0.pos, r1, r6.data, r6.pos);
        this.source.skip(r1);
        r6.limit += r7;
        Buffer r8 = this.buffer;
        r8.setSize$okio(r8.size() + ((long) r7));
        if (r6.pos != r6.limit) goto L16;
        this.buffer.head = r6.pop();
        SegmentPool.recycle(r6);
        return;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.closed = true;
        this.source.close();
    }

    @NotNull
    public final Cipher getCipher() {
        return this.cipher;
    }

    @Override // okio.Source
    public long read(@NotNull Buffer r6, long r7) throws IOException {
        Intrinsics.checkNotNullParameter(r6, "sink");
        if (r7 < 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L16;
        if ((true ^ this.closed) == false) goto L14;
        if (r7 != 0) goto L11;
        return 0;
    L11:
        refill();
        return this.buffer.read(r6, r7);
    L14:
        throw new IllegalStateException("closed".toString());
    L16:
        throw new IllegalArgumentException(("byteCount < 0: " + r7).toString());
    L5:
        r4 = false;
        goto L6
    }

    @Override // okio.Source
    @NotNull
    public Timeout timeout() {
        return this.source.timeout();
    }
}
