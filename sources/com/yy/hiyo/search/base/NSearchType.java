package com.yy.hiyo.search.base;

/* JADX INFO: loaded from: classes9.dex */
public final enum NSearchType extends Enum<NSearchType> {
    private static final /* synthetic */ NSearchType[] $VALUES = null;
    public static final NSearchType GAME = null;
    public static final NSearchType JIAYUAN = null;
    public static final NSearchType ROOM = null;
    public static final NSearchType TOPIC = null;
    public static final NSearchType USER = null;

    private static final /* synthetic */ NSearchType[] $values() {
        return new NSearchType[]{USER, GAME, JIAYUAN, ROOM, TOPIC};
    }

    static {
        USER = new NSearchType("USER", 0);
        GAME = new NSearchType("GAME", 1);
        JIAYUAN = new NSearchType("JIAYUAN", 2);
        ROOM = new NSearchType("ROOM", 3);
        TOPIC = new NSearchType("TOPIC", 4);
        $VALUES = $values();
    }

    private NSearchType(String r1, int r2) {
        super(r1, r2);
    }

    public static NSearchType valueOf(String r1) {
        return (NSearchType) Enum.valueOf(NSearchType.class, r1);
    }

    public static NSearchType[] values() {
        return (NSearchType[]) $VALUES.clone();
    }
}
