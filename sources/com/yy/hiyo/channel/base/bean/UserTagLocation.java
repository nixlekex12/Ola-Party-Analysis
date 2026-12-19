package com.yy.hiyo.channel.base.bean;

/* JADX INFO: loaded from: classes6.dex */
public final enum UserTagLocation extends Enum<UserTagLocation> {
    private static final /* synthetic */ UserTagLocation[] $VALUES = null;
    public static final UserTagLocation LOCATION_BIG_CARD = null;
    public static final UserTagLocation LOCATION_INSHOW = null;
    public static final UserTagLocation LOCATION_MEMBER = null;
    public static final UserTagLocation LOCATION_MINI_CARD = null;
    public static final UserTagLocation LOCATION_MSG_APP = null;
    public static final UserTagLocation LOCATION_NONE = null;
    public static final UserTagLocation LOCATION_USER_CENTER = null;
    private final int location;

    private static final /* synthetic */ UserTagLocation[] $values() {
        return new UserTagLocation[]{LOCATION_NONE, LOCATION_MSG_APP, LOCATION_MINI_CARD, LOCATION_BIG_CARD, LOCATION_MEMBER, LOCATION_INSHOW, LOCATION_USER_CENTER};
    }

    static {
        LOCATION_NONE = new UserTagLocation("LOCATION_NONE", 0, 0);
        LOCATION_MSG_APP = new UserTagLocation("LOCATION_MSG_APP", 1, 1);
        LOCATION_MINI_CARD = new UserTagLocation("LOCATION_MINI_CARD", 2, 3);
        LOCATION_BIG_CARD = new UserTagLocation("LOCATION_BIG_CARD", 3, 4);
        LOCATION_MEMBER = new UserTagLocation("LOCATION_MEMBER", 4, 5);
        LOCATION_INSHOW = new UserTagLocation("LOCATION_INSHOW", 5, 7);
        LOCATION_USER_CENTER = new UserTagLocation("LOCATION_USER_CENTER", 6, 8);
        $VALUES = $values();
    }

    private UserTagLocation(String r1, int r2, int r3) {
        super(r1, r2);
        this.location = r3;
    }

    public static UserTagLocation valueOf(String r1) {
        return (UserTagLocation) Enum.valueOf(UserTagLocation.class, r1);
    }

    public static UserTagLocation[] values() {
        return (UserTagLocation[]) $VALUES.clone();
    }

    public final int getLocation() {
        return this.location;
    }
}
