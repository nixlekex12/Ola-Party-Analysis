package com.yy.hiyo.channel.base.bean;

/* JADX INFO: loaded from: classes6.dex */
public final enum UserTagSource extends Enum<UserTagSource> {
    private static final /* synthetic */ UserTagSource[] $VALUES = null;
    public static final UserTagSource DAN_MU = null;
    public static final UserTagSource ENTER_ROOM_MSG = null;
    public static final UserTagSource GIFT_FLASH = null;
    public static final UserTagSource MINI_USER_CARD = null;
    public static final UserTagSource NONE = null;
    public static final UserTagSource ONLINE_MEMBER = null;
    public static final UserTagSource PUBLIC_SCREEN = null;
    private final int source;

    private static final /* synthetic */ UserTagSource[] $values() {
        return new UserTagSource[]{NONE, ENTER_ROOM_MSG, GIFT_FLASH, DAN_MU, MINI_USER_CARD, PUBLIC_SCREEN, ONLINE_MEMBER};
    }

    static {
        NONE = new UserTagSource("NONE", 0, 0);
        ENTER_ROOM_MSG = new UserTagSource("ENTER_ROOM_MSG", 1, 1);
        GIFT_FLASH = new UserTagSource("GIFT_FLASH", 2, 2);
        DAN_MU = new UserTagSource("DAN_MU", 3, 3);
        MINI_USER_CARD = new UserTagSource("MINI_USER_CARD", 4, 4);
        PUBLIC_SCREEN = new UserTagSource("PUBLIC_SCREEN", 5, 5);
        ONLINE_MEMBER = new UserTagSource("ONLINE_MEMBER", 6, 6);
        $VALUES = $values();
    }

    private UserTagSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.source = r3;
    }

    public static UserTagSource valueOf(String r1) {
        return (UserTagSource) Enum.valueOf(UserTagSource.class, r1);
    }

    public static UserTagSource[] values() {
        return (UserTagSource[]) $VALUES.clone();
    }

    public final int getSource() {
        return this.source;
    }
}
