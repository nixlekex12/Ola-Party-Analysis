package com.yy.hiyo.channel.component.familygroup;

/* JADX INFO: loaded from: classes6.dex */
public final enum FamilyNoticeType extends Enum<FamilyNoticeType> {
    private static final /* synthetic */ FamilyNoticeType[] $VALUES = null;
    public static final FamilyNoticeType FamilyCall = null;
    public static final FamilyNoticeType FamilyImport = null;
    public static final FamilyNoticeType FamilyParty = null;
    public static final FamilyNoticeType FamilyUpGrade = null;
    public static final FamilyNoticeType LuckyBagCanBeDivided = null;
    public static final FamilyNoticeType None = null;
    public static final FamilyNoticeType VaultCoffersTasksChange = null;

    private static final /* synthetic */ FamilyNoticeType[] $values() {
        return new FamilyNoticeType[]{None, FamilyUpGrade, FamilyCall, LuckyBagCanBeDivided, VaultCoffersTasksChange, FamilyImport, FamilyParty};
    }

    static {
        None = new FamilyNoticeType("None", 0);
        FamilyUpGrade = new FamilyNoticeType("FamilyUpGrade", 1);
        FamilyCall = new FamilyNoticeType("FamilyCall", 2);
        LuckyBagCanBeDivided = new FamilyNoticeType("LuckyBagCanBeDivided", 3);
        VaultCoffersTasksChange = new FamilyNoticeType("VaultCoffersTasksChange", 4);
        FamilyImport = new FamilyNoticeType("FamilyImport", 5);
        FamilyParty = new FamilyNoticeType("FamilyParty", 6);
        $VALUES = $values();
    }

    private FamilyNoticeType(String r1, int r2) {
        super(r1, r2);
    }

    public static FamilyNoticeType valueOf(String r1) {
        return (FamilyNoticeType) Enum.valueOf(FamilyNoticeType.class, r1);
    }

    public static FamilyNoticeType[] values() {
        return (FamilyNoticeType[]) $VALUES.clone();
    }
}
