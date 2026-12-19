package okio;

import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import okio.internal._BufferKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {

    @JvmField
    @Nullable
    public Segment head;
    private long size;

    @Metadata
    public static final class UnsafeCursor implements Closeable {

        @JvmField
        @Nullable
        public Buffer buffer;

        @JvmField
        @Nullable
        public byte[] data;

        @JvmField
        public int end;

        @JvmField
        public long offset;

        @JvmField
        public boolean readWrite;

        @Nullable
        private Segment segment;

        @JvmField
        public int start;

        public UnsafeCursor() {
            this.offset = -1;
            this.start = -1;
            this.end = -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.buffer == null) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L10;
            this.buffer = null;
            setSegment$okio(null);
            this.offset = -1;
            this.data = null;
            this.start = -1;
            this.end = -1;
            return;
        L10:
            throw new IllegalStateException("not attached to a buffer".toString());
        L5:
            r0 = false;
            goto L6
        }

        public final long expandBuffer(int r10) {
            boolean r0 = true;
            if (r10 <= 0) goto L5;
            boolean r2 = true;
        L6:
            if (r2 == false) goto L25;
            if (r10 <= 8192) goto L11;
            r0 = false;
        L11:
            if (r0 == false) goto L23;
            Buffer r1 = this.buffer;
            if (r1 == null) goto L21;
            if (this.readWrite == false) goto L19;
            long r3 = r1.size();
            Segment r11 = r1.writableSegment$okio(r10);
            int r4 = 8192 - r11.limit;
            r11.limit = Segment.SIZE;
            long r5 = r4;
            r1.setSize$okio(r3 + r5);
            setSegment$okio(r11);
            this.offset = r3;
            this.data = r11.data;
            this.start = 8192 - r4;
            this.end = Segment.SIZE;
            return r5;
        L19:
            throw new IllegalStateException("expandBuffer() only permitted for read/write buffers".toString());
        L21:
            throw new IllegalStateException("not attached to a buffer".toString());
        L23:
            throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + r10).toString());
        L25:
            throw new IllegalArgumentException(("minByteCount <= 0: " + r10).toString());
        L5:
            r2 = false;
            goto L6
        }

        @Nullable
        public final Segment getSegment$okio() {
            return this.segment;
        }

        public final int next() {
            long r0 = this.offset;
            Buffer r2 = this.buffer;
            Intrinsics.e(r2);
            if (r0 == r2.size()) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == false) goto L14;
            long r3 = this.offset;
            if (r3 != (-1)) goto L10;
            long r4 = 0;
        L12:
            return seek(r4);
        L10:
            r4 = r3 + ((long) (this.end - this.start));
            goto L12
        L14:
            throw new IllegalStateException("no more bytes".toString());
        L5:
            r1 = false;
            goto L6
        }

        public final long resizeBuffer(long r17) {
            Buffer r3 = this.buffer;
            if (r3 == null) goto L36;
            if (this.readWrite == false) goto L34;
            long r4 = r3.size();
            int r7 = 1;
            if (r17 <= r4) goto L9;
            if (r17 <= r4) goto L31;
            long r10 = r17 - r4;
            boolean r12 = true;
        L26:
            if (r10 <= 0) goto L31;
            Segment r13 = r3.writableSegment$okio(r7);
            int r15 = (int) Math.min(r10, 8192 - r13.limit);
            r13.limit += r15;
            r10 = r10 - ((long) r15);
            if (r12 == true) goto L29;
            r7 = 1;
            goto L26
        L29:
            setSegment$okio(r13);
            this.offset = r4;
            this.data = r13.data;
            int r6 = r13.limit;
            this.start = r6 - r15;
            this.end = r6;
            r7 = 1;
            r12 = false;
        L31:
            r3.setSize$okio(r17);
            return r4;
        L9:
            if (r17 < 0) goto L11;
            boolean r8 = true;
        L12:
            if (r8 == false) goto L22;
            long r9 = r4 - r17;
        L15:
            if (r9 <= 0) goto L20;
            Segment r11 = r3.head;
            Intrinsics.e(r11);
            Segment r14 = r11.prev;
            Intrinsics.e(r14);
            int r16 = r14.limit;
            long r18 = r16 - r14.pos;
            if (r18 > r9) goto L19;
            r3.head = r14.pop();
            SegmentPool.recycle(r14);
            r9 = r9 - r18;
            goto L15
        L19:
            r14.limit = r16 - ((int) r9);
        L20:
            setSegment$okio(null);
            this.offset = r17;
            this.data = null;
            this.start = -1;
            this.end = -1;
            goto L31
        L22:
            throw new IllegalArgumentException(("newSize < 0: " + r17).toString());
        L11:
            r8 = false;
            goto L12
        L34:
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
        L36:
            throw new IllegalStateException("not attached to a buffer".toString());
        }

        public final int seek(long r18) {
            Buffer r3 = this.buffer;
            if (r3 == null) goto L43;
            if (r18 < (-1)) goto L41;
            if (r18 > r3.size()) goto L41;
            if (r18 != (-1)) goto L11;
        L38:
            setSegment$okio(null);
            this.offset = r18;
            this.data = null;
            this.start = -1;
            this.end = -1;
            return -1;
        L11:
            if (r18 == r3.size()) goto L38;
            long r4 = 0;
            long r6 = r3.size();
            Segment r8 = r3.head;
            if (getSegment$okio() == null) goto L19;
            long r9 = this.offset;
            int r11 = this.start;
            Segment r12 = getSegment$okio();
            Intrinsics.e(r12);
            long r10 = r9 - ((long) (r11 - r12.pos));
            if (r10 <= r18) goto L18;
            r8 = getSegment$okio();
            r6 = r10;
            Segment r13 = r8;
        L21:
            if ((r6 - r18) <= (r18 - r4)) goto L26;
        L22:
            Intrinsics.e(r13);
            int r7 = r13.limit;
            int r14 = r13.pos;
            if (r18 < (((long) (r7 - r14)) + r4)) goto L30;
            r4 = r4 + ((long) (r7 - r14));
            r13 = r13.next;
        L30:
            if (this.readWrite == false) goto L37;
            Intrinsics.e(r13);
            if (r13.shared == false) goto L37;
            Segment r15 = r13.unsharedCopy();
            if (r3.head != r13) goto L36;
            r3.head = r15;
        L36:
            r13 = r13.push(r15);
            Segment r5 = r13.prev;
            Intrinsics.e(r5);
            r5.pop();
        L37:
            setSegment$okio(r13);
            this.offset = r18;
            Intrinsics.e(r13);
            this.data = r13.data;
            int r16 = r13.pos + ((int) (r18 - r4));
            this.start = r16;
            int r1 = r13.limit;
            this.end = r1;
            return r1 - r16;
        L26:
            if (r6 <= r18) goto L28;
            Intrinsics.e(r8);
            r8 = r8.prev;
            Intrinsics.e(r8);
            r6 = r6 - ((long) (r8.limit - r8.pos));
            goto L26
        L28:
            r4 = r6;
            r13 = r8;
            goto L30
        L18:
            r13 = getSegment$okio();
            r4 = r10;
            goto L21
        L19:
            r13 = r8;
        L41:
            throw new ArrayIndexOutOfBoundsException("offset=" + r18 + " > size=" + r3.size());
        L43:
            throw new IllegalStateException("not attached to a buffer".toString());
        }

        public final void setSegment$okio(@Nullable Segment r1) {
            this.segment = r1;
        }
    }

    public Buffer() {
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer r6, OutputStream r7, long r8, long r10, int r12, Object r13) throws IOException {
        if ((r12 & 2) == 0) goto L5;
        r8 = 0;
    L5:
        long r2 = r8;
        if ((r12 & 4) == 0) goto L9;
        r10 = r6.size - r2;
    L9:
        return r6.copyTo(r7, r2, r10);
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer r0, Buffer r1, long r2, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        return r0.copyTo(r1, r2);
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer r6, Buffer r7, long r8, long r10, int r12, Object r13) {
        if ((r12 & 2) == 0) goto L6;
        r8 = 0;
    L6:
        return r6.copyTo(r7, r8, r10);
    }

    private final ByteString digest(String r6) {
        MessageDigest r7 = MessageDigest.getInstance(r6);
        Segment r0 = this.head;
        if (r0 == null) goto L8;
        byte[] r1 = r0.data;
        int r2 = r0.pos;
        r7.update(r1, r2, r0.limit - r2);
        Segment r3 = r0.next;
    L5:
        Intrinsics.e(r3);
        if (r3 == r0) goto L8;
        byte[] r4 = r3.data;
        int r5 = r3.pos;
        r7.update(r4, r5, r3.limit - r5);
        r3 = r3.next;
    L8:
        byte[] r8 = r7.digest();
        Intrinsics.checkNotNullExpressionValue(r8, "messageDigest.digest()");
        return new ByteString(r8);
    }

    private final ByteString hmac(String r5, ByteString r6) {
        Mac r0 = Mac.getInstance(r5);     // Catch: InvalidKeyException -> L10
        r0.init(new SecretKeySpec(r6.internalArray$okio(), r5));     // Catch: InvalidKeyException -> L10
        Segment r7 = this.head;     // Catch: InvalidKeyException -> L10
        if (r7 == null) goto L8;
        byte[] r8 = r7.data;     // Catch: InvalidKeyException -> L10
        int r1 = r7.pos;     // Catch: InvalidKeyException -> L10
        r0.update(r8, r1, r7.limit - r1);     // Catch: InvalidKeyException -> L10
        Segment r9 = r7.next;     // Catch: InvalidKeyException -> L10
    L5:
        Intrinsics.e(r9);     // Catch: InvalidKeyException -> L10
        if (r9 == r7) goto L8;
        byte[] r2 = r9.data;     // Catch: InvalidKeyException -> L10
        int r3 = r9.pos;     // Catch: InvalidKeyException -> L10
        r0.update(r2, r3, r9.limit - r3);     // Catch: InvalidKeyException -> L10
        r9 = r9.next;     // Catch: InvalidKeyException -> L10
    L8:
        byte[] r10 = r0.doFinal();     // Catch: InvalidKeyException -> L10
        Intrinsics.checkNotNullExpressionValue(r10, "mac.doFinal()");     // Catch: InvalidKeyException -> L10
        return new ByteString(r10);
    L10:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public static /* synthetic */ UnsafeCursor readAndWriteUnsafe$default(Buffer r0, UnsafeCursor r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = _UtilKt.getDEFAULT__new_UnsafeCursor();
    L6:
        return r0.readAndWriteUnsafe(r1);
    }

    private final void readFrom(InputStream r5, long r6, boolean r8) throws IOException {
    L3:
        if (r6 > 0) goto L7;
        if (r8 == true) goto L7;
        return;
    L7:
        Segment r0 = writableSegment$okio(1);
        int r1 = r5.read(r0.data, r0.limit, (int) Math.min(r6, 8192 - r0.limit));
        if (r1 == (-1)) goto L10;
        r0.limit += r1;
        long r2 = r1;
        this.size += r2;
        r6 = r6 - r2;
        goto L3
    L10:
        if (r0.pos != r0.limit) goto L12;
        this.head = r0.pop();
        SegmentPool.recycle(r0);
    L12:
        if (r8 == false) goto L15;
        return;
    L15:
        throw new EOFException();
    }

    public static /* synthetic */ UnsafeCursor readUnsafe$default(Buffer r0, UnsafeCursor r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = _UtilKt.getDEFAULT__new_UnsafeCursor();
    L6:
        return r0.readUnsafe(r1);
    }

    public static /* synthetic */ Buffer writeTo$default(Buffer r0, OutputStream r1, long r2, int r4, Object r5) throws IOException {
        if ((r4 & 2) == 0) goto L6;
        r2 = r0.size;
    L6:
        return r0.writeTo(r1, r2);
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_getByte, reason: not valid java name */
    public final byte m977deprecated_getByte(long r1) {
        return getByte(r1);
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final long m978deprecated_size() {
        return this.size;
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    @NotNull
    public Buffer buffer() {
        return this;
    }

    public final void clear() {
        skip(size());
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return m979clone();
    }

    @NotNull
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public Buffer m979clone() {
        return copy();
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final long completeSegmentByteCount() {
        long r0 = size();
        if (r0 == 0) goto L12;
        Segment r2 = this.head;
        Intrinsics.e(r2);
        Segment r3 = r2.prev;
        Intrinsics.e(r3);
        int r4 = r3.limit;
        if (r4 >= 8192) goto L11;
        if (r3.owner == false) goto L11;
        r0 = r0 - ((long) (r4 - r3.pos));
    L11:
        return r0;
    L12:
        return 0;
    }

    @NotNull
    public final Buffer copy() {
        Buffer r0 = new Buffer();
        if (size() == 0) goto L9;
        Segment r1 = this.head;
        Intrinsics.e(r1);
        Segment r2 = r1.sharedCopy();
        r0.head = r2;
        r2.prev = r2;
        r2.next = r2;
        Segment r3 = r1.next;
    L6:
        if (r3 == r1) goto L8;
        Segment r4 = r2.prev;
        Intrinsics.e(r4);
        Intrinsics.e(r3);
        r4.push(r3.sharedCopy());
        r3 = r3.next;
        goto L6
    L8:
        r0.setSize$okio(size());
    L9:
        return r0;
    }

    @JvmOverloads
    @NotNull
    public final Buffer copyTo(@NotNull OutputStream r10) throws IOException {
        Intrinsics.checkNotNullParameter(r10, "out");
        return copyTo$default(this, r10, 0, 0, 6, null);
    }

    @JvmOverloads
    @NotNull
    public final Buffer copyTo(@NotNull OutputStream r10, long r11) throws IOException {
        Intrinsics.checkNotNullParameter(r10, "out");
        return copyTo$default(this, r10, r11, 0, 4, null);
    }

    @JvmOverloads
    @NotNull
    public final Buffer copyTo(@NotNull OutputStream r9, long r10, long r12) throws IOException {
        Intrinsics.checkNotNullParameter(r9, "out");
        _UtilKt.checkOffsetAndCount(this.size, r10, r12);
        if (r12 != 0) goto L5;
        return this;
    L5:
        Segment r2 = this.head;
    L6:
        Intrinsics.e(r2);
        int r3 = r2.limit;
        int r4 = r2.pos;
        if (r10 < (r3 - r4)) goto L10;
        r10 = r10 - ((long) (r3 - r4));
        r2 = r2.next;
    L10:
        if (r12 <= 0) goto L12;
        Intrinsics.e(r2);
        int r11 = (int) (((long) r2.pos) + r10);
        int r13 = (int) Math.min(r2.limit - r11, r12);
        r9.write(r2.data, r11, r13);
        r12 = r12 - ((long) r13);
        r2 = r2.next;
        r10 = 0;
        goto L10
    L12:
        return this;
    }

    @NotNull
    public final Buffer copyTo(@NotNull Buffer r9, long r10) {
        Intrinsics.checkNotNullParameter(r9, "out");
        return copyTo(r9, r10, this.size - r10);
    }

    @NotNull
    public final Buffer copyTo(@NotNull Buffer r9, long r10, long r12) {
        Intrinsics.checkNotNullParameter(r9, "out");
        _UtilKt.checkOffsetAndCount(size(), r10, r12);
        if (r12 == 0) goto L16;
        r9.setSize$okio(r9.size() + r12);
        Segment r2 = this.head;
    L6:
        Intrinsics.e(r2);
        int r3 = r2.limit;
        int r4 = r2.pos;
        if (r10 < (r3 - r4)) goto L10;
        r10 = r10 - ((long) (r3 - r4));
        r2 = r2.next;
    L10:
        if (r12 <= 0) goto L16;
        Intrinsics.e(r2);
        Segment r5 = r2.sharedCopy();
        int r6 = r5.pos + ((int) r10);
        r5.pos = r6;
        r5.limit = Math.min(r6 + ((int) r12), r5.limit);
        Segment r11 = r9.head;
        if (r11 != null) goto L14;
        r5.prev = r5;
        r5.next = r5;
        r9.head = r5;
    L15:
        r12 = r12 - ((long) (r5.limit - r5.pos));
        r2 = r2.next;
        r10 = 0;
        goto L10
    L14:
        Intrinsics.e(r11);
        Segment r13 = r11.prev;
        Intrinsics.e(r13);
        r13.push(r5);
    L16:
        return this;
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer emit() {
        return this;
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink emit() {
        return emit();
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer emitCompleteSegments() {
        return this;
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink emitCompleteSegments() {
        return emitCompleteSegments();
    }

    public boolean equals(@Nullable Object r21) {
        if (this != r21) goto L6;
    L4:
        return true;
    L6:
        if ((r21 instanceof Buffer) == false) goto L37;
        Buffer r1 = (Buffer) r21;
        if (size() == r1.size()) goto L12;
        return false;
    L12:
        if (size() == 0) goto L4;
        Segment r4 = this.head;
        Intrinsics.e(r4);
        Segment r2 = r1.head;
        Intrinsics.e(r2);
        int r5 = r4.pos;
        int r8 = r2.pos;
        long r9 = 0;
    L16:
        if (r9 >= size()) goto L4;
        long r11 = Math.min(r4.limit - r5, r2.limit - r8);
        long r13 = 0;
    L19:
        if (r13 >= r11) goto L25;
        int r16 = r5 + 1;
        int r17 = r8 + 1;
        if (r4.data[r5] != r2.data[r8]) goto L39;
        r13 = r13 + 1;
        r5 = r16;
        r8 = r17;
        goto L19
    L39:
        return false;
    L25:
        if (r5 != r4.limit) goto L28;
        r4 = r4.next;
        Intrinsics.e(r4);
        r5 = r4.pos;
    L28:
        if (r8 != r2.limit) goto L30;
        r2 = r2.next;
        Intrinsics.e(r2);
        r8 = r2.pos;
    L30:
        r9 = r9 + r11;
        goto L16
    L37:
        return false;
    }

    @Override // okio.BufferedSource
    public boolean exhausted() {
        if (this.size != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() {
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    @NotNull
    public Buffer getBuffer() {
        return this;
    }

    @JvmName
    public final byte getByte(long r7) {
        _UtilKt.checkOffsetAndCount(size(), r7, 1);
        Segment r0 = this.head;
        if (r0 != null) goto L5;
        Intrinsics.e(null);
        throw null;
    L5:
        if ((size() - r7) >= r7) goto L11;
        long r1 = size();
    L8:
        if (r1 <= r7) goto L10;
        r0 = r0.prev;
        Intrinsics.e(r0);
        r1 = r1 - ((long) (r0.limit - r0.pos));
        goto L8
    L10:
        Intrinsics.e(r0);
        return r0.data[(int) ((((long) r0.pos) + r7) - r1)];
    L11:
        long r2 = 0;
    L12:
        long r3 = ((long) (r0.limit - r0.pos)) + r2;
        if (r3 > r7) goto L15;
        r0 = r0.next;
        Intrinsics.e(r0);
        r2 = r3;
        goto L12
    L15:
        Intrinsics.e(r0);
        return r0.data[(int) ((((long) r0.pos) + r7) - r2)];
    }

    public int hashCode() {
        Segment r0 = this.head;
        if (r0 != null) goto L5;
        return 0;
    L5:
        int r1 = 1;
    L6:
        int r2 = r0.pos;
        int r3 = r0.limit;
    L7:
        if (r2 >= r3) goto L9;
        r1 = (r1 * 31) + r0.data[r2];
        r2 = r2 + 1;
        goto L7
    L9:
        r0 = r0.next;
        Intrinsics.e(r0);
        if (r0 != this.head) goto L6;
        return r1;
    }

    @NotNull
    public final ByteString hmacSha1(@NotNull ByteString r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return hmac("HmacSHA1", r2);
    }

    @NotNull
    public final ByteString hmacSha256(@NotNull ByteString r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return hmac("HmacSHA256", r2);
    }

    @NotNull
    public final ByteString hmacSha512(@NotNull ByteString r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return hmac("HmacSHA512", r2);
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
    public long indexOf(byte r11, long r12, long r14) {
        boolean r0 = false;
        long r1 = 0;
        if (0 <= r12) goto L5;
    L7:
        if (r0 == false) goto L46;
        if (r14 <= size()) goto L12;
        r14 = size();
    L12:
        if (r12 == r14) goto L55;
        Segment r2 = this.head;
        if (r2 != null) goto L18;
        return -1;
    L18:
        if ((size() - r12) >= r12) goto L32;
        r1 = size();
    L21:
        if (r1 <= r12) goto L24;
        r2 = r2.prev;
        Intrinsics.e(r2);
        r1 = r1 - ((long) (r2.limit - r2.pos));
    L24:
        if (r1 >= r14) goto L57;
        byte[] r5 = r2.data;
        int r7 = (int) Math.min(r2.limit, (((long) r2.pos) + r14) - r1);
        int r13 = (int) ((((long) r2.pos) + r12) - r1);
    L26:
        if (r13 >= r7) goto L31;
        if (r5[r13] == r11) goto L44;
        r13 = r13 + 1;
    L44:
        return ((long) (r13 - r2.pos)) + r1;
    L31:
        r1 = r1 + ((long) (r2.limit - r2.pos));
        r2 = r2.next;
        Intrinsics.e(r2);
        r12 = r1;
        goto L24
    L57:
        return -1;
    L32:
        long r6 = ((long) (r2.limit - r2.pos)) + r1;
        if (r6 > r12) goto L36;
        r2 = r2.next;
        Intrinsics.e(r2);
        r1 = r6;
    L36:
        if (r1 >= r14) goto L58;
        byte[] r8 = r2.data;
        int r9 = (int) Math.min(r2.limit, (((long) r2.pos) + r14) - r1);
        r13 = (int) ((((long) r2.pos) + r12) - r1);
    L38:
        if (r13 >= r9) goto L43;
        if (r8[r13] == r11) goto L44;
        r13 = r13 + 1;
        goto L38
    L43:
        r1 = r1 + ((long) (r2.limit - r2.pos));
        r2 = r2.next;
        Intrinsics.e(r2);
        r12 = r1;
        goto L36
    L58:
        return -1;
    L55:
        return -1;
    L46:
        throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + r12 + " toIndex=" + r14).toString());
    L5:
        if (r12 > r14) goto L7;
        r0 = true;
        goto L7
    }

    @Override // okio.BufferedSource
    public long indexOf(@NotNull ByteString r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "bytes");
        return indexOf(r3, 0);
    }

    @Override // okio.BufferedSource
    public long indexOf(@NotNull ByteString r18, long r19) throws IOException {
        long r0 = r19;
        Intrinsics.checkNotNullParameter(r18, "bytes");
        if (r18.size() <= 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L53;
        long r6 = 0;
        if (r0 < 0) goto L10;
        boolean r3 = true;
    L11:
        if (r3 == false) goto L51;
        Segment r8 = this.head;
        if (r8 != null) goto L16;
    L14:
        return -1;
    L16:
        if ((size() - r0) >= r0) goto L33;
        long r7 = size();
    L19:
        if (r7 <= r0) goto L21;
        r8 = r8.prev;
        Intrinsics.e(r8);
        r7 = r7 - ((long) (r8.limit - r8.pos));
        goto L19
    L21:
        byte[] r11 = r18.internalArray$okio();
        byte r4 = r11[0];
        int r5 = r18.size();
        long r15 = (size() - ((long) r5)) + 1;
    L23:
        if (r7 >= r15) goto L14;
        byte[] r9 = r8.data;
        long r110 = r7;
        int r10 = (int) Math.min(r8.limit, (((long) r8.pos) + r15) - r7);
        int r12 = (int) ((((long) r8.pos) + r0) - r110);
    L25:
        if (r12 >= r10) goto L32;
        if (r9[r12] != r4) goto L31;
        if (_BufferKt.rangeEquals(r8, r12 + 1, r11, 1, r5) == false) goto L31;
        return ((long) (r12 - r8.pos)) + r110;
    L31:
        r12 = r12 + 1;
        goto L25
    L32:
        r7 = r110 + ((long) (r8.limit - r8.pos));
        r8 = r8.next;
        Intrinsics.e(r8);
        r0 = r7;
    L33:
        long r13 = ((long) (r8.limit - r8.pos)) + r6;
        if (r13 > r0) goto L36;
        r8 = r8.next;
        Intrinsics.e(r8);
        r6 = r13;
        goto L33
    L36:
        byte[] r14 = r18.internalArray$okio();
        byte r16 = r14[0];
        int r17 = r18.size();
        long r20 = (size() - ((long) r17)) + 1;
    L38:
        if (r6 >= r20) goto L14;
        byte[] r111 = r8.data;
        long r112 = r20;
        int r113 = (int) Math.min(r8.limit, (((long) r8.pos) + r20) - r6);
        int r1 = (int) ((((long) r8.pos) + r0) - r6);
    L40:
        if (r1 >= r113) goto L48;
        if (r111[r1] != r16) goto L47;
        if (_BufferKt.rangeEquals(r8, r1 + 1, r14, 1, r17) == false) goto L47;
        return ((long) (r1 - r8.pos)) + r6;
    L47:
        r1 = r1 + 1;
        goto L40
    L48:
        r6 = r6 + ((long) (r8.limit - r8.pos));
        r8 = r8.next;
        Intrinsics.e(r8);
        r0 = r6;
        r20 = r112;
        goto L38
    L51:
        throw new IllegalArgumentException(("fromIndex < 0: " + r0).toString());
    L10:
        r3 = false;
        goto L11
    L53:
        throw new IllegalArgumentException("bytes is empty".toString());
    L5:
        r2 = false;
        goto L6
    }

    @Override // okio.BufferedSource
    public long indexOfElement(@NotNull ByteString r3) {
        Intrinsics.checkNotNullParameter(r3, "targetBytes");
        return indexOfElement(r3, 0);
    }

    @Override // okio.BufferedSource
    public long indexOfElement(@NotNull ByteString r12, long r13) {
        Intrinsics.checkNotNullParameter(r12, "targetBytes");
        long r0 = 0;
        if (r13 < 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L74;
        Segment r5 = this.head;
        if (r5 != null) goto L11;
        return -1;
    L11:
        if ((size() - r13) >= r13) goto L42;
        r0 = size();
    L14:
        if (r0 <= r13) goto L17;
        r5 = r5.prev;
        Intrinsics.e(r5);
        r0 = r0 - ((long) (r5.limit - r5.pos));
        goto L14
    L17:
        if (r12.size() != 2) goto L29;
        byte r2 = r12.getByte(0);
        byte r14 = r12.getByte(1);
    L20:
        if (r0 >= size()) goto L94;
        byte[] r3 = r5.data;
        int r15 = (int) ((((long) r5.pos) + r13) - r0);
        int r16 = r5.limit;
    L22:
        if (r15 >= r16) goto L28;
        byte r7 = r3[r15];
        if (r7 == r2) goto L72;
        if (r7 == r14) goto L72;
        r15 = r15 + 1;
    L72:
        return ((long) (r15 - r5.pos)) + r0;
    L28:
        r0 = r0 + ((long) (r5.limit - r5.pos));
        r5 = r5.next;
        Intrinsics.e(r5);
        r13 = r0;
        goto L20
    L94:
        return -1;
    L29:
        byte[] r17 = r12.internalArray$okio();
    L31:
        if (r0 >= size()) goto L95;
        byte[] r6 = r5.data;
        r15 = (int) ((((long) r5.pos) + r13) - r0);
        int r18 = r5.limit;
    L33:
        if (r15 >= r18) goto L41;
        byte r8 = r6[r15];
        int r9 = r17.length;
        int r10 = 0;
    L35:
        if (r10 >= r9) goto L40;
        if (r8 == r17[r10]) goto L72;
        r10 = r10 + 1;
        goto L35
    L40:
        r15 = r15 + 1;
        goto L33
    L41:
        r0 = r0 + ((long) (r5.limit - r5.pos));
        r5 = r5.next;
        Intrinsics.e(r5);
        r13 = r0;
        goto L31
    L95:
        return -1;
    L42:
        long r11 = ((long) (r5.limit - r5.pos)) + r0;
        if (r11 > r13) goto L46;
        r5 = r5.next;
        Intrinsics.e(r5);
        r0 = r11;
        goto L42
    L46:
        if (r12.size() != 2) goto L59;
        byte r19 = r12.getByte(0);
        byte r110 = r12.getByte(1);
    L49:
        if (r0 >= size()) goto L96;
        byte[] r20 = r5.data;
        r15 = (int) ((((long) r5.pos) + r13) - r0);
        int r111 = r5.limit;
    L51:
        if (r15 >= r111) goto L58;
        byte r21 = r20[r15];
        if (r21 == r19) goto L72;
        if (r21 == r110) goto L72;
        r15 = r15 + 1;
        goto L51
    L58:
        r0 = r0 + ((long) (r5.limit - r5.pos));
        r5 = r5.next;
        Intrinsics.e(r5);
        r13 = r0;
        goto L49
    L96:
        return -1;
    L59:
        byte[] r112 = r12.internalArray$okio();
    L61:
        if (r0 >= size()) goto L97;
        byte[] r22 = r5.data;
        r15 = (int) ((((long) r5.pos) + r13) - r0);
        int r113 = r5.limit;
    L63:
        if (r15 >= r113) goto L71;
        byte r23 = r22[r15];
        int r24 = r112.length;
        int r25 = 0;
    L65:
        if (r25 >= r24) goto L70;
        if (r23 == r112[r25]) goto L72;
        r25 = r25 + 1;
        goto L65
    L70:
        r15 = r15 + 1;
        goto L63
    L71:
        r0 = r0 + ((long) (r5.limit - r5.pos));
        r5 = r5.next;
        Intrinsics.e(r5);
        r13 = r0;
        goto L61
    L97:
        return -1;
    L74:
        throw new IllegalArgumentException(("fromIndex < 0: " + r13).toString());
    L5:
        r4 = false;
        goto L6
    }

    @Override // okio.BufferedSource
    @NotNull
    public InputStream inputStream() {
        return new AnonymousClass1(this);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @NotNull
    public final ByteString md5() {
        return digest("MD5");
    }

    @Override // okio.BufferedSink
    @NotNull
    public OutputStream outputStream() {
        return new C40761(this);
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
    public boolean rangeEquals(long r7, @NotNull ByteString r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r9, "bytes");
        if (r7 < 0) goto L21;
        if (r10 < 0) goto L22;
        if (r11 >= 0) goto L7;
        return false;
    L7:
        if ((size() - r7) >= r11) goto L9;
        return false;
    L9:
        if ((r9.size() - r10) < r11) goto L25;
        int r1 = 0;
    L12:
        if (r1 >= r11) goto L17;
        if (getByte(((long) r1) + r7) != r9.getByte(r10 + r1)) goto L26;
        r1 = r1 + 1;
        goto L12
    L26:
        return false;
    L17:
        return true;
    L25:
        return false;
    L22:
        return false;
    L21:
        return false;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@NotNull ByteBuffer r7) throws IOException {
        Intrinsics.checkNotNullParameter(r7, "sink");
        Segment r0 = this.head;
        if (r0 != null) goto L6;
        return -1;
    L6:
        int r1 = Math.min(r7.remaining(), r0.limit - r0.pos);
        r7.put(r0.data, r0.pos, r1);
        int r8 = r0.pos + r1;
        r0.pos = r8;
        this.size -= (long) r1;
        if (r8 != r0.limit) goto L9;
        this.head = r0.pop();
        SegmentPool.recycle(r0);
    L9:
        return r1;
    }

    @Override // okio.BufferedSource
    public int read(@NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r3, "sink");
        return read(r3, 0, r3.length);
    }

    @Override // okio.BufferedSource
    public int read(@NotNull byte[] r8, int r9, int r10) {
        Intrinsics.checkNotNullParameter(r8, "sink");
        _UtilKt.checkOffsetAndCount(r8.length, r9, r10);
        Segment r0 = this.head;
        if (r0 != null) goto L5;
        return -1;
    L5:
        int r11 = Math.min(r10, r0.limit - r0.pos);
        byte[] r1 = r0.data;
        int r2 = r0.pos;
        kotlin.collections.j.g(r1, r8, r9, r2, r2 + r11);
        r0.pos += r11;
        setSize$okio(size() - ((long) r11));
        if (r0.pos != r0.limit) goto L9;
        this.head = r0.pop();
        SegmentPool.recycle(r0);
    L9:
        return r11;
    }

    @Override // okio.Source
    public long read(@NotNull Buffer r6, long r7) {
        Intrinsics.checkNotNullParameter(r6, "sink");
        if (r7 < 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L16;
        if (size() != 0) goto L11;
        return -1;
    L11:
        if (r7 <= size()) goto L13;
        r7 = size();
    L13:
        r6.write(this, r7);
        return r7;
    L16:
        throw new IllegalArgumentException(("byteCount < 0: " + r7).toString());
    L5:
        r2 = false;
        goto L6
    }

    @Override // okio.BufferedSource
    public long readAll(@NotNull Sink r6) throws IOException {
        Intrinsics.checkNotNullParameter(r6, "sink");
        long r0 = size();
        if (r0 <= 0) goto L5;
        r6.write(this, r0);
    L5:
        return r0;
    }

    @JvmOverloads
    @NotNull
    public final UnsafeCursor readAndWriteUnsafe() {
        return readAndWriteUnsafe$default(this, null, 1, null);
    }

    @JvmOverloads
    @NotNull
    public final UnsafeCursor readAndWriteUnsafe(@NotNull UnsafeCursor r2) {
        Intrinsics.checkNotNullParameter(r2, "unsafeCursor");
        return _BufferKt.commonReadAndWriteUnsafe(this, r2);
    }

    @Override // okio.BufferedSource
    public byte readByte() throws EOFException {
        if (size() == 0) goto L10;
        Segment r0 = this.head;
        Intrinsics.e(r0);
        int r1 = r0.pos;
        int r2 = r0.limit;
        int r4 = r1 + 1;
        byte r3 = r0.data[r1];
        setSize$okio(size() - 1);
        if (r4 != r2) goto L7;
        this.head = r0.pop();
        SegmentPool.recycle(r0);
    L8:
        return r3;
    L7:
        r0.pos = r4;
        goto L8
    L10:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    @NotNull
    public byte[] readByteArray() {
        return readByteArray(size());
    }

    @Override // okio.BufferedSource
    @NotNull
    public byte[] readByteArray(long r4) throws EOFException {
        if (r4 >= 0) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r0 == false) goto L16;
        if (size() < r4) goto L14;
        byte[] r5 = new byte[(int) r4];
        readFully(r5);
        return r5;
    L14:
        throw new EOFException();
    L16:
        throw new IllegalArgumentException(("byteCount: " + r4).toString());
    L5:
        if (r4 > 2147483647L) goto L7;
        r0 = true;
        goto L8
    }

    @Override // okio.BufferedSource
    @NotNull
    public ByteString readByteString() {
        return readByteString(size());
    }

    @Override // okio.BufferedSource
    @NotNull
    public ByteString readByteString(long r4) throws EOFException {
        if (r4 >= 0) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r0 == false) goto L19;
        if (size() < r4) goto L17;
        if (r4 < 4096) goto L15;
        ByteString r1 = snapshot((int) r4);
        skip(r4);
        return r1;
    L15:
        return new ByteString(readByteArray(r4));
    L17:
        throw new EOFException();
    L19:
        throw new IllegalArgumentException(("byteCount: " + r4).toString());
    L5:
        if (r4 > 2147483647L) goto L7;
        r0 = true;
        goto L8
    }

    @Override // okio.BufferedSource
    public long readDecimalLong() throws EOFException {
        if (size() == 0) goto L56;
        long r1 = -7;
        int r5 = 0;
        long r8 = 0;
        boolean r6 = false;
        boolean r7 = false;
    L5:
        Segment r10 = this.head;
        Intrinsics.e(r10);
        byte[] r11 = r10.data;
        int r12 = r10.pos;
        int r13 = r10.limit;
    L6:
        if (r12 >= r13) goto L29;
        byte r15 = r11[r12];
        byte r14 = (byte) 48;
        if (r15 < r14) goto L24;
        if (r15 > ((byte) 57)) goto L24;
        int r16 = r14 - r15;
        if (r8 < _BufferKt.OVERFLOW_ZONE) goto L18;
        if (r8 == _BufferKt.OVERFLOW_ZONE) goto L15;
    L17:
        r8 = (r8 * 10) + ((long) r16);
    L27:
        r12 = r12 + 1;
        r5 = r5 + 1;
        goto L6
    L15:
        if (r16 >= r1) goto L17;
    L18:
        Buffer r2 = new Buffer().writeDecimalLong(r8).writeByte(r15);
        if (r6 == true) goto L22;
        r2.readByte();
    L22:
        throw new NumberFormatException("Number too large: " + r2.readUtf8());
    L24:
        if (r15 != ((byte) 45)) goto L28;
        if (r5 != 0) goto L28;
        r1 = r1 - 1;
        r6 = true;
    L28:
        r7 = true;
    L29:
        if (r12 != r13) goto L31;
        this.head = r10.pop();
        SegmentPool.recycle(r10);
    L32:
        if (r7 == true) goto L37;
        if (this.head != null) goto L5;
    L37:
        setSize$okio(size() - ((long) r5));
        if (r6 == false) goto L40;
        int r17 = 2;
    L41:
        if (r5 < r17) goto L43;
        if (r6 == false) goto L54;
        return r8;
    L54:
        return -r8;
    L43:
        if (size() == 0) goto L50;
        if (r6 == false) goto L46;
        String r3 = "Expected a digit";
    L48:
        throw new NumberFormatException(r3 + " but was 0x" + _UtilKt.toHexString(getByte(0)));
    L46:
        r3 = "Expected a digit or '-'";
        goto L48
    L50:
        throw new EOFException();
    L40:
        r17 = 1;
        goto L41
    L31:
        r10.pos = r12;
        goto L32
    L56:
        throw new EOFException();
    }

    @NotNull
    public final Buffer readFrom(@NotNull InputStream r4) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "input");
        readFrom(r4, Long.MAX_VALUE, true);
        return this;
    }

    @NotNull
    public final Buffer readFrom(@NotNull InputStream r5, long r6) throws IOException {
        Intrinsics.checkNotNullParameter(r5, "input");
        if (r6 < 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L10;
        readFrom(r5, r6, false);
        return this;
    L10:
        throw new IllegalArgumentException(("byteCount < 0: " + r6).toString());
    L5:
        r1 = false;
        goto L6
    }

    @Override // okio.BufferedSource
    public void readFully(@NotNull Buffer r4, long r5) throws EOFException {
        Intrinsics.checkNotNullParameter(r4, "sink");
        if (size() < r5) goto L6;
        r4.write(this, r5);
        return;
    L6:
        r4.write(this, size());
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public void readFully(@NotNull byte[] r4) throws EOFException {
        Intrinsics.checkNotNullParameter(r4, "sink");
        int r0 = 0;
    L4:
        if (r0 >= r4.length) goto L10;
        int r1 = read(r4, r0, r4.length - r0);
        if (r1 == (-1)) goto L9;
        r0 = r0 + r1;
        goto L4
    L9:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public long readHexadecimalUnsignedLong() throws EOFException {
        if (size() == 0) goto L40;
        int r0 = 0;
        long r4 = 0;
        boolean r1 = false;
    L5:
        Segment r6 = this.head;
        Intrinsics.e(r6);
        byte[] r7 = r6.data;
        int r8 = r6.pos;
        int r9 = r6.limit;
    L6:
        if (r8 >= r9) goto L31;
        byte r10 = r7[r8];
        byte r11 = (byte) 48;
        if (r10 >= r11) goto L10;
    L12:
        byte r12 = (byte) 97;
        if (r10 >= r12) goto L15;
    L17:
        r12 = (byte) 65;
        if (r10 < r12) goto L27;
        if (r10 > ((byte) 70)) goto L27;
    L16:
        int r13 = (r10 - r12) + 10;
    L23:
        if (((-1152921504606846976L) & r4) != 0) goto L26;
        r4 = (r4 << 4) | ((long) r13);
        r8 = r8 + 1;
        r0 = r0 + 1;
        goto L6
    L26:
        throw new NumberFormatException("Number too large: " + new Buffer().writeHexadecimalUnsignedLong(r4).writeByte(r10).readUtf8());
    L27:
        if (r0 == 0) goto L30;
        r1 = true;
        goto L31
    L30:
        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + _UtilKt.toHexString(r10));
    L15:
        if (r10 > ((byte) LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)) goto L17;
    L10:
        if (r10 > ((byte) 57)) goto L12;
        r13 = r10 - r11;
    L31:
        if (r8 != r9) goto L33;
        this.head = r6.pop();
        SegmentPool.recycle(r6);
    L34:
        if (r1 == true) goto L37;
        if (this.head != null) goto L5;
    L37:
        setSize$okio(size() - ((long) r0));
        return r4;
    L33:
        r6.pos = r8;
        goto L34
    L40:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public int readInt() throws EOFException {
        if (size() < 4) goto L14;
        Segment r0 = this.head;
        Intrinsics.e(r0);
        int r1 = r0.pos;
        int r4 = r0.limit;
        if ((r4 - r1) < 4) goto L15;
        byte[] r5 = r0.data;
        int r6 = r1 + 1;
        int r7 = r6 + 1;
        int r2 = ((r5[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r5[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        int r8 = r7 + 1;
        int r3 = r2 | ((r5[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        int r9 = r8 + 1;
        int r10 = r3 | (r5[r8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        setSize$okio(size() - 4);
        if (r9 != r4) goto L10;
        this.head = r0.pop();
        SegmentPool.recycle(r0);
    L12:
        return r10;
    L10:
        r0.pos = r9;
        goto L12
    L15:
        return ((((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L14:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public int readIntLe() throws EOFException {
        return _UtilKt.reverseBytes(readInt());
    }

    @Override // okio.BufferedSource
    public long readLong() throws EOFException {
        if (size() < 8) goto L14;
        Segment r0 = this.head;
        Intrinsics.e(r0);
        int r1 = r0.pos;
        int r4 = r0.limit;
        if ((r4 - r1) < 8) goto L15;
        byte[] r5 = r0.data;
        int r6 = r1 + 1;
        long r8 = (((long) r5[r1]) & 255) << 56;
        int r2 = r6 + 1;
        long r9 = r8 | ((((long) r5[r6]) & 255) << 48);
        int r7 = r2 + 1;
        long r10 = r9 | ((((long) r5[r2]) & 255) << 40);
        int r3 = r7 + 1;
        long r11 = ((((long) r5[r7]) & 255) << 32) | r10;
        int r12 = r3 + 1;
        long r13 = r11 | ((((long) r5[r3]) & 255) << 24);
        int r14 = r12 + 1;
        long r15 = r13 | ((((long) r5[r12]) & 255) << 16);
        int r16 = r14 + 1;
        long r17 = r15 | ((((long) r5[r14]) & 255) << 8);
        int r18 = r16 + 1;
        long r19 = r17 | (((long) r5[r16]) & 255);
        setSize$okio(size() - 8);
        if (r18 != r4) goto L10;
        this.head = r0.pop();
        SegmentPool.recycle(r0);
    L12:
        return r19;
    L10:
        r0.pos = r18;
        goto L12
    L15:
        return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
    L14:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public long readLongLe() throws EOFException {
        return _UtilKt.reverseBytes(readLong());
    }

    @Override // okio.BufferedSource
    public short readShort() throws EOFException {
        if (size() < 2) goto L14;
        Segment r0 = this.head;
        Intrinsics.e(r0);
        int r1 = r0.pos;
        int r4 = r0.limit;
        if ((r4 - r1) < 2) goto L15;
        byte[] r5 = r0.data;
        int r6 = r1 + 1;
        int r7 = r6 + 1;
        int r2 = ((r5[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r5[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        setSize$okio(size() - 2);
        if (r7 != r4) goto L10;
        this.head = r0.pop();
        SegmentPool.recycle(r0);
    L12:
        return (short) r2;
    L10:
        r0.pos = r7;
        goto L12
    L15:
        return (short) (((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    L14:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public short readShortLe() throws EOFException {
        return _UtilKt.reverseBytes(readShort());
    }

    @Override // okio.BufferedSource
    @NotNull
    public String readString(long r8, @NotNull Charset r10) throws EOFException {
        Intrinsics.checkNotNullParameter(r10, "charset");
        if (r8 >= 0) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r0 == false) goto L25;
        if (this.size < r8) goto L23;
        if (r8 != 0) goto L14;
        return "";
    L14:
        Segment r1 = this.head;
        Intrinsics.e(r1);
        int r2 = r1.pos;
        if ((((long) r2) + r8) > r1.limit) goto L17;
        int r4 = (int) r8;
        String r3 = new String(r1.data, r2, r4, r10);
        int r11 = r1.pos + r4;
        r1.pos = r11;
        this.size -= r8;
        if (r11 != r1.limit) goto L21;
        this.head = r1.pop();
        SegmentPool.recycle(r1);
    L21:
        return r3;
    L17:
        return new String(readByteArray(r8), r10);
    L23:
        throw new EOFException();
    L25:
        throw new IllegalArgumentException(("byteCount: " + r8).toString());
    L5:
        if (r8 > 2147483647L) goto L7;
        r0 = true;
        goto L8
    }

    @Override // okio.BufferedSource
    @NotNull
    public String readString(@NotNull Charset r3) {
        Intrinsics.checkNotNullParameter(r3, "charset");
        return readString(this.size, r3);
    }

    @JvmOverloads
    @NotNull
    public final UnsafeCursor readUnsafe() {
        return readUnsafe$default(this, null, 1, null);
    }

    @JvmOverloads
    @NotNull
    public final UnsafeCursor readUnsafe(@NotNull UnsafeCursor r2) {
        Intrinsics.checkNotNullParameter(r2, "unsafeCursor");
        return _BufferKt.commonReadUnsafe(this, r2);
    }

    @Override // okio.BufferedSource
    @NotNull
    public String readUtf8() {
        return readString(this.size, kotlin.text.b.b);
    }

    @Override // okio.BufferedSource
    @NotNull
    public String readUtf8(long r2) throws EOFException {
        return readString(r2, kotlin.text.b.b);
    }

    @Override // okio.BufferedSource
    public int readUtf8CodePoint() throws EOFException {
        if (size() == 0) goto L42;
        byte r0 = getByte(0);
        boolean r2 = false;
        if ((r0 & 128) != 0) goto L8;
        int r1 = r0 & 127;
        int r6 = 1;
        int r7 = 0;
    L16:
        long r10 = r6;
        if (size() < r10) goto L38;
        int r3 = 1;
    L19:
        if (r3 >= r6) goto L24;
        long r8 = r3;
        byte r12 = getByte(r8);
        if ((r12 & 192) != 128) goto L23;
        r1 = (r1 << 6) | (r12 & Utf8.REPLACEMENT_BYTE);
        r3 = r3 + 1;
        goto L19
    L23:
        skip(r8);
        return Utf8.REPLACEMENT_CODE_POINT;
    L24:
        skip(r10);
        if (r1 <= 1114111) goto L28;
        return Utf8.REPLACEMENT_CODE_POINT;
    L28:
        if (55296 <= r1) goto L30;
    L32:
        if (r2 == true) goto L48;
        if (r1 >= r7) goto L46;
        return Utf8.REPLACEMENT_CODE_POINT;
    L46:
        return r1;
    L48:
        return Utf8.REPLACEMENT_CODE_POINT;
    L30:
        if (r1 >= 57344) goto L32;
        r2 = true;
        goto L32
    L38:
        throw new EOFException("size < " + r6 + ": " + size() + " (to read code point prefixed 0x" + _UtilKt.toHexString(r0) + ')');
    L8:
        if ((r0 & 224) != 192) goto L11;
        r1 = r0 & 31;
        r6 = 2;
        r7 = TJ.FLAG_FORCESSE3;
        goto L16
    L11:
        if ((r0 & 240) != 224) goto L14;
        r1 = r0 & 15;
        r6 = 3;
        r7 = 2048;
        goto L16
    L14:
        if ((r0 & 248) != 240) goto L39;
        r1 = r0 & 7;
        r6 = 4;
        r7 = 65536;
        goto L16
    L39:
        skip(1);
        return Utf8.REPLACEMENT_CODE_POINT;
    L42:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    @Nullable
    public String readUtf8Line() throws EOFException {
        long r0 = indexOf((byte) 10);
        if (r0 == (-1)) goto L6;
        return _BufferKt.readUtf8Line(this, r0);
    L6:
        if (size() != 0) goto L11;
        return null;
    L11:
        return readUtf8(size());
    }

    @Override // okio.BufferedSource
    @NotNull
    public String readUtf8LineStrict() throws EOFException {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    @NotNull
    public String readUtf8LineStrict(long r12) throws EOFException {
        if (r12 < 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L25;
        long r2 = Long.MAX_VALUE;
        if (r12 == Long.MAX_VALUE) goto L11;
        r2 = r12 + 1;
    L11:
        byte r10 = (byte) 10;
        long r4 = indexOf(r10, 0, r2);
        if (r4 == (-1)) goto L15;
        return _BufferKt.readUtf8Line(this, r4);
    L15:
        if (r2 < size()) goto L17;
    L22:
        Buffer r6 = new Buffer();
        copyTo(r6, 0, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), r12) + " content=" + r6.readByteString().hex() + 8230);
    L17:
        if (getByte(r2 - 1) != ((byte) 13)) goto L22;
        if (getByte(r2) != r10) goto L22;
        return _BufferKt.readUtf8Line(this, r2);
    L25:
        throw new IllegalArgumentException(("limit < 0: " + r12).toString());
    L5:
        r0 = false;
        goto L6
    }

    @Override // okio.BufferedSource
    public boolean request(long r4) {
        if (this.size < r4) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // okio.BufferedSource
    public void require(long r4) throws EOFException {
        if (this.size < r4) goto L6;
        return;
    L6:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public int select(@NotNull Options r4) {
        Intrinsics.checkNotNullParameter(r4, "options");
        int r0 = _BufferKt.selectPrefix$default(this, r4, false, 2, null);
        if (r0 != (-1)) goto L5;
        return -1;
    L5:
        skip(r4.getByteStrings$okio()[r0].size());
        return r0;
    }

    public final void setSize$okio(long r1) {
        this.size = r1;
    }

    @NotNull
    public final ByteString sha1() {
        return digest("SHA-1");
    }

    @NotNull
    public final ByteString sha256() {
        return digest("SHA-256");
    }

    @NotNull
    public final ByteString sha512() {
        return digest("SHA-512");
    }

    @JvmName
    public final long size() {
        return this.size;
    }

    @Override // okio.BufferedSource
    public void skip(long r8) throws EOFException {
    L3:
        if (r8 <= 0) goto L11;
        Segment r0 = this.head;
        if (r0 == null) goto L10;
        int r2 = (int) Math.min(r8, r0.limit - r0.pos);
        long r5 = r2;
        setSize$okio(size() - r5);
        r8 = r8 - r5;
        int r1 = r0.pos + r2;
        r0.pos = r1;
        if (r1 != r0.limit) goto L3;
        this.head = r0.pop();
        SegmentPool.recycle(r0);
        goto L3
    L10:
        throw new EOFException();
    }

    @NotNull
    public final ByteString snapshot() {
        if (size() > 2147483647L) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        return snapshot((int) size());
    L10:
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public final ByteString snapshot(int r9) {
        if (r9 == 0) goto L19;
        _UtilKt.checkOffsetAndCount(size(), 0, r9);
        Segment r0 = this.head;
        int r1 = 0;
        int r2 = 0;
        int r3 = 0;
    L5:
        if (r2 >= r9) goto L11;
        Intrinsics.e(r0);
        int r4 = r0.limit;
        int r5 = r0.pos;
        if (r4 == r5) goto L10;
        r2 = r2 + (r4 - r5);
        r3 = r3 + 1;
        r0 = r0.next;
        goto L5
    L10:
        throw new AssertionError("s.limit == s.pos");
    L11:
        byte[][] r6 = new byte[r3][];
        int[] r7 = new int[r3 * 2];
        Segment r8 = this.head;
        int r10 = 0;
    L12:
        if (r1 >= r9) goto L15;
        Intrinsics.e(r8);
        r6[r10] = r8.data;
        r1 = r1 + (r8.limit - r8.pos);
        r7[r10] = Math.min(r1, r9);
        r7[r10 + r3] = r8.pos;
        r8.shared = true;
        r10 = r10 + 1;
        r8 = r8.next;
        goto L12
    L15:
        return new SegmentedByteString(r6, r7);
    L19:
        return ByteString.EMPTY;
    }

    @Override // okio.Source
    @NotNull
    public Timeout timeout() {
        return Timeout.NONE;
    }

    @NotNull
    public String toString() {
        return snapshot().toString();
    }

    @NotNull
    public final Segment writableSegment$okio(int r4) {
        boolean r1 = true;
        if (r4 < 1) goto L6;
        if (r4 > 8192) goto L6;
    L7:
        if (r1 == false) goto L20;
        Segment r2 = this.head;
        if (r2 != null) goto L11;
        Segment r5 = SegmentPool.take();
        this.head = r5;
        r5.prev = r5;
        r5.next = r5;
        return r5;
    L11:
        Intrinsics.e(r2);
        Segment r3 = r2.prev;
        Intrinsics.e(r3);
        if ((r3.limit + r4) > 8192) goto L18;
        if (r3.owner == false) goto L18;
        return r3;
    L18:
        return r3.push(SegmentPool.take());
    L20:
        throw new IllegalArgumentException("unexpected capacity".toString());
    L6:
        r1 = false;
        goto L7
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(@NotNull ByteBuffer r7) throws IOException {
        Intrinsics.checkNotNullParameter(r7, "source");
        int r0 = r7.remaining();
        int r1 = r0;
    L3:
        if (r1 <= 0) goto L5;
        Segment r2 = writableSegment$okio(1);
        int r3 = Math.min(r1, 8192 - r2.limit);
        r7.get(r2.data, r2.limit, r3);
        r1 = r1 - r3;
        r2.limit += r3;
        goto L3
    L5:
        this.size += (long) r0;
        return r0;
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer write(@NotNull ByteString r3) {
        Intrinsics.checkNotNullParameter(r3, "byteString");
        r3.write$okio(this, 0, r3.size());
        return this;
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer write(@NotNull ByteString r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "byteString");
        r2.write$okio(this, r3, r4);
        return this;
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer write(@NotNull Source r6, long r7) throws IOException {
        Intrinsics.checkNotNullParameter(r6, "source");
    L4:
        if (r7 <= 0) goto L10;
        long r0 = r6.read(this, r7);
        if (r0 == (-1)) goto L9;
        r7 = r7 - r0;
        goto L4
    L9:
        throw new EOFException();
    L10:
        return this;
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer write(@NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r3, "source");
        return write(r3, 0, r3.length);
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer write(@NotNull byte[] r10, int r11, int r12) {
        Intrinsics.checkNotNullParameter(r10, "source");
        long r7 = r12;
        _UtilKt.checkOffsetAndCount(r10.length, r11, r7);
        int r13 = r12 + r11;
    L3:
        if (r11 >= r13) goto L5;
        Segment r0 = writableSegment$okio(1);
        int r1 = Math.min(r13 - r11, 8192 - r0.limit);
        int r4 = r11 + r1;
        kotlin.collections.j.g(r10, r0.data, r0.limit, r11, r4);
        r0.limit += r1;
        r11 = r4;
        goto L3
    L5:
        setSize$okio(size() + r7);
        return this;
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink write(ByteString r1) {
        return write(r1);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink write(ByteString r1, int r2, int r3) {
        return write(r1, r2, r3);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink write(Source r1, long r2) {
        return write(r1, r2);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink write(byte[] r1) {
        return write(r1);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink write(byte[] r1, int r2, int r3) {
        return write(r1, r2, r3);
    }

    @Override // okio.Sink
    public void write(@NotNull Buffer r9, long r10) {
        Intrinsics.checkNotNullParameter(r9, "source");
        if (r9 == this) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L34;
        _UtilKt.checkOffsetAndCount(r9.size(), 0, r10);
    L9:
        if (r10 <= 0) goto L39;
        Segment r2 = r9.head;
        Intrinsics.e(r2);
        int r3 = r2.limit;
        Segment r4 = r9.head;
        Intrinsics.e(r4);
        if (r10 >= (r3 - r4.pos)) goto L27;
        Segment r5 = this.head;
        if (r5 == null) goto L15;
        Intrinsics.e(r5);
        Segment r6 = r5.prev;
    L16:
        if (r6 != null) goto L18;
    L26:
        Segment r7 = r9.head;
        Intrinsics.e(r7);
        r9.head = r7.split((int) r10);
        goto L27
    L18:
        if (r6.owner == false) goto L26;
        long r8 = ((long) r6.limit) + r10;
        if (r6.shared == false) goto L22;
        int r11 = 0;
    L24:
        if ((r8 - ((long) r11)) > 8192) goto L26;
        Segment r0 = r9.head;
        Intrinsics.e(r0);
        r0.writeTo(r6, (int) r10);
        r9.setSize$okio(r9.size() - r10);
        setSize$okio(size() + r10);
        return;
    L22:
        r11 = r6.pos;
        goto L24
    L15:
        r6 = null;
    L27:
        Segment r12 = r9.head;
        Intrinsics.e(r12);
        long r13 = r12.limit - r12.pos;
        r9.head = r12.pop();
        Segment r14 = this.head;
        if (r14 != null) goto L30;
        this.head = r12;
        r12.prev = r12;
        r12.next = r12;
    L31:
        r9.setSize$okio(r9.size() - r13);
        setSize$okio(size() + r13);
        r10 = r10 - r13;
        goto L9
    L30:
        Intrinsics.e(r14);
        Segment r15 = r14.prev;
        Intrinsics.e(r15);
        r15.push(r12).compact();
        goto L31
    L39:
        return;
    L34:
        throw new IllegalArgumentException("source == this".toString());
    L5:
        r1 = false;
        goto L6
    }

    @Override // okio.BufferedSink
    public long writeAll(@NotNull Source r8) throws IOException {
        Intrinsics.checkNotNullParameter(r8, "source");
        long r0 = 0;
    L3:
        long r2 = r8.read(this, 8192);
        if (r2 == (-1)) goto L6;
        r0 = r0 + r2;
        goto L3
    L6:
        return r0;
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeByte(int r5) {
        Segment r0 = writableSegment$okio(1);
        byte[] r1 = r0.data;
        int r2 = r0.limit;
        r0.limit = r2 + 1;
        r1[r2] = (byte) r5;
        setSize$okio(size() + 1);
        return this;
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeByte(int r1) {
        return writeByte(r1);
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeDecimalLong(long r13) {
        if (r13 == 0) goto L77;
        boolean r3 = false;
        int r4 = 1;
        if (r13 >= 0) goto L12;
        r13 = -r13;
        if (r13 < 0) goto L78;
        r3 = true;
        goto L12
    L78:
        return writeUtf8("-9223372036854775808");
    L12:
        if (r13 >= 100000000) goto L36;
        if (r13 >= 10000) goto L26;
        if (r13 >= 100) goto L22;
        if (r13 < 10) goto L66;
        r4 = 2;
    L66:
        if (r3 == false) goto L68;
        r4 = r4 + 1;
    L68:
        Segment r5 = writableSegment$okio(r4);
        byte[] r6 = r5.data;
        int r7 = r5.limit + r4;
    L70:
        if (r13 == 0) goto L72;
        long r8 = 10;
        r7 = r7 - 1;
        r6[r7] = _BufferKt.getHEX_DIGIT_BYTES()[(int) (r13 % r8)];
        r13 = r13 / r8;
        goto L70
    L72:
        if (r3 == false) goto L74;
        r6[r7 - 1] = (byte) 45;
    L74:
        r5.limit += r4;
        setSize$okio(size() + ((long) r4));
        return this;
    L22:
        if (r13 >= 1000) goto L24;
        r4 = 3;
        goto L66
    L24:
        r4 = 4;
        goto L66
    L26:
        if (r13 >= 1000000) goto L32;
        if (r13 >= 100000) goto L30;
        r4 = 5;
        goto L66
    L30:
        r4 = 6;
        goto L66
    L32:
        if (r13 >= 10000000) goto L34;
        r4 = 7;
        goto L66
    L34:
        r4 = 8;
        goto L66
    L36:
        if (r13 >= 1000000000000L) goto L48;
        if (r13 >= 10000000000L) goto L44;
        if (r13 >= 1000000000) goto L42;
        r4 = 9;
        goto L66
    L42:
        r4 = 10;
        goto L66
    L44:
        if (r13 >= 100000000000L) goto L46;
        r4 = 11;
        goto L66
    L46:
        r4 = 12;
        goto L66
    L48:
        if (r13 >= 1000000000000000L) goto L57;
        if (r13 >= 10000000000000L) goto L53;
        r4 = 13;
        goto L66
    L53:
        if (r13 >= 100000000000000L) goto L55;
        r4 = 14;
        goto L66
    L55:
        r4 = 15;
        goto L66
    L57:
        if (r13 >= 100000000000000000L) goto L63;
        if (r13 >= 10000000000000000L) goto L61;
        r4 = 16;
        goto L66
    L61:
        r4 = 17;
        goto L66
    L63:
        if (r13 >= 1000000000000000000L) goto L65;
        r4 = 18;
        goto L66
    L65:
        r4 = 19;
        goto L66
    L77:
        return writeByte(48);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeDecimalLong(long r1) {
        return writeDecimalLong(r1);
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeHexadecimalUnsignedLong(long r13) {
        if (r13 == 0) goto L11;
        long r1 = (r13 >>> 1) | r13;
        long r2 = r1 | (r1 >>> 2);
        long r3 = r2 | (r2 >>> 4);
        long r4 = r3 | (r3 >>> 8);
        long r5 = r4 | (r4 >>> 16);
        long r6 = r5 | (r5 >>> 32);
        long r7 = r6 - ((r6 >>> 1) & 6148914691236517205L);
        long r8 = ((r7 >>> 2) & 3689348814741910323L) + (r7 & 3689348814741910323L);
        long r9 = ((r8 >>> 4) + r8) & 1085102592571150095L;
        long r10 = r9 + (r9 >>> 8);
        long r11 = r10 + (r10 >>> 16);
        int r12 = (int) ((((r11 & 63) + ((r11 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        Segment r14 = writableSegment$okio(r12);
        byte[] r15 = r14.data;
        int r16 = r14.limit;
        int r17 = (r16 + r12) - 1;
    L6:
        if (r17 < r16) goto L8;
        r15[r17] = _BufferKt.getHEX_DIGIT_BYTES()[(int) (15 & r13)];
        r13 = r13 >>> 4;
        r17 = r17 - 1;
        goto L6
    L8:
        r14.limit += r12;
        setSize$okio(size() + ((long) r12));
        return this;
    L11:
        return writeByte(48);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeHexadecimalUnsignedLong(long r1) {
        return writeHexadecimalUnsignedLong(r1);
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeInt(int r6) {
        Segment r0 = writableSegment$okio(4);
        byte[] r1 = r0.data;
        int r2 = r0.limit;
        int r3 = r2 + 1;
        r1[r2] = (byte) ((r6 >>> 24) & 255);
        int r4 = r3 + 1;
        r1[r3] = (byte) ((r6 >>> 16) & 255);
        int r5 = r4 + 1;
        r1[r4] = (byte) ((r6 >>> 8) & 255);
        r1[r5] = (byte) (r6 & 255);
        r0.limit = r5 + 1;
        setSize$okio(size() + 4);
        return this;
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeInt(int r1) {
        return writeInt(r1);
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeIntLe(int r1) {
        return writeInt(_UtilKt.reverseBytes(r1));
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeIntLe(int r1) {
        return writeIntLe(r1);
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeLong(long r10) {
        Segment r1 = writableSegment$okio(8);
        byte[] r2 = r1.data;
        int r3 = r1.limit;
        int r4 = r3 + 1;
        r2[r3] = (byte) ((r10 >>> 56) & 255);
        int r5 = r4 + 1;
        r2[r4] = (byte) ((r10 >>> 48) & 255);
        int r6 = r5 + 1;
        r2[r5] = (byte) ((r10 >>> 40) & 255);
        int r7 = r6 + 1;
        r2[r6] = (byte) ((r10 >>> 32) & 255);
        int r8 = r7 + 1;
        r2[r7] = (byte) ((r10 >>> 24) & 255);
        int r9 = r8 + 1;
        r2[r8] = (byte) ((r10 >>> 16) & 255);
        int r11 = r9 + 1;
        r2[r9] = (byte) ((r10 >>> 8) & 255);
        r2[r11] = (byte) (r10 & 255);
        r1.limit = r11 + 1;
        setSize$okio(size() + 8);
        return this;
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeLong(long r1) {
        return writeLong(r1);
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeLongLe(long r1) {
        return writeLong(_UtilKt.reverseBytes(r1));
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeLongLe(long r1) {
        return writeLongLe(r1);
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeShort(int r6) {
        Segment r0 = writableSegment$okio(2);
        byte[] r1 = r0.data;
        int r2 = r0.limit;
        int r3 = r2 + 1;
        r1[r2] = (byte) ((r6 >>> 8) & 255);
        r1[r3] = (byte) (r6 & 255);
        r0.limit = r3 + 1;
        setSize$okio(size() + 2);
        return this;
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeShort(int r1) {
        return writeShort(r1);
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeShortLe(int r1) {
        return writeShort(_UtilKt.reverseBytes((short) r1));
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeShortLe(int r1) {
        return writeShortLe(r1);
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeString(@NotNull String r4, int r5, int r6, @NotNull Charset r7) {
        Intrinsics.checkNotNullParameter(r4, "string");
        Intrinsics.checkNotNullParameter(r7, "charset");
        boolean r0 = true;
        if (r5 < 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L27;
        if (r6 < r5) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L25;
        if (r6 <= r4.length()) goto L15;
        r0 = false;
    L15:
        if (r0 == false) goto L23;
        if (Intrinsics.c(r7, kotlin.text.b.b) == true) goto L19;
        String r8 = r4.substring(r5, r6);
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String…ing(startIndex, endIndex)");
        byte[] r9 = r8.getBytes(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).getBytes(charset)");
        return write(r9, 0, r9.length);
    L19:
        return writeUtf8(r4, r5, r6);
    L23:
        throw new IllegalArgumentException(("endIndex > string.length: " + r6 + " > " + r4.length()).toString());
    L25:
        throw new IllegalArgumentException(("endIndex < beginIndex: " + r6 + " < " + r5).toString());
    L9:
        r3 = false;
        goto L10
    L27:
        throw new IllegalArgumentException(("beginIndex < 0: " + r5).toString());
    L5:
        r2 = false;
        goto L6
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeString(@NotNull String r3, @NotNull Charset r4) {
        Intrinsics.checkNotNullParameter(r3, "string");
        Intrinsics.checkNotNullParameter(r4, "charset");
        return writeString(r3, 0, r3.length(), r4);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeString(String r1, int r2, int r3, Charset r4) {
        return writeString(r1, r2, r3, r4);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeString(String r1, Charset r2) {
        return writeString(r1, r2);
    }

    @JvmOverloads
    @NotNull
    public final Buffer writeTo(@NotNull OutputStream r8) throws IOException {
        Intrinsics.checkNotNullParameter(r8, "out");
        return writeTo$default(this, r8, 0, 2, null);
    }

    @JvmOverloads
    @NotNull
    public final Buffer writeTo(@NotNull OutputStream r8, long r9) throws IOException {
        Intrinsics.checkNotNullParameter(r8, "out");
        _UtilKt.checkOffsetAndCount(this.size, 0, r9);
        Segment r0 = this.head;
    L4:
        if (r9 <= 0) goto L8;
        Intrinsics.e(r0);
        int r2 = (int) Math.min(r9, r0.limit - r0.pos);
        r8.write(r0.data, r0.pos, r2);
        int r1 = r0.pos + r2;
        r0.pos = r1;
        long r5 = r2;
        this.size -= r5;
        r9 = r9 - r5;
        if (r1 != r0.limit) goto L4;
        Segment r3 = r0.pop();
        this.head = r3;
        SegmentPool.recycle(r0);
        r0 = r3;
        goto L4
    L8:
        return this;
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeUtf8(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "string");
        return writeUtf8(r3, 0, r3.length());
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeUtf8(@NotNull String r12, int r13, int r14) {
        Intrinsics.checkNotNullParameter(r12, "string");
        if (r13 < 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L58;
        if (r14 < r13) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L56;
        if (r14 > r12.length()) goto L14;
        boolean r4 = true;
    L15:
        if (r4 == false) goto L54;
    L16:
        if (r13 >= r14) goto L52;
        char r5 = r12.charAt(r13);
        if (r5 < 128) goto L19;
        if (r5 < 2048) goto L28;
        if (r5 < 55296) goto L51;
        if (r5 > 57343) goto L51;
        int r6 = r13 + 1;
        if (r6 >= r14) goto L38;
        char r7 = r12.charAt(r6);
    L40:
        if (r5 > 56319) goto L50;
        if (56320 <= r7) goto L44;
    L46:
        boolean r8 = false;
    L47:
        if (r8 == false) goto L50;
        int r9 = (((r5 & 1023) << 10) | (r7 & 1023)) + 65536;
        Segment r10 = writableSegment$okio(4);
        byte[] r11 = r10.data;
        int r15 = r10.limit;
        r11[r15] = (byte) ((r9 >> 18) | 240);
        r11[r15 + 1] = (byte) (((r9 >> 12) & 63) | TJ.FLAG_FORCESSE3);
        r11[r15 + 2] = (byte) (((r9 >> 6) & 63) | TJ.FLAG_FORCESSE3);
        r11[r15 + 3] = (byte) ((r9 & 63) | TJ.FLAG_FORCESSE3);
        r10.limit = r15 + 4;
        setSize$okio(size() + 4);
        r13 = r13 + 2;
        goto L16
    L44:
        if (r7 >= 57344) goto L46;
        r8 = true;
    L50:
        writeByte(63);
        r13 = r6;
        goto L16
    L38:
        r7 = 0;
    L51:
        Segment r16 = writableSegment$okio(3);
        byte[] r17 = r16.data;
        int r18 = r16.limit;
        r17[r18] = (byte) ((r5 >> '\f') | 224);
        r17[r18 + 1] = (byte) ((63 & (r5 >> 6)) | TJ.FLAG_FORCESSE3);
        r17[r18 + 2] = (byte) ((r5 & '?') | TJ.FLAG_FORCESSE3);
        r16.limit = r18 + 3;
        long r19 = size();
        long r20 = 3;
    L29:
        setSize$okio(r19 + r20);
        r13 = r13 + 1;
        goto L16
    L28:
        Segment r21 = writableSegment$okio(2);
        byte[] r22 = r21.data;
        int r23 = r21.limit;
        r22[r23] = (byte) ((r5 >> 6) | 192);
        r22[r23 + 1] = (byte) ((r5 & '?') | TJ.FLAG_FORCESSE3);
        r21.limit = r23 + 2;
        r19 = size();
        r20 = 2;
        goto L29
    L19:
        Segment r24 = writableSegment$okio(1);
        byte[] r25 = r24.data;
        int r26 = r24.limit - r13;
        int r27 = Math.min(r14, 8192 - r26);
        int r28 = r13 + 1;
        r25[r13 + r26] = (byte) r5;
    L20:
        r13 = r28;
        if (r13 >= r27) goto L25;
        char r29 = r12.charAt(r13);
        if (r29 >= 128) goto L25;
        r28 = r13 + 1;
        r25[r13 + r26] = (byte) r29;
    L25:
        int r30 = r24.limit;
        int r31 = (r26 + r13) - r30;
        r24.limit = r30 + r31;
        setSize$okio(size() + ((long) r31));
        goto L16
    L52:
        return this;
    L54:
        throw new IllegalArgumentException(("endIndex > string.length: " + r14 + " > " + r12.length()).toString());
    L14:
        r4 = false;
        goto L15
    L56:
        throw new IllegalArgumentException(("endIndex < beginIndex: " + r14 + " < " + r13).toString());
    L9:
        r3 = false;
        goto L10
    L58:
        throw new IllegalArgumentException(("beginIndex < 0: " + r13).toString());
    L5:
        r2 = false;
        goto L6
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeUtf8(String r1) {
        return writeUtf8(r1);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeUtf8(String r1, int r2, int r3) {
        return writeUtf8(r1, r2, r3);
    }

    @Override // okio.BufferedSink
    @NotNull
    public Buffer writeUtf8CodePoint(int r9) {
        if (r9 >= 128) goto L6;
        writeByte(r9);
    L22:
        return this;
    L6:
        if (r9 >= 2048) goto L9;
        Segment r3 = writableSegment$okio(2);
        byte[] r4 = r3.data;
        int r5 = r3.limit;
        r4[r5] = (byte) ((r9 >> 6) | 192);
        r4[r5 + 1] = (byte) ((r9 & 63) | TJ.FLAG_FORCESSE3);
        r3.limit = r5 + 2;
        long r0 = size();
        long r2 = 2;
    L8:
        setSize$okio(r0 + r2);
        goto L22
    L9:
        boolean r6 = false;
        if (55296 <= r9) goto L12;
    L14:
        if (r6 == false) goto L17;
        writeByte(63);
        goto L22
    L17:
        if (r9 >= 65536) goto L20;
        Segment r7 = writableSegment$okio(3);
        byte[] r8 = r7.data;
        int r10 = r7.limit;
        r8[r10] = (byte) ((r9 >> 12) | 224);
        r8[r10 + 1] = (byte) (((r9 >> 6) & 63) | TJ.FLAG_FORCESSE3);
        r8[r10 + 2] = (byte) ((r9 & 63) | TJ.FLAG_FORCESSE3);
        r7.limit = r10 + 3;
        r0 = size();
        r2 = 3;
        goto L8
    L20:
        if (r9 > 1114111) goto L24;
        Segment r11 = writableSegment$okio(4);
        byte[] r12 = r11.data;
        int r13 = r11.limit;
        r12[r13] = (byte) ((r9 >> 18) | 240);
        r12[r13 + 1] = (byte) (((r9 >> 12) & 63) | TJ.FLAG_FORCESSE3);
        r12[r13 + 2] = (byte) (((r9 >> 6) & 63) | TJ.FLAG_FORCESSE3);
        r12[r13 + 3] = (byte) ((r9 & 63) | TJ.FLAG_FORCESSE3);
        r11.limit = r13 + 4;
        r0 = size();
        r2 = 4;
        goto L8
    L24:
        throw new IllegalArgumentException("Unexpected code point: 0x" + _UtilKt.toHexString(r9));
    L12:
        if (r9 >= 57344) goto L14;
        r6 = true;
        goto L14
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeUtf8CodePoint(int r1) {
        return writeUtf8CodePoint(r1);
    }
}
