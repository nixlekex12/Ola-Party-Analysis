package com.yy.hiyo.im.session.friend.bean;

/* JADX INFO: loaded from: classes8.dex */
public final enum TabId extends Enum<TabId> {
    private static final /* synthetic */ TabId[] $VALUES = null;
    public static final TabId CHANNEL = null;
    public static final TabId CP = null;
    public static final TabId FANS = null;
    public static final TabId FOLLOW = null;
    public static final TabId FRIEND = null;
    private final int id;

    private static final /* synthetic */ TabId[] $values() {
        return new TabId[]{FRIEND, FOLLOW, FANS, CHANNEL, CP};
    }

    static {
        FRIEND = new TabId("FRIEND", 0, 0);
        FOLLOW = new TabId("FOLLOW", 1, 1);
        FANS = new TabId("FANS", 2, 2);
        CHANNEL = new TabId("CHANNEL", 3, 3);
        CP = new TabId("CP", 4, 4);
        $VALUES = $values();
    }

    private TabId(String r1, int r2, int r3) {
        super(r1, r2);
        this.id = r3;
    }

    public static TabId valueOf(String r1) {
        return (TabId) Enum.valueOf(TabId.class, r1);
    }

    public static TabId[] values() {
        return (TabId[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }
}
