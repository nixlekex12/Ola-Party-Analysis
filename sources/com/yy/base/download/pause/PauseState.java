package com.yy.base.download.pause;

/* JADX INFO: loaded from: classes5.dex */
final enum PauseState extends Enum<PauseState> {
    private static final /* synthetic */ PauseState[] $VALUES = null;
    public static final PauseState PAUSE = null;
    public static final PauseState START = null;

    private static final /* synthetic */ PauseState[] $values() {
        return new PauseState[]{PAUSE, START};
    }

    static {
        PAUSE = new PauseState("PAUSE", 0);
        START = new PauseState("START", 1);
        $VALUES = $values();
    }

    private PauseState(String r1, int r2) {
        super(r1, r2);
    }

    public static PauseState valueOf(String r1) {
        return (PauseState) Enum.valueOf(PauseState.class, r1);
    }

    public static PauseState[] values() {
        return (PauseState[]) $VALUES.clone();
    }
}
