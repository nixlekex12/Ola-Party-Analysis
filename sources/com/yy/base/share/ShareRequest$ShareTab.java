package com.yy.base.share;

/* JADX INFO: loaded from: classes5.dex */
public final enum ShareRequest$ShareTab extends Enum<ShareRequest$ShareTab> {
    private static final /* synthetic */ ShareRequest$ShareTab[] $VALUES = null;
    public static final ShareRequest$ShareTab LIVE = null;
    public static final ShareRequest$ShareTab NORMAL = null;
    public static final ShareRequest$ShareTab REPLAY = null;
    public static final ShareRequest$ShareTab SHORTVIDEO = null;

    static {
        ShareRequest$ShareTab r0 = new ShareRequest$ShareTab("NORMAL", 0);
        NORMAL = r0;
        ShareRequest$ShareTab r1 = new ShareRequest$ShareTab("REPLAY", 1);
        REPLAY = r1;
        ShareRequest$ShareTab r3 = new ShareRequest$ShareTab("SHORTVIDEO", 2);
        SHORTVIDEO = r3;
        ShareRequest$ShareTab r5 = new ShareRequest$ShareTab("LIVE", 3);
        LIVE = r5;
        $VALUES = new ShareRequest$ShareTab[]{r0, r1, r3, r5};
    }

    private ShareRequest$ShareTab(String r1, int r2) {
        super(r1, r2);
    }

    public static ShareRequest$ShareTab valueOf(String r1) {
        return (ShareRequest$ShareTab) Enum.valueOf(ShareRequest$ShareTab.class, r1);
    }

    public static ShareRequest$ShareTab[] values() {
        return (ShareRequest$ShareTab[]) $VALUES.clone();
    }
}
