package com.yy.hiyo.wallet.prop.common.pannel.adapter;

/* JADX INFO: loaded from: classes9.dex */
public final enum GiftItemViewType extends Enum<GiftItemViewType> {
    private static final /* synthetic */ GiftItemViewType[] $VALUES = null;
    public static final GiftItemViewType BANNER_ITEM = null;
    public static final GiftItemViewType GIFT_ITEM = null;
    public static final GiftItemViewType PACKAGE_ITEM = null;
    private final int type;

    private static final /* synthetic */ GiftItemViewType[] $values() {
        return new GiftItemViewType[]{GIFT_ITEM, BANNER_ITEM, PACKAGE_ITEM};
    }

    static {
        GIFT_ITEM = new GiftItemViewType("GIFT_ITEM", 0, 0);
        BANNER_ITEM = new GiftItemViewType("BANNER_ITEM", 1, 1);
        PACKAGE_ITEM = new GiftItemViewType("PACKAGE_ITEM", 2, 2);
        $VALUES = $values();
    }

    private GiftItemViewType(String r1, int r2, int r3) {
        super(r1, r2);
        this.type = r3;
    }

    public static GiftItemViewType valueOf(String r1) {
        return (GiftItemViewType) Enum.valueOf(GiftItemViewType.class, r1);
    }

    public static GiftItemViewType[] values() {
        return (GiftItemViewType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
