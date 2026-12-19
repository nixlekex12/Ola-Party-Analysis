package com.yy.hiyo.channel.component.profile.profilecard.base;

/* JADX INFO: loaded from: classes6.dex */
public final enum ProfileCardStyle extends Enum<ProfileCardStyle> {
    private static final /* synthetic */ ProfileCardStyle[] $VALUES = null;
    public static final ProfileCardStyle NONE = null;
    public static final ProfileCardStyle THREE_DIMEN_ROOM = null;

    private static final /* synthetic */ ProfileCardStyle[] $values() {
        return new ProfileCardStyle[]{NONE, THREE_DIMEN_ROOM};
    }

    static {
        NONE = new ProfileCardStyle("NONE", 0);
        THREE_DIMEN_ROOM = new ProfileCardStyle("THREE_DIMEN_ROOM", 1);
        $VALUES = $values();
    }

    private ProfileCardStyle(String r1, int r2) {
        super(r1, r2);
    }

    public static ProfileCardStyle valueOf(String r1) {
        return (ProfileCardStyle) Enum.valueOf(ProfileCardStyle.class, r1);
    }

    public static ProfileCardStyle[] values() {
        return (ProfileCardStyle[]) $VALUES.clone();
    }
}
