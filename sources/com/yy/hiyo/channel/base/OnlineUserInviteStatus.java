package com.yy.hiyo.channel.base;

/* JADX INFO: loaded from: classes6.dex */
public final enum OnlineUserInviteStatus extends Enum<OnlineUserInviteStatus> {
    private static final /* synthetic */ OnlineUserInviteStatus[] $VALUES = null;
    public static final OnlineUserInviteStatus INVITEABLE = null;
    public static final OnlineUserInviteStatus INVITED = null;
    public static final OnlineUserInviteStatus NONE = null;
    public static final OnlineUserInviteStatus SEATED = null;

    private static final /* synthetic */ OnlineUserInviteStatus[] $values() {
        return new OnlineUserInviteStatus[]{NONE, INVITEABLE, INVITED, SEATED};
    }

    static {
        NONE = new OnlineUserInviteStatus("NONE", 0);
        INVITEABLE = new OnlineUserInviteStatus("INVITEABLE", 1);
        INVITED = new OnlineUserInviteStatus("INVITED", 2);
        SEATED = new OnlineUserInviteStatus("SEATED", 3);
        $VALUES = $values();
    }

    private OnlineUserInviteStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static OnlineUserInviteStatus valueOf(String r1) {
        return (OnlineUserInviteStatus) Enum.valueOf(OnlineUserInviteStatus.class, r1);
    }

    public static OnlineUserInviteStatus[] values() {
        return (OnlineUserInviteStatus[]) $VALUES.clone();
    }
}
