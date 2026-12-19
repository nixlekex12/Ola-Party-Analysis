package org.msgpack.core.buffer;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
class DirectBufferAccess {
    static Constructor byteBufferConstructor;
    static DirectBufferConstructorType directBufferConstructorType;
    static Class<?> directByteBufferClass;
    static Method mClean;
    static Method mCleaner;
    static Method mGetAddress;
    static Method memoryBlockWrapFromJni;

    /* JADX INFO: renamed from: org.msgpack.core.buffer.DirectBufferAccess$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$msgpack$core$buffer$DirectBufferAccess$DirectBufferConstructorType = null;

        static {
            int[] r0 = new int[DirectBufferConstructorType.values().length];
            $SwitchMap$org$msgpack$core$buffer$DirectBufferAccess$DirectBufferConstructorType = r0;
            r0[DirectBufferConstructorType.ARGS_LONG_INT_REF.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$org$msgpack$core$buffer$DirectBufferAccess$DirectBufferConstructorType[DirectBufferConstructorType.ARGS_LONG_INT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$org$msgpack$core$buffer$DirectBufferAccess$DirectBufferConstructorType[DirectBufferConstructorType.ARGS_INT_INT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$org$msgpack$core$buffer$DirectBufferAccess$DirectBufferConstructorType[DirectBufferConstructorType.ARGS_MB_INT_INT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    static final enum DirectBufferConstructorType extends Enum<DirectBufferConstructorType> {
        private static final /* synthetic */ DirectBufferConstructorType[] $VALUES = null;
        public static final DirectBufferConstructorType ARGS_INT_INT = null;
        public static final DirectBufferConstructorType ARGS_LONG_INT = null;
        public static final DirectBufferConstructorType ARGS_LONG_INT_REF = null;
        public static final DirectBufferConstructorType ARGS_MB_INT_INT = null;

        static {
            DirectBufferConstructorType r0 = new DirectBufferConstructorType("ARGS_LONG_INT_REF", 0);
            ARGS_LONG_INT_REF = r0;
            DirectBufferConstructorType r1 = new DirectBufferConstructorType("ARGS_LONG_INT", 1);
            ARGS_LONG_INT = r1;
            DirectBufferConstructorType r3 = new DirectBufferConstructorType("ARGS_INT_INT", 2);
            ARGS_INT_INT = r3;
            DirectBufferConstructorType r5 = new DirectBufferConstructorType("ARGS_MB_INT_INT", 3);
            ARGS_MB_INT_INT = r5;
            $VALUES = new DirectBufferConstructorType[]{r0, r1, r3, r5};
        }

        private DirectBufferConstructorType(String r1, int r2) {
            super(r1, r2);
        }

        public static DirectBufferConstructorType valueOf(String r1) {
            return (DirectBufferConstructorType) Enum.valueOf(DirectBufferConstructorType.class, r1);
        }

