package com.google.protobuf;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final enum FieldType extends Enum<FieldType> {
    private static final /* synthetic */ FieldType[] $VALUES = null;
    public static final FieldType BOOL = null;
    public static final FieldType BOOL_LIST = null;
    public static final FieldType BOOL_LIST_PACKED = null;
    public static final FieldType BYTES = null;
    public static final FieldType BYTES_LIST = null;
    public static final FieldType DOUBLE = null;
    public static final FieldType DOUBLE_LIST = null;
    public static final FieldType DOUBLE_LIST_PACKED = null;
    private static final Type[] EMPTY_TYPES = null;
    public static final FieldType ENUM = null;
    public static final FieldType ENUM_LIST = null;
    public static final FieldType ENUM_LIST_PACKED = null;
    public static final FieldType FIXED32 = null;
    public static final FieldType FIXED32_LIST = null;
    public static final FieldType FIXED32_LIST_PACKED = null;
    public static final FieldType FIXED64 = null;
    public static final FieldType FIXED64_LIST = null;
    public static final FieldType FIXED64_LIST_PACKED = null;
    public static final FieldType FLOAT = null;
    public static final FieldType FLOAT_LIST = null;
    public static final FieldType FLOAT_LIST_PACKED = null;
    public static final FieldType GROUP = null;
    public static final FieldType GROUP_LIST = null;
    public static final FieldType INT32 = null;
    public static final FieldType INT32_LIST = null;
    public static final FieldType INT32_LIST_PACKED = null;
    public static final FieldType INT64 = null;
    public static final FieldType INT64_LIST = null;
    public static final FieldType INT64_LIST_PACKED = null;
    public static final FieldType MAP = null;
    public static final FieldType MESSAGE = null;
    public static final FieldType MESSAGE_LIST = null;
    public static final FieldType SFIXED32 = null;
    public static final FieldType SFIXED32_LIST = null;
    public static final FieldType SFIXED32_LIST_PACKED = null;
    public static final FieldType SFIXED64 = null;
    public static final FieldType SFIXED64_LIST = null;
    public static final FieldType SFIXED64_LIST_PACKED = null;
    public static final FieldType SINT32 = null;
    public static final FieldType SINT32_LIST = null;
    public static final FieldType SINT32_LIST_PACKED = null;
    public static final FieldType SINT64 = null;
    public static final FieldType SINT64_LIST = null;
    public static final FieldType SINT64_LIST_PACKED = null;
    public static final FieldType STRING = null;
    public static final FieldType STRING_LIST = null;
    public static final FieldType UINT32 = null;
    public static final FieldType UINT32_LIST = null;
    public static final FieldType UINT32_LIST_PACKED = null;
    public static final FieldType UINT64 = null;
    public static final FieldType UINT64_LIST = null;
    public static final FieldType UINT64_LIST_PACKED = null;
    private static final FieldType[] VALUES = null;
    private final Collection collection;
    private final Class<?> elementType;
    private final int id;
    private final JavaType javaType;
    private final boolean primitiveScalar;

    static final enum Collection extends Enum<Collection> {
        private static final /* synthetic */ Collection[] $VALUES = null;
        public static final Collection MAP = null;
        public static final Collection PACKED_VECTOR = null;
        public static final Collection SCALAR = null;
        public static final Collection VECTOR = null;
        private final boolean isList;

        private static /* synthetic */ Collection[] $values() {
            return new Collection[]{SCALAR, VECTOR, PACKED_VECTOR, MAP};
        }

        static {
            SCALAR = new Collection("SCALAR", 0, false);
            VECTOR = new Collection("VECTOR", 1, true);
            PACKED_VECTOR = new Collection("PACKED_VECTOR", 2, true);
            MAP = new Collection("MAP", 3, false);
            $VALUES = $values();
        }

        private Collection(String r1, int r2, boolean r3) {
            super(r1, r2);
            this.isList = r3;
        }

        public static Collection valueOf(String r1) {
            return (Collection) Enum.valueOf(Collection.class, r1);
        }

        public static Collection[] values() {
            return (Collection[]) $VALUES.clone();
        }

        public boolean isList() {
            return this.isList;
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$FieldType$Collection = null;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$JavaType = null;

        static {
            int[] r0 = new int[JavaType.values().length];
            $SwitchMap$com$google$protobuf$JavaType = r0;
            r0[JavaType.BYTE_STRING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L21:
            $SwitchMap$com$google$protobuf$JavaType[JavaType.MESSAGE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L23:
            $SwitchMap$com$google$protobuf$JavaType[JavaType.STRING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L8:
            int[] r3 = new int[Collection.values().length];
            $SwitchMap$com$google$protobuf$FieldType$Collection = r3;
            r3[Collection.MAP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L16
        L29:
            $SwitchMap$com$google$protobuf$FieldType$Collection[Collection.VECTOR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L17
        L19:
            $SwitchMap$com$google$protobuf$FieldType$Collection[Collection.SCALAR.ordinal()] = 3;     // Catch: NoSuchFieldError -> L18
            return;
        }
    }

    private static /* synthetic */ FieldType[] $values() {
        return new FieldType[]{DOUBLE, FLOAT, INT64, UINT64, INT32, FIXED64, FIXED32, BOOL, STRING, MESSAGE, BYTES, UINT32, ENUM, SFIXED32, SFIXED64, SINT32, SINT64, GROUP, DOUBLE_LIST, FLOAT_LIST, INT64_LIST, UINT64_LIST, INT32_LIST, FIXED64_LIST, FIXED32_LIST, BOOL_LIST, STRING_LIST, MESSAGE_LIST, BYTES_LIST, UINT32_LIST, ENUM_LIST, SFIXED32_LIST, SFIXED64_LIST, SINT32_LIST, SINT64_LIST, DOUBLE_LIST_PACKED, FLOAT_LIST_PACKED, INT64_LIST_PACKED, UINT64_LIST_PACKED, INT32_LIST_PACKED, FIXED64_LIST_PACKED, FIXED32_LIST_PACKED, BOOL_LIST_PACKED, UINT32_LIST_PACKED, ENUM_LIST_PACKED, SFIXED32_LIST_PACKED, SFIXED64_LIST_PACKED, SINT32_LIST_PACKED, SINT64_LIST_PACKED, GROUP_LIST, MAP};
    }

    static {
        Collection r7 = Collection.SCALAR;
        JavaType r8 = JavaType.DOUBLE;
        DOUBLE = new FieldType("DOUBLE", 0, 0, r7, r8);
        JavaType r9 = JavaType.FLOAT;
        FLOAT = new FieldType("FLOAT", 1, 1, r7, r9);
        JavaType r10 = JavaType.LONG;
        INT64 = new FieldType("INT64", 2, 2, r7, r10);
        UINT64 = new FieldType("UINT64", 3, 3, r7, r10);
        JavaType r11 = JavaType.INT;
        INT32 = new FieldType("INT32", 4, 4, r7, r11);
        FIXED64 = new FieldType("FIXED64", 5, 5, r7, r10);
        FIXED32 = new FieldType("FIXED32", 6, 6, r7, r11);
        JavaType r12 = JavaType.BOOLEAN;
        BOOL = new FieldType("BOOL", 7, 7, r7, r12);
        JavaType r13 = JavaType.STRING;
        STRING = new FieldType("STRING", 8, 8, r7, r13);
        JavaType r14 = JavaType.MESSAGE;
        MESSAGE = new FieldType("MESSAGE", 9, 9, r7, r14);
        JavaType r15 = JavaType.BYTE_STRING;
        BYTES = new FieldType("BYTES", 10, 10, r7, r15);
        UINT32 = new FieldType("UINT32", 11, 11, r7, r11);
        JavaType r16 = JavaType.ENUM;
        ENUM = new FieldType("ENUM", 12, 12, r7, r16);
        SFIXED32 = new FieldType("SFIXED32", 13, 13, r7, r11);
        SFIXED64 = new FieldType("SFIXED64", 14, 14, r7, r10);
        SINT32 = new FieldType("SINT32", 15, 15, r7, r11);
        SINT64 = new FieldType("SINT64", 16, 16, r7, r10);
        GROUP = new FieldType("GROUP", 17, 17, r7, r14);
        Collection r17 = Collection.VECTOR;
        DOUBLE_LIST = new FieldType("DOUBLE_LIST", 18, 18, r17, r8);
        FLOAT_LIST = new FieldType("FLOAT_LIST", 19, 19, r17, r9);
        INT64_LIST = new FieldType("INT64_LIST", 20, 20, r17, r10);
        UINT64_LIST = new FieldType("UINT64_LIST", 21, 21, r17, r10);
        INT32_LIST = new FieldType("INT32_LIST", 22, 22, r17, r11);
        FIXED64_LIST = new FieldType("FIXED64_LIST", 23, 23, r17, r10);
        FIXED32_LIST = new FieldType("FIXED32_LIST", 24, 24, r17, r11);
        BOOL_LIST = new FieldType("BOOL_LIST", 25, 25, r17, r12);
        STRING_LIST = new FieldType("STRING_LIST", 26, 26, r17, r13);
        MESSAGE_LIST = new FieldType("MESSAGE_LIST", 27, 27, r17, r14);
        BYTES_LIST = new FieldType("BYTES_LIST", 28, 28, r17, r15);
        UINT32_LIST = new FieldType("UINT32_LIST", 29, 29, r17, r11);
        ENUM_LIST = new FieldType("ENUM_LIST", 30, 30, r17, r16);
        SFIXED32_LIST = new FieldType("SFIXED32_LIST", 31, 31, r17, r11);
        SFIXED64_LIST = new FieldType("SFIXED64_LIST", 32, 32, r17, r10);
        SINT32_LIST = new FieldType("SINT32_LIST", 33, 33, r17, r11);
        SINT64_LIST = new FieldType("SINT64_LIST", 34, 34, r17, r10);
        Collection r18 = Collection.PACKED_VECTOR;
        DOUBLE_LIST_PACKED = new FieldType("DOUBLE_LIST_PACKED", 35, 35, r18, r8);
        FLOAT_LIST_PACKED = new FieldType("FLOAT_LIST_PACKED", 36, 36, r18, r9);
        INT64_LIST_PACKED = new FieldType("INT64_LIST_PACKED", 37, 37, r18, r10);
        UINT64_LIST_PACKED = new FieldType("UINT64_LIST_PACKED", 38, 38, r18, r10);
        INT32_LIST_PACKED = new FieldType("INT32_LIST_PACKED", 39, 39, r18, r11);
        FIXED64_LIST_PACKED = new FieldType("FIXED64_LIST_PACKED", 40, 40, r18, r10);
        FIXED32_LIST_PACKED = new FieldType("FIXED32_LIST_PACKED", 41, 41, r18, r11);
        BOOL_LIST_PACKED = new FieldType("BOOL_LIST_PACKED", 42, 42, r18, r12);
        UINT32_LIST_PACKED = new FieldType("UINT32_LIST_PACKED", 43, 43, r18, r11);
        ENUM_LIST_PACKED = new FieldType("ENUM_LIST_PACKED", 44, 44, r18, r16);
        SFIXED32_LIST_PACKED = new FieldType("SFIXED32_LIST_PACKED", 45, 45, r18, r11);
        SFIXED64_LIST_PACKED = new FieldType("SFIXED64_LIST_PACKED", 46, 46, r18, r10);
        SINT32_LIST_PACKED = new FieldType("SINT32_LIST_PACKED", 47, 47, r18, r11);
        SINT64_LIST_PACKED = new FieldType("SINT64_LIST_PACKED", 48, 48, r18, r10);
        GROUP_LIST = new FieldType("GROUP_LIST", 49, 49, r17, r14);
        MAP = new FieldType("MAP", 50, 50, Collection.MAP, JavaType.VOID);
        $VALUES = $values();
        int r0 = 0;
        EMPTY_TYPES = new Type[0];
        FieldType[] r1 = values();
        VALUES = new FieldType[r1.length];
        int r2 = r1.length;
    L3:
        if (r0 >= r2) goto L5;
        FieldType r3 = r1[r0];
        VALUES[r3.id] = r3;
        r0 = r0 + 1;
        goto L3
    }

    private FieldType(String r2, int r3, int r4, Collection r5, JavaType r6) {
        super(r2, r3);
        this.id = r4;
        this.collection = r5;
        this.javaType = r6;
        int r7 = a.$SwitchMap$com$google$protobuf$FieldType$Collection[r5.ordinal()];
        boolean r8 = true;
        if (r7 == 1) goto L6;
        if (r7 == 2) goto L6;
        Class<?> r9 = null;
    L7:
        this.elementType = r9;
        if (r5 != Collection.SCALAR) goto L15;
        int r10 = a.$SwitchMap$com$google$protobuf$JavaType[r6.ordinal()];
        if (r10 == 1) goto L15;
        if (r10 == 2) goto L15;
        if (r10 == 3) goto L15;
    L16:
        this.primitiveScalar = r8;
        return;
    L15:
        r8 = false;
    L6:
        r9 = r6.getBoxedType();
        goto L7
    }

    public static FieldType forId(int r2) {
        if (r2 < 0) goto L8;
        FieldType[] r0 = VALUES;
        if (r2 < r0.length) goto L7;
        return null;
    L7:
        return r0[r2];
    L8:
        return null;
    }

    private static Type getGenericSuperList(Class<?> r6) {
        Type[] r0 = r6.getGenericInterfaces();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L10;
        Type r3 = r0[r2];
        if ((r3 instanceof ParameterizedType) == false) goto L9;
        if (List.class.isAssignableFrom((Class) ((ParameterizedType) r3).getRawType()) == false) goto L9;
        return r3;
    L9:
        r2 = r2 + 1;
        goto L3
    L10:
        Type r7 = r6.getGenericSuperclass();
        if ((r7 instanceof ParameterizedType) == true) goto L13;
        return null;
    L13:
        if (List.class.isAssignableFrom((Class) ((ParameterizedType) r7).getRawType()) == false) goto L21;
        return r7;
    L21:
        return null;
    }

    private static Type getListParameter(Class<?> r9, Type[] r10) {
    L2:
        int r1 = 0;
        if (r9 == List.class) goto L37;
        Type r0 = getGenericSuperList(r9);
        if ((r0 instanceof ParameterizedType) == true) goto L6;
        r10 = EMPTY_TYPES;
        Class<?>[] r2 = r9.getInterfaces();
        int r3 = r2.length;
    L30:
        if (r1 >= r3) goto L35;
        Class<?> r4 = r2[r1];
        if (List.class.isAssignableFrom(r4) == true) goto L33;
        r1 = r1 + 1;
        goto L30
    L33:
        r9 = r4;
        goto L2
    L35:
        r9 = r9.getSuperclass();
        goto L2
    L6:
        ParameterizedType r5 = (ParameterizedType) r0;
        Type[] r6 = r5.getActualTypeArguments();
        int r7 = 0;
    L8:
        if (r7 >= r6.length) goto L28;
        Type r8 = r6[r7];
        if ((r8 instanceof TypeVariable) == false) goto L27;
        TypeVariable<Class<?>>[] r11 = r9.getTypeParameters();
        if (r10.length != r11.length) goto L26;
        int r12 = 0;
    L15:
        if (r12 >= r11.length) goto L20;
        if (r8 == r11[r12]) goto L18;
        r12 = r12 + 1;
        goto L15
    L18:
        r6[r7] = r10[r12];
        boolean r13 = true;
    L21:
        if (r13 == true) goto L27;
        throw new RuntimeException("Unable to find replacement for " + r8);
    L20:
        r13 = false;
        goto L21
    L26:
        throw new RuntimeException("Type array mismatch");
    L27:
        r7 = r7 + 1;
        goto L8
    L28:
        r9 = (Class) r5.getRawType();
        r10 = r6;
        goto L2
    L37:
        if (r10.length != 1) goto L41;
        return r10[0];
    L41:
        throw new RuntimeException("Unable to identify parameter type for List<T>");
    }

    private boolean isValidForList(Field r4) {
        Class<?> r0 = r4.getType();
        if (this.javaType.getType().isAssignableFrom(r0) == true) goto L6;
        return false;
    L6:
        Type[] r1 = EMPTY_TYPES;
        if ((r4.getGenericType() instanceof ParameterizedType) == false) goto L9;
        r1 = ((ParameterizedType) r4.getGenericType()).getActualTypeArguments();
    L9:
        Type r5 = getListParameter(r0, r1);
        if ((r5 instanceof Class) == true) goto L14;
        return true;
    L14:
        return this.elementType.isAssignableFrom((Class) r5);
    }

    public static FieldType valueOf(String r1) {
        return (FieldType) Enum.valueOf(FieldType.class, r1);
    }

    public static FieldType[] values() {
        return (FieldType[]) $VALUES.clone();
    }

    public JavaType getJavaType() {
        return this.javaType;
    }

    public int id() {
        return this.id;
    }

    public boolean isList() {
        return this.collection.isList();
    }

    public boolean isMap() {
        if (this.collection != Collection.MAP) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isPacked() {
        return Collection.PACKED_VECTOR.equals(this.collection);
    }

    public boolean isPrimitiveScalar() {
        return this.primitiveScalar;
    }

    public boolean isScalar() {
        if (this.collection != Collection.SCALAR) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isValidForField(Field r3) {
        if (Collection.VECTOR.equals(this.collection) == false) goto L7;
        return isValidForList(r3);
    L7:
        return this.javaType.getType().isAssignableFrom(r3.getType());
    }
}
