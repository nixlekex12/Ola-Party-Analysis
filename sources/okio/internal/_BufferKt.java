package okio.internal;

import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import okio.Options;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Source;
import okio.Utf8;
import okio._JvmPlatformKt;
import okio._UtilKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class _BufferKt {

    @NotNull
    private static final byte[] HEX_DIGIT_BYTES = null;
    public static final long OVERFLOW_DIGIT_START = -7;
    public static final long OVERFLOW_ZONE = -922337203685477580L;
    public static final int SEGMENTING_THRESHOLD = 4096;

    static {
        HEX_DIGIT_BYTES = _JvmPlatformKt.asUtf8ToByteArray("0123456789abcdef");
    }

    public static final void commonClear(@NotNull Buffer r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        r2.skip(r2.size());
    }

    public static final void commonClose(@NotNull Buffer.UnsafeCursor r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if (r3.buffer == null) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        r3.buffer = null;
        r3.setSegment$okio(null);
        r3.offset = -1;
        r3.data = null;
        r3.start = -1;
        r3.end = -1;
        return;
    L10:
        throw new IllegalStateException("not attached to a buffer".toString());
    L5:
        r0 = false;
        goto L6
    }

    public static final long commonCompleteSegmentByteCount(@NotNull Buffer r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        long r0 = r5.size();
        if (r0 != 0) goto L5;
        return 0;
    L5:
        Segment r6 = r5.head;
        Intrinsics.e(r6);
        Segment r7 = r6.prev;
        Intrinsics.e(r7);
        int r2 = r7.limit;
        if (r2 < 8192) goto L8;
        return r0;
    L8:
        if (r7.owner == true) goto L10;
        return r0;
    L10:
        return r0 - ((long) (r2 - r7.pos));
    }

    @NotNull
    public static final Buffer commonCopy(@NotNull Buffer r6) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Buffer r0 = new Buffer();
        if (r6.size() != 0) goto L5;
        return r0;
    L5:
        Segment r1 = r6.head;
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
        r0.setSize$okio(r6.size());
        return r0;
    }

    @NotNull
    public static final Buffer commonCopyTo(@NotNull Buffer r8, @NotNull Buffer r9, long r10, long r12) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "out");
        _UtilKt.checkOffsetAndCount(r8.size(), r10, r12);
        if (r12 != 0) goto L5;
        return r8;
    L5:
        r9.setSize$okio(r9.size() + r12);
        Segment r2 = r8.head;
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
        goto L15
    L16:
        return r8;
    }

    public static final boolean commonEquals(@NotNull Buffer r18, @Nullable Object r19) {
        Intrinsics.checkNotNullParameter(r18, "<this>");
        if (r18 != r19) goto L6;
        return true;
    L6:
        if ((r19 instanceof Buffer) == true) goto L8;
        return false;
    L8:
        Buffer r1 = (Buffer) r19;
        if (r18.size() == r1.size()) goto L12;
        return false;
    L12:
        if (r18.size() != 0) goto L14;
        return true;
    L14:
        Segment r3 = r18.head;
        Intrinsics.e(r3);
        Segment r2 = r1.head;
        Intrinsics.e(r2);
        int r5 = r3.pos;
        int r6 = r2.pos;
        long r9 = 0;
    L16:
        if (r9 >= r18.size()) goto L31;
        long r11 = Math.min(r3.limit - r5, r2.limit - r6);
        long r13 = 0;
    L19:
        if (r13 >= r11) goto L25;
        int r16 = r5 + 1;
        int r17 = r6 + 1;
        if (r3.data[r5] != r2.data[r6]) goto L22;
        r13 = r13 + 1;
        r5 = r16;
        r6 = r17;
        goto L19
    L22:
        return false;
    L25:
        if (r5 != r3.limit) goto L28;
        r3 = r3.next;
        Intrinsics.e(r3);
        r5 = r3.pos;
    L28:
        if (r6 != r2.limit) goto L30;
        r2 = r2.next;
        Intrinsics.e(r2);
        r6 = r2.pos;
    L30:
        r9 = r9 + r11;
        goto L16
    L31:
        return true;
    }

    public static final long commonExpandBuffer(@NotNull Buffer.UnsafeCursor r9, int r10) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        boolean r0 = true;
        if (r10 <= 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L25;
        if (r10 <= 8192) goto L11;
        r0 = false;
    L11:
        if (r0 == false) goto L23;
        Buffer r1 = r9.buffer;
        if (r1 == null) goto L21;
        if (r9.readWrite == false) goto L19;
        long r3 = r1.size();
        Segment r11 = r1.writableSegment$okio(r10);
        int r4 = 8192 - r11.limit;
        r11.limit = Segment.SIZE;
        long r5 = r4;
        r1.setSize$okio(r3 + r5);
        r9.setSegment$okio(r11);
        r9.offset = r3;
        r9.data = r11.data;
        r9.start = 8192 - r4;
        r9.end = Segment.SIZE;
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

    public static final byte commonGet(@NotNull Buffer r7, long r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        _UtilKt.checkOffsetAndCount(r7.size(), r8, 1);
        Segment r0 = r7.head;
        if (r0 != null) goto L5;
        Intrinsics.e(null);
        throw null;
    L5:
        if ((r7.size() - r8) >= r8) goto L12;
        long r1 = r7.size();
    L8:
        if (r1 <= r8) goto L10;
        r0 = r0.prev;
        Intrinsics.e(r0);
        r1 = r1 - ((long) (r0.limit - r0.pos));
        goto L8
    L10:
        Intrinsics.e(r0);
        return r0.data[(int) ((((long) r0.pos) + r8) - r1)];
    L12:
        long r2 = 0;
    L13:
        long r3 = ((long) (r0.limit - r0.pos)) + r2;
        if (r3 > r8) goto L16;
        r0 = r0.next;
        Intrinsics.e(r0);
        r2 = r3;
        goto L13
    L16:
        Intrinsics.e(r0);
        return r0.data[(int) ((((long) r0.pos) + r8) - r2)];
    }

    public static final int commonHashCode(@NotNull Buffer r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Segment r0 = r5.head;
        if (r0 != null) goto L6;
        return 0;
    L6:
        int r1 = 1;
    L7:
        int r2 = r0.pos;
        int r3 = r0.limit;
    L8:
        if (r2 >= r3) goto L10;
        r1 = (r1 * 31) + r0.data[r2];
        r2 = r2 + 1;
        goto L8
    L10:
        r0 = r0.next;
        Intrinsics.e(r0);
        if (r0 != r5.head) goto L7;
        return r1;
    }

    public static final long commonIndexOf(@NotNull Buffer r9, byte r10, long r11, long r13) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        boolean r0 = false;
        long r1 = 0;
        if (0 <= r11) goto L5;
    L7:
        if (r0 == false) goto L48;
        if (r13 <= r9.size()) goto L12;
        r13 = r9.size();
    L12:
        if (r11 != r13) goto L14;
        return -1;
    L14:
        Segment r2 = r9.head;
        if (r2 != null) goto L18;
        return -1;
    L18:
        if ((r9.size() - r11) >= r11) goto L34;
        r1 = r9.size();
    L21:
        if (r1 <= r11) goto L24;
        r2 = r2.prev;
        Intrinsics.e(r2);
        r1 = r1 - ((long) (r2.limit - r2.pos));
    L24:
        if (r1 >= r13) goto L33;
        byte[] r12 = r2.data;
        int r6 = (int) Math.min(r2.limit, (((long) r2.pos) + r13) - r1);
        int r14 = (int) ((((long) r2.pos) + r11) - r1);
    L26:
        if (r14 >= r6) goto L32;
        if (r12[r14] == r10) goto L30;
        r14 = r14 + 1;
    L30:
        return ((long) (r14 - r2.pos)) + r1;
    L32:
        r1 = r1 + ((long) (r2.limit - r2.pos));
        r2 = r2.next;
        Intrinsics.e(r2);
        r11 = r1;
        goto L24
    L33:
        return -1;
    L34:
        long r5 = ((long) (r2.limit - r2.pos)) + r1;
        if (r5 > r11) goto L38;
        r2 = r2.next;
        Intrinsics.e(r2);
        r1 = r5;
    L38:
        if (r1 >= r13) goto L46;
        byte[] r15 = r2.data;
        int r7 = (int) Math.min(r2.limit, (((long) r2.pos) + r13) - r1);
        r14 = (int) ((((long) r2.pos) + r11) - r1);
    L40:
        if (r14 >= r7) goto L45;
        if (r15[r14] == r10) goto L30;
        r14 = r14 + 1;
        goto L40
    L45:
        r1 = r1 + ((long) (r2.limit - r2.pos));
        r2 = r2.next;
        Intrinsics.e(r2);
        r11 = r1;
        goto L38
    L46:
        return -1;
    L48:
        throw new IllegalArgumentException(("size=" + r9.size() + " fromIndex=" + r11 + " toIndex=" + r13).toString());
    L5:
        if (r11 > r13) goto L7;
        r0 = true;
        goto L7
    }

    public static final long commonIndexOf(@NotNull Buffer r17, @NotNull ByteString r18, long r19) {
        long r1 = r19;
        Intrinsics.checkNotNullParameter(r17, "<this>");
        Intrinsics.checkNotNullParameter(r18, "bytes");
        if (r18.size() <= 0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L58;
        long r7 = 0;
        if (r1 < 0) goto L10;
        boolean r4 = true;
    L11:
        if (r4 == false) goto L56;
        Segment r5 = r17.head;
        if (r5 != null) goto L16;
        return -1;
    L16:
        if ((r17.size() - r1) >= r1) goto L37;
        long r8 = r17.size();
    L19:
        if (r8 <= r1) goto L21;
        r5 = r5.prev;
        Intrinsics.e(r5);
        r8 = r8 - ((long) (r5.limit - r5.pos));
        goto L19
    L21:
        byte[] r11 = r18.internalArray$okio();
        byte r6 = r11[0];
        int r9 = r18.size();
        long r15 = (r17.size() - ((long) r9)) + 1;
    L23:
        if (r8 >= r15) goto L35;
        byte[] r0 = r5.data;
        int r10 = (int) Math.min(r5.limit, (((long) r5.pos) + r15) - r8);
        int r2 = (int) ((((long) r5.pos) + r1) - r8);
    L25:
        if (r2 >= r10) goto L34;
        if (r0[r2] != r6) goto L33;
        if (rangeEquals(r5, r2 + 1, r11, 1, r9) == false) goto L33;
        long r12 = r2 - r5.pos;
    L32:
        return r12 + r8;
    L33:
        r2 = r2 + 1;
        goto L25
    L34:
        r8 = r8 + ((long) (r5.limit - r5.pos));
        r5 = r5.next;
        Intrinsics.e(r5);
        r1 = r8;
        goto L23
    L35:
        return -1;
    L37:
        long r13 = ((long) (r5.limit - r5.pos)) + r7;
        if (r13 > r1) goto L40;
        r5 = r5.next;
        Intrinsics.e(r5);
        r7 = r13;
        goto L37
    L40:
        byte[] r14 = r18.internalArray$okio();
        byte r16 = r14[0];
        int r20 = r18.size();
        long r110 = (r17.size() - ((long) r20)) + 1;
        r8 = r7;
    L42:
        if (r8 >= r110) goto L53;
        byte[] r21 = r5.data;
        long r111 = r1;
        int r22 = (int) Math.min(r5.limit, (((long) r5.pos) + r110) - r8);
        int r23 = (int) ((((long) r5.pos) + r111) - r8);
    L44:
        if (r23 >= r22) goto L52;
        if (r21[r23] != r16) goto L51;
        if (rangeEquals(r5, r23 + 1, r14, 1, r20) == false) goto L51;
        r12 = r23 - r5.pos;
    L51:
        r23 = r23 + 1;
        goto L44
    L52:
        r8 = r8 + ((long) (r5.limit - r5.pos));
        r5 = r5.next;
        Intrinsics.e(r5);
        r1 = r8;
        goto L42
    L53:
        return -1;
    L56:
        throw new IllegalArgumentException(("fromIndex < 0: " + r1).toString());
    L10:
        r4 = false;
        goto L11
    L58:
        throw new IllegalArgumentException("bytes is empty".toString());
    L5:
        r3 = false;
        goto L6
    }

    public static final long commonIndexOfElement(@NotNull Buffer r11, @NotNull ByteString r12, long r13) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Intrinsics.checkNotNullParameter(r12, "targetBytes");
        long r0 = 0;
        if (r13 < 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L76;
        Segment r5 = r11.head;
        if (r5 != null) goto L11;
        return -1;
    L11:
        if ((r11.size() - r13) >= r13) goto L45;
        r0 = r11.size();
    L14:
        if (r0 <= r13) goto L17;
        r5 = r5.prev;
        Intrinsics.e(r5);
        r0 = r0 - ((long) (r5.limit - r5.pos));
        goto L14
    L17:
        if (r12.size() != 2) goto L31;
        byte r2 = r12.getByte(0);
        byte r14 = r12.getByte(1);
    L20:
        if (r0 >= r11.size()) goto L44;
        byte[] r3 = r5.data;
        int r15 = (int) ((((long) r5.pos) + r13) - r0);
        int r16 = r5.limit;
    L22:
        if (r15 >= r16) goto L30;
        byte r7 = r3[r15];
        if (r7 == r2) goto L29;
        if (r7 == r14) goto L29;
        r15 = r15 + 1;
    L29:
        return ((long) (r15 - r5.pos)) + r0;
    L30:
        r0 = r0 + ((long) (r5.limit - r5.pos));
        r5 = r5.next;
        Intrinsics.e(r5);
        r13 = r0;
    L44:
        return -1;
    L31:
        byte[] r17 = r12.internalArray$okio();
    L33:
        if (r0 >= r11.size()) goto L44;
        byte[] r6 = r5.data;
        r15 = (int) ((((long) r5.pos) + r13) - r0);
        int r18 = r5.limit;
    L35:
        if (r15 >= r18) goto L43;
        byte r8 = r6[r15];
        int r9 = r17.length;
        int r10 = 0;
    L37:
        if (r10 >= r9) goto L42;
        if (r8 == r17[r10]) goto L29;
        r10 = r10 + 1;
        goto L37
    L42:
        r15 = r15 + 1;
        goto L35
    L43:
        r0 = r0 + ((long) (r5.limit - r5.pos));
        r5 = r5.next;
        Intrinsics.e(r5);
        r13 = r0;
    L45:
        long r19 = ((long) (r5.limit - r5.pos)) + r0;
        if (r19 > r13) goto L49;
        r5 = r5.next;
        Intrinsics.e(r5);
        r0 = r19;
        goto L45
    L49:
        if (r12.size() != 2) goto L61;
        byte r20 = r12.getByte(0);
        byte r110 = r12.getByte(1);
    L52:
        if (r0 >= r11.size()) goto L74;
        byte[] r21 = r5.data;
        r15 = (int) ((((long) r5.pos) + r13) - r0);
        int r111 = r5.limit;
    L54:
        if (r15 >= r111) goto L60;
        byte r22 = r21[r15];
        if (r22 == r20) goto L29;
        if (r22 == r110) goto L29;
        r15 = r15 + 1;
        goto L54
    L60:
        r0 = r0 + ((long) (r5.limit - r5.pos));
        r5 = r5.next;
        Intrinsics.e(r5);
        r13 = r0;
    L74:
        return -1;
    L61:
        byte[] r112 = r12.internalArray$okio();
    L63:
        if (r0 >= r11.size()) goto L74;
        byte[] r23 = r5.data;
        r15 = (int) ((((long) r5.pos) + r13) - r0);
        int r113 = r5.limit;
    L65:
        if (r15 >= r113) goto L73;
        byte r24 = r23[r15];
        int r25 = r112.length;
        int r26 = 0;
    L67:
        if (r26 >= r25) goto L72;
        if (r24 == r112[r26]) goto L29;
        r26 = r26 + 1;
        goto L67
    L72:
        r15 = r15 + 1;
        goto L65
    L73:
        r0 = r0 + ((long) (r5.limit - r5.pos));
        r5 = r5.next;
        Intrinsics.e(r5);
        r13 = r0;
        goto L63
    L76:
        throw new IllegalArgumentException(("fromIndex < 0: " + r13).toString());
    L5:
        r4 = false;
        goto L6
    }

    public static final int commonNext(@NotNull Buffer.UnsafeCursor r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        long r0 = r5.offset;
        Buffer r2 = r5.buffer;
        Intrinsics.e(r2);
        if (r0 == r2.size()) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L14;
        long r3 = r5.offset;
        if (r3 != (-1)) goto L10;
        long r4 = 0;
    L12:
        return r5.seek(r4);
    L10:
        r4 = r3 + ((long) (r5.end - r5.start));
        goto L12
    L14:
        throw new IllegalStateException("no more bytes".toString());
    L5:
        r1 = false;
        goto L6
    }

    public static final boolean commonRangeEquals(@NotNull Buffer r6, long r7, @NotNull ByteString r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r9, "bytes");
        if (r7 < 0) goto L19;
        if (r10 < 0) goto L19;
        if (r11 < 0) goto L19;
        if ((r6.size() - r7) < r11) goto L19;
        if ((r9.size() - r10) < r11) goto L19;
        int r1 = 0;
    L12:
        if (r1 >= r11) goto L17;
        if (r6.getByte(((long) r1) + r7) != r9.getByte(r10 + r1)) goto L15;
        r1 = r1 + 1;
        goto L12
    L15:
        return false;
    L17:
        return true;
    L19:
        return false;
    }

    public static final int commonRead(@NotNull Buffer r2, @NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "sink");
        return r2.read(r3, 0, r3.length);
    }

    public static final int commonRead(@NotNull Buffer r7, @NotNull byte[] r8, int r9, int r10) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "sink");
        _UtilKt.checkOffsetAndCount(r8.length, r9, r10);
        Segment r0 = r7.head;
        if (r0 != null) goto L6;
        return -1;
    L6:
        int r11 = Math.min(r10, r0.limit - r0.pos);
        byte[] r1 = r0.data;
        int r2 = r0.pos;
        j.g(r1, r8, r9, r2, r2 + r11);
        r0.pos += r11;
        r7.setSize$okio(r7.size() - ((long) r11));
        if (r0.pos != r0.limit) goto L9;
        r7.head = r0.pop();
        SegmentPool.recycle(r0);
    L9:
        return r11;
    }

    public static final long commonRead(@NotNull Buffer r5, @NotNull Buffer r6, long r7) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "sink");
        if (r7 < 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L17;
        if (r5.size() != 0) goto L12;
        return -1;
    L12:
        if (r7 <= r5.size()) goto L14;
        r7 = r5.size();
    L14:
        r6.write(r5, r7);
        return r7;
    L17:
        throw new IllegalArgumentException(("byteCount < 0: " + r7).toString());
    L5:
        r2 = false;
        goto L6
    }

    public static final long commonReadAll(@NotNull Buffer r5, @NotNull Sink r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "sink");
        long r0 = r5.size();
        if (r0 <= 0) goto L5;
        r6.write(r5, r0);
    L5:
        return r0;
    }

    @NotNull
    public static final Buffer.UnsafeCursor commonReadAndWriteUnsafe(@NotNull Buffer r2, @NotNull Buffer.UnsafeCursor r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "unsafeCursor");
        Buffer.UnsafeCursor r4 = _UtilKt.resolveDefaultParameter(r3);
        if (r4.buffer != null) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        r4.buffer = r2;
        r4.readWrite = true;
        return r4;
    L10:
        throw new IllegalStateException("already attached to a buffer".toString());
    L5:
        r0 = false;
        goto L6
    }

    public static final byte commonReadByte(@NotNull Buffer r9) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        if (r9.size() == 0) goto L10;
        Segment r0 = r9.head;
        Intrinsics.e(r0);
        int r1 = r0.pos;
        int r2 = r0.limit;
        int r4 = r1 + 1;
        byte r3 = r0.data[r1];
        r9.setSize$okio(r9.size() - 1);
        if (r4 != r2) goto L7;
        r9.head = r0.pop();
        SegmentPool.recycle(r0);
    L8:
        return r3;
    L7:
        r0.pos = r4;
        goto L8
    L10:
        throw new EOFException();
    }

    @NotNull
    public static final byte[] commonReadByteArray(@NotNull Buffer r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.readByteArray(r2.size());
    }

    @NotNull
    public static final byte[] commonReadByteArray(@NotNull Buffer r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if (r4 >= 0) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r0 == false) goto L16;
        if (r3.size() < r4) goto L14;
        byte[] r5 = new byte[(int) r4];
        r3.readFully(r5);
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

    @NotNull
    public static final ByteString commonReadByteString(@NotNull Buffer r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.readByteString(r2.size());
    }

    @NotNull
    public static final ByteString commonReadByteString(@NotNull Buffer r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if (r4 >= 0) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r0 == false) goto L20;
        if (r3.size() < r4) goto L18;
        if (r4 < 4096) goto L16;
        ByteString r1 = r3.snapshot((int) r4);
        r3.skip(r4);
        return r1;
    L16:
        return new ByteString(r3.readByteArray(r4));
    L18:
        throw new EOFException();
    L20:
        throw new IllegalArgumentException(("byteCount: " + r4).toString());
    L5:
        if (r4 > 2147483647L) goto L7;
        r0 = true;
        goto L8
    }

    public static final long commonReadDecimalLong(@NotNull Buffer r17) {
        Intrinsics.checkNotNullParameter(r17, "<this>");
        if (r17.size() == 0) goto L56;
        long r1 = -7;
        int r5 = 0;
        long r8 = 0;
        boolean r6 = false;
        boolean r7 = false;
    L5:
        Segment r10 = r17.head;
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
        if (r8 < OVERFLOW_ZONE) goto L18;
        if (r8 == OVERFLOW_ZONE) goto L15;
    L17:
        r8 = (r8 * 10) + ((long) r16);
    L27:
        r12 = r12 + 1;
        r5 = r5 + 1;
        goto L6
    L15:
        if (r16 >= r1) goto L17;
    L18:
        Buffer r0 = new Buffer().writeDecimalLong(r8).writeByte(r15);
        if (r6 == true) goto L22;
        r0.readByte();
    L22:
        throw new NumberFormatException("Number too large: " + r0.readUtf8());
    L24:
        if (r15 != ((byte) 45)) goto L28;
        if (r5 != 0) goto L28;
        r1 = r1 - 1;
        r6 = true;
    L28:
        r7 = true;
    L29:
        if (r12 != r13) goto L31;
        r17.head = r10.pop();
        SegmentPool.recycle(r10);
    L32:
        if (r7 == true) goto L37;
        if (r17.head != null) goto L5;
    L37:
        r17.setSize$okio(r17.size() - ((long) r5));
        if (r6 == false) goto L40;
        int r18 = 2;
    L41:
        if (r5 < r18) goto L43;
        if (r6 == false) goto L54;
        return r8;
    L54:
        return -r8;
    L43:
        if (r17.size() == 0) goto L50;
        if (r6 == false) goto L46;
        String r2 = "Expected a digit";
    L48:
        throw new NumberFormatException(r2 + " but was 0x" + _UtilKt.toHexString(r17.getByte(0)));
    L46:
        r2 = "Expected a digit or '-'";
        goto L48
    L50:
        throw new EOFException();
    L40:
        r18 = 1;
        goto L41
    L31:
        r10.pos = r12;
        goto L32
    L56:
        throw new EOFException();
    }

    public static final void commonReadFully(@NotNull Buffer r3, @NotNull Buffer r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "sink");
        if (r3.size() < r5) goto L6;
        r4.write(r3, r5);
        return;
    L6:
        r4.write(r3, r3.size());
        throw new EOFException();
    }

    public static final void commonReadFully(@NotNull Buffer r3, @NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "sink");
        int r0 = 0;
    L4:
        if (r0 >= r4.length) goto L10;
        int r1 = r3.read(r4, r0, r4.length - r0);
        if (r1 == (-1)) goto L9;
        r0 = r0 + r1;
        goto L4
    L9:
        throw new EOFException();
    }

    public static final long commonReadHexadecimalUnsignedLong(@NotNull Buffer r15) {
        Intrinsics.checkNotNullParameter(r15, "<this>");
        if (r15.size() == 0) goto L40;
        int r0 = 0;
        long r4 = 0;
        boolean r1 = false;
    L5:
        Segment r6 = r15.head;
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
        r15.head = r6.pop();
        SegmentPool.recycle(r6);
    L34:
        if (r1 == true) goto L37;
        if (r15.head != null) goto L5;
    L37:
        r15.setSize$okio(r15.size() - ((long) r0));
        return r4;
    L33:
        r6.pos = r8;
        goto L34
    L40:
        throw new EOFException();
    }

    public static final int commonReadInt(@NotNull Buffer r8) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        if (r8.size() < 4) goto L14;
        Segment r0 = r8.head;
        Intrinsics.e(r0);
        int r1 = r0.pos;
        int r4 = r0.limit;
        if ((r4 - r1) < 4) goto L7;
        byte[] r5 = r0.data;
        int r6 = r1 + 1;
        int r7 = r6 + 1;
        int r2 = ((r5[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r5[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        int r9 = r7 + 1;
        int r3 = r2 | ((r5[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        int r10 = r9 + 1;
        int r11 = r3 | (r5[r9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        r8.setSize$okio(r8.size() - 4);
        if (r10 != r4) goto L11;
        r8.head = r0.pop();
        SegmentPool.recycle(r0);
    L12:
        return r11;
    L11:
        r0.pos = r10;
        goto L12
    L7:
        return (r8.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((((r8.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r8.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r8.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8));
    L14:
        throw new EOFException();
    }

    public static final long commonReadLong(@NotNull Buffer r14) {
        Intrinsics.checkNotNullParameter(r14, "<this>");
        if (r14.size() < 8) goto L14;
        Segment r0 = r14.head;
        Intrinsics.e(r0);
        int r1 = r0.pos;
        int r4 = r0.limit;
        if ((r4 - r1) < 8) goto L7;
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
        int r15 = r12 + 1;
        long r16 = r13 | ((((long) r5[r12]) & 255) << 16);
        int r17 = r15 + 1;
        long r18 = r16 | ((((long) r5[r15]) & 255) << 8);
        int r19 = r17 + 1;
        long r20 = r18 | (((long) r5[r17]) & 255);
        r14.setSize$okio(r14.size() - 8);
        if (r19 != r4) goto L11;
        r14.head = r0.pop();
        SegmentPool.recycle(r0);
    L12:
        return r20;
    L11:
        r0.pos = r19;
        goto L12
    L7:
        return ((((long) r14.readInt()) & 4294967295L) << 32) | (4294967295L & ((long) r14.readInt()));
    L14:
        throw new EOFException();
    }

    public static final short commonReadShort(@NotNull Buffer r8) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        if (r8.size() < 2) goto L15;
        Segment r0 = r8.head;
        Intrinsics.e(r0);
        int r1 = r0.pos;
        int r4 = r0.limit;
        if ((r4 - r1) >= 2) goto L8;
        int r2 = (r8.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        return (short) ((r8.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r2);
    L8:
        byte[] r5 = r0.data;
        int r6 = r1 + 1;
        int r7 = r6 + 1;
        int r3 = ((r5[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r5[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        r8.setSize$okio(r8.size() - 2);
        if (r7 != r4) goto L11;
        r8.head = r0.pop();
        SegmentPool.recycle(r0);
    L13:
        return (short) r3;
    L11:
        r0.pos = r7;
        goto L13
    L15:
        throw new EOFException();
    }

    @NotNull
    public static final Buffer.UnsafeCursor commonReadUnsafe(@NotNull Buffer r2, @NotNull Buffer.UnsafeCursor r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "unsafeCursor");
        Buffer.UnsafeCursor r4 = _UtilKt.resolveDefaultParameter(r3);
        if (r4.buffer != null) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        r4.buffer = r2;
        r4.readWrite = false;
        return r4;
    L10:
        throw new IllegalStateException("already attached to a buffer".toString());
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public static final String commonReadUtf8(@NotNull Buffer r8, long r9) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        if (r9 >= 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L25;
        if (r8.size() < r9) goto L23;
        if (r9 != 0) goto L14;
        return "";
    L14:
        Segment r2 = r8.head;
        Intrinsics.e(r2);
        int r3 = r2.pos;
        if ((((long) r3) + r9) > r2.limit) goto L17;
        int r4 = (int) r9;
        String r0 = _Utf8Kt.commonToUtf8String(r2.data, r3, r3 + r4);
        r2.pos += r4;
        r8.setSize$okio(r8.size() - r9);
        if (r2.pos != r2.limit) goto L21;
        r8.head = r2.pop();
        SegmentPool.recycle(r2);
    L21:
        return r0;
    L17:
        return _Utf8Kt.commonToUtf8String$default(r8.readByteArray(r9), 0, 0, 3, null);
    L23:
        throw new EOFException();
    L25:
        throw new IllegalArgumentException(("byteCount: " + r9).toString());
    L5:
        if (r9 > 2147483647L) goto L7;
        r1 = true;
        goto L8
    }

    public static final int commonReadUtf8CodePoint(@NotNull Buffer r14) {
        Intrinsics.checkNotNullParameter(r14, "<this>");
        if (r14.size() == 0) goto L44;
        byte r0 = r14.getByte(0);
        boolean r2 = false;
        if ((r0 & 128) != 0) goto L8;
        int r1 = r0 & 127;
        int r6 = 1;
        int r7 = 0;
    L16:
        long r10 = r6;
        if (r14.size() < r10) goto L40;
        int r3 = 1;
    L19:
        if (r3 >= r6) goto L25;
        long r8 = r3;
        byte r12 = r14.getByte(r8);
        if ((r12 & 192) != 128) goto L23;
        r1 = (r1 << 6) | (r12 & Utf8.REPLACEMENT_BYTE);
        r3 = r3 + 1;
        goto L19
    L23:
        r14.skip(r8);
        return Utf8.REPLACEMENT_CODE_POINT;
    L25:
        r14.skip(r10);
        if (r1 <= 1114111) goto L29;
        return Utf8.REPLACEMENT_CODE_POINT;
    L29:
        if (55296 <= r1) goto L31;
    L33:
        if (r2 == true) goto L48;
        if (r1 >= r7) goto L38;
        return Utf8.REPLACEMENT_CODE_POINT;
    L38:
        return r1;
    L48:
        return Utf8.REPLACEMENT_CODE_POINT;
    L31:
        if (r1 >= 57344) goto L33;
        r2 = true;
        goto L33
    L40:
        throw new EOFException("size < " + r6 + ": " + r14.size() + " (to read code point prefixed 0x" + _UtilKt.toHexString(r0) + ')');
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
        if ((r0 & 248) != 240) goto L41;
        r1 = r0 & 7;
        r6 = 4;
        r7 = 65536;
        goto L16
    L41:
        r14.skip(1);
        return Utf8.REPLACEMENT_CODE_POINT;
    L44:
        throw new EOFException();
    }

    @Nullable
    public static final String commonReadUtf8Line(@NotNull Buffer r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        long r0 = r5.indexOf((byte) 10);
        if (r0 == (-1)) goto L6;
        return readUtf8Line(r5, r0);
    L6:
        if (r5.size() != 0) goto L11;
        return null;
    L11:
        return r5.readUtf8(r5.size());
    }

    @NotNull
    public static final String commonReadUtf8LineStrict(@NotNull Buffer r11, long r12) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        if (r12 < 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L26;
        long r2 = Long.MAX_VALUE;
        if (r12 == Long.MAX_VALUE) goto L11;
        r2 = r12 + 1;
    L11:
        byte r10 = (byte) 10;
        long r4 = r11.indexOf(r10, 0, r2);
        if (r4 == (-1)) goto L16;
        return readUtf8Line(r11, r4);
    L16:
        if (r2 < r11.size()) goto L18;
    L23:
        Buffer r6 = new Buffer();
        r11.copyTo(r6, 0, Math.min(32, r11.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(r11.size(), r12) + " content=" + r6.readByteString().hex() + 8230);
    L18:
        if (r11.getByte(r2 - 1) != ((byte) 13)) goto L23;
        if (r11.getByte(r2) != r10) goto L23;
        return readUtf8Line(r11, r2);
    L26:
        throw new IllegalArgumentException(("limit < 0: " + r12).toString());
    L5:
        r0 = false;
        goto L6
    }

    public static final long commonResizeBuffer(@NotNull Buffer.UnsafeCursor r16, long r17) {
        Intrinsics.checkNotNullParameter(r16, "<this>");
        Buffer r3 = r16.buffer;
        if (r3 == null) goto L36;
        if (r16.readWrite == false) goto L34;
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
        r16.setSegment$okio(r13);
        r16.offset = r4;
        r16.data = r13.data;
        int r6 = r13.limit;
        r16.start = r6 - r15;
        r16.end = r6;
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
        int r18 = r14.limit;
        long r19 = r18 - r14.pos;
        if (r19 > r9) goto L19;
        r3.head = r14.pop();
        SegmentPool.recycle(r14);
        r9 = r9 - r19;
        goto L15
    L19:
        r14.limit = r18 - ((int) r9);
    L20:
        r16.setSegment$okio(null);
        r16.offset = r17;
        r16.data = null;
        r16.start = -1;
        r16.end = -1;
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

    public static final int commonSeek(@NotNull Buffer.UnsafeCursor r17, long r18) {
        Intrinsics.checkNotNullParameter(r17, "<this>");
        Buffer r3 = r17.buffer;
        if (r3 == null) goto L43;
        if (r18 < (-1)) goto L41;
        if (r18 > r3.size()) goto L41;
        if (r18 != (-1)) goto L10;
    L38:
        r17.setSegment$okio(null);
        r17.offset = r18;
        r17.data = null;
        r17.start = -1;
        r17.end = -1;
        return -1;
    L10:
        if (r18 == r3.size()) goto L38;
        long r4 = 0;
        long r6 = r3.size();
        Segment r8 = r3.head;
        if (r17.getSegment$okio() == null) goto L18;
        long r9 = r17.offset;
        int r11 = r17.start;
        Segment r12 = r17.getSegment$okio();
        Intrinsics.e(r12);
        long r10 = r9 - ((long) (r11 - r12.pos));
        if (r10 <= r18) goto L17;
        r8 = r17.getSegment$okio();
        r6 = r10;
        Segment r13 = r8;
    L20:
        if ((r6 - r18) <= (r18 - r4)) goto L25;
    L21:
        Intrinsics.e(r13);
        int r7 = r13.limit;
        int r14 = r13.pos;
        if (r18 < (((long) (r7 - r14)) + r4)) goto L29;
        r4 = r4 + ((long) (r7 - r14));
        r13 = r13.next;
    L29:
        if (r17.readWrite == false) goto L36;
        Intrinsics.e(r13);
        if (r13.shared == false) goto L36;
        Segment r15 = r13.unsharedCopy();
        if (r3.head != r13) goto L35;
        r3.head = r15;
    L35:
        r13 = r13.push(r15);
        Segment r5 = r13.prev;
        Intrinsics.e(r5);
        r5.pop();
    L36:
        r17.setSegment$okio(r13);
        r17.offset = r18;
        Intrinsics.e(r13);
        r17.data = r13.data;
        int r16 = r13.pos + ((int) (r18 - r4));
        r17.start = r16;
        int r1 = r13.limit;
        r17.end = r1;
        return r1 - r16;
    L25:
        if (r6 <= r18) goto L27;
        Intrinsics.e(r8);
        r8 = r8.prev;
        Intrinsics.e(r8);
        r6 = r6 - ((long) (r8.limit - r8.pos));
        goto L25
    L27:
        r4 = r6;
        r13 = r8;
        goto L29
    L17:
        r13 = r17.getSegment$okio();
        r4 = r10;
        goto L20
    L18:
        r13 = r8;
    L41:
        throw new ArrayIndexOutOfBoundsException("offset=" + r18 + " > size=" + r3.size());
    L43:
        throw new IllegalStateException("not attached to a buffer".toString());
    }

    public static final int commonSelect(@NotNull Buffer r3, @NotNull Options r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "options");
        int r0 = selectPrefix$default(r3, r4, false, 2, null);
        if (r0 != (-1)) goto L5;
        return -1;
    L5:
        r3.skip(r4.getByteStrings$okio()[r0].size());
        return r0;
    }

    public static final void commonSkip(@NotNull Buffer r7, long r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
    L4:
        if (r8 <= 0) goto L12;
        Segment r0 = r7.head;
        if (r0 == null) goto L11;
        int r2 = (int) Math.min(r8, r0.limit - r0.pos);
        long r5 = r2;
        r7.setSize$okio(r7.size() - r5);
        r8 = r8 - r5;
        int r1 = r0.pos + r2;
        r0.pos = r1;
        if (r1 != r0.limit) goto L4;
        r7.head = r0.pop();
        SegmentPool.recycle(r0);
        goto L4
    L11:
        throw new EOFException();
    }

    @NotNull
    public static final ByteString commonSnapshot(@NotNull Buffer r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        if (r5.size() > 2147483647L) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        return r5.snapshot((int) r5.size());
    L10:
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + r5.size()).toString());
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public static final ByteString commonSnapshot(@NotNull Buffer r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        if (r8 == 0) goto L5;
        _UtilKt.checkOffsetAndCount(r7.size(), 0, r8);
        Segment r0 = r7.head;
        int r1 = 0;
        int r2 = 0;
        int r3 = 0;
    L7:
        if (r2 >= r8) goto L13;
        Intrinsics.e(r0);
        int r4 = r0.limit;
        int r5 = r0.pos;
        if (r4 == r5) goto L12;
        r2 = r2 + (r4 - r5);
        r3 = r3 + 1;
        r0 = r0.next;
        goto L7
    L12:
        throw new AssertionError("s.limit == s.pos");
    L13:
        byte[][] r6 = new byte[r3][];
        int[] r9 = new int[r3 * 2];
        Segment r10 = r7.head;
        int r11 = 0;
    L14:
        if (r1 >= r8) goto L17;
        Intrinsics.e(r10);
        r6[r11] = r10.data;
        r1 = r1 + (r10.limit - r10.pos);
        r9[r11] = Math.min(r1, r8);
        r9[r11 + r3] = r10.pos;
        r10.shared = true;
        r11 = r11 + 1;
        r10 = r10.next;
        goto L14
    L17:
        return new SegmentedByteString(r6, r9);
    L5:
        return ByteString.EMPTY;
    }

    @NotNull
    public static final Segment commonWritableSegment(@NotNull Buffer r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        boolean r1 = true;
        if (r3 < 1) goto L6;
        if (r3 > 8192) goto L6;
    L7:
        if (r1 == false) goto L19;
        Segment r4 = r2.head;
        if (r4 != null) goto L12;
        Segment r5 = SegmentPool.take();
        r2.head = r5;
        r5.prev = r5;
        r5.next = r5;
        return r5;
    L12:
        Intrinsics.e(r4);
        Segment r6 = r4.prev;
        Intrinsics.e(r6);
        if ((r6.limit + r3) > 8192) goto L17;
        if (r6.owner == false) goto L17;
        return r6;
    L17:
        return r6.push(SegmentPool.take());
    L19:
        throw new IllegalArgumentException("unexpected capacity".toString());
    L6:
        r1 = false;
        goto L7
    }

    @NotNull
    public static final Buffer commonWrite(@NotNull Buffer r1, @NotNull ByteString r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "byteString");
        r2.write$okio(r1, r3, r4);
        return r1;
    }

    @NotNull
    public static final Buffer commonWrite(@NotNull Buffer r5, @NotNull Source r6, long r7) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "source");
    L4:
        if (r7 <= 0) goto L10;
        long r0 = r6.read(r5, r7);
        if (r0 == (-1)) goto L9;
        r7 = r7 - r0;
        goto L4
    L9:
        throw new EOFException();
    L10:
        return r5;
    }

    @NotNull
    public static final Buffer commonWrite(@NotNull Buffer r2, @NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "source");
        return r2.write(r3, 0, r3.length);
    }

    @NotNull
    public static final Buffer commonWrite(@NotNull Buffer r9, @NotNull byte[] r10, int r11, int r12) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        Intrinsics.checkNotNullParameter(r10, "source");
        long r7 = r12;
        _UtilKt.checkOffsetAndCount(r10.length, r11, r7);
        int r13 = r12 + r11;
    L3:
        if (r11 >= r13) goto L5;
        Segment r0 = r9.writableSegment$okio(1);
        int r1 = Math.min(r13 - r11, 8192 - r0.limit);
        int r4 = r11 + r1;
        j.g(r10, r0.data, r0.limit, r11, r4);
        r0.limit += r1;
        r11 = r4;
        goto L3
    L5:
        r9.setSize$okio(r9.size() + r7);
        return r9;
    }

    public static final void commonWrite(@NotNull Buffer r8, @NotNull Buffer r9, long r10) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "source");
        if (r9 == r8) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L35;
        _UtilKt.checkOffsetAndCount(r9.size(), 0, r10);
    L9:
        if (r10 <= 0) goto L33;
        Segment r2 = r9.head;
        Intrinsics.e(r2);
        int r3 = r2.limit;
        Segment r4 = r9.head;
        Intrinsics.e(r4);
        if (r10 >= (r3 - r4.pos)) goto L28;
        Segment r5 = r8.head;
        if (r5 == null) goto L15;
        Intrinsics.e(r5);
        Segment r6 = r5.prev;
    L16:
        if (r6 != null) goto L18;
    L27:
        Segment r7 = r9.head;
        Intrinsics.e(r7);
        r9.head = r7.split((int) r10);
        goto L28
    L18:
        if (r6.owner == false) goto L27;
        long r11 = ((long) r6.limit) + r10;
        if (r6.shared == false) goto L22;
        int r12 = 0;
    L24:
        if ((r11 - ((long) r12)) > 8192) goto L27;
        Segment r0 = r9.head;
        Intrinsics.e(r0);
        r0.writeTo(r6, (int) r10);
        r9.setSize$okio(r9.size() - r10);
        r8.setSize$okio(r8.size() + r10);
        return;
    L22:
        r12 = r6.pos;
        goto L24
    L15:
        r6 = null;
    L28:
        Segment r13 = r9.head;
        Intrinsics.e(r13);
        long r14 = r13.limit - r13.pos;
        r9.head = r13.pop();
        Segment r15 = r8.head;
        if (r15 != null) goto L31;
        r8.head = r13;
        r13.prev = r13;
        r13.next = r13;
    L32:
        r9.setSize$okio(r9.size() - r14);
        r8.setSize$okio(r8.size() + r14);
        r10 = r10 - r14;
        goto L9
    L31:
        Intrinsics.e(r15);
        Segment r16 = r15.prev;
        Intrinsics.e(r16);
        r16.push(r13).compact();
        goto L32
    L33:
        return;
    L35:
        throw new IllegalArgumentException("source == this".toString());
    L5:
        r1 = false;
        goto L6
    }

    public static /* synthetic */ Buffer commonWrite$default(Buffer r0, ByteString r1, int r2, int r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = r1.size();
    L8:
        Intrinsics.checkNotNullParameter(r0, "<this>");
        Intrinsics.checkNotNullParameter(r1, "byteString");
        r1.write$okio(r0, r2, r3);
        return r0;
    }

    public static final long commonWriteAll(@NotNull Buffer r7, @NotNull Source r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "source");
        long r0 = 0;
    L3:
        long r2 = r8.read(r7, 8192);
        if (r2 == (-1)) goto L6;
        r0 = r0 + r2;
        goto L3
    L6:
        return r0;
    }

    @NotNull
    public static final Buffer commonWriteByte(@NotNull Buffer r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Segment r0 = r4.writableSegment$okio(1);
        byte[] r1 = r0.data;
        int r2 = r0.limit;
        r0.limit = r2 + 1;
        r1[r2] = (byte) r5;
        r4.setSize$okio(r4.size() + 1);
        return r4;
    }

    @NotNull
    public static final Buffer commonWriteDecimalLong(@NotNull Buffer r12, long r13) {
        Intrinsics.checkNotNullParameter(r12, "<this>");
        if (r13 == 0) goto L5;
        boolean r3 = false;
        int r4 = 1;
        if (r13 >= 0) goto L14;
        r13 = -r13;
        if (r13 < 0) goto L11;
        r3 = true;
        goto L14
    L11:
        return r12.writeUtf8("-9223372036854775808");
    L14:
        if (r13 >= 100000000) goto L38;
        if (r13 >= 10000) goto L28;
        if (r13 >= 100) goto L24;
        if (r13 < 10) goto L68;
        r4 = 2;
    L68:
        if (r3 == false) goto L70;
        r4 = r4 + 1;
    L70:
        Segment r5 = r12.writableSegment$okio(r4);
        byte[] r6 = r5.data;
        int r7 = r5.limit + r4;
    L72:
        if (r13 == 0) goto L74;
        long r8 = 10;
        r7 = r7 - 1;
        r6[r7] = getHEX_DIGIT_BYTES()[(int) (r13 % r8)];
        r13 = r13 / r8;
        goto L72
    L74:
        if (r3 == false) goto L76;
        r6[r7 - 1] = (byte) 45;
    L76:
        r5.limit += r4;
        r12.setSize$okio(r12.size() + ((long) r4));
        return r12;
    L24:
        if (r13 >= 1000) goto L26;
        r4 = 3;
        goto L68
    L26:
        r4 = 4;
        goto L68
    L28:
        if (r13 >= 1000000) goto L34;
        if (r13 >= 100000) goto L32;
        r4 = 5;
        goto L68
    L32:
        r4 = 6;
        goto L68
    L34:
        if (r13 >= 10000000) goto L36;
        r4 = 7;
        goto L68
    L36:
        r4 = 8;
        goto L68
    L38:
        if (r13 >= 1000000000000L) goto L50;
        if (r13 >= 10000000000L) goto L46;
        if (r13 >= 1000000000) goto L44;
        r4 = 9;
        goto L68
    L44:
        r4 = 10;
        goto L68
    L46:
        if (r13 >= 100000000000L) goto L48;
        r4 = 11;
        goto L68
    L48:
        r4 = 12;
        goto L68
    L50:
        if (r13 >= 1000000000000000L) goto L59;
        if (r13 >= 10000000000000L) goto L55;
        r4 = 13;
        goto L68
    L55:
        if (r13 >= 100000000000000L) goto L57;
        r4 = 14;
        goto L68
    L57:
        r4 = 15;
        goto L68
    L59:
        if (r13 >= 100000000000000000L) goto L65;
        if (r13 >= 10000000000000000L) goto L63;
        r4 = 16;
        goto L68
    L63:
        r4 = 17;
        goto L68
    L65:
        if (r13 >= 1000000000000000000L) goto L67;
        r4 = 18;
        goto L68
    L67:
        r4 = 19;
        goto L68
    L5:
        return r12.writeByte(48);
    }

    @NotNull
    public static final Buffer commonWriteHexadecimalUnsignedLong(@NotNull Buffer r12, long r13) {
        Intrinsics.checkNotNullParameter(r12, "<this>");
        if (r13 == 0) goto L5;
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
        int r14 = (int) ((((r11 & 63) + ((r11 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        Segment r15 = r12.writableSegment$okio(r14);
        byte[] r16 = r15.data;
        int r17 = r15.limit;
        int r18 = (r17 + r14) - 1;
    L7:
        if (r18 < r17) goto L9;
        r16[r18] = getHEX_DIGIT_BYTES()[(int) (15 & r13)];
        r13 = r13 >>> 4;
        r18 = r18 - 1;
        goto L7
    L9:
        r15.limit += r14;
        r12.setSize$okio(r12.size() + ((long) r14));
        return r12;
    L5:
        return r12.writeByte(48);
    }

    @NotNull
    public static final Buffer commonWriteInt(@NotNull Buffer r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Segment r0 = r5.writableSegment$okio(4);
        byte[] r1 = r0.data;
        int r2 = r0.limit;
        int r3 = r2 + 1;
        r1[r2] = (byte) ((r6 >>> 24) & 255);
        int r4 = r3 + 1;
        r1[r3] = (byte) ((r6 >>> 16) & 255);
        int r7 = r4 + 1;
        r1[r4] = (byte) ((r6 >>> 8) & 255);
        r1[r7] = (byte) (r6 & 255);
        r0.limit = r7 + 1;
        r5.setSize$okio(r5.size() + 4);
        return r5;
    }

    @NotNull
    public static final Buffer commonWriteLong(@NotNull Buffer r9, long r10) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        Segment r1 = r9.writableSegment$okio(8);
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
        int r11 = r8 + 1;
        r2[r8] = (byte) ((r10 >>> 16) & 255);
        int r12 = r11 + 1;
        r2[r11] = (byte) ((r10 >>> 8) & 255);
        r2[r12] = (byte) (r10 & 255);
        r1.limit = r12 + 1;
        r9.setSize$okio(r9.size() + 8);
        return r9;
    }

    @NotNull
    public static final Buffer commonWriteShort(@NotNull Buffer r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Segment r0 = r5.writableSegment$okio(2);
        byte[] r1 = r0.data;
        int r2 = r0.limit;
        int r3 = r2 + 1;
        r1[r2] = (byte) ((r6 >>> 8) & 255);
        r1[r3] = (byte) (r6 & 255);
        r0.limit = r3 + 1;
        r5.setSize$okio(r5.size() + 2);
        return r5;
    }

    @NotNull
    public static final Buffer commonWriteUtf8(@NotNull Buffer r11, @NotNull String r12, int r13, int r14) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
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
        Segment r10 = r11.writableSegment$okio(4);
        byte[] r15 = r10.data;
        int r16 = r10.limit;
        r15[r16] = (byte) ((r9 >> 18) | 240);
        r15[r16 + 1] = (byte) (((r9 >> 12) & 63) | TJ.FLAG_FORCESSE3);
        r15[r16 + 2] = (byte) (((r9 >> 6) & 63) | TJ.FLAG_FORCESSE3);
        r15[r16 + 3] = (byte) ((r9 & 63) | TJ.FLAG_FORCESSE3);
        r10.limit = r16 + 4;
        r11.setSize$okio(r11.size() + 4);
        r13 = r13 + 2;
        goto L16
    L44:
        if (r7 >= 57344) goto L46;
        r8 = true;
    L50:
        r11.writeByte(63);
        r13 = r6;
        goto L16
    L38:
        r7 = 0;
    L51:
        Segment r17 = r11.writableSegment$okio(3);
        byte[] r18 = r17.data;
        int r19 = r17.limit;
        r18[r19] = (byte) ((r5 >> '\f') | 224);
        r18[r19 + 1] = (byte) ((63 & (r5 >> 6)) | TJ.FLAG_FORCESSE3);
        r18[r19 + 2] = (byte) ((r5 & '?') | TJ.FLAG_FORCESSE3);
        r17.limit = r19 + 3;
        long r20 = r11.size();
        long r21 = 3;
    L29:
        r11.setSize$okio(r20 + r21);
        r13 = r13 + 1;
        goto L16
    L28:
        Segment r22 = r11.writableSegment$okio(2);
        byte[] r23 = r22.data;
        int r24 = r22.limit;
        r23[r24] = (byte) ((r5 >> 6) | 192);
        r23[r24 + 1] = (byte) ((r5 & '?') | TJ.FLAG_FORCESSE3);
        r22.limit = r24 + 2;
        r20 = r11.size();
        r21 = 2;
        goto L29
    L19:
        Segment r25 = r11.writableSegment$okio(1);
        byte[] r26 = r25.data;
        int r27 = r25.limit - r13;
        int r28 = Math.min(r14, 8192 - r27);
        int r29 = r13 + 1;
        r26[r13 + r27] = (byte) r5;
    L20:
        r13 = r29;
        if (r13 >= r28) goto L25;
        char r30 = r12.charAt(r13);
        if (r30 >= 128) goto L25;
        r29 = r13 + 1;
        r26[r13 + r27] = (byte) r30;
    L25:
        int r31 = r25.limit;
        int r32 = (r27 + r13) - r31;
        r25.limit = r31 + r32;
        r11.setSize$okio(r11.size() + ((long) r32));
        goto L16
    L52:
        return r11;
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

    @NotNull
    public static final Buffer commonWriteUtf8CodePoint(@NotNull Buffer r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        if (r9 >= 128) goto L6;
        r8.writeByte(r9);
    L22:
        return r8;
    L6:
        if (r9 >= 2048) goto L9;
        Segment r3 = r8.writableSegment$okio(2);
        byte[] r4 = r3.data;
        int r5 = r3.limit;
        r4[r5] = (byte) ((r9 >> 6) | 192);
        r4[r5 + 1] = (byte) ((r9 & 63) | TJ.FLAG_FORCESSE3);
        r3.limit = r5 + 2;
        long r0 = r8.size();
        long r2 = 2;
    L8:
        r8.setSize$okio(r0 + r2);
        goto L22
    L9:
        boolean r6 = false;
        if (55296 <= r9) goto L12;
    L14:
        if (r6 == false) goto L17;
        r8.writeByte(63);
        goto L22
    L17:
        if (r9 >= 65536) goto L20;
        Segment r7 = r8.writableSegment$okio(3);
        byte[] r10 = r7.data;
        int r11 = r7.limit;
        r10[r11] = (byte) ((r9 >> 12) | 224);
        r10[r11 + 1] = (byte) (((r9 >> 6) & 63) | TJ.FLAG_FORCESSE3);
        r10[r11 + 2] = (byte) ((r9 & 63) | TJ.FLAG_FORCESSE3);
        r7.limit = r11 + 3;
        r0 = r8.size();
        r2 = 3;
        goto L8
    L20:
        if (r9 > 1114111) goto L24;
        Segment r12 = r8.writableSegment$okio(4);
        byte[] r13 = r12.data;
        int r14 = r12.limit;
        r13[r14] = (byte) ((r9 >> 18) | 240);
        r13[r14 + 1] = (byte) (((r9 >> 12) & 63) | TJ.FLAG_FORCESSE3);
        r13[r14 + 2] = (byte) (((r9 >> 6) & 63) | TJ.FLAG_FORCESSE3);
        r13[r14 + 3] = (byte) ((r9 & 63) | TJ.FLAG_FORCESSE3);
        r12.limit = r14 + 4;
        r0 = r8.size();
        r2 = 4;
        goto L8
    L24:
        throw new IllegalArgumentException("Unexpected code point: 0x" + _UtilKt.toHexString(r9));
    L12:
        if (r9 >= 57344) goto L14;
        r6 = true;
        goto L14
    }

    @NotNull
    public static final byte[] getHEX_DIGIT_BYTES() {
        return HEX_DIGIT_BYTES;
    }

    public static /* synthetic */ void getHEX_DIGIT_BYTES$annotations() {
    }

    public static final boolean rangeEquals(@NotNull Segment r5, int r6, @NotNull byte[] r7, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r5, "segment");
        Intrinsics.checkNotNullParameter(r7, "bytes");
        int r0 = r5.limit;
        byte[] r1 = r5.data;
    L3:
        if (r8 >= r9) goto L11;
        if (r6 != r0) goto L7;
        r5 = r5.next;
        Intrinsics.e(r5);
        byte[] r10 = r5.data;
        int r2 = r5.pos;
        r1 = r10;
        r6 = r2;
        r0 = r5.limit;
    L7:
        if (r1[r6] != r7[r8]) goto L8;
        r6 = r6 + 1;
        r8 = r8 + 1;
        goto L3
    L8:
        return false;
    L11:
        return true;
    }

    @NotNull
    public static final String readUtf8Line(@NotNull Buffer r6, long r7) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        long r0 = 1;
        if (r7 <= 0) goto L7;
        long r2 = r7 - 1;
        if (r6.getByte(r2) != ((byte) 13)) goto L7;
        String r8 = r6.readUtf8(r2);
        r0 = 2;
    L8:
        r6.skip(r0);
        return r8;
    L7:
        r8 = r6.readUtf8(r7);
        goto L8
    }

    public static final <T> T seek(@NotNull Buffer r5, long r6, @NotNull Function2<? super Segment, ? super Long, ? extends T> r8) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r8, "lambda");
        Segment r0 = r5.head;
        if (r0 != null) goto L7;
        return r8.invoke(null, -1L);
    L7:
        if ((r5.size() - r6) >= r6) goto L14;
        long r1 = r5.size();
    L10:
        if (r1 <= r6) goto L13;
        r0 = r0.prev;
        Intrinsics.e(r0);
        r1 = r1 - ((long) (r0.limit - r0.pos));
        goto L10
    L13:
        return r8.invoke(r0, Long.valueOf(r1));
    L14:
        long r2 = 0;
    L15:
        long r3 = ((long) (r0.limit - r0.pos)) + r2;
        if (r3 > r6) goto L19;
        r0 = r0.next;
        Intrinsics.e(r0);
        r2 = r3;
        goto L15
    L19:
        return r8.invoke(r0, Long.valueOf(r2));
    }

    public static final int selectPrefix(@NotNull Buffer r17, @NotNull Options r18, boolean r19) {
        Intrinsics.checkNotNullParameter(r17, "<this>");
        Intrinsics.checkNotNullParameter(r18, "options");
        Segment r0 = r17.head;
        if (r0 != null) goto L8;
        if (r19 == true) goto L57;
        return -1;
    L57:
        return -2;
    L8:
        byte[] r4 = r0.data;
        int r5 = r0.pos;
        int r6 = r0.limit;
        int[] r2 = r18.getTrie$okio();
        Segment r9 = r0;
        int r8 = 0;
        int r10 = -1;
    L9:
        int r11 = r8 + 1;
        int r12 = r2[r8];
        int r13 = r11 + 1;
        int r14 = r2[r11];
        if (r14 == (-1)) goto L12;
        r10 = r14;
    L12:
        if (r9 == null) goto L28;
        if (r12 >= 0) goto L36;
        int r15 = r13 + (r12 * (-1));
    L17:
        int r16 = r5 + 1;
        int r110 = r13 + 1;
        if ((r4[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != r2[r13]) goto L19;
        if (r110 != r15) goto L22;
        boolean r7 = true;
    L23:
        if (r16 != r6) goto L32;
        Intrinsics.e(r9);
        Segment r20 = r9.next;
        Intrinsics.e(r20);
        int r21 = r20.pos;
        byte[] r22 = r20.data;
        int r23 = r20.limit;
        if (r20 != r0) goto L31;
        if (r7 == false) goto L28;
        r4 = r22;
        Segment r24 = null;
    L33:
        if (r7 == true) goto L34;
        r5 = r21;
        r6 = r23;
        r13 = r110;
        r9 = r24;
        goto L17
    L34:
        int r25 = r2[r110];
        int r111 = r21;
        r6 = r23;
        r9 = r24;
    L46:
        if (r25 >= 0) goto L47;
        r8 = -r25;
        r5 = r111;
        goto L9
    L47:
        return r25;
    L31:
        r24 = r20;
        r4 = r22;
        goto L33
    L32:
        Segment r112 = r9;
        r23 = r6;
        r21 = r16;
        r24 = r112;
        goto L33
    L22:
        r7 = false;
        goto L23
    L19:
        return r10;
    L36:
        r111 = r5 + 1;
        int r26 = r4[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r113 = r13 + r12;
    L37:
        if (r13 == r113) goto L38;
        if (r26 == r2[r13]) goto L41;
        r13 = r13 + 1;
        goto L37
    L41:
        r25 = r2[r13 + r12];
        if (r111 != r6) goto L46;
        r9 = r9.next;
        Intrinsics.e(r9);
        int r27 = r9.pos;
        r111 = r27;
        r4 = r9.data;
        r6 = r9.limit;
        if (r9 != r0) goto L46;
        r9 = null;
        goto L46
    L38:
        return r10;
    L28:
        if (r19 == false) goto L30;
        return -2;
    L30:
        return r10;
    }

    public static /* synthetic */ int selectPrefix$default(Buffer r0, Options r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return selectPrefix(r0, r1, r2);
    }
}
