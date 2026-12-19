package com.yy.hiyo.bbs.bussiness.tag.tagdetail;

/* JADX INFO: loaded from: classes6.dex */
public final enum FollowState extends Enum<FollowState> {
    private static final /* synthetic */ FollowState[] $VALUES = null;
    public static final FollowState FOLLOWING = null;
    public static final FollowState LOADING = null;
    public static final FollowState UNFOLLOW = null;

    private static final /* synthetic */ FollowState[] $values() {
        return new FollowState[]{UNFOLLOW, FOLLOWING, LOADING};
    }

    static {
        UNFOLLOW = new FollowState("UNFOLLOW", 0);
        FOLLOWING = new FollowState("FOLLOWING", 1);
        LOADING = new FollowState("LOADING", 2);
        $VALUES = $values();
    }

    private FollowState(String r1, int r2) {
        super(r1, r2);
    }

    public static FollowState valueOf(String r1) {
        return (FollowState) Enum.valueOf(FollowState.class, r1);
    }

    public static FollowState[] values() {
        return (FollowState[]) $VALUES.clone();
    }
}
