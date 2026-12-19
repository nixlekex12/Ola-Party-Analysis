package com.yy.hiyo.channel.base.bean;

/* JADX INFO: loaded from: classes6.dex */
public final enum PlayPanelMode extends Enum<PlayPanelMode> {
    private static final /* synthetic */ PlayPanelMode[] $VALUES = null;
    public static final PlayPanelMode PANEL_GAME_MODE = null;
    public static final PlayPanelMode PANEL_NONE_MODE = null;
    public static final PlayPanelMode PANEL_VOICE_MODE = null;

    private static final /* synthetic */ PlayPanelMode[] $values() {
        return new PlayPanelMode[]{PANEL_NONE_MODE, PANEL_VOICE_MODE, PANEL_GAME_MODE};
    }

    static {
        PANEL_NONE_MODE = new PlayPanelMode("PANEL_NONE_MODE", 0);
        PANEL_VOICE_MODE = new PlayPanelMode("PANEL_VOICE_MODE", 1);
        PANEL_GAME_MODE = new PlayPanelMode("PANEL_GAME_MODE", 2);
        $VALUES = $values();
    }

    private PlayPanelMode(String r1, int r2) {
        super(r1, r2);
    }

    public static PlayPanelMode valueOf(String r1) {
        return (PlayPanelMode) Enum.valueOf(PlayPanelMode.class, r1);
    }

    public static PlayPanelMode[] values() {
        return (PlayPanelMode[]) $VALUES.clone();
    }
}
