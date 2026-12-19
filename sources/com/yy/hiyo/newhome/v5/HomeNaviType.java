package com.yy.hiyo.newhome.v5;

/* JADX INFO: loaded from: classes8.dex */
public final enum HomeNaviType extends Enum<HomeNaviType> {
    private static final /* synthetic */ HomeNaviType[] $VALUES = null;
    public static final HomeNaviType CHANNEL = null;
    public static final HomeNaviType CHAT = null;
    public static final HomeNaviType DISCOVER = null;
    public static final HomeNaviType GAME = null;
    public static final HomeNaviType ME = null;

    private static final /* synthetic */ HomeNaviType[] $values() {
        return new HomeNaviType[]{CHANNEL, GAME, DISCOVER, CHAT, ME};
    }

    static {
        CHANNEL = new HomeNaviType("CHANNEL", 0);
        GAME = new HomeNaviType("GAME", 1);
        DISCOVER = new HomeNaviType("DISCOVER", 2);
        CHAT = new HomeNaviType("CHAT", 3);
        ME = new HomeNaviType("ME", 4);
        $VALUES = $values();
    }

    private HomeNaviType(String r1, int r2) {
        super(r1, r2);
    }

    public static HomeNaviType valueOf(String r1) {
        return (HomeNaviType) Enum.valueOf(HomeNaviType.class, r1);
    }

    public static HomeNaviType[] values() {
        return (HomeNaviType[]) $VALUES.clone();
    }
}
