package com.yy.hiyo.wallet.prop.common.pannel.bean;

/* JADX INFO: loaded from: classes9.dex */
public final enum GiftServiceDescType extends Enum<GiftServiceDescType> {
    private static final /* synthetic */ GiftServiceDescType[] $VALUES = null;
    public static final GiftServiceDescType ACCUMULATION = null;
    public static final GiftServiceDescType SPRINT = null;
    private final int type;

    private static final /* synthetic */ GiftServiceDescType[] $values() {
        return new GiftServiceDescType[]{SPRINT, ACCUMULATION};
    }

    static {
        SPRINT = new GiftServiceDescType("SPRINT", 0, 1);
        ACCUMULATION = new GiftServiceDescType("ACCUMULATION", 1, 2);
        $VALUES = $values();
    }

    private GiftServiceDescType(String r1, int r2, int r3) {
        super(r1, r2);
        this.type = r3;
    }

    public static GiftServiceDescType valueOf(String r1) {
        return (GiftServiceDescType) Enum.valueOf(GiftServiceDescType.class, r1);
    }

    public static GiftServiceDescType[] values() {
        return (GiftServiceDescType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
