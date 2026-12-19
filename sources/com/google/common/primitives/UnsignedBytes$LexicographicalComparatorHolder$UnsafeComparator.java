package com.google.common.primitives;

import com.google.common.annotations.VisibleForTesting;
import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.Comparator;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final enum UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator extends Enum<UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator> implements Comparator<byte[]> {
    private static final /* synthetic */ UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator[] $VALUES = null;
    static final boolean BIG_ENDIAN = false;
    static final int BYTE_ARRAY_BASE_OFFSET = 0;
    public static final UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator INSTANCE = null;
    static final Unsafe theUnsafe = null;

    class a implements PrivilegedExceptionAction<Unsafe> {
        a() {
        }

        public Unsafe a() throws Exception {
            Field[] r1 = Unsafe.class.getDeclaredFields();
            int r2 = r1.length;
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L10;
            Field r4 = r1[r3];
            r4.setAccessible(true);
            Object r5 = r4.get(null);
            if (Unsafe.class.isInstance(r5) == true) goto L7;
            r3 = r3 + 1;
            goto L3
        L7:
            return (Unsafe) Unsafe.class.cast(r5);
        L10:
            throw new NoSuchFieldError("the Unsafe");
        }

        @Override // java.security.PrivilegedExceptionAction
        public /* bridge */ /* synthetic */ Unsafe run() throws Exception {
            return a();
        }
    }

    private static /* synthetic */ UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator[] $values() {
        return new UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator[]{INSTANCE};
    }

    static {
        INSTANCE = new UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator("INSTANCE", 0);
        $VALUES = $values();
        BIG_ENDIAN = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);
        Unsafe r1 = getUnsafe();
        theUnsafe = r1;
        int r2 = r1.arrayBaseOffset(byte[].class);
        BYTE_ARRAY_BASE_OFFSET = r2;
        if ("64".equals(System.getProperty("sun.arch.data.model")) == false) goto L10;
        if ((r2 % 8) != 0) goto L10;
        if (r1.arrayIndexScale(byte[].class) != 1) goto L10;
        return;
    L10:
        throw new Error();
    }

    private UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator(String r1, int r2) {
        super(r1, r2);
    }

    private static Unsafe getUnsafe() {
        return Unsafe.getUnsafe();
    L4:
        return (Unsafe) AccessController.doPrivileged(new a());
    L6:
        e = move-exception;
        throw new RuntimeException("Could not initialize intrinsics", e.getCause());
    }

    public static UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator valueOf(String r1) {
        return (UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator) Enum.valueOf(UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator.class, r1);
    }

    public static UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator[] values() {
        return (UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator[]) $VALUES.clone();
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(byte[] r1, byte[] r2) {
        return compare2(r1, r2);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(byte[] r12, byte[] r13) {
        int r0 = Math.min(r12.length, r13.length);
        int r1 = r0 & (-8);
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L13;
        Unsafe r3 = theUnsafe;
        int r4 = BYTE_ARRAY_BASE_OFFSET;
        long r7 = r2;
        long r5 = r3.getLong(r12, ((long) r4) + r7);
        long r6 = r3.getLong(r13, ((long) r4) + r7);
        if (r5 != r6) goto L7;
        r2 = r2 + 8;
        goto L3
    L7:
        if (BIG_ENDIAN == true) goto L9;
        int r14 = Long.numberOfTrailingZeros(r5 ^ r6) & (-8);
        return ((int) ((r5 >>> r14) & 255)) - ((int) ((r6 >>> r14) & 255));
    L9:
        return UnsignedLongs.a(r5, r6);
    L13:
        if (r2 >= r0) goto L19;
        int r8 = f.b(r12[r2], r13[r2]);
        if (r8 != 0) goto L16;
        r2 = r2 + 1;
        goto L13
    L16:
        return r8;
    L19:
        return r12.length - r13.length;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "UnsignedBytes.lexicographicalComparator() (sun.misc.Unsafe version)";
    }
}
