package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

/* JADX INFO: loaded from: classes6.dex */
public final enum ShowStyle extends Enum<ShowStyle> {
    private static final /* synthetic */ ShowStyle[] $VALUES = null;
    public static final ShowStyle FOLLOW_TAG = null;
    public static final ShowStyle NORMAL = null;

    private static final /* synthetic */ ShowStyle[] $values() {
        return new ShowStyle[]{NORMAL, FOLLOW_TAG};
    }

    static {
        NORMAL = new ShowStyle("NORMAL", 0);
        FOLLOW_TAG = new ShowStyle("FOLLOW_TAG", 1);
        $VALUES = $values();
    }

    private ShowStyle(String r1, int r2) {
        super(r1, r2);
    }

    public static ShowStyle valueOf(String r1) {
        return (ShowStyle) Enum.valueOf(ShowStyle.class, r1);
    }

    public static ShowStyle[] values() {
        return (ShowStyle[]) $VALUES.clone();
    }
}
