package com.yy.im.module.room;

/* JADX INFO: loaded from: classes9.dex */
public final enum WhoHasSeenMeGuideStep extends Enum<WhoHasSeenMeGuideStep> {
    private static final /* synthetic */ WhoHasSeenMeGuideStep[] $VALUES = null;
    public static final WhoHasSeenMeGuideStep FIRST_GAME_RECOMMEND = null;
    public static final WhoHasSeenMeGuideStep SECOND_BREAK_ICE_NOTICE = null;
    public static final WhoHasSeenMeGuideStep THIRD_FOLLOW_GUIDE = null;
    private final int value;

    private static final /* synthetic */ WhoHasSeenMeGuideStep[] $values() {
        return new WhoHasSeenMeGuideStep[]{FIRST_GAME_RECOMMEND, SECOND_BREAK_ICE_NOTICE, THIRD_FOLLOW_GUIDE};
    }

    static {
        FIRST_GAME_RECOMMEND = new WhoHasSeenMeGuideStep("FIRST_GAME_RECOMMEND", 0, 1);
        SECOND_BREAK_ICE_NOTICE = new WhoHasSeenMeGuideStep("SECOND_BREAK_ICE_NOTICE", 1, 2);
        THIRD_FOLLOW_GUIDE = new WhoHasSeenMeGuideStep("THIRD_FOLLOW_GUIDE", 2, 3);
        $VALUES = $values();
    }

    private WhoHasSeenMeGuideStep(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static WhoHasSeenMeGuideStep valueOf(String r1) {
        return (WhoHasSeenMeGuideStep) Enum.valueOf(WhoHasSeenMeGuideStep.class, r1);
    }

    public static WhoHasSeenMeGuideStep[] values() {
        return (WhoHasSeenMeGuideStep[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
