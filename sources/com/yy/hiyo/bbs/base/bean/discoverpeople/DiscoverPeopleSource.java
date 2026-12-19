package com.yy.hiyo.bbs.base.bean.discoverpeople;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final enum DiscoverPeopleSource extends Enum<DiscoverPeopleSource> {
    private static final /* synthetic */ DiscoverPeopleSource[] $VALUES = null;
    public static final DiscoverPeopleSource DISCOVER_TAB = null;
    public static final DiscoverPeopleSource HOME_DISCOVER = null;
    public static final DiscoverPeopleSource HOME_RECOMMEND = null;
    public static final DiscoverPeopleSource NEARBY_TAB = null;

    @NotNull
    private final String desc;
    private final int value;

    private static final /* synthetic */ DiscoverPeopleSource[] $values() {
        return new DiscoverPeopleSource[]{HOME_DISCOVER, HOME_RECOMMEND, DISCOVER_TAB, NEARBY_TAB};
    }

    static {
        HOME_DISCOVER = new DiscoverPeopleSource("HOME_DISCOVER", 0, 0, "home_discover_people");
        HOME_RECOMMEND = new DiscoverPeopleSource("HOME_RECOMMEND", 1, 1, "home_recommend");
        DISCOVER_TAB = new DiscoverPeopleSource("DISCOVER_TAB", 2, 1, "discover_tab");
        NEARBY_TAB = new DiscoverPeopleSource("NEARBY_TAB", 3, 2, "nearby_tab");
        $VALUES = $values();
    }

    private DiscoverPeopleSource(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.value = r3;
        this.desc = r4;
    }

    public static DiscoverPeopleSource valueOf(String r1) {
        return (DiscoverPeopleSource) Enum.valueOf(DiscoverPeopleSource.class, r1);
    }

    public static DiscoverPeopleSource[] values() {
        return (DiscoverPeopleSource[]) $VALUES.clone();
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    public final int getValue() {
        return this.value;
    }
}
