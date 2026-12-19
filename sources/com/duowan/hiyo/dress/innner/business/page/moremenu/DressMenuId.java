package com.duowan.hiyo.dress.innner.business.page.moremenu;

/* JADX INFO: loaded from: classes2.dex */
public final enum DressMenuId extends Enum<DressMenuId> {
    private static final /* synthetic */ DressMenuId[] $VALUES = null;
    public static final DressMenuId AVATAR_SETTING = null;
    public static final DressMenuId COUPONS = null;
    public static final DressMenuId GENDER = null;
    public static final DressMenuId PURCHASE_HISTORY = null;
    public static final DressMenuId RENEWAL_SETTING = null;

    private static final /* synthetic */ DressMenuId[] $values() {
        return new DressMenuId[]{GENDER, AVATAR_SETTING, PURCHASE_HISTORY, COUPONS, RENEWAL_SETTING};
    }

    static {
        GENDER = new DressMenuId("GENDER", 0);
        AVATAR_SETTING = new DressMenuId("AVATAR_SETTING", 1);
        PURCHASE_HISTORY = new DressMenuId("PURCHASE_HISTORY", 2);
        COUPONS = new DressMenuId("COUPONS", 3);
        RENEWAL_SETTING = new DressMenuId("RENEWAL_SETTING", 4);
        $VALUES = $values();
    }

    private DressMenuId(String r1, int r2) {
        super(r1, r2);
    }

    public static DressMenuId valueOf(String r1) {
        return (DressMenuId) Enum.valueOf(DressMenuId.class, r1);
    }

    public static DressMenuId[] values() {
        return (DressMenuId[]) $VALUES.clone();
    }
}
