package com.yy.hiyo.wallet.base.gold;

/* JADX INFO: loaded from: classes9.dex */
public final enum GameGoldBusiness extends Enum<GameGoldBusiness> {
    private static final /* synthetic */ GameGoldBusiness[] $VALUES = null;
    public static final GameGoldBusiness FLOAT_GAME = null;
    public static final GameGoldBusiness ROOM_GAME = null;

    private static final /* synthetic */ GameGoldBusiness[] $values() {
        return new GameGoldBusiness[]{ROOM_GAME, FLOAT_GAME};
    }

    static {
        ROOM_GAME = new GameGoldBusiness("ROOM_GAME", 0);
        FLOAT_GAME = new GameGoldBusiness("FLOAT_GAME", 1);
        $VALUES = $values();
    }

    private GameGoldBusiness(String r1, int r2) {
        super(r1, r2);
    }

    public static GameGoldBusiness valueOf(String r1) {
        return (GameGoldBusiness) Enum.valueOf(GameGoldBusiness.class, r1);
    }

    public static GameGoldBusiness[] values() {
        return (GameGoldBusiness[]) $VALUES.clone();
    }
}
