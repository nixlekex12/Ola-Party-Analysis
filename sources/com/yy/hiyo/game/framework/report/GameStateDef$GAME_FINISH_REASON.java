package com.yy.hiyo.game.framework.report;

/* JADX INFO: loaded from: classes8.dex */
public final enum GameStateDef$GAME_FINISH_REASON extends Enum<GameStateDef$GAME_FINISH_REASON> {
    private static final /* synthetic */ GameStateDef$GAME_FINISH_REASON[] $VALUES = null;
    public static final GameStateDef$GAME_FINISH_REASON EXECPTION_FINISH = null;
    public static final GameStateDef$GAME_FINISH_REASON FINISH = null;
    public static final GameStateDef$GAME_FINISH_REASON FORCE_FINISH = null;
    public static final GameStateDef$GAME_FINISH_REASON GAME_START = null;
    public static final GameStateDef$GAME_FINISH_REASON INIT_ERROR = null;
    public static final GameStateDef$GAME_FINISH_REASON LOAD_FAIL = null;
    public static final GameStateDef$GAME_FINISH_REASON LOAD_FINISH = null;
    public static final GameStateDef$GAME_FINISH_REASON NOT_START = null;
    public static final GameStateDef$GAME_FINISH_REASON OVER_TIME = null;
    private int value;

    static {
        GameStateDef$GAME_FINISH_REASON r0 = new GameStateDef$GAME_FINISH_REASON("FINISH", 0, 1);
        FINISH = r0;
        GameStateDef$GAME_FINISH_REASON r1 = new GameStateDef$GAME_FINISH_REASON("LOAD_FAIL", 1, 2);
        LOAD_FAIL = r1;
        GameStateDef$GAME_FINISH_REASON r4 = new GameStateDef$GAME_FINISH_REASON("EXECPTION_FINISH", 2, 3);
        EXECPTION_FINISH = r4;
        GameStateDef$GAME_FINISH_REASON r6 = new GameStateDef$GAME_FINISH_REASON("NOT_START", 3, 4);
        NOT_START = r6;
        GameStateDef$GAME_FINISH_REASON r8 = new GameStateDef$GAME_FINISH_REASON("FORCE_FINISH", 4, 5);
        FORCE_FINISH = r8;
        GameStateDef$GAME_FINISH_REASON r10 = new GameStateDef$GAME_FINISH_REASON("OVER_TIME", 5, 6);
        OVER_TIME = r10;
        GameStateDef$GAME_FINISH_REASON r12 = new GameStateDef$GAME_FINISH_REASON("LOAD_FINISH", 6, 7);
        LOAD_FINISH = r12;
        GameStateDef$GAME_FINISH_REASON r14 = new GameStateDef$GAME_FINISH_REASON("GAME_START", 7, 8);
        GAME_START = r14;
        GameStateDef$GAME_FINISH_REASON r13 = new GameStateDef$GAME_FINISH_REASON("INIT_ERROR", 8, 9);
        INIT_ERROR = r13;
        $VALUES = new GameStateDef$GAME_FINISH_REASON[]{r0, r1, r4, r6, r8, r10, r12, r14, r13};
    }

    private GameStateDef$GAME_FINISH_REASON(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameStateDef$GAME_FINISH_REASON valueOf(String r1) {
        return (GameStateDef$GAME_FINISH_REASON) Enum.valueOf(GameStateDef$GAME_FINISH_REASON.class, r1);
    }

    public static GameStateDef$GAME_FINISH_REASON[] values() {
        return (GameStateDef$GAME_FINISH_REASON[]) $VALUES.clone();
    }

    public int value() {
        return this.value;
    }
}
