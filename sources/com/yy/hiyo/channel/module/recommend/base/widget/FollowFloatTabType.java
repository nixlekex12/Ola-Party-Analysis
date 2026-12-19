package com.yy.hiyo.channel.module.recommend.base.widget;

/* JADX INFO: loaded from: classes7.dex */
public final enum FollowFloatTabType extends Enum<FollowFloatTabType> {
    private static final /* synthetic */ FollowFloatTabType[] $VALUES = null;
    public static final FollowFloatTabType OTHERS = null;
    public static final FollowFloatTabType PARTY_LIVE = null;
    public static final FollowFloatTabType TODAY = null;

    private static final /* synthetic */ FollowFloatTabType[] $values() {
        return new FollowFloatTabType[]{TODAY, PARTY_LIVE, OTHERS};
    }

    static {
        TODAY = new FollowFloatTabType("TODAY", 0);
        PARTY_LIVE = new FollowFloatTabType("PARTY_LIVE", 1);
        OTHERS = new FollowFloatTabType("OTHERS", 2);
        $VALUES = $values();
    }

    private FollowFloatTabType(String r1, int r2) {
        super(r1, r2);
    }

    public static FollowFloatTabType valueOf(String r1) {
        return (FollowFloatTabType) Enum.valueOf(FollowFloatTabType.class, r1);
    }

    public static FollowFloatTabType[] values() {
        return (FollowFloatTabType[]) $VALUES.clone();
    }
}
