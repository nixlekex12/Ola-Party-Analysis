package com.yy.hiyo.ktvtool.base.bean;

/* JADX INFO: loaded from: classes8.dex */
public final enum PanelState extends Enum<PanelState> {
    private static final /* synthetic */ PanelState[] $VALUES = null;
    public static final PanelState END = null;
    public static final PanelState NO_SONG = null;
    public static final PanelState READY = null;
    public static final PanelState SINGING = null;

    private static final /* synthetic */ PanelState[] $values() {
        return new PanelState[]{NO_SONG, READY, SINGING, END};
    }

    static {
        NO_SONG = new PanelState("NO_SONG", 0);
        READY = new PanelState("READY", 1);
        SINGING = new PanelState("SINGING", 2);
        END = new PanelState("END", 3);
        $VALUES = $values();
    }

    private PanelState(String r1, int r2) {
        super(r1, r2);
    }

    public static PanelState valueOf(String r1) {
        return (PanelState) Enum.valueOf(PanelState.class, r1);
    }

    public static PanelState[] values() {
        return (PanelState[]) $VALUES.clone();
    }
}
