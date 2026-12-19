package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
public final enum Field$Kind extends Enum<Field$Kind> implements x.c {
    private static final /* synthetic */ Field$Kind[] $VALUES = null;
    public static final Field$Kind TYPE_BOOL = null;
    public static final int TYPE_BOOL_VALUE = 8;
    public static final Field$Kind TYPE_BYTES = null;
    public static final int TYPE_BYTES_VALUE = 12;
    public static final Field$Kind TYPE_DOUBLE = null;
    public static final int TYPE_DOUBLE_VALUE = 1;
    public static final Field$Kind TYPE_ENUM = null;
    public static final int TYPE_ENUM_VALUE = 14;
    public static final Field$Kind TYPE_FIXED32 = null;
    public static final int TYPE_FIXED32_VALUE = 7;
    public static final Field$Kind TYPE_FIXED64 = null;
    public static final int TYPE_FIXED64_VALUE = 6;
    public static final Field$Kind TYPE_FLOAT = null;
    public static final int TYPE_FLOAT_VALUE = 2;
    public static final Field$Kind TYPE_GROUP = null;
    public static final int TYPE_GROUP_VALUE = 10;
    public static final Field$Kind TYPE_INT32 = null;
    public static final int TYPE_INT32_VALUE = 5;
    public static final Field$Kind TYPE_INT64 = null;
    public static final int TYPE_INT64_VALUE = 3;
    public static final Field$Kind TYPE_MESSAGE = null;
    public static final int TYPE_MESSAGE_VALUE = 11;
    public static final Field$Kind TYPE_SFIXED32 = null;
    public static final int TYPE_SFIXED32_VALUE = 15;
    public static final Field$Kind TYPE_SFIXED64 = null;
    public static final int TYPE_SFIXED64_VALUE = 16;
    public static final Field$Kind TYPE_SINT32 = null;
    public static final int TYPE_SINT32_VALUE = 17;
    public static final Field$Kind TYPE_SINT64 = null;
    public static final int TYPE_SINT64_VALUE = 18;
    public static final Field$Kind TYPE_STRING = null;
    public static final int TYPE_STRING_VALUE = 9;
    public static final Field$Kind TYPE_UINT32 = null;
    public static final int TYPE_UINT32_VALUE = 13;
    public static final Field$Kind TYPE_UINT64 = null;
    public static final int TYPE_UINT64_VALUE = 4;
    public static final Field$Kind TYPE_UNKNOWN = null;
    public static final int TYPE_UNKNOWN_VALUE = 0;
    public static final Field$Kind UNRECOGNIZED = null;
    private static final x.d<Field$Kind> internalValueMap = null;
    private final int value;

    private static final class b implements x.e {
        static final x.e INSTANCE = null;

        static {
            INSTANCE = new b();
        }

        private b() {
        }

        @Override // com.google.protobuf.x.e
        public boolean isInRange(int r1) {
            if (Field$Kind.forNumber(r1) == null) goto L5;
            return true;
        L5:
            return false;
        }
    }

    private static /* synthetic */ Field$Kind[] $values() {
        return new Field$Kind[]{TYPE_UNKNOWN, TYPE_DOUBLE, TYPE_FLOAT, TYPE_INT64, TYPE_UINT64, TYPE_INT32, TYPE_FIXED64, TYPE_FIXED32, TYPE_BOOL, TYPE_STRING, TYPE_GROUP, TYPE_MESSAGE, TYPE_BYTES, TYPE_UINT32, TYPE_ENUM, TYPE_SFIXED32, TYPE_SFIXED64, TYPE_SINT32, TYPE_SINT64, UNRECOGNIZED};
    }

