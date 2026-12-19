package com.thunder.livesdk.helper;

import com.thunder.livesdk.log.ThunderLog;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public class Marshallable {
    protected ByteBuffer mBuffer;

    public static final enum ELenType extends Enum<ELenType> {
        private static final /* synthetic */ ELenType[] $VALUES = null;
        public static final ELenType E_INT = null;
        public static final ELenType E_NONE = null;
        public static final ELenType E_SHORT = null;

        static {
            ELenType r0 = new ELenType("E_SHORT", 0);
            E_SHORT = r0;
            ELenType r1 = new ELenType("E_INT", 1);
            E_INT = r1;
            ELenType r3 = new ELenType("E_NONE", 2);
            E_NONE = r3;
            $VALUES = new ELenType[]{r0, r1, r3};
        }

        private ELenType(String r1, int r2) {
            super(r1, r2);
        }

        public static ELenType valueOf(String r1) {
            return (ELenType) Enum.valueOf(ELenType.class, r1);
        }

        public static ELenType[] values() {
            return (ELenType[]) $VALUES.clone();
        }
    }

    public Marshallable() {
        ByteBuffer r0 = ByteBuffer.allocate(4096);
        this.mBuffer = r0;
        r0.order(ByteOrder.LITTLE_ENDIAN);
    }

    public Marshallable(int r2) {
        ByteBuffer r3 = ByteBuffer.allocate(r2);
        this.mBuffer = r3;
        r3.order(ByteOrder.LITTLE_ENDIAN);
    }

    public Marshallable(boolean r2) {
        if (r2 == false) goto L6;
        ByteBuffer r3 = ByteBuffer.allocate(4096);
        this.mBuffer = r3;
        r3.order(ByteOrder.LITTLE_ENDIAN);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T popElem(Class<T> r6, ELenType r7, String r8) {
        T r1 = null;
        if (r6 != Integer.class) goto L6;
        return (T) Integer.valueOf(popInt());
    L6:
        if (r6 != Short.class) goto L9;
        return (T) Short.valueOf(popShort());
    L9:
        if (r6 != Long.class) goto L12;
        return (T) Long.valueOf(popInt64());
    L12:
        if (r6 != Byte.class) goto L15;
        return (T) Byte.valueOf(popByte());
    L15:
        if (r6 != String.class) goto L24;
        if (r7 != ELenType.E_SHORT) goto L20;
        return (T) popString16(r8);
    L20:
        if (r7 == ELenType.E_INT) goto L50;
        ThunderLog.warn("ysdk-Java", "invalid lenType=%d for popString", new Object[]{r7});
        return null;
    L50:
        return (T) popString32(r8);
    L24:
        if (r6 == byte[].class) goto L26;
        r1 = r6.newInstance();     // Catch: Throwable -> L34 InstantiationException -> L36
    L39:
        if ((r1 instanceof Marshallable) == false) goto L41;
        ((Marshallable) r1).unmarshall(this.mBuffer);
        return r1;
    L41:
        ThunderLog.warn("ysdk-Java", "unmarshall invalid elemClass type=%s ", new Object[]{r6.getName()});
        return r1;
    L34:
        e = move-exception;
        e.printStackTrace();
        goto L39
    L26:
        if (r7 != ELenType.E_SHORT) goto L29;
        return (T) popBytes();
    L29:
        if (r7 == ELenType.E_INT) goto L53;
        ThunderLog.warn("ysdk-Java", "invalid lenType=%d for popBytes", new Object[]{r7});
        return null;
    L53:
        return (T) popBytes32();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K> K popKey(Class<K> r5, ELenType r6, String r7) {
        if (r5 != Byte.class) goto L7;
        short r8 = popByte();
    L37:
        return (K) Short.valueOf(r8);
    L7:
        if (r5 != Short.class) goto L10;
        r8 = popShort();
        goto L37
    L10:
        if (r5 != Integer.class) goto L13;
        return (K) Integer.valueOf(popInt());
    L13:
        if (r5 != Long.class) goto L16;
        return (K) Long.valueOf(popInt64());
    L16:
        if (r5 != byte[].class) goto L25;
        if (r6 != ELenType.E_SHORT) goto L21;
        return (K) popBytes();
    L21:
        if (r6 == ELenType.E_INT) goto L41;
        ThunderLog.warn("ysdk-Java", "ysdk-Java", new Object[]{"invalid lenType=%d for popBytes", r6});
    L33:
        return null;
    L41:
        return (K) popBytes32();
    L25:
        if (r5 != String.class) goto L36;
        if (r6 != ELenType.E_SHORT) goto L30;
        return (K) popString16(r7);
    L30:
        if (r6 == ELenType.E_INT) goto L43;
        ThunderLog.warn("ysdk-Java", "invalid lenType=%d for popString", new Object[]{r6});
        goto L33
    L43:
        return (K) popString32(r7);
    L36:
        throw new IllegalStateException("unMarshall Map but unknown key type: " + r5.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void pushElem(T r5, Class<T> r6, ELenType r7) {
        if (r6 != Integer.class) goto L6;
        pushInt(((Integer) r5).intValue());
        return;
    L6:
        if (r6 != Short.class) goto L9;
        pushShort(((Short) r5).shortValue());
        return;
    L9:
        if (r6 != Long.class) goto L12;
        pushInt64(((Long) r5).longValue());
        return;
    L12:
        if (r6 != Byte.class) goto L15;
        pushByte(((Byte) r5).byteValue());
        return;
    L15:
        if (r6 != String.class) goto L24;
        if (r7 != ELenType.E_SHORT) goto L20;
        pushString16((String) r5);
        return;
    L20:
        if (r7 != ELenType.E_INT) goto L22;
        pushString32((String) r5);
        return;
    L22:
        ThunderLog.warn("ysdk-Java", "invalid lenType=%d for pushString", new Object[]{r7});
        return;
    L24:
        if (r6 != byte[].class) goto L33;
        if (r7 != ELenType.E_SHORT) goto L29;
        pushBytes((byte[]) r5);
        return;
    L29:
        if (r7 != ELenType.E_INT) goto L31;
        pushBytes32((byte[]) r5);
        return;
    L31:
        ThunderLog.warn("ysdk-Java", "invalid lenType=%d for pushBytes", new Object[]{r7});
        return;
    L33:
        if ((r5 instanceof Marshallable) == false) goto L37;
        ((Marshallable) r5).marshall(this.mBuffer);
        return;
    L37:
        throw new RuntimeException("unable to marshal element of class " + r6.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K> void pushKey(K r3, ELenType r4) {
        if ((r3 instanceof Byte) == false) goto L6;
        pushByte(((Byte) r3).byteValue());
        return;
    L6:
        if ((r3 instanceof Short) == false) goto L9;
        pushShort(((Short) r3).shortValue());
        return;
    L9:
        if ((r3 instanceof Integer) == false) goto L12;
        pushInt(((Integer) r3).intValue());
        return;
    L12:
        if ((r3 instanceof Long) == false) goto L15;
        pushInt64(((Long) r3).longValue());
        return;
    L15:
        if ((r3 instanceof String) == false) goto L18;
        pushString16((String) r3);
        return;
    L18:
        if ((r3 instanceof byte[]) == false) goto L22;
        pushBytes((byte[]) r3);
        return;
    L22:
        throw new IllegalStateException("marshall Map but unknown key type: " + r3.getClass().getName());
    }

    protected void check_capactiy(int r3) {
        if ((this.mBuffer.capacity() - this.mBuffer.position()) >= r3) goto L6;
        increase_capacity(r3 - (this.mBuffer.capacity() - this.mBuffer.position()));
        return;
    }

    public ByteBuffer getBuffer() {
        return this.mBuffer;
    }

    protected void increase_capacity(int r4) {
        int r0 = this.mBuffer.capacity();
        if (r0 != 0) goto L5;
        return;
    L5:
        int r1 = r0 * 2;
        if (r4 <= r0) goto L8;
        r1 = r0 + r4;
    L8:
        ByteBuffer r5 = ByteBuffer.allocate(r1);
        r5.order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer r2 = this.mBuffer;
        r2.limit(r2.position());
        this.mBuffer.position(0);
        r5.put(this.mBuffer);
        this.mBuffer = r5;
        if (ThunderLog.isInfoValid() == false) goto L12;
        ThunderLog.info("ysdk-Java", "increase_capacity, size=" + r1);
        return;
    }

    public void marshall(ByteBuffer r1) {
        this.mBuffer = r1;
    }

    public byte[] marshall() {
        return this.mBuffer.array();
    }

    public byte[] popAll() {
        byte[] r0 = new byte[this.mBuffer.remaining()];
        this.mBuffer.get(r0);
        return r0;
    }

    public Boolean popBool() {
        boolean r1 = true;
        if (this.mBuffer.get() == 1) goto L7;
        r1 = false;
    L7:
        return Boolean.valueOf(r1);
    }

    public byte popByte() {
        return this.mBuffer.get();
    }

    public byte[] popBytes() {
        int r0 = this.mBuffer.getShort();
        if (r0 < 0) goto L5;
        byte[] r1 = new byte[r0];
        this.mBuffer.get(r1);
        return r1;
    L5:
        return null;
    }

    public byte[] popBytes32() {
        int r0 = this.mBuffer.getInt();
        if (r0 < 0) goto L5;
        byte[] r1 = new byte[r0];
        this.mBuffer.get(r1);
        return r1;
    L5:
        return null;
    }

    public <T> Collection<T> popCollection(Class<? extends Collection> r3, Class<T> r4) {
        return popCollection(r3, r4, ELenType.E_SHORT, "utf-8");
    }

    public <T> Collection<T> popCollection(Class<? extends Collection> r4, Class<T> r5, ELenType r6, String r7) {
        int r0 = popInt();
        Collection r8 = (Collection<T>) r4.newInstance();
    L9:
        if (r8 != null) goto L11;
        return null;
    L11:
        int r1 = 0;
    L12:
        if (r1 >= r0) goto L14;
        Collection r9 = r8;
        r9.add(popElem(r5, r6, r7));
        r1 = r1 + 1;
        goto L12
    L14:
        return (Collection<T>) r8;
    L7:
        e = move-exception;
        e.printStackTrace();
        r8 = (Collection<T>) null;
        goto L9
    }

    public float popFloat() {
        return this.mBuffer.getFloat();
    }

    public int popInt() {
        if (this.mBuffer.remaining() >= 4) goto L7;
        return 0;
    L7:
        return this.mBuffer.getInt();
    }

    public long popInt2Long() {
        return ((long) this.mBuffer.getInt()) & 4294967295L;
    }

    public long popInt64() {
        return this.mBuffer.getLong();
    }

    public int[] popIntArray() {
        int r0 = popInt();
        int[] r1 = new int[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = popInt();
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    public long[] popIntArray2Long() {
        int r0 = popInt();
        long[] r1 = new long[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = popInt2Long();
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K, T> Map<K, T> popMap(Class<K> r6, ELenType r7, String r8, Class<T> r9, ELenType r10, String r11) {
        int r0 = popInt();
        TreeMap r1 = new TreeMap();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1.put(popKey(r6, r7, r8), popElem(r9, r10, r11));
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    public <K, T> Map<K, T> popMap(Class<K> r8, Class<T> r9) {
        ELenType r5 = ELenType.E_SHORT;
        return popMap(r8, r5, "utf-8", r9, r5, "utf-8");
    }

    public Marshallable popMarshallable(Class<? extends Marshallable> r2) {
        Marshallable r3 = r2.newInstance();     // Catch: IllegalAccessException -> L4 Throwable -> L6
    L8:
        r3.unmarshall(this.mBuffer);
        return r3;
    L6:
        e = move-exception;
        e.printStackTrace();
        r3 = null;
        goto L8
    }

    public short popShort() {
        return this.mBuffer.getShort();
    }

    public short[] popShortArray() {
        int r0 = popInt();
        short[] r1 = new short[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = popShort();
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    public String popString16() {
        int r0 = this.mBuffer.getShort();
        if (r0 < 0) goto L13;
        byte[] r1 = new byte[r0];
        this.mBuffer.get(r1);
        return new String(r1, "ISO-8859-1");
    L7:
        e = move-exception;
        e.printStackTrace();
        return "";
    L13:
        return "";
    }

    public String popString16(String r3) {
        int r0 = this.mBuffer.getShort();
        if (r0 < 0) goto L13;
        byte[] r1 = new byte[r0];
        this.mBuffer.get(r1);
        return new String(r1, r3);
    L7:
        e = move-exception;
        e.printStackTrace();
        return "";
    L13:
        return "";
    }

    public String popString16UTF8() {
        int r0 = this.mBuffer.getShort();
        if (r0 < 0) goto L13;
        byte[] r1 = new byte[r0];
        this.mBuffer.get(r1);
        return new String(r1, "utf-8");
    L7:
        e = move-exception;
        e.printStackTrace();
        return "";
    L13:
        return "";
    }

    public String popString32() {
        int r0 = this.mBuffer.getInt();
        if (r0 < 0) goto L13;
        byte[] r1 = new byte[r0];
        this.mBuffer.get(r1);
        return new String(r1, "ISO-8859-1");
    L7:
        e = move-exception;
        e.printStackTrace();
        return "";
    L13:
        return "";
    }

    public String popString32(String r3) {
        int r0 = this.mBuffer.getInt();
        if (r0 < 0) goto L13;
        byte[] r1 = new byte[r0];
        this.mBuffer.get(r1);
        return new String(r1, r3);
    L7:
        e = move-exception;
        e.printStackTrace();
        return "";
    L13:
        return "";
    }

    public void pushBool(Boolean r2) {
        boolean r3 = r2.booleanValue();
        check_capactiy(1);
        this.mBuffer.put(r3 ? 1 : 0);
    }

    public void pushByte(byte r2) {
        check_capactiy(1);
        this.mBuffer.put(r2);
    }

    public void pushBytes(byte[] r5) {
        if (r5 != null) goto L6;
    L4:
        check_capactiy(2);
        this.mBuffer.putShort(0);
        return;
    L6:
        if (r5.length > 65535) goto L8;
        check_capactiy(r5.length + 2);
        this.mBuffer.putShort((short) r5.length);
        this.mBuffer.put(r5);
        return;
    L8:
        if (ThunderLog.isInfoValid() == false) goto L4;
        ThunderLog.info("ysdk-Java", "pushBytes, buf overflow, size=" + r5.length);
        goto L4
    }

    public void pushBytes32(byte[] r3) {
        if (r3 != null) goto L5;
        check_capactiy(4);
        this.mBuffer.putInt(0);
        return;
    L5:
        check_capactiy(r3.length + 4);
        this.mBuffer.putInt(r3.length);
        this.mBuffer.put(r3);
    }

    public <T> void pushCollection(Collection<T> r2, Class<T> r3) {
        pushCollection(r2, r3, ELenType.E_NONE);
    }

    public <T> void pushCollection(Collection<T> r2, Class<T> r3, ELenType r4) {
        if (r2 != null) goto L4;
    L10:
        pushInt(0);
        return;
    L4:
        if (r2.size() == 0) goto L10;
        pushInt(r2.size());
        Iterator<T> r5 = r2.iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        pushElem(r5.next(), r3, r4);
        goto L8
    }

    public void pushFloat(float r2) {
        check_capactiy(4);
        this.mBuffer.putFloat(r2);
    }

    public void pushInt(int r2) {
        check_capactiy(4);
        this.mBuffer.putInt(r2);
    }

    public void pushInt(long r2) {
        check_capactiy(4);
        this.mBuffer.putInt((int) r2);
    }

    public void pushInt64(long r2) {
        check_capactiy(8);
        this.mBuffer.putLong(r2);
    }

    public void pushIntArray(int[] r4) {
        int r0 = 0;
        if (r4 != null) goto L6;
        pushInt(0);
        return;
    L6:
        int r1 = r4.length;
        pushInt(r1);
    L7:
        if (r0 >= r1) goto L9;
        pushInt(r4[r0]);
        r0 = r0 + 1;
        goto L7
    }

    public void pushIntArray(long[] r5) {
        int r0 = 0;
        if (r5 != null) goto L6;
        pushInt(0);
        return;
    L6:
        int r1 = r5.length;
        pushInt(r1);
    L7:
        if (r0 >= r1) goto L9;
        pushInt(r5[r0]);
        r0 = r0 + 1;
        goto L7
    }

    public void pushIntArray(Integer[] r4) {
        int r0 = 0;
        if (r4 != null) goto L6;
        pushInt(0);
        return;
    L6:
        int r1 = r4.length;
        pushInt(r1);
    L7:
        if (r0 >= r1) goto L9;
        pushInt(r4[r0].intValue());
        r0 = r0 + 1;
        goto L7
    }

    public <K, T> void pushMap(Map<K, T> r2, Class<T> r3) {
        ELenType r0 = ELenType.E_SHORT;
        pushMap(r2, r3, r0, r0);
    }

    public <K, T> void pushMap(Map<K, T> r3, Class<T> r4, ELenType r5, ELenType r6) {
        if (r3 != null) goto L4;
    L10:
        pushInt(0);
        return;
    L4:
        if (r3.size() == 0) goto L10;
        pushInt(r3.size());
        Iterator<Map.Entry<K, T>> r7 = r3.entrySet().iterator();
    L8:
        if (r7.hasNext() == false) goto L13;
        Map.Entry<K, T> r0 = r7.next();
        pushKey(r0.getKey(), r5);
        pushElem(r0.getValue(), r4, r6);
        goto L8
    }

    public void pushMarshallable(Marshallable r2) {
        if (r2 == null) goto L5;
        r2.marshall(this.mBuffer);
        return;
    }

    public void pushShort(short r2) {
        check_capactiy(2);
        this.mBuffer.putShort(r2);
    }

    public void pushShortArray(short[] r4) {
        int r0 = 0;
        if (r4 != null) goto L6;
        pushInt(0);
        return;
    L6:
        int r1 = r4.length;
        pushInt(r1);
    L7:
        if (r0 >= r1) goto L9;
        pushShort(r4[r0]);
        r0 = r0 + 1;
        goto L7
    }

    public void pushString16(String r3) {
        if (r3 != null) goto L6;
        check_capactiy(2);
        this.mBuffer.putShort(0);
        return;
    L6:
        check_capactiy(r3.getBytes().length + 2);
        this.mBuffer.putShort((short) r3.getBytes().length);
        if (r3.getBytes().length <= 0) goto L10;
        this.mBuffer.put(r3.getBytes());
        return;
    }

    public void pushString32(String r3) {
        if (r3 != null) goto L6;
        check_capactiy(4);
        this.mBuffer.putInt(0);
        return;
    L6:
        check_capactiy(r3.getBytes().length + 4);
        this.mBuffer.putInt(r3.getBytes().length);
        if (r3.getBytes().length <= 0) goto L10;
        this.mBuffer.put(r3.getBytes());
        return;
    }

    public void pushString32(String r3, String r4) {
        if (r3 != null) goto L13;
        check_capactiy(4);
        this.mBuffer.putInt(0);
        return;
    L13:
        check_capactiy(r3.getBytes().length + 4);     // Catch: UnsupportedEncodingException -> L10
        this.mBuffer.putInt(r3.getBytes(r4).length);     // Catch: UnsupportedEncodingException -> L10
        if (r3.getBytes().length <= 0) goto L15;
        this.mBuffer.put(r3.getBytes(r4));     // Catch: UnsupportedEncodingException -> L10
        return;
    L15:
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
    }

    public void release() {
        ByteBuffer r0 = this.mBuffer;
        if (r0 == null) goto L6;
        r0.clear();
        this.mBuffer = null;
        return;
    }

    public void unmarshall(ByteBuffer r1) {
        this.mBuffer = r1;
    }

    public void unmarshall(byte[] r2) {
        ByteBuffer r3 = ByteBuffer.wrap(r2);
        this.mBuffer = r3;
        r3.order(ByteOrder.LITTLE_ENDIAN);
    }
}
