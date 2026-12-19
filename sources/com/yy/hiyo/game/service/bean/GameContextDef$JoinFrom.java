package com.yy.hiyo.game.service.bean;

/* JADX INFO: loaded from: classes8.dex */
public final enum GameContextDef$JoinFrom extends Enum<GameContextDef$JoinFrom> {
    private static final /* synthetic */ GameContextDef$JoinFrom[] $VALUES = null;
    public static final GameContextDef$JoinFrom FROM_DEEP_LINK = null;
    public static final GameContextDef$JoinFrom FROM_DEFAULT = null;
    public static final GameContextDef$JoinFrom FROM_GAME = null;
    public static final GameContextDef$JoinFrom FROM_GAME_GROUP = null;
    public static final GameContextDef$JoinFrom FROM_GAME_INNER_MSG = null;
    public static final GameContextDef$JoinFrom FROM_H5 = null;
    public static final GameContextDef$JoinFrom FROM_HAGO_GROUP = null;
    public static final GameContextDef$JoinFrom FROM_HOME = null;
    public static final GameContextDef$JoinFrom FROM_HOME_GAME_H5_TAB_EVENT_RESULT = null;
    public static final GameContextDef$JoinFrom FROM_IM = null;
    public static final GameContextDef$JoinFrom FROM_IM_LOCAL_GAME_SESSION = null;
    public static final GameContextDef$JoinFrom FROM_INDIE_GAME_INVITE = null;
    public static final GameContextDef$JoinFrom FROM_LUDO_GROUP = null;
    public static final GameContextDef$JoinFrom FROM_MATCH = null;
    public static final GameContextDef$JoinFrom FROM_NEW_USER_PATH = null;
    public static final GameContextDef$JoinFrom FROM_NOTIFY = null;
    public static final GameContextDef$JoinFrom FROM_PK_GAME_RESULT_PAGE = null;
    public static final GameContextDef$JoinFrom FROM_PLAY_AGAIN = null;
    public static final GameContextDef$JoinFrom FROM_PUSH = null;
    public static final GameContextDef$JoinFrom FROM_SINGLE_GAME_LIST = null;
    public static final GameContextDef$JoinFrom FROM_SOURCE_MANAGE = null;
    public static final GameContextDef$JoinFrom FROM_URI = null;
    public static final GameContextDef$JoinFrom FROM_VIDEO_GAME_DOWNLOAD_PAGE = null;
    public static final GameContextDef$JoinFrom FROM_VOICE_ROOM = null;
    private int id;
    private GameContextDef$GameFrom mGameFrom;
    private String type;

