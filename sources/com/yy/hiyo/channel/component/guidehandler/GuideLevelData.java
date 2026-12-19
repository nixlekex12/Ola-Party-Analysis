package com.yy.hiyo.channel.component.guidehandler;

/* JADX INFO: loaded from: classes6.dex */
public final enum GuideLevelData extends Enum<GuideLevelData> {
    private static final /* synthetic */ GuideLevelData[] $VALUES = null;
    public static final GuideLevelData DANCE_ACTION = null;
    public static final GuideLevelData INVITE = null;
    public static final GuideLevelData KTV_GUIDE = null;
    public static final GuideLevelData NEW_SCENE = null;
    public static final GuideLevelData SCENE_UPGRADE = null;

    private static final /* synthetic */ GuideLevelData[] $values() {
        return new GuideLevelData[]{KTV_GUIDE, DANCE_ACTION, SCENE_UPGRADE, INVITE, NEW_SCENE};
    }

    static {
        KTV_GUIDE = new GuideLevelData("KTV_GUIDE", 0);
        DANCE_ACTION = new GuideLevelData("DANCE_ACTION", 1);
        SCENE_UPGRADE = new GuideLevelData("SCENE_UPGRADE", 2);
        INVITE = new GuideLevelData("INVITE", 3);
        NEW_SCENE = new GuideLevelData("NEW_SCENE", 4);
        $VALUES = $values();
    }

    private GuideLevelData(String r1, int r2) {
        super(r1, r2);
    }

    public static GuideLevelData valueOf(String r1) {
        return (GuideLevelData) Enum.valueOf(GuideLevelData.class, r1);
    }

    public static GuideLevelData[] values() {
        return (GuideLevelData[]) $VALUES.clone();
    }
}
