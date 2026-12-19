package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.io.b;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import okio.DeflaterSink;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class MessageDeflater implements Closeable {

    @NotNull
    private final Buffer deflatedBytes;

    @NotNull
    private final Deflater deflater;

    @NotNull
    private final DeflaterSink deflaterSink;
    private final boolean noContextTakeover;

    public MessageDeflater(boolean r4) {
        this.noContextTakeover = r4;
        Buffer r5 = new Buffer();
        this.deflatedBytes = r5;
        Deflater r0 = new Deflater(-1, true);
        this.deflater = r0;
        this.deflaterSink = new DeflaterSink(r5, r0);
    }

    private final boolean endsWith(Buffer r5, ByteString r6) {
        return r5.rangeEquals(r5.size() - ((long) r6.size()), r6);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.deflaterSink.close();
    }

    public final void deflate(@NotNull Buffer r8) throws IOException {
        Intrinsics.checkNotNullParameter(r8, "buffer");
        if (this.deflatedBytes.size() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L24;
        if (this.noContextTakeover == false) goto L10;
        this.deflater.reset();
    L10:
        this.deflaterSink.write(r8, r8.size());
        this.deflaterSink.flush();
        if (endsWith(this.deflatedBytes, MessageDeflaterKt.access$getEMPTY_DEFLATE_BLOCK$p()) == false) goto L20;
        long r1 = this.deflatedBytes.size() - ((long) 4);
        Buffer.UnsafeCursor r2 = Buffer.readAndWriteUnsafe$default(this.deflatedBytes, null, 1, null);
        r2.resizeBuffer(r1);     // Catch: Throwable -> L15
        b.a(r2, null);
    L21:
        Buffer r3 = this.deflatedBytes;
        r8.write(r3, r3.size());
        return;
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        b.a(r2, th);
        throw th;
    L20:
        this.deflatedBytes.writeByte(0);
        goto L21
    L24:
        throw new IllegalArgumentException("Failed requirement.".toString());
    L5:
        r0 = false;
        goto L6
    }
}
