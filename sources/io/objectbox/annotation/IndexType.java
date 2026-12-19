package io.objectbox.annotation;

/* JADX INFO: loaded from: classes10.dex */
public final enum IndexType extends Enum<IndexType> {
    private static final /* synthetic */ IndexType[] $VALUES = null;
    public static final IndexType DEFAULT = null;
    public static final IndexType HASH = null;
    public static final IndexType HASH64 = null;
    public static final IndexType VALUE = null;

    static {
        IndexType r0 = new IndexType("DEFAULT", 0);
        DEFAULT = r0;
        IndexType r1 = new IndexType("VALUE", 1);
        VALUE = r1;
        IndexType r3 = new IndexType("HASH", 2);
        HASH = r3;
        IndexType r5 = new IndexType("HASH64", 3);
        HASH64 = r5;
        $VALUES = new IndexType[]{r0, r1, r3, r5};
    }

    private IndexType(String r1, int r2) {
        super(r1, r2);
    }

    public static IndexType valueOf(String r1) {
        return (IndexType) Enum.valueOf(IndexType.class, r1);
    }

    public static IndexType[] values() {
        return (IndexType[]) $VALUES.clone();
    }
}
