package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
public final enum Field$Cardinality extends Enum<Field$Cardinality> implements x.c {
    private static final /* synthetic */ Field$Cardinality[] $VALUES = null;
    public static final Field$Cardinality CARDINALITY_OPTIONAL = null;
    public static final int CARDINALITY_OPTIONAL_VALUE = 1;
    public static final Field$Cardinality CARDINALITY_REPEATED = null;
    public static final int CARDINALITY_REPEATED_VALUE = 3;
    public static final Field$Cardinality CARDINALITY_REQUIRED = null;
    public static final int CARDINALITY_REQUIRED_VALUE = 2;
    public static final Field$Cardinality CARDINALITY_UNKNOWN = null;
    public static final int CARDINALITY_UNKNOWN_VALUE = 0;
    public static final Field$Cardinality UNRECOGNIZED = null;
    private static final x.d<Field$Cardinality> internalValueMap = null;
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
            if (Field$Cardinality.forNumber(r1) == null) goto L5;
            return true;
        L5:
            return false;
        }
    }

    private static /* synthetic */ Field$Cardinality[] $values() {
        return new Field$Cardinality[]{CARDINALITY_UNKNOWN, CARDINALITY_OPTIONAL, CARDINALITY_REQUIRED, CARDINALITY_REPEATED, UNRECOGNIZED};
    }

    static {
        CARDINALITY_UNKNOWN = new Field$Cardinality("CARDINALITY_UNKNOWN", 0, 0);
        CARDINALITY_OPTIONAL = new Field$Cardinality("CARDINALITY_OPTIONAL", 1, 1);
        CARDINALITY_REQUIRED = new Field$Cardinality("CARDINALITY_REQUIRED", 2, 2);
        CARDINALITY_REPEATED = new Field$Cardinality("CARDINALITY_REPEATED", 3, 3);
        UNRECOGNIZED = new Field$Cardinality("UNRECOGNIZED", 4, -1);
        $VALUES = $values();
        internalValueMap = new a();
    }

    private Field$Cardinality(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Field$Cardinality forNumber(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return null;
    L12:
        return CARDINALITY_REPEATED;
    L14:
        return CARDINALITY_REQUIRED;
    L16:
        return CARDINALITY_OPTIONAL;
    L18:
        return CARDINALITY_UNKNOWN;
    }

    public static x.d<Field$Cardinality> internalGetValueMap() {
        return internalValueMap;
    }

    public static x.e internalGetVerifier() {
        return b.INSTANCE;
    }

    @Deprecated
    public static Field$Cardinality valueOf(int r0) {
        return forNumber(r0);
    }

    public static Field$Cardinality valueOf(String r1) {
        return (Field$Cardinality) Enum.valueOf(Field$Cardinality.class, r1);
    }

    public static Field$Cardinality[] values() {
        return (Field$Cardinality[]) $VALUES.clone();
    }

    @Override // com.google.protobuf.x.c
    public final int getNumber() {
        if (this == UNRECOGNIZED) goto L7;
        return this.value;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
