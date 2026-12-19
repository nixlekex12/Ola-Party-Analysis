package org.msgpack.core.buffer;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.msgpack.core.d;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes12.dex */
public class MessageBuffer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int ARRAY_BYTE_BASE_OFFSET = 0;
    static final boolean isUniversalBuffer = false;
    private static final Constructor<?> mbArrConstructor = null;
    private static final Constructor<?> mbBBConstructor = null;
    static final Unsafe unsafe = null;
    protected final long address;
    protected final Object base;
    protected final ByteBuffer reference;
    protected final int size;

    static {
        String r1 = "org.msgpack.core.buffer.MessageBuffer";
        String r4 = "org.msgpack.core.buffer.MessageBufferU";
        int r6 = 16;
        Unsafe r7 = null;
        String r0 = System.getProperty("java.specification.version", "");     // Catch: Throwable -> L65 Exception -> L67
        int r12 = r0.indexOf(46);     // Catch: Throwable -> L65 Exception -> L67
        if (r12 != (-1)) goto L104;
    L12:
        boolean r2 = false;
    L96:
        Class.forName("sun.misc.Unsafe");     // Catch: Exception -> L19 Throwable -> L65
        boolean r13 = true;
    L20:
        boolean r3 = System.getProperty("java.runtime.name", "").toLowerCase().contains("android");     // Catch: Throwable -> L65 Exception -> L67
        if (System.getProperty("com.google.appengine.runtime.version") == null) goto L23;
        boolean r14 = true;
    L24:
        if (Boolean.parseBoolean(System.getProperty("msgpack.universal-buffer", "false")) == true) goto L32;
        if (r3 == true) goto L32;
        if (r14 == true) goto L32;
        if (r2 == false) goto L32;
        if (r13 == false) goto L32;
        boolean r5 = false;
    L33:
        if (r5 == false) goto L102;
    L49:
        unsafe = r7;
        ARRAY_BYTE_BASE_OFFSET = r6;
        isUniversalBuffer = r5;
        if (r5 == false) goto L53;
    L94:
        Class<?> r8 = Class.forName(r4);     // Catch: Exception -> L62
        Class<?> r9 = Integer.TYPE;     // Catch: Exception -> L62
        Constructor<?> r10 = r8.getDeclaredConstructor(new Class[]{byte[].class, r9, r9});     // Catch: Exception -> L62
        r10.setAccessible(true);     // Catch: Exception -> L62
        mbArrConstructor = r10;     // Catch: Exception -> L62
        Constructor<?> r11 = r8.getDeclaredConstructor(new Class[]{ByteBuffer.class});     // Catch: Exception -> L62
        r11.setAccessible(true);     // Catch: Exception -> L62
        mbBBConstructor = r11;     // Catch: Exception -> L62
        return;
    L62:
        e = move-exception;
        e.printStackTrace(System.err);
        throw new RuntimeException(e);
    L53:
        if (ByteOrder.nativeOrder() != ByteOrder.LITTLE_ENDIAN) goto L55;
        boolean r15 = true;
    L56:
        if (r15 == true) goto L59;
        r1 = "org.msgpack.core.buffer.MessageBufferBE";
    L59:
        r4 = r1;
        goto L94
    L55:
        r15 = false;
        goto L56
    L102:
        Field r16 = Unsafe.class.getDeclaredField("theUnsafe");     // Catch: Exception -> L47 Throwable -> L76
        r16.setAccessible(true);     // Catch: Exception -> L47 Throwable -> L76
        Unsafe r17 = (Unsafe) r16.get(null);     // Catch: Exception -> L47 Throwable -> L76
        if (r17 == null) goto L42;
        r6 = r17.arrayBaseOffset(byte[].class);     // Catch: Throwable -> L43 Exception -> L45
        int r18 = r17.arrayIndexScale(byte[].class);     // Catch: Throwable -> L43 Exception -> L45
        if (r18 != 1) goto L40;
        r7 = r17;
        goto L49
    L40:
        throw new IllegalStateException("Byte array index scale must be 1, but is " + r18);     // Catch: Throwable -> L43 Exception -> L45
    L42:
        throw new RuntimeException("Unsafe is unavailable");     // Catch: Throwable -> L43 Exception -> L45
    L45:
        e = e;
        r7 = r17;
    L69:
        e.printStackTrace(System.err);     // Catch: Throwable -> L76
        unsafe = r7;
        ARRAY_BYTE_BASE_OFFSET = 16;
        isUniversalBuffer = true;
        Class<?> r19 = Class.forName("org.msgpack.core.buffer.MessageBufferU");     // Catch: Exception -> L73
        Class<?> r20 = Integer.TYPE;     // Catch: Exception -> L73
        Constructor<?> r21 = r19.getDeclaredConstructor(new Class[]{byte[].class, r20, r20});     // Catch: Exception -> L73
        r21.setAccessible(true);     // Catch: Exception -> L73
        mbArrConstructor = r21;     // Catch: Exception -> L73
        Constructor<?> r22 = r19.getDeclaredConstructor(new Class[]{ByteBuffer.class});     // Catch: Exception -> L73
        r22.setAccessible(true);     // Catch: Exception -> L73
        mbBBConstructor = r22;     // Catch: Exception -> L73
        return;
    L73:
        e = move-exception;
        e.printStackTrace(System.err);
        throw new RuntimeException(e);
    L43:
        th = th;
        r7 = r17;
    L77:
        unsafe = r7;
        ARRAY_BYTE_BASE_OFFSET = 16;
        isUniversalBuffer = r5;
        if (r5 == false) goto L80;
    L98:
        Class<?> r23 = Class.forName(r4);     // Catch: Exception -> L89
        Class<?> r24 = Integer.TYPE;     // Catch: Exception -> L89
        Constructor<?> r25 = r23.getDeclaredConstructor(new Class[]{byte[].class, r24, r24});     // Catch: Exception -> L89
        r25.setAccessible(true);     // Catch: Exception -> L89
        mbArrConstructor = r25;     // Catch: Exception -> L89
        Constructor<?> r26 = r23.getDeclaredConstructor(new Class[]{ByteBuffer.class});     // Catch: Exception -> L89
        r26.setAccessible(true);     // Catch: Exception -> L89
        mbBBConstructor = r26;     // Catch: Exception -> L89
        throw th;
    L89:
        e = move-exception;
        e.printStackTrace(System.err);
        throw new RuntimeException(e);
    L80:
        if (ByteOrder.nativeOrder() != ByteOrder.LITTLE_ENDIAN) goto L82;
        boolean r27 = true;
    L83:
        if (r27 == true) goto L86;
        r1 = "org.msgpack.core.buffer.MessageBufferBE";
    L86:
        r4 = r1;
        goto L98
    L82:
        r27 = false;
    L47:
        e = e;
    L76:
        th = th;
    L32:
        r5 = true;
        goto L33
    L23:
        r14 = false;
    L19:
        r13 = false;
        goto L20
    L104:
        int r110 = Integer.parseInt(r0.substring(0, r12));     // Catch: NumberFormatException -> L14 Throwable -> L65 Exception -> L67
        int r28 = Integer.parseInt(r0.substring(r12 + 1));     // Catch: NumberFormatException -> L14 Throwable -> L65 Exception -> L67
        if (r110 > 1) goto L13;
        if (r110 != 1) goto L12;
        if (r28 < 7) goto L12;
    L13:
        r2 = true;
    L14:
        e = move-exception;
        e.printStackTrace(System.err);     // Catch: Throwable -> L65 Exception -> L67
    L67:
        e = e;
        r5 = false;
    L65:
        th = th;
        r5 = false;
        goto L77
    }

    protected MessageBuffer(Object r1, long r2, int r4) {
        this.base = r1;
        this.address = r2;
        this.size = r4;
    }

    MessageBuffer(ByteBuffer r5) {
        if (r5.isDirect() == false) goto L10;
        if (isUniversalBuffer == true) goto L8;
        this.base = null;
        this.address = DirectBufferAccess.getAddress(r5) + ((long) r5.position());
        this.size = r5.remaining();
        this.reference = r5;
        return;
    L8:
        throw new UnsupportedOperationException("Cannot create MessageBuffer from a DirectBuffer on this platform");
    L10:
        if (r5.hasArray() == false) goto L14;
        this.base = r5.array();
        this.address = (ARRAY_BYTE_BASE_OFFSET + r5.arrayOffset()) + r5.position();
        this.size = r5.remaining();
        this.reference = null;
        return;
    L14:
        throw new IllegalArgumentException("Only the array-backed ByteBuffer or DirectBuffer is supported");
    }

    MessageBuffer(byte[] r1, int r2, int r3) {
        this.base = r1;
        this.address = ARRAY_BYTE_BASE_OFFSET + r2;
        this.size = r3;
    }

    public static MessageBuffer allocate(int r1) {
        if (r1 < 0) goto L6;
        return wrap(new byte[r1]);
    L6:
        throw new IllegalArgumentException("size must not be negative");
    }

    private static MessageBuffer newInstance(Constructor<?> r0, Object... r1) {
        return (MessageBuffer) r0.newInstance(r1);
    L15:
        e = move-exception;
        throw new IllegalStateException(e);
    L18:
        e = move-exception;
        throw new IllegalStateException(e);
    L4:
        e = move-exception;
        if ((e.getCause() instanceof RuntimeException) == true) goto L14;
        if ((e.getCause() instanceof Error) == false) goto L12;
        throw ((Error) e.getCause());
    L12:
        throw new IllegalStateException(e.getCause());
    L14:
        throw ((RuntimeException) e.getCause());
    }

    private static MessageBuffer newMessageBuffer(ByteBuffer r3) {
        d.c(r3);
        return newInstance(mbBBConstructor, new Object[]{r3});
    }

    private static MessageBuffer newMessageBuffer(byte[] r3, int r4, int r5) {
        d.c(r3);
        return newInstance(mbArrConstructor, new Object[]{r3, Integer.valueOf(r4), Integer.valueOf(r5)});
    }

    public static void releaseBuffer(MessageBuffer r3) {
        if (isUniversalBuffer == false) goto L5;
        return;
    L5:
        if (r3.hasArray() == false) goto L8;
        return;
    L8:
        if (DirectBufferAccess.isDirectByteBufferInstance(r3.reference) == false) goto L10;
        DirectBufferAccess.clean(r3.reference);
        return;
    L10:
        unsafe.freeMemory(r3.address);
    }

    public static MessageBuffer wrap(ByteBuffer r0) {
        return newMessageBuffer(r0);
    }

    public static MessageBuffer wrap(byte[] r2) {
        return newMessageBuffer(r2, 0, r2.length);
    }

    public static MessageBuffer wrap(byte[] r0, int r1, int r2) {
        return newMessageBuffer(r0, r1, r2);
    }

    public byte[] array() {
        return (byte[]) this.base;
    }

    public int arrayOffset() {
        return ((int) this.address) - ARRAY_BYTE_BASE_OFFSET;
    }

    public void copyTo(int r10, MessageBuffer r11, int r12, int r13) {
        unsafe.copyMemory(this.base, this.address + ((long) r10), r11.base, r12 + r11.address, r13);
    }

    public boolean getBoolean(int r7) {
        return unsafe.getBoolean(this.base, this.address + ((long) r7));
    }

    public byte getByte(int r7) {
        return unsafe.getByte(this.base, this.address + ((long) r7));
    }

    public void getBytes(int r2, int r3, ByteBuffer r4) {
        if (r4.remaining() < r3) goto L7;
        r4.put(sliceAsByteBuffer(r2, r3));
        return;
    L7:
        throw new BufferOverflowException();
    }

    public void getBytes(int r10, byte[] r11, int r12, int r13) {
        unsafe.copyMemory(this.base, this.address + ((long) r10), r11, ARRAY_BYTE_BASE_OFFSET + r12, r13);
    }

    public double getDouble(int r3) {
        return Double.longBitsToDouble(getLong(r3));
    }

    public float getFloat(int r1) {
        return Float.intBitsToFloat(getInt(r1));
    }

    public int getInt(int r7) {
        return Integer.reverseBytes(unsafe.getInt(this.base, this.address + ((long) r7)));
    }

    public long getLong(int r7) {
        return Long.reverseBytes(unsafe.getLong(this.base, this.address + ((long) r7)));
    }

    public short getShort(int r7) {
        return Short.reverseBytes(unsafe.getShort(this.base, this.address + ((long) r7)));
    }

    public boolean hasArray() {
        if (this.base == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void putBoolean(int r7, boolean r8) {
        unsafe.putBoolean(this.base, this.address + ((long) r7), r8);
    }

    public void putByte(int r7, byte r8) {
        unsafe.putByte(this.base, this.address + ((long) r7), r8);
    }

    public void putByteBuffer(int r11, ByteBuffer r12, int r13) {
        if (r12.isDirect() == false) goto L7;
        Unsafe r1 = unsafe;
        byte[] r2 = null;
        long r3 = DirectBufferAccess.getAddress(r12) + ((long) r12.position());
    L5:
        r1.copyMemory(r2, r3, this.base, this.address + ((long) r11), r13);
        r12.position(r12.position() + r13);
        return;
    L7:
        if (r12.hasArray() == false) goto L10;
        r2 = r12.array();
        r1 = unsafe;
        r3 = ARRAY_BYTE_BASE_OFFSET + r12.position();
        goto L5
    L10:
        if (hasArray() == false) goto L12;
        r12.get((byte[]) this.base, r11, r13);
        return;
    L12:
        int r0 = 0;
    L13:
        if (r0 >= r13) goto L18;
        unsafe.putByte(this.base, this.address + ((long) r11), r12.get());
        r0 = r0 + 1;
        goto L13
    }

    public void putBytes(int r10, byte[] r11, int r12, int r13) {
        unsafe.copyMemory(r11, ARRAY_BYTE_BASE_OFFSET + r12, this.base, this.address + ((long) r10), r13);
    }

    public void putDouble(int r1, double r2) {
        putLong(r1, Double.doubleToRawLongBits(r2));
    }

    public void putFloat(int r1, float r2) {
        putInt(r1, Float.floatToRawIntBits(r2));
    }

    public void putInt(int r7, int r8) {
        int r9 = Integer.reverseBytes(r8);
        unsafe.putInt(this.base, this.address + ((long) r7), r9);
    }

    public void putLong(int r7, long r8) {
        unsafe.putLong(this.base, r7 + this.address, Long.reverseBytes(r8));
    }

    public void putMessageBuffer(int r10, MessageBuffer r11, int r12, int r13) {
        unsafe.copyMemory(r11.base, r11.address + ((long) r12), this.base, r10 + this.address, r13);
    }

    public void putShort(int r7, short r8) {
        short r9 = Short.reverseBytes(r8);
        unsafe.putShort(this.base, this.address + ((long) r7), r9);
    }

    public int size() {
        return this.size;
    }

    public MessageBuffer slice(int r7, int r8) {
        if (r7 != 0) goto L7;
        if (r8 != size()) goto L7;
        return this;
    L7:
        if ((r7 + r8) > size()) goto L9;
        boolean r0 = true;
    L10:
        d.a(r0);
        return new MessageBuffer(this.base, this.address + ((long) r7), r8);
    L9:
        r0 = false;
        goto L10
    }

    public ByteBuffer sliceAsByteBuffer() {
        return sliceAsByteBuffer(0, size());
    }

    public ByteBuffer sliceAsByteBuffer(int r6, int r7) {
        if (hasArray() == false) goto L7;
        return ByteBuffer.wrap((byte[]) this.base, (int) ((this.address - ((long) ARRAY_BYTE_BASE_OFFSET)) + ((long) r6)), r7);
    L7:
        return DirectBufferAccess.newByteBuffer(this.address, r6, r7, this.reference);
    }

    public byte[] toByteArray() {
        byte[] r0 = new byte[size()];
        unsafe.copyMemory(this.base, this.address, r0, ARRAY_BYTE_BASE_OFFSET, size());
        return r0;
    }

    public String toHexString(int r6, int r7) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r6;
    L3:
        if (r1 >= r7) goto L8;
        if (r1 == r6) goto L6;
        r0.append(" ");
    L6:
        r0.append(String.format("%02x", new Object[]{Byte.valueOf(getByte(r1))}));
        r1 = r1 + 1;
        goto L3
    L8:
        return r0.toString();
    }
}
