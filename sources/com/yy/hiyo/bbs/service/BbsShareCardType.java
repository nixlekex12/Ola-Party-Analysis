package com.yy.hiyo.bbs.service;

/* JADX INFO: loaded from: classes6.dex */
public final enum BbsShareCardType extends Enum<BbsShareCardType> {
    private static final /* synthetic */ BbsShareCardType[] $VALUES = null;
    public static final BbsShareCardType POST_IMAGE = null;
    public static final BbsShareCardType POST_MEDIA = null;
    public static final BbsShareCardType POST_TEXT = null;
    public static final BbsShareCardType TAG = null;

    private static final /* synthetic */ BbsShareCardType[] $values() {
        return new BbsShareCardType[]{TAG, POST_TEXT, POST_MEDIA, POST_IMAGE};
    }

    static {
        TAG = new BbsShareCardType("TAG", 0);
        POST_TEXT = new BbsShareCardType("POST_TEXT", 1);
        POST_MEDIA = new BbsShareCardType("POST_MEDIA", 2);
        POST_IMAGE = new BbsShareCardType("POST_IMAGE", 3);
        $VALUES = $values();
    }

    private BbsShareCardType(String r1, int r2) {
        super(r1, r2);
    }

    public static BbsShareCardType valueOf(String r1) {
        return (BbsShareCardType) Enum.valueOf(BbsShareCardType.class, r1);
    }

    public static BbsShareCardType[] values() {
        return (BbsShareCardType[]) $VALUES.clone();
    }
}
