package com.google.protobuf;

import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class x {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    public static final byte[] EMPTY_BYTE_ARRAY = null;
    public static final ByteBuffer EMPTY_BYTE_BUFFER = null;
    public static final com.google.protobuf.i EMPTY_CODED_INPUT_STREAM = null;
    static final Charset ISO_8859_1 = null;
    static final Charset US_ASCII = null;
    static final Charset UTF_8 = null;

    public interface a extends i<Boolean> {
        void addBoolean(boolean r1);

        boolean getBoolean(int r1);

        @Override // com.google.protobuf.x.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.x.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.x.i
        a mutableCopyWithCapacity(int r1);

        @Override // com.google.protobuf.x.i
        /* synthetic */ i mutableCopyWithCapacity(int r1);

        boolean setBoolean(int r1, boolean r2);
    }

    public interface b extends i<Double> {
        void addDouble(double r1);

        double getDouble(int r1);

        @Override // com.google.protobuf.x.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.x.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.x.i
        b mutableCopyWithCapacity(int r1);

        @Override // com.google.protobuf.x.i
        /* synthetic */ i mutableCopyWithCapacity(int r1);

        double setDouble(int r1, double r2);
    }

    public interface c {
        int getNumber();
    }

    public interface d<T extends c> {
        T findValueByNumber(int r1);
    }

    public interface e {
        boolean isInRange(int r1);
    }

    public interface f extends i<Float> {
        void addFloat(float r1);

        float getFloat(int r1);

        @Override // com.google.protobuf.x.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.x.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.x.i
        f mutableCopyWithCapacity(int r1);

        @Override // com.google.protobuf.x.i
        /* synthetic */ i mutableCopyWithCapacity(int r1);

        float setFloat(int r1, float r2);
    }

    public interface g extends i<Integer> {
        void addInt(int r1);

        int getInt(int r1);

        @Override // com.google.protobuf.x.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.x.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.x.i
        g mutableCopyWithCapacity(int r1);

        @Override // com.google.protobuf.x.i
        /* synthetic */ i mutableCopyWithCapacity(int r1);

        int setInt(int r1, int r2);
    }

    public interface h extends i<Long> {
        void addLong(long r1);

        long getLong(int r1);

        @Override // com.google.protobuf.x.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.x.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.x.i
        h mutableCopyWithCapacity(int r1);

        @Override // com.google.protobuf.x.i
        /* synthetic */ i mutableCopyWithCapacity(int r1);

        long setLong(int r1, long r2);
    }

    public interface i<E> extends List<E>, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        i<E> mutableCopyWithCapacity(int r1);
    }

    static {
        US_ASCII = Charset.forName("US-ASCII");
        UTF_8 = Charset.forName("UTF-8");
        ISO_8859_1 = Charset.forName("ISO-8859-1");
        byte[] r0 = new byte[0];
        EMPTY_BYTE_ARRAY = r0;
        EMPTY_BYTE_BUFFER = ByteBuffer.wrap(r0);
        EMPTY_CODED_INPUT_STREAM = com.google.protobuf.i.newInstance(r0);
    }

    private x() {
    }

    public static byte[] byteArrayDefaultValue(String r1) {
        return r1.getBytes(ISO_8859_1);
    }

    public static ByteBuffer byteBufferDefaultValue(String r0) {
        return ByteBuffer.wrap(byteArrayDefaultValue(r0));
    }

    public static ByteString bytesDefaultValue(String r1) {
        return ByteString.copyFrom(r1.getBytes(ISO_8859_1));
    }

    static <T> T checkNotNull(T r0) {
        r0.getClass();
        return r0;
    }

    static <T> T checkNotNull(T r0, String r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(r1);
    }

    public static ByteBuffer copyByteBuffer(ByteBuffer r1) {
        ByteBuffer r2 = r1.duplicate();
        r2.clear();
        ByteBuffer r0 = ByteBuffer.allocate(r2.capacity());
        r0.put(r2);
        r0.clear();
        return r0;
    }

    public static boolean equals(List<byte[]> r4, List<byte[]> r5) {
        if (r4.size() == r5.size()) goto L5;
        return false;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= r4.size()) goto L12;
        if (Arrays.equals(r4.get(r0), r5.get(r0)) == false) goto L10;
        r0 = r0 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    public static boolean equalsByteBuffer(ByteBuffer r2, ByteBuffer r3) {
        if (r2.capacity() == r3.capacity()) goto L7;
        return false;
    L7:
        return ((ByteBuffer) r2.duplicate().clear()).equals((ByteBuffer) r3.duplicate().clear());
    }

    public static boolean equalsByteBuffer(List<ByteBuffer> r4, List<ByteBuffer> r5) {
        if (r4.size() == r5.size()) goto L5;
        return false;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= r4.size()) goto L12;
        if (equalsByteBuffer(r4.get(r0), r5.get(r0)) == false) goto L10;
        r0 = r0 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    public static <T extends m0> T getDefaultInstance(Class<T> r4) {
        Method r0 = r4.getMethod("getDefaultInstance", new Class[0]);     // Catch: Exception -> L4
        return (T) r0.invoke(r0, new Object[0]);
    L4:
        e = move-exception;
        throw new RuntimeException("Failed to get default instance for " + r4, e);
    }

    public static int hashBoolean(boolean r0) {
        if (r0 == false) goto L4;
        return 1231;
    L4:
        return 1237;
    }

    public static int hashCode(List<byte[]> r2) {
        Iterator<byte[]> r3 = r2.iterator();
        int r0 = 1;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = (r0 * 31) + hashCode(r3.next());
        goto L4
    L6:
        return r0;
    }

    public static int hashCode(byte[] r2) {
        return hashCode(r2, 0, r2.length);
    }

    static int hashCode(byte[] r0, int r1, int r2) {
        int r3 = partialHash(r2, r0, r1, r2);
        if (r3 != 0) goto L6;
        return 1;
    L6:
        return r3;
    }

    public static int hashCodeByteBuffer(ByteBuffer r6) {
        if (r6.hasArray() == false) goto L9;
        int r7 = partialHash(r6.capacity(), r6.array(), r6.arrayOffset(), r6.capacity());
        if (r7 != 0) goto L8;
        return 1;
    L8:
        return r7;
    L9:
        int r2 = 4096;
        if (r6.capacity() > 4096) goto L13;
        r2 = r6.capacity();
    L13:
        byte[] r0 = new byte[r2];
        ByteBuffer r3 = r6.duplicate();
        ByteBuffer r4 = (ByteBuffer) r3.clear();
        int r8 = r6.capacity();
    L15:
        if (r3.remaining() <= 0) goto L21;
        if (r3.remaining() > r2) goto L19;
        int r5 = r3.remaining();
    L20:
        r3.get(r0, 0, r5);
        r8 = partialHash(r8, r0, 0, r5);
        goto L15
    L19:
        r5 = r2;
        goto L20
    L21:
        if (r8 != 0) goto L24;
        return 1;
    L24:
        return r8;
    }

    public static int hashCodeByteBuffer(List<ByteBuffer> r2) {
        Iterator<ByteBuffer> r3 = r2.iterator();
        int r0 = 1;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = (r0 * 31) + hashCodeByteBuffer(r3.next());
        goto L4
    L6:
        return r0;
    }

    public static int hashEnum(c r0) {
        return r0.getNumber();
    }

    public static int hashEnumList(List<? extends c> r2) {
        Iterator<? extends c> r3 = r2.iterator();
        int r0 = 1;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = (r0 * 31) + hashEnum(r3.next());
        goto L4
    L6:
        return r0;
    }

    public static int hashLong(long r2) {
        return (int) (r2 ^ (r2 >>> 32));
    }

    public static boolean isValidUtf8(ByteString r0) {
        return r0.isValidUtf8();
    }

    public static boolean isValidUtf8(byte[] r0) {
        return Utf8.isValidUtf8(r0);
    }

    static Object mergeMessage(Object r0, Object r1) {
        return ((m0) r0).toBuilder().mergeFrom((m0) r1).buildPartial();
    }

    static int partialHash(int r2, byte[] r3, int r4, int r5) {
        int r0 = r4;
    L4:
        if (r0 >= (r4 + r5)) goto L6;
        r2 = (r2 * 31) + r3[r0];
        r0 = r0 + 1;
        goto L4
    L6:
        return r2;
    }

    public static String stringDefaultValue(String r2) {
        return new String(r2.getBytes(ISO_8859_1), UTF_8);
    }

    public static byte[] toByteArray(String r1) {
        return r1.getBytes(UTF_8);
    }

    public static String toStringUtf8(byte[] r2) {
        return new String(r2, UTF_8);
    }
}