    static {
        TYPE_UNKNOWN = new Field$Kind("TYPE_UNKNOWN", 0, 0);
        TYPE_DOUBLE = new Field$Kind("TYPE_DOUBLE", 1, 1);
        TYPE_FLOAT = new Field$Kind("TYPE_FLOAT", 2, 2);
        TYPE_INT64 = new Field$Kind("TYPE_INT64", 3, 3);
        TYPE_UINT64 = new Field$Kind("TYPE_UINT64", 4, 4);
        TYPE_INT32 = new Field$Kind("TYPE_INT32", 5, 5);
        TYPE_FIXED64 = new Field$Kind("TYPE_FIXED64", 6, 6);
        TYPE_FIXED32 = new Field$Kind("TYPE_FIXED32", 7, 7);
        TYPE_BOOL = new Field$Kind("TYPE_BOOL", 8, 8);
        TYPE_STRING = new Field$Kind("TYPE_STRING", 9, 9);
        TYPE_GROUP = new Field$Kind("TYPE_GROUP", 10, 10);
        TYPE_MESSAGE = new Field$Kind("TYPE_MESSAGE", 11, 11);
        TYPE_BYTES = new Field$Kind("TYPE_BYTES", 12, 12);
        TYPE_UINT32 = new Field$Kind("TYPE_UINT32", 13, 13);
        TYPE_ENUM = new Field$Kind("TYPE_ENUM", 14, 14);
        TYPE_SFIXED32 = new Field$Kind("TYPE_SFIXED32", 15, 15);
        TYPE_SFIXED64 = new Field$Kind("TYPE_SFIXED64", 16, 16);
        TYPE_SINT32 = new Field$Kind("TYPE_SINT32", 17, 17);
        TYPE_SINT64 = new Field$Kind("TYPE_SINT64", 18, 18);
        UNRECOGNIZED = new Field$Kind("UNRECOGNIZED", 19, -1);
        $VALUES = $values();
        internalValueMap = new a();
    }

    private Field$Kind(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Field$Kind forNumber(int r0) {
        switch(r0) {
            case 0: goto L42;
            case 1: goto L40;
            case 2: goto L38;
            case 3: goto L36;
            case 4: goto L34;
            case 5: goto L32;
            case 6: goto L30;
            case 7: goto L28;
            case 8: goto L26;
            case 9: goto L24;
            case 10: goto L22;
            case 11: goto L20;
            case 12: goto L18;
            case 13: goto L16;
            case 14: goto L14;
            case 15: goto L12;
            case 16: goto L10;
            case 17: goto L8;
            case 18: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return TYPE_SINT64;
    L8:
        return TYPE_SINT32;
    L10:
        return TYPE_SFIXED64;
    L12:
        return TYPE_SFIXED32;
    L14:
        return TYPE_ENUM;
    L16:
        return TYPE_UINT32;
    L18:
        return TYPE_BYTES;
    L20:
        return TYPE_MESSAGE;
    L22:
        return TYPE_GROUP;
    L24:
        return TYPE_STRING;
    L26:
        return TYPE_BOOL;
    L28:
        return TYPE_FIXED32;
    L30:
        return TYPE_FIXED64;
    L32:
        return TYPE_INT32;
    L34:
        return TYPE_UINT64;
    L36:
        return TYPE_INT64;
    L38:
        return TYPE_FLOAT;
    L40:
        return TYPE_DOUBLE;
    L42:
        return TYPE_UNKNOWN;
    }

    public static x.d<Field$Kind> internalGetValueMap() {
        return internalValueMap;
    }

    public static x.e internalGetVerifier() {
        return b.INSTANCE;
    }

    @Deprecated
    public static Field$Kind valueOf(int r0) {
        return forNumber(r0);
    }

    public static Field$Kind valueOf(String r1) {
        return (Field$Kind) Enum.valueOf(Field$Kind.class, r1);
    }

    public static Field$Kind[] values() {
        return (Field$Kind[]) $VALUES.clone();
    }

    @Override // com.google.protobuf.x.c
    public final int getNumber() {
        if (this == UNRECOGNIZED) goto L7;
        return this.value;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
