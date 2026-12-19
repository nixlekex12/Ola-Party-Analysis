package com.yy.hiyo.channel.plugins.party3d.switchscene;

/* JADX INFO: loaded from: classes7.dex */
public final enum ScenePanelType extends Enum<ScenePanelType> {
    private static final /* synthetic */ ScenePanelType[] $VALUES = null;
    public static final ScenePanelType SWITCH = null;
    public static final ScenePanelType UPGRADE = null;

    private static final /* synthetic */ ScenePanelType[] $values() {
        return new ScenePanelType[]{SWITCH, UPGRADE};
    }

    static {
        SWITCH = new ScenePanelType("SWITCH", 0);
        UPGRADE = new ScenePanelType("UPGRADE", 1);
        $VALUES = $values();
    }

    private ScenePanelType(String r1, int r2) {
        super(r1, r2);
    }

    public static ScenePanelType valueOf(String r1) {
        return (ScenePanelType) Enum.valueOf(ScenePanelType.class, r1);
    }

    public static ScenePanelType[] values() {
        return (ScenePanelType[]) $VALUES.clone();
    }
}
