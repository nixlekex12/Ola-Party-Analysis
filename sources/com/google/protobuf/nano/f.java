package com.google.protobuf.nano;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class f {
    protected static final Charset ISO_8859_1 = null;
    public static final Object LAZY_INIT_LOCK = null;
    public static final int TYPE_BOOL = 8;
    public static final int TYPE_BYTES = 12;
    public static final int TYPE_DOUBLE = 1;
    public static final int TYPE_ENUM = 14;
    public static final int TYPE_FIXED32 = 7;
    public static final int TYPE_FIXED64 = 6;
    public static final int TYPE_FLOAT = 2;
    public static final int TYPE_GROUP = 10;
    public static final int TYPE_INT32 = 5;
    public static final int TYPE_INT64 = 3;
    public static final int TYPE_MESSAGE = 11;
    public static final int TYPE_SFIXED32 = 15;
    public static final int TYPE_SFIXED64 = 16;
    public static final int TYPE_SINT32 = 17;
    public static final int TYPE_SINT64 = 18;
    public static final int TYPE_STRING = 9;
    public static final int TYPE_UINT32 = 13;
    public static final int TYPE_UINT64 = 4;
    protected static final Charset UTF_8 = null;

    static {
        UTF_8 = Charset.forName("UTF-8");
        ISO_8859_1 = Charset.forName("ISO-8859-1");
        LAZY_INIT_LOCK = new Object();
    }

    private f() {
    }

    public static byte[] bytesDefaultValue(String r1) {
        return r1.getBytes(ISO_8859_1);
    }

    public static void cloneUnknownFieldData(b r0, b r1) {
        d r2 = r0.unknownFieldData;
        if (r2 == null) goto L6;
        r1.unknownFieldData = r2.clone();
        return;
    }

    public static <K, V> int computeMapFieldSize(Map<K, V> r4, int r5, int r6, int r7) {
        int r8 = CodedOutputByteBufferNano.computeTagSize(r5);
        Iterator<Map.Entry<K, V>> r9 = r4.entrySet().iterator();
        int r0 = 0;
    L4:
        if (r9.hasNext() == false) goto L11;
        Map.Entry<K, V> r1 = r9.next();
        K r2 = r1.getKey();
        V r3 = r1.getValue();
        if (r2 == null) goto L10;
        if (r3 == null) goto L10;
        int r10 = CodedOutputByteBufferNano.computeFieldSize(1, r6, r2) + CodedOutputByteBufferNano.computeFieldSize(2, r7, r3);
        r0 = r0 + ((r8 + r10) + CodedOutputByteBufferNano.computeRawVarint32Size(r10));
    L10:
        throw new IllegalStateException("keys and values in maps cannot be null");
    L11:
        return r0;
    }

    public static byte[] copyFromUtf8(String r1) {
        return r1.getBytes(UTF_8);
    }

    public static <K, V> boolean equals(Map<K, V> r4, Map<K, V> r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if (r4 == null) goto L8;
        if (r5 != null) goto L19;
        if (r4.size() == 0) goto L36;
        return false;
    L36:
        return true;
    L19:
        if (r4.size() == r5.size()) goto L21;
        return false;
    L21:
        Iterator<Map.Entry<K, V>> r6 = r4.entrySet().iterator();
    L23:
        if (r6.hasNext() == false) goto L30;
        Map.Entry<K, V> r2 = r6.next();
        if (r5.containsKey(r2.getKey()) == false) goto L26;
        if (equalsMapValue(r2.getValue(), r5.get(r2.getKey())) == true) goto L23;
        return false;
    L26:
        return false;
    L30:
        return true;
    L8:
        if (r5.size() == 0) goto L35;
        return false;
    L35:
        return true;
    }

    public static boolean equals(double[] r1, double[] r2) {
        if (r1 != null) goto L4;
    L8:
        if (r2 != null) goto L10;
    L13:
        return true;
    L10:
        if (r2.length == 0) goto L13;
        return false;
    L4:
        if (r1.length == 0) goto L8;
        return Arrays.equals(r1, r2);
    }

    public static boolean equals(float[] r1, float[] r2) {
        if (r1 != null) goto L4;
    L8:
        if (r2 != null) goto L10;
    L13:
        return true;
    L10:
        if (r2.length == 0) goto L13;
        return false;
    L4:
        if (r1.length == 0) goto L8;
        return Arrays.equals(r1, r2);
    }

    public static boolean equals(int[] r1, int[] r2) {
        if (r1 != null) goto L4;
    L8:
        if (r2 != null) goto L10;
    L13:
        return true;
    L10:
        if (r2.length == 0) goto L13;
        return false;
    L4:
        if (r1.length == 0) goto L8;
        return Arrays.equals(r1, r2);
    }

    public static boolean equals(long[] r1, long[] r2) {
        if (r1 != null) goto L4;
    L8:
        if (r2 != null) goto L10;
    L13:
        return true;
    L10:
        if (r2.length == 0) goto L13;
        return false;
    L4:
        if (r1.length == 0) goto L8;
        return Arrays.equals(r1, r2);
    }

    public static boolean equals(Object[] r8, Object[] r9) {
        if (r8 != null) goto L5;
        int r1 = 0;
    L6:
        if (r9 != null) goto L8;
        int r2 = 0;
    L9:
        int r3 = 0;
        int r4 = 0;
    L10:
        if (r3 >= r1) goto L14;
        if (r8[r3] != null) goto L14;
        r3 = r3 + 1;
    L14:
        if (r4 >= r2) goto L19;
        if (r9[r4] != null) goto L19;
        r4 = r4 + 1;
    L19:
        if (r3 < r1) goto L21;
        boolean r6 = true;
    L22:
        if (r4 < r2) goto L24;
        boolean r7 = true;
    L25:
        if (r6 == false) goto L28;
        if (r7 == false) goto L28;
        return true;
    L28:
        if (r6 != r7) goto L29;
        if (r8[r3].equals(r9[r4]) == false) goto L32;
        r3 = r3 + 1;
        r4 = r4 + 1;
        goto L10
    L32:
        return false;
    L29:
        return false;
    L24:
        r7 = false;
        goto L25
    L21:
        r6 = false;
        goto L22
    L8:
        r2 = r9.length;
        goto L9
    L5:
        r1 = r8.length;
        goto L6
    }

    public static boolean equals(boolean[] r1, boolean[] r2) {
        if (r1 != null) goto L4;
    L8:
        if (r2 != null) goto L10;
    L13:
        return true;
    L10:
        if (r2.length == 0) goto L13;
        return false;
    L4:
        if (r1.length == 0) goto L8;
        return Arrays.equals(r1, r2);
    }

    public static boolean equals(byte[][] r8, byte[][] r9) {
        if (r8 != null) goto L5;
        int r1 = 0;
    L6:
        if (r9 != null) goto L8;
        int r2 = 0;
    L9:
        int r3 = 0;
        int r4 = 0;
    L10:
        if (r3 >= r1) goto L14;
        if (r8[r3] != null) goto L14;
        r3 = r3 + 1;
    L14:
        if (r4 >= r2) goto L19;
        if (r9[r4] != null) goto L19;
        r4 = r4 + 1;
    L19:
        if (r3 < r1) goto L21;
        boolean r6 = true;
    L22:
        if (r4 < r2) goto L24;
        boolean r7 = true;
    L25:
        if (r6 == false) goto L28;
        if (r7 == false) goto L28;
        return true;
    L28:
        if (r6 != r7) goto L29;
        if (Arrays.equals(r8[r3], r9[r4]) == false) goto L32;
        r3 = r3 + 1;
        r4 = r4 + 1;
        goto L10
    L32:
        return false;
    L29:
        return false;
    L24:
        r7 = false;
        goto L25
    L21:
        r6 = false;
        goto L22
    L8:
        r2 = r9.length;
        goto L9
    L5:
        r1 = r8.length;
        goto L6
    }

    private static boolean equalsMapValue(Object r1, Object r2) {
        if (r1 == null) goto L13;
        if (r2 == null) goto L13;
        if ((r1 instanceof byte[]) == false) goto L11;
        if ((r2 instanceof byte[]) == false) goto L11;
        return Arrays.equals((byte[]) r1, (byte[]) r2);
    L11:
        return r1.equals(r2);
    L13:
        throw new IllegalStateException("keys and values in maps cannot be null");
    }

    public static <K, V> int hashCode(Map<K, V> r3) {
        int r0 = 0;
        if (r3 != null) goto L5;
        return 0;
    L5:
        Iterator<Map.Entry<K, V>> r4 = r3.entrySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        Map.Entry<K, V> r1 = r4.next();
        int r2 = hashCodeForMap(r1.getKey());
        r0 = r0 + (hashCodeForMap(r1.getValue()) ^ r2);
        goto L7
    L9:
        return r0;
    }

    public static int hashCode(double[] r1) {
        if (r1 != null) goto L4;
    L7:
        return 0;
    L4:
        if (r1.length == 0) goto L7;
        return Arrays.hashCode(r1);
    }

    public static int hashCode(float[] r1) {
        if (r1 != null) goto L4;
    L7:
        return 0;
    L4:
        if (r1.length == 0) goto L7;
        return Arrays.hashCode(r1);
    }

    public static int hashCode(int[] r1) {
        if (r1 != null) goto L4;
    L7:
        return 0;
    L4:
        if (r1.length == 0) goto L7;
        return Arrays.hashCode(r1);
    }

    public static int hashCode(long[] r1) {
        if (r1 != null) goto L4;
    L7:
        return 0;
    L4:
        if (r1.length == 0) goto L7;
        return Arrays.hashCode(r1);
    }

    public static int hashCode(Object[] r4) {
        int r0 = 0;
        if (r4 != null) goto L5;
        int r1 = 0;
    L6:
        int r2 = 0;
    L7:
        if (r0 >= r1) goto L12;
        Object r3 = r4[r0];
        if (r3 == null) goto L11;
        r2 = (r2 * 31) + r3.hashCode();
    L11:
        r0 = r0 + 1;
        goto L7
    L12:
        return r2;
    L5:
        r1 = r4.length;
        goto L6
    }

    public static int hashCode(boolean[] r1) {
        if (r1 != null) goto L4;
    L7:
        return 0;
    L4:
        if (r1.length == 0) goto L7;
        return Arrays.hashCode(r1);
    }

    public static int hashCode(byte[][] r4) {
        int r0 = 0;
        if (r4 != null) goto L5;
        int r1 = 0;
    L6:
        int r2 = 0;
    L7:
        if (r0 >= r1) goto L12;
        byte[] r3 = r4[r0];
        if (r3 == null) goto L11;
        r2 = (r2 * 31) + Arrays.hashCode(r3);
    L11:
        r0 = r0 + 1;
        goto L7
    L12:
        return r2;
    L5:
        r1 = r4.length;
        goto L6
    }

    private static int hashCodeForMap(Object r1) {
        if ((r1 instanceof byte[]) == false) goto L7;
        return Arrays.hashCode((byte[]) r1);
    L7:
        return r1.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> mergeMapEntry(a r2, Map<K, V> r3, g.c r4, int r5, int r6, Object r7, int r8, int r9) throws IOException {
        Map<K, V> r10 = r4.forMap(r3);
        int r11 = r2.pushLimit(r2.readRawVarint32());
        Object r0 = null;
    L3:
        int r1 = r2.readTag();
        if (r1 == 0) goto L15;
        if (r1 == r8) goto L7;
        if (r1 == r9) goto L10;
        if (r2.skipField(r1) == true) goto L3;
    L10:
        if (r6 == 11) goto L11;
        r7 = (V) r2.readPrimitiveField(r6);
        goto L3
    L11:
        r2.readMessage((h) r7);
        goto L3
    L7:
        r0 = r2.readPrimitiveField(r5);
    L15:
        r2.checkLastTagWas(0);
        r2.popLimit(r11);
        if (r0 != null) goto L18;
        r0 = primitiveDefaultValue(r5);
    L18:
        if (r7 != 0) goto L20;
        r7 = primitiveDefaultValue(r6);
    L20:
        r10.put(r0, r7);
        return r10;
    }

    private static Object primitiveDefaultValue(int r3) {
        switch(r3) {
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L14;
            case 7: goto L12;
            case 8: goto L10;
            case 9: goto L7;
            case 10: goto L4;
            case 11: goto L4;
            case 12: goto L6;
            case 13: goto L12;
            case 14: goto L12;
            case 15: goto L12;
            case 16: goto L14;
            case 17: goto L12;
            case 18: goto L14;
            default: goto L4;
        };
    L7:
        return "";
    L4:
        throw new IllegalArgumentException("Type: " + r3 + " is not a primitive type.");
    L6:
        return k.EMPTY_BYTES;
    L10:
        return Boolean.FALSE;
    L12:
        return 0;
    L14:
        return 0L;
    L16:
        return Float.valueOf(0.0f);
    L18:
        return Double.valueOf(0.0d);
    }

    public static <K, V> void serializeMapField(CodedOutputByteBufferNano r6, Map<K, V> r7, int r8, int r9, int r10) throws IOException {
        Iterator<Map.Entry<K, V>> r11 = r7.entrySet().iterator();
    L4:
        if (r11.hasNext() == false) goto L11;
        Map.Entry<K, V> r0 = r11.next();
        K r1 = r0.getKey();
        V r2 = r0.getValue();
        if (r1 == null) goto L10;
        if (r2 == null) goto L10;
        int r3 = CodedOutputByteBufferNano.computeFieldSize(1, r9, r1) + CodedOutputByteBufferNano.computeFieldSize(2, r10, r2);
        r6.writeTag(r8, 2);
        r6.writeRawVarint32(r3);
        r6.writeField(1, r9, r1);
        r6.writeField(2, r10, r2);
    L10:
        throw new IllegalStateException("keys and values in maps cannot be null");
    }

    public static String stringDefaultValue(String r2) {
        return new String(r2.getBytes(ISO_8859_1), UTF_8);
    }
}
