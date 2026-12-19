package com.yy.hiyo.channel.component.familygroup;

/* JADX INFO: loaded from: classes6.dex */
public final enum FamilyFloatingButtonState extends Enum<FamilyFloatingButtonState> {
    private static final /* synthetic */ FamilyFloatingButtonState[] $VALUES = null;
    public static final FamilyFloatingButtonState AnnouncingKeyNotice = null;
    public static final FamilyFloatingButtonState GainingLuckyBag = null;
    public static final FamilyFloatingButtonState LuckyBagCountdown = null;
    public static final FamilyFloatingButtonState None = null;
    public static final FamilyFloatingButtonState Normal = null;

    private static final /* synthetic */ FamilyFloatingButtonState[] $values() {
        return new FamilyFloatingButtonState[]{None, Normal, AnnouncingKeyNotice, GainingLuckyBag, LuckyBagCountdown};
    }

    static {
        None = new FamilyFloatingButtonState("None", 0);
        Normal = new FamilyFloatingButtonState("Normal", 1);
        AnnouncingKeyNotice = new FamilyFloatingButtonState("AnnouncingKeyNotice", 2);
        GainingLuckyBag = new FamilyFloatingButtonState("GainingLuckyBag", 3);
        LuckyBagCountdown = new FamilyFloatingButtonState("LuckyBagCountdown", 4);
        $VALUES = $values();
    }

    private FamilyFloatingButtonState(String r1, int r2) {
        super(r1, r2);
    }

    public static FamilyFloatingButtonState valueOf(String r1) {
        return (FamilyFloatingButtonState) Enum.valueOf(FamilyFloatingButtonState.class, r1);
    }

    public static FamilyFloatingButtonState[] values() {
        return (FamilyFloatingButtonState[]) $VALUES.clone();
    }
}