    static {
        GameContextDef$JoinFrom r0 = new GameContextDef$JoinFrom("FROM_DEFAULT", 0, "default", 0);
        FROM_DEFAULT = r0;
        GameContextDef$JoinFrom r1 = new GameContextDef$JoinFrom("FROM_IM", 1, "from_im", 1);
        FROM_IM = r1;
        GameContextDef$JoinFrom r3 = new GameContextDef$JoinFrom("FROM_NOTIFY", 2, "from_notify", 2);
        FROM_NOTIFY = r3;
        GameContextDef$JoinFrom r5 = new GameContextDef$JoinFrom("FROM_MATCH", 3, "from_match", 3);
        FROM_MATCH = r5;
        GameContextDef$JoinFrom r7 = new GameContextDef$JoinFrom("FROM_HOME", 4, "from_home", 4);
        FROM_HOME = r7;
        GameContextDef$JoinFrom r9 = new GameContextDef$JoinFrom("FROM_GAME", 5, "from_game", 5);
        FROM_GAME = r9;
        GameContextDef$JoinFrom r11 = new GameContextDef$JoinFrom("FROM_PLAY_AGAIN", 6, "from_play_again", 6);
        FROM_PLAY_AGAIN = r11;
        GameContextDef$JoinFrom r13 = new GameContextDef$JoinFrom("FROM_H5", 7, "from_h5", 7);
        FROM_H5 = r13;
        GameContextDef$JoinFrom r12 = new GameContextDef$JoinFrom("FROM_SINGLE_GAME_LIST", 8, "from_single_game_list", 8);
        FROM_SINGLE_GAME_LIST = r12;
        GameContextDef$JoinFrom r10 = new GameContextDef$JoinFrom("FROM_PUSH", 9, "from_push", 9);
        FROM_PUSH = r10;
        GameContextDef$JoinFrom r8 = new GameContextDef$JoinFrom("FROM_DEEP_LINK", 10, "from_deep_link", 10);
        FROM_DEEP_LINK = r8;
        GameContextDef$JoinFrom r6 = new GameContextDef$JoinFrom("FROM_URI", 11, "from_uri", 11);
        FROM_URI = r6;
        GameContextDef$JoinFrom r4 = new GameContextDef$JoinFrom("FROM_PK_GAME_RESULT_PAGE", 12, "from_pk_game_result_page", 12);
        FROM_PK_GAME_RESULT_PAGE = r4;
        GameContextDef$JoinFrom r2 = new GameContextDef$JoinFrom("FROM_VOICE_ROOM", 13, "from_voice_room", 13);
        FROM_VOICE_ROOM = r2;
        GameContextDef$JoinFrom r14 = new GameContextDef$JoinFrom("FROM_LUDO_GROUP", 14, "from_ludo_group", 14);
        FROM_LUDO_GROUP = r14;
        GameContextDef$JoinFrom r15 = new GameContextDef$JoinFrom("FROM_HAGO_GROUP", 15, "from_hago_group", 15);
        FROM_HAGO_GROUP = r15;
        GameContextDef$JoinFrom r16 = new GameContextDef$JoinFrom("FROM_SOURCE_MANAGE", 16, "from_source_manage", 17);
        FROM_SOURCE_MANAGE = r16;
        GameContextDef$JoinFrom r17 = new GameContextDef$JoinFrom("FROM_IM_LOCAL_GAME_SESSION", 17, "from_im_local_game_session", 18);
        FROM_IM_LOCAL_GAME_SESSION = r17;
        GameContextDef$JoinFrom r18 = new GameContextDef$JoinFrom("FROM_NEW_USER_PATH", 18, "from_new_user_path", 19);
        FROM_NEW_USER_PATH = r18;
        GameContextDef$JoinFrom r19 = new GameContextDef$JoinFrom("FROM_INDIE_GAME_INVITE", 19, "from_indie_game_invite", 20);
        FROM_INDIE_GAME_INVITE = r19;
        GameContextDef$JoinFrom r20 = new GameContextDef$JoinFrom("FROM_GAME_INNER_MSG", 20, "from_game_inner_msg", 21);
        FROM_GAME_INNER_MSG = r20;
        GameContextDef$JoinFrom r21 = new GameContextDef$JoinFrom("FROM_GAME_GROUP", 21, "from_game_group", 22);
        FROM_GAME_GROUP = r21;
        GameContextDef$JoinFrom r110 = new GameContextDef$JoinFrom("FROM_VIDEO_GAME_DOWNLOAD_PAGE", 22, "from_video_game_download_page", 23);
        FROM_VIDEO_GAME_DOWNLOAD_PAGE = r110;
        GameContextDef$JoinFrom r22 = new GameContextDef$JoinFrom("FROM_HOME_GAME_H5_TAB_EVENT_RESULT", 23, "from_home_game_h5_tab_event_result", 24);
        FROM_HOME_GAME_H5_TAB_EVENT_RESULT = r22;
        $VALUES = new GameContextDef$JoinFrom[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r110, r22};
    }

    private GameContextDef$JoinFrom(String r1, int r2, String r3, int r4) {
        super(r1, r2);
        this.type = r3;
        this.id = r4;
    }

    public static GameContextDef$JoinFrom valueOf(String r1) {
        return (GameContextDef$JoinFrom) Enum.valueOf(GameContextDef$JoinFrom.class, r1);
    }

    public static GameContextDef$JoinFrom[] values() {
        return (GameContextDef$JoinFrom[]) $VALUES.clone();
    }

    public GameContextDef$GameFrom getGameFrom() {
        return this.mGameFrom;
    }

    public int getId() {
        return this.id;
    }

    public String getType() {
        return this.type;
    }

    public void setGameFrom(GameContextDef$GameFrom r1) {
        this.mGameFrom = r1;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "PlayContextDef{type='" + this.type + "', id=" + this.id + '}';
    }
}
