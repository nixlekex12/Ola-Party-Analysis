package com.duowan.hiyo.dress.innner.business.coupons.data;

/* JADX INFO: loaded from: classes2.dex */
public final enum DressCouponState extends Enum<DressCouponState> {
    private static final /* synthetic */ DressCouponState[] $VALUES = null;
    public static final DressCouponState EXPIRED = null;
    public static final DressCouponState NONE = null;
    public static final DressCouponState USED = null;
    public static final DressCouponState VALID = null;

    private static final /* synthetic */ DressCouponState[] $values() {
        return new DressCouponState[]{NONE, VALID, USED, EXPIRED};
    }

    static {
        NONE = new DressCouponState("NONE", 0);
        VALID = new DressCouponState("VALID", 1);
        USED = new DressCouponState("USED", 2);
        EXPIRED = new DressCouponState("EXPIRED", 3);
        $VALUES = $values();
    }

    private DressCouponState(String r1, int r2) {
        super(r1, r2);
    }

    public static DressCouponState valueOf(String r1) {
        return (DressCouponState) Enum.valueOf(DressCouponState.class, r1);
    }

    public static DressCouponState[] values() {
        return (DressCouponState[]) $VALUES.clone();
    }
}
