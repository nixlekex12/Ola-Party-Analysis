package com.yy.hiyo.voice.base.mediav1.protocal;

/* JADX INFO: loaded from: classes9.dex */
public final enum WatchState extends Enum<WatchState> {
    private static final /* synthetic */ WatchState[] $VALUES = null;
    public static final WatchState PLAY_ERROR = null;
    public static final WatchState STOP = null;
    public static final WatchState SUCEESS = null;
    public static final WatchState TIMEOUT = null;

    private static final /* synthetic */ WatchState[] $values() {
        return new WatchState[]{SUCEESS, TIMEOUT, PLAY_ERROR, STOP};
    }

    static {
        SUCEESS = new WatchState("SUCEESS", 0);
        TIMEOUT = new WatchState("TIMEOUT", 1);
        PLAY_ERROR = new WatchState("PLAY_ERROR", 2);
        STOP = new WatchState("STOP", 3);
        $VALUES = $values();
    }

    private WatchState(String r1, int r2) {
        super(r1, r2);
    }

    public static WatchState valueOf(String r1) {
        return (WatchState) Enum.valueOf(WatchState.class, r1);
    }

    public static WatchState[] values() {
        return (WatchState[]) $VALUES.clone();
    }
}
