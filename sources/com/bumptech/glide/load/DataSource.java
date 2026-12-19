package com.bumptech.glide.load;

/* JADX INFO: loaded from: classes.dex */
public final enum DataSource extends Enum<DataSource> {
    private static final /* synthetic */ DataSource[] $VALUES = null;
    public static final DataSource DATA_DISK_CACHE = null;
    public static final DataSource LOCAL = null;
    public static final DataSource MEMORY_CACHE = null;
    public static final DataSource REMOTE = null;
    public static final DataSource RESOURCE_DISK_CACHE = null;

    static {
        DataSource r0 = new DataSource("LOCAL", 0);
        LOCAL = r0;
        DataSource r1 = new DataSource("REMOTE", 1);
        REMOTE = r1;
        DataSource r3 = new DataSource("DATA_DISK_CACHE", 2);
        DATA_DISK_CACHE = r3;
        DataSource r5 = new DataSource("RESOURCE_DISK_CACHE", 3);
        RESOURCE_DISK_CACHE = r5;
        DataSource r7 = new DataSource("MEMORY_CACHE", 4);
        MEMORY_CACHE = r7;
        $VALUES = new DataSource[]{r0, r1, r3, r5, r7};
    }

    private DataSource(String r1, int r2) {
        super(r1, r2);
    }

    public static DataSource valueOf(String r1) {
        return (DataSource) Enum.valueOf(DataSource.class, r1);
    }

    public static DataSource[] values() {
        return (DataSource[]) $VALUES.clone();
    }
}
