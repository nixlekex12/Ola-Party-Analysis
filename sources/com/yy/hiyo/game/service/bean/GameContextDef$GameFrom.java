package com.yy.hiyo.game.service.bean;

/* JADX INFO: loaded from: classes8.dex */
public final enum GameContextDef$GameFrom extends Enum<GameContextDef$GameFrom> {
    private static final /* synthetic */ GameContextDef$GameFrom[] $VALUES = null;
    public static final GameContextDef$GameFrom ACTIVITY_PAGE_GAME = null;
    public static final GameContextDef$GameFrom FAST_START_GAME = null;
    public static final GameContextDef$GameFrom GAME_ACCEPT_GAME = null;
    public static final GameContextDef$GameFrom GAME_BE_INVITE_JOIN = null;
    public static final GameContextDef$GameFrom GAME_INNER_INVITE = null;
    public static final GameContextDef$GameFrom GAME_INNER_JONI = null;
    public static final GameContextDef$GameFrom GAME_INVITE_JOIN = null;
    public static final GameContextDef$GameFrom GAME_TIPIC_JOIN = null;
    public static final GameContextDef$GameFrom GAME_VOICE_JOIN = null;
    public static final GameContextDef$GameFrom HOME_PAGE_GAME = null;
    public static final GameContextDef$GameFrom HOME_PAGE_POPUP = null;
    public static final GameContextDef$GameFrom IM_RANDOM_MATCH = null;
    public static final GameContextDef$GameFrom NEW_USER_PATH = null;
    public static final GameContextDef$GameFrom OFFICIAL_NO_Game = null;
    public static final GameContextDef$GameFrom PUSH_START_GAME = null;
    public static final GameContextDef$GameFrom RETURN_HAGO_GAME = null;
    public static final GameContextDef$GameFrom START_IMAGE_GAME = null;
    private String id;

    static {
        GameContextDef$GameFrom r0 = new GameContextDef$GameFrom("HOME_PAGE_GAME", 0, "1");
        HOME_PAGE_GAME = r0;
        GameContextDef$GameFrom r1 = new GameContextDef$GameFrom("OFFICIAL_NO_Game", 1, "2");
        OFFICIAL_NO_Game = r1;
        GameContextDef$GameFrom r3 = new GameContextDef$GameFrom("HOME_PAGE_POPUP", 2, "3");
        HOME_PAGE_POPUP = r3;
        GameContextDef$GameFrom r5 = new GameContextDef$GameFrom("START_IMAGE_GAME", 3, "4");
        START_IMAGE_GAME = r5;
        GameContextDef$GameFrom r7 = new GameContextDef$GameFrom("FAST_START_GAME", 4, "5");
        FAST_START_GAME = r7;
        GameContextDef$GameFrom r9 = new GameContextDef$GameFrom("PUSH_START_GAME", 5, "6");
        PUSH_START_GAME = r9;
        GameContextDef$GameFrom r11 = new GameContextDef$GameFrom("ACTIVITY_PAGE_GAME", 6, "7");
        ACTIVITY_PAGE_GAME = r11;
        GameContextDef$GameFrom r13 = new GameContextDef$GameFrom("GAME_INVITE_JOIN", 7, "8");
        GAME_INVITE_JOIN = r13;
        GameContextDef$GameFrom r12 = new GameContextDef$GameFrom("GAME_BE_INVITE_JOIN", 8, "9");
        GAME_BE_INVITE_JOIN = r12;
        GameContextDef$GameFrom r10 = new GameContextDef$GameFrom("GAME_INNER_INVITE", 9, "10");
        GAME_INNER_INVITE = r10;
        GameContextDef$GameFrom r8 = new GameContextDef$GameFrom("GAME_VOICE_JOIN", 10, "11");
        GAME_VOICE_JOIN = r8;
        GameContextDef$GameFrom r6 = new GameContextDef$GameFrom("GAME_INNER_JONI", 11, "14");
        GAME_INNER_JONI = r6;
        GameContextDef$GameFrom r4 = new GameContextDef$GameFrom("GAME_TIPIC_JOIN", 12, "15");
        GAME_TIPIC_JOIN = r4;
        GameContextDef$GameFrom r2 = new GameContextDef$GameFrom("GAME_ACCEPT_GAME", 13, "16");
        GAME_ACCEPT_GAME = r2;
        GameContextDef$GameFrom r14 = new GameContextDef$GameFrom("RETURN_HAGO_GAME", 14, "17");
        RETURN_HAGO_GAME = r14;
        GameContextDef$GameFrom r15 = new GameContextDef$GameFrom("NEW_USER_PATH", 15, "18");
        NEW_USER_PATH = r15;
        GameContextDef$GameFrom r16 = new GameContextDef$GameFrom("IM_RANDOM_MATCH", 16, "19");
        IM_RANDOM_MATCH = r16;
        $VALUES = new GameContextDef$GameFrom[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16};
    }

    private GameContextDef$GameFrom(String r1, int r2, String r3) {
        super(r1, r2);
        this.id = r3;
    }

    public static GameContextDef$GameFrom valueOf(String r1) {
        return (GameContextDef$GameFrom) Enum.valueOf(GameContextDef$GameFrom.class, r1);
    }

    public static GameContextDef$GameFrom[] values() {
        return (GameContextDef$GameFrom[]) $VALUES.clone();
    }

    public String getId() {
        return this.id;
    }
}
