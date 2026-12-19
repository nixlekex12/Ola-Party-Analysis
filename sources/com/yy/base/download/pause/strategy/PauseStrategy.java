package com.yy.base.download.pause.strategy;

/* JADX INFO: loaded from: classes5.dex */
public final enum PauseStrategy extends Enum<PauseStrategy> {
    private static final /* synthetic */ PauseStrategy[] $VALUES = null;
    public static final PauseStrategy CHANNEL_BACKGROUND = null;
    public static final PauseStrategy CHANNEL_GAME_DOWNLOADING = null;
    public static final PauseStrategy CLOUD_GAME = null;
    public static final PauseStrategy DRESS_MALL = null;

    private static final /* synthetic */ PauseStrategy[] $values() {
        return new PauseStrategy[]{CHANNEL_BACKGROUND, DRESS_MALL, CHANNEL_GAME_DOWNLOADING, CLOUD_GAME};
    }

    static {
        CHANNEL_BACKGROUND = new PauseStrategy("CHANNEL_BACKGROUND", 0);
        DRESS_MALL = new PauseStrategy("DRESS_MALL", 1);
        CHANNEL_GAME_DOWNLOADING = new PauseStrategy("CHANNEL_GAME_DOWNLOADING", 2);
        CLOUD_GAME = new PauseStrategy("CLOUD_GAME", 3);
        $VALUES = $values();
    }

    private PauseStrategy(String r1, int r2) {
        super(r1, r2);
    }

    public static PauseStrategy valueOf(String r1) {
        return (PauseStrategy) Enum.valueOf(PauseStrategy.class, r1);
    }

    public static PauseStrategy[] values() {
        return (PauseStrategy[]) $VALUES.clone();
    }
}
