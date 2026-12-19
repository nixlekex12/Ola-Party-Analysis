package okio;

import com.google.android.gms.location.LocationRequest;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import okio.internal._BufferKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class RealBufferedSource implements BufferedSource {

    @JvmField
    @NotNull
    public final Buffer bufferField;

    @JvmField
    public boolean closed;

    @JvmField
    @NotNull
    public final Source source;

    public RealBufferedSource(@NotNull Source r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        this.source = r2;
        this.bufferField = new Buffer();
    }

    public static /* synthetic */ void getBuffer$annotations() {
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    @NotNull
    public Buffer buffer() {
        return this.bufferField;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed == true) goto L6;
        this.closed = true;
        this.source.close();
        this.bufferField.clear();
        return;
    }

    @Override // okio.BufferedSource
    public boolean exhausted() {
        if ((!this.closed) == false) goto L12;
        if (this.bufferField.exhausted() == true) goto L7;
    L9:
        return false;
    L7:
        if (this.source.read(this.bufferField, 8192) != (-1)) goto L9;
        return true;
    L12:
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    @NotNull
    public Buffer getBuffer() {
        return this.bufferField;
    }

    @Override // okio.BufferedSource
    public long indexOf(byte r7) {
        return indexOf(r7, 0, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public long indexOf(byte r7, long r8) {
        return indexOf(r7, r8, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public long indexOf(byte r9, long r10, long r12) {
        boolean r1 = true;
        if ((!this.closed) == false) goto L26;
        if (0 <= r10) goto L7;
    L9:
        r1 = false;
    L10:
        if (r1 == false) goto L24;
    L12:
        if (r10 >= r12) goto L33;
        long r2 = this.bufferField.indexOf(r9, r10, r12);
        if (r2 != (-1)) goto L22;
        long r3 = this.bufferField.size();
        if (r3 >= r12) goto L31;
        if (this.source.read(this.bufferField, 8192) == (-1)) goto L32;
        r10 = Math.max(r10, r3);
        goto L12
    L32:
        return -1;
    L31:
        return -1;
    L22:
        return r2;
    L33:
        return -1;
    L24:
        throw new IllegalArgumentException(("fromIndex=" + r10 + " toIndex=" + r12).toString());
    L7:
        if (r10 > r12) goto L9;
    L26:
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.BufferedSource
    public long indexOf(@NotNull ByteString r3) {
        Intrinsics.checkNotNullParameter(r3, "bytes");
        return indexOf(r3, 0);
    }

    @Override // okio.BufferedSource
    public long indexOf(@NotNull ByteString r9, long r10) {
        Intrinsics.checkNotNullParameter(r9, "bytes");
        if ((!this.closed) == false) goto L13;
    L4:
        long r0 = this.bufferField.indexOf(r9, r10);
        if (r0 != (-1)) goto L16;
        long r1 = this.bufferField.size();
        if (this.source.read(this.bufferField, 8192) == (-1)) goto L10;
        r10 = Math.max(r10, (r1 - ((long) r9.size())) + 1);
        goto L4
    L10:
        return -1;
    L16:
        return r0;
    L13:
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.BufferedSource
    public long indexOfElement(@NotNull ByteString r3) {
        Intrinsics.checkNotNullParameter(r3, "targetBytes");
        return indexOfElement(r3, 0);
    }

    @Override // okio.BufferedSource
    public long indexOfElement(@NotNull ByteString r9, long r10) {
        Intrinsics.checkNotNullParameter(r9, "targetBytes");
        if ((!this.closed) == false) goto L13;
    L4:
        long r0 = this.bufferField.indexOfElement(r9, r10);
        if (r0 != (-1)) goto L16;
        long r1 = this.bufferField.size();
        if (this.source.read(this.bufferField, 8192) == (-1)) goto L10;
        r10 = Math.max(r10, r1);
        goto L4
    L10:
        return -1;
    L16:
        return r0;
    L13:
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.BufferedSource
    @NotNull
    public InputStream inputStream() {
        return new AnonymousClass1(this);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.closed;
    }

    @Override // okio.BufferedSource
    @NotNull
    public BufferedSource peek() {
        return Okio.buffer(new PeekSource(this));
    }

    @Override // okio.BufferedSource
    public boolean rangeEquals(long r8, @NotNull ByteString r10) {
        Intrinsics.checkNotNullParameter(r10, "bytes");
        return rangeEquals(r8, r10, 0, r10.size());
    }

    @Override // okio.BufferedSource
    public boolean rangeEquals(long r8, @NotNull ByteString r10, int r11, int r12) {
        Intrinsics.checkNotNullParameter(r10, "bytes");
        if ((!this.closed) == false) goto L23;
        if (r8 < 0) goto L20;
        if (r11 < 0) goto L20;
        if (r12 < 0) goto L20;
        if ((r10.size() - r11) < r12) goto L20;
        int r2 = 0;
    L12:
        if (r2 >= r12) goto L27;
        long r3 = ((long) r2) + r8;
        if (request(1 + r3) == false) goto L20;
        if (this.bufferField.getByte(r3) != r10.getByte(r11 + r2)) goto L20;
        r2 = r2 + 1;
        goto L12
    L27:
        return true;
    L20:
        return false;
    L23:
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@NotNull ByteBuffer r6) {
        Intrinsics.checkNotNullParameter(r6, "sink");
        if (this.bufferField.size() != 0) goto L9;
        if (this.source.read(this.bufferField, 8192) != (-1)) goto L9;
        return -1;
    L9:
        return this.bufferField.read(r6);
    }

    @Override // okio.BufferedSource
    public int read(@NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r3, "sink");
        return read(r3, 0, r3.length);
    }

    @Override // okio.BufferedSource
    public int read(@NotNull byte[] r10, int r11, int r12) {
        Intrinsics.checkNotNullParameter(r10, "sink");
        long r7 = r12;
        _UtilKt.checkOffsetAndCount(r10.length, r11, r7);
        if (this.bufferField.size() != 0) goto L8;
        if (this.source.read(this.bufferField, 8192) != (-1)) goto L8;
        return -1;
    L8:
        return this.bufferField.read(r10, r11, (int) Math.min(r7, this.bufferField.size()));
    }

    @Override // okio.Source
    public long read(@NotNull Buffer r8, long r9) {
        Intrinsics.checkNotNullParameter(r8, "sink");
        if (r9 < 0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L19;
        if ((true ^ this.closed) == false) goto L17;
        if (this.bufferField.size() != 0) goto L15;
        if (this.source.read(this.bufferField, 8192) != (-1)) goto L15;
        return -1;
    L15:
        return this.bufferField.read(r8, Math.min(r9, this.bufferField.size()));
    L17:
        throw new IllegalStateException("closed".toString());
    L19:
        throw new IllegalArgumentException(("byteCount < 0: " + r9).toString());
    L5:
        r3 = false;
        goto L6
    }

    @Override // okio.BufferedSource
    public long readAll(@NotNull Sink r10) {
        Intrinsics.checkNotNullParameter(r10, "sink");
        long r2 = 0;
    L3:
        long r4 = this.source.read(this.bufferField, 8192);
        Buffer r5 = this.bufferField;
        if (r4 == (-1)) goto L9;
        long r6 = r5.completeSegmentByteCount();
        if (r6 <= 0) goto L3;
        r2 = r2 + r6;
        r10.write(this.bufferField, r6);
        goto L3
    L9:
        if (r5.size() <= 0) goto L17;
        long r3 = r2 + this.bufferField.size();
        Buffer r0 = this.bufferField;
        r10.write(r0, r0.size());
        return r3;
    L17:
        return r2;
    }

    @Override // okio.BufferedSource
    public byte readByte() {
        require(1);
        return this.bufferField.readByte();
    }

    @Override // okio.BufferedSource
    @NotNull
    public byte[] readByteArray() {
        this.bufferField.writeAll(this.source);
        return this.bufferField.readByteArray();
    }

    @Override // okio.BufferedSource
    @NotNull
    public byte[] readByteArray(long r2) {
        require(r2);
        return this.bufferField.readByteArray(r2);
    }

    @Override // okio.BufferedSource
    @NotNull
    public ByteString readByteString() {
        this.bufferField.writeAll(this.source);
        return this.bufferField.readByteString();
    }

    @Override // okio.BufferedSource
    @NotNull
    public ByteString readByteString(long r2) {
        require(r2);
        return this.bufferField.readByteString(r2);
    }

    @Override // okio.BufferedSource
    public long readDecimalLong() {
        require(1);
        long r4 = 0;
    L3:
        long r6 = r4 + 1;
        if (request(r6) == false) goto L20;
        byte r8 = this.bufferField.getByte(r4);
        if (r8 < ((byte) 48)) goto L10;
        if (r8 > ((byte) 57)) goto L10;
    L14:
        r4 = r6;
    L10:
        if (r4 != 0) goto L15;
        if (r8 == ((byte) 45)) goto L14;
    L15:
        if (r4 != 0) goto L20;
        StringBuilder r1 = new StringBuilder();
        r1.append("Expected a digit or '-' but was 0x");
        String r2 = Integer.toString(r8, CharsKt.checkRadix(CharsKt.checkRadix(16)));
        Intrinsics.checkNotNullExpressionValue(r2, "toString(this, checkRadix(radix))");
        r1.append(r2);
        throw new NumberFormatException(r1.toString());
    L20:
        return this.bufferField.readDecimalLong();
    }

    @Override // okio.BufferedSource
    public void readFully(@NotNull Buffer r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "sink");
        require(r3);     // Catch: EOFException -> L6
        this.bufferField.readFully(r2, r3);
        return;
    L6:
        e = move-exception;
        r2.writeAll(this.bufferField);
        throw e;
    }

    @Override // okio.BufferedSource
    public void readFully(@NotNull byte[] r8) {
        Intrinsics.checkNotNullParameter(r8, "sink");
        require(r8.length);     // Catch: EOFException -> L6
        this.bufferField.readFully(r8);
        return;
    L6:
        e = move-exception;
        int r1 = 0;
    L9:
        if (this.bufferField.size() <= 0) goto L15;
        Buffer r2 = this.bufferField;
        int r3 = r2.read(r8, r1, (int) r2.size());
        if (r3 == (-1)) goto L14;
        r1 = r1 + r3;
        goto L9
    L14:
        throw new AssertionError();
    L15:
        throw e;
    }

    @Override // okio.BufferedSource
    public long readHexadecimalUnsignedLong() {
        require(1);
        int r0 = 0;
    L3:
        int r1 = r0 + 1;
        if (request(r1) == false) goto L24;
        byte r2 = this.bufferField.getByte(r0);
        if (r2 < ((byte) 48)) goto L10;
        if (r2 > ((byte) 57)) goto L10;
    L18:
        r0 = r1;
    L10:
        if (r2 < ((byte) 97)) goto L14;
        if (r2 <= ((byte) LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)) goto L18;
    L14:
        if (r2 < ((byte) 65)) goto L19;
        if (r2 <= ((byte) 70)) goto L18;
    L19:
        if (r0 != 0) goto L24;
        StringBuilder r3 = new StringBuilder();
        r3.append("Expected leading [0-9a-fA-F] character but was 0x");
        String r4 = Integer.toString(r2, CharsKt.checkRadix(CharsKt.checkRadix(16)));
        Intrinsics.checkNotNullExpressionValue(r4, "toString(this, checkRadix(radix))");
        r3.append(r4);
        throw new NumberFormatException(r3.toString());
    L24:
        return this.bufferField.readHexadecimalUnsignedLong();
    }

    @Override // okio.BufferedSource
    public int readInt() {
        require(4);
        return this.bufferField.readInt();
    }

    @Override // okio.BufferedSource
    public int readIntLe() {
        require(4);
        return this.bufferField.readIntLe();
    }

    @Override // okio.BufferedSource
    public long readLong() {
        require(8);
        return this.bufferField.readLong();
    }

    @Override // okio.BufferedSource
    public long readLongLe() {
        require(8);
        return this.bufferField.readLongLe();
    }

    @Override // okio.BufferedSource
    public short readShort() {
        require(2);
        return this.bufferField.readShort();
    }

    @Override // okio.BufferedSource
    public short readShortLe() {
        require(2);
        return this.bufferField.readShortLe();
    }

    @Override // okio.BufferedSource
    @NotNull
    public String readString(long r2, @NotNull Charset r4) {
        Intrinsics.checkNotNullParameter(r4, "charset");
        require(r2);
        return this.bufferField.readString(r2, r4);
    }

    @Override // okio.BufferedSource
    @NotNull
    public String readString(@NotNull Charset r3) {
        Intrinsics.checkNotNullParameter(r3, "charset");
        this.bufferField.writeAll(this.source);
        return this.bufferField.readString(r3);
    }

    @Override // okio.BufferedSource
    @NotNull
    public String readUtf8() {
        this.bufferField.writeAll(this.source);
        return this.bufferField.readUtf8();
    }

    @Override // okio.BufferedSource
    @NotNull
    public String readUtf8(long r2) {
        require(r2);
        return this.bufferField.readUtf8(r2);
    }

    @Override // okio.BufferedSource
    public int readUtf8CodePoint() {
        require(1);
        byte r0 = this.bufferField.getByte(0);
        if ((r0 & 224) != 192) goto L7;
        long r1 = 2;
    L5:
        require(r1);
    L13:
        return this.bufferField.readUtf8CodePoint();
    L7:
        if ((r0 & 240) != 224) goto L10;
        r1 = 3;
        goto L5
    L10:
        if ((r0 & 248) != 240) goto L13;
        r1 = 4;
        goto L5
    }

    @Override // okio.BufferedSource
    @Nullable
    public String readUtf8Line() {
        long r0 = indexOf((byte) 10);
        if (r0 != (-1)) goto L9;
        if (this.bufferField.size() != 0) goto L10;
        return null;
    L10:
        return readUtf8(this.bufferField.size());
    L9:
        return _BufferKt.readUtf8Line(this.bufferField, r0);
    }

    @Override // okio.BufferedSource
    @NotNull
    public String readUtf8LineStrict() {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    @NotNull
    public String readUtf8LineStrict(long r14) {
        if (r14 < 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L29;
        if (r14 != Long.MAX_VALUE) goto L10;
        long r4 = Long.MAX_VALUE;
    L11:
        byte r12 = (byte) 10;
        long r6 = indexOf(r12, 0, r4);
        if (r6 == (-1)) goto L15;
        return _BufferKt.readUtf8Line(this.bufferField, r6);
    L15:
        if (r4 < Long.MAX_VALUE) goto L17;
    L26:
        Buffer r7 = new Buffer();
        Buffer r1 = this.bufferField;
        r1.copyTo(r7, 0, Math.min(32, r1.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.bufferField.size(), r14) + " content=" + r7.readByteString().hex() + 8230);
    L17:
        if (request(r4) == false) goto L26;
        if (this.bufferField.getByte(r4 - 1) != ((byte) 13)) goto L26;
        if (request(1 + r4) == false) goto L26;
        if (this.bufferField.getByte(r4) != r12) goto L26;
        return _BufferKt.readUtf8Line(this.bufferField, r4);
    L10:
        r4 = r14 + 1;
        goto L11
    L29:
        throw new IllegalArgumentException(("limit < 0: " + r14).toString());
    L5:
        r0 = false;
        goto L6
    }

    @Override // okio.BufferedSource
    public boolean request(long r8) {
        if (r8 < 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L19;
        if ((!this.closed) == false) goto L17;
    L10:
        if (this.bufferField.size() >= r8) goto L14;
        if (this.source.read(this.bufferField, 8192) != (-1)) goto L10;
        return false;
    L14:
        return true;
    L17:
        throw new IllegalStateException("closed".toString());
    L19:
        throw new IllegalArgumentException(("byteCount < 0: " + r8).toString());
    L5:
        r2 = false;
        goto L6
    }

    @Override // okio.BufferedSource
    public void require(long r1) {
        if (request(r1) == false) goto L6;
        return;
    L6:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public int select(@NotNull Options r9) {
        Intrinsics.checkNotNullParameter(r9, "options");
        if ((!this.closed) == false) goto L14;
    L4:
        int r0 = _BufferKt.selectPrefix(this.bufferField, r9, true);
        if (r0 != (-2)) goto L6;
        if (this.source.read(this.bufferField, 8192) != (-1)) goto L4;
    L8:
        return -1;
    L6:
        if (r0 == (-1)) goto L8;
        this.bufferField.skip(r9.getByteStrings$okio()[r0].size());
        return r0;
    L14:
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.BufferedSource
    public void skip(long r6) {
        if ((!this.closed) == false) goto L16;
    L5:
        if (r6 <= 0) goto L14;
        if (this.bufferField.size() != 0) goto L13;
        if (this.source.read(this.bufferField, 8192) != (-1)) goto L13;
        throw new EOFException();
    L13:
        long r0 = Math.min(r6, this.bufferField.size());
        this.bufferField.skip(r0);
        r6 = r6 - r0;
        goto L5
    L14:
        return;
    L16:
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.Source
    @NotNull
    public Timeout timeout() {
        return this.source.timeout();
    }

    @NotNull
    public String toString() {
        return "buffer(" + this.source + ')';
    }
}
