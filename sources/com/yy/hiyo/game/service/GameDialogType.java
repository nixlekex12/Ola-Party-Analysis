package com.yy.hiyo.game.service;

/* JADX INFO: loaded from: classes8.dex */
public final enum GameDialogType extends Enum<GameDialogType> {
    private static final /* synthetic */ GameDialogType[] $VALUES = null;
    public static final GameDialogType AppUpgrade = null;
    public static final GameDialogType None = null;
    public static final GameDialogType VerUpgrade = null;

    private static final /* synthetic */ GameDialogType[] $values() {
        return new GameDialogType[]{None, VerUpgrade, AppUpgrade};
    }

    static {
        None = new GameDialogType("None", 0);
        VerUpgrade = new GameDialogType("VerUpgrade", 1);
        AppUpgrade = new GameDialogType("AppUpgrade", 2);
        $VALUES = $values();
    }

    private GameDialogType(String r1, int r2) {
        super(r1, r2);
    }

    public static GameDialogType valueOf(String r1) {
        return (GameDialogType) Enum.valueOf(GameDialogType.class, r1);
    }

    public static GameDialogType[] values() {
        return (GameDialogType[]) $VALUES.clone();
    }
}
