package com.yy.hiyo.cactivity.base.param;

/* JADX INFO: loaded from: classes6.dex */
public final enum ActItemSource extends Enum<ActItemSource> {
    private static final /* synthetic */ ActItemSource[] $VALUES = null;
    public static final ActItemSource Default = null;
    public static final ActItemSource Discover = null;
    public static final ActItemSource Drawer = null;
    public static final ActItemSource Family = null;
    public static final ActItemSource MineAwards = null;
    public static final ActItemSource MineBook = null;
    public static final ActItemSource MineCreate = null;
    public static final ActItemSource PartyEventTabList = null;
    public static final ActItemSource PartyList = null;
    public static final ActItemSource RoomList = null;
    private final int value;

    private static final /* synthetic */ ActItemSource[] $values() {
        return new ActItemSource[]{Default, RoomList, Discover, MineBook, PartyList, Drawer, PartyEventTabList, MineCreate, Family, MineAwards};
    }

    static {
        Default = new ActItemSource("Default", 0, 0);
        RoomList = new ActItemSource("RoomList", 1, 1);
        Discover = new ActItemSource("Discover", 2, 2);
        MineBook = new ActItemSource("MineBook", 3, 3);
        PartyList = new ActItemSource("PartyList", 4, 4);
        Drawer = new ActItemSource("Drawer", 5, 5);
        PartyEventTabList = new ActItemSource("PartyEventTabList", 6, 6);
        MineCreate = new ActItemSource("MineCreate", 7, 7);
        Family = new ActItemSource("Family", 8, 8);
        MineAwards = new ActItemSource("MineAwards", 9, 9);
        $VALUES = $values();
    }

    private ActItemSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ActItemSource valueOf(String r1) {
        return (ActItemSource) Enum.valueOf(ActItemSource.class, r1);
    }

    public static ActItemSource[] values() {
        return (ActItemSource[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
