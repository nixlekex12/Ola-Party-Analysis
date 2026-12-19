package com.duowan.hiyo.soloshow.base;

/* JADX INFO: loaded from: classes2.dex */
public final enum SoloShowType extends Enum<SoloShowType> {
    private static final /* synthetic */ SoloShowType[] $VALUES = null;
    public static final SoloShowType EnterShowAndFashionShowIM = null;
    public static final SoloShowType EnterShowAndFashionShowProfile = null;
    public static final SoloShowType OnlyEnterShow = null;
    public static final SoloShowType OpenAssetsShow = null;
    public static final SoloShowType OpenDiyPage = null;
    public static final SoloShowType OpenDressPvp = null;
    public static final SoloShowType OpenDressUp = null;
    public static final SoloShowType OpenFashionShow = null;
    public static final SoloShowType OpenMeTabShow = null;

    private static final /* synthetic */ SoloShowType[] $values() {
        return new SoloShowType[]{OnlyEnterShow, EnterShowAndFashionShowIM, EnterShowAndFashionShowProfile, OpenFashionShow, OpenAssetsShow, OpenMeTabShow, OpenDressUp, OpenDiyPage, OpenDressPvp};
    }

    static {
        OnlyEnterShow = new SoloShowType("OnlyEnterShow", 0);
        EnterShowAndFashionShowIM = new SoloShowType("EnterShowAndFashionShowIM", 1);
        EnterShowAndFashionShowProfile = new SoloShowType("EnterShowAndFashionShowProfile", 2);
        OpenFashionShow = new SoloShowType("OpenFashionShow", 3);
        OpenAssetsShow = new SoloShowType("OpenAssetsShow", 4);
        OpenMeTabShow = new SoloShowType("OpenMeTabShow", 5);
        OpenDressUp = new SoloShowType("OpenDressUp", 6);
        OpenDiyPage = new SoloShowType("OpenDiyPage", 7);
        OpenDressPvp = new SoloShowType("OpenDressPvp", 8);
        $VALUES = $values();
    }

    private SoloShowType(String r1, int r2) {
        super(r1, r2);
    }

    public static SoloShowType valueOf(String r1) {
        return (SoloShowType) Enum.valueOf(SoloShowType.class, r1);
    }

    public static SoloShowType[] values() {
        return (SoloShowType[]) $VALUES.clone();
    }
}
