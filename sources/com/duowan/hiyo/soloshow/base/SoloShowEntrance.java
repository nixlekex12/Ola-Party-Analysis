package com.duowan.hiyo.soloshow.base;

/* JADX INFO: loaded from: classes2.dex */
public final enum SoloShowEntrance extends Enum<SoloShowEntrance> {
    private static final /* synthetic */ SoloShowEntrance[] $VALUES = null;
    public static final SoloShowEntrance GameResult = null;
    public static final SoloShowEntrance GameTab = null;
    public static final SoloShowEntrance Im = null;
    public static final SoloShowEntrance MatchGame = null;
    public static final SoloShowEntrance MeProfilePage = null;
    public static final SoloShowEntrance Party3D = null;
    public static final SoloShowEntrance ProfileCard_2D = null;
    public static final SoloShowEntrance ProfileCard_3D = null;
    public static final SoloShowEntrance ProfilePage = null;
    public static final SoloShowEntrance Unspecified = null;
    public static final SoloShowEntrance VoiceRoom = null;

    private static final /* synthetic */ SoloShowEntrance[] $values() {
        return new SoloShowEntrance[]{Unspecified, ProfileCard_2D, ProfileCard_3D, ProfilePage, Im, MeProfilePage, VoiceRoom, MatchGame, GameResult, GameTab, Party3D};
    }

    static {
        Unspecified = new SoloShowEntrance("Unspecified", 0);
        ProfileCard_2D = new SoloShowEntrance("ProfileCard_2D", 1);
        ProfileCard_3D = new SoloShowEntrance("ProfileCard_3D", 2);
        ProfilePage = new SoloShowEntrance("ProfilePage", 3);
        Im = new SoloShowEntrance("Im", 4);
        MeProfilePage = new SoloShowEntrance("MeProfilePage", 5);
        VoiceRoom = new SoloShowEntrance("VoiceRoom", 6);
        MatchGame = new SoloShowEntrance("MatchGame", 7);
        GameResult = new SoloShowEntrance("GameResult", 8);
        GameTab = new SoloShowEntrance("GameTab", 9);
        Party3D = new SoloShowEntrance("Party3D", 10);
        $VALUES = $values();
    }

    private SoloShowEntrance(String r1, int r2) {
        super(r1, r2);
    }

    public static SoloShowEntrance valueOf(String r1) {
        return (SoloShowEntrance) Enum.valueOf(SoloShowEntrance.class, r1);
    }

    public static SoloShowEntrance[] values() {
        return (SoloShowEntrance[]) $VALUES.clone();
    }
}
