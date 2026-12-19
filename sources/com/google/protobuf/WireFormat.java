package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class WireFormat {
    static final int FIXED32_SIZE = 4;
    static final int FIXED64_SIZE = 8;
    static final int MAX_VARINT32_SIZE = 5;
    static final int MAX_VARINT64_SIZE = 10;
    static final int MAX_VARINT_SIZE = 10;
    static final int MESSAGE_SET_ITEM = 1;
    static final int MESSAGE_SET_ITEM_END_TAG = 0;
    static final int MESSAGE_SET_ITEM_TAG = 0;
    static final int MESSAGE_SET_MESSAGE = 3;
    static final int MESSAGE_SET_MESSAGE_TAG = 0;
    static final int MESSAGE_SET_TYPE_ID = 2;
    static final int MESSAGE_SET_TYPE_ID_TAG = 0;
    static final int TAG_TYPE_BITS = 3;
    static final int TAG_TYPE_MASK = 7;
    public static final int WIRETYPE_END_GROUP = 4;
    public static final int WIRETYPE_FIXED32 = 5;
    public static final int WIRETYPE_FIXED64 = 1;
    public static final int WIRETYPE_LENGTH_DELIMITED = 2;
    public static final int WIRETYPE_START_GROUP = 3;
    public static final int WIRETYPE_VARINT = 0;

    public static enum FieldType extends Enum<FieldType> {
        private static final /* synthetic */ FieldType[] $VALUES = null;
        public static final FieldType BOOL = null;
        public static final FieldType BYTES = null;
        public static final FieldType DOUBLE = null;
        public static final FieldType ENUM = null;
        public static final FieldType FIXED32 = null;
        public static final FieldType FIXED64 = null;
        public static final FieldType FLOAT = null;
        public static final FieldType GROUP = null;
        public static final FieldType INT32 = null;
        public static final FieldType INT64 = null;
        public static final FieldType MESSAGE = null;
        public static final FieldType SFIXED32 = null;
        public static final FieldType SFIXED64 = null;
        public static final FieldType SINT32 = null;
        public static final FieldType SINT64 = null;
        public static final FieldType STRING = null;
        public static final FieldType UINT32 = null;
        public static final FieldType UINT64 = null;
        private final JavaType javaType;
        private final int wireType;

        private static /* synthetic */ FieldType[] $values() {
            return new FieldType[]{DOUBLE, FLOAT, INT64, UINT64, INT32, FIXED64, FIXED32, BOOL, STRING, GROUP, MESSAGE, BYTES, UINT32, ENUM, SFIXED32, SFIXED64, SINT32, SINT64};
        }

        static {
            DOUBLE = new FieldType("DOUBLE", 0, JavaType.DOUBLE, 1);
            FLOAT = new FieldType("FLOAT", 1, JavaType.FLOAT, 5);
            JavaType r1 = JavaType.LONG;
            final int r6 = 2;
            INT64 = new FieldType("INT64", 2, r1, 0);
            final int r7 = 3;
            UINT64 = new FieldType("UINT64", 3, r1, 0);
            JavaType r2 = JavaType.INT;
            INT32 = new FieldType("INT32", 4, r2, 0);
            FIXED64 = new FieldType("FIXED64", 5, r1, 1);
            FIXED32 = new FieldType("FIXED32", 6, r2, 5);
            BOOL = new FieldType("BOOL", 7, JavaType.BOOLEAN, 0);
            final JavaType r8 = JavaType.STRING;
            final String r9 = "STRING";
            final int r10 = 8;
            STRING = new AnonymousClass1(r9, r10, r8, r6);
            final JavaType r11 = JavaType.MESSAGE;
            final String r12 = "GROUP";
            final int r13 = 9;
            GROUP = new AnonymousClass2(r12, r13, r11, r7);
            final String r14 = "MESSAGE";
            final int r15 = 10;
            MESSAGE = new AnonymousClass3(r14, r15, r11, r6);
            final JavaType r16 = JavaType.BYTE_STRING;
            final String r17 = "BYTES";
            final int r18 = 11;
            BYTES = new AnonymousClass4(r17, r18, r16, r6);
            UINT32 = new FieldType("UINT32", 12, r2, 0);
            ENUM = new FieldType("ENUM", 13, JavaType.ENUM, 0);
            SFIXED32 = new FieldType("SFIXED32", 14, r2, 5);
            SFIXED64 = new FieldType("SFIXED64", 15, r1, 1);
            SINT32 = new FieldType("SINT32", 16, r2, 0);
            SINT64 = new FieldType("SINT64", 17, r1, 0);
            $VALUES = $values();
        }

        private FieldType(String r1, int r2, JavaType r3, int r4) {
            super(r1, r2);
            this.javaType = r3;
            this.wireType = r4;
        }

        /* synthetic */ FieldType(String r1, int r2, JavaType r3, int r4, a r5) {
            this(r1, r2, r3, r4);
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

        public int getWireType() {
            return this.wireType;
        }

        public boolean isPackable() {
            return true;
        }
    }

    public static final enum JavaType extends Enum<JavaType> {
        private static final /* synthetic */ JavaType[] $VALUES = null;
        public static final JavaType BOOLEAN = null;
        public static final JavaType BYTE_STRING = null;
        public static final JavaType DOUBLE = null;
        public static final JavaType ENUM = null;
        public static final JavaType FLOAT = null;
        public static final JavaType INT = null;
        public static final JavaType LONG = null;
        public static final JavaType MESSAGE = null;
        public static final JavaType STRING = null;
        private final Object defaultDefault;

        private static /* synthetic */ JavaType[] $values() {
            return new JavaType[]{INT, LONG, FLOAT, DOUBLE, BOOLEAN, STRING, BYTE_STRING, ENUM, MESSAGE};
        }

        static {
            INT = new JavaType("INT", 0, 0);
            LONG = new JavaType("LONG", 1, 0L);
            FLOAT = new JavaType("FLOAT", 2, Float.valueOf(0.0f));
            DOUBLE = new JavaType("DOUBLE", 3, Double.valueOf(0.0d));
            BOOLEAN = new JavaType("BOOLEAN", 4, Boolean.FALSE);
            STRING = new JavaType("STRING", 5, "");
            BYTE_STRING = new JavaType("BYTE_STRING", 6, ByteString.EMPTY);
            ENUM = new JavaType("ENUM", 7, null);
            MESSAGE = new JavaType("MESSAGE", 8, null);
            $VALUES = $values();
        }

        private JavaType(String r1, int r2, Object r3) {
            super(r1, r2);
            this.defaultDefault = r3;
        }

        public static JavaType valueOf(String r1) {
            return (JavaType) Enum.valueOf(JavaType.class, r1);
        }

        public static JavaType[] values() {
            return (JavaType[]) $VALUES.clone();
        }

        Object getDefaultDefault() {
            return this.defaultDefault;
        }
    }

    static abstract enum Utf8Validation extends Enum<Utf8Validation> {
        private static final /* synthetic */ Utf8Validation[] $VALUES = null;
        public static final Utf8Validation LAZY = null;
        public static final Utf8Validation LOOSE = null;
        public static final Utf8Validation STRICT = null;

        private static /* synthetic */ Utf8Validation[] $values() {
            return new Utf8Validation[]{LOOSE, STRICT, LAZY};
        }

        static {
            final String r1 = "LOOSE";
            final int r2 = 0;
            LOOSE = new AnonymousClass1(r1, r2);
            final String r3 = "STRICT";
            final int r4 = 1;
            STRICT = new AnonymousClass2(r3, r4);
            final String r5 = "LAZY";
            final int r6 = 2;
            LAZY = new AnonymousClass3(r5, r6);
            $VALUES = $values();
        }

        private Utf8Validation(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ Utf8Validation(String r1, int r2, a r3) {
            this(r1, r2);
        }

        public static Utf8Validation valueOf(String r1) {
            return (Utf8Validation) Enum.valueOf(Utf8Validation.class, r1);
        }

        public static Utf8Validation[] values() {
            return (Utf8Validation[]) $VALUES.clone();
        }

        abstract Object readString(i r1) throws IOException;
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType = null;

        static {
            int[] r0 = new int[FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = r0;
            r0[FieldType.DOUBLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L22
        L62:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FLOAT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L23
        L46:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.INT64.ordinal()] = 3;     // Catch: NoSuchFieldError -> L24
        L58:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.UINT64.ordinal()] = 4;     // Catch: NoSuchFieldError -> L25
        L64:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.INT32.ordinal()] = 5;     // Catch: NoSuchFieldError -> L26
        L48:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FIXED64.ordinal()] = 6;     // Catch: NoSuchFieldError -> L27
        L52:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FIXED32.ordinal()] = 7;     // Catch: NoSuchFieldError -> L28
        L74:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.BOOL.ordinal()] = 8;     // Catch: NoSuchFieldError -> L29
        L42:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.BYTES.ordinal()] = 9;     // Catch: NoSuchFieldError -> L30
        L68:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.UINT32.ordinal()] = 10;     // Catch: NoSuchFieldError -> L31
        L70:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SFIXED32.ordinal()] = 11;     // Catch: NoSuchFieldError -> L32
        L54:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SFIXED64.ordinal()] = 12;     // Catch: NoSuchFieldError -> L33
        L60:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SINT32.ordinal()] = 13;     // Catch: NoSuchFieldError -> L34
        L44:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SINT64.ordinal()] = 14;     // Catch: NoSuchFieldError -> L35
        L50:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.STRING.ordinal()] = 15;     // Catch: NoSuchFieldError -> L36
        L72:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.GROUP.ordinal()] = 16;     // Catch: NoSuchFieldError -> L37
        L40:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.MESSAGE.ordinal()] = 17;     // Catch: NoSuchFieldError -> L38
        L66:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.ENUM.ordinal()] = 18;     // Catch: NoSuchFieldError -> L39
            return;
        }
    }

    static {
        MESSAGE_SET_ITEM_TAG = makeTag(1, 3);
        MESSAGE_SET_ITEM_END_TAG = makeTag(1, 4);
        MESSAGE_SET_TYPE_ID_TAG = makeTag(2, 0);
        MESSAGE_SET_MESSAGE_TAG = makeTag(3, 2);
    }

    private WireFormat() {
    }

    public static int getTagFieldNumber(int r0) {
        return r0 >>> 3;
    }

    public static int getTagWireType(int r0) {
        return r0 & 7;
    }

    static int makeTag(int r0, int r1) {
        return (r0 << 3) | r1;
    }

    static Object readPrimitiveField(i r1, FieldType r2, Utf8Validation r3) throws IOException {
        switch(a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r2.ordinal()]) {
            case 1: goto L41;
            case 2: goto L39;
            case 3: goto L37;
            case 4: goto L35;
            case 5: goto L33;
            case 6: goto L31;
            case 7: goto L29;
            case 8: goto L27;
            case 9: goto L25;
            case 10: goto L23;
            case 11: goto L21;
            case 12: goto L19;
            case 13: goto L17;
            case 14: goto L15;
            case 15: goto L13;
            case 16: goto L11;
            case 17: goto L9;
            case 18: goto L7;
            default: goto L5;
        };
    L5:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L7:
        throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
    L9:
        throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
    L11:
        throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
    L13:
        return r3.readString(r1);
    L15:
        return Long.valueOf(r1.readSInt64());
    L17:
        return Integer.valueOf(r1.readSInt32());
    L19:
        return Long.valueOf(r1.readSFixed64());
    L21:
        return Integer.valueOf(r1.readSFixed32());
    L23:
        return Integer.valueOf(r1.readUInt32());
    L25:
        return r1.readBytes();
    L27:
        return Boolean.valueOf(r1.readBool());
    L29:
        return Integer.valueOf(r1.readFixed32());
    L31:
        return Long.valueOf(r1.readFixed64());
    L33:
        return Integer.valueOf(r1.readInt32());
    L35:
        return Long.valueOf(r1.readUInt64());
    L37:
        return Long.valueOf(r1.readInt64());
    L39:
        return Float.valueOf(r1.readFloat());
    L41:
        return Double.valueOf(r1.readDouble());
    }
}
