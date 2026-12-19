package com.yy.hiyo.share.panel;

/* JADX INFO: loaded from: classes9.dex */
public final enum SharePanelPageId extends Enum<SharePanelPageId> {
    private static final /* synthetic */ SharePanelPageId[] $VALUES = null;
    public static final SharePanelPageId FRIEND = null;
    public static final SharePanelPageId GROUP = null;
    public static final SharePanelPageId NONE = null;
    public static final SharePanelPageId RECENT = null;

    private static final /* synthetic */ SharePanelPageId[] $values() {
        return new SharePanelPageId[]{NONE, RECENT, FRIEND, GROUP};
    }

    static {
        NONE = new SharePanelPageId("NONE", 0);
        RECENT = new SharePanelPageId("RECENT", 1);
        FRIEND = new SharePanelPageId("FRIEND", 2);
        GROUP = new SharePanelPageId("GROUP", 3);
        $VALUES = $values();
    }

    private SharePanelPageId(String r1, int r2) {
        super(r1, r2);
    }

    public static SharePanelPageId valueOf(String r1) {
        return (SharePanelPageId) Enum.valueOf(SharePanelPageId.class, r1);
    }

    public static SharePanelPageId[] values() {
        return (SharePanelPageId[]) $VALUES.clone();
    }
}
