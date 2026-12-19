package com.hago.android.discover.data;

/* JADX INFO: loaded from: classes3.dex */
public final enum DiscoverPeopleTab extends Enum<DiscoverPeopleTab> {
    private static final /* synthetic */ DiscoverPeopleTab[] $VALUES = null;
    public static final DiscoverPeopleTab NEARBY = null;
    public static final DiscoverPeopleTab NONE = null;
    public static final DiscoverPeopleTab RECOMMEND = null;

    private static final /* synthetic */ DiscoverPeopleTab[] $values() {
        return new DiscoverPeopleTab[]{NONE, RECOMMEND, NEARBY};
    }

    static {
        NONE = new DiscoverPeopleTab("NONE", 0);
        RECOMMEND = new DiscoverPeopleTab("RECOMMEND", 1);
        NEARBY = new DiscoverPeopleTab("NEARBY", 2);
        $VALUES = $values();
    }

    private DiscoverPeopleTab(String r1, int r2) {
        super(r1, r2);
    }

    public static DiscoverPeopleTab valueOf(String r1) {
        return (DiscoverPeopleTab) Enum.valueOf(DiscoverPeopleTab.class, r1);
    }

    public static DiscoverPeopleTab[] values() {
        return (DiscoverPeopleTab[]) $VALUES.clone();
    }
}
