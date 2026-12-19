package com.yy.hiyo.newhome.homgdialog.rate;

/* JADX INFO: loaded from: classes8.dex */
public final enum RateGuideShowType extends Enum<RateGuideShowType> {
    private static final /* synthetic */ RateGuideShowType[] $VALUES = null;
    public static final RateGuideShowType DIALOG = null;
    public static final RateGuideShowType IM_OFFICIAL_ACCOUNT = null;
    private final int value;

    private static final /* synthetic */ RateGuideShowType[] $values() {
        return new RateGuideShowType[]{DIALOG, IM_OFFICIAL_ACCOUNT};
    }

    static {
        DIALOG = new RateGuideShowType("DIALOG", 0, 1);
        IM_OFFICIAL_ACCOUNT = new RateGuideShowType("IM_OFFICIAL_ACCOUNT", 1, 2);
        $VALUES = $values();
    }

    private RateGuideShowType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RateGuideShowType valueOf(String r1) {
        return (RateGuideShowType) Enum.valueOf(RateGuideShowType.class, r1);
    }

    public static RateGuideShowType[] values() {
        return (RateGuideShowType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
