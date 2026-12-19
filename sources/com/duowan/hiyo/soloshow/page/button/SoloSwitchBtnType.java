package com.duowan.hiyo.soloshow.page.button;

/* JADX INFO: loaded from: classes2.dex */
public final enum SoloSwitchBtnType extends Enum<SoloSwitchBtnType> {
    private static final /* synthetic */ SoloSwitchBtnType[] $VALUES = null;
    public static final SoloSwitchBtnType SOLO_SHOW_ASSETS_TYPE = null;
    public static final SoloSwitchBtnType SOLO_SHOW_FASHION_TYPE = null;
    private final int value;

    private static final /* synthetic */ SoloSwitchBtnType[] $values() {
        return new SoloSwitchBtnType[]{SOLO_SHOW_FASHION_TYPE, SOLO_SHOW_ASSETS_TYPE};
    }

    static {
        SOLO_SHOW_FASHION_TYPE = new SoloSwitchBtnType("SOLO_SHOW_FASHION_TYPE", 0, 0);
        SOLO_SHOW_ASSETS_TYPE = new SoloSwitchBtnType("SOLO_SHOW_ASSETS_TYPE", 1, 1);
        $VALUES = $values();
    }

    private SoloSwitchBtnType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SoloSwitchBtnType valueOf(String r1) {
        return (SoloSwitchBtnType) Enum.valueOf(SoloSwitchBtnType.class, r1);
    }

    public static SoloSwitchBtnType[] values() {
        return (SoloSwitchBtnType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
