package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.base;

/* JADX INFO: loaded from: classes7.dex */
public final enum GameRole extends Enum<GameRole> {
    private static final /* synthetic */ GameRole[] $VALUES = null;
    public static final GameRole ASSISTANT = null;
    public static final GameRole AUDIENCE = null;
    public static final GameRole PLAYER = null;

    private static final /* synthetic */ GameRole[] $values() {
        return new GameRole[]{PLAYER, ASSISTANT, AUDIENCE};
    }

    static {
        PLAYER = new GameRole("PLAYER", 0);
        ASSISTANT = new GameRole("ASSISTANT", 1);
        AUDIENCE = new GameRole("AUDIENCE", 2);
        $VALUES = $values();
    }

    private GameRole(String r1, int r2) {
        super(r1, r2);
    }

    public static GameRole valueOf(String r1) {
        return (GameRole) Enum.valueOf(GameRole.class, r1);
    }

    public static GameRole[] values() {
        return (GameRole[]) $VALUES.clone();
    }
}
