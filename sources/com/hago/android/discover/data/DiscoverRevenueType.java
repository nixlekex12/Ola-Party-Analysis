package com.hago.android.discover.data;

/* JADX INFO: loaded from: classes3.dex */
public final enum DiscoverRevenueType extends Enum<DiscoverRevenueType> {
    private static final /* synthetic */ DiscoverRevenueType[] $VALUES = null;
    public static final DiscoverRevenueType ALL_LIST = null;
    public static final DiscoverRevenueType CHARM_LIST = null;
    public static final DiscoverRevenueType CONTRIBUTION_LIST = null;

    private static final /* synthetic */ DiscoverRevenueType[] $values() {
        return new DiscoverRevenueType[]{CONTRIBUTION_LIST, CHARM_LIST, ALL_LIST};
    }

    static {
        CONTRIBUTION_LIST = new DiscoverRevenueType("CONTRIBUTION_LIST", 0);
        CHARM_LIST = new DiscoverRevenueType("CHARM_LIST", 1);
        ALL_LIST = new DiscoverRevenueType("ALL_LIST", 2);
        $VALUES = $values();
    }

    private DiscoverRevenueType(String r1, int r2) {
        super(r1, r2);
    }

    public static DiscoverRevenueType valueOf(String r1) {
        return (DiscoverRevenueType) Enum.valueOf(DiscoverRevenueType.class, r1);
    }

    public static DiscoverRevenueType[] values() {
        return (DiscoverRevenueType[]) $VALUES.clone();
    }
}
