package com.google.protobuf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class e1 {
    private static final int DEFAULT_LOOK_UP_START_NUMBER = 40;
    private static final Class<?> GENERATED_MESSAGE_CLASS = null;
    private static final i1<?, ?> PROTO2_UNKNOWN_FIELD_SET_SCHEMA = null;
    private static final i1<?, ?> PROTO3_UNKNOWN_FIELD_SET_SCHEMA = null;
    private static final i1<?, ?> UNKNOWN_FIELD_SET_LITE_SCHEMA = null;

    static {
        GENERATED_MESSAGE_CLASS = getGeneratedMessageClass();
        PROTO2_UNKNOWN_FIELD_SET_SCHEMA = getUnknownFieldSetSchema(false);
        PROTO3_UNKNOWN_FIELD_SET_SCHEMA = getUnknownFieldSetSchema(true);
        UNKNOWN_FIELD_SET_LITE_SCHEMA = new k1();
    }

    private e1() {
    }

    static int computeSizeBoolList(int r0, List<?> r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L6;
        return 0;
    L6:
        if (r2 == false) goto L10;
        return CodedOutputStream.computeTagSize(r0) + CodedOutputStream.computeLengthDelimitedFieldSize(r3);
    L10:
        return r3 * CodedOutputStream.computeBoolSize(r0, true);
    }

    static int computeSizeBoolListNoTag(List<?> r0) {
        return r0.size();
    }

    static int computeSizeByteStringList(int r2, List<ByteString> r3) {
        int r0 = r3.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r4 = r0 * CodedOutputStream.computeTagSize(r2);
    L7:
        if (r1 >= r3.size()) goto L9;
        r4 = r4 + CodedOutputStream.computeBytesSizeNoTag(r3.get(r1));
        r1 = r1 + 1;
        goto L7
    L9:
        return r4;
    }

    static int computeSizeEnumList(int r1, List<Integer> r2, boolean r3) {
        int r0 = r2.size();
        if (r0 != 0) goto L6;
        return 0;
    L6:
        int r4 = computeSizeEnumListNoTag(r2);
        int r5 = CodedOutputStream.computeTagSize(r1);
        if (r3 == false) goto L11;
        return r5 + CodedOutputStream.computeLengthDelimitedFieldSize(r4);
    L11:
        return r4 + (r0 * r5);
    }

    static int computeSizeEnumListNoTag(List<Integer> r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof w) == false) goto L10;
        w r5 = (w) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeEnumSizeNoTag(r5.getInt(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeEnumSizeNoTag(r4.get(r1).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int computeSizeFixed32List(int r1, List<?> r2, boolean r3) {
        int r4 = r2.size();
        if (r4 != 0) goto L5;
        return 0;
    L5:
        if (r3 == false) goto L9;
        return CodedOutputStream.computeTagSize(r1) + CodedOutputStream.computeLengthDelimitedFieldSize(r4 * 4);
    L9:
        return r4 * CodedOutputStream.computeFixed32Size(r1, 0);
    }

    static int computeSizeFixed32ListNoTag(List<?> r0) {
        return r0.size() * 4;
    }

    static int computeSizeFixed64List(int r2, List<?> r3, boolean r4) {
        int r5 = r3.size();
        if (r5 != 0) goto L6;
        return 0;
    L6:
        if (r4 == false) goto L10;
        return CodedOutputStream.computeTagSize(r2) + CodedOutputStream.computeLengthDelimitedFieldSize(r5 * 8);
    L10:
        return r5 * CodedOutputStream.computeFixed64Size(r2, 0);
    }

    static int computeSizeFixed64ListNoTag(List<?> r0) {
        return r0.size() * 8;
    }

    static int computeSizeGroupList(int r4, List<m0> r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r2 = 0;
    L6:
        if (r1 >= r0) goto L8;
        r2 = r2 + CodedOutputStream.computeGroupSize(r4, r5.get(r1));
        r1 = r1 + 1;
        goto L6
    L8:
        return r2;
    }

    static int computeSizeGroupList(int r4, List<m0> r5, c1 r6) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r2 = 0;
    L6:
        if (r1 >= r0) goto L8;
        r2 = r2 + CodedOutputStream.computeGroupSize(r4, r5.get(r1), r6);
        r1 = r1 + 1;
        goto L6
    L8:
        return r2;
    }

    static int computeSizeInt32List(int r1, List<Integer> r2, boolean r3) {
        int r0 = r2.size();
        if (r0 != 0) goto L6;
        return 0;
    L6:
        int r4 = computeSizeInt32ListNoTag(r2);
        int r5 = CodedOutputStream.computeTagSize(r1);
        if (r3 == false) goto L11;
        return r5 + CodedOutputStream.computeLengthDelimitedFieldSize(r4);
    L11:
        return r4 + (r0 * r5);
    }

    static int computeSizeInt32ListNoTag(List<Integer> r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof w) == false) goto L10;
        w r5 = (w) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeInt32SizeNoTag(r5.getInt(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeInt32SizeNoTag(r4.get(r1).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int computeSizeInt64List(int r1, List<Long> r2, boolean r3) {
        if (r2.size() != 0) goto L6;
        return 0;
    L6:
        int r0 = computeSizeInt64ListNoTag(r2);
        if (r3 == false) goto L11;
        return CodedOutputStream.computeTagSize(r1) + CodedOutputStream.computeLengthDelimitedFieldSize(r0);
    L11:
        return r0 + (r2.size() * CodedOutputStream.computeTagSize(r1));
    }

    static int computeSizeInt64ListNoTag(List<Long> r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof e0) == false) goto L10;
        e0 r6 = (e0) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeInt64SizeNoTag(r6.getLong(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeInt64SizeNoTag(r5.get(r1).longValue());
        r1 = r1 + 1;
        goto L11
    }

    static int computeSizeMessage(int r1, Object r2, c1 r3) {
        if ((r2 instanceof a0) == false) goto L7;
        return CodedOutputStream.computeLazyFieldSize(r1, (a0) r2);
    L7:
        return CodedOutputStream.computeMessageSize(r1, (m0) r2, r3);
    }

    static int computeSizeMessageList(int r4, List<?> r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r6 = CodedOutputStream.computeTagSize(r4) * r0;
    L6:
        if (r1 >= r0) goto L12;
        Object r2 = r5.get(r1);
        if ((r2 instanceof a0) == false) goto L10;
        int r3 = CodedOutputStream.computeLazyFieldSizeNoTag((a0) r2);
    L11:
        r6 = r6 + r3;
        r1 = r1 + 1;
        goto L6
    L10:
        r3 = CodedOutputStream.computeMessageSizeNoTag((m0) r2);
        goto L11
    L12:
        return r6;
    }

    static int computeSizeMessageList(int r4, List<?> r5, c1 r6) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r7 = CodedOutputStream.computeTagSize(r4) * r0;
    L6:
        if (r1 >= r0) goto L12;
        Object r2 = r5.get(r1);
        if ((r2 instanceof a0) == false) goto L10;
        int r3 = CodedOutputStream.computeLazyFieldSizeNoTag((a0) r2);
    L11:
        r7 = r7 + r3;
        r1 = r1 + 1;
        goto L6
    L10:
        r3 = CodedOutputStream.computeMessageSizeNoTag((m0) r2, r6);
        goto L11
    L12:
        return r7;
    }

    static int computeSizeSInt32List(int r1, List<Integer> r2, boolean r3) {
        int r0 = r2.size();
        if (r0 != 0) goto L6;
        return 0;
    L6:
        int r4 = computeSizeSInt32ListNoTag(r2);
        int r5 = CodedOutputStream.computeTagSize(r1);
        if (r3 == false) goto L11;
        return r5 + CodedOutputStream.computeLengthDelimitedFieldSize(r4);
    L11:
        return r4 + (r0 * r5);
    }

    static int computeSizeSInt32ListNoTag(List<Integer> r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof w) == false) goto L10;
        w r5 = (w) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeSInt32SizeNoTag(r5.getInt(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeSInt32SizeNoTag(r4.get(r1).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int computeSizeSInt64List(int r1, List<Long> r2, boolean r3) {
        int r0 = r2.size();
        if (r0 != 0) goto L6;
        return 0;
    L6:
        int r4 = computeSizeSInt64ListNoTag(r2);
        int r5 = CodedOutputStream.computeTagSize(r1);
        if (r3 == false) goto L11;
        return r5 + CodedOutputStream.computeLengthDelimitedFieldSize(r4);
    L11:
        return r4 + (r0 * r5);
    }

    static int computeSizeSInt64ListNoTag(List<Long> r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof e0) == false) goto L10;
        e0 r6 = (e0) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeSInt64SizeNoTag(r6.getLong(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeSInt64SizeNoTag(r5.get(r1).longValue());
        r1 = r1 + 1;
        goto L11
    }

    static int computeSizeStringList(int r4, List<?> r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r6 = CodedOutputStream.computeTagSize(r4) * r0;
        if ((r5 instanceof c0) == false) goto L14;
        c0 r7 = (c0) r5;
    L8:
        if (r1 >= r0) goto L20;
        Object r2 = r7.getRaw(r1);
        if ((r2 instanceof ByteString) == false) goto L12;
        int r3 = CodedOutputStream.computeBytesSizeNoTag((ByteString) r2);
    L13:
        r6 = r6 + r3;
        r1 = r1 + 1;
        goto L8
    L12:
        r3 = CodedOutputStream.computeStringSizeNoTag((String) r2);
    L20:
        return r6;
    L14:
        if (r1 >= r0) goto L20;
        Object r8 = r5.get(r1);
        if ((r8 instanceof ByteString) == false) goto L18;
        int r9 = CodedOutputStream.computeBytesSizeNoTag((ByteString) r8);
    L19:
        r6 = r6 + r9;
        r1 = r1 + 1;
        goto L14
    L18:
        r9 = CodedOutputStream.computeStringSizeNoTag((String) r8);
        goto L19
    }

    static int computeSizeUInt32List(int r1, List<Integer> r2, boolean r3) {
        int r0 = r2.size();
        if (r0 != 0) goto L6;
        return 0;
    L6:
        int r4 = computeSizeUInt32ListNoTag(r2);
        int r5 = CodedOutputStream.computeTagSize(r1);
        if (r3 == false) goto L11;
        return r5 + CodedOutputStream.computeLengthDelimitedFieldSize(r4);
    L11:
        return r4 + (r0 * r5);
    }

    static int computeSizeUInt32ListNoTag(List<Integer> r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof w) == false) goto L10;
        w r5 = (w) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeUInt32SizeNoTag(r5.getInt(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeUInt32SizeNoTag(r4.get(r1).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int computeSizeUInt64List(int r1, List<Long> r2, boolean r3) {
        int r0 = r2.size();
        if (r0 != 0) goto L6;
        return 0;
    L6:
        int r4 = computeSizeUInt64ListNoTag(r2);
        int r5 = CodedOutputStream.computeTagSize(r1);
        if (r3 == false) goto L11;
        return r5 + CodedOutputStream.computeLengthDelimitedFieldSize(r4);
    L11:
        return r4 + (r0 * r5);
    }

    static int computeSizeUInt64ListNoTag(List<Long> r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof e0) == false) goto L10;
        e0 r6 = (e0) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeUInt64SizeNoTag(r6.getLong(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + CodedOutputStream.computeUInt64SizeNoTag(r5.get(r1).longValue());
        r1 = r1 + 1;
        goto L11
    }

    @CanIgnoreReturnValue
    static <UT, UB> UB filterUnknownEnumList(Object r5, int r6, List<Integer> r7, x.d<?> r8, UB r9, i1<UT, UB> r10) {
        if (r8 != null) goto L5;
        return r9;
    L5:
        if ((r7 instanceof RandomAccess) == false) goto L17;
        int r0 = r7.size();
        int r1 = 0;
        int r2 = 0;
    L7:
        if (r1 >= r0) goto L15;
        int r3 = r7.get(r1).intValue();
        if (r8.findValueByNumber(r3) == null) goto L13;
        if (r1 == r2) goto L12;
        r7.set(r2, Integer.valueOf(r3));
    L12:
        r2 = r2 + 1;
    L14:
        r1 = r1 + 1;
        goto L7
    L13:
        r9 = (UB) storeUnknownEnum(r5, r6, r3, r9, r10);
        goto L14
    L15:
        if (r2 == r0) goto L23;
        r7.subList(r2, r0).clear();
    L23:
        return r9;
    L17:
        Iterator<Integer> r11 = r7.iterator();
    L19:
        if (r11.hasNext() == false) goto L23;
        int r4 = r11.next().intValue();
        if (r8.findValueByNumber(r4) != null) goto L19;
        r9 = (UB) storeUnknownEnum(r5, r6, r4, r9, r10);
        r11.remove();
        goto L19
    }

    @CanIgnoreReturnValue
    static <UT, UB> UB filterUnknownEnumList(Object r5, int r6, List<Integer> r7, x.e r8, UB r9, i1<UT, UB> r10) {
        if (r8 != null) goto L5;
        return r9;
    L5:
        if ((r7 instanceof RandomAccess) == false) goto L17;
        int r0 = r7.size();
        int r1 = 0;
        int r2 = 0;
    L7:
        if (r1 >= r0) goto L15;
        int r3 = r7.get(r1).intValue();
        if (r8.isInRange(r3) == false) goto L13;
        if (r1 == r2) goto L12;
        r7.set(r2, Integer.valueOf(r3));
    L12:
        r2 = r2 + 1;
    L14:
        r1 = r1 + 1;
        goto L7
    L13:
        r9 = (UB) storeUnknownEnum(r5, r6, r3, r9, r10);
        goto L14
    L15:
        if (r2 == r0) goto L23;
        r7.subList(r2, r0).clear();
    L23:
        return r9;
    L17:
        Iterator<Integer> r11 = r7.iterator();
    L19:
        if (r11.hasNext() == false) goto L23;
        int r4 = r11.next().intValue();
        if (r8.isInRange(r4) == true) goto L19;
        r9 = (UB) storeUnknownEnum(r5, r6, r4, r9, r10);
        r11.remove();
        goto L19
    }

    private static Class<?> getGeneratedMessageClass() {
        return Class.forName("com.google.protobuf.GeneratedMessageV3");
    L4:
        return null;
    }

    static Object getMapDefaultEntry(Class<?> r3, String r4) {
        Field[] r0 = Class.forName(r3.getName() + "$" + toCamelCase(r4, true) + "DefaultEntryHolder").getDeclaredFields();     // Catch: Throwable -> L8
        if (r0.length != 1) goto L7;
        return m1.getStaticObject(r0[0]);
    L7:
        throw new IllegalStateException("Unable to look up map field default entry holder class for " + r4 + " in " + r3.getName());     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw new RuntimeException(th);
    }

    private static i1<?, ?> getUnknownFieldSetSchema(boolean r6) {
        Class<?> r1 = getUnknownFieldSetSchemaClass();     // Catch: Throwable -> L8
        if (r1 != null) goto L6;
        return null;
    L6:
        return (i1) r1.getConstructor(new Class[]{Boolean.TYPE}).newInstance(new Object[]{Boolean.valueOf(r6)});
    L8:
        return null;
    }

    private static Class<?> getUnknownFieldSetSchemaClass() {
        return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
    L4:
        return null;
    }

    static <T, FT extends t.c<FT>> void mergeExtensions(p<FT> r1, T r2, T r3) {
        t<T> r4 = r1.getExtensions(r3);
        if (r4.isEmpty() == true) goto L6;
        r1.getMutableExtensions(r2).mergeFrom(r4);
        return;
    }

    static <T> void mergeMap(h0 r1, T r2, T r3, long r4) {
        m1.putObject(r2, r4, r1.mergeFrom(m1.getObject(r2, r4), m1.getObject(r3, r4)));
    }

    static <T, UT, UB> void mergeUnknownFields(i1<UT, UB> r1, T r2, T r3) {
        r1.setToMessage(r2, r1.merge(r1.getFromMessage(r2), r1.getFromMessage(r3)));
    }

    public static i1<?, ?> proto2UnknownFieldSetSchema() {
        return PROTO2_UNKNOWN_FIELD_SET_SCHEMA;
    }

    public static i1<?, ?> proto3UnknownFieldSetSchema() {
        return PROTO3_UNKNOWN_FIELD_SET_SCHEMA;
    }

    public static void requireGeneratedMessage(Class<?> r1) {
        if (GeneratedMessageLite.class.isAssignableFrom(r1) == true) goto L11;
        Class<?> r0 = GENERATED_MESSAGE_CLASS;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.isAssignableFrom(r1) == false) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
    }

    static boolean safeEquals(Object r0, Object r1) {
        if (r0 == r1) goto L8;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.equals(r1) == false) goto L7;
    L8:
        return true;
    }

    public static boolean shouldUseTableSwitch(int r9, int r10, int r11) {
        if (r10 >= 40) goto L5;
        return true;
    L5:
        long r3 = r11;
        if ((((((long) r10) - ((long) r9)) + 1) + 9) <= (((2 * r3) + 3) + ((r3 + 3) * 3))) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean shouldUseTableSwitch(s[] r2) {
        if (r2.length != 0) goto L6;
        return false;
    L6:
        return shouldUseTableSwitch(r2[0].getFieldNumber(), r2[r2.length - 1].getFieldNumber(), r2.length);
    }

    @CanIgnoreReturnValue
    static <UT, UB> UB storeUnknownEnum(Object r2, int r3, int r4, UB r5, i1<UT, UB> r6) {
        if (r5 != null) goto L4;
        r5 = r6.getBuilderFromMessage(r2);
    L4:
        r6.addVarint(r5, r3, r4);
        return r5;
    }

    static String toCamelCase(String r6, boolean r7) {
        StringBuilder r0 = new StringBuilder();
        int r2 = 0;
    L4:
        if (r2 >= r6.length()) goto L29;
        char r3 = r6.charAt(r2);
        if ('a' > r3) goto L15;
        if (r3 > 'z') goto L15;
        if (r7 == false) goto L12;
        int r4 = r3 - ' ';
    L11:
        r0.append((char) r4);
    L13:
        r7 = false;
    L27:
        r2 = r2 + 1;
    L12:
        r0.append(r3);
    L15:
        if ('A' > r3) goto L22;
        if (r3 > 'Z') goto L22;
        if (r2 != 0) goto L12;
        if (r7 == true) goto L12;
        r4 = r3 + ' ';
    L22:
        if ('0' <= r3) goto L24;
    L26:
        r7 = true;
        goto L27
    L24:
        if (r3 > '9') goto L26;
        r0.append(r3);
        goto L26
    L29:
        return r0.toString();
    }

    public static i1<?, ?> unknownFieldSetLiteSchema() {
        return UNKNOWN_FIELD_SET_LITE_SCHEMA;
    }

    public static void writeBool(int r0, boolean r1, Writer r2) throws IOException {
        if (r1 == false) goto L5;
        r2.writeBool(r0, true);
        return;
    }

    public static void writeBoolList(int r1, List<Boolean> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeBoolList(r1, r2, r4);
        return;
    }

    public static void writeBytes(int r1, ByteString r2, Writer r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeBytes(r1, r2);
        return;
    }

    public static void writeBytesList(int r1, List<ByteString> r2, Writer r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeBytesList(r1, r2);
        return;
    }

    public static void writeDouble(int r5, double r6, Writer r8) throws IOException {
        if (Double.doubleToRawLongBits(r6) == 0) goto L6;
        r8.writeDouble(r5, r6);
        return;
    }

    public static void writeDoubleList(int r1, List<Double> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeDoubleList(r1, r2, r4);
        return;
    }

    public static void writeEnum(int r0, int r1, Writer r2) throws IOException {
        if (r1 == 0) goto L5;
        r2.writeEnum(r0, r1);
        return;
    }

    public static void writeEnumList(int r1, List<Integer> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeEnumList(r1, r2, r4);
        return;
    }

    public static void writeFixed32(int r0, int r1, Writer r2) throws IOException {
        if (r1 == 0) goto L5;
        r2.writeFixed32(r0, r1);
        return;
    }

    public static void writeFixed32List(int r1, List<Integer> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeFixed32List(r1, r2, r4);
        return;
    }

    public static void writeFixed64(int r3, long r4, Writer r6) throws IOException {
        if (r4 == 0) goto L6;
        r6.writeFixed64(r3, r4);
        return;
    }

    public static void writeFixed64List(int r1, List<Long> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeFixed64List(r1, r2, r4);
        return;
    }

    public static void writeFloat(int r1, float r2, Writer r3) throws IOException {
        if (Float.floatToRawIntBits(r2) == 0) goto L6;
        r3.writeFloat(r1, r2);
        return;
    }

    public static void writeFloatList(int r1, List<Float> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeFloatList(r1, r2, r4);
        return;
    }

    public static void writeGroupList(int r1, List<?> r2, Writer r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeGroupList(r1, r2);
        return;
    }

    public static void writeGroupList(int r1, List<?> r2, Writer r3, c1 r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeGroupList(r1, r2, r4);
        return;
    }

    public static void writeInt32(int r0, int r1, Writer r2) throws IOException {
        if (r1 == 0) goto L5;
        r2.writeInt32(r0, r1);
        return;
    }

    public static void writeInt32List(int r1, List<Integer> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeInt32List(r1, r2, r4);
        return;
    }

    public static void writeInt64(int r3, long r4, Writer r6) throws IOException {
        if (r4 == 0) goto L6;
        r6.writeInt64(r3, r4);
        return;
    }

    public static void writeInt64List(int r1, List<Long> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeInt64List(r1, r2, r4);
        return;
    }

    public static void writeLazyFieldList(int r1, List<?> r2, Writer r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L11;
        Iterator<?> r4 = r2.iterator();
    L7:
        if (r4.hasNext() == false) goto L12;
        ((a0) r4.next()).writeTo(r3, r1);
        goto L7
    L12:
        return;
    }

    public static void writeMessage(int r0, Object r1, Writer r2) throws IOException {
        if (r1 == null) goto L5;
        r2.writeMessage(r0, r1);
        return;
    }

    public static void writeMessageList(int r1, List<?> r2, Writer r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeMessageList(r1, r2);
        return;
    }

    public static void writeMessageList(int r1, List<?> r2, Writer r3, c1 r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeMessageList(r1, r2, r4);
        return;
    }

    public static void writeSFixed32(int r0, int r1, Writer r2) throws IOException {
        if (r1 == 0) goto L5;
        r2.writeSFixed32(r0, r1);
        return;
    }

    public static void writeSFixed32List(int r1, List<Integer> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeSFixed32List(r1, r2, r4);
        return;
    }

    public static void writeSFixed64(int r3, long r4, Writer r6) throws IOException {
        if (r4 == 0) goto L6;
        r6.writeSFixed64(r3, r4);
        return;
    }

    public static void writeSFixed64List(int r1, List<Long> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeSFixed64List(r1, r2, r4);
        return;
    }

    public static void writeSInt32(int r0, int r1, Writer r2) throws IOException {
        if (r1 == 0) goto L5;
        r2.writeSInt32(r0, r1);
        return;
    }

    public static void writeSInt32List(int r1, List<Integer> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeSInt32List(r1, r2, r4);
        return;
    }

    public static void writeSInt64(int r3, long r4, Writer r6) throws IOException {
        if (r4 == 0) goto L6;
        r6.writeSInt64(r3, r4);
        return;
    }

    public static void writeSInt64List(int r1, List<Long> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeSInt64List(r1, r2, r4);
        return;
    }

    public static void writeString(int r1, Object r2, Writer r3) throws IOException {
        if ((r2 instanceof String) == false) goto L5;
        writeStringInternal(r1, (String) r2, r3);
        return;
    L5:
        writeBytes(r1, (ByteString) r2, r3);
    }

    private static void writeStringInternal(int r1, String r2, Writer r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeString(r1, r2);
        return;
    }

    public static void writeStringList(int r1, List<String> r2, Writer r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeStringList(r1, r2);
        return;
    }

    public static void writeUInt32(int r0, int r1, Writer r2) throws IOException {
        if (r1 == 0) goto L5;
        r2.writeUInt32(r0, r1);
        return;
    }

    public static void writeUInt32List(int r1, List<Integer> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeUInt32List(r1, r2, r4);
        return;
    }

    public static void writeUInt64(int r3, long r4, Writer r6) throws IOException {
        if (r4 == 0) goto L6;
        r6.writeUInt64(r3, r4);
        return;
    }

    public static void writeUInt64List(int r1, List<Long> r2, Writer r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.writeUInt64List(r1, r2, r4);
        return;
    }
}
