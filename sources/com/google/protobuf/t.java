package com.google.protobuf;

import com.google.protobuf.t.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class t<T extends c<T>> {
    private static final int DEFAULT_FIELD_MAP_ARRAY_SIZE = 16;
    private static final t DEFAULT_INSTANCE = null;
    private final f1<T, Object> fields;
    private boolean hasLazyField;
    private boolean isImmutable;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType = null;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType = null;

        static {
            int[] r0 = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = r0;
            r0[WireFormat.FieldType.DOUBLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L40
        L81:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L41
        L97:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 3;     // Catch: NoSuchFieldError -> L42
        L105:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 4;     // Catch: NoSuchFieldError -> L43
        L109:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 5;     // Catch: NoSuchFieldError -> L44
        L69:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;     // Catch: NoSuchFieldError -> L45
        L71:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 7;     // Catch: NoSuchFieldError -> L46
        L89:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 8;     // Catch: NoSuchFieldError -> L47
        L91:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 9;     // Catch: NoSuchFieldError -> L48
        L111:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 10;     // Catch: NoSuchFieldError -> L49
        L115:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 11;     // Catch: NoSuchFieldError -> L50
        L73:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 12;     // Catch: NoSuchFieldError -> L51
        L79:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 13;     // Catch: NoSuchFieldError -> L52
        L95:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 14;     // Catch: NoSuchFieldError -> L53
        L101:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 15;     // Catch: NoSuchFieldError -> L54
        L119:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 16;     // Catch: NoSuchFieldError -> L55
        L67:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 17;     // Catch: NoSuchFieldError -> L56
        L83:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 18;     // Catch: NoSuchFieldError -> L57
        L29:
            int[] r9 = new int[WireFormat.JavaType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$JavaType = r9;
            r9[WireFormat.JavaType.INT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L58
        L103:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.LONG.ordinal()] = 2;     // Catch: NoSuchFieldError -> L59
        L107:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.FLOAT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L60
        L117:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.DOUBLE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L61
        L75:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;     // Catch: NoSuchFieldError -> L62
        L85:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.STRING.ordinal()] = 6;     // Catch: NoSuchFieldError -> L63
        L87:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;     // Catch: NoSuchFieldError -> L64
        L93:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.ENUM.ordinal()] = 8;     // Catch: NoSuchFieldError -> L65
        L113:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.MESSAGE.ordinal()] = 9;     // Catch: NoSuchFieldError -> L66
            return;
        }
    }

    static final class b<T extends c<T>> {
        private f1<T, Object> fields;
        private boolean hasLazyField;
        private boolean hasNestedBuilders;
        private boolean isMutable;

        private b() {
            this(f1.newFieldMap(16));
        }

        private b(f1<T, Object> r1) {
            this.fields = r1;
            this.isMutable = true;
        }

        /* synthetic */ b(a r1) {
            this();
        }

        private t<T> buildImpl(boolean r4) {
            if (this.fields.isEmpty() == true) goto L5;
            this.isMutable = false;
            f1<T, Object> r1 = this.fields;
            if (this.hasNestedBuilders == false) goto L9;
            r1 = t.access$100(r1, false);
            replaceBuilders(r1, r4);
        L9:
            t<T> r5 = new t(r1, null);
            t.access$302(r5, this.hasLazyField);
            return r5;
        L5:
            return t.emptySet();
        }

        private void ensureIsMutable() {
            if (this.isMutable == true) goto L6;
            this.fields = t.access$100(this.fields, true);
            this.isMutable = true;
            return;
        }

        public static <T extends c<T>> b<T> fromFieldSet(t<T> r3) {
            b<T> r0 = new b(t.access$100(t.access$400(r3), true));
            ((b) r0).hasLazyField = t.access$300(r3);
            return r0;
        }

        private void mergeFromField(Map.Entry<T, Object> r4) {
            T r0 = r4.getKey();
            Object r5 = r4.getValue();
            if ((r5 instanceof z) == false) goto L6;
            r5 = ((z) r5).getValue();
        L6:
            if (r0.isRepeated() == false) goto L15;
            List r1 = (List) getFieldAllowBuilders(r0);
            if (r1 != null) goto L10;
            r1 = new ArrayList();
            this.fields.put(r0, r1);
        L10:
            Iterator r6 = ((List) r5).iterator();
        L12:
            if (r6.hasNext() == false) goto L28;
            r1.add(t.access$700(r6.next()));
            goto L12
        L28:
            return;
        L15:
            if (r0.getLiteJavaType() != WireFormat.JavaType.MESSAGE) goto L23;
            Object r2 = getFieldAllowBuilders(r0);
            if (r2 == null) goto L23;
            if ((r2 instanceof m0.a) == false) goto L22;
            r0.internalMergeFrom((m0.a) r2, (m0) r5);
            return;
        L22:
            Object r7 = r0.internalMergeFrom(((m0) r2).toBuilder(), (m0) r5).build();
            f1<T, Object> r3 = this.fields;
        L24:
            r3.put(r0, r7);
            return;
        L23:
            r3 = this.fields;
            r7 = t.access$700(r5);
            goto L24
        }

        private static Object replaceBuilder(Object r1, boolean r2) {
            if ((r1 instanceof m0.a) == true) goto L5;
            return r1;
        L5:
            m0.a r3 = (m0.a) r1;
            if (r2 == false) goto L10;
            return r3.buildPartial();
        L10:
            return r3.build();
        }

        private static <T extends c<T>> Object replaceBuilders(T r3, Object r4, boolean r5) {
            if (r4 != null) goto L5;
            return r4;
        L5:
            if (r3.getLiteJavaType() == WireFormat.JavaType.MESSAGE) goto L7;
            return r4;
        L7:
            if (r3.isRepeated() == false) goto L23;
            if ((r4 instanceof List) == false) goto L21;
            List r6 = (List) r4;
            int r0 = 0;
        L12:
            if (r0 >= r6.size()) goto L19;
            Object r1 = r6.get(r0);
            Object r2 = replaceBuilder(r1, r5);
            if (r2 == r1) goto L18;
            if (r6 != r4) goto L17;
            r6 = new ArrayList(r6);
        L17:
            r6.set(r0, r2);
        L18:
            r0 = r0 + 1;
            goto L12
        L19:
            return r6;
        L21:
            throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + r4.getClass());
        L23:
            return replaceBuilder(r4, r5);
        }

        private static <T extends c<T>> void replaceBuilders(f1<T, Object> r2, boolean r3) {
            int r0 = 0;
        L4:
            if (r0 >= r2.getNumArrayEntries()) goto L6;
            replaceBuilders(r2.getArrayEntryAt(r0), r3);
            r0 = r0 + 1;
            goto L4
        L6:
            Iterator r4 = r2.getOverflowEntries().iterator();
        L8:
            if (r4.hasNext() == false) goto L10;
            replaceBuilders((Map.Entry) r4.next(), r3);
            goto L8
        }

        private static <T extends c<T>> void replaceBuilders(Map.Entry<T, Object> r2, boolean r3) {
            r2.setValue(replaceBuilders(r2.getKey(), r2.getValue(), r3));
        }

        private void verifyType(T r5, Object r6) {
            if (t.access$500(r5.getLiteType(), r6) == false) goto L5;
            return;
        L5:
            if (r5.getLiteType().getJavaType() != WireFormat.JavaType.MESSAGE) goto L10;
            if ((r6 instanceof m0.a) == false) goto L10;
            return;
        L10:
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r5.getNumber()), r5.getLiteType().getJavaType(), r6.getClass().getName()}));
        }

        public void addRepeatedField(T r3, Object r4) {
            ensureIsMutable();
            if (r3.isRepeated() == false) goto L18;
            if (this.hasNestedBuilders == false) goto L7;
        L10:
            boolean r0 = true;
        L11:
            this.hasNestedBuilders = r0;
            verifyType(r3, r4);
            Object r1 = getFieldAllowBuilders(r3);
            if (r1 != null) goto L14;
            List r2 = new ArrayList();
            this.fields.put(r3, r2);
        L15:
            r2.add(r4);
            return;
        L14:
            r2 = (List) r1;
            goto L15
        L7:
            if ((r4 instanceof m0.a) == true) goto L10;
            r0 = false;
            goto L11
        L18:
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }

        public t<T> build() {
            return buildImpl(false);
        }

        public t<T> buildPartial() {
            return buildImpl(true);
        }

        public void clearField(T r2) {
            ensureIsMutable();
            this.fields.remove(r2);
            if (this.fields.isEmpty() == false) goto L6;
            this.hasLazyField = false;
            return;
        }

        public Map<T, Object> getAllFields() {
            if (this.hasLazyField == false) goto L10;
            f1 r0 = t.access$100(this.fields, false);
            if (this.fields.isImmutable() == false) goto L7;
            r0.makeImmutable();
        L8:
            return r0;
        L7:
            replaceBuilders(r0, true);
            goto L8
        L10:
            if (this.fields.isImmutable() == false) goto L13;
            return this.fields;
        L13:
            return Collections.unmodifiableMap(this.fields);
        }

        public Object getField(T r3) {
            return replaceBuilders(r3, getFieldAllowBuilders(r3), true);
        }

        Object getFieldAllowBuilders(T r2) {
            Object r3 = this.fields.get(r2);
            if ((r3 instanceof z) == true) goto L5;
            return r3;
        L5:
            return ((z) r3).getValue();
        }

        public Object getRepeatedField(T r2, int r3) {
            if (this.hasNestedBuilders == false) goto L6;
            ensureIsMutable();
        L6:
            return replaceBuilder(getRepeatedFieldAllowBuilders(r2, r3), true);
        }

        Object getRepeatedFieldAllowBuilders(T r2, int r3) {
            if (r2.isRepeated() == false) goto L11;
            Object r4 = getFieldAllowBuilders(r2);
            if (r4 == null) goto L9;
            return ((List) r4).get(r3);
        L9:
            throw new IndexOutOfBoundsException();
        L11:
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }

        public int getRepeatedFieldCount(T r2) {
            if (r2.isRepeated() == false) goto L11;
            Object r3 = getFieldAllowBuilders(r2);
            if (r3 != null) goto L9;
            return 0;
        L9:
            return ((List) r3).size();
        L11:
            throw new IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
        }

        public boolean hasField(T r2) {
            if (r2.isRepeated() == true) goto L10;
            if (this.fields.get(r2) == null) goto L7;
            return true;
        L7:
            return false;
        L10:
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }

        public boolean isInitialized() {
            int r1 = 0;
        L4:
            if (r1 >= this.fields.getNumArrayEntries()) goto L9;
            if (t.access$600(this.fields.getArrayEntryAt(r1)) == false) goto L7;
            r1 = r1 + 1;
            goto L4
        L7:
            return false;
        L9:
            Iterator r2 = this.fields.getOverflowEntries().iterator();
        L11:
            if (r2.hasNext() == false) goto L15;
            if (t.access$600((Map.Entry) r2.next()) == true) goto L11;
            return false;
        L15:
            return true;
        }

        public void mergeFrom(t<T> r3) {
            ensureIsMutable();
            int r0 = 0;
        L4:
            if (r0 >= t.access$400(r3).getNumArrayEntries()) goto L6;
            mergeFromField(t.access$400(r3).getArrayEntryAt(r0));
            r0 = r0 + 1;
            goto L4
        L6:
            Iterator r4 = t.access$400(r3).getOverflowEntries().iterator();
        L8:
            if (r4.hasNext() == false) goto L10;
            mergeFromField((Map.Entry) r4.next());
            goto L8
        }

        public void setField(T r6, Object r7) {
            ensureIsMutable();
            boolean r1 = false;
            if (r6.isRepeated() == true) goto L5;
            verifyType(r6, r7);
        L22:
            if ((r7 instanceof z) == false) goto L25;
            this.hasLazyField = true;
        L25:
            if (this.hasNestedBuilders == false) goto L27;
        L28:
            r1 = true;
        L29:
            this.hasNestedBuilders = r1;
            this.fields.put(r6, r7);
            return;
        L27:
            if ((r7 instanceof m0.a) == false) goto L29;
        L5:
            if ((r7 instanceof List) == false) goto L19;
            ArrayList r0 = new ArrayList((List) r7);
            Iterator r8 = r0.iterator();
        L8:
            if (r8.hasNext() == false) goto L17;
            Object r3 = r8.next();
            verifyType(r6, r3);
            if (this.hasNestedBuilders == false) goto L12;
        L15:
            boolean r4 = true;
        L16:
            this.hasNestedBuilders = r4;
            goto L8
        L12:
            if ((r3 instanceof m0.a) == true) goto L15;
            r4 = false;
            goto L16
        L17:
            r7 = r0;
            goto L22
        L19:
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }

        public void setRepeatedField(T r2, int r3, Object r4) {
            ensureIsMutable();
            if (r2.isRepeated() == false) goto L18;
            if (this.hasNestedBuilders == false) goto L7;
        L10:
            boolean r0 = true;
        L11:
            this.hasNestedBuilders = r0;
            Object r1 = getFieldAllowBuilders(r2);
            if (r1 == null) goto L16;
            verifyType(r2, r4);
            ((List) r1).set(r3, r4);
            return;
        L16:
            throw new IndexOutOfBoundsException();
        L7:
            if ((r4 instanceof m0.a) == true) goto L10;
            r0 = false;
            goto L11
        L18:
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
    }

    public interface c<T extends c<T>> extends Comparable<T> {
        x.d<?> getEnumType();

        WireFormat.JavaType getLiteJavaType();

        WireFormat.FieldType getLiteType();

        int getNumber();

        m0.a internalMergeFrom(m0.a r1, m0 r2);

        boolean isPacked();

        boolean isRepeated();
    }

    static {
        DEFAULT_INSTANCE = new t(true);
    }

    private t() {
        this.fields = f1.newFieldMap(16);
    }

    private t(f1<T, Object> r1) {
        this.fields = r1;
        makeImmutable();
    }

    /* synthetic */ t(f1 r1, a r2) {
        this(r1);
    }

    private t(boolean r1) {
        this(f1.newFieldMap(0));
        makeImmutable();
    }

    static /* synthetic */ f1 access$100(f1 r0, boolean r1) {
        return cloneAllFieldsMap(r0, r1);
    }

    static /* synthetic */ boolean access$300(t r0) {
        return r0.hasLazyField;
    }

    static /* synthetic */ boolean access$302(t r0, boolean r1) {
        r0.hasLazyField = r1;
        return r1;
    }

    static /* synthetic */ f1 access$400(t r0) {
        return r0.fields;
    }

    static /* synthetic */ boolean access$500(WireFormat.FieldType r0, Object r1) {
        return isValidType(r0, r1);
    }

    static /* synthetic */ boolean access$600(Map.Entry r0) {
        return isInitialized(r0);
    }

    static /* synthetic */ Object access$700(Object r0) {
        return cloneIfMutable(r0);
    }

    private static <T extends c<T>> f1<T, Object> cloneAllFieldsMap(f1<T, Object> r3, boolean r4) {
        f1<T, Object> r0 = f1.newFieldMap(16);
        int r1 = 0;
    L4:
        if (r1 >= r3.getNumArrayEntries()) goto L6;
        cloneFieldEntry(r0, r3.getArrayEntryAt(r1), r4);
        r1 = r1 + 1;
        goto L4
    L6:
        Iterator r5 = r3.getOverflowEntries().iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        cloneFieldEntry(r0, (Map.Entry) r5.next(), r4);
        goto L8
    L10:
        return r0;
    }

    private static <T extends c<T>> void cloneFieldEntry(Map<T, Object> r2, Map.Entry<T, Object> r3, boolean r4) {
        T r0 = r3.getKey();
        Object r5 = r3.getValue();
        if ((r5 instanceof z) == false) goto L6;
        r5 = ((z) r5).getValue();
    L5:
        r2.put(r0, r5);
        return;
    L6:
        if (r4 == false) goto L5;
        if ((r5 instanceof List) == false) goto L5;
        r2.put(r0, new ArrayList((List) r5));
    }

    private static Object cloneIfMutable(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L6;
        byte[] r4 = (byte[]) r3;
        byte[] r0 = new byte[r4.length];
        System.arraycopy(r4, 0, r0, 0, r4.length);
        return r0;
    L6:
        return r3;
    }

    static int computeElementSize(WireFormat.FieldType r1, int r2, Object r3) {
        int r4 = CodedOutputStream.computeTagSize(r2);
        if (r1 != WireFormat.FieldType.GROUP) goto L6;
        r4 = r4 * 2;
    L6:
        return r4 + computeElementSizeNoTag(r1, r3);
    }

    static int computeElementSizeNoTag(WireFormat.FieldType r1, Object r2) {
        switch(a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r1.ordinal()]) {
            case 1: goto L57;
            case 2: goto L55;
            case 3: goto L53;
            case 4: goto L51;
            case 5: goto L49;
            case 6: goto L47;
            case 7: goto L45;
            case 8: goto L43;
            case 9: goto L41;
            case 10: goto L35;
            case 11: goto L29;
            case 12: goto L23;
            case 13: goto L21;
            case 14: goto L19;
            case 15: goto L17;
            case 16: goto L15;
            case 17: goto L13;
            case 18: goto L7;
            default: goto L5;
        };
    L5:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L7:
        if ((r2 instanceof x.c) == false) goto L11;
        return CodedOutputStream.computeEnumSizeNoTag(((x.c) r2).getNumber());
    L11:
        return CodedOutputStream.computeEnumSizeNoTag(((Integer) r2).intValue());
    L13:
        return CodedOutputStream.computeSInt64SizeNoTag(((Long) r2).longValue());
    L15:
        return CodedOutputStream.computeSInt32SizeNoTag(((Integer) r2).intValue());
    L17:
        return CodedOutputStream.computeSFixed64SizeNoTag(((Long) r2).longValue());
    L19:
        return CodedOutputStream.computeSFixed32SizeNoTag(((Integer) r2).intValue());
    L21:
        return CodedOutputStream.computeUInt32SizeNoTag(((Integer) r2).intValue());
    L23:
        if ((r2 instanceof ByteString) == false) goto L27;
        return CodedOutputStream.computeBytesSizeNoTag((ByteString) r2);
    L27:
        return CodedOutputStream.computeByteArraySizeNoTag((byte[]) r2);
    L29:
        if ((r2 instanceof ByteString) == false) goto L33;
        return CodedOutputStream.computeBytesSizeNoTag((ByteString) r2);
    L33:
        return CodedOutputStream.computeStringSizeNoTag((String) r2);
    L35:
        if ((r2 instanceof z) == false) goto L39;
        return CodedOutputStream.computeLazyFieldSizeNoTag((z) r2);
    L39:
        return CodedOutputStream.computeMessageSizeNoTag((m0) r2);
    L41:
        return CodedOutputStream.computeGroupSizeNoTag((m0) r2);
    L43:
        return CodedOutputStream.computeBoolSizeNoTag(((Boolean) r2).booleanValue());
    L45:
        return CodedOutputStream.computeFixed32SizeNoTag(((Integer) r2).intValue());
    L47:
        return CodedOutputStream.computeFixed64SizeNoTag(((Long) r2).longValue());
    L49:
        return CodedOutputStream.computeInt32SizeNoTag(((Integer) r2).intValue());
    L51:
        return CodedOutputStream.computeUInt64SizeNoTag(((Long) r2).longValue());
    L53:
        return CodedOutputStream.computeInt64SizeNoTag(((Long) r2).longValue());
    L55:
        return CodedOutputStream.computeFloatSizeNoTag(((Float) r2).floatValue());
    L57:
        return CodedOutputStream.computeDoubleSizeNoTag(((Double) r2).doubleValue());
    }

    public static int computeFieldSize(c<?> r3, Object r4) {
        WireFormat.FieldType r0 = r3.getLiteType();
        int r1 = r3.getNumber();
        if (r3.isRepeated() == false) goto L18;
        int r2 = 0;
        List r5 = (List) r4;
        if (r3.isPacked() == false) goto L12;
        Iterator r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L11;
        r2 = r2 + computeElementSizeNoTag(r0, r6.next());
        goto L8
    L11:
        return (CodedOutputStream.computeTagSize(r1) + r2) + CodedOutputStream.computeUInt32SizeNoTag(r2);
    L12:
        Iterator r7 = r5.iterator();
    L14:
        if (r7.hasNext() == false) goto L16;
        r2 = r2 + computeElementSize(r0, r1, r7.next());
        goto L14
    L16:
        return r2;
    L18:
        return computeElementSize(r0, r1, r4);
    }

    public static <T extends c<T>> t<T> emptySet() {
        return DEFAULT_INSTANCE;
    }

    private int getMessageSetSerializedSize(Map.Entry<T, Object> r5) {
        T r0 = r5.getKey();
        Object r1 = r5.getValue();
        if (r0.getLiteJavaType() != WireFormat.JavaType.MESSAGE) goto L15;
        if (r0.isRepeated() == true) goto L15;
        if (r0.isPacked() == true) goto L15;
        boolean r2 = r1 instanceof z;
        int r6 = r5.getKey().getNumber();
        if (r2 == false) goto L13;
        return CodedOutputStream.computeLazyFieldMessageSetExtensionSize(r6, (z) r1);
    L13:
        return CodedOutputStream.computeMessageSetExtensionSize(r6, (m0) r1);
    L15:
        return computeFieldSize(r0, r1);
    }

    static int getWireFormatForFieldType(WireFormat.FieldType r0, boolean r1) {
        if (r1 == false) goto L6;
        return 2;
    L6:
        return r0.getWireType();
    }

    private static <T extends c<T>> boolean isInitialized(Map.Entry<T, Object> r3) {
        T r0 = r3.getKey();
        if (r0.getLiteJavaType() != WireFormat.JavaType.MESSAGE) goto L15;
        boolean r1 = r0.isRepeated();
        Object r4 = r3.getValue();
        if (r1 == false) goto L14;
        Iterator r5 = ((List) r4).iterator();
    L8:
        if (r5.hasNext() == false) goto L20;
        if (isMessageFieldValueInitialized(r5.next()) == true) goto L8;
        return false;
    L20:
        return true;
    L14:
        return isMessageFieldValueInitialized(r4);
    L15:
        return true;
    }

    private static boolean isMessageFieldValueInitialized(Object r1) {
        if ((r1 instanceof n0) == false) goto L7;
        return ((n0) r1).isInitialized();
    L7:
        if ((r1 instanceof z) == false) goto L11;
        return true;
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static boolean isValidType(WireFormat.FieldType r2, Object r3) {
        x.checkNotNull(r3);
        switch(a.$SwitchMap$com$google$protobuf$WireFormat$JavaType[r2.getJavaType().ordinal()]) {
            case 1: goto L37;
            case 2: goto L35;
            case 3: goto L33;
            case 4: goto L31;
            case 5: goto L29;
            case 6: goto L27;
            case 7: goto L20;
            case 8: goto L13;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        if ((r3 instanceof m0) == false) goto L8;
        return true;
    L8:
        if ((r3 instanceof z) == true) goto L39;
        return false;
    L39:
        return true;
    L13:
        if ((r3 instanceof Integer) == false) goto L15;
        return true;
    L15:
        if ((r3 instanceof x.c) == true) goto L41;
        return false;
    L41:
        return true;
    L20:
        if ((r3 instanceof ByteString) == false) goto L22;
        return true;
    L22:
        if ((r3 instanceof byte[]) == true) goto L43;
        return false;
    L43:
        return true;
    L27:
        return r3 instanceof String;
    L29:
        return r3 instanceof Boolean;
    L31:
        return r3 instanceof Double;
    L33:
        return r3 instanceof Float;
    L35:
        return r3 instanceof Long;
    L37:
        return r3 instanceof Integer;
    }

    private void mergeFromField(Map.Entry<T, Object> r5) {
        T r0 = r5.getKey();
        Object r6 = r5.getValue();
        if ((r6 instanceof z) == false) goto L6;
        r6 = ((z) r6).getValue();
    L6:
        if (r0.isRepeated() == false) goto L16;
        Object r1 = getField(r0);
        if (r1 != null) goto L10;
        r1 = new ArrayList();
    L10:
        Iterator r7 = ((List) r6).iterator();
    L12:
        if (r7.hasNext() == false) goto L14;
        ((List) r1).add(cloneIfMutable(r7.next()));
        goto L12
    L14:
        this.fields.put(r0, r1);
        return;
    L16:
        if (r0.getLiteJavaType() != WireFormat.JavaType.MESSAGE) goto L21;
        Object r2 = getField(r0);
        if (r2 == null) goto L21;
        Object r8 = r0.internalMergeFrom(((m0) r2).toBuilder(), (m0) r6).build();
        f1<T, Object> r3 = this.fields;
    L22:
        r3.put(r0, r8);
        return;
    L21:
        r3 = this.fields;
        r8 = cloneIfMutable(r6);
        goto L22
    }

    public static <T extends c<T>> b<T> newBuilder() {
        return new b(null);
    }

    public static <T extends c<T>> t<T> newFieldSet() {
        return new t();
    }

    public static Object readPrimitiveField(i r0, WireFormat.FieldType r1, boolean r2) throws IOException {
        if (r2 == false) goto L6;
        WireFormat.Utf8Validation r3 = WireFormat.Utf8Validation.STRICT;
    L5:
        return WireFormat.readPrimitiveField(r0, r1, r3);
    L6:
        r3 = WireFormat.Utf8Validation.LOOSE;
        goto L5
    }

    private void verifyType(T r5, Object r6) {
        if (isValidType(r5.getLiteType(), r6) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r5.getNumber()), r5.getLiteType().getJavaType(), r6.getClass().getName()}));
    }

    static void writeElement(CodedOutputStream r1, WireFormat.FieldType r2, int r3, Object r4) throws IOException {
        if (r2 != WireFormat.FieldType.GROUP) goto L5;
        r1.writeGroup(r3, (m0) r4);
        return;
    L5:
        r1.writeTag(r3, getWireFormatForFieldType(r2, false));
        writeElementNoTag(r1, r2, r4);
    }

    static void writeElementNoTag(CodedOutputStream r1, WireFormat.FieldType r2, Object r3) throws IOException {
        switch(a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r2.ordinal()]) {
            case 1: goto L32;
            case 2: goto L31;
            case 3: goto L30;
            case 4: goto L29;
            case 5: goto L28;
            case 6: goto L27;
            case 7: goto L26;
            case 8: goto L25;
            case 9: goto L24;
            case 10: goto L23;
            case 11: goto L20;
            case 12: goto L16;
            case 13: goto L14;
            case 14: goto L13;
            case 15: goto L12;
            case 16: goto L11;
            case 17: goto L10;
            case 18: goto L6;
            default: goto L52;
        };
    L10:
        r1.writeSInt64NoTag(((Long) r3).longValue());
        return;
    L11:
        r1.writeSInt32NoTag(((Integer) r3).intValue());
        return;
    L12:
        r1.writeSFixed64NoTag(((Long) r3).longValue());
        return;
    L13:
        r1.writeSFixed32NoTag(((Integer) r3).intValue());
        return;
    L14:
        r1.writeUInt32NoTag(((Integer) r3).intValue());
        return;
    L23:
        r1.writeMessageNoTag((m0) r3);
        return;
    L24:
        r1.writeGroupNoTag((m0) r3);
        return;
    L25:
        r1.writeBoolNoTag(((Boolean) r3).booleanValue());
        return;
    L26:
        r1.writeFixed32NoTag(((Integer) r3).intValue());
        return;
    L27:
        r1.writeFixed64NoTag(((Long) r3).longValue());
        return;
    L28:
        r1.writeInt32NoTag(((Integer) r3).intValue());
        return;
    L29:
        r1.writeUInt64NoTag(((Long) r3).longValue());
        return;
    L30:
        r1.writeInt64NoTag(((Long) r3).longValue());
        return;
    L31:
        r1.writeFloatNoTag(((Float) r3).floatValue());
        return;
    L32:
        r1.writeDoubleNoTag(((Double) r3).doubleValue());
        return;
    L52:
        return;
    L6:
        if ((r3 instanceof x.c) == false) goto L8;
        int r4 = ((x.c) r3).getNumber();
    L9:
        r1.writeEnumNoTag(r4);
        return;
    L8:
        r4 = ((Integer) r3).intValue();
        goto L9
    L16:
        if ((r3 instanceof ByteString) == true) goto L21;
        r1.writeByteArrayNoTag((byte[]) r3);
        return;
    L21:
        r1.writeBytesNoTag((ByteString) r3);
        return;
    L20:
        if ((r3 instanceof ByteString) == true) goto L21;
        r1.writeStringNoTag((String) r3);
    }

    public static void writeField(c<?> r3, Object r4, CodedOutputStream r5) throws IOException {
        WireFormat.FieldType r0 = r3.getLiteType();
        int r1 = r3.getNumber();
        if (r3.isRepeated() == false) goto L19;
        List r6 = (List) r4;
        if (r3.isPacked() == false) goto L14;
        r5.writeTag(r1, 2);
        int r7 = 0;
        Iterator r2 = r6.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r7 = r7 + computeElementSizeNoTag(r0, r2.next());
        goto L8
    L10:
        r5.writeUInt32NoTag(r7);
        Iterator r8 = r6.iterator();
    L12:
        if (r8.hasNext() == false) goto L27;
        writeElementNoTag(r5, r0, r8.next());
        goto L12
    L27:
        return;
    L14:
        Iterator r9 = r6.iterator();
    L16:
        if (r9.hasNext() == false) goto L28;
        writeElement(r5, r0, r1, r9.next());
        goto L16
    L28:
        return;
    L19:
        if ((r4 instanceof z) == false) goto L21;
        writeElement(r5, r0, r1, ((z) r4).getValue());
        return;
    L21:
        writeElement(r5, r0, r1, r4);
    }

    private void writeMessageSetTo(Map.Entry<T, Object> r4, CodedOutputStream r5) throws IOException {
        T r0 = r4.getKey();
        if (r0.getLiteJavaType() == WireFormat.JavaType.MESSAGE) goto L5;
    L12:
        writeField(r0, r4.getValue(), r5);
        return;
    L5:
        if (r0.isRepeated() == true) goto L12;
        if (r0.isPacked() == true) goto L12;
        Object r1 = r4.getValue();
        if ((r1 instanceof z) == false) goto L11;
        r1 = ((z) r1).getValue();
    L11:
        r5.writeMessageSetExtension(r4.getKey().getNumber(), (m0) r1);
    }

    public void addRepeatedField(T r3, Object r4) {
        if (r3.isRepeated() == false) goto L11;
        verifyType(r3, r4);
        Object r0 = getField(r3);
        if (r0 != null) goto L7;
        List r1 = new ArrayList();
        this.fields.put(r3, r1);
    L8:
        r1.add(r4);
        return;
    L7:
        r1 = (List) r0;
        goto L8
    L11:
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    public void clear() {
        this.fields.clear();
        this.hasLazyField = false;
    }

    public void clearField(T r2) {
        this.fields.remove(r2);
        if (this.fields.isEmpty() == false) goto L6;
        this.hasLazyField = false;
        return;
    }

    public t<T> clone() {
        t<T> r0 = newFieldSet();
        int r1 = 0;
    L4:
        if (r1 >= this.fields.getNumArrayEntries()) goto L6;
        Map.Entry<K, Object> r2 = this.fields.getArrayEntryAt(r1);
        r0.setField((c) r2.getKey(), r2.getValue());
        r1 = r1 + 1;
        goto L4
    L6:
        Iterator r3 = this.fields.getOverflowEntries().iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        Map.Entry r4 = (Map.Entry) r3.next();
        r0.setField((c) r4.getKey(), r4.getValue());
        goto L8
    L10:
        r0.hasLazyField = this.hasLazyField;
        return r0;
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m26clone() throws CloneNotSupportedException {
        return clone();
    }

    Iterator<Map.Entry<T, Object>> descendingIterator() {
        if (this.hasLazyField == false) goto L7;
        return new z.c(this.fields.descendingEntrySet().iterator());
    L7:
        return this.fields.descendingEntrySet().iterator();
    }

    public boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof t) == true) goto L10;
        return false;
    L10:
        return this.fields.equals(((t) r2).fields);
    }

    public Map<T, Object> getAllFields() {
        if (this.hasLazyField == false) goto L9;
        f1 r0 = cloneAllFieldsMap(this.fields, false);
        if (this.fields.isImmutable() == false) goto L7;
        r0.makeImmutable();
    L7:
        return r0;
    L9:
        if (this.fields.isImmutable() == false) goto L12;
        return this.fields;
    L12:
        return Collections.unmodifiableMap(this.fields);
    }

    public Object getField(T r2) {
        Object r3 = this.fields.get(r2);
        if ((r3 instanceof z) == true) goto L5;
        return r3;
    L5:
        return ((z) r3).getValue();
    }

    public int getMessageSetSerializedSize() {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= this.fields.getNumArrayEntries()) goto L6;
        r1 = r1 + getMessageSetSerializedSize(this.fields.getArrayEntryAt(r0));
        r0 = r0 + 1;
        goto L4
    L6:
        Iterator r2 = this.fields.getOverflowEntries().iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r1 = r1 + getMessageSetSerializedSize((Map.Entry) r2.next());
        goto L8
    L10:
        return r1;
    }

    public Object getRepeatedField(T r2, int r3) {
        if (r2.isRepeated() == false) goto L11;
        Object r4 = getField(r2);
        if (r4 == null) goto L9;
        return ((List) r4).get(r3);
    L9:
        throw new IndexOutOfBoundsException();
    L11:
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int getRepeatedFieldCount(T r2) {
        if (r2.isRepeated() == false) goto L11;
        Object r3 = getField(r2);
        if (r3 != null) goto L9;
        return 0;
    L9:
        return ((List) r3).size();
    L11:
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int getSerializedSize() {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= this.fields.getNumArrayEntries()) goto L6;
        Map.Entry<K, Object> r2 = this.fields.getArrayEntryAt(r0);
        r1 = r1 + computeFieldSize((c) r2.getKey(), r2.getValue());
        r0 = r0 + 1;
        goto L4
    L6:
        Iterator r3 = this.fields.getOverflowEntries().iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        Map.Entry r4 = (Map.Entry) r3.next();
        r1 = r1 + computeFieldSize((c) r4.getKey(), r4.getValue());
        goto L8
    L10:
        return r1;
    }

    public boolean hasField(T r2) {
        if (r2.isRepeated() == true) goto L10;
        if (this.fields.get(r2) == null) goto L7;
        return true;
    L7:
        return false;
    L10:
        throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
    }

    public int hashCode() {
        return this.fields.hashCode();
    }

    boolean isEmpty() {
        return this.fields.isEmpty();
    }

    public boolean isImmutable() {
        return this.isImmutable;
    }

    public boolean isInitialized() {
        int r1 = 0;
    L4:
        if (r1 >= this.fields.getNumArrayEntries()) goto L9;
        if (isInitialized(this.fields.getArrayEntryAt(r1)) == false) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return false;
    L9:
        Iterator r2 = this.fields.getOverflowEntries().iterator();
    L11:
        if (r2.hasNext() == false) goto L15;
        if (isInitialized((Map.Entry) r2.next()) == true) goto L11;
        return false;
    L15:
        return true;
    }

    public Iterator<Map.Entry<T, Object>> iterator() {
        if (this.hasLazyField == false) goto L7;
        return new z.c(this.fields.entrySet().iterator());
    L7:
        return this.fields.entrySet().iterator();
    }

    public void makeImmutable() {
        if (this.isImmutable == false) goto L5;
        return;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= this.fields.getNumArrayEntries()) goto L12;
        Map.Entry<K, Object> r1 = this.fields.getArrayEntryAt(r0);
        if ((r1.getValue() instanceof GeneratedMessageLite) == false) goto L11;
        ((GeneratedMessageLite) r1.getValue()).makeImmutable();
    L11:
        r0 = r0 + 1;
        goto L7
    L12:
        this.fields.makeImmutable();
        this.isImmutable = true;
    }

    public void mergeFrom(t<T> r3) {
        int r0 = 0;
    L4:
        if (r0 >= r3.fields.getNumArrayEntries()) goto L6;
        mergeFromField(r3.fields.getArrayEntryAt(r0));
        r0 = r0 + 1;
        goto L4
    L6:
        Iterator r4 = r3.fields.getOverflowEntries().iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        mergeFromField((Map.Entry) r4.next());
        goto L8
    }

    public void setField(T r3, Object r4) {
        if (r3.isRepeated() == true) goto L5;
        verifyType(r3, r4);
    L15:
        if ((r4 instanceof z) == false) goto L17;
        this.hasLazyField = true;
    L17:
        this.fields.put(r3, r4);
        return;
    L5:
        if ((r4 instanceof List) == false) goto L12;
        ArrayList r0 = new ArrayList();
        r0.addAll((List) r4);
        Iterator r5 = r0.iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        verifyType(r3, r5.next());
        goto L8
    L10:
        r4 = r0;
        goto L15
    L12:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public void setRepeatedField(T r2, int r3, Object r4) {
        if (r2.isRepeated() == false) goto L11;
        Object r0 = getField(r2);
        if (r0 == null) goto L9;
        verifyType(r2, r4);
        ((List) r0).set(r3, r4);
        return;
    L9:
        throw new IndexOutOfBoundsException();
    L11:
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public void writeMessageSetTo(CodedOutputStream r3) throws IOException {
        int r0 = 0;
    L4:
        if (r0 >= this.fields.getNumArrayEntries()) goto L6;
        writeMessageSetTo(this.fields.getArrayEntryAt(r0), r3);
        r0 = r0 + 1;
        goto L4
    L6:
        Iterator r1 = this.fields.getOverflowEntries().iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        writeMessageSetTo((Map.Entry) r1.next(), r3);
        goto L8
    }

    public void writeTo(CodedOutputStream r4) throws IOException {
        int r0 = 0;
    L4:
        if (r0 >= this.fields.getNumArrayEntries()) goto L6;
        Map.Entry<K, Object> r1 = this.fields.getArrayEntryAt(r0);
        writeField((c) r1.getKey(), r1.getValue(), r4);
        r0 = r0 + 1;
        goto L4
    L6:
        Iterator r2 = this.fields.getOverflowEntries().iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        Map.Entry r3 = (Map.Entry) r2.next();
        writeField((c) r3.getKey(), r3.getValue(), r4);
        goto L8
    }
}
