package com.yy.hiyo.wallet.base.floatplay;

/* JADX INFO: loaded from: classes9.dex */
public final enum PlayState extends Enum<PlayState> {
    private static final /* synthetic */ PlayState[] $VALUES = null;
    public static final PlayState NONE = null;
    public static final PlayState PAUSE = null;
    public static final PlayState START = null;
    public static final PlayState STOP = null;

    private static final /* synthetic */ PlayState[] $values() {
        return new PlayState[]{NONE, START, PAUSE, STOP};
    }

    static {
        NONE = new PlayState("NONE", 0);
        START = new PlayState("START", 1);
        PAUSE = new PlayState("PAUSE", 2);
        STOP = new PlayState("STOP", 3);
        $VALUES = $values();
    }

    private PlayState(String r1, int r2) {
        super(r1, r2);
    }

    public static PlayState valueOf(String r1) {
        return (PlayState) Enum.valueOf(PlayState.class, r1);
    }

    public static PlayState[] values() {
        return (PlayState[]) $VALUES.clone();
    }
}
