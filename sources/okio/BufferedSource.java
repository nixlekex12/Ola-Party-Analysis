package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface BufferedSource extends Source, ReadableByteChannel {
    @Deprecated
    @NotNull
    Buffer buffer();

    boolean exhausted() throws IOException;

    @NotNull
    Buffer getBuffer();

    long indexOf(byte r1) throws IOException;

    long indexOf(byte r1, long r2) throws IOException;

    long indexOf(byte r1, long r2, long r4) throws IOException;

    long indexOf(@NotNull ByteString r1) throws IOException;

    long indexOf(@NotNull ByteString r1, long r2) throws IOException;

    long indexOfElement(@NotNull ByteString r1) throws IOException;

    long indexOfElement(@NotNull ByteString r1, long r2) throws IOException;

    @NotNull
    InputStream inputStream();

    @NotNull
    BufferedSource peek();

    boolean rangeEquals(long r1, @NotNull ByteString r3) throws IOException;

    boolean rangeEquals(long r1, @NotNull ByteString r3, int r4, int r5) throws IOException;

    int read(@NotNull byte[] r1) throws IOException;

    int read(@NotNull byte[] r1, int r2, int r3) throws IOException;

    long readAll(@NotNull Sink r1) throws IOException;

    byte readByte() throws IOException;

    @NotNull
    byte[] readByteArray() throws IOException;

    @NotNull
    byte[] readByteArray(long r1) throws IOException;

    @NotNull
    ByteString readByteString() throws IOException;

    @NotNull
    ByteString readByteString(long r1) throws IOException;

    long readDecimalLong() throws IOException;

    void readFully(@NotNull Buffer r1, long r2) throws IOException;

    void readFully(@NotNull byte[] r1) throws IOException;

    long readHexadecimalUnsignedLong() throws IOException;

    int readInt() throws IOException;

    int readIntLe() throws IOException;

    long readLong() throws IOException;

    long readLongLe() throws IOException;

    short readShort() throws IOException;

    short readShortLe() throws IOException;

    @NotNull
    String readString(long r1, @NotNull Charset r3) throws IOException;

    @NotNull
    String readString(@NotNull Charset r1) throws IOException;

    @NotNull
    String readUtf8() throws IOException;

    @NotNull
    String readUtf8(long r1) throws IOException;

    int readUtf8CodePoint() throws IOException;

    @Nullable
    String readUtf8Line() throws IOException;

    @NotNull
    String readUtf8LineStrict() throws IOException;

    @NotNull
    String readUtf8LineStrict(long r1) throws IOException;

    boolean request(long r1) throws IOException;

    void require(long r1) throws IOException;

    int select(@NotNull Options r1) throws IOException;

    void skip(long r1) throws IOException;
}
