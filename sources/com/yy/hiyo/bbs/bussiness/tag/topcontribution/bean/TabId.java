package com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean;

/* JADX INFO: loaded from: classes6.dex */
public final enum TabId extends Enum<TabId> {
    private static final /* synthetic */ TabId[] $VALUES = null;
    public static final TabId ACTIVE = null;
    public static final TabId INFLUENCE = null;
    public static final TabId NEW = null;
    private final int id;

    private static final /* synthetic */ TabId[] $values() {
        return new TabId[]{INFLUENCE, ACTIVE, NEW};
    }

    static {
        INFLUENCE = new TabId("INFLUENCE", 0, 0);
        ACTIVE = new TabId("ACTIVE", 1, 1);
        NEW = new TabId("NEW", 2, 2);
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
