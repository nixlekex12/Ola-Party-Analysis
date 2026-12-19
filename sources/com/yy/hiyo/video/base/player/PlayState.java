package com.yy.hiyo.video.base.player;

/* JADX INFO: loaded from: classes9.dex */
public final enum PlayState extends Enum<PlayState> {
    private static final /* synthetic */ PlayState[] $VALUES = null;
    public static final PlayState DESTROY = null;
    public static final PlayState ENDED = null;
    public static final PlayState NONE = null;
    public static final PlayState PAUSE = null;
    public static final PlayState PLAYING = null;
    public static final PlayState PRELOAD = null;
    public static final PlayState STOP = null;

    private static final /* synthetic */ PlayState[] $values() {
        return new PlayState[]{NONE, PRELOAD, PLAYING, PAUSE, STOP, ENDED, DESTROY};
    }

    static {
        NONE = new PlayState("NONE", 0);
        PRELOAD = new PlayState("PRELOAD", 1);
        PLAYING = new PlayState("PLAYING", 2);
        PAUSE = new PlayState("PAUSE", 3);
        STOP = new PlayState("STOP", 4);
        ENDED = new PlayState("ENDED", 5);
        DESTROY = new PlayState("DESTROY", 6);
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
