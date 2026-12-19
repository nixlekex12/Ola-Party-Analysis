package com.yy.hiyo.game.base.bean;

/* JADX INFO: loaded from: classes8.dex */
public final enum GameInfoSource extends Enum<GameInfoSource> {
    private static final /* synthetic */ GameInfoSource[] $VALUES = null;
    public static final GameInfoSource DEBUG = null;
    public static final GameInfoSource FLOAT_PLAY = null;
    public static final GameInfoSource HOME = null;
    public static final GameInfoSource IN_VOICE_ROOM = null;
    public static final GameInfoSource OTHER = null;
    public static final GameInfoSource SAMESCEEN = null;
    public static final GameInfoSource SINGLE = null;
    public static final GameInfoSource THREE_D = null;
    public static final GameInfoSource VOICE_ROOM = null;
    private String source;

    static {
        GameInfoSource r0 = new GameInfoSource("HOME", 0, "home");
        HOME = r0;
        GameInfoSource r1 = new GameInfoSource("SINGLE", 1, "single");
        SINGLE = r1;
        GameInfoSource r3 = new GameInfoSource("SAMESCEEN", 2, "samescreen");
        SAMESCEEN = r3;
        GameInfoSource r5 = new GameInfoSource("VOICE_ROOM", 3, "voiceroom");
        VOICE_ROOM = r5;
        GameInfoSource r7 = new GameInfoSource("IN_VOICE_ROOM", 4, "invoiceroom");
        IN_VOICE_ROOM = r7;
        GameInfoSource r9 = new GameInfoSource("FLOAT_PLAY", 5, "float_play");
        FLOAT_PLAY = r9;
        GameInfoSource r11 = new GameInfoSource("THREE_D", 6, "3d");
        THREE_D = r11;
        GameInfoSource r13 = new GameInfoSource("DEBUG", 7, "debug");
        DEBUG = r13;
        GameInfoSource r12 = new GameInfoSource("OTHER", 8, "other");
        OTHER = r12;
        $VALUES = new GameInfoSource[]{r0, r1, r3, r5, r7, r9, r11, r13, r12};
    }

    private GameInfoSource(String r1, int r2, String r3) {
        super(r1, r2);
        this.source = r3;
    }

    public static GameInfoSource valueOf(String r1) {
        return (GameInfoSource) Enum.valueOf(GameInfoSource.class, r1);
    }

    public static GameInfoSource[] values() {
        return (GameInfoSource[]) $VALUES.clone();
    }

    public String getSource() {
        return this.source;
    }
}
