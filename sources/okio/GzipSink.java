package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class GzipSink implements Sink {
    private boolean closed;

    @NotNull
    private final CRC32 crc;

    @NotNull
    private final Deflater deflater;

    @NotNull
    private final DeflaterSink deflaterSink;

    @NotNull
    private final RealBufferedSink sink;

    public GzipSink(@NotNull Sink r4) {
        Intrinsics.checkNotNullParameter(r4, "sink");
        RealBufferedSink r0 = new RealBufferedSink(r4);
        this.sink = r0;
        Deflater r5 = new Deflater(-1, true);
        this.deflater = r5;
        this.deflaterSink = new DeflaterSink(r0, r5);
        this.crc = new CRC32();
        Buffer r6 = r0.bufferField;
        r6.writeShort(8075);
        r6.writeByte(8);
        r6.writeByte(0);
        r6.writeInt(0);
        r6.writeByte(0);
        r6.writeByte(0);
    }

    private final void updateCrc(Buffer r5, long r6) {
        Segment r7 = r5.head;
    L3:
        Intrinsics.e(r7);
        if (r6 <= 0) goto L6;
        int r1 = (int) Math.min(r6, r7.limit - r7.pos);
        this.crc.update(r7.data, r7.pos, r1);
        r6 = r6 - ((long) r1);
        r7 = r7.next;
        goto L3
    }

    private final void writeFooter() {
        this.sink.writeIntLe((int) this.crc.getValue());
        this.sink.writeIntLe((int) this.deflater.getBytesRead());
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_deflater, reason: not valid java name */
    public final Deflater m995deprecated_deflater() {
        return this.deflater;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed == false) goto L5;
        return;
    L5:
        Throwable th = null;
        this.deflaterSink.finishDeflate$okio();     // Catch: Throwable -> L8
        writeFooter();     // Catch: Throwable -> L8
    L25:
        this.deflater.end();     // Catch: Throwable -> L11
    L23:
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
        if (th != null) goto L23;
        th = th;
    L8:
        th = th;
        goto L25
    }

    @JvmName
    @NotNull
    public final Deflater deflater() {
        return this.deflater;
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.deflaterSink.flush();
    }

    @Override // okio.Sink
    @NotNull
    public Timeout timeout() {
        return this.sink.timeout();
    }

    @Override // okio.Sink
    public void write(@NotNull Buffer r4, long r5) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "source");
        if (r5 < 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L12;
        if (r5 != 0) goto L9;
        return;
    L9:
        updateCrc(r4, r5);
        this.deflaterSink.write(r4, r5);
        return;
    L12:
        throw new IllegalArgumentException(("byteCount < 0: " + r5).toString());
    L5:
        r0 = false;
        goto L6
    }
}
