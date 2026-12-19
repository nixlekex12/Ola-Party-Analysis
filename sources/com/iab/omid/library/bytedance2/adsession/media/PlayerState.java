package com.iab.omid.library.bytedance2.adsession.media;

/* JADX INFO: loaded from: classes4.dex */
public final enum PlayerState extends Enum<PlayerState> {
    private static final /* synthetic */ PlayerState[] $VALUES = null;
    public static final PlayerState COLLAPSED = null;
    public static final PlayerState EXPANDED = null;
    public static final PlayerState FULLSCREEN = null;
    public static final PlayerState MINIMIZED = null;
    public static final PlayerState NORMAL = null;
    private final String playerState;

    static {
        PlayerState r0 = new PlayerState("MINIMIZED", 0, "minimized");
        MINIMIZED = r0;
        PlayerState r1 = new PlayerState("COLLAPSED", 1, "collapsed");
        COLLAPSED = r1;
        PlayerState r3 = new PlayerState("NORMAL", 2, "normal");
        NORMAL = r3;
        PlayerState r5 = new PlayerState("EXPANDED", 3, "expanded");
        EXPANDED = r5;
        PlayerState r7 = new PlayerState("FULLSCREEN", 4, "fullscreen");
        FULLSCREEN = r7;
        $VALUES = new PlayerState[]{r0, r1, r3, r5, r7};
    }

    private PlayerState(String r1, int r2, String r3) {
        super(r1, r2);
        this.playerState = r3;
    }

    public static PlayerState valueOf(String r1) {
        return (PlayerState) Enum.valueOf(PlayerState.class, r1);
    }

    public static PlayerState[] values() {
        return (PlayerState[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.playerState;
    }
}
