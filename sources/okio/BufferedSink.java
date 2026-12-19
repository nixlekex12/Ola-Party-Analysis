package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface BufferedSink extends Sink, WritableByteChannel {
    @Deprecated
    @NotNull
    Buffer buffer();

    @NotNull
    BufferedSink emit() throws IOException;

    @NotNull
    BufferedSink emitCompleteSegments() throws IOException;

    @Override // okio.Sink, java.io.Flushable
    void flush() throws IOException;

    @NotNull
    Buffer getBuffer();

    @NotNull
    OutputStream outputStream();

    @NotNull
    BufferedSink write(@NotNull ByteString r1) throws IOException;

    @NotNull
    BufferedSink write(@NotNull ByteString r1, int r2, int r3) throws IOException;

    @NotNull
    BufferedSink write(@NotNull Source r1, long r2) throws IOException;

    @NotNull
    BufferedSink write(@NotNull byte[] r1) throws IOException;

    @NotNull
    BufferedSink write(@NotNull byte[] r1, int r2, int r3) throws IOException;

    long writeAll(@NotNull Source r1) throws IOException;

    @NotNull
    BufferedSink writeByte(int r1) throws IOException;

    @NotNull
    BufferedSink writeDecimalLong(long r1) throws IOException;

    @NotNull
    BufferedSink writeHexadecimalUnsignedLong(long r1) throws IOException;

    @NotNull
    BufferedSink writeInt(int r1) throws IOException;

    @NotNull
    BufferedSink writeIntLe(int r1) throws IOException;

    @NotNull
    BufferedSink writeLong(long r1) throws IOException;

    @NotNull
    BufferedSink writeLongLe(long r1) throws IOException;

    @NotNull
    BufferedSink writeShort(int r1) throws IOException;

    @NotNull
    BufferedSink writeShortLe(int r1) throws IOException;

    @NotNull
    BufferedSink writeString(@NotNull String r1, int r2, int r3, @NotNull Charset r4) throws IOException;

    @NotNull
    BufferedSink writeString(@NotNull String r1, @NotNull Charset r2) throws IOException;

    @NotNull
    BufferedSink writeUtf8(@NotNull String r1) throws IOException;

    @NotNull
    BufferedSink writeUtf8(@NotNull String r1, int r2, int r3) throws IOException;

    @NotNull
    BufferedSink writeUtf8CodePoint(int r1) throws IOException;
}
