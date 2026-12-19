package com.google.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class s implements Comparable<s> {
    private final Field cachedSizeField;
    private final boolean enforceUtf8;
    private final x.e enumVerifier;
    private final Field field;
    private final int fieldNumber;
    private final Object mapDefaultEntry;
    private final Class<?> messageClass;
    private final u0 oneof;
    private final Class<?> oneofStoredType;
    private final Field presenceField;
    private final int presenceMask;
    private final boolean required;
    private final FieldType type;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$FieldType = null;

        static {
            int[] r0 = new int[FieldType.values().length];
            $SwitchMap$com$google$protobuf$FieldType = r0;
            r0[FieldType.MESSAGE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$google$protobuf$FieldType[FieldType.GROUP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$google$protobuf$FieldType[FieldType.MESSAGE_LIST.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$google$protobuf$FieldType[FieldType.GROUP_LIST.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public static final class b {
        private Field cachedSizeField;
        private boolean enforceUtf8;
        private x.e enumVerifier;
        private Field field;
        private int fieldNumber;
        private Object mapDefaultEntry;
        private u0 oneof;
        private Class<?> oneofStoredType;
        private Field presenceField;
        private int presenceMask;
        private boolean required;
        private FieldType type;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        public s build() {
            u0 r2 = this.oneof;
            if (r2 != null) goto L5;
            Object r0 = this.mapDefaultEntry;
            if (r0 != null) goto L9;
            Field r4 = this.presenceField;
            if (r4 == null) goto L18;
            boolean r1 = this.required;
            Field r3 = this.field;
            int r5 = this.fieldNumber;
            FieldType r6 = this.type;
            int r7 = this.presenceMask;
            boolean r8 = this.enforceUtf8;
            x.e r9 = this.enumVerifier;
            if (r1 == false) goto L17;
            return s.forProto2RequiredField(r3, r5, r6, r4, r7, r8, r9);
        L17:
            return s.forProto2OptionalField(r3, r5, r6, r4, r7, r8, r9);
        L18:
            x.e r10 = this.enumVerifier;
            if (r10 == null) goto L26;
            Field r11 = this.cachedSizeField;
            if (r11 != null) goto L25;
            return s.forFieldWithEnumVerifier(this.field, this.fieldNumber, this.type, r10);
        L25:
            return s.forPackedFieldWithEnumVerifier(this.field, this.fieldNumber, this.type, r10, r11);
        L26:
            Field r12 = this.cachedSizeField;
            if (r12 != null) goto L31;
            return s.forField(this.field, this.fieldNumber, this.type, this.enforceUtf8);
        L31:
            return s.forPackedField(this.field, this.fieldNumber, this.type, r12);
        L9:
            return s.forMapField(this.field, this.fieldNumber, r0, this.enumVerifier);
        L5:
            return s.forOneofMemberField(this.fieldNumber, this.type, r2, this.oneofStoredType, this.enforceUtf8, this.enumVerifier);
        }

        public b withCachedSizeField(Field r1) {
            this.cachedSizeField = r1;
            return this;
        }

        public b withEnforceUtf8(boolean r1) {
            this.enforceUtf8 = r1;
            return this;
        }

        public b withEnumVerifier(x.e r1) {
            this.enumVerifier = r1;
            return this;
        }

        public b withField(Field r2) {
            if (this.oneof != null) goto L7;
            this.field = r2;
            return this;
        L7:
            throw new IllegalStateException("Cannot set field when building a oneof.");
        }

        public b withFieldNumber(int r1) {
            this.fieldNumber = r1;
            return this;
        }

        public b withMapDefaultEntry(Object r1) {
            this.mapDefaultEntry = r1;
            return this;
        }

        public b withOneof(u0 r2, Class<?> r3) {
            if (this.field != null) goto L9;
            if (this.presenceField != null) goto L9;
            this.oneof = r2;
            this.oneofStoredType = r3;
            return this;
        L9:
            throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
        }

        public b withPresence(Field r2, int r3) {
            this.presenceField = (Field) x.checkNotNull(r2, "presenceField");
            this.presenceMask = r3;
            return this;
        }

        public b withRequired(boolean r1) {
            this.required = r1;
            return this;
        }

        public b withType(FieldType r1) {
            this.type = r1;
            return this;
        }
    }

    private s(Field r1, int r2, FieldType r3, Class<?> r4, Field r5, int r6, boolean r7, boolean r8, u0 r9, Class<?> r10, Object r11, x.e r12, Field r13) {
        this.field = r1;
        this.type = r3;
        this.messageClass = r4;
        this.fieldNumber = r2;
        this.presenceField = r5;
        this.presenceMask = r6;
        this.required = r7;
        this.enforceUtf8 = r8;
        this.oneof = r9;
        this.oneofStoredType = r10;
        this.mapDefaultEntry = r11;
        this.enumVerifier = r12;
        this.cachedSizeField = r13;
    }

    private static void checkFieldNumber(int r3) {
        if (r3 <= 0) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("fieldNumber must be positive: " + r3);
    }

    public static s forField(Field r15, int r16, FieldType r17, boolean r18) {
        checkFieldNumber(r16);
        x.checkNotNull(r15, "field");
        x.checkNotNull(r17, "fieldType");
        if (r17 == FieldType.MESSAGE_LIST) goto L9;
        if (r17 == FieldType.GROUP_LIST) goto L9;
        return new s(r15, r16, r17, null, null, 0, false, r18, null, null, null, null, null);
    L9:
        throw new IllegalStateException("Shouldn't be called for repeated message fields.");
    }

    public static s forFieldWithEnumVerifier(Field r15, int r16, FieldType r17, x.e r18) {
        checkFieldNumber(r16);
        x.checkNotNull(r15, "field");
        return new s(r15, r16, r17, null, null, 0, false, false, null, null, null, r18, null);
    }

    public static s forMapField(Field r15, int r16, Object r17, x.e r18) {
        x.checkNotNull(r17, "mapDefaultEntry");
        checkFieldNumber(r16);
        x.checkNotNull(r15, "field");
        return new s(r15, r16, FieldType.MAP, null, null, 0, false, true, null, null, r17, r18, null);
    }

    public static s forOneofMemberField(int r15, FieldType r16, u0 r17, Class<?> r18, boolean r19, x.e r20) {
        checkFieldNumber(r15);
        x.checkNotNull(r16, "fieldType");
        x.checkNotNull(r17, "oneof");
        x.checkNotNull(r18, "oneofStoredType");
        if (r16.isScalar() == false) goto L7;
        return new s(null, r15, r16, null, null, 0, false, r19, r17, r18, null, r20, null);
    L7:
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + r15 + " is of type " + r16);
    }

    public static s forPackedField(Field r15, int r16, FieldType r17, Field r18) {
        checkFieldNumber(r16);
        x.checkNotNull(r15, "field");
        x.checkNotNull(r17, "fieldType");
        if (r17 == FieldType.MESSAGE_LIST) goto L9;
        if (r17 == FieldType.GROUP_LIST) goto L9;
        return new s(r15, r16, r17, null, null, 0, false, false, null, null, null, null, r18);
    L9:
        throw new IllegalStateException("Shouldn't be called for repeated message fields.");
    }

    public static s forPackedFieldWithEnumVerifier(Field r15, int r16, FieldType r17, x.e r18, Field r19) {
        checkFieldNumber(r16);
        x.checkNotNull(r15, "field");
        return new s(r15, r16, r17, null, null, 0, false, false, null, null, null, r18, r19);
    }

    public static s forProto2OptionalField(Field r15, int r16, FieldType r17, Field r18, int r19, boolean r20, x.e r21) {
        checkFieldNumber(r16);
        x.checkNotNull(r15, "field");
        x.checkNotNull(r17, "fieldType");
        x.checkNotNull(r18, "presenceField");
        if (r18 == null) goto L10;
        if (isExactlyOneBitSet(r19) == true) goto L10;
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + r19);
    L10:
        return new s(r15, r16, r17, null, r18, r19, false, r20, null, null, null, r21, null);
    }

    public static s forProto2RequiredField(Field r15, int r16, FieldType r17, Field r18, int r19, boolean r20, x.e r21) {
        checkFieldNumber(r16);
        x.checkNotNull(r15, "field");
        x.checkNotNull(r17, "fieldType");
        x.checkNotNull(r18, "presenceField");
        if (r18 == null) goto L10;
        if (isExactlyOneBitSet(r19) == true) goto L10;
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + r19);
    L10:
        return new s(r15, r16, r17, null, r18, r19, true, r20, null, null, null, r21, null);
    }

    public static s forRepeatedMessageField(Field r15, int r16, FieldType r17, Class<?> r18) {
        checkFieldNumber(r16);
        x.checkNotNull(r15, "field");
        x.checkNotNull(r17, "fieldType");
        x.checkNotNull(r18, "messageClass");
        return new s(r15, r16, r17, r18, null, 0, false, false, null, null, null, null, null);
    }

    private static boolean isExactlyOneBitSet(int r1) {
        if (r1 != 0) goto L4;
    L6:
        return false;
    L4:
        if ((r1 & (r1 - 1)) != 0) goto L6;
        return true;
    }

    public static b newBuilder() {
        return new b(null);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(s r2) {
        return this.fieldNumber - r2.fieldNumber;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(s r1) {
        return compareTo2(r1);
    }

    public Field getCachedSizeField() {
        return this.cachedSizeField;
    }

    public x.e getEnumVerifier() {
        return this.enumVerifier;
    }

    public Field getField() {
        return this.field;
    }

    public int getFieldNumber() {
        return this.fieldNumber;
    }

    public Class<?> getListElementType() {
        return this.messageClass;
    }

    public Object getMapDefaultEntry() {
        return this.mapDefaultEntry;
    }

    public Class<?> getMessageFieldClass() {
        int r0 = a.$SwitchMap$com$google$protobuf$FieldType[this.type.ordinal()];
        if (r0 != 1) goto L5;
    L14:
        Field r1 = this.field;
        if (r1 == null) goto L18;
        return r1.getType();
    L18:
        return this.oneofStoredType;
    L5:
        if (r0 == 2) goto L14;
        if (r0 == 3) goto L13;
        if (r0 == 4) goto L13;
        return null;
    L13:
        return this.messageClass;
    }

    public u0 getOneof() {
        return this.oneof;
    }

    public Class<?> getOneofStoredType() {
        return this.oneofStoredType;
    }

    public Field getPresenceField() {
        return this.presenceField;
    }

    public int getPresenceMask() {
        return this.presenceMask;
    }

    public FieldType getType() {
        return this.type;
    }

    public boolean isEnforceUtf8() {
        return this.enforceUtf8;
    }

    public boolean isRequired() {
        return this.required;
    }
}
