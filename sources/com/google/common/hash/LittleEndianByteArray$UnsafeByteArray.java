package com.google.common.hash;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
abstract enum LittleEndianByteArray$UnsafeByteArray extends Enum<LittleEndianByteArray$UnsafeByteArray> {
    private static final /* synthetic */ LittleEndianByteArray$UnsafeByteArray[] $VALUES = null;
    private static final int BYTE_ARRAY_BASE_OFFSET = 0;
    public static final LittleEndianByteArray$UnsafeByteArray UNSAFE_BIG_ENDIAN = null;
    public static final LittleEndianByteArray$UnsafeByteArray UNSAFE_LITTLE_ENDIAN = null;
    private static final Unsafe theUnsafe = null;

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

    private static /* synthetic */ LittleEndianByteArray$UnsafeByteArray[] $values() {
        return new LittleEndianByteArray$UnsafeByteArray[]{UNSAFE_LITTLE_ENDIAN, UNSAFE_BIG_ENDIAN};
    }

    static {
        final String r2 = "UNSAFE_LITTLE_ENDIAN";
        final int r3 = 0;
        UNSAFE_LITTLE_ENDIAN = new AnonymousClass1(r2, r3);
        final String r4 = "UNSAFE_BIG_ENDIAN";
        final int r5 = 1;
        UNSAFE_BIG_ENDIAN = new AnonymousClass2(r4, r5);
        $VALUES = $values();
        Unsafe r1 = getUnsafe();
        theUnsafe = r1;
        BYTE_ARRAY_BASE_OFFSET = r1.arrayBaseOffset(byte[].class);
        if (r1.arrayIndexScale(byte[].class) != 1) goto L6;
        return;
    L6:
        throw new AssertionError();
    }

    private LittleEndianByteArray$UnsafeByteArray(String r1, int r2) {
        super(r1, r2);
    }

    /* synthetic */ LittleEndianByteArray$UnsafeByteArray(String r1, int r2, i r3) {
        this(r1, r2);
    }

    static /* synthetic */ int access$100() {
        return BYTE_ARRAY_BASE_OFFSET;
    }

    static /* synthetic */ Unsafe access$200() {
        return theUnsafe;
    }

    private static Unsafe getUnsafe() {
        return Unsafe.getUnsafe();
    L4:
        return (Unsafe) AccessController.doPrivileged(new a());
    L6:
        e = move-exception;
        throw new RuntimeException("Could not initialize intrinsics", e.getCause());
    }

    public static LittleEndianByteArray$UnsafeByteArray valueOf(String r1) {
        return (LittleEndianByteArray$UnsafeByteArray) Enum.valueOf(LittleEndianByteArray$UnsafeByteArray.class, r1);
    }

    public static LittleEndianByteArray$UnsafeByteArray[] values() {
        return (LittleEndianByteArray$UnsafeByteArray[]) $VALUES.clone();
    }

    public abstract /* synthetic */ long getLongLittleEndian(byte[] r1, int r2);

    public abstract /* synthetic */ void putLongLittleEndian(byte[] r1, int r2, long r3);
}
