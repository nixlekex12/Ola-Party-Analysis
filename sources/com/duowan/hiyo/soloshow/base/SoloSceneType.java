package com.duowan.hiyo.soloshow.base;

/* JADX INFO: loaded from: classes2.dex */
public final enum SoloSceneType extends Enum<SoloSceneType> {
    private static final /* synthetic */ SoloSceneType[] $VALUES = null;
    public static final SoloSceneType IM_1V1 = null;
    public static final SoloSceneType PARTY_2D = null;
    public static final SoloSceneType PARTY_2D_VIBRATE = null;
    public static final SoloSceneType PARTY_2D_VOICE = null;
    public static final SoloSceneType PARTY_3D = null;

    private static final /* synthetic */ SoloSceneType[] $values() {
        return new SoloSceneType[]{PARTY_3D, PARTY_2D, IM_1V1, PARTY_2D_VOICE, PARTY_2D_VIBRATE};
    }

    static {
        PARTY_3D = new SoloSceneType("PARTY_3D", 0);
        PARTY_2D = new SoloSceneType("PARTY_2D", 1);
        IM_1V1 = new SoloSceneType("IM_1V1", 2);
        PARTY_2D_VOICE = new SoloSceneType("PARTY_2D_VOICE", 3);
        PARTY_2D_VIBRATE = new SoloSceneType("PARTY_2D_VIBRATE", 4);
        $VALUES = $values();
    }

    private SoloSceneType(String r1, int r2) {
        super(r1, r2);
    }

    public static SoloSceneType valueOf(String r1) {
        return (SoloSceneType) Enum.valueOf(SoloSceneType.class, r1);
    }

    public static SoloSceneType[] values() {
        return (SoloSceneType[]) $VALUES.clone();
    }
}
