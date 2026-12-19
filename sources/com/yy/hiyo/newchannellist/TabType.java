package com.yy.hiyo.newchannellist;

/* JADX INFO: loaded from: classes8.dex */
public final enum TabType extends Enum<TabType> {
    private static final /* synthetic */ TabType[] $VALUES = null;
    public static final TabType GANG_UP = null;
    public static final TabType GCC = null;
    public static final TabType GLOBAL = null;
    public static final TabType HOT = null;
    public static final TabType LIVE = null;

    private static final /* synthetic */ TabType[] $values() {
        return new TabType[]{HOT, LIVE, GLOBAL, GANG_UP, GCC};
    }

    static {
        HOT = new TabType("HOT", 0);
        LIVE = new TabType("LIVE", 1);
        GLOBAL = new TabType("GLOBAL", 2);
        GANG_UP = new TabType("GANG_UP", 3);
        GCC = new TabType("GCC", 4);
        $VALUES = $values();
    }

    private TabType(String r1, int r2) {
        super(r1, r2);
    }

    public static TabType valueOf(String r1) {
        return (TabType) Enum.valueOf(TabType.class, r1);
    }

    public static TabType[] values() {
        return (TabType[]) $VALUES.clone();
    }
}
