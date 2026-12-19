package com.yy.hiyo.plugintools.voter.ui.creator.vh;

/* JADX INFO: loaded from: classes9.dex */
public final enum PanelItemType extends Enum<PanelItemType> {
    private static final /* synthetic */ PanelItemType[] $VALUES = null;
    public static final PanelItemType MODE = null;
    public static final PanelItemType NONE = null;
    public static final PanelItemType TIMER = null;
    public static final PanelItemType TYPE = null;
    private final int value;

    private static final /* synthetic */ PanelItemType[] $values() {
        return new PanelItemType[]{NONE, MODE, TIMER, TYPE};
    }

    static {
        NONE = new PanelItemType("NONE", 0, 0);
        MODE = new PanelItemType("MODE", 1, 1);
        TIMER = new PanelItemType("TIMER", 2, 2);
        TYPE = new PanelItemType("TYPE", 3, 3);
        $VALUES = $values();
    }

    private PanelItemType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PanelItemType valueOf(String r1) {
        return (PanelItemType) Enum.valueOf(PanelItemType.class, r1);
    }

    public static PanelItemType[] values() {
        return (PanelItemType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
