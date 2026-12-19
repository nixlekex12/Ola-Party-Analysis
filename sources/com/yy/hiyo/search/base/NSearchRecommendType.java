package com.yy.hiyo.search.base;

/* JADX INFO: loaded from: classes9.dex */
public final enum NSearchRecommendType extends Enum<NSearchRecommendType> {
    private static final /* synthetic */ NSearchRecommendType[] $VALUES = null;
    public static final NSearchRecommendType GAME_FIRST = null;
    public static final NSearchRecommendType JIAYUAN = null;
    public static final NSearchRecommendType JIAYUAN_FIRST = null;
    public static final NSearchRecommendType ROOM = null;
    public static final NSearchRecommendType ROOM_FIRST = null;
    public static final NSearchRecommendType USER = null;

    private static final /* synthetic */ NSearchRecommendType[] $values() {
        return new NSearchRecommendType[]{USER, JIAYUAN, ROOM, ROOM_FIRST, JIAYUAN_FIRST, GAME_FIRST};
    }

    static {
        USER = new NSearchRecommendType("USER", 0);
        JIAYUAN = new NSearchRecommendType("JIAYUAN", 1);
        ROOM = new NSearchRecommendType("ROOM", 2);
        ROOM_FIRST = new NSearchRecommendType("ROOM_FIRST", 3);
        JIAYUAN_FIRST = new NSearchRecommendType("JIAYUAN_FIRST", 4);
        GAME_FIRST = new NSearchRecommendType("GAME_FIRST", 5);
        $VALUES = $values();
    }

    private NSearchRecommendType(String r1, int r2) {
        super(r1, r2);
    }

    public static NSearchRecommendType valueOf(String r1) {
        return (NSearchRecommendType) Enum.valueOf(NSearchRecommendType.class, r1);
    }

    public static NSearchRecommendType[] values() {
        return (NSearchRecommendType[]) $VALUES.clone();
    }
}
