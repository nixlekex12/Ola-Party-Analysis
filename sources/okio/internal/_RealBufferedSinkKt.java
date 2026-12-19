package okio.internal;

import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import okio.RealBufferedSink;
import okio.Sink;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class _RealBufferedSinkKt {
    public static final void commonClose(@NotNull RealBufferedSink r6) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        if (r6.closed == false) goto L5;
        return;
    L5:
        Throwable th = null;
    L10:
        th = th;
    L22:
        r6.sink.close();     // Catch: Throwable -> L13
    L16:
        r6.closed = true;
        if (th != null) goto L19;
        return;
    L19:
        throw th;
    L13:
        th = move-exception;
        if (th != null) goto L16;
        th = th;
        goto L16
    L7:
        if (r6.bufferField.size() <= 0) goto L22;
        Sink r1 = r6.sink;     // Catch: Throwable -> L10
        Buffer r2 = r6.bufferField;     // Catch: Throwable -> L10
        r1.write(r2, r2.size());     // Catch: Throwable -> L10
        goto L22
    }

    @NotNull
    public static final BufferedSink commonEmit(@NotNull RealBufferedSink r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        if ((!r5.closed) == false) goto L9;
        long r0 = r5.bufferField.size();
        if (r0 <= 0) goto L7;
        r5.sink.write(r5.bufferField, r0);
    L7:
        return r5;
    L9:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonEmitCompleteSegments(@NotNull RealBufferedSink r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        if ((!r5.closed) == false) goto L9;
        long r0 = r5.bufferField.completeSegmentByteCount();
        if (r0 <= 0) goto L7;
        r5.sink.write(r5.bufferField, r0);
    L7:
        return r5;
    L9:
        throw new IllegalStateException("closed".toString());
    }

    public static final void commonFlush(@NotNull RealBufferedSink r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        if ((!r5.closed) == false) goto L10;
        if (r5.bufferField.size() <= 0) goto L7;
        Sink r0 = r5.sink;
        Buffer r1 = r5.bufferField;
        r0.write(r1, r1.size());
    L7:
        r5.sink.flush();
        return;
    L10:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final Timeout commonTimeout(@NotNull RealBufferedSink r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r1.sink.timeout();
    }

    @NotNull
    public static final String commonToString(@NotNull RealBufferedSink r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return "buffer(" + r2.sink + ')';
    }

    @NotNull
    public static final BufferedSink commonWrite(@NotNull RealBufferedSink r1, @NotNull ByteString r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "byteString");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.write(r2);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWrite(@NotNull RealBufferedSink r1, @NotNull ByteString r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "byteString");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.write(r2, r3, r4);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWrite(@NotNull RealBufferedSink r5, @NotNull Source r6, long r7) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "source");
    L4:
        if (r7 <= 0) goto L10;
        long r0 = r6.read(r5.bufferField, r7);
        if (r0 == (-1)) goto L9;
        r7 = r7 - r0;
        r5.emitCompleteSegments();
        goto L4
    L9:
        throw new EOFException();
    L10:
        return r5;
    }

    @NotNull
    public static final BufferedSink commonWrite(@NotNull RealBufferedSink r1, @NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "source");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.write(r2);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWrite(@NotNull RealBufferedSink r1, @NotNull byte[] r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "source");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.write(r2, r3, r4);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    public static final void commonWrite(@NotNull RealBufferedSink r1, @NotNull Buffer r2, long r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "source");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.write(r2, r3);
        r1.emitCompleteSegments();
        return;
    L7:
        throw new IllegalStateException("closed".toString());
    }

    public static final long commonWriteAll(@NotNull RealBufferedSink r7, @NotNull Source r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "source");
        long r0 = 0;
    L3:
        long r2 = r8.read(r7.bufferField, 8192);
        if (r2 == (-1)) goto L6;
        r0 = r0 + r2;
        r7.emitCompleteSegments();
        goto L3
    L6:
        return r0;
    }

    @NotNull
    public static final BufferedSink commonWriteByte(@NotNull RealBufferedSink r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.writeByte(r2);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWriteDecimalLong(@NotNull RealBufferedSink r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.writeDecimalLong(r2);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWriteHexadecimalUnsignedLong(@NotNull RealBufferedSink r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.writeHexadecimalUnsignedLong(r2);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWriteInt(@NotNull RealBufferedSink r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.writeInt(r2);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWriteIntLe(@NotNull RealBufferedSink r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.writeIntLe(r2);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWriteLong(@NotNull RealBufferedSink r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.writeLong(r2);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWriteLongLe(@NotNull RealBufferedSink r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.writeLongLe(r2);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWriteShort(@NotNull RealBufferedSink r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.writeShort(r2);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWriteShortLe(@NotNull RealBufferedSink r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.writeShortLe(r2);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWriteUtf8(@NotNull RealBufferedSink r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "string");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.writeUtf8(r2);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWriteUtf8(@NotNull RealBufferedSink r1, @NotNull String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "string");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.writeUtf8(r2, r3, r4);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public static final BufferedSink commonWriteUtf8CodePoint(@NotNull RealBufferedSink r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((!r1.closed) == false) goto L7;
        r1.bufferField.writeUtf8CodePoint(r2);
        return r1.emitCompleteSegments();
    L7:
        throw new IllegalStateException("closed".toString());
    }
}
