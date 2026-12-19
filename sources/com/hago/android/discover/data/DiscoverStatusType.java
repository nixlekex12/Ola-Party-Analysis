package com.hago.android.discover.data;

/* JADX INFO: loaded from: classes3.dex */
public final enum DiscoverStatusType extends Enum<DiscoverStatusType> {
    private static final /* synthetic */ DiscoverStatusType[] $VALUES = null;
    public static final DiscoverStatusType CHARM = null;
    public static final DiscoverStatusType FAN = null;
    public static final DiscoverStatusType MIC = null;
    public static final DiscoverStatusType NONE = null;
    public static final DiscoverStatusType RANK_LIST = null;
    public static final DiscoverStatusType SING = null;

    private static final /* synthetic */ DiscoverStatusType[] $values() {
        return new DiscoverStatusType[]{NONE, MIC, FAN, CHARM, RANK_LIST, SING};
    }

    static {
        NONE = new DiscoverStatusType("NONE", 0);
        MIC = new DiscoverStatusType("MIC", 1);
        FAN = new DiscoverStatusType("FAN", 2);
        CHARM = new DiscoverStatusType("CHARM", 3);
        RANK_LIST = new DiscoverStatusType("RANK_LIST", 4);
        SING = new DiscoverStatusType("SING", 5);
        $VALUES = $values();
    }

    private DiscoverStatusType(String r1, int r2) {
        super(r1, r2);
    }

    public static DiscoverStatusType valueOf(String r1) {
        return (DiscoverStatusType) Enum.valueOf(DiscoverStatusType.class, r1);
    }

    public static DiscoverStatusType[] values() {
        return (DiscoverStatusType[]) $VALUES.clone();
    }
}
