package io.objectbox.internal;

/* JADX INFO: loaded from: classes10.dex */
public final enum Feature extends Enum<Feature> {
    private static final /* synthetic */ Feature[] $VALUES = null;
    public static final Feature ADMIN = null;
    public static final Feature DEBUG_LOG = null;
    public static final Feature RESULT_ARRAY = null;
    public static final Feature SYNC = null;
    public static final Feature SYNC_SERVER = null;
    public static final Feature TIME_SERIES = null;
    public static final Feature TREES = null;
    public final int id;

    static {
        Feature r0 = new Feature("RESULT_ARRAY", 0, 1);
        RESULT_ARRAY = r0;
        Feature r1 = new Feature("TIME_SERIES", 1, 2);
        TIME_SERIES = r1;
        Feature r4 = new Feature("SYNC", 2, 3);
        SYNC = r4;
        Feature r6 = new Feature("DEBUG_LOG", 3, 4);
        DEBUG_LOG = r6;
        Feature r8 = new Feature("ADMIN", 4, 5);
        ADMIN = r8;
        Feature r10 = new Feature("TREES", 5, 6);
        TREES = r10;
        Feature r12 = new Feature("SYNC_SERVER", 6, 7);
        SYNC_SERVER = r12;
        $VALUES = new Feature[]{r0, r1, r4, r6, r8, r10, r12};
    }

    private Feature(String r1, int r2, int r3) {
        super(r1, r2);
        this.id = r3;
    }

    public static Feature valueOf(String r1) {
        return (Feature) Enum.valueOf(Feature.class, r1);
    }

    public static Feature[] values() {
        return (Feature[]) $VALUES.clone();
    }
}
