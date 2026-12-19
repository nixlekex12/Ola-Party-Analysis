package com.google.common.hash;

/* JADX INFO: loaded from: classes2.dex */
abstract enum LittleEndianByteArray$JavaLittleEndianBytes extends Enum<LittleEndianByteArray$JavaLittleEndianBytes> {
    private static final /* synthetic */ LittleEndianByteArray$JavaLittleEndianBytes[] $VALUES = null;
    public static final LittleEndianByteArray$JavaLittleEndianBytes INSTANCE = null;

    private static /* synthetic */ LittleEndianByteArray$JavaLittleEndianBytes[] $values() {
        return new LittleEndianByteArray$JavaLittleEndianBytes[]{INSTANCE};
    }

    static {
        final String r1 = "INSTANCE";
        final int r2 = 0;
        INSTANCE = new AnonymousClass1(r1, r2);
        $VALUES = $values();
    }

    private LittleEndianByteArray$JavaLittleEndianBytes(String r1, int r2) {
        super(r1, r2);
    }

    /* synthetic */ LittleEndianByteArray$JavaLittleEndianBytes(String r1, int r2, i r3) {
        this(r1, r2);
    }

    public static LittleEndianByteArray$JavaLittleEndianBytes valueOf(String r1) {
        return (LittleEndianByteArray$JavaLittleEndianBytes) Enum.valueOf(LittleEndianByteArray$JavaLittleEndianBytes.class, r1);
    }

    public static LittleEndianByteArray$JavaLittleEndianBytes[] values() {
        return (LittleEndianByteArray$JavaLittleEndianBytes[]) $VALUES.clone();
    }

    public abstract /* synthetic */ long getLongLittleEndian(byte[] r1, int r2);

    public abstract /* synthetic */ void putLongLittleEndian(byte[] r1, int r2, long r3);
}
