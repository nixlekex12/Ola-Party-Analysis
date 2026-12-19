package com.yy.hiyo.wallet.base.revenue.moneyreport;

/* JADX INFO: loaded from: classes9.dex */
public final enum ViewType extends Enum<ViewType> {
    private static final /* synthetic */ ViewType[] $VALUES = null;
    public static final ViewType TYPE_DIAMOND_RECHARGE = null;
    public static final ViewType TYPE_GIFT_PANEL = null;
    public static final ViewType TYPE_H5_ACT = null;
    public static final ViewType TYPE_NONE = null;
    public static final ViewType TYPE_SPINACH_GAME = null;
    private final int type;

    private static final /* synthetic */ ViewType[] $values() {
        return new ViewType[]{TYPE_NONE, TYPE_GIFT_PANEL, TYPE_SPINACH_GAME, TYPE_H5_ACT, TYPE_DIAMOND_RECHARGE};
    }

    static {
        TYPE_NONE = new ViewType("TYPE_NONE", 0, 0);
        TYPE_GIFT_PANEL = new ViewType("TYPE_GIFT_PANEL", 1, 1);
        TYPE_SPINACH_GAME = new ViewType("TYPE_SPINACH_GAME", 2, 2);
        TYPE_H5_ACT = new ViewType("TYPE_H5_ACT", 3, 3);
        TYPE_DIAMOND_RECHARGE = new ViewType("TYPE_DIAMOND_RECHARGE", 4, 4);
        $VALUES = $values();
    }

    private ViewType(String r1, int r2, int r3) {
        super(r1, r2);
        this.type = r3;
    }

    public static ViewType valueOf(String r1) {
        return (ViewType) Enum.valueOf(ViewType.class, r1);
    }

    public static ViewType[] values() {
        return (ViewType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
