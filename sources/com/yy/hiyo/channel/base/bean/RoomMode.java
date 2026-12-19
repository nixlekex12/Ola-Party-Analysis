package com.yy.hiyo.channel.base.bean;

/* JADX INFO: loaded from: classes6.dex */
public final enum RoomMode extends Enum<RoomMode> {
    private static final /* synthetic */ RoomMode[] $VALUES = null;
    public static final RoomMode CHANNEL_GAME_MODE = null;
    public static final RoomMode CHANNEL_VOICE_MODE = null;
    public static final RoomMode PUBLIC_SCREEN_MODE = null;

    private static final /* synthetic */ RoomMode[] $values() {
        return new RoomMode[]{PUBLIC_SCREEN_MODE, CHANNEL_VOICE_MODE, CHANNEL_GAME_MODE};
    }

    static {
        PUBLIC_SCREEN_MODE = new RoomMode("PUBLIC_SCREEN_MODE", 0);
        CHANNEL_VOICE_MODE = new RoomMode("CHANNEL_VOICE_MODE", 1);
        CHANNEL_GAME_MODE = new RoomMode("CHANNEL_GAME_MODE", 2);
        $VALUES = $values();
    }

    private RoomMode(String r1, int r2) {
        super(r1, r2);
    }

    public static RoomMode valueOf(String r1) {
        return (RoomMode) Enum.valueOf(RoomMode.class, r1);
    }

    public static RoomMode[] values() {
        return (RoomMode[]) $VALUES.clone();
    }
}
