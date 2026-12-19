package com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean;

/* JADX INFO: loaded from: classes6.dex */
public final enum TagDetailTabId extends Enum<TagDetailTabId> {
    private static final /* synthetic */ TagDetailTabId[] $VALUES = null;
    public static final TagDetailTabId ALL = null;
    public static final TagDetailTabId GROUP = null;
    public static final TagDetailTabId NEW = null;
    public static final TagDetailTabId RECOMMEND = null;
    public static final TagDetailTabId VIDEO = null;
    private final int id;

    private static final /* synthetic */ TagDetailTabId[] $values() {
        return new TagDetailTabId[]{RECOMMEND, ALL, VIDEO, GROUP, NEW};
    }

    static {
        RECOMMEND = new TagDetailTabId("RECOMMEND", 0, 0);
        ALL = new TagDetailTabId("ALL", 1, 1);
        VIDEO = new TagDetailTabId("VIDEO", 2, 2);
        GROUP = new TagDetailTabId("GROUP", 3, 3);
        NEW = new TagDetailTabId("NEW", 4, 4);
        $VALUES = $values();
    }

    private TagDetailTabId(String r1, int r2, int r3) {
        super(r1, r2);
        this.id = r3;
    }

    public static TagDetailTabId valueOf(String r1) {
        return (TagDetailTabId) Enum.valueOf(TagDetailTabId.class, r1);
    }

    public static TagDetailTabId[] values() {
        return (TagDetailTabId[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }
}
