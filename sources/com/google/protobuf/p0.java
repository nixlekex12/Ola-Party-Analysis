package com.google.protobuf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.Segment;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class p0<T> implements c1<T> {
    private static final int[] EMPTY_INT_ARRAY = null;
    private static final int ENFORCE_UTF8_MASK = 536870912;
    private static final int FIELD_TYPE_MASK = 267386880;
    private static final int INTS_PER_FIELD = 3;
    private static final int NO_PRESENCE_SENTINEL = 1048575;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 1048575;
    static final int ONEOF_TYPE_OFFSET = 51;
    private static final int REQUIRED_MASK = 268435456;
    private static final Unsafe UNSAFE = null;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final m0 defaultInstance;
    private final p<?> extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final d0 listFieldSchema;
    private final boolean lite;
    private final h0 mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final r0 newInstanceSchema;
    private final Object[] objects;
    private final boolean proto3;
    private final int repeatedFieldOffsetStart;
    private final i1<?, ?> unknownFieldSchema;
    private final boolean useCachedSizeField;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType = null;

        static {
            int[] r0 = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = r0;
            r0[WireFormat.FieldType.BOOL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L21
        L60:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;     // Catch: NoSuchFieldError -> L22
        L44:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L23
        L56:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 4;     // Catch: NoSuchFieldError -> L24
        L62:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 5;     // Catch: NoSuchFieldError -> L25
        L46:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;     // Catch: NoSuchFieldError -> L26
        L50:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 7;     // Catch: NoSuchFieldError -> L27
        L70:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 8;     // Catch: NoSuchFieldError -> L28
        L40:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 9;     // Catch: NoSuchFieldError -> L29
        L64:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 10;     // Catch: NoSuchFieldError -> L30
        L66:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 11;     // Catch: NoSuchFieldError -> L31
        L52:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 12;     // Catch: NoSuchFieldError -> L32
        L58:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 13;     // Catch: NoSuchFieldError -> L33
        L42:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 14;     // Catch: NoSuchFieldError -> L34
        L48:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 15;     // Catch: NoSuchFieldError -> L35
        L68:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 16;     // Catch: NoSuchFieldError -> L36
        L38:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 17;     // Catch: NoSuchFieldError -> L37
            return;
        }
    }

    static {
        EMPTY_INT_ARRAY = new int[0];
        UNSAFE = m1.getUnsafe();
    }

    private p0(int[] r1, Object[] r2, int r3, int r4, m0 r5, boolean r6, boolean r7, int[] r8, int r9, int r10, r0 r11, d0 r12, i1<?, ?> r13, p<?> r14, h0 r15) {
        this.buffer = r1;
        this.objects = r2;
        this.minFieldNumber = r3;
        this.maxFieldNumber = r4;
        this.lite = r5 instanceof GeneratedMessageLite;
        this.proto3 = r6;
        if (r14 != null) goto L5;
    L7:
        boolean r16 = false;
    L8:
        this.hasExtensions = r16;
        this.useCachedSizeField = r7;
        this.intArray = r8;
        this.checkInitializedCount = r9;
        this.repeatedFieldOffsetStart = r10;
        this.newInstanceSchema = r11;
        this.listFieldSchema = r12;
        this.unknownFieldSchema = r13;
        this.extensionSchema = r14;
        this.defaultInstance = r5;
        this.mapFieldSchema = r15;
        return;
    L5:
        if (r14.hasExtensions(r5) == false) goto L7;
        r16 = true;
        goto L8
    }

    private boolean arePresentForEquals(T r1, T r2, int r3) {
        if (isFieldPresent(r1, r3) != isFieldPresent(r2, r3)) goto L5;
        return true;
    L5:
        return false;
    }

    private static <T> boolean booleanAt(T r0, long r1) {
        return m1.getBoolean(r0, r1);
    }

    private static void checkMutable(Object r3) {
        if (isMutable(r3) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Mutating immutable message: " + r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int decodeMapEntry(byte[] r15, int r16, int r17, g0.b<K, V> r18, Map<K, V> r19, e.b r20) throws IOException {
        int r0 = e.decodeVarint32(r15, r16, r20);
        int r1 = r20.int1;
        if (r1 < 0) goto L30;
        if (r1 > (r17 - r0)) goto L30;
        int r11 = r0 + r1;
        K r2 = r18.defaultKey;
        Object r12 = r2;
        Object r13 = r18.defaultValue;
    L7:
        if (r0 >= r11) goto L24;
        int r3 = r0 + 1;
        int r4 = r15[r0];
        if (r4 >= 0) goto L11;
        int r5 = e.decodeVarint32(r4, r15, r3, r20);
        int r6 = r5;
        r4 = r20.int1;
    L12:
        int r7 = r4 >>> 3;
        int r8 = r4 & 7;
        if (r7 != 1) goto L15;
        if (r8 != r18.keyType.getWireType()) goto L23;
        r0 = decodeMapEntryValue(r15, r6, r17, r18.keyType, null, r20);
        r12 = r20.object1;
    L23:
        r0 = e.skipField(r4, r15, r6, r17, r20);
        goto L7
    L15:
        if (r7 != 2) goto L23;
        if (r8 != r18.valueType.getWireType()) goto L23;
        r0 = decodeMapEntryValue(r15, r6, r17, r18.valueType, r18.defaultValue.getClass(), r20);
        r13 = r20.object1;
        goto L7
    L11:
        r6 = r3;
        goto L12
    L24:
        if (r0 != r11) goto L28;
        r19.put(r12, r13);
        return r11;
    L28:
        throw InvalidProtocolBufferException.parseFailure();
    L30:
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    private int decodeMapEntryValue(byte[] r2, int r3, int r4, WireFormat.FieldType r5, Class<?> r6, e.b r7) throws IOException {
        switch(a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r5.ordinal()]) {
            case 1: goto L22;
            case 2: goto L32;
            case 3: goto L19;
            case 4: goto L17;
            case 5: goto L17;
            case 6: goto L16;
            case 7: goto L16;
            case 8: goto L15;
            case 9: goto L12;
            case 10: goto L12;
            case 11: goto L12;
            case 12: goto L10;
            case 13: goto L10;
            case 14: goto L28;
            case 15: goto L8;
            case 16: goto L7;
            case 17: goto L27;
            default: goto L5;
        };
    L7:
        int r8 = e.decodeVarint64(r2, r3, r7);
        long r9 = i.decodeZigZag64(r7.long1);
    L11:
        Object r10 = Long.valueOf(r9);
    L14:
        r7.object1 = r10;
        return r8;
    L8:
        r8 = e.decodeVarint32(r2, r3, r7);
        int r11 = i.decodeZigZag32(r7.int1);
    L13:
        r10 = Integer.valueOf(r11);
        goto L14
    L10:
        r8 = e.decodeVarint64(r2, r3, r7);
        r9 = r7.long1;
        goto L11
    L12:
        r8 = e.decodeVarint32(r2, r3, r7);
        r11 = r7.int1;
        goto L13
    L15:
        Object r12 = Float.valueOf(e.decodeFloat(r2, r3));
    L18:
        r7.object1 = r12;
        return r3 + 4;
    L16:
        Object r13 = Long.valueOf(e.decodeFixed64(r2, r3));
    L20:
        r7.object1 = r13;
        return r3 + 8;
    L17:
        r12 = Integer.valueOf(e.decodeFixed32(r2, r3));
        goto L18
    L19:
        r13 = Double.valueOf(e.decodeDouble(r2, r3));
        goto L20
    L22:
        r8 = e.decodeVarint64(r2, r3, r7);
        if (r7.long1 == 0) goto L25;
        boolean r14 = true;
    L26:
        r10 = Boolean.valueOf(r14);
        goto L14
    L25:
        r14 = false;
        goto L26
    L5:
        throw new RuntimeException("unsupported field type.");
    L27:
        return e.decodeStringRequireUtf8(r2, r3, r7);
    L28:
        return e.decodeMessageField(x0.getInstance().schemaFor(r6), r2, r3, r4, r7);
    L32:
        return e.decodeBytes(r2, r3, r7);
    }

    private static <T> double doubleAt(T r0, long r1) {
        return m1.getDouble(r0, r1);
    }

    private boolean equals(T r8, T r9, int r10) {
        int r0 = typeAndOffsetAt(r10);
        long r1 = offset(r0);
        switch(type(r0)) {
            case 0: goto L116;
            case 1: goto L110;
            case 2: goto L104;
            case 3: goto L98;
            case 4: goto L92;
            case 5: goto L86;
            case 6: goto L80;
            case 7: goto L74;
            case 8: goto L68;
            case 9: goto L62;
            case 10: goto L56;
            case 11: goto L50;
            case 12: goto L44;
            case 13: goto L38;
            case 14: goto L32;
            case 15: goto L26;
            case 16: goto L20;
            case 17: goto L14;
            case 18: goto L12;
            case 19: goto L12;
            case 20: goto L12;
            case 21: goto L12;
            case 22: goto L12;
            case 23: goto L12;
            case 24: goto L12;
            case 25: goto L12;
            case 26: goto L12;
            case 27: goto L12;
            case 28: goto L12;
            case 29: goto L12;
            case 30: goto L12;
            case 31: goto L12;
            case 32: goto L12;
            case 33: goto L12;
            case 34: goto L12;
            case 35: goto L12;
            case 36: goto L12;
            case 37: goto L12;
            case 38: goto L12;
            case 39: goto L12;
            case 40: goto L12;
            case 41: goto L12;
            case 42: goto L12;
            case 43: goto L12;
            case 44: goto L12;
            case 45: goto L12;
            case 46: goto L12;
            case 47: goto L12;
            case 48: goto L12;
            case 49: goto L12;
            case 50: goto L12;
            case 51: goto L6;
            case 52: goto L6;
            case 53: goto L6;
            case 54: goto L6;
            case 55: goto L6;
            case 56: goto L6;
            case 57: goto L6;
            case 58: goto L6;
            case 59: goto L6;
            case 60: goto L6;
            case 61: goto L6;
            case 62: goto L6;
            case 63: goto L6;
            case 64: goto L6;
            case 65: goto L6;
            case 66: goto L6;
            case 67: goto L6;
            case 68: goto L6;
            default: goto L4;
        };
    L4:
        return true;
    L6:
        if (isOneofCaseEqual(r8, r9, r10) == true) goto L8;
        return false;
    L8:
        if (e1.safeEquals(m1.getObject(r8, r1), m1.getObject(r9, r1)) == false) goto L122;
        return true;
    L122:
        return false;
    L12:
        return e1.safeEquals(m1.getObject(r8, r1), m1.getObject(r9, r1));
    L14:
        if (arePresentForEquals(r8, r9, r10) == true) goto L16;
        return false;
    L16:
        if (e1.safeEquals(m1.getObject(r8, r1), m1.getObject(r9, r1)) == false) goto L124;
        return true;
    L124:
        return false;
    L20:
        if (arePresentForEquals(r8, r9, r10) == true) goto L22;
        return false;
    L22:
        if (m1.getLong(r8, r1) != m1.getLong(r9, r1)) goto L126;
        return true;
    L126:
        return false;
    L26:
        if (arePresentForEquals(r8, r9, r10) == true) goto L28;
        return false;
    L28:
        if (m1.getInt(r8, r1) != m1.getInt(r9, r1)) goto L128;
        return true;
    L128:
        return false;
    L32:
        if (arePresentForEquals(r8, r9, r10) == true) goto L34;
        return false;
    L34:
        if (m1.getLong(r8, r1) != m1.getLong(r9, r1)) goto L130;
        return true;
    L130:
        return false;
    L38:
        if (arePresentForEquals(r8, r9, r10) == true) goto L40;
        return false;
    L40:
        if (m1.getInt(r8, r1) != m1.getInt(r9, r1)) goto L132;
        return true;
    L132:
        return false;
    L44:
        if (arePresentForEquals(r8, r9, r10) == true) goto L46;
        return false;
    L46:
        if (m1.getInt(r8, r1) != m1.getInt(r9, r1)) goto L134;
        return true;
    L134:
        return false;
    L50:
        if (arePresentForEquals(r8, r9, r10) == true) goto L52;
        return false;
    L52:
        if (m1.getInt(r8, r1) != m1.getInt(r9, r1)) goto L136;
        return true;
    L136:
        return false;
    L56:
        if (arePresentForEquals(r8, r9, r10) == true) goto L58;
        return false;
    L58:
        if (e1.safeEquals(m1.getObject(r8, r1), m1.getObject(r9, r1)) == false) goto L138;
        return true;
    L138:
        return false;
    L62:
        if (arePresentForEquals(r8, r9, r10) == true) goto L64;
        return false;
    L64:
        if (e1.safeEquals(m1.getObject(r8, r1), m1.getObject(r9, r1)) == false) goto L140;
        return true;
    L140:
        return false;
    L68:
        if (arePresentForEquals(r8, r9, r10) == true) goto L70;
        return false;
    L70:
        if (e1.safeEquals(m1.getObject(r8, r1), m1.getObject(r9, r1)) == false) goto L142;
        return true;
    L142:
        return false;
    L74:
        if (arePresentForEquals(r8, r9, r10) == true) goto L76;
        return false;
    L76:
        if (m1.getBoolean(r8, r1) != m1.getBoolean(r9, r1)) goto L144;
        return true;
    L144:
        return false;
    L80:
        if (arePresentForEquals(r8, r9, r10) == true) goto L82;
        return false;
    L82:
        if (m1.getInt(r8, r1) != m1.getInt(r9, r1)) goto L146;
        return true;
    L146:
        return false;
    L86:
        if (arePresentForEquals(r8, r9, r10) == true) goto L88;
        return false;
    L88:
        if (m1.getLong(r8, r1) != m1.getLong(r9, r1)) goto L148;
        return true;
    L148:
        return false;
    L92:
        if (arePresentForEquals(r8, r9, r10) == true) goto L94;
        return false;
    L94:
        if (m1.getInt(r8, r1) != m1.getInt(r9, r1)) goto L150;
        return true;
    L150:
        return false;
    L98:
        if (arePresentForEquals(r8, r9, r10) == true) goto L100;
        return false;
    L100:
        if (m1.getLong(r8, r1) != m1.getLong(r9, r1)) goto L152;
        return true;
    L152:
        return false;
    L104:
        if (arePresentForEquals(r8, r9, r10) == true) goto L106;
        return false;
    L106:
        if (m1.getLong(r8, r1) != m1.getLong(r9, r1)) goto L154;
        return true;
    L154:
        return false;
    L110:
        if (arePresentForEquals(r8, r9, r10) == true) goto L112;
        return false;
    L112:
        if (Float.floatToIntBits(m1.getFloat(r8, r1)) != Float.floatToIntBits(m1.getFloat(r9, r1))) goto L156;
        return true;
    L156:
        return false;
    L116:
        if (arePresentForEquals(r8, r9, r10) == true) goto L118;
        return false;
    L118:
        if (Double.doubleToLongBits(m1.getDouble(r8, r1)) != Double.doubleToLongBits(m1.getDouble(r9, r1))) goto L158;
        return true;
    L158:
        return false;
    }

    private <UT, UB> UB filterMapUnknownEnumValues(Object r9, int r10, UB r11, i1<UT, UB> r12, Object r13) {
        int r2 = numberAt(r10);
        Object r14 = m1.getObject(r9, offset(typeAndOffsetAt(r10)));
        if (r14 != null) goto L5;
        return r11;
    L5:
        x.e r4 = getEnumFieldVerifier(r10);
        if (r4 != null) goto L9;
        return r11;
    L9:
        return (UB) filterUnknownEnumMap(r10, r2, this.mapFieldSchema.forMutableMapData(r14), r4, r11, r12, r13);
    }

    private <K, V, UT, UB> UB filterUnknownEnumMap(int r5, int r6, Map<K, V> r7, x.e r8, UB r9, i1<UT, UB> r10, Object r11) {
        g0.b<?, ?> r12 = this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(r5));
        Iterator<Map.Entry<K, V>> r13 = r7.entrySet().iterator();
    L4:
        if (r13.hasNext() == false) goto L15;
        Map.Entry<K, V> r0 = r13.next();
        if (r8.isInRange(((Integer) r0.getValue()).intValue()) == true) goto L4;
        if (r9 != null) goto L9;
        r9 = r10.getBuilderFromMessage(r11);
    L9:
        ByteString.g r1 = ByteString.newCodedBuilder(g0.computeSerializedSize(r12, r0.getKey(), r0.getValue()));
        CodedOutputStream r2 = r1.getCodedOutput();
        g0.writeTo(r2, r12, r0.getKey(), r0.getValue());     // Catch: IOException -> L12
        UB r14 = r9;
        r10.addLengthDelimited(r14, r6, r1.build());
        r13.remove();
    L12:
        e = move-exception;
        throw new RuntimeException(e);
    L15:
        return r9;
    }

    private static <T> float floatAt(T r0, long r1) {
        return m1.getFloat(r0, r1);
    }

    private x.e getEnumFieldVerifier(int r2) {
        return (x.e) this.objects[((r2 / 3) * 2) + 1];
    }

    private Object getMapFieldDefaultEntry(int r2) {
        return this.objects[(r2 / 3) * 2];
    }

    private c1 getMessageFieldSchema(int r4) {
        int r5 = (r4 / 3) * 2;
        c1 r0 = (c1) this.objects[r5];
        if (r0 == null) goto L5;
        return r0;
    L5:
        c1<T> r1 = x0.getInstance().schemaFor((Class) this.objects[r5 + 1]);
        this.objects[r5] = r1;
        return r1;
    }

    static j1 getMutableUnknownFields(Object r2) {
        GeneratedMessageLite r3 = (GeneratedMessageLite) r2;
        j1 r0 = r3.unknownFields;
        if (r0 != j1.getDefaultInstance()) goto L6;
        j1 r1 = j1.newInstance();
        r3.unknownFields = r1;
        return r1;
    L6:
        return r0;
    }

    private int getSerializedSizeProto2(T r17) {
        Unsafe r2 = UNSAFE;
        int r3 = 1048575;
        int r5 = 0;
        int r6 = 0;
        int r7 = 1048575;
        int r8 = 0;
    L4:
        if (r5 >= this.buffer.length) goto L231;
        int r9 = typeAndOffsetAt(r5);
        int r10 = numberAt(r5);
        int r11 = type(r9);
        if (r11 > 17) goto L11;
        int r12 = this.buffer[r5 + 2];
        int r14 = r12 & r3;
        int r15 = 1 << (r12 >>> 20);
        if (r14 == r7) goto L19;
        r8 = r2.getInt(r17, r14);
        r7 = r14;
    L19:
        long r13 = offset(r9);
        switch(r11) {
            case 0: goto L227;
            case 1: goto L224;
            case 2: goto L221;
            case 3: goto L218;
            case 4: goto L215;
            case 5: goto L212;
            case 6: goto L209;
            case 7: goto L206;
            case 8: goto L200;
            case 9: goto L197;
            case 10: goto L194;
            case 11: goto L190;
            case 12: goto L186;
            case 13: goto L182;
            case 14: goto L179;
            case 15: goto L175;
            case 16: goto L171;
            case 17: goto L168;
            case 18: goto L164;
            case 19: goto L163;
            case 20: goto L162;
            case 21: goto L161;
            case 22: goto L160;
            case 23: goto L164;
            case 24: goto L163;
            case 25: goto L159;
            case 26: goto L158;
            case 27: goto L157;
            case 28: goto L156;
            case 29: goto L155;
            case 30: goto L154;
            case 31: goto L163;
            case 32: goto L164;
            case 33: goto L153;
            case 34: goto L152;
            case 35: goto L146;
            case 36: goto L141;
            case 37: goto L136;
            case 38: goto L131;
            case 39: goto L126;
            case 40: goto L121;
            case 41: goto L116;
            case 42: goto L111;
            case 43: goto L106;
            case 44: goto L101;
            case 45: goto L96;
            case 46: goto L91;
            case 47: goto L86;
            case 48: goto L81;
            case 49: goto L80;
            case 50: goto L79;
            case 51: goto L77;
            case 52: goto L74;
            case 53: goto L71;
            case 54: goto L68;
            case 55: goto L65;
            case 56: goto L62;
            case 57: goto L59;
            case 58: goto L56;
            case 59: goto L50;
            case 60: goto L47;
            case 61: goto L44;
            case 62: goto L41;
            case 63: goto L38;
            case 64: goto L35;
            case 65: goto L32;
            case 66: goto L29;
            case 67: goto L26;
            case 68: goto L23;
            default: goto L230;
        };
    L79:
        int r4 = this.mapFieldSchema.getSerializedSize(r10, r2.getObject(r17, r13), getMapFieldDefaultEntry(r5));
    L165:
        r6 = r6 + r4;
        goto L230
    L80:
        r4 = e1.computeSizeGroupList(r10, (List) r2.getObject(r17, r13), getMessageFieldSchema(r5));
        goto L165
    L81:
        int r16 = e1.computeSizeSInt64ListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == true) goto L150;
    L151:
        int r18 = (CodedOutputStream.computeTagSize(r10) + CodedOutputStream.computeUInt32SizeNoTag(r16)) + r16;
    L184:
        r6 = r6 + r18;
    L150:
        r2.putInt(r17, r12, r16);
        goto L151
    L86:
        r16 = e1.computeSizeSInt32ListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == false) goto L151;
    L91:
        r16 = e1.computeSizeFixed64ListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == false) goto L151;
    L96:
        r16 = e1.computeSizeFixed32ListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == false) goto L151;
    L101:
        r16 = e1.computeSizeEnumListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == false) goto L151;
    L106:
        r16 = e1.computeSizeUInt32ListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == false) goto L151;
    L111:
        r16 = e1.computeSizeBoolListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == false) goto L151;
    L116:
        r16 = e1.computeSizeFixed32ListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == false) goto L151;
    L121:
        r16 = e1.computeSizeFixed64ListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == false) goto L151;
    L126:
        r16 = e1.computeSizeInt32ListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == false) goto L151;
    L131:
        r16 = e1.computeSizeUInt64ListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == false) goto L151;
    L136:
        r16 = e1.computeSizeInt64ListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == false) goto L151;
    L141:
        r16 = e1.computeSizeFixed32ListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == false) goto L151;
    L146:
        r16 = e1.computeSizeFixed64ListNoTag((List) r2.getObject(r17, r13));
        if (r16 <= 0) goto L230;
        if (this.useCachedSizeField == false) goto L151;
    L152:
        r4 = e1.computeSizeSInt64List(r10, (List) r2.getObject(r17, r13), false);
        goto L165
    L153:
        r4 = e1.computeSizeSInt32List(r10, (List) r2.getObject(r17, r13), false);
        goto L165
    L154:
        r4 = e1.computeSizeEnumList(r10, (List) r2.getObject(r17, r13), false);
        goto L165
    L155:
        r4 = e1.computeSizeUInt32List(r10, (List) r2.getObject(r17, r13), false);
        goto L165
    L156:
        r4 = e1.computeSizeByteStringList(r10, (List) r2.getObject(r17, r13));
        goto L165
    L157:
        r4 = e1.computeSizeMessageList(r10, (List) r2.getObject(r17, r13), getMessageFieldSchema(r5));
        goto L165
    L158:
        r4 = e1.computeSizeStringList(r10, (List) r2.getObject(r17, r13));
        goto L165
    L159:
        r4 = e1.computeSizeBoolList(r10, (List) r2.getObject(r17, r13), false);
        goto L165
    L160:
        r4 = e1.computeSizeInt32List(r10, (List) r2.getObject(r17, r13), false);
        goto L165
    L161:
        r4 = e1.computeSizeUInt64List(r10, (List) r2.getObject(r17, r13), false);
        goto L165
    L162:
        r4 = e1.computeSizeInt64List(r10, (List) r2.getObject(r17, r13), false);
        goto L165
    L163:
        r4 = e1.computeSizeFixed32List(r10, (List) r2.getObject(r17, r13), false);
        goto L165
    L164:
        r4 = e1.computeSizeFixed64List(r10, (List) r2.getObject(r17, r13), false);
        goto L165
    L23:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
    L169:
        r4 = CodedOutputStream.computeGroupSize(r10, (m0) r2.getObject(r17, r13), getMessageFieldSchema(r5));
        goto L165
    L26:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
        long r19 = oneofLongAt(r17, r13);
    L173:
        r4 = CodedOutputStream.computeSInt64Size(r10, r19);
        goto L165
    L29:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
        int r20 = oneofIntAt(r17, r13);
    L177:
        r4 = CodedOutputStream.computeSInt32Size(r10, r20);
        goto L165
    L32:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
    L180:
        r4 = CodedOutputStream.computeSFixed64Size(r10, 0);
        goto L165
    L35:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
    L183:
        r18 = CodedOutputStream.computeSFixed32Size(r10, 0);
        goto L184
    L38:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
        int r21 = oneofIntAt(r17, r13);
    L188:
        r4 = CodedOutputStream.computeEnumSize(r10, r21);
        goto L165
    L41:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
        int r22 = oneofIntAt(r17, r13);
    L192:
        r4 = CodedOutputStream.computeUInt32Size(r10, r22);
        goto L165
    L44:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
    L195:
        r4 = CodedOutputStream.computeBytesSize(r10, (ByteString) r2.getObject(r17, r13));
        goto L165
    L47:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
    L198:
        r4 = e1.computeSizeMessage(r10, r2.getObject(r17, r13), getMessageFieldSchema(r5));
        goto L165
    L50:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
        Object r23 = r2.getObject(r17, r13);
        if ((r23 instanceof ByteString) == false) goto L54;
        r4 = CodedOutputStream.computeBytesSize(r10, (ByteString) r23);
        goto L165
    L54:
        r4 = CodedOutputStream.computeStringSize(r10, (String) r23);
        goto L165
    L56:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
    L207:
        r4 = CodedOutputStream.computeBoolSize(r10, true);
        goto L165
    L59:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
        r18 = CodedOutputStream.computeFixed32Size(r10, 0);
        goto L184
    L62:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
        r4 = CodedOutputStream.computeFixed64Size(r10, 0);
        goto L165
    L65:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
        r4 = CodedOutputStream.computeInt32Size(r10, oneofIntAt(r17, r13));
        goto L165
    L68:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
        r4 = CodedOutputStream.computeUInt64Size(r10, oneofLongAt(r17, r13));
        goto L165
    L71:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
        r4 = CodedOutputStream.computeInt64Size(r10, oneofLongAt(r17, r13));
        goto L165
    L74:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
        r4 = CodedOutputStream.computeFloatSize(r10, 0.0f);
        goto L165
    L77:
        if (isOneofPresent(r17, r10, r5) == false) goto L230;
        r4 = CodedOutputStream.computeDoubleSize(r10, 0.0d);
        goto L165
    L168:
        if ((r8 & r15) == 0) goto L230;
    L171:
        if ((r8 & r15) == 0) goto L230;
        r19 = r2.getLong(r17, r13);
        goto L173
    L175:
        if ((r8 & r15) == 0) goto L230;
        r20 = r2.getInt(r17, r13);
        goto L177
    L179:
        if ((r8 & r15) == 0) goto L230;
    L182:
        if ((r8 & r15) == 0) goto L230;
    L186:
        if ((r8 & r15) == 0) goto L230;
        r21 = r2.getInt(r17, r13);
        goto L188
    L190:
        if ((r8 & r15) == 0) goto L230;
        r22 = r2.getInt(r17, r13);
        goto L192
    L194:
        if ((r8 & r15) == 0) goto L230;
    L197:
        if ((r8 & r15) == 0) goto L230;
    L200:
        if ((r8 & r15) == 0) goto L230;
        Object r24 = r2.getObject(r17, r13);
        if ((r24 instanceof ByteString) == false) goto L204;
        r4 = CodedOutputStream.computeBytesSize(r10, (ByteString) r24);
        goto L165
    L204:
        r4 = CodedOutputStream.computeStringSize(r10, (String) r24);
        goto L165
    L206:
        if ((r8 & r15) == 0) goto L230;
    L209:
        if ((r8 & r15) == 0) goto L230;
        int r25 = CodedOutputStream.computeFixed32Size(r10, 0);
    L229:
        r6 = r6 + r25;
        goto L230
    L212:
        if ((r8 & r15) == 0) goto L230;
        r25 = CodedOutputStream.computeFixed64Size(r10, 0);
        goto L229
    L215:
        if ((r8 & r15) == 0) goto L230;
        r25 = CodedOutputStream.computeInt32Size(r10, r2.getInt(r17, r13));
        goto L229
    L218:
        if ((r8 & r15) == 0) goto L230;
        r25 = CodedOutputStream.computeUInt64Size(r10, r2.getLong(r17, r13));
        goto L229
    L221:
        if ((r8 & r15) == 0) goto L230;
        r25 = CodedOutputStream.computeInt64Size(r10, r2.getLong(r17, r13));
        goto L229
    L224:
        if ((r8 & r15) == 0) goto L230;
        r25 = CodedOutputStream.computeFloatSize(r10, 0.0f);
        goto L229
    L227:
        if ((r8 & r15) == 0) goto L230;
        r25 = CodedOutputStream.computeDoubleSize(r10, 0.0d);
    L230:
        r5 = r5 + 3;
        r3 = 1048575;
        goto L4
    L11:
        if (this.useCachedSizeField == true) goto L13;
    L17:
        r12 = 0;
    L18:
        r15 = 0;
        goto L19
    L13:
        if (r11 < FieldType.DOUBLE_LIST_PACKED.id()) goto L17;
        if (r11 > FieldType.SINT64_LIST_PACKED.id()) goto L17;
        r12 = this.buffer[r5 + 2] & r3;
        goto L18
    L231:
        int r26 = r6 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, r17);
        if (this.hasExtensions == true) goto L234;
        return r26;
    L234:
        return r26 + this.extensionSchema.getExtensions(r17).getSerializedSize();
    }

    private int getSerializedSizeProto3(T r16) {
        Unsafe r2 = UNSAFE;
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r4 >= this.buffer.length) goto L224;
        int r6 = typeAndOffsetAt(r4);
        int r7 = type(r6);
        int r8 = numberAt(r4);
        long r9 = offset(r6);
        if (r7 >= FieldType.DOUBLE_LIST_PACKED.id()) goto L8;
    L10:
        int r10 = 0;
    L12:
        switch(r7) {
            case 0: goto L220;
            case 1: goto L217;
            case 2: goto L213;
            case 3: goto L209;
            case 4: goto L205;
            case 5: goto L202;
            case 6: goto L199;
            case 7: goto L196;
            case 8: goto L191;
            case 9: goto L188;
            case 10: goto L184;
            case 11: goto L180;
            case 12: goto L176;
            case 13: goto L173;
            case 14: goto L170;
            case 15: goto L166;
            case 16: goto L162;
            case 17: goto L159;
            case 18: goto L156;
            case 19: goto L155;
            case 20: goto L154;
            case 21: goto L153;
            case 22: goto L152;
            case 23: goto L156;
            case 24: goto L155;
            case 25: goto L151;
            case 26: goto L150;
            case 27: goto L149;
            case 28: goto L148;
            case 29: goto L147;
            case 30: goto L146;
            case 31: goto L155;
            case 32: goto L156;
            case 33: goto L145;
            case 34: goto L144;
            case 35: goto L138;
            case 36: goto L133;
            case 37: goto L128;
            case 38: goto L123;
            case 39: goto L118;
            case 40: goto L113;
            case 41: goto L108;
            case 42: goto L103;
            case 43: goto L98;
            case 44: goto L93;
            case 45: goto L88;
            case 46: goto L83;
            case 47: goto L78;
            case 48: goto L73;
            case 49: goto L72;
            case 50: goto L71;
            case 51: goto L69;
            case 52: goto L66;
            case 53: goto L63;
            case 54: goto L60;
            case 55: goto L57;
            case 56: goto L54;
            case 57: goto L51;
            case 58: goto L48;
            case 59: goto L42;
            case 60: goto L39;
            case 61: goto L36;
            case 62: goto L33;
            case 63: goto L30;
            case 64: goto L27;
            case 65: goto L24;
            case 66: goto L21;
            case 67: goto L18;
            case 68: goto L15;
            default: goto L222;
        };
    L71:
        int r11 = this.mapFieldSchema.getSerializedSize(r8, m1.getObject(r16, r9), getMapFieldDefaultEntry(r4));
    L157:
        r5 = r5 + r11;
        goto L222
    L72:
        r11 = e1.computeSizeGroupList(r8, listAt(r16, r9), getMessageFieldSchema(r4));
        goto L157
    L73:
        int r12 = e1.computeSizeSInt64ListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == true) goto L142;
    L143:
        r11 = (CodedOutputStream.computeTagSize(r8) + CodedOutputStream.computeUInt32SizeNoTag(r12)) + r12;
    L142:
        r2.putInt(r16, r10, r12);
        goto L143
    L78:
        r12 = e1.computeSizeSInt32ListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == false) goto L143;
    L83:
        r12 = e1.computeSizeFixed64ListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == false) goto L143;
    L88:
        r12 = e1.computeSizeFixed32ListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == false) goto L143;
    L93:
        r12 = e1.computeSizeEnumListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == false) goto L143;
    L98:
        r12 = e1.computeSizeUInt32ListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == false) goto L143;
    L103:
        r12 = e1.computeSizeBoolListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == false) goto L143;
    L108:
        r12 = e1.computeSizeFixed32ListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == false) goto L143;
    L113:
        r12 = e1.computeSizeFixed64ListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == false) goto L143;
    L118:
        r12 = e1.computeSizeInt32ListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == false) goto L143;
    L123:
        r12 = e1.computeSizeUInt64ListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == false) goto L143;
    L128:
        r12 = e1.computeSizeInt64ListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == false) goto L143;
    L133:
        r12 = e1.computeSizeFixed32ListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == false) goto L143;
    L138:
        r12 = e1.computeSizeFixed64ListNoTag((List) r2.getObject(r16, r9));
        if (r12 <= 0) goto L222;
        if (this.useCachedSizeField == false) goto L143;
    L144:
        r11 = e1.computeSizeSInt64List(r8, listAt(r16, r9), false);
        goto L157
    L145:
        r11 = e1.computeSizeSInt32List(r8, listAt(r16, r9), false);
        goto L157
    L146:
        r11 = e1.computeSizeEnumList(r8, listAt(r16, r9), false);
        goto L157
    L147:
        r11 = e1.computeSizeUInt32List(r8, listAt(r16, r9), false);
        goto L157
    L148:
        r11 = e1.computeSizeByteStringList(r8, listAt(r16, r9));
        goto L157
    L149:
        r11 = e1.computeSizeMessageList(r8, listAt(r16, r9), getMessageFieldSchema(r4));
        goto L157
    L150:
        r11 = e1.computeSizeStringList(r8, listAt(r16, r9));
        goto L157
    L151:
        r11 = e1.computeSizeBoolList(r8, listAt(r16, r9), false);
        goto L157
    L152:
        r11 = e1.computeSizeInt32List(r8, listAt(r16, r9), false);
        goto L157
    L153:
        r11 = e1.computeSizeUInt64List(r8, listAt(r16, r9), false);
        goto L157
    L154:
        r11 = e1.computeSizeInt64List(r8, listAt(r16, r9), false);
        goto L157
    L155:
        r11 = e1.computeSizeFixed32List(r8, listAt(r16, r9), false);
        goto L157
    L156:
        r11 = e1.computeSizeFixed64List(r8, listAt(r16, r9), false);
        goto L157
    L15:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
    L160:
        r11 = CodedOutputStream.computeGroupSize(r8, (m0) m1.getObject(r16, r9), getMessageFieldSchema(r4));
        goto L157
    L18:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
        long r13 = oneofLongAt(r16, r9);
    L164:
        r11 = CodedOutputStream.computeSInt64Size(r8, r13);
        goto L157
    L21:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
        int r14 = oneofIntAt(r16, r9);
    L168:
        r11 = CodedOutputStream.computeSInt32Size(r8, r14);
        goto L157
    L24:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
    L171:
        r11 = CodedOutputStream.computeSFixed64Size(r8, 0);
        goto L157
    L27:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
    L174:
        r11 = CodedOutputStream.computeSFixed32Size(r8, 0);
        goto L157
    L30:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
        int r15 = oneofIntAt(r16, r9);
    L178:
        r11 = CodedOutputStream.computeEnumSize(r8, r15);
        goto L157
    L33:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
        int r17 = oneofIntAt(r16, r9);
    L182:
        r11 = CodedOutputStream.computeUInt32Size(r8, r17);
        goto L157
    L36:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
    L185:
        Object r18 = m1.getObject(r16, r9);
    L186:
        r11 = CodedOutputStream.computeBytesSize(r8, (ByteString) r18);
        goto L157
    L39:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
    L189:
        r11 = e1.computeSizeMessage(r8, m1.getObject(r16, r9), getMessageFieldSchema(r4));
        goto L157
    L42:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
        r18 = m1.getObject(r16, r9);
        if ((r18 instanceof ByteString) == true) goto L186;
    L46:
        r11 = CodedOutputStream.computeStringSize(r8, (String) r18);
        goto L157
    L48:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
    L197:
        r11 = CodedOutputStream.computeBoolSize(r8, true);
        goto L157
    L51:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
    L200:
        r11 = CodedOutputStream.computeFixed32Size(r8, 0);
        goto L157
    L54:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
    L203:
        r11 = CodedOutputStream.computeFixed64Size(r8, 0);
        goto L157
    L57:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
        int r19 = oneofIntAt(r16, r9);
    L207:
        r11 = CodedOutputStream.computeInt32Size(r8, r19);
        goto L157
    L60:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
        long r20 = oneofLongAt(r16, r9);
    L211:
        r11 = CodedOutputStream.computeUInt64Size(r8, r20);
        goto L157
    L63:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
        long r21 = oneofLongAt(r16, r9);
    L215:
        r11 = CodedOutputStream.computeInt64Size(r8, r21);
        goto L157
    L66:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
    L218:
        r11 = CodedOutputStream.computeFloatSize(r8, 0.0f);
        goto L157
    L69:
        if (isOneofPresent(r16, r8, r4) == false) goto L222;
    L221:
        r11 = CodedOutputStream.computeDoubleSize(r8, 0.0d);
        goto L157
    L159:
        if (isFieldPresent(r16, r4) == false) goto L222;
    L162:
        if (isFieldPresent(r16, r4) == false) goto L222;
        r13 = m1.getLong(r16, r9);
        goto L164
    L166:
        if (isFieldPresent(r16, r4) == false) goto L222;
        r14 = m1.getInt(r16, r9);
        goto L168
    L170:
        if (isFieldPresent(r16, r4) == false) goto L222;
    L173:
        if (isFieldPresent(r16, r4) == false) goto L222;
    L176:
        if (isFieldPresent(r16, r4) == false) goto L222;
        r15 = m1.getInt(r16, r9);
        goto L178
    L180:
        if (isFieldPresent(r16, r4) == false) goto L222;
        r17 = m1.getInt(r16, r9);
        goto L182
    L184:
        if (isFieldPresent(r16, r4) == false) goto L222;
    L188:
        if (isFieldPresent(r16, r4) == false) goto L222;
    L191:
        if (isFieldPresent(r16, r4) == false) goto L222;
        r18 = m1.getObject(r16, r9);
        if ((r18 instanceof ByteString) == false) goto L46;
    L196:
        if (isFieldPresent(r16, r4) == false) goto L222;
    L199:
        if (isFieldPresent(r16, r4) == false) goto L222;
    L202:
        if (isFieldPresent(r16, r4) == false) goto L222;
    L205:
        if (isFieldPresent(r16, r4) == false) goto L222;
        r19 = m1.getInt(r16, r9);
        goto L207
    L209:
        if (isFieldPresent(r16, r4) == false) goto L222;
        r20 = m1.getLong(r16, r9);
        goto L211
    L213:
        if (isFieldPresent(r16, r4) == false) goto L222;
        r21 = m1.getLong(r16, r9);
        goto L215
    L217:
        if (isFieldPresent(r16, r4) == false) goto L222;
    L220:
        if (isFieldPresent(r16, r4) == true) goto L221;
    L222:
        r4 = r4 + 3;
        goto L4
    L8:
        if (r7 > FieldType.SINT64_LIST_PACKED.id()) goto L10;
        r10 = this.buffer[r4 + 2] & 1048575;
        goto L12
    L224:
        return r5 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, r16);
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(i1<UT, UB> r1, T r2) {
        return r1.getSerializedSize(r1.getFromMessage(r2));
    }

    private static <T> int intAt(T r0, long r1) {
        return m1.getInt(r0, r1);
    }

    private static boolean isEnforceUtf8(int r1) {
        if ((r1 & ENFORCE_UTF8_MASK) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean isFieldPresent(T r9, int r10) {
        int r0 = presenceMaskAndOffsetAt(r10);
        long r1 = 1048575 & r0;
        if (r1 != 1048575) goto L83;
        int r11 = typeAndOffsetAt(r10);
        long r2 = offset(r11);
        switch(type(r11)) {
            case 0: goto L79;
            case 1: goto L75;
            case 2: goto L71;
            case 3: goto L67;
            case 4: goto L63;
            case 5: goto L59;
            case 6: goto L55;
            case 7: goto L53;
            case 8: goto L42;
            case 9: goto L39;
            case 10: goto L37;
            case 11: goto L33;
            case 12: goto L29;
            case 13: goto L25;
            case 14: goto L21;
            case 15: goto L17;
            case 16: goto L13;
            case 17: goto L9;
            default: goto L7;
        };
    L42:
        Object r12 = m1.getObject(r9, r2);
        if ((r12 instanceof String) == false) goto L47;
        return !((String) r12).isEmpty();
    L47:
        if ((r12 instanceof ByteString) == false) goto L51;
        return !ByteString.EMPTY.equals(r12);
    L51:
        throw new IllegalArgumentException();
    L7:
        throw new IllegalArgumentException();
    L9:
        if (m1.getObject(r9, r2) == null) goto L86;
        return true;
    L86:
        return false;
    L13:
        if (m1.getLong(r9, r2) == 0) goto L87;
        return true;
    L87:
        return false;
    L17:
        if (m1.getInt(r9, r2) == 0) goto L88;
        return true;
    L88:
        return false;
    L21:
        if (m1.getLong(r9, r2) == 0) goto L89;
        return true;
    L89:
        return false;
    L25:
        if (m1.getInt(r9, r2) == 0) goto L90;
        return true;
    L90:
        return false;
    L29:
        if (m1.getInt(r9, r2) == 0) goto L91;
        return true;
    L91:
        return false;
    L33:
        if (m1.getInt(r9, r2) == 0) goto L92;
        return true;
    L92:
        return false;
    L37:
        return !ByteString.EMPTY.equals(m1.getObject(r9, r2));
    L39:
        if (m1.getObject(r9, r2) == null) goto L93;
        return true;
    L93:
        return false;
    L53:
        return m1.getBoolean(r9, r2);
    L55:
        if (m1.getInt(r9, r2) == 0) goto L94;
        return true;
    L94:
        return false;
    L59:
        if (m1.getLong(r9, r2) == 0) goto L95;
        return true;
    L95:
        return false;
    L63:
        if (m1.getInt(r9, r2) == 0) goto L96;
        return true;
    L96:
        return false;
    L67:
        if (m1.getLong(r9, r2) == 0) goto L97;
        return true;
    L97:
        return false;
    L71:
        if (m1.getLong(r9, r2) == 0) goto L98;
        return true;
    L98:
        return false;
    L75:
        if (Float.floatToRawIntBits(m1.getFloat(r9, r2)) == 0) goto L99;
        return true;
    L99:
        return false;
    L79:
        if (Double.doubleToRawLongBits(m1.getDouble(r9, r2)) == 0) goto L100;
        return true;
    L100:
        return false;
    L83:
        if ((m1.getInt(r9, r1) & (1 << (r0 >>> 20))) == 0) goto L101;
        return true;
    L101:
        return false;
    }

    private boolean isFieldPresent(T r2, int r3, int r4, int r5, int r6) {
        if (r4 != 1048575) goto L7;
        return isFieldPresent(r2, r3);
    L7:
        if ((r5 & r6) == 0) goto L9;
        return true;
    L9:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isInitialized(Object r2, int r3, c1 r4) {
        return r4.isInitialized(m1.getObject(r2, offset(r3)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean isListInitialized(Object r4, int r5, int r6) {
        List r7 = (List) m1.getObject(r4, offset(r5));
        if (r7.isEmpty() == false) goto L5;
        return true;
    L5:
        c1 r8 = getMessageFieldSchema(r6);
        int r1 = 0;
    L7:
        if (r1 >= r7.size()) goto L12;
        if (r8.isInitialized(r7.get(r1)) == false) goto L10;
        r1 = r1 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.google.protobuf.c1] */
    private boolean isMapInitialized(T r4, int r5, int r6) {
        Map<?, ?> r7 = this.mapFieldSchema.forMapData(m1.getObject(r4, offset(r5)));
        if (r7.isEmpty() == false) goto L5;
        return true;
    L5:
        Object r8 = getMapFieldDefaultEntry(r6);
        if (this.mapFieldSchema.forMapMetadata(r8).valueType.getJavaType() == WireFormat.JavaType.MESSAGE) goto L8;
        return true;
    L8:
        ?? r9 = 0;
        Iterator<?> r10 = r7.values().iterator();
    L10:
        if (r10.hasNext() == false) goto L18;
        Object r11 = r10.next();
        r9 = r9;
        if (r9 != 0) goto L15;
        r9 = x0.getInstance().schemaFor(r11.getClass());
    L15:
        if (r9.isInitialized(r11) == true) goto L10;
        return false;
    L18:
        return true;
    }

    private static boolean isMutable(Object r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        if ((r1 instanceof GeneratedMessageLite) == true) goto L8;
        return true;
    L8:
        return ((GeneratedMessageLite) r1).isMutable();
    }

    private boolean isOneofCaseEqual(T r3, T r4, int r5) {
        long r0 = presenceMaskAndOffsetAt(r5) & 1048575;
        if (m1.getInt(r3, r0) != m1.getInt(r4, r0)) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean isOneofPresent(T r3, int r4, int r5) {
        if (m1.getInt(r3, presenceMaskAndOffsetAt(r5) & 1048575) != r4) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean isRequired(int r1) {
        if ((r1 & REQUIRED_MASK) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    private static List<?> listAt(Object r0, long r1) {
        return (List) m1.getObject(r0, r1);
    }

    private static <T> long longAt(T r0, long r1) {
        return m1.getLong(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends t.c<ET>> void mergeFromHelper(i1<UT, UB> r19, p<ET> r20, T r21, b1 r22, o r23) throws IOException {
        i1 r7 = r19;
        T r15 = r21;
        o r6 = r23;
        Object r5 = null;
        Object r9 = null;
    L240:
        int r2 = r22.getFieldNumber();     // Catch: Throwable -> L216
        int r3 = positionForFieldNumber(r2);     // Catch: Throwable -> L216
        if (r3 < 0) goto L6;
        T r10 = r15;
        int r11 = typeAndOffsetAt(r3);     // Catch: Throwable -> L213
        switch(type(r11)) {
            case 0: goto L169;
            case 1: goto L168;
            case 2: goto L167;
            case 3: goto L166;
            case 4: goto L165;
            case 5: goto L164;
            case 6: goto L163;
            case 7: goto L162;
            case 8: goto L161;
            case 9: goto L160;
            case 10: goto L159;
            case 11: goto L158;
            case 12: goto L151;
            case 13: goto L150;
            case 14: goto L149;
            case 15: goto L148;
            case 16: goto L146;
            case 17: goto L144;
            case 18: goto L143;
            case 19: goto L142;
            case 20: goto L141;
            case 21: goto L140;
            case 22: goto L139;
            case 23: goto L138;
            case 24: goto L137;
            case 25: goto L136;
            case 26: goto L135;
            case 27: goto L134;
            case 28: goto L133;
            case 29: goto L132;
            case 30: goto L131;
            case 31: goto L130;
            case 32: goto L129;
            case 33: goto L128;
            case 34: goto L127;
            case 35: goto L125;
            case 36: goto L123;
            case 37: goto L121;
            case 38: goto L119;
            case 39: goto L117;
            case 40: goto L115;
            case 41: goto L113;
            case 42: goto L111;
            case 43: goto L109;
            case 44: goto L107;
            case 45: goto L105;
            case 46: goto L103;
            case 47: goto L101;
            case 48: goto L99;
            case 49: goto L93;
            case 50: goto L89;
            case 51: goto L85;
            case 52: goto L84;
            case 53: goto L83;
            case 54: goto L82;
            case 55: goto L81;
            case 56: goto L80;
            case 57: goto L79;
            case 58: goto L78;
            case 59: goto L76;
            case 60: goto L75;
            case 61: goto L74;
            case 62: goto L73;
            case 63: goto L66;
            case 64: goto L65;
            case 65: goto L64;
            case 66: goto L62;
            case 67: goto L61;
            case 68: goto L244;
            default: goto L55;
        };
    L55:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        if (r5 == null) goto L242;
        r5 = r5;
    L233:
        if (r7.mergeOneFieldFrom(r5, r22) == false) goto L179;
    L210:
        r15 = r10;
        r6 = r6;
        r7 = r7;
        goto L240
    L179:
        int r0 = this.checkInitializedCount;
        Object r4 = r5;
    L181:
        if (r0 >= this.repeatedFieldOffsetStart) goto L183;
        r4 = filterMapUnknownEnumValues(r21, this.intArray[r0], r4, r19, r21);
        r0 = r0 + 1;
        goto L181
    L183:
        if (r4 == null) goto L267;
        r7.setBuilderToMessage(r10, r4);
        return;
    L267:
        return;
    L211:
        th = th;
    L219:
        int r8 = this.checkInitializedCount;
        Object r12 = r5;
    L221:
        if (r8 >= this.repeatedFieldOffsetStart) goto L223;
        r12 = filterMapUnknownEnumValues(r21, this.intArray[r8], r12, r19, r21);
        r8 = r8 + 1;
        goto L221
    L223:
        if (r12 == null) goto L225;
        r7.setBuilderToMessage(r10, r12);
    L225:
        throw th;
    L189:
        if (r7.shouldDiscardUnknownFields(r22) == true) goto L191;
        if (r5 != null) goto L202;
        r5 = r7.getBuilderFromMessage(r10);     // Catch: Throwable -> L211
    L202:
        if (r7.mergeOneFieldFrom(r5, r22) == true) goto L210;
        int r1 = this.checkInitializedCount;
        Object r13 = r5;
    L205:
        if (r1 >= this.repeatedFieldOffsetStart) goto L207;
        r13 = filterMapUnknownEnumValues(r21, this.intArray[r1], r13, r19, r21);
        r1 = r1 + 1;
        goto L205
    L207:
        if (r13 == null) goto L269;
        r7.setBuilderToMessage(r10, r13);
        return;
    L269:
        return;
    L191:
        if (r22.skipField() == true) goto L210;
        int r14 = this.checkInitializedCount;
        Object r16 = r5;
    L194:
        if (r14 >= this.repeatedFieldOffsetStart) goto L196;
        r16 = filterMapUnknownEnumValues(r21, this.intArray[r14], r16, r19, r21);
        r14 = r14 + 1;
        goto L194
    L196:
        if (r16 == null) goto L268;
        r7.setBuilderToMessage(r10, r16);
        return;
    L268:
        return;
    L242:
        r5 = r7.getBuilderFromMessage(r10);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L233
    L172:
        th = th;
    L173:
        r5 = r5;
    L174:
        r5 = r5;
        goto L189
    L61:
        m1.putObject(r10, offset(r11), Long.valueOf(r22.readSInt64()));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
    L63:
        setOneofPresent(r10, r2, r3);     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
    L77:
        r5 = r5;
        r6 = r6;
    L92:
        r7 = r7;
    L171:
        r5 = r5;
        goto L210
    L62:
        m1.putObject(r10, offset(r11), Integer.valueOf(r22.readSInt32()));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L64:
        m1.putObject(r10, offset(r11), Long.valueOf(r22.readSFixed64()));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L65:
        m1.putObject(r10, offset(r11), Integer.valueOf(r22.readSFixed32()));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L66:
        int r17 = r22.readEnum();     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        x.e r18 = getEnumFieldVerifier(r3);     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        if (r18 != null) goto L69;
    L72:
        m1.putObject(r10, offset(r11), Integer.valueOf(r17));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L69:
        if (r18.isInRange(r17) == true) goto L72;
        r5 = e1.storeUnknownEnum(r10, r2, r17, r5, r7);     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        r6 = r6;
        r7 = r7;
        goto L210
    L73:
        m1.putObject(r10, offset(r11), Integer.valueOf(r22.readUInt32()));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L74:
        m1.putObject(r10, offset(r11), r22.readBytes());     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L75:
        m0 r24 = (m0) mutableOneofMessageFieldForMerge(r10, r2, r3);     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        r22.mergeMessageField(r24, getMessageFieldSchema(r3), r6);     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
    L60:
        storeOneofMessageField(r10, r2, r3, r24);     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L77
    L76:
        readString(r10, r11, r22);     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L78:
        m1.putObject(r10, offset(r11), Boolean.valueOf(r22.readBool()));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L79:
        m1.putObject(r10, offset(r11), Integer.valueOf(r22.readFixed32()));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L80:
        m1.putObject(r10, offset(r11), Long.valueOf(r22.readFixed64()));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L81:
        m1.putObject(r10, offset(r11), Integer.valueOf(r22.readInt32()));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L82:
        m1.putObject(r10, offset(r11), Long.valueOf(r22.readUInt64()));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L83:
        m1.putObject(r10, offset(r11), Long.valueOf(r22.readInt64()));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L84:
        m1.putObject(r10, offset(r11), Float.valueOf(r22.readFloat()));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L85:
        m1.putObject(r10, offset(r11), Double.valueOf(r22.readDouble()));     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        goto L63
    L89:
        r5 = r5;
        r6 = r6;
        mergeMap(r21, r3, getMapFieldDefaultEntry(r3), r23, r22);     // Catch: Throwable -> L96 InvalidProtocolBufferException.InvalidWireTypeException -> L98
    L98:
        r7 = r7;
    L96:
        th = th;
        r7 = r7;
        goto L173
        goto L187
    L93:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        readGroupList(r21, offset(r11), r22, getMessageFieldSchema(r3), r23);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L99:
        List<Long> r25 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L100:
        r22.readSInt64List(r25);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L101:
        List<Integer> r26 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L102:
        r22.readSInt32List(r26);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L103:
        List<Long> r27 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L104:
        r22.readSFixed64List(r27);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L105:
        List<Integer> r28 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L106:
        r22.readSFixed32List(r28);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L107:
        List<Integer> r29 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        r22.readEnumList(r29);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        x.e r30 = getEnumFieldVerifier(r3);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L108:
        r5 = e1.filterUnknownEnumList(r21, r2, r29, r30, r5, r19);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L210
    L109:
        List<Integer> r31 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L110:
        r22.readUInt32List(r31);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L111:
        List<Boolean> r32 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L112:
        r22.readBoolList(r32);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L113:
        List<Integer> r33 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L114:
        r22.readFixed32List(r33);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L115:
        List<Long> r34 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L116:
        r22.readFixed64List(r34);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L117:
        List<Integer> r35 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L118:
        r22.readInt32List(r35);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L119:
        List<Long> r36 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L120:
        r22.readUInt64List(r36);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L121:
        List<Long> r37 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L122:
        r22.readInt64List(r37);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L123:
        List<Float> r38 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L124:
        r22.readFloatList(r38);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L125:
        List<Double> r39 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L126:
        r22.readDoubleList(r39);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L127:
        r25 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L100
    L128:
        r26 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L102
    L129:
        r27 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L104
    L130:
        r28 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L106
    L131:
        r29 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        r22.readEnumList(r29);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        r30 = getEnumFieldVerifier(r3);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L108
    L132:
        r31 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L110
    L133:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        r22.readBytesList(this.listFieldSchema.mutableListAt(r10, offset(r11)));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L134:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        readMessageList(r21, r11, r22, getMessageFieldSchema(r3), r23);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L135:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        readStringList(r10, r11, r22);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L136:
        r32 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L112
    L137:
        r33 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L114
    L138:
        r34 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L116
    L139:
        r35 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L118
    L140:
        r36 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L120
    L141:
        r37 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L122
    L142:
        r38 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L124
    L143:
        r39 = this.listFieldSchema.mutableListAt(r10, offset(r11));     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L126
    L144:
        r6 = r6;
        m0 r40 = (m0) mutableMessageFieldForMerge(r10, r3);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        r22.mergeGroupField(r40, getMessageFieldSchema(r3), r6);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L145:
        storeMessageField(r10, r3, r40);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L146:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putLong(r10, offset(r11), r22.readSInt64());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
    L147:
        setFieldPresent(r10, r3);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L171
    L148:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putInt(r10, offset(r11), r22.readSInt32());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L149:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putLong(r10, offset(r11), r22.readSFixed64());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L150:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putInt(r10, offset(r11), r22.readSFixed32());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L151:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        int r41 = r22.readEnum();     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        x.e r42 = getEnumFieldVerifier(r3);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        if (r42 != null) goto L154;
    L157:
        m1.putInt(r10, offset(r11), r41);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L154:
        if (r42.isInRange(r41) == true) goto L157;
        r5 = e1.storeUnknownEnum(r10, r2, r41, r5, r7);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L210
    L158:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putInt(r10, offset(r11), r22.readUInt32());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L159:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putObject(r10, offset(r11), r22.readBytes());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L160:
        r6 = r6;
        r40 = (m0) mutableMessageFieldForMerge(r10, r3);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        r22.mergeMessageField(r40, getMessageFieldSchema(r3), r6);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L145
    L161:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        readString(r10, r11, r22);     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L162:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putBoolean(r10, offset(r11), r22.readBool());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L163:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putInt(r10, offset(r11), r22.readFixed32());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L164:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putLong(r10, offset(r11), r22.readFixed64());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L165:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putInt(r10, offset(r11), r22.readInt32());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L166:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putLong(r10, offset(r11), r22.readUInt64());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L167:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putLong(r10, offset(r11), r22.readInt64());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L168:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putFloat(r10, offset(r11), r22.readFloat());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L169:
        r5 = r5;
        r6 = r6;
        r7 = r7;
        m1.putDouble(r10, offset(r11), r22.readDouble());     // Catch: Throwable -> L172 InvalidProtocolBufferException.InvalidWireTypeException -> L227
        goto L147
    L244:
        r24 = (m0) mutableOneofMessageFieldForMerge(r10, r2, r3);     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
        r22.mergeGroupField(r24, getMessageFieldSchema(r3), r6);     // Catch: Throwable -> L87 InvalidProtocolBufferException.InvalidWireTypeException -> L228
    L87:
        th = th;
    L215:
        r7 = r7;
    L187:
        r6 = r6;
        r7 = r7;
    L213:
        th = th;
        goto L215
    L6:
        if (r2 == Integer.MAX_VALUE) goto L7;
    L49:
        th = th;
        r10 = r15;
        goto L215
    L15:
        if (this.hasExtensions == true) goto L17;
        Object r110 = null;
    L19:
        if (r110 == null) goto L29;
        if (r9 == null) goto L238;
        Object r43 = r9;
    L26:
        T r44 = r15;
        r5 = r20.parseExtension(r21, r22, r110, r23, r43, r5, r19);     // Catch: Throwable -> L47
        r9 = r43;
    L28:
        r15 = r44;
    L47:
        th = th;
        r10 = r44;
        goto L215
    L238:
        r43 = r20.getMutableExtensions(r21);     // Catch: Throwable -> L23
    L23:
        th = th;
    L218:
        r7 = r7;
        r10 = r15;
        goto L219
    L29:
        r44 = r15;
        if (r7.shouldDiscardUnknownFields(r22) == true) goto L32;
        if (r5 != null) goto L37;
        r5 = r7.getBuilderFromMessage(r44);     // Catch: Throwable -> L47
    L37:
        if (r7.mergeOneFieldFrom(r5, r22) == true) goto L28;
    L39:
        int r45 = this.checkInitializedCount;
        Object r46 = r5;
    L41:
        if (r45 >= this.repeatedFieldOffsetStart) goto L43;
        r46 = filterMapUnknownEnumValues(r21, this.intArray[r45], r46, r19, r21);
        r45 = r45 + 1;
        r44 = r44;
        goto L41
    L43:
        T r111 = r44;
        if (r46 == null) goto L266;
        r7.setBuilderToMessage(r111, r46);
        return;
    L266:
        return;
    L32:
        if (r22.skipField() == false) goto L39;
    L17:
        r110 = r20.findExtensionByNumber(r6, this.defaultInstance, r2);     // Catch: Throwable -> L49
        goto L19
    L7:
        int r47 = this.checkInitializedCount;
        Object r48 = r5;
    L9:
        if (r47 >= this.repeatedFieldOffsetStart) goto L11;
        r48 = filterMapUnknownEnumValues(r21, this.intArray[r47], r48, r19, r21);
        r47 = r47 + 1;
        goto L9
    L11:
        if (r48 == null) goto L265;
        r7.setBuilderToMessage(r15, r48);
        return;
    L265:
        return;
    L216:
        th = th;
        goto L218
    }

    private final <K, V> void mergeMap(Object r5, int r6, Object r7, o r8, b1 r9) throws IOException {
        long r0 = offset(typeAndOffsetAt(r6));
        Object r10 = m1.getObject(r5, r0);
        if (r10 != null) goto L6;
        r10 = this.mapFieldSchema.newMapField(r7);
        m1.putObject(r5, r0, r10);
    L8:
        r9.readMap(this.mapFieldSchema.forMutableMapData(r10), this.mapFieldSchema.forMapMetadata(r7), r8);
        return;
    L6:
        if (this.mapFieldSchema.isImmutable(r10) == false) goto L8;
        Object r2 = this.mapFieldSchema.newMapField(r7);
        this.mapFieldSchema.mergeFrom(r2, r10);
        m1.putObject(r5, r0, r2);
        r10 = r2;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void mergeMessage(T r6, T r7, int r8) {
        if (isFieldPresent(r7, r8) == true) goto L5;
        return;
    L5:
        long r0 = offset(typeAndOffsetAt(r8));
        Unsafe r2 = UNSAFE;
        Object r3 = r2.getObject(r7, r0);
        if (r3 == null) goto L21;
        c1 r9 = getMessageFieldSchema(r8);
        if (isFieldPresent(r6, r8) == false) goto L10;
        Object r10 = r2.getObject(r6, r0);
        if (isMutable(r10) == true) goto L18;
        Object r4 = r9.newInstance();
        r9.mergeFrom(r4, r10);
        r2.putObject(r6, r0, r4);
        r10 = r4;
    L18:
        r9.mergeFrom(r10, r3);
        return;
    L10:
        if (isMutable(r3) == true) goto L12;
        r2.putObject(r6, r0, r3);
    L13:
        setFieldPresent(r6, r8);
        return;
    L12:
        Object r5 = r9.newInstance();
        r9.mergeFrom(r5, r3);
        r2.putObject(r6, r0, r5);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + numberAt(r8) + " is present but null: " + r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void mergeOneofMessage(T r7, T r8, int r9) {
        int r0 = numberAt(r9);
        if (isOneofPresent(r8, r0, r9) == true) goto L5;
        return;
    L5:
        long r1 = offset(typeAndOffsetAt(r9));
        Unsafe r3 = UNSAFE;
        Object r4 = r3.getObject(r8, r1);
        if (r4 == null) goto L21;
        c1 r10 = getMessageFieldSchema(r9);
        if (isOneofPresent(r7, r0, r9) == false) goto L10;
        Object r11 = r3.getObject(r7, r1);
        if (isMutable(r11) == true) goto L18;
        Object r2 = r10.newInstance();
        r10.mergeFrom(r2, r11);
        r3.putObject(r7, r1, r2);
        r11 = r2;
    L18:
        r10.mergeFrom(r11, r4);
        return;
    L10:
        if (isMutable(r4) == true) goto L12;
        r3.putObject(r7, r1, r4);
    L13:
        setOneofPresent(r7, r0, r9);
        return;
    L12:
        Object r5 = r10.newInstance();
        r10.mergeFrom(r5, r4);
        r3.putObject(r7, r1, r5);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + numberAt(r9) + " is present but null: " + r8);
    }

    private void mergeSingleField(T r6, T r7, int r8) {
        int r0 = typeAndOffsetAt(r8);
        long r1 = offset(r0);
        int r3 = numberAt(r8);
        switch(type(r0)) {
            case 0: goto L61;
            case 1: goto L58;
            case 2: goto L55;
            case 3: goto L52;
            case 4: goto L49;
            case 5: goto L46;
            case 6: goto L43;
            case 7: goto L40;
            case 8: goto L37;
            case 9: goto L35;
            case 10: goto L33;
            case 11: goto L30;
            case 12: goto L27;
            case 13: goto L24;
            case 14: goto L21;
            case 15: goto L18;
            case 16: goto L15;
            case 17: goto L35;
            case 18: goto L13;
            case 19: goto L13;
            case 20: goto L13;
            case 21: goto L13;
            case 22: goto L13;
            case 23: goto L13;
            case 24: goto L13;
            case 25: goto L13;
            case 26: goto L13;
            case 27: goto L13;
            case 28: goto L13;
            case 29: goto L13;
            case 30: goto L13;
            case 31: goto L13;
            case 32: goto L13;
            case 33: goto L13;
            case 34: goto L13;
            case 35: goto L13;
            case 36: goto L13;
            case 37: goto L13;
            case 38: goto L13;
            case 39: goto L13;
            case 40: goto L13;
            case 41: goto L13;
            case 42: goto L13;
            case 43: goto L13;
            case 44: goto L13;
            case 45: goto L13;
            case 46: goto L13;
            case 47: goto L13;
            case 48: goto L13;
            case 49: goto L13;
            case 50: goto L12;
            case 51: goto L10;
            case 52: goto L10;
            case 53: goto L10;
            case 54: goto L10;
            case 55: goto L10;
            case 56: goto L10;
            case 57: goto L10;
            case 58: goto L10;
            case 59: goto L10;
            case 60: goto L8;
            case 61: goto L6;
            case 62: goto L6;
            case 63: goto L6;
            case 64: goto L6;
            case 65: goto L6;
            case 66: goto L6;
            case 67: goto L6;
            case 68: goto L8;
            default: goto L88;
        };
    L8:
        mergeOneofMessage(r6, r7, r8);
        return;
    L12:
        e1.mergeMap(this.mapFieldSchema, r6, r7, r1);
        return;
    L13:
        this.listFieldSchema.mergeListsAt(r6, r7, r1);
        return;
    L35:
        mergeMessage(r6, r7, r8);
        return;
    L88:
        return;
    L6:
        if (isOneofPresent(r7, r3, r8) == false) goto L65;
    L11:
        m1.putObject(r6, r1, m1.getObject(r7, r1));
        setOneofPresent(r6, r3, r8);
        return;
    L65:
        return;
    L10:
        if (isOneofPresent(r7, r3, r8) == true) goto L11;
        return;
    L15:
        if (isFieldPresent(r7, r8) == false) goto L71;
    L56:
        m1.putLong(r6, r1, m1.getLong(r7, r1));
    L63:
        setFieldPresent(r6, r8);
        return;
    L71:
        return;
    L18:
        if (isFieldPresent(r7, r8) == false) goto L72;
    L50:
        m1.putInt(r6, r1, m1.getInt(r7, r1));
        goto L63
    L72:
        return;
    L21:
        if (isFieldPresent(r7, r8) == true) goto L56;
        return;
    L24:
        if (isFieldPresent(r7, r8) == true) goto L50;
        return;
    L27:
        if (isFieldPresent(r7, r8) == true) goto L50;
        return;
    L30:
        if (isFieldPresent(r7, r8) == true) goto L50;
        return;
    L33:
        if (isFieldPresent(r7, r8) == false) goto L77;
    L38:
        m1.putObject(r6, r1, m1.getObject(r7, r1));
        goto L63
    L77:
        return;
    L37:
        if (isFieldPresent(r7, r8) == true) goto L38;
        return;
    L40:
        if (isFieldPresent(r7, r8) == false) goto L80;
        m1.putBoolean(r6, r1, m1.getBoolean(r7, r1));
        goto L63
    L80:
        return;
    L43:
        if (isFieldPresent(r7, r8) == true) goto L50;
        return;
    L46:
        if (isFieldPresent(r7, r8) == true) goto L56;
        return;
    L49:
        if (isFieldPresent(r7, r8) == true) goto L50;
        return;
    L52:
        if (isFieldPresent(r7, r8) == true) goto L56;
        return;
    L55:
        if (isFieldPresent(r7, r8) == true) goto L56;
        return;
    L58:
        if (isFieldPresent(r7, r8) == false) goto L86;
        m1.putFloat(r6, r1, m1.getFloat(r7, r1));
        goto L63
    L86:
        return;
    L61:
        if (isFieldPresent(r7, r8) == false) goto L87;
        m1.putDouble(r6, r1, m1.getDouble(r7, r1));
        goto L63
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object mutableMessageFieldForMerge(T r4, int r5) {
        c1 r0 = getMessageFieldSchema(r5);
        long r1 = offset(typeAndOffsetAt(r5));
        if (isFieldPresent(r4, r5) == false) goto L5;
        Object r6 = UNSAFE.getObject(r4, r1);
        if (isMutable(r6) == false) goto L9;
        return r6;
    L9:
        Object r7 = r0.newInstance();
        if (r6 == null) goto L12;
        r0.mergeFrom(r7, r6);
    L12:
        return r7;
    L5:
        return r0.newInstance();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object mutableOneofMessageFieldForMerge(T r4, int r5, int r6) {
        c1 r0 = getMessageFieldSchema(r6);
        if (isOneofPresent(r4, r5, r6) == false) goto L5;
        Object r7 = UNSAFE.getObject(r4, offset(typeAndOffsetAt(r6)));
        if (isMutable(r7) == false) goto L9;
        return r7;
    L9:
        Object r8 = r0.newInstance();
        if (r7 == null) goto L12;
        r0.mergeFrom(r8, r7);
    L12:
        return r8;
    L5:
        return r0.newInstance();
    }

    static <T> p0<T> newSchema(Class<T> r6, k0 r7, r0 r8, d0 r9, i1<?, ?> r10, p<?> r11, h0 r12) {
        if ((r7 instanceof a1) == false) goto L7;
        return newSchemaForRawMessageInfo((a1) r7, r8, r9, r10, r11, r12);
    L7:
        return newSchemaForMessageInfo((g1) r7, r8, r9, r10, r11, r12);
    }

    static <T> p0<T> newSchemaForMessageInfo(g1 r20, r0 r21, d0 r22, i1<?, ?> r23, p<?> r24, h0 r25) {
        if (r20.getSyntax() != ProtoSyntax.PROTO3) goto L5;
        boolean r10 = true;
    L6:
        s[] r0 = r20.getFields();
        if (r0.length != 0) goto L9;
        int r7 = 0;
        int r8 = 0;
    L10:
        int r1 = r0.length;
        int[] r5 = new int[r1 * 3];
        Object[] r6 = new Object[r1 * 2];
        int r2 = r0.length;
        int r3 = 0;
        int r4 = 0;
        int r9 = 0;
    L12:
        if (r3 >= r2) goto L22;
        s r13 = r0[r3];
        if (r13.getType() != FieldType.MAP) goto L17;
        r4 = r4 + 1;
    L21:
        r3 = r3 + 1;
        goto L12
    L17:
        if (r13.getType().id() < 18) goto L21;
        if (r13.getType().id() > 49) goto L21;
        r9 = r9 + 1;
        goto L21
    L22:
        int[] r11 = null;
        if (r4 <= 0) goto L25;
        int[] r12 = new int[r4];
    L26:
        if (r9 <= 0) goto L28;
        r11 = new int[r9];
    L28:
        int[] r14 = r20.getCheckInitialized();
        if (r14 != null) goto L31;
        r14 = EMPTY_INT_ARRAY;
    L31:
        int r15 = 0;
        int r16 = 0;
        int r17 = 0;
        int r18 = 0;
        int r19 = 0;
    L33:
        if (r15 >= r0.length) goto L49;
        s r26 = r0[r15];
        int r110 = r26.getFieldNumber();
        storeFieldData(r26, r5, r16, r6);
        if (r17 >= r14.length) goto L40;
        if (r14[r17] != r110) goto L40;
        r14[r17] = r16;
        r17 = r17 + 1;
    L40:
        if (r26.getType() != FieldType.MAP) goto L44;
        r12[r18] = r16;
        r18 = r18 + 1;
    L48:
        r15 = r15 + 1;
        r16 = r16 + 3;
        goto L33
    L44:
        if (r26.getType().id() < 18) goto L48;
        if (r26.getType().id() > 49) goto L48;
        r11[r19] = (int) m1.objectFieldOffset(r26.getField());
        r19 = r19 + 1;
        goto L48
    L49:
        if (r12 != null) goto L51;
        r12 = EMPTY_INT_ARRAY;
    L51:
        if (r11 != null) goto L53;
        r11 = EMPTY_INT_ARRAY;
    L53:
        int[] r111 = new int[(r14.length + r12.length) + r11.length];
        System.arraycopy(r14, 0, r111, 0, r14.length);
        System.arraycopy(r12, 0, r111, r14.length, r12.length);
        System.arraycopy(r11, 0, r111, r14.length + r12.length, r11.length);
        return new p0(r5, r6, r7, r8, r20.getDefaultInstance(), r10, true, r111, r14.length, r14.length + r12.length, r21, r22, r23, r24, r25);
    L25:
        r12 = null;
        goto L26
    L9:
        r7 = r0[0].getFieldNumber();
        r8 = r0[r0.length - 1].getFieldNumber();
        goto L10
    L5:
        r10 = false;
        goto L6
    }

    static <T> p0<T> newSchemaForRawMessageInfo(a1 r34, r0 r35, d0 r36, i1<?, ?> r37, p<?> r38, h0 r39) {
        if (r34.getSyntax() != ProtoSyntax.PROTO3) goto L5;
        boolean r10 = true;
    L6:
        String r0 = r34.getStringInfo();
        int r1 = r0.length();
        char r5 = 55296;
        if (r0.charAt(0) < 55296) goto L12;
        int r4 = 1;
    L9:
        int r6 = r4 + 1;
        if (r0.charAt(r4) < 55296) goto L13;
        r4 = r6;
    L13:
        int r7 = r6 + 1;
        int r8 = r0.charAt(r6);
        if (r8 < 55296) goto L20;
        int r9 = r8 & 8191;
        int r11 = 13;
    L16:
        int r12 = r7 + 1;
        char r13 = r0.charAt(r7);
        if (r13 < 55296) goto L19;
        r9 = r9 | ((r13 & 8191) << r11);
        r11 = r11 + 13;
        r7 = r12;
        goto L16
    L19:
        r8 = r9 | (r13 << r11);
        r7 = r12;
    L20:
        if (r8 != 0) goto L22;
        int[] r14 = EMPTY_INT_ARRAY;
        int r15 = 0;
        int r16 = 0;
        int r17 = 0;
        int r18 = 0;
        int r19 = 0;
        int r110 = 0;
        int r111 = 0;
    L79:
        Unsafe r112 = UNSAFE;
        Object[] r113 = r34.getObjects();
        Class<?> r2 = r34.getDefaultInstance().getClass();
        int[] r20 = new int[r18 * 3];
        Object[] r114 = new Object[r18 * 2];
        int r21 = r110 + r19;
        int r22 = r110;
        int r23 = r21;
        int r115 = 0;
        int r24 = 0;
    L80:
        if (r7 >= r1) goto L195;
        int r25 = r7 + 1;
        int r26 = r0.charAt(r7);
        if (r26 < r5) goto L88;
        int r27 = r26 & 8191;
        int r3 = r25;
        int r28 = 13;
    L84:
        int r29 = r3 + 1;
        char r30 = r0.charAt(r3);
        if (r30 < r5) goto L87;
        r27 = r27 | ((r30 & 8191) << r28);
        r28 = r28 + 13;
        r3 = r29;
        goto L84
    L87:
        r26 = r27 | (r30 << r28);
        int r31 = r29;
    L89:
        int r210 = r31 + 1;
        int r32 = r0.charAt(r31);
        if (r32 < r5) goto L96;
        int r33 = r32 & 8191;
        int r40 = r210;
        int r211 = 13;
    L92:
        int r212 = r40 + 1;
        char r41 = r0.charAt(r40);
        int r213 = r1;
        if (r41 < 55296) goto L95;
        r33 = r33 | ((r41 & 8191) << r211);
        r211 = r211 + 13;
        r40 = r212;
        r1 = r213;
        goto L92
    L95:
        r32 = r33 | (r41 << r211);
        int r42 = r212;
    L97:
        int r43 = r32 & 255;
        int r214 = r110;
        if ((r32 & Segment.SHARE_MINIMUM) == 0) goto L100;
        r14[r115] = r24;
        r115 = r115 + 1;
    L100:
        int r310 = r115;
        if (r43 < ONEOF_TYPE_OFFSET) goto L129;
        int r116 = r42 + 1;
        int r44 = r0.charAt(r42);
        char r117 = 55296;
        if (r44 < 55296) goto L109;
        int r45 = r44 & 8191;
        int r311 = 13;
    L105:
        int r312 = r116 + 1;
        char r118 = r0.charAt(r116);
        if (r118 < r117) goto L108;
        r45 = r45 | ((r118 & 8191) << r311);
        r311 = r311 + 13;
        r116 = r312;
        r117 = 55296;
        goto L105
    L108:
        r44 = r45 | (r118 << r311);
        r116 = r312;
    L109:
        int r119 = r43 - 51;
        int r313 = r116;
        if (r119 != 9) goto L112;
    L118:
        int r120 = r111 + 1;
        r114[((r24 / 3) * 2) + 1] = r113[r111];
    L119:
        r111 = r120;
    L120:
        int r46 = r44 * 2;
        Object r121 = r113[r46];
        if ((r121 instanceof Field) == false) goto L123;
        Field r122 = (Field) r121;
    L124:
        int r47 = (int) r112.objectFieldOffset(r122);
        int r48 = r46 + 1;
        Object r49 = r113[r48];
        if ((r49 instanceof Field) == false) goto L127;
        Field r50 = (Field) r49;
    L128:
        int r51 = (int) r112.objectFieldOffset(r50);
        r0 = r0;
        r10 = r10;
        r114 = r114;
        int r215 = r313;
        int r123 = r51;
        int r52 = r47;
        int r53 = 0;
    L186:
        int r124 = r24 + 1;
        r20[r24] = r26;
        int r54 = r124 + 1;
        if ((r32 & 512) == 0) goto L189;
        int r125 = ENFORCE_UTF8_MASK;
    L191:
        if ((r32 & 256) == 0) goto L193;
        int r55 = REQUIRED_MASK;
    L194:
        r20[r124] = ((r55 | r125) | (r43 << 20)) | r52;
        r24 = r54 + 1;
        r20[r54] = (r53 << 20) | r123;
        r10 = r10;
        r114 = r114;
        r16 = r16;
        r110 = r214;
        r1 = r213;
        r7 = r215;
        r115 = r310;
        r0 = r0;
        r17 = r17;
        r5 = 55296;
        goto L80
    L193:
        r55 = 0;
        goto L194
    L189:
        r125 = 0;
        goto L191
    L127:
        r50 = reflectField(r2, (String) r49);
        r113[r48] = r50;
        goto L128
    L123:
        r122 = reflectField(r2, (String) r121);
        r113[r46] = r122;
        goto L124
    L112:
        if (r119 == 17) goto L118;
        if (r119 != 12) goto L120;
        if (r10 == true) goto L120;
        r120 = r111 + 1;
        r114[((r24 / 3) * 2) + 1] = r113[r111];
        goto L119
    L129:
        int r56 = r111 + 1;
        Field r57 = reflectField(r2, (String) r113[r111]);
        if (r43 != 9) goto L132;
    L157:
        r114[((r24 / 3) * 2) + 1] = r57.getType();
    L158:
        int r126 = r56;
    L159:
        r52 = (int) r112.objectFieldOffset(r57);
        int r216 = r126;
        if ((r32 & 4096) != 4096) goto L162;
        boolean r58 = true;
    L163:
        if (r58 == true) goto L165;
    L179:
        r123 = 1048575;
        r215 = r42;
        r53 = 0;
    L181:
        if (r43 >= 18) goto L183;
    L185:
        r111 = r216;
        goto L186
    L183:
        if (r43 > 49) goto L185;
        r14[r23] = r52;
        r23 = r23 + 1;
        goto L185
    L165:
        if (r43 > 17) goto L179;
        int r59 = r42 + 1;
        int r60 = r0.charAt(r42);
        if (r60 < 55296) goto L173;
        int r61 = r60 & 8191;
        int r217 = 13;
    L169:
        r215 = r59 + 1;
        char r62 = r0.charAt(r59);
        if (r62 < 55296) goto L172;
        r61 = r61 | ((r62 & 8191) << r217);
        r217 = r217 + 13;
        r59 = r215;
        goto L169
    L172:
        r60 = r61 | (r62 << r217);
    L174:
        int r63 = (r15 * 2) + (r60 / 32);
        Object r127 = r113[r63];
        if ((r127 instanceof Field) == false) goto L177;
        Field r128 = (Field) r127;
    L178:
        r53 = r60 % 32;
        r123 = (int) r112.objectFieldOffset(r128);
        goto L181
    L177:
        r128 = reflectField(r2, (String) r127);
        r113[r63] = r128;
        goto L178
    L173:
        r215 = r59;
        goto L174
    L162:
        r58 = false;
        goto L163
    L132:
        if (r43 == 17) goto L157;
        if (r43 != 27) goto L137;
    L155:
        int r218 = r56 + 1;
        r114[((r24 / 3) * 2) + 1] = r113[r56];
    L156:
        r126 = r218;
        goto L159
    L137:
        if (r43 == 49) goto L155;
        if (r43 != 12) goto L142;
    L153:
        if (r10 == true) goto L158;
        r218 = r56 + 1;
        r114[((r24 / 3) * 2) + 1] = r113[r56];
        goto L156
    L142:
        if (r43 == 30) goto L153;
        if (r43 == 44) goto L153;
        if (r43 != 50) goto L158;
        int r129 = r22 + 1;
        r14[r22] = r24;
        int r219 = (r24 / 3) * 2;
        int r220 = r56 + 1;
        r114[r219] = r113[r56];
        if ((r32 & 2048) == 0) goto L152;
        r56 = r220 + 1;
        r114[r219 + 1] = r113[r220];
        r22 = r129;
        goto L158
    L152:
        r22 = r129;
        r126 = r220;
        goto L159
    L96:
        r213 = r1;
        r42 = r210;
        goto L97
    L88:
        r31 = r25;
        goto L89
    L195:
        int r221 = r110;
        int r130 = r16;
        return new p0(r20, r114, r130, r17, r34.getDefaultInstance(), r10, false, r14, r221, r21, r35, r36, r37, r38, r39);
    L22:
        int r64 = r7 + 1;
        int r65 = r0.charAt(r7);
        if (r65 < 55296) goto L29;
        int r66 = r65 & 8191;
        int r67 = 13;
    L25:
        int r68 = r64 + 1;
        char r69 = r0.charAt(r64);
        if (r69 < 55296) goto L28;
        r66 = r66 | ((r69 & 8191) << r67);
        r67 = r67 + 13;
        r64 = r68;
        goto L25
    L28:
        r65 = r66 | (r69 << r67);
        r64 = r68;
    L29:
        int r70 = r64 + 1;
        int r71 = r0.charAt(r64);
        if (r71 < 55296) goto L36;
        int r72 = r71 & 8191;
        int r73 = 13;
    L32:
        int r131 = r70 + 1;
        char r74 = r0.charAt(r70);
        if (r74 < 55296) goto L35;
        r72 = r72 | ((r74 & 8191) << r73);
        r73 = r73 + 13;
        r70 = r131;
        goto L32
    L35:
        r71 = r72 | (r74 << r73);
        r70 = r131;
    L36:
        int r75 = r70 + 1;
        r16 = r0.charAt(r70);
        if (r16 < 55296) goto L43;
        int r76 = r16 & 8191;
        int r132 = 13;
    L39:
        int r133 = r75 + 1;
        char r77 = r0.charAt(r75);
        if (r77 < 55296) goto L42;
        r76 = r76 | ((r77 & 8191) << r132);
        r132 = r132 + 13;
        r75 = r133;
        goto L39
    L42:
        r16 = r76 | (r77 << r132);
        r75 = r133;
    L43:
        int r134 = r75 + 1;
        r17 = r0.charAt(r75);
        if (r17 < 55296) goto L50;
        int r78 = r17 & 8191;
        int r135 = 13;
    L46:
        int r136 = r134 + 1;
        char r137 = r0.charAt(r134);
        if (r137 < 55296) goto L49;
        r78 = r78 | ((r137 & 8191) << r135);
        r135 = r135 + 13;
        r134 = r136;
        goto L46
    L49:
        r17 = r78 | (r137 << r135);
        r134 = r136;
    L50:
        int r138 = r134 + 1;
        r18 = r0.charAt(r134);
        if (r18 < 55296) goto L57;
        int r139 = r18 & 8191;
        int r140 = 13;
    L53:
        int r141 = r138 + 1;
        char r142 = r0.charAt(r138);
        if (r142 < 55296) goto L56;
        r139 = r139 | ((r142 & 8191) << r140);
        r140 = r140 + 13;
        r138 = r141;
        goto L53
    L56:
        r18 = r139 | (r142 << r140);
        r138 = r141;
    L57:
        int r143 = r138 + 1;
        r19 = r0.charAt(r138);
        if (r19 < 55296) goto L64;
        int r144 = r19 & 8191;
        int r145 = 13;
    L60:
        int r146 = r143 + 1;
        char r147 = r0.charAt(r143);
        if (r147 < 55296) goto L63;
        r144 = r144 | ((r147 & 8191) << r145);
        r145 = r145 + 13;
        r143 = r146;
        goto L60
    L63:
        r19 = r144 | (r147 << r145);
        r143 = r146;
    L64:
        int r148 = r143 + 1;
        int r149 = r0.charAt(r143);
        if (r149 < 55296) goto L71;
        int r150 = r149 & 8191;
        int r151 = 13;
    L67:
        int r152 = r148 + 1;
        char r153 = r0.charAt(r148);
        if (r153 < 55296) goto L70;
        r150 = r150 | ((r153 & 8191) << r151);
        r151 = r151 + 13;
        r148 = r152;
        goto L67
    L70:
        r149 = r150 | (r153 << r151);
        r148 = r152;
    L71:
        int r154 = r148 + 1;
        r110 = r0.charAt(r148);
        if (r110 < 55296) goto L78;
        int r155 = r110 & 8191;
        int r156 = 13;
    L74:
        int r157 = r154 + 1;
        char r158 = r0.charAt(r154);
        if (r158 < 55296) goto L77;
        r155 = r155 | ((r158 & 8191) << r156);
        r156 = r156 + 13;
        r154 = r157;
        goto L74
    L77:
        r110 = r155 | (r158 << r156);
        r154 = r157;
    L78:
        r14 = new int[(r110 + r19) + r149];
        r111 = (r65 * 2) + r71;
        r15 = r65;
        r7 = r154;
        goto L79
    L12:
        r6 = 1;
        goto L13
    L5:
        r10 = false;
        goto L6
    }

    private int numberAt(int r2) {
        return this.buffer[r2];
    }

    private static long offset(int r2) {
        return r2 & 1048575;
    }

    private static <T> boolean oneofBooleanAt(T r0, long r1) {
        return ((Boolean) m1.getObject(r0, r1)).booleanValue();
    }

    private static <T> double oneofDoubleAt(T r0, long r1) {
        return ((Double) m1.getObject(r0, r1)).doubleValue();
    }

    private static <T> float oneofFloatAt(T r0, long r1) {
        return ((Float) m1.getObject(r0, r1)).floatValue();
    }

    private static <T> int oneofIntAt(T r0, long r1) {
        return ((Integer) m1.getObject(r0, r1)).intValue();
    }

    private static <T> long oneofLongAt(T r0, long r1) {
        return ((Long) m1.getObject(r0, r1)).longValue();
    }

    private <K, V> int parseMapField(T r10, byte[] r11, int r12, int r13, int r14, long r15, e.b r17) throws IOException {
        Unsafe r3 = UNSAFE;
        Object r4 = getMapFieldDefaultEntry(r14);
        Object r5 = r3.getObject(r10, r15);
        if (this.mapFieldSchema.isImmutable(r5) == false) goto L6;
        Object r6 = this.mapFieldSchema.newMapField(r4);
        this.mapFieldSchema.mergeFrom(r6, r5);
        r3.putObject(r10, r15, r6);
        r5 = r6;
    L6:
        return decodeMapEntry(r11, r12, r13, this.mapFieldSchema.forMapMetadata(r4), this.mapFieldSchema.forMutableMapData(r5), r17);
    }

    private int parseOneofField(T r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, long r26, int r28, e.b r29) throws IOException {
        Unsafe r11 = UNSAFE;
        long r12 = this.buffer[r28 + 2] & 1048575;
        switch(r25) {
            case 51: goto L60;
            case 52: goto L56;
            case 53: goto L52;
            case 54: goto L52;
            case 55: goto L49;
            case 56: goto L47;
            case 57: goto L44;
            case 58: goto L38;
            case 59: goto L26;
            case 60: goto L23;
            case 61: goto L21;
            case 62: goto L49;
            case 63: goto L12;
            case 64: goto L44;
            case 65: goto L47;
            case 66: goto L10;
            case 67: goto L8;
            case 68: goto L6;
            default: goto L96;
        };
    L8:
        if (r23 != 0) goto L83;
        int r2 = e.decodeVarint64(r18, r19, r29);
        long r3 = i.decodeZigZag64(r29.long1);
    L54:
        Object r4 = Long.valueOf(r3);
    L55:
        r11.putObject(r17, r26, r4);
    L63:
        r11.putInt(r17, r12, r22);
        return r2;
    L83:
        return r19;
    L10:
        if (r23 != 0) goto L84;
        r2 = e.decodeVarint32(r18, r19, r29);
        int r5 = i.decodeZigZag32(r29.int1);
    L51:
        r4 = Integer.valueOf(r5);
        goto L55
    L84:
        return r19;
    L12:
        if (r23 != 0) goto L85;
        int r6 = e.decodeVarint32(r18, r19, r29);
        int r7 = r29.int1;
        x.e r8 = getEnumFieldVerifier(r28);
        if (r8 != null) goto L16;
    L19:
        r11.putObject(r17, r26, Integer.valueOf(r7));
        r11.putInt(r17, r12, r22);
    L80:
        return r6;
    L16:
        if (r8.isInRange(r7) == true) goto L19;
        getMutableUnknownFields(r17).storeField(r21, Long.valueOf(r7));
        goto L80
    L85:
        return r19;
    L21:
        if (r23 != 2) goto L86;
        r2 = e.decodeBytes(r18, r19, r29);
        r4 = r29.object1;
        goto L55
    L86:
        return r19;
    L23:
        if (r23 != 2) goto L87;
        Object r13 = mutableOneofMessageFieldForMerge(r17, r22, r28);
        int r9 = e.mergeMessageField(r13, getMessageFieldSchema(r28), r18, r19, r20, r29);
    L25:
        storeOneofMessageField(r17, r22, r28, r13);
        return r9;
    L87:
        return r19;
    L26:
        if (r23 != 2) goto L88;
        r2 = e.decodeVarint32(r18, r19, r29);
        int r10 = r29.int1;
        if (r10 != 0) goto L31;
        r4 = "";
        goto L55
    L31:
        if ((r24 & ENFORCE_UTF8_MASK) != 0) goto L33;
    L37:
        r11.putObject(r17, r26, new String(r18, r2, r10, x.UTF_8));
        r2 = r2 + r10;
        goto L63
    L33:
        if (Utf8.isValidUtf8(r18, r2, r2 + r10) == true) goto L37;
        throw InvalidProtocolBufferException.invalidUtf8();
    L88:
        return r19;
    L38:
        if (r23 != 0) goto L89;
        r2 = e.decodeVarint64(r18, r19, r29);
        if (r29.long1 == 0) goto L42;
        boolean r15 = true;
    L43:
        r4 = Boolean.valueOf(r15);
        goto L55
    L42:
        r15 = false;
        goto L43
    L89:
        return r19;
    L44:
        if (r23 != 5) goto L90;
        Object r14 = Integer.valueOf(e.decodeFixed32(r18, r19));
    L58:
        r11.putObject(r17, r26, r14);
        r2 = r19 + 4;
        goto L63
    L90:
        return r19;
    L49:
        if (r23 != 0) goto L92;
        r2 = e.decodeVarint32(r18, r19, r29);
        r5 = r29.int1;
        goto L51
    L92:
        return r19;
    L52:
        if (r23 != 0) goto L93;
        r2 = e.decodeVarint64(r18, r19, r29);
        r3 = r29.long1;
        goto L54
    L93:
        return r19;
    L56:
        if (r23 != 5) goto L94;
        r14 = Float.valueOf(e.decodeFloat(r18, r19));
        goto L58
    L94:
        return r19;
    L6:
        if (r23 != 3) goto L65;
        r13 = mutableOneofMessageFieldForMerge(r17, r22, r28);
        r9 = e.mergeGroupField(r13, getMessageFieldSchema(r28), r18, r19, r20, (r21 & (-8)) | 4, r29);
        goto L25
    L65:
        return r19;
    L47:
        if (r23 != 1) goto L91;
        Object r16 = Long.valueOf(e.decodeFixed64(r18, r19));
    L62:
        r11.putObject(r17, r26, r16);
        r2 = r19 + 8;
        goto L63
    L91:
        return r19;
    L60:
        if (r23 != 1) goto L95;
        r16 = Double.valueOf(e.decodeDouble(r18, r19));
        goto L62
    L95:
        return r19;
    L96:
        return r19;
    }

    @CanIgnoreReturnValue
    private int parseProto3Message(T r31, byte[] r32, int r33, int r34, e.b r35) throws IOException {
        p0<T> this = this;
        r31 = r31;
        r32 = r32;
        r34 = r34;
        r35 = r35;
        checkMutable(r31);
        Unsafe r9 = UNSAFE;
        int r10 = -1;
        int r0 = r33;
        int r1 = -1;
        int r2 = 0;
        int r6 = 0;
        int r7 = 1048575;
    L3:
        if (r0 >= r34) goto L115;
        int r3 = r0 + 1;
        byte r4 = r32[r0];
        if (r4 >= 0) goto L7;
        int r5 = e.decodeVarint32(r4, r32, r3, r35);
        int r17 = r35.int1;
    L8:
        int r8 = r17 >>> 3;
        int r11 = r17 & 7;
        if (r8 <= r1) goto L11;
        int r12 = this.positionForFieldNumber(r8, r2 / 3);
    L12:
        int r13 = r12;
        if (r13 == r10) goto L14;
        int r14 = this.buffer[r13 + 1];
        int r15 = type(r14);
        Unsafe r18 = r9;
        long r16 = offset(r14);
        if (r15 > 17) goto L80;
        int r19 = this.buffer[r13 + 2];
        boolean r20 = true;
        int r21 = 1 << (r19 >>> 20);
        int r110 = r19 & 1048575;
        if (r110 == r7) goto L25;
        if (r7 == 1048575) goto L21;
        long r22 = r7;
        Unsafe r23 = r18;
        r23.putInt(r31, r22, r6);
    L22:
        if (r110 == 1048575) goto L24;
        r6 = r23.getInt(r31, r110);
    L24:
        Unsafe r111 = r23;
        r7 = r110;
    L27:
        switch(r15) {
            case 0: goto L75;
            case 1: goto L71;
            case 2: goto L67;
            case 3: goto L67;
            case 4: goto L63;
            case 5: goto L60;
            case 6: goto L57;
            case 7: goto L50;
            case 8: goto L44;
            case 9: goto L41;
            case 10: goto L37;
            case 11: goto L63;
            case 12: goto L34;
            case 13: goto L57;
            case 14: goto L60;
            case 15: goto L31;
            case 16: goto L29;
            default: goto L28;
        };
    L29:
        if (r11 != 0) goto L28;
        int r112 = e.decodeVarint64(r32, r5, r35);
        long r24 = i.decodeZigZag64(r35.long1);
        int r113 = r13;
        int r114 = r8;
    L70:
        r111.putLong(r31, r16, r24);
        r6 = r6 | r21;
        r9 = r111;
        r2 = r113;
        r0 = r112;
    L93:
        r1 = r114;
        r10 = -1;
        r34 = r34;
        goto L3
    L31:
        r113 = r13;
        r114 = r8;
        if (r11 != 0) goto L79;
        r0 = e.decodeVarint32(r32, r5, r35);
        int r25 = i.decodeZigZag32(r35.int1);
    L66:
        r111.putInt(r31, r16, r25);
    L78:
        r6 = r6 | r21;
    L92:
        r9 = r111;
        r2 = r113;
    L79:
        int r26 = r5;
        Unsafe r28 = r111;
        int r27 = r113;
    L113:
        r0 = e.decodeUnknownField(r17, r32, r26, r34, getMutableUnknownFields(r31), r35);
        r1 = r114;
        r2 = r27;
    L114:
        r9 = r28;
        r10 = -1;
        goto L3
    L34:
        r113 = r13;
        r114 = r8;
        if (r11 != 0) goto L79;
    L65:
        r0 = e.decodeVarint32(r32, r5, r35);
        r25 = r35.int1;
        goto L66
    L37:
        r113 = r13;
        r114 = r8;
        if (r11 != 2) goto L79;
        r0 = e.decodeBytes(r32, r5, r35);
    L40:
        r111.putObject(r31, r16, r35.object1);
        goto L78
    L41:
        r113 = r13;
        r114 = r8;
        if (r11 != 2) goto L79;
        Object r29 = this.mutableMessageFieldForMerge(r31, r113);
        r0 = e.mergeMessageField(r29, this.getMessageFieldSchema(r113), r32, r5, r34, r35);
        this.storeMessageField(r31, r113, r29);
        goto L78
    L44:
        r113 = r13;
        r114 = r8;
        if (r11 != 2) goto L79;
        if ((r14 & ENFORCE_UTF8_MASK) != 0) goto L49;
        r0 = e.decodeString(r32, r5, r35);
        goto L40
    L49:
        r0 = e.decodeStringRequireUtf8(r32, r5, r35);
        goto L40
    L50:
        r113 = r13;
        r114 = r8;
        if (r11 != 0) goto L79;
        r0 = e.decodeVarint64(r32, r5, r35);
        if (r35.long1 != 0) goto L56;
        r20 = false;
    L56:
        m1.putBoolean(r31, r16, r20);
        goto L78
    L57:
        r113 = r13;
        r114 = r8;
        if (r11 != 5) goto L79;
        r111.putInt(r31, r16, e.decodeFixed32(r32, r5));
    L74:
        r0 = r5 + 4;
        goto L78
    L60:
        r113 = r13;
        r114 = r8;
        if (r11 != 1) goto L79;
        r111.putLong(r31, r16, e.decodeFixed64(r32, r5));
        r0 = r5 + 8;
        goto L78
    L63:
        r113 = r13;
        r114 = r8;
        if (r11 != 0) goto L79;
    L67:
        r113 = r13;
        r114 = r8;
        if (r11 != 0) goto L79;
        r112 = e.decodeVarint64(r32, r5, r35);
        r24 = r35.long1;
        goto L70
    L71:
        r113 = r13;
        r114 = r8;
        if (r11 != 5) goto L79;
        m1.putFloat(r31, r16, e.decodeFloat(r32, r5));
        goto L74
    L75:
        r113 = r13;
        r114 = r8;
        if (r11 != 1) goto L79;
        m1.putDouble(r31, r16, e.decodeDouble(r32, r5));
        r0 = r5 + 8;
    L28:
        r113 = r13;
        r114 = r8;
        goto L79
    L21:
        r23 = r18;
        goto L22
    L25:
        r111 = r18;
        goto L27
    L80:
        r114 = r8;
        r113 = r13;
        r111 = r18;
        if (r15 != 27) goto L96;
        if (r11 != 2) goto L94;
        x.i r30 = (x.i) r111.getObject(r31, r16);
        if (r30.isModifiable() == true) goto L91;
        int r36 = r30.size();
        if (r36 != 0) goto L89;
        int r37 = 10;
    L90:
        r30 = r30.mutableCopyWithCapacity(r37);
        r111.putObject(r31, r16, r30);
        goto L91
    L89:
        r37 = r36 * 2;
    L91:
        r0 = e.decodeMessageList(this.getMessageFieldSchema(r113), r17, r32, r5, r34, r30, r35);
        r6 = r6;
        goto L92
    L94:
        int r115 = r5;
        int r210 = r6;
        int r211 = r7;
        r28 = r111;
        r27 = r113;
    L107:
        r26 = r115;
    L108:
        r6 = r210;
        r7 = r211;
        goto L113
    L96:
        if (r15 > 49) goto L100;
        int r116 = r5;
        r210 = r6;
        r211 = r7;
        r28 = r111;
        r27 = r113;
        r0 = parseRepeatedField(r31, r32, r5, r34, r17, r114, r11, r113, r14, r15, r16, r35);
        if (r0 == r116) goto L112;
    L99:
        r1 = r114;
        r2 = r27;
        r6 = r210;
        r7 = r211;
    L112:
        r26 = r0;
        goto L108
    L100:
        r115 = r5;
        r210 = r6;
        r211 = r7;
        r28 = r111;
        r27 = r113;
        if (r15 == 50) goto L103;
        r0 = parseOneofField(r31, r32, r115, r34, r17, r114, r11, r14, r15, r16, r27, r35);
        if (r0 == r115) goto L112;
    L103:
        if (r11 != 2) goto L107;
        r0 = parseMapField(r31, r32, r115, r34, r27, r16, r35);
        if (r0 == r115) goto L112;
    L14:
        r26 = r5;
        r114 = r8;
        r28 = r9;
        r27 = 0;
        goto L113
    L11:
        r12 = this.positionForFieldNumber(r8);
        goto L12
    L7:
        r17 = r4;
        r5 = r3;
        goto L8
    L115:
        int r212 = r6;
        Unsafe r213 = r9;
        if (r7 == 1048575) goto L119;
        r213.putInt(r31, r7, r212);
    L119:
        if (r0 != r34) goto L122;
        return r0;
    L122:
        throw InvalidProtocolBufferException.parseFailure();
    }

    private int parseRepeatedField(T r14, byte[] r15, int r16, int r17, int r18, int r19, int r20, int r21, long r22, int r24, long r25, e.b r27) throws IOException {
        Unsafe r9 = UNSAFE;
        x.i r10 = (x.i) r9.getObject(r14, r25);
        if (r10.isModifiable() == true) goto L10;
        int r11 = r10.size();
        if (r11 != 0) goto L7;
        int r12 = 10;
    L8:
        r10 = r10.mutableCopyWithCapacity(r12);
        r9.putObject(r14, r25, r10);
        goto L10
    L7:
        r12 = r11 * 2;
    L10:
        switch(r24) {
            case 18: goto L61;
            case 19: goto L57;
            case 20: goto L53;
            case 21: goto L53;
            case 22: goto L49;
            case 23: goto L45;
            case 24: goto L41;
            case 25: goto L37;
            case 26: goto L32;
            case 27: goto L30;
            case 28: goto L28;
            case 29: goto L49;
            case 30: goto L23;
            case 31: goto L41;
            case 32: goto L45;
            case 33: goto L19;
            case 34: goto L15;
            case 35: goto L61;
            case 36: goto L57;
            case 37: goto L53;
            case 38: goto L53;
            case 39: goto L49;
            case 40: goto L45;
            case 41: goto L41;
            case 42: goto L37;
            case 43: goto L49;
            case 44: goto L23;
            case 45: goto L41;
            case 46: goto L45;
            case 47: goto L19;
            case 48: goto L15;
            case 49: goto L13;
            default: goto L118;
        };
    L15:
        if (r20 == 2) goto L82;
        if (r20 != 0) goto L105;
        return e.decodeSInt64List(r18, r15, r16, r17, r10, r27);
    L105:
        return r16;
    L82:
        return e.decodePackedSInt64List(r15, r16, r10, r27);
    L19:
        if (r20 == 2) goto L84;
        if (r20 != 0) goto L106;
        return e.decodeSInt32List(r18, r15, r16, r17, r10, r27);
    L106:
        return r16;
    L84:
        return e.decodePackedSInt32List(r15, r16, r10, r27);
    L23:
        if (r20 != 2) goto L25;
        int r2 = e.decodePackedVarint32List(r15, r16, r10, r27);
    L27:
        x.i r23 = r10;
        e1.filterUnknownEnumList(r14, r19, r23, getEnumFieldVerifier(r21), null, this.unknownFieldSchema);
        return r2;
    L25:
        if (r20 != 0) goto L107;
        r2 = e.decodeVarint32List(r18, r15, r16, r17, r10, r27);
        goto L27
    L107:
        return r16;
    L28:
        if (r20 != 2) goto L108;
        return e.decodeBytesList(r18, r15, r16, r17, r10, r27);
    L108:
        return r16;
    L30:
        if (r20 != 2) goto L109;
        return e.decodeMessageList(getMessageFieldSchema(r21), r18, r15, r16, r17, r10, r27);
    L109:
        return r16;
    L32:
        if (r20 != 2) goto L110;
        long r1 = r22 & 536870912;
        x.i r26 = r10;
        if (r1 != 0) goto L90;
        return e.decodeStringList(r18, r15, r16, r17, r26, r27);
    L90:
        return e.decodeStringListRequireUtf8(r18, r15, r16, r17, r26, r27);
    L110:
        return r16;
    L37:
        if (r20 == 2) goto L91;
        if (r20 != 0) goto L111;
        return e.decodeBoolList(r18, r15, r16, r17, r10, r27);
    L111:
        return r16;
    L91:
        return e.decodePackedBoolList(r15, r16, r10, r27);
    L41:
        if (r20 == 2) goto L93;
        if (r20 != 5) goto L112;
        return e.decodeFixed32List(r18, r15, r16, r17, r10, r27);
    L112:
        return r16;
    L93:
        return e.decodePackedFixed32List(r15, r16, r10, r27);
    L45:
        if (r20 == 2) goto L95;
        if (r20 != 1) goto L113;
        return e.decodeFixed64List(r18, r15, r16, r17, r10, r27);
    L113:
        return r16;
    L95:
        return e.decodePackedFixed64List(r15, r16, r10, r27);
    L49:
        if (r20 == 2) goto L97;
        if (r20 != 0) goto L114;
        return e.decodeVarint32List(r18, r15, r16, r17, r10, r27);
    L114:
        return r16;
    L97:
        return e.decodePackedVarint32List(r15, r16, r10, r27);
    L53:
        if (r20 == 2) goto L99;
        if (r20 != 0) goto L115;
        return e.decodeVarint64List(r18, r15, r16, r17, r10, r27);
    L115:
        return r16;
    L99:
        return e.decodePackedVarint64List(r15, r16, r10, r27);
    L57:
        if (r20 == 2) goto L101;
        if (r20 != 5) goto L116;
        return e.decodeFloatList(r18, r15, r16, r17, r10, r27);
    L116:
        return r16;
    L101:
        return e.decodePackedFloatList(r15, r16, r10, r27);
    L61:
        if (r20 == 2) goto L103;
        if (r20 != 1) goto L117;
        return e.decodeDoubleList(r18, r15, r16, r17, r10, r27);
    L117:
        return r16;
    L103:
        return e.decodePackedDoubleList(r15, r16, r10, r27);
    L13:
        if (r20 != 3) goto L66;
        return e.decodeGroupList(getMessageFieldSchema(r21), r18, r15, r16, r17, r10, r27);
    L66:
        return r16;
    L118:
        return r16;
    }

    private int positionForFieldNumber(int r2) {
        if (r2 >= this.minFieldNumber) goto L5;
        return -1;
    L5:
        if (r2 <= this.maxFieldNumber) goto L7;
        return -1;
    L7:
        return slowPositionForFieldNumber(r2, 0);
    }

    private int positionForFieldNumber(int r2, int r3) {
        if (r2 >= this.minFieldNumber) goto L5;
        return -1;
    L5:
        if (r2 <= this.maxFieldNumber) goto L7;
        return -1;
    L7:
        return slowPositionForFieldNumber(r2, r3);
    }

    private int presenceMaskAndOffsetAt(int r2) {
        return this.buffer[r2 + 2];
    }

    private <E> void readGroupList(Object r2, long r3, b1 r5, c1<E> r6, o r7) throws IOException {
        r5.readGroupList(this.listFieldSchema.mutableListAt(r2, r3), r6, r7);
    }

    private <E> void readMessageList(Object r3, int r4, b1 r5, c1<E> r6, o r7) throws IOException {
        long r0 = offset(r4);
        r5.readMessageList(this.listFieldSchema.mutableListAt(r3, r0), r6, r7);
    }

    private void readString(Object r3, int r4, b1 r5) throws IOException {
        if (isEnforceUtf8(r4) == false) goto L7;
        long r0 = offset(r4);
        Object r6 = r5.readStringRequireUtf8();
    L5:
        m1.putObject(r3, r0, r6);
        return;
    L7:
        if (this.lite == false) goto L9;
        r0 = offset(r4);
        r6 = r5.readString();
        goto L5
    L9:
        r0 = offset(r4);
        r6 = r5.readBytes();
        goto L5
    }

    private void readStringList(Object r4, int r5, b1 r6) throws IOException {
        if (isEnforceUtf8(r5) == false) goto L5;
        r6.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(r4, offset(r5)));
        return;
    L5:
        r6.readStringList(this.listFieldSchema.mutableListAt(r4, offset(r5)));
    }

    private static Field reflectField(Class<?> r5, String r6) {
        return r5.getDeclaredField(r6);
    L4:
        Field[] r0 = r5.getDeclaredFields();
        int r1 = r0.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L11;
        Field r3 = r0[r2];
        if (r6.equals(r3.getName()) == true) goto L8;
        r2 = r2 + 1;
        goto L5
    L8:
        return r3;
    L11:
        throw new RuntimeException("Field " + r6 + " for " + r5.getName() + " not found. Known fields are " + Arrays.toString(r0));
    }

    private void setFieldPresent(T r6, int r7) {
        int r8 = presenceMaskAndOffsetAt(r7);
        long r0 = 1048575 & r8;
        if (r0 != 1048575) goto L5;
        return;
    L5:
        m1.putInt(r6, r0, (1 << (r8 >>> 20)) | m1.getInt(r6, r0));
    }

    private void setOneofPresent(T r3, int r4, int r5) {
        m1.putInt(r3, presenceMaskAndOffsetAt(r5) & 1048575, r4);
    }

    private int slowPositionForFieldNumber(int r5, int r6) {
        int r0 = (this.buffer.length / 3) - 1;
    L3:
        if (r6 > r0) goto L10;
        int r1 = (r0 + r6) >>> 1;
        int r2 = r1 * 3;
        int r3 = numberAt(r2);
        if (r5 == r3) goto L6;
        if (r5 < r3) goto L8;
        r6 = r1 + 1;
        goto L3
    L8:
        r0 = r1 - 1;
        goto L3
    L6:
        return r2;
    L10:
        return -1;
    }

    private static void storeFieldData(s r8, int[] r9, int r10, Object[] r11) {
        u0 r0 = r8.getOneof();
        int r1 = 0;
        if (r0 == null) goto L7;
        int r2 = r8.getType().id() + ONEOF_TYPE_OFFSET;
        int r4 = (int) m1.objectFieldOffset(r0.getValueField());
        Field r3 = r0.getCaseField();
    L5:
        int r5 = (int) m1.objectFieldOffset(r3);
    L6:
        int r6 = 0;
    L20:
        r9[r10] = r8.getFieldNumber();
        int r7 = r10 + 1;
        if (r8.isEnforceUtf8() == false) goto L23;
        int r12 = ENFORCE_UTF8_MASK;
    L25:
        if (r8.isRequired() == false) goto L27;
        r1 = REQUIRED_MASK;
    L27:
        r9[r7] = ((r1 | r12) | (r2 << 20)) | r4;
        r9[r10 + 2] = r5 | (r6 << 20);
        Class<?> r13 = r8.getMessageFieldClass();
        if (r8.getMapDefaultEntry() == null) goto L35;
        int r14 = (r10 / 3) * 2;
        r11[r14] = r8.getMapDefaultEntry();
        if (r13 == null) goto L33;
        r11[r14 + 1] = r13;
        return;
    L33:
        if (r8.getEnumVerifier() == null) goto L42;
        r11[r14 + 1] = r8.getEnumVerifier();
        return;
    L42:
        return;
    L35:
        if (r13 == null) goto L38;
        r11[((r10 / 3) * 2) + 1] = r13;
        return;
    L38:
        if (r8.getEnumVerifier() == null) goto L45;
        r11[((r10 / 3) * 2) + 1] = r8.getEnumVerifier();
        return;
    L45:
        return;
    L23:
        r12 = 0;
        goto L25
    L7:
        FieldType r15 = r8.getType();
        r4 = (int) m1.objectFieldOffset(r8.getField());
        r2 = r15.id();
        if (r15.isList() == true) goto L17;
        if (r15.isMap() == true) goto L17;
        Field r16 = r8.getPresenceField();
        if (r16 != null) goto L14;
        r5 = 1048575;
    L15:
        r6 = Integer.numberOfTrailingZeros(r8.getPresenceMask());
        goto L20
    L14:
        r5 = (int) m1.objectFieldOffset(r16);
    L17:
        if (r8.getCachedSizeField() != null) goto L19;
        r5 = 0;
        goto L6
    L19:
        r3 = r8.getCachedSizeField();
        goto L5
    }

    private void storeMessageField(T r4, int r5, Object r6) {
        UNSAFE.putObject(r4, offset(typeAndOffsetAt(r5)), r6);
        setFieldPresent(r4, r5);
    }

    private void storeOneofMessageField(T r4, int r5, int r6, Object r7) {
        UNSAFE.putObject(r4, offset(typeAndOffsetAt(r6)), r7);
        setOneofPresent(r4, r5, r6);
    }

    private static int type(int r1) {
        return (r1 & FIELD_TYPE_MASK) >>> 20;
    }

    private int typeAndOffsetAt(int r2) {
        return this.buffer[r2 + 1];
    }

    private void writeFieldsInAscendingOrderProto2(T r18, Writer r19) throws IOException {
        if (this.hasExtensions == false) goto L7;
        t<T> r3 = this.extensionSchema.getExtensions(r18);
        if (r3.isEmpty() == true) goto L7;
        Iterator r4 = r3.iterator();
        Map.Entry<?, ?> r5 = (Map.Entry) r4.next();
    L8:
        int r6 = this.buffer.length;
        Unsafe r7 = UNSAFE;
        int r8 = 1048575;
        int r10 = 0;
        int r11 = 1048575;
        int r12 = 0;
    L9:
        if (r10 >= r6) goto L169;
        int r13 = typeAndOffsetAt(r10);
        int r14 = numberAt(r10);
        int r15 = type(r13);
        if (r15 > 17) goto L16;
        int r9 = this.buffer[r10 + 2];
        int r16 = r9 & r8;
        if (r16 == r11) goto L15;
        r12 = r7.getInt(r18, r16);
        r11 = r16;
    L15:
        int r17 = 1 << (r9 >>> 20);
    L17:
        if (r5 == null) goto L24;
        if (this.extensionSchema.extensionNumber(r5) > r14) goto L24;
        this.extensionSchema.serializeExtension(r19, r5);
        if (r4.hasNext() == true) goto L22;
        r5 = null;
        goto L17
    L22:
        r5 = (Map.Entry) r4.next();
    L24:
        long r20 = offset(r13);
        switch(r15) {
            case 0: goto L166;
            case 1: goto L163;
            case 2: goto L160;
            case 3: goto L157;
            case 4: goto L154;
            case 5: goto L151;
            case 6: goto L148;
            case 7: goto L145;
            case 8: goto L142;
            case 9: goto L139;
            case 10: goto L136;
            case 11: goto L133;
            case 12: goto L130;
            case 13: goto L127;
            case 14: goto L124;
            case 15: goto L121;
            case 16: goto L118;
            case 17: goto L115;
            case 18: goto L113;
            case 19: goto L112;
            case 20: goto L111;
            case 21: goto L110;
            case 22: goto L109;
            case 23: goto L108;
            case 24: goto L107;
            case 25: goto L106;
            case 26: goto L105;
            case 27: goto L104;
            case 28: goto L103;
            case 29: goto L102;
            case 30: goto L101;
            case 31: goto L100;
            case 32: goto L99;
            case 33: goto L98;
            case 34: goto L97;
            case 35: goto L96;
            case 36: goto L95;
            case 37: goto L94;
            case 38: goto L93;
            case 39: goto L92;
            case 40: goto L91;
            case 41: goto L90;
            case 42: goto L89;
            case 43: goto L88;
            case 44: goto L87;
            case 45: goto L86;
            case 46: goto L85;
            case 47: goto L84;
            case 48: goto L83;
            case 49: goto L82;
            case 50: goto L81;
            case 51: goto L79;
            case 52: goto L76;
            case 53: goto L73;
            case 54: goto L70;
            case 55: goto L67;
            case 56: goto L64;
            case 57: goto L61;
            case 58: goto L58;
            case 59: goto L55;
            case 60: goto L52;
            case 61: goto L49;
            case 62: goto L46;
            case 63: goto L43;
            case 64: goto L40;
            case 65: goto L37;
            case 66: goto L34;
            case 67: goto L31;
            case 68: goto L28;
            default: goto L168;
        };
    L81:
        writeMapHelper(r19, r14, r7.getObject(r18, r20), r10);
        goto L168
    L82:
        e1.writeGroupList(numberAt(r10), (List) r7.getObject(r18, r20), r19, getMessageFieldSchema(r10));
        goto L168
    L83:
        e1.writeSInt64List(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L84:
        e1.writeSInt32List(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L85:
        e1.writeSFixed64List(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L86:
        e1.writeSFixed32List(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L87:
        e1.writeEnumList(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L88:
        e1.writeUInt32List(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L89:
        e1.writeBoolList(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L90:
        e1.writeFixed32List(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L91:
        e1.writeFixed64List(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L92:
        e1.writeInt32List(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L93:
        e1.writeUInt64List(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L94:
        e1.writeInt64List(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L95:
        e1.writeFloatList(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L96:
        e1.writeDoubleList(numberAt(r10), (List) r7.getObject(r18, r20), r19, true);
        goto L168
    L97:
        e1.writeSInt64List(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
        goto L168
    L98:
        e1.writeSInt32List(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
        goto L168
    L99:
        e1.writeSFixed64List(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
        goto L168
    L100:
        e1.writeSFixed32List(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
        goto L168
    L101:
        e1.writeEnumList(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
        goto L168
    L102:
        e1.writeUInt32List(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
        goto L168
    L103:
        e1.writeBytesList(numberAt(r10), (List) r7.getObject(r18, r20), r19);
        goto L168
    L104:
        e1.writeMessageList(numberAt(r10), (List) r7.getObject(r18, r20), r19, getMessageFieldSchema(r10));
        goto L168
    L105:
        e1.writeStringList(numberAt(r10), (List) r7.getObject(r18, r20), r19);
        goto L168
    L106:
        e1.writeBoolList(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
        goto L168
    L107:
        e1.writeFixed32List(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
        goto L168
    L108:
        e1.writeFixed64List(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
        goto L168
    L109:
        e1.writeInt32List(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
        goto L168
    L110:
        e1.writeUInt64List(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
        goto L168
    L111:
        e1.writeInt64List(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
        goto L168
    L112:
        e1.writeFloatList(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
        goto L168
    L113:
        e1.writeDoubleList(numberAt(r10), (List) r7.getObject(r18, r20), r19, false);
    L168:
        r10 = r10 + 3;
        r8 = 1048575;
        goto L9
    L28:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeGroup(r14, r7.getObject(r18, r20), getMessageFieldSchema(r10));
        goto L168
    L31:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeSInt64(r14, oneofLongAt(r18, r20));
        goto L168
    L34:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeSInt32(r14, oneofIntAt(r18, r20));
        goto L168
    L37:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeSFixed64(r14, oneofLongAt(r18, r20));
        goto L168
    L40:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeSFixed32(r14, oneofIntAt(r18, r20));
        goto L168
    L43:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeEnum(r14, oneofIntAt(r18, r20));
        goto L168
    L46:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeUInt32(r14, oneofIntAt(r18, r20));
        goto L168
    L49:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeBytes(r14, (ByteString) r7.getObject(r18, r20));
        goto L168
    L52:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeMessage(r14, r7.getObject(r18, r20), getMessageFieldSchema(r10));
        goto L168
    L55:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        writeString(r14, r7.getObject(r18, r20), r19);
        goto L168
    L58:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeBool(r14, oneofBooleanAt(r18, r20));
        goto L168
    L61:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeFixed32(r14, oneofIntAt(r18, r20));
        goto L168
    L64:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeFixed64(r14, oneofLongAt(r18, r20));
        goto L168
    L67:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeInt32(r14, oneofIntAt(r18, r20));
        goto L168
    L70:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeUInt64(r14, oneofLongAt(r18, r20));
        goto L168
    L73:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeInt64(r14, oneofLongAt(r18, r20));
        goto L168
    L76:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeFloat(r14, oneofFloatAt(r18, r20));
        goto L168
    L79:
        if (isOneofPresent(r18, r14, r10) == false) goto L168;
        r19.writeDouble(r14, oneofDoubleAt(r18, r20));
        goto L168
    L115:
        if ((r17 & r12) == 0) goto L168;
        r19.writeGroup(r14, r7.getObject(r18, r20), getMessageFieldSchema(r10));
        goto L168
    L118:
        if ((r17 & r12) == 0) goto L168;
        r19.writeSInt64(r14, r7.getLong(r18, r20));
        goto L168
    L121:
        if ((r17 & r12) == 0) goto L168;
        r19.writeSInt32(r14, r7.getInt(r18, r20));
        goto L168
    L124:
        if ((r17 & r12) == 0) goto L168;
        r19.writeSFixed64(r14, r7.getLong(r18, r20));
        goto L168
    L127:
        if ((r17 & r12) == 0) goto L168;
        r19.writeSFixed32(r14, r7.getInt(r18, r20));
        goto L168
    L130:
        if ((r17 & r12) == 0) goto L168;
        r19.writeEnum(r14, r7.getInt(r18, r20));
        goto L168
    L133:
        if ((r17 & r12) == 0) goto L168;
        r19.writeUInt32(r14, r7.getInt(r18, r20));
        goto L168
    L136:
        if ((r17 & r12) == 0) goto L168;
        r19.writeBytes(r14, (ByteString) r7.getObject(r18, r20));
        goto L168
    L139:
        if ((r17 & r12) == 0) goto L168;
        r19.writeMessage(r14, r7.getObject(r18, r20), getMessageFieldSchema(r10));
        goto L168
    L142:
        if ((r17 & r12) == 0) goto L168;
        writeString(r14, r7.getObject(r18, r20), r19);
        goto L168
    L145:
        if ((r17 & r12) == 0) goto L168;
        r19.writeBool(r14, booleanAt(r18, r20));
        goto L168
    L148:
        if ((r17 & r12) == 0) goto L168;
        r19.writeFixed32(r14, r7.getInt(r18, r20));
        goto L168
    L151:
        if ((r17 & r12) == 0) goto L168;
        r19.writeFixed64(r14, r7.getLong(r18, r20));
        goto L168
    L154:
        if ((r17 & r12) == 0) goto L168;
        r19.writeInt32(r14, r7.getInt(r18, r20));
        goto L168
    L157:
        if ((r17 & r12) == 0) goto L168;
        r19.writeUInt64(r14, r7.getLong(r18, r20));
        goto L168
    L160:
        if ((r17 & r12) == 0) goto L168;
        r19.writeInt64(r14, r7.getLong(r18, r20));
        goto L168
    L163:
        if ((r17 & r12) == 0) goto L168;
        r19.writeFloat(r14, floatAt(r18, r20));
        goto L168
    L166:
        if ((r17 & r12) == 0) goto L168;
        r19.writeDouble(r14, doubleAt(r18, r20));
        goto L168
    L16:
        r17 = 0;
    L169:
        if (r5 == null) goto L174;
        this.extensionSchema.serializeExtension(r19, r5);
        if (r4.hasNext() == true) goto L172;
        r5 = null;
        goto L169
    L172:
        r5 = (Map.Entry) r4.next();
        goto L169
    L174:
        writeUnknownInMessageTo(this.unknownFieldSchema, r18, r19);
        return;
    L7:
        r4 = null;
        r5 = null;
        goto L8
    }

    private void writeFieldsInAscendingOrderProto3(T r13, Writer r14) throws IOException {
        if (this.hasExtensions == false) goto L7;
        t<T> r0 = this.extensionSchema.getExtensions(r13);
        if (r0.isEmpty() == true) goto L7;
        Iterator r1 = r0.iterator();
        Map.Entry<?, ?> r2 = (Map.Entry) r1.next();
    L8:
        int r3 = this.buffer.length;
        int r5 = 0;
    L9:
        if (r5 >= r3) goto L177;
        int r6 = typeAndOffsetAt(r5);
        int r7 = numberAt(r5);
    L11:
        if (r2 == null) goto L19;
        if (this.extensionSchema.extensionNumber(r2) > r7) goto L19;
        this.extensionSchema.serializeExtension(r14, r2);
        if (r1.hasNext() == true) goto L16;
        r2 = null;
        goto L11
    L16:
        r2 = (Map.Entry) r1.next();
    L19:
        switch(type(r6)) {
            case 0: goto L173;
            case 1: goto L169;
            case 2: goto L165;
            case 3: goto L161;
            case 4: goto L157;
            case 5: goto L153;
            case 6: goto L149;
            case 7: goto L145;
            case 8: goto L142;
            case 9: goto L139;
            case 10: goto L136;
            case 11: goto L132;
            case 12: goto L128;
            case 13: goto L124;
            case 14: goto L120;
            case 15: goto L116;
            case 16: goto L112;
            case 17: goto L109;
            case 18: goto L107;
            case 19: goto L106;
            case 20: goto L105;
            case 21: goto L104;
            case 22: goto L103;
            case 23: goto L102;
            case 24: goto L101;
            case 25: goto L100;
            case 26: goto L99;
            case 27: goto L98;
            case 28: goto L97;
            case 29: goto L96;
            case 30: goto L95;
            case 31: goto L94;
            case 32: goto L93;
            case 33: goto L92;
            case 34: goto L91;
            case 35: goto L90;
            case 36: goto L89;
            case 37: goto L88;
            case 38: goto L87;
            case 39: goto L86;
            case 40: goto L85;
            case 41: goto L84;
            case 42: goto L83;
            case 43: goto L82;
            case 44: goto L81;
            case 45: goto L80;
            case 46: goto L79;
            case 47: goto L78;
            case 48: goto L77;
            case 49: goto L76;
            case 50: goto L75;
            case 51: goto L73;
            case 52: goto L70;
            case 53: goto L67;
            case 54: goto L64;
            case 55: goto L61;
            case 56: goto L58;
            case 57: goto L55;
            case 58: goto L52;
            case 59: goto L49;
            case 60: goto L46;
            case 61: goto L43;
            case 62: goto L40;
            case 63: goto L37;
            case 64: goto L34;
            case 65: goto L31;
            case 66: goto L28;
            case 67: goto L25;
            case 68: goto L22;
            default: goto L176;
        };
    L75:
        writeMapHelper(r14, r7, m1.getObject(r13, offset(r6)), r5);
        goto L176
    L76:
        e1.writeGroupList(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, getMessageFieldSchema(r5));
        goto L176
    L77:
        e1.writeSInt64List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L78:
        e1.writeSInt32List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L79:
        e1.writeSFixed64List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L80:
        e1.writeSFixed32List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L81:
        e1.writeEnumList(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L82:
        e1.writeUInt32List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L83:
        e1.writeBoolList(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L84:
        e1.writeFixed32List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L85:
        e1.writeFixed64List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L86:
        e1.writeInt32List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L87:
        e1.writeUInt64List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L88:
        e1.writeInt64List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L89:
        e1.writeFloatList(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L90:
        e1.writeDoubleList(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, true);
        goto L176
    L91:
        e1.writeSInt64List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L92:
        e1.writeSInt32List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L93:
        e1.writeSFixed64List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L94:
        e1.writeSFixed32List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L95:
        e1.writeEnumList(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L96:
        e1.writeUInt32List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L97:
        e1.writeBytesList(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14);
        goto L176
    L98:
        e1.writeMessageList(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, getMessageFieldSchema(r5));
        goto L176
    L99:
        e1.writeStringList(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14);
        goto L176
    L100:
        e1.writeBoolList(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L101:
        e1.writeFixed32List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L102:
        e1.writeFixed64List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L103:
        e1.writeInt32List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L104:
        e1.writeUInt64List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L105:
        e1.writeInt64List(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L106:
        e1.writeFloatList(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L107:
        e1.writeDoubleList(numberAt(r5), (List) m1.getObject(r13, offset(r6)), r14, false);
        goto L176
    L22:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
    L110:
        r14.writeGroup(r7, m1.getObject(r13, offset(r6)), getMessageFieldSchema(r5));
        goto L176
    L25:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        long r8 = oneofLongAt(r13, offset(r6));
    L114:
        r14.writeSInt64(r7, r8);
        goto L176
    L28:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        int r9 = oneofIntAt(r13, offset(r6));
    L118:
        r14.writeSInt32(r7, r9);
        goto L176
    L31:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        long r10 = oneofLongAt(r13, offset(r6));
    L122:
        r14.writeSFixed64(r7, r10);
        goto L176
    L34:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        int r11 = oneofIntAt(r13, offset(r6));
    L126:
        r14.writeSFixed32(r7, r11);
        goto L176
    L37:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        int r12 = oneofIntAt(r13, offset(r6));
    L130:
        r14.writeEnum(r7, r12);
        goto L176
    L40:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        int r15 = oneofIntAt(r13, offset(r6));
    L134:
        r14.writeUInt32(r7, r15);
        goto L176
    L43:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
    L137:
        r14.writeBytes(r7, (ByteString) m1.getObject(r13, offset(r6)));
        goto L176
    L46:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
    L140:
        r14.writeMessage(r7, m1.getObject(r13, offset(r6)), getMessageFieldSchema(r5));
        goto L176
    L49:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
    L143:
        writeString(r7, m1.getObject(r13, offset(r6)), r14);
        goto L176
    L52:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        boolean r16 = oneofBooleanAt(r13, offset(r6));
    L147:
        r14.writeBool(r7, r16);
        goto L176
    L55:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        int r17 = oneofIntAt(r13, offset(r6));
    L151:
        r14.writeFixed32(r7, r17);
        goto L176
    L58:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        long r18 = oneofLongAt(r13, offset(r6));
    L155:
        r14.writeFixed64(r7, r18);
        goto L176
    L61:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        int r19 = oneofIntAt(r13, offset(r6));
    L159:
        r14.writeInt32(r7, r19);
        goto L176
    L64:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        long r20 = oneofLongAt(r13, offset(r6));
    L163:
        r14.writeUInt64(r7, r20);
        goto L176
    L67:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        long r21 = oneofLongAt(r13, offset(r6));
    L167:
        r14.writeInt64(r7, r21);
        goto L176
    L70:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        float r22 = oneofFloatAt(r13, offset(r6));
    L171:
        r14.writeFloat(r7, r22);
        goto L176
    L73:
        if (isOneofPresent(r13, r7, r5) == false) goto L176;
        double r23 = oneofDoubleAt(r13, offset(r6));
    L175:
        r14.writeDouble(r7, r23);
        goto L176
    L109:
        if (isFieldPresent(r13, r5) == false) goto L176;
    L112:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r8 = longAt(r13, offset(r6));
        goto L114
    L116:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r9 = intAt(r13, offset(r6));
        goto L118
    L120:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r10 = longAt(r13, offset(r6));
        goto L122
    L124:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r11 = intAt(r13, offset(r6));
        goto L126
    L128:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r12 = intAt(r13, offset(r6));
        goto L130
    L132:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r15 = intAt(r13, offset(r6));
        goto L134
    L136:
        if (isFieldPresent(r13, r5) == false) goto L176;
    L139:
        if (isFieldPresent(r13, r5) == false) goto L176;
    L142:
        if (isFieldPresent(r13, r5) == false) goto L176;
    L145:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r16 = booleanAt(r13, offset(r6));
        goto L147
    L149:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r17 = intAt(r13, offset(r6));
        goto L151
    L153:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r18 = longAt(r13, offset(r6));
        goto L155
    L157:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r19 = intAt(r13, offset(r6));
        goto L159
    L161:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r20 = longAt(r13, offset(r6));
        goto L163
    L165:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r21 = longAt(r13, offset(r6));
        goto L167
    L169:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r22 = floatAt(r13, offset(r6));
        goto L171
    L173:
        if (isFieldPresent(r13, r5) == false) goto L176;
        r23 = doubleAt(r13, offset(r6));
    L176:
        r5 = r5 + 3;
    L177:
        if (r2 == null) goto L182;
        this.extensionSchema.serializeExtension(r14, r2);
        if (r1.hasNext() == true) goto L180;
        r2 = null;
        goto L177
    L180:
        r2 = (Map.Entry) r1.next();
        goto L177
    L182:
        writeUnknownInMessageTo(this.unknownFieldSchema, r13, r14);
        return;
    L7:
        r1 = null;
        r2 = null;
        goto L8
    }

    private void writeFieldsInDescendingOrder(T r11, Writer r12) throws IOException {
        writeUnknownInMessageTo(this.unknownFieldSchema, r11, r12);
        if (this.hasExtensions == false) goto L7;
        t<T> r0 = this.extensionSchema.getExtensions(r11);
        if (r0.isEmpty() == true) goto L7;
        Iterator r1 = r0.descendingIterator();
        Map.Entry<?, ?> r2 = (Map.Entry) r1.next();
    L8:
        int r3 = this.buffer.length - 3;
    L9:
        if (r3 < 0) goto L177;
        int r4 = typeAndOffsetAt(r3);
        int r5 = numberAt(r3);
    L11:
        if (r2 == null) goto L19;
        if (this.extensionSchema.extensionNumber(r2) <= r5) goto L19;
        this.extensionSchema.serializeExtension(r12, r2);
        if (r1.hasNext() == true) goto L16;
        r2 = null;
        goto L11
    L16:
        r2 = (Map.Entry) r1.next();
    L19:
        switch(type(r4)) {
            case 0: goto L173;
            case 1: goto L169;
            case 2: goto L165;
            case 3: goto L161;
            case 4: goto L157;
            case 5: goto L153;
            case 6: goto L149;
            case 7: goto L145;
            case 8: goto L142;
            case 9: goto L139;
            case 10: goto L136;
            case 11: goto L132;
            case 12: goto L128;
            case 13: goto L124;
            case 14: goto L120;
            case 15: goto L116;
            case 16: goto L112;
            case 17: goto L109;
            case 18: goto L107;
            case 19: goto L106;
            case 20: goto L105;
            case 21: goto L104;
            case 22: goto L103;
            case 23: goto L102;
            case 24: goto L101;
            case 25: goto L100;
            case 26: goto L99;
            case 27: goto L98;
            case 28: goto L97;
            case 29: goto L96;
            case 30: goto L95;
            case 31: goto L94;
            case 32: goto L93;
            case 33: goto L92;
            case 34: goto L91;
            case 35: goto L90;
            case 36: goto L89;
            case 37: goto L88;
            case 38: goto L87;
            case 39: goto L86;
            case 40: goto L85;
            case 41: goto L84;
            case 42: goto L83;
            case 43: goto L82;
            case 44: goto L81;
            case 45: goto L80;
            case 46: goto L79;
            case 47: goto L78;
            case 48: goto L77;
            case 49: goto L76;
            case 50: goto L75;
            case 51: goto L73;
            case 52: goto L70;
            case 53: goto L67;
            case 54: goto L64;
            case 55: goto L61;
            case 56: goto L58;
            case 57: goto L55;
            case 58: goto L52;
            case 59: goto L49;
            case 60: goto L46;
            case 61: goto L43;
            case 62: goto L40;
            case 63: goto L37;
            case 64: goto L34;
            case 65: goto L31;
            case 66: goto L28;
            case 67: goto L25;
            case 68: goto L22;
            default: goto L176;
        };
    L75:
        writeMapHelper(r12, r5, m1.getObject(r11, offset(r4)), r3);
        goto L176
    L76:
        e1.writeGroupList(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, getMessageFieldSchema(r3));
        goto L176
    L77:
        e1.writeSInt64List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L78:
        e1.writeSInt32List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L79:
        e1.writeSFixed64List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L80:
        e1.writeSFixed32List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L81:
        e1.writeEnumList(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L82:
        e1.writeUInt32List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L83:
        e1.writeBoolList(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L84:
        e1.writeFixed32List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L85:
        e1.writeFixed64List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L86:
        e1.writeInt32List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L87:
        e1.writeUInt64List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L88:
        e1.writeInt64List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L89:
        e1.writeFloatList(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L90:
        e1.writeDoubleList(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, true);
        goto L176
    L91:
        e1.writeSInt64List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L92:
        e1.writeSInt32List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L93:
        e1.writeSFixed64List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L94:
        e1.writeSFixed32List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L95:
        e1.writeEnumList(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L96:
        e1.writeUInt32List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L97:
        e1.writeBytesList(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12);
        goto L176
    L98:
        e1.writeMessageList(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, getMessageFieldSchema(r3));
        goto L176
    L99:
        e1.writeStringList(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12);
        goto L176
    L100:
        e1.writeBoolList(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L101:
        e1.writeFixed32List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L102:
        e1.writeFixed64List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L103:
        e1.writeInt32List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L104:
        e1.writeUInt64List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L105:
        e1.writeInt64List(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L106:
        e1.writeFloatList(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L107:
        e1.writeDoubleList(numberAt(r3), (List) m1.getObject(r11, offset(r4)), r12, false);
        goto L176
    L22:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
    L110:
        r12.writeGroup(r5, m1.getObject(r11, offset(r4)), getMessageFieldSchema(r3));
        goto L176
    L25:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        long r6 = oneofLongAt(r11, offset(r4));
    L114:
        r12.writeSInt64(r5, r6);
        goto L176
    L28:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        int r7 = oneofIntAt(r11, offset(r4));
    L118:
        r12.writeSInt32(r5, r7);
        goto L176
    L31:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        long r8 = oneofLongAt(r11, offset(r4));
    L122:
        r12.writeSFixed64(r5, r8);
        goto L176
    L34:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        int r9 = oneofIntAt(r11, offset(r4));
    L126:
        r12.writeSFixed32(r5, r9);
        goto L176
    L37:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        int r10 = oneofIntAt(r11, offset(r4));
    L130:
        r12.writeEnum(r5, r10);
        goto L176
    L40:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        int r13 = oneofIntAt(r11, offset(r4));
    L134:
        r12.writeUInt32(r5, r13);
        goto L176
    L43:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
    L137:
        r12.writeBytes(r5, (ByteString) m1.getObject(r11, offset(r4)));
        goto L176
    L46:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
    L140:
        r12.writeMessage(r5, m1.getObject(r11, offset(r4)), getMessageFieldSchema(r3));
        goto L176
    L49:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
    L143:
        writeString(r5, m1.getObject(r11, offset(r4)), r12);
        goto L176
    L52:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        boolean r14 = oneofBooleanAt(r11, offset(r4));
    L147:
        r12.writeBool(r5, r14);
        goto L176
    L55:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        int r15 = oneofIntAt(r11, offset(r4));
    L151:
        r12.writeFixed32(r5, r15);
        goto L176
    L58:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        long r16 = oneofLongAt(r11, offset(r4));
    L155:
        r12.writeFixed64(r5, r16);
        goto L176
    L61:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        int r17 = oneofIntAt(r11, offset(r4));
    L159:
        r12.writeInt32(r5, r17);
        goto L176
    L64:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        long r18 = oneofLongAt(r11, offset(r4));
    L163:
        r12.writeUInt64(r5, r18);
        goto L176
    L67:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        long r19 = oneofLongAt(r11, offset(r4));
    L167:
        r12.writeInt64(r5, r19);
        goto L176
    L70:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        float r20 = oneofFloatAt(r11, offset(r4));
    L171:
        r12.writeFloat(r5, r20);
        goto L176
    L73:
        if (isOneofPresent(r11, r5, r3) == false) goto L176;
        double r21 = oneofDoubleAt(r11, offset(r4));
    L175:
        r12.writeDouble(r5, r21);
        goto L176
    L109:
        if (isFieldPresent(r11, r3) == false) goto L176;
    L112:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r6 = longAt(r11, offset(r4));
        goto L114
    L116:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r7 = intAt(r11, offset(r4));
        goto L118
    L120:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r8 = longAt(r11, offset(r4));
        goto L122
    L124:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r9 = intAt(r11, offset(r4));
        goto L126
    L128:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r10 = intAt(r11, offset(r4));
        goto L130
    L132:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r13 = intAt(r11, offset(r4));
        goto L134
    L136:
        if (isFieldPresent(r11, r3) == false) goto L176;
    L139:
        if (isFieldPresent(r11, r3) == false) goto L176;
    L142:
        if (isFieldPresent(r11, r3) == false) goto L176;
    L145:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r14 = booleanAt(r11, offset(r4));
        goto L147
    L149:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r15 = intAt(r11, offset(r4));
        goto L151
    L153:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r16 = longAt(r11, offset(r4));
        goto L155
    L157:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r17 = intAt(r11, offset(r4));
        goto L159
    L161:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r18 = longAt(r11, offset(r4));
        goto L163
    L165:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r19 = longAt(r11, offset(r4));
        goto L167
    L169:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r20 = floatAt(r11, offset(r4));
        goto L171
    L173:
        if (isFieldPresent(r11, r3) == false) goto L176;
        r21 = doubleAt(r11, offset(r4));
    L176:
        r3 = r3 - 3;
    L177:
        if (r2 == null) goto L182;
        this.extensionSchema.serializeExtension(r12, r2);
        if (r1.hasNext() == true) goto L180;
        r2 = null;
        goto L177
    L180:
        r2 = (Map.Entry) r1.next();
        goto L177
    L182:
        return;
    L7:
        r1 = null;
        r2 = null;
        goto L8
    }

    private <K, V> void writeMapHelper(Writer r2, int r3, Object r4, int r5) throws IOException {
        if (r4 == null) goto L5;
        r2.writeMap(r3, this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(r5)), this.mapFieldSchema.forMapData(r4));
        return;
    }

    private void writeString(int r2, Object r3, Writer r4) throws IOException {
        if ((r3 instanceof String) == false) goto L5;
        r4.writeString(r2, (String) r3);
        return;
    L5:
        r4.writeBytes(r2, (ByteString) r3);
    }

    private <UT, UB> void writeUnknownInMessageTo(i1<UT, UB> r1, T r2, Writer r3) throws IOException {
        r1.writeTo(r1.getFromMessage(r2), r3);
    }

    @Override // com.google.protobuf.c1
    public boolean equals(T r5, T r6) {
        int r0 = this.buffer.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (equals(r5, r6, r2) == false) goto L6;
        r2 = r2 + 3;
        goto L3
    L6:
        return false;
    L9:
        if (this.unknownFieldSchema.getFromMessage(r5).equals(this.unknownFieldSchema.getFromMessage(r6)) == true) goto L12;
        return false;
    L12:
        if (this.hasExtensions == true) goto L14;
        return true;
    L14:
        return this.extensionSchema.getExtensions(r5).equals(this.extensionSchema.getExtensions(r6));
    }

    int getSchemaSize() {
        return this.buffer.length * 3;
    }

    @Override // com.google.protobuf.c1
    public int getSerializedSize(T r2) {
        if (this.proto3 == false) goto L6;
        return getSerializedSizeProto3(r2);
    L6:
        return getSerializedSizeProto2(r2);
    }

    @Override // com.google.protobuf.c1
    public int hashCode(T r9) {
        int r0 = this.buffer.length;
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L82;
        int r3 = typeAndOffsetAt(r1);
        int r4 = numberAt(r1);
        long r5 = offset(r3);
        int r7 = 37;
        switch(type(r3)) {
            case 0: goto L77;
            case 1: goto L75;
            case 2: goto L74;
            case 3: goto L74;
            case 4: goto L73;
            case 5: goto L74;
            case 6: goto L73;
            case 7: goto L71;
            case 8: goto L70;
            case 9: goto L66;
            case 10: goto L64;
            case 11: goto L73;
            case 12: goto L73;
            case 13: goto L73;
            case 14: goto L74;
            case 15: goto L73;
            case 16: goto L74;
            case 17: goto L61;
            case 18: goto L64;
            case 19: goto L64;
            case 20: goto L64;
            case 21: goto L64;
            case 22: goto L64;
            case 23: goto L64;
            case 24: goto L64;
            case 25: goto L64;
            case 26: goto L64;
            case 27: goto L64;
            case 28: goto L64;
            case 29: goto L64;
            case 30: goto L64;
            case 31: goto L64;
            case 32: goto L64;
            case 33: goto L64;
            case 34: goto L64;
            case 35: goto L64;
            case 36: goto L64;
            case 37: goto L64;
            case 38: goto L64;
            case 39: goto L64;
            case 40: goto L64;
            case 41: goto L64;
            case 42: goto L64;
            case 43: goto L64;
            case 44: goto L64;
            case 45: goto L64;
            case 46: goto L64;
            case 47: goto L64;
            case 48: goto L64;
            case 49: goto L64;
            case 50: goto L64;
            case 51: goto L59;
            case 52: goto L56;
            case 53: goto L53;
            case 54: goto L50;
            case 55: goto L47;
            case 56: goto L44;
            case 57: goto L41;
            case 58: goto L38;
            case 59: goto L35;
            case 60: goto L32;
            case 61: goto L29;
            case 62: goto L26;
            case 63: goto L23;
            case 64: goto L20;
            case 65: goto L17;
            case 66: goto L14;
            case 67: goto L11;
            case 68: goto L8;
            default: goto L81;
        };
    L61:
        Object r6 = m1.getObject(r9, r5);
        if (r6 != null) goto L68;
    L69:
        r2 = (r2 * 53) + r7;
    L68:
        r7 = r6.hashCode();
    L64:
        int r8 = r2 * 53;
        Object r10 = m1.getObject(r9, r5);
    L65:
        int r11 = r10.hashCode();
    L80:
        r2 = r8 + r11;
        goto L81
    L66:
        r6 = m1.getObject(r9, r5);
        if (r6 == null) goto L69;
    L70:
        r8 = r2 * 53;
        r11 = ((String) m1.getObject(r9, r5)).hashCode();
        goto L80
    L71:
        r8 = r2 * 53;
        boolean r12 = m1.getBoolean(r9, r5);
    L72:
        r11 = x.hashBoolean(r12);
        goto L80
    L73:
        r8 = r2 * 53;
        r11 = m1.getInt(r9, r5);
        goto L80
    L74:
        r8 = r2 * 53;
        long r13 = m1.getLong(r9, r5);
    L79:
        r11 = x.hashLong(r13);
        goto L80
    L75:
        r8 = r2 * 53;
        float r14 = m1.getFloat(r9, r5);
    L76:
        r11 = Float.floatToIntBits(r14);
        goto L80
    L77:
        r8 = r2 * 53;
        double r15 = m1.getDouble(r9, r5);
    L78:
        r13 = Double.doubleToLongBits(r15);
        goto L79
    L8:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L33:
        r10 = m1.getObject(r9, r5);
        r8 = r2 * 53;
        goto L65
    L11:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L54:
        r8 = r2 * 53;
        r13 = oneofLongAt(r9, r5);
        goto L79
    L14:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L48:
        r8 = r2 * 53;
        r11 = oneofIntAt(r9, r5);
        goto L80
    L17:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L20:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L23:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L26:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L29:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L32:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L35:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L38:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
        r8 = r2 * 53;
        r12 = oneofBooleanAt(r9, r5);
        goto L72
    L41:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L44:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L47:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L50:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L53:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
    L56:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
        r8 = r2 * 53;
        r14 = oneofFloatAt(r9, r5);
        goto L76
    L59:
        if (isOneofPresent(r9, r4, r1) == false) goto L81;
        r8 = r2 * 53;
        r15 = oneofDoubleAt(r9, r5);
    L81:
        r1 = r1 + 3;
        goto L3
    L82:
        int r16 = (r2 * 53) + this.unknownFieldSchema.getFromMessage(r9).hashCode();
        if (this.hasExtensions == true) goto L85;
        return r16;
    L85:
        return (r16 * 53) + this.extensionSchema.getExtensions(r9).hashCode();
    }

    @Override // com.google.protobuf.c1
    public final boolean isInitialized(T r18) {
        int r0 = 1048575;
        int r1 = 0;
        int r10 = 0;
    L4:
        if (r10 >= this.checkInitializedCount) goto L49;
        int r11 = this.intArray[r10];
        int r12 = numberAt(r11);
        int r13 = typeAndOffsetAt(r11);
        int r2 = this.buffer[r11 + 2];
        int r4 = r2 & 1048575;
        int r14 = 1 << (r2 >>> 20);
        if (r4 == r0) goto L10;
        if (r4 == 1048575) goto L9;
        r1 = UNSAFE.getInt(r18, r4);
    L9:
        int r16 = r1;
        int r15 = r4;
    L12:
        if (isRequired(r13) == true) goto L14;
    L16:
        int r3 = type(r13);
        if (r3 == 9) goto L43;
        if (r3 == 17) goto L43;
        if (r3 == 27) goto L40;
        if (r3 == 60) goto L35;
        if (r3 == 68) goto L35;
        if (r3 == 49) goto L40;
        if (r3 != 50) goto L47;
        if (isMapInitialized(r18, r13, r11) == true) goto L47;
        return false;
    L47:
        r10 = r10 + 1;
        r0 = r15;
        r1 = r16;
    L35:
        if (isOneofPresent(r18, r12, r11) == false) goto L47;
        if (isInitialized(r18, r13, getMessageFieldSchema(r11)) == true) goto L47;
        return false;
    L40:
        if (isListInitialized(r18, r13, r11) == true) goto L47;
        return false;
    L43:
        if (isFieldPresent(r18, r11, r15, r16, r14) == false) goto L47;
        if (isInitialized(r18, r13, getMessageFieldSchema(r11)) == true) goto L47;
        return false;
    L14:
        if (isFieldPresent(r18, r11, r15, r16, r14) == true) goto L16;
        return false;
    L10:
        r15 = r0;
        r16 = r1;
        goto L12
    L49:
        if (this.hasExtensions == true) goto L51;
    L53:
        return true;
    L51:
        if (this.extensionSchema.getExtensions(r18).isInitialized() == true) goto L53;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.c1
    public void makeImmutable(T r8) {
        if (isMutable(r8) == true) goto L6;
        return;
    L6:
        if ((r8 instanceof GeneratedMessageLite) == false) goto L8;
        GeneratedMessageLite r0 = (GeneratedMessageLite) r8;
        r0.clearMemoizedSerializedSize();
        r0.clearMemoizedHashCode();
        r0.markImmutable();
    L8:
        int r1 = this.buffer.length;
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L22;
        int r3 = typeAndOffsetAt(r2);
        long r4 = offset(r3);
        int r5 = type(r3);
        if (r5 == 9) goto L19;
        switch(r5) {
            case 17: goto L19;
            case 18: goto L17;
            case 19: goto L17;
            case 20: goto L17;
            case 21: goto L17;
            case 22: goto L17;
            case 23: goto L17;
            case 24: goto L17;
            case 25: goto L17;
            case 26: goto L17;
            case 27: goto L17;
            case 28: goto L17;
            case 29: goto L17;
            case 30: goto L17;
            case 31: goto L17;
            case 32: goto L17;
            case 33: goto L17;
            case 34: goto L17;
            case 35: goto L17;
            case 36: goto L17;
            case 37: goto L17;
            case 38: goto L17;
            case 39: goto L17;
            case 40: goto L17;
            case 41: goto L17;
            case 42: goto L17;
            case 43: goto L17;
            case 44: goto L17;
            case 45: goto L17;
            case 46: goto L17;
            case 47: goto L17;
            case 48: goto L17;
            case 49: goto L17;
            case 50: goto L14;
            default: goto L21;
        };
    L14:
        Unsafe r6 = UNSAFE;
        Object r7 = r6.getObject(r8, r4);
        if (r7 == null) goto L21;
        r6.putObject(r8, r4, this.mapFieldSchema.toImmutable(r7));
        goto L21
    L17:
        this.listFieldSchema.makeImmutableListAt(r8, r4);
    L21:
        r2 = r2 + 3;
    L19:
        if (isFieldPresent(r8, r2) == false) goto L21;
        getMessageFieldSchema(r2).makeImmutable(UNSAFE.getObject(r8, r4));
        goto L21
    L22:
        this.unknownFieldSchema.makeImmutable(r8);
        if (this.hasExtensions == false) goto L33;
        this.extensionSchema.makeImmutable(r8);
        return;
    }

    @Override // com.google.protobuf.c1
    public void mergeFrom(T r7, b1 r8, o r9) throws IOException {
        r9.getClass();
        checkMutable(r7);
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, r7, r8, r9);
    }

    @Override // com.google.protobuf.c1
    public void mergeFrom(T r3, T r4) {
        checkMutable(r3);
        r4.getClass();
        int r0 = 0;
    L4:
        if (r0 >= this.buffer.length) goto L6;
        mergeSingleField(r3, r4, r0);
        r0 = r0 + 3;
        goto L4
    L6:
        e1.mergeUnknownFields(this.unknownFieldSchema, r3, r4);
        if (this.hasExtensions == false) goto L11;
        e1.mergeExtensions(this.extensionSchema, r3, r4);
        return;
    }

    @Override // com.google.protobuf.c1
    public void mergeFrom(T r9, byte[] r10, int r11, int r12, e.b r13) throws IOException {
        if (this.proto3 == false) goto L5;
        parseProto3Message(r9, r10, r11, r12, r13);
        return;
    L5:
        parseProto2Message(r9, r10, r11, r12, 0, r13);
    }

    @Override // com.google.protobuf.c1
    public T newInstance() {
        return (T) this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    @CanIgnoreReturnValue
    int parseProto2Message(T r27, byte[] r28, int r29, int r30, int r31, e.b r32) throws IOException {
        p0<T> r15 = this;
        T r14 = r27;
        byte[] r12 = r28;
        int r13 = r30;
        r31 = r31;
        e.b r9 = r32;
        checkMutable(r27);
        Unsafe r10 = UNSAFE;
        int r0 = r29;
        int r1 = -1;
        int r2 = 0;
        int r3 = 0;
        int r5 = 0;
        int r6 = 1048575;
    L3:
        if (r0 >= r13) goto L130;
        int r4 = r0 + 1;
        byte r7 = r12[r0];
        if (r7 >= 0) goto L7;
        int r8 = e.decodeVarint32(r7, r12, r4, r9);
        int r11 = r9.int1;
        r4 = r8;
    L8:
        int r16 = r11 >>> 3;
        int r17 = r11 & 7;
        if (r16 <= r1) goto L11;
        int r18 = r15.positionForFieldNumber(r16, r2 / 3);
    L12:
        int r19 = r18;
        if (r19 == (-1)) goto L14;
        int r20 = r15.buffer[r19 + 1];
        int r21 = type(r20);
        long r110 = offset(r20);
        int r111 = r11;
        if (r21 <= 17) goto L17;
        int r22 = r16;
        int r112 = r6;
        int r113 = r5;
        if (r21 == 27) goto L92;
        if (r21 > 49) goto L107;
        int r23 = r4;
        Unsafe r25 = r10;
        int r24 = r19;
        int r26 = r111;
        r0 = parseRepeatedField(r27, r28, r4, r30, r111, r22, r17, r19, r20, r21, r110, r32);
        if (r0 == r23) goto L119;
    L106:
        r15 = this;
        r14 = r27;
        r12 = r28;
        r13 = r30;
        r31 = r31;
        r9 = r32;
        r6 = r112;
        r5 = r113;
        r2 = r24;
        r3 = r26;
        r1 = r22;
        r10 = r25;
    L119:
        int r33 = r0;
    L115:
        int r34 = r26;
    L120:
        if (r34 != r31) goto L124;
        if (r31 == 0) goto L124;
        int r35 = 1048575;
        p0<T> r114 = this;
        int r36 = r33;
        int r37 = r112;
        r5 = r113;
    L131:
        if (r37 == r35) goto L133;
        T r38 = r27;
        r25.putInt(r38, r37, r5);
    L134:
        j1 r39 = null;
        int r115 = r114.checkInitializedCount;
    L136:
        if (r115 >= r114.repeatedFieldOffsetStart) goto L138;
        r39 = (j1) filterMapUnknownEnumValues(r27, r114.intArray[r115], r39, r114.unknownFieldSchema, r27);
        r115 = r115 + 1;
        goto L136
    L138:
        if (r39 == null) goto L141;
        r114.unknownFieldSchema.setBuilderToMessage(r38, r39);
    L141:
        if (r31 != 0) goto L146;
        if (r36 != r30) goto L145;
    L148:
        return r36;
    L145:
        throw InvalidProtocolBufferException.parseFailure();
    L146:
        if (r36 > r30) goto L150;
        if (r34 == r31) goto L148;
    L150:
        throw InvalidProtocolBufferException.parseFailure();
    L133:
        r38 = r27;
    L124:
        if (this.hasExtensions == true) goto L126;
    L128:
        r0 = e.decodeUnknownField(r34, r28, r33, r30, getMutableUnknownFields(r27), r32);
    L129:
        r14 = r27;
        r12 = r28;
        r13 = r30;
        r3 = r34;
        r15 = this;
        r9 = r32;
        r6 = r112;
        r5 = r113;
        r2 = r24;
        r1 = r22;
        r10 = r25;
        r31 = r31;
        goto L3
    L126:
        if (r32.extensionRegistry == o.getEmptyRegistry()) goto L128;
        r0 = e.decodeExtensionOrUnknownField(r34, r28, r33, r30, r27, this.defaultInstance, this.unknownFieldSchema, r32);
        goto L129
    L107:
        int r116 = r4;
        r25 = r10;
        r24 = r19;
        r26 = r111;
        if (r21 == 50) goto L110;
        r0 = parseOneofField(r27, r28, r116, r30, r26, r22, r17, r20, r21, r110, r24, r32);
        if (r0 == r116) goto L119;
    L110:
        if (r17 != 2) goto L114;
        r0 = parseMapField(r27, r28, r116, r30, r24, r110, r32);
        if (r0 == r116) goto L119;
    L114:
        r33 = r116;
        goto L115
    L92:
        if (r17 != 2) goto L101;
        x.i r40 = (x.i) r10.getObject(r14, r110);
        if (r40.isModifiable() == true) goto L100;
        int r41 = r40.size();
        if (r41 != 0) goto L98;
        int r42 = 10;
    L99:
        r40 = r40.mutableCopyWithCapacity(r42);
        r10.putObject(r14, r110, r40);
        goto L100
    L98:
        r42 = r41 * 2;
    L100:
        r0 = e.decodeMessageList(r15.getMessageFieldSchema(r19), r111, r28, r4, r30, r40, r32);
        r2 = r19;
        r3 = r111;
        r6 = r112;
        r5 = r113;
        r1 = r22;
        r12 = r28;
        r31 = r31;
        goto L3
    L101:
        r116 = r4;
        r25 = r10;
        r24 = r19;
        r26 = r111;
        goto L114
    L17:
        int r43 = r15.buffer[r19 + 2];
        int r117 = 1 << (r43 >>> 20);
        int r44 = r43 & 1048575;
        if (r44 == r6) goto L22;
        if (r6 == 1048575) goto L21;
        r10.putInt(r14, r6, r5);
    L21:
        int r118 = r44;
        int r119 = r10.getInt(r14, r44);
    L24:
        switch(r21) {
            case 0: goto L82;
            case 1: goto L78;
            case 2: goto L74;
            case 3: goto L74;
            case 4: goto L70;
            case 5: goto L67;
            case 6: goto L64;
            case 7: goto L57;
            case 8: goto L51;
            case 9: goto L48;
            case 10: goto L44;
            case 11: goto L70;
            case 12: goto L36;
            case 13: goto L64;
            case 14: goto L67;
            case 15: goto L33;
            case 16: goto L30;
            case 17: goto L27;
            default: goto L25;
        };
    L25:
        r22 = r16;
        int r45 = r19;
        int r210 = r118;
        int r120 = r111;
    L88:
        r112 = r210;
        r33 = r4;
        r24 = r45;
        r25 = r10;
        r113 = r119;
        r34 = r120;
        r31 = r31;
        goto L120
    L30:
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        byte[] r46 = r28;
        if (r17 != 0) goto L88;
        int r47 = e.decodeVarint64(r46, r4, r9);
        long r121 = i.decodeZigZag64(r9.long1);
    L77:
        r10.putLong(r27, r110, r121);
        r5 = r119 | r117;
        r0 = r47;
    L86:
        r2 = r45;
        r3 = r120;
        r1 = r22;
    L87:
        r12 = r46;
        r6 = r210;
        goto L3
    L33:
        r46 = r28;
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        long r48 = r110;
        if (r17 != 0) goto L88;
        r0 = e.decodeVarint32(r46, r4, r9);
        int r49 = i.decodeZigZag32(r9.int1);
    L73:
        r10.putInt(r14, r48, r49);
    L85:
        r5 = r119 | r117;
        goto L86
    L36:
        r46 = r28;
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        r48 = r110;
        if (r17 != 0) goto L88;
        r0 = e.decodeVarint32(r46, r4, r9);
        r49 = r9.int1;
        x.e r50 = r15.getEnumFieldVerifier(r45);
        if (r50 == null) goto L73;
        if (r50.isInRange(r49) == true) goto L73;
        getMutableUnknownFields(r27).storeField(r120, Long.valueOf(r49));
        r2 = r45;
        r5 = r119;
        r3 = r120;
        r1 = r22;
        r31 = r31;
        goto L87
    L44:
        r46 = r28;
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        long r51 = r110;
        if (r17 != 2) goto L88;
        r0 = e.decodeBytes(r46, r4, r9);
    L47:
        r10.putObject(r14, r51, r9.object1);
        goto L85
    L48:
        r46 = r28;
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        if (r17 != 2) goto L88;
        Object r52 = r15.mutableMessageFieldForMerge(r14, r45);
        r0 = e.mergeMessageField(r52, r15.getMessageFieldSchema(r45), r28, r4, r30, r32);
        r15.storeMessageField(r14, r45, r52);
        goto L85
    L51:
        r46 = r28;
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        r51 = r110;
        if (r17 != 2) goto L88;
        if ((ENFORCE_UTF8_MASK & r20) != 0) goto L56;
        r0 = e.decodeString(r46, r4, r9);
        goto L47
    L56:
        r0 = e.decodeStringRequireUtf8(r46, r4, r9);
        goto L47
    L57:
        r46 = r28;
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        if (r17 != 0) goto L88;
        r0 = e.decodeVarint64(r46, r4, r9);
        if (r9.long1 == 0) goto L62;
        boolean r53 = true;
    L63:
        m1.putBoolean(r14, r110, r53);
        goto L85
    L62:
        r53 = false;
        goto L63
    L64:
        r46 = r28;
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        if (r17 != 5) goto L88;
        r10.putInt(r14, r110, e.decodeFixed32(r46, r4));
    L81:
        r0 = r4 + 4;
        goto L85
    L67:
        r46 = r28;
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        if (r17 != 1) goto L88;
        r10.putLong(r27, r110, e.decodeFixed64(r46, r4));
        r0 = r4 + 8;
        goto L85
    L70:
        r46 = r28;
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        if (r17 != 0) goto L88;
        r0 = e.decodeVarint32(r46, r4, r9);
        r49 = r9.int1;
        r48 = r110;
        goto L73
    L74:
        r46 = r28;
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        if (r17 != 0) goto L88;
        r47 = e.decodeVarint64(r46, r4, r9);
        r121 = r9.long1;
        goto L77
    L78:
        r46 = r28;
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        if (r17 != 5) goto L88;
        m1.putFloat(r14, r110, e.decodeFloat(r46, r4));
        goto L81
    L82:
        r46 = r28;
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        if (r17 != 1) goto L88;
        m1.putDouble(r14, r110, e.decodeDouble(r46, r4));
        r0 = r4 + 8;
        goto L85
    L27:
        if (r17 != 3) goto L29;
        Object r54 = r15.mutableMessageFieldForMerge(r14, r19);
        r0 = e.mergeGroupField(r54, r15.getMessageFieldSchema(r19), r28, r4, r30, (r16 << 3) | 4, r32);
        r15.storeMessageField(r14, r19, r54);
        r5 = r119 | r117;
        r6 = r118;
        r31 = r31;
        r2 = r19;
        r3 = r111;
        r1 = r16;
        r12 = r28;
        goto L3
    L29:
        r22 = r16;
        r45 = r19;
        r210 = r118;
        r120 = r111;
        goto L88
    L22:
        r119 = r5;
        r118 = r6;
        goto L24
    L14:
        r22 = r16;
        r33 = r4;
        r34 = r11;
        r113 = r5;
        r112 = r6;
        r25 = r10;
        r31 = r31;
        r24 = 0;
        goto L120
    L11:
        r18 = r15.positionForFieldNumber(r16);
        goto L12
    L7:
        r11 = r7;
        goto L8
    L130:
        int r122 = r6;
        r25 = r10;
        r31 = r31;
        r114 = r15;
        r36 = r0;
        r34 = r3;
        r37 = r122;
        r35 = 1048575;
        goto L131
    }

    @Override // com.google.protobuf.c1
    public void writeTo(T r3, Writer r4) throws IOException {
        if (r4.fieldOrder() != Writer.FieldOrder.DESCENDING) goto L6;
        writeFieldsInDescendingOrder(r3, r4);
        return;
    L6:
        if (this.proto3 == false) goto L8;
        writeFieldsInAscendingOrderProto3(r3, r4);
        return;
    L8:
        writeFieldsInAscendingOrderProto2(r3, r4);
    }
}
