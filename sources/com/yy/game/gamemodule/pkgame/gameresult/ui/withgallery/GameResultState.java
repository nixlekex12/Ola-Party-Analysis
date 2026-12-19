package com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery;

/* JADX INFO: loaded from: classes5.dex */
public final enum GameResultState extends Enum<GameResultState> {
    private static final /* synthetic */ GameResultState[] $VALUES = null;
    public static final GameResultState LOSE = null;
    public static final GameResultState TIE = null;
    public static final GameResultState WIN = null;

    private static final /* synthetic */ GameResultState[] $values() {
        return new GameResultState[]{WIN, LOSE, TIE};
    }

    static {
        WIN = new GameResultState("WIN", 0);
        LOSE = new GameResultState("LOSE", 1);
        TIE = new GameResultState("TIE", 2);
        $VALUES = $values();
    }

    private GameResultState(String r1, int r2) {
        super(r1, r2);
    }

    public static GameResultState valueOf(String r1) {
        return (GameResultState) Enum.valueOf(GameResultState.class, r1);
    }

    public static GameResultState[] values() {
        return (GameResultState[]) $VALUES.clone();
    }
}
