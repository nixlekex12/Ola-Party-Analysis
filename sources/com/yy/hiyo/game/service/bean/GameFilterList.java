package com.yy.hiyo.game.service.bean;

/* JADX INFO: loaded from: classes8.dex */
public final enum GameFilterList extends Enum<GameFilterList> {
    private static final /* synthetic */ GameFilterList[] $VALUES = null;
    private static String[] gameJoinList;
    private static String[] gameMatchList;
    private static String[] gameTeamMatchList;
    public static final GameFilterList instance = null;

    static {
        GameFilterList r0 = new GameFilterList("instance", 0);
        instance = r0;
        $VALUES = new GameFilterList[]{r0};
        gameJoinList = new String[]{"voiceRoomFilter"};
        gameMatchList = new String[]{"voiceRoomFilter"};
        gameTeamMatchList = new String[]{"voiceRoomFilter"};
    }

    private GameFilterList(String r1, int r2) {
        super(r1, r2);
    }

    public static String[] getGameJoinList() {
        return gameJoinList;
    }

    public static String[] getGameMatchList() {
        return gameMatchList;
    }

    public static String[] getGameTeamMatchList() {
        return gameTeamMatchList;
    }

    public static GameFilterList valueOf(String r1) {
        return (GameFilterList) Enum.valueOf(GameFilterList.class, r1);
    }

    public static GameFilterList[] values() {
        return (GameFilterList[]) $VALUES.clone();
    }
}
