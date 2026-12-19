package com.yy.hiyo.game.framework.bean;

/* JADX INFO: loaded from: classes8.dex */
public final enum MplInvalidType extends Enum<MplInvalidType> {
    private static final /* synthetic */ MplInvalidType[] $VALUES = null;
    public static final MplInvalidType GAME_INVALID = null;
    public static final MplInvalidType MONEY_LOW = null;
    public static final MplInvalidType POWER_LOW = null;

    private static final /* synthetic */ MplInvalidType[] $values() {
        return new MplInvalidType[]{GAME_INVALID, POWER_LOW, MONEY_LOW};
    }

    static {
        GAME_INVALID = new MplInvalidType("GAME_INVALID", 0);
        POWER_LOW = new MplInvalidType("POWER_LOW", 1);
        MONEY_LOW = new MplInvalidType("MONEY_LOW", 2);
        $VALUES = $values();
    }

    private MplInvalidType(String r1, int r2) {
        super(r1, r2);
    }

    public static MplInvalidType valueOf(String r1) {
        return (MplInvalidType) Enum.valueOf(MplInvalidType.class, r1);
    }

    public static MplInvalidType[] values() {
        return (MplInvalidType[]) $VALUES.clone();
    }
}