        public static DirectBufferConstructorType[] values() {
            return (DirectBufferConstructorType[]) $VALUES.clone();
        }
    }

    static {
        Class<?> r0 = ClassLoader.getSystemClassLoader().loadClass("java.nio.DirectByteBuffer");     // Catch: Exception -> L17
        directByteBufferClass = r0;     // Catch: Exception -> L17
        Method r1 = null;
        Constructor<?> r2 = r0.getDeclaredConstructor(new Class[]{Long.TYPE, Integer.TYPE, Object.class});     // Catch: NoSuchMethodException -> L6 Exception -> L17
        DirectBufferConstructorType r3 = DirectBufferConstructorType.ARGS_LONG_INT_REF;     // Catch: NoSuchMethodException -> L6 Exception -> L17
    L11:
        byteBufferConstructor = r2;     // Catch: Exception -> L17
        directBufferConstructorType = r3;     // Catch: Exception -> L17
        memoryBlockWrapFromJni = r1;     // Catch: Exception -> L17
        if (r2 == null) goto L16;
        r2.setAccessible(true);     // Catch: Exception -> L17
        Method r4 = directByteBufferClass.getDeclaredMethod("address", new Class[0]);     // Catch: Exception -> L17
        mGetAddress = r4;     // Catch: Exception -> L17
        r4.setAccessible(true);     // Catch: Exception -> L17
        Method r5 = directByteBufferClass.getDeclaredMethod("cleaner", new Class[0]);     // Catch: Exception -> L17
        mCleaner = r5;     // Catch: Exception -> L17
        r5.setAccessible(true);     // Catch: Exception -> L17
        Method r6 = mCleaner.getReturnType().getDeclaredMethod("clean", new Class[0]);     // Catch: Exception -> L17
        mClean = r6;     // Catch: Exception -> L17
        r6.setAccessible(true);     // Catch: Exception -> L17
        return;
    L16:
        throw new RuntimeException("Constructor of DirectByteBuffer is not found");     // Catch: Exception -> L17
    L6:
        r2 = directByteBufferClass.getDeclaredConstructor(new Class[]{Long.TYPE, Integer.TYPE});     // Catch: NoSuchMethodException -> L8 Exception -> L17
        r3 = DirectBufferConstructorType.ARGS_LONG_INT;     // Catch: NoSuchMethodException -> L8 Exception -> L17
    L8:
        Class<?> r7 = directByteBufferClass;     // Catch: NoSuchMethodException -> L10 Exception -> L17
        Class<?> r8 = Integer.TYPE;     // Catch: NoSuchMethodException -> L10 Exception -> L17
        r2 = r7.getDeclaredConstructor(new Class[]{r8, r8});     // Catch: NoSuchMethodException -> L10 Exception -> L17
        r3 = DirectBufferConstructorType.ARGS_INT_INT;     // Catch: NoSuchMethodException -> L10 Exception -> L17
    L10:
        Class<?> r9 = Class.forName("java.nio.MemoryBlock");     // Catch: Exception -> L17
        Class<?> r10 = Integer.TYPE;     // Catch: Exception -> L17
        r1 = r9.getDeclaredMethod("wrapFromJni", new Class[]{r10, Long.TYPE});     // Catch: Exception -> L17
        r1.setAccessible(true);     // Catch: Exception -> L17
        r2 = directByteBufferClass.getDeclaredConstructor(new Class[]{r9, r10, r10});     // Catch: Exception -> L17
        r3 = DirectBufferConstructorType.ARGS_MB_INT_INT;     // Catch: Exception -> L17
    L17:
        e = move-exception;
        throw new RuntimeException(e);
    }

    private DirectBufferAccess() {
    }

    static void clean(Object r3) {
        Object r4 = mCleaner.invoke(r3, new Object[0]);     // Catch: Throwable -> L4
        mClean.invoke(r4, new Object[0]);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        throw new RuntimeException(th);
    }

    static long getAddress(Object r2) {
        return ((Long) mGetAddress.invoke(r2, new Object[0])).longValue();
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    static boolean isDirectByteBufferInstance(Object r1) {
        return directByteBufferClass.isInstance(r1);
    }

    static ByteBuffer newByteBuffer(long r9, int r11, int r12, ByteBuffer r13) {
        int r0 = AnonymousClass1.$SwitchMap$org$msgpack$core$buffer$DirectBufferAccess$DirectBufferConstructorType[directBufferConstructorType.ordinal()];     // Catch: Throwable -> L18
        if (r0 == 1) goto L17;
        if (r0 == 2) goto L15;
        if (r0 == 3) goto L13;
        if (r0 != 4) goto L11;
        return (ByteBuffer) byteBufferConstructor.newInstance(new Object[]{memoryBlockWrapFromJni.invoke(null, new Object[]{Long.valueOf(r9 + ((long) r11)), Integer.valueOf(r12)}), Integer.valueOf(r12), 0});
    L11:
        throw new IllegalStateException("Unexpected value");     // Catch: Throwable -> L18
    L13:
        return (ByteBuffer) byteBufferConstructor.newInstance(new Object[]{Integer.valueOf(((int) r9) + r11), Integer.valueOf(r12)});
    L15:
        return (ByteBuffer) byteBufferConstructor.newInstance(new Object[]{Long.valueOf(r9 + ((long) r11)), Integer.valueOf(r12)});
    L17:
        return (ByteBuffer) byteBufferConstructor.newInstance(new Object[]{Long.valueOf(r9 + ((long) r11)), Integer.valueOf(r12), r13});
    L18:
        th = move-exception;
        throw new RuntimeException(th);
    }
}
