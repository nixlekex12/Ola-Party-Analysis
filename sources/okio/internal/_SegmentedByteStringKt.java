package okio.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.j;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import okio.Segment;
import okio.SegmentedByteString;
import okio._UtilKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class _SegmentedByteStringKt {
    public static final int binarySearch(@NotNull int[] r2, int r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r6 = r5 - 1;
    L3:
        if (r4 > r6) goto L11;
        int r0 = (r4 + r6) >>> 1;
        int r1 = r2[r0];
        if (r1 < r3) goto L6;
        if (r1 <= r3) goto L9;
        r6 = r0 - 1;
        goto L3
    L9:
        return r0;
    L6:
        r4 = r0 + 1;
        goto L3
    L11:
        return (-r4) - 1;
    }

    public static final void commonCopyInto(@NotNull SegmentedByteString r11, int r12, @NotNull byte[] r13, int r14, int r15) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Intrinsics.checkNotNullParameter(r13, "target");
        long r9 = r15;
        _UtilKt.checkOffsetAndCount(r11.size(), r12, r9);
        _UtilKt.checkOffsetAndCount(r13.length, r14, r9);
        int r16 = r15 + r12;
        int r0 = segment(r11, r12);
    L3:
        if (r12 >= r16) goto L8;
        if (r0 != 0) goto L6;
        int r1 = 0;
    L7:
        int r2 = r11.getDirectory$okio()[r0] - r1;
        int r3 = r11.getDirectory$okio()[r11.getSegments$okio().length + r0];
        int r4 = Math.min(r16, r2 + r1) - r12;
        int r5 = r3 + (r12 - r1);
        j.g(r11.getSegments$okio()[r0], r13, r14, r5, r5 + r4);
        r14 = r14 + r4;
        r12 = r12 + r4;
        r0 = r0 + 1;
        goto L3
    L6:
        r1 = r11.getDirectory$okio()[r0 - 1];
        goto L7
    }

    public static final boolean commonEquals(@NotNull SegmentedByteString r4, @Nullable Object r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (r5 != r4) goto L6;
        return true;
    L6:
        if ((r5 instanceof ByteString) == false) goto L12;
        ByteString r6 = (ByteString) r5;
        if (r6.size() != r4.size()) goto L12;
        if (r4.rangeEquals(0, r6, 0, r4.size()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public static final int commonGetSize(@NotNull SegmentedByteString r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r1.getDirectory$okio()[r1.getSegments$okio().length - 1];
    }

    public static final int commonHashCode(@NotNull SegmentedByteString r8) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        int r0 = r8.getHashCode$okio();
        if (r0 == 0) goto L5;
        return r0;
    L5:
        int r1 = r8.getSegments$okio().length;
        int r2 = 0;
        int r3 = 0;
        int r4 = 1;
    L6:
        if (r2 >= r1) goto L11;
        int r5 = r8.getDirectory$okio()[r1 + r2];
        int r6 = r8.getDirectory$okio()[r2];
        byte[] r7 = r8.getSegments$okio()[r2];
        int r9 = (r6 - r3) + r5;
    L8:
        if (r5 >= r9) goto L10;
        r4 = (r4 * 31) + r7[r5];
        r5 = r5 + 1;
        goto L8
    L10:
        r2 = r2 + 1;
        r3 = r6;
        goto L6
    L11:
        r8.setHashCode$okio(r4);
        return r4;
    }

    public static final byte commonInternalGet(@NotNull SegmentedByteString r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        _UtilKt.checkOffsetAndCount(r7.getDirectory$okio()[r7.getSegments$okio().length - 1], r8, 1);
        int r0 = segment(r7, r8);
        if (r0 != 0) goto L5;
        int r1 = 0;
    L7:
        return r7.getSegments$okio()[r0][(r8 - r1) + r7.getDirectory$okio()[r7.getSegments$okio().length + r0]];
    L5:
        r1 = r7.getDirectory$okio()[r0 - 1];
        goto L7
    }

    public static final boolean commonRangeEquals(@NotNull SegmentedByteString r6, int r7, @NotNull ByteString r8, int r9, int r10) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r8, "other");
        if (r7 >= 0) goto L5;
    L18:
        return false;
    L5:
        if (r7 > (r6.size() - r10)) goto L18;
        int r11 = r10 + r7;
        int r1 = segment(r6, r7);
    L8:
        if (r7 >= r11) goto L16;
        if (r1 != 0) goto L11;
        int r2 = 0;
    L12:
        int r3 = r6.getDirectory$okio()[r1] - r2;
        int r4 = r6.getDirectory$okio()[r6.getSegments$okio().length + r1];
        int r5 = Math.min(r11, r3 + r2) - r7;
        if (r8.rangeEquals(r9, r6.getSegments$okio()[r1], r4 + (r7 - r2), r5) == false) goto L14;
        r9 = r9 + r5;
        r7 = r7 + r5;
        r1 = r1 + 1;
        goto L8
    L14:
        return false;
    L11:
        r2 = r6.getDirectory$okio()[r1 - 1];
        goto L12
    L16:
        return true;
    }

    public static final boolean commonRangeEquals(@NotNull SegmentedByteString r6, int r7, @NotNull byte[] r8, int r9, int r10) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r8, "other");
        if (r7 >= 0) goto L5;
    L21:
        return false;
    L5:
        if (r7 > (r6.size() - r10)) goto L21;
        if (r9 < 0) goto L21;
        if (r9 > (r8.length - r10)) goto L21;
        int r11 = r10 + r7;
        int r1 = segment(r6, r7);
    L11:
        if (r7 >= r11) goto L19;
        if (r1 != 0) goto L14;
        int r2 = 0;
    L15:
        int r3 = r6.getDirectory$okio()[r1] - r2;
        int r4 = r6.getDirectory$okio()[r6.getSegments$okio().length + r1];
        int r5 = Math.min(r11, r3 + r2) - r7;
        if (_UtilKt.arrayRangeEquals(r6.getSegments$okio()[r1], r4 + (r7 - r2), r8, r9, r5) == false) goto L17;
        r9 = r9 + r5;
        r7 = r7 + r5;
        r1 = r1 + 1;
        goto L11
    L17:
        return false;
    L14:
        r2 = r6.getDirectory$okio()[r1 - 1];
        goto L15
    L19:
        return true;
    }

    @NotNull
    public static final ByteString commonSubstring(@NotNull SegmentedByteString r11, int r12, int r13) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        int r14 = _UtilKt.resolveDefaultParameter(r11, r13);
        int r0 = 0;
        if (r12 < 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L41;
        if (r14 > r11.size()) goto L10;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L39;
        int r4 = r14 - r12;
        if (r4 < 0) goto L16;
        boolean r5 = true;
    L17:
        if (r5 == false) goto L37;
        if (r12 == 0) goto L20;
    L22:
        if (r12 == r14) goto L24;
        int r6 = segment(r11, r12);
        int r15 = segment(r11, r14 - 1);
        byte[][] r7 = (byte[][]) j.m(r11.getSegments$okio(), r6, r15 + 1);
        int[] r8 = new int[r7.length * 2];
        if (r6 > r15) goto L31;
        int r9 = r6;
        int r10 = 0;
    L28:
        r8[r10] = Math.min(r11.getDirectory$okio()[r9] - r12, r4);
        int r16 = r10 + 1;
        r8[r10 + r7.length] = r11.getDirectory$okio()[r11.getSegments$okio().length + r9];
        if (r9 == r15) goto L31;
        r9 = r9 + 1;
        r10 = r16;
    L31:
        if (r6 == 0) goto L34;
        r0 = r11.getDirectory$okio()[r6 - 1];
    L34:
        int r17 = r7.length;
        r8[r17] = r8[r17] + (r12 - r0);
        return new SegmentedByteString(r7, r8);
    L24:
        return ByteString.EMPTY;
    L20:
        if (r14 != r11.size()) goto L22;
        return r11;
    L37:
        throw new IllegalArgumentException(("endIndex=" + r14 + " < beginIndex=" + r12).toString());
    L16:
        r5 = false;
        goto L17
    L39:
        throw new IllegalArgumentException(("endIndex=" + r14 + " > length(" + r11.size() + ')').toString());
    L10:
        r3 = false;
        goto L12
    L41:
        throw new IllegalArgumentException(("beginIndex=" + r12 + " < 0").toString());
    L5:
        r2 = false;
        goto L6
    }

    @NotNull
    public static final byte[] commonToByteArray(@NotNull SegmentedByteString r9) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        byte[] r0 = new byte[r9.size()];
        int r1 = r9.getSegments$okio().length;
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r2 >= r1) goto L5;
        int r5 = r9.getDirectory$okio()[r1 + r2];
        int r6 = r9.getDirectory$okio()[r2];
        int r7 = r6 - r3;
        j.g(r9.getSegments$okio()[r2], r0, r4, r5, r5 + r7);
        r4 = r4 + r7;
        r2 = r2 + 1;
        r3 = r6;
        goto L3
    L5:
        return r0;
    }

    public static final void commonWrite(@NotNull SegmentedByteString r11, @NotNull Buffer r12, int r13, int r14) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Intrinsics.checkNotNullParameter(r12, "buffer");
        int r0 = r13 + r14;
        int r1 = segment(r11, r13);
    L3:
        if (r13 >= r0) goto L12;
        if (r1 != 0) goto L6;
        int r2 = 0;
    L7:
        int r3 = r11.getDirectory$okio()[r1] - r2;
        int r4 = r11.getDirectory$okio()[r11.getSegments$okio().length + r1];
        int r5 = Math.min(r0, r3 + r2) - r13;
        int r7 = r4 + (r13 - r2);
        Segment r6 = new Segment(r11.getSegments$okio()[r1], r7, r7 + r5, true, false);
        Segment r8 = r12.head;
        if (r8 != null) goto L10;
        r6.prev = r6;
        r6.next = r6;
        r12.head = r6;
    L11:
        r13 = r13 + r5;
        r1 = r1 + 1;
        goto L3
    L10:
        Intrinsics.e(r8);
        Segment r9 = r8.prev;
        Intrinsics.e(r9);
        r9.push(r6);
        goto L11
    L6:
        r2 = r11.getDirectory$okio()[r1 - 1];
        goto L7
    L12:
        r12.setSize$okio(r12.size() + ((long) r14));
    }

    private static final void forEachSegment(SegmentedByteString r5, int r6, int r7, n<? super byte[], ? super Integer, ? super Integer, Unit> r8) {
        int r0 = segment(r5, r6);
    L3:
        if (r6 >= r7) goto L8;
        if (r0 != 0) goto L6;
        int r1 = 0;
    L7:
        int r2 = r5.getDirectory$okio()[r0] - r1;
        int r3 = r5.getDirectory$okio()[r5.getSegments$okio().length + r0];
        int r4 = Math.min(r7, r2 + r1) - r6;
        r8.invoke(r5.getSegments$okio()[r0], Integer.valueOf(r3 + (r6 - r1)), Integer.valueOf(r4));
        r6 = r6 + r4;
        r0 = r0 + 1;
        goto L3
    L6:
        r1 = r5.getDirectory$okio()[r0 - 1];
        goto L7
    }

    public static final void forEachSegment(@NotNull SegmentedByteString r6, @NotNull n<? super byte[], ? super Integer, ? super Integer, Unit> r7) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r7, "action");
        int r0 = r6.getSegments$okio().length;
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L5;
        int r3 = r6.getDirectory$okio()[r0 + r1];
        int r4 = r6.getDirectory$okio()[r1];
        r7.invoke(r6.getSegments$okio()[r1], Integer.valueOf(r3), Integer.valueOf(r4 - r2));
        r1 = r1 + 1;
        r2 = r4;
        goto L3
    }

    public static final int segment(@NotNull SegmentedByteString r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r4 = binarySearch(r2.getDirectory$okio(), r3 + 1, 0, r2.getSegments$okio().length);
        if (r4 < 0) goto L6;
        return r4;
    L6:
        return ~r4;
    }
}
