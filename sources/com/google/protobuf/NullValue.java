package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
public final enum NullValue extends Enum<NullValue> implements x.c {
    private static final /* synthetic */ NullValue[] $VALUES = null;
    public static final NullValue NULL_VALUE = null;
    public static final int NULL_VALUE_VALUE = 0;
    public static final NullValue UNRECOGNIZED = null;
    private static final x.d<NullValue> internalValueMap = null;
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
            if (NullValue.forNumber(r1) == null) goto L5;
            return true;
        L5:
            return false;
        }
    }

    private static /* synthetic */ NullValue[] $values() {
        return new NullValue[]{NULL_VALUE, UNRECOGNIZED};
    }

    static {
        NULL_VALUE = new NullValue("NULL_VALUE", 0, 0);
        UNRECOGNIZED = new NullValue("UNRECOGNIZED", 1, -1);
        $VALUES = $values();
        internalValueMap = new a();
    }

    private NullValue(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NullValue forNumber(int r0) {
        if (r0 == 0) goto L6;
        return null;
    L6:
        return NULL_VALUE;
    }

    public static x.d<NullValue> internalGetValueMap() {
        return internalValueMap;
    }

    public static x.e internalGetVerifier() {
        return b.INSTANCE;
    }

    @Deprecated
    public static NullValue valueOf(int r0) {
        return forNumber(r0);
    }

    public static NullValue valueOf(String r1) {
        return (NullValue) Enum.valueOf(NullValue.class, r1);
    }

    public static NullValue[] values() {
        return (NullValue[]) $VALUES.clone();
    }

    @Override // com.google.protobuf.x.c
    public final int getNumber() {
        if (this == UNRECOGNIZED) goto L7;
        return this.value;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
