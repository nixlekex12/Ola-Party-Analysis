package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum UserRoleType extends Enum<UserRoleType> implements WireEnum {
    private static final /* synthetic */ UserRoleType[] $VALUES = null;
    public static final ProtoAdapter<UserRoleType> ADAPTER = null;
    public static final UserRoleType UNRECOGNIZED = null;
    public static final UserRoleType USER_ROLE_TYPE_EDITOR = null;
    public static final UserRoleType USER_ROLE_TYPE_MUSICIAN = null;
    public static final UserRoleType USER_ROLE_TYPE_NONE = null;
    public static final UserRoleType USER_ROLE_TYPE_OFFICIAL = null;
    public static final UserRoleType USER_ROLE_TYPE_OPERATOR = null;
    public static final UserRoleType USER_ROLE_TYPE_POSTOWNER = null;
    public static final UserRoleType USER_ROLE_TYPE_TAG_CREATOR = null;
    private final int value;

    static {
        UserRoleType r0 = new UserRoleType("USER_ROLE_TYPE_NONE", 0, 0);
        USER_ROLE_TYPE_NONE = r0;
        UserRoleType r1 = new UserRoleType("USER_ROLE_TYPE_OFFICIAL", 1, 1);
        USER_ROLE_TYPE_OFFICIAL = r1;
        UserRoleType r3 = new UserRoleType("USER_ROLE_TYPE_OPERATOR", 2, 2);
        USER_ROLE_TYPE_OPERATOR = r3;
        UserRoleType r5 = new UserRoleType("USER_ROLE_TYPE_POSTOWNER", 3, 3);
        USER_ROLE_TYPE_POSTOWNER = r5;
        UserRoleType r7 = new UserRoleType("USER_ROLE_TYPE_EDITOR", 4, 4);
        USER_ROLE_TYPE_EDITOR = r7;
        UserRoleType r9 = new UserRoleType("USER_ROLE_TYPE_MUSICIAN", 5, 5);
        USER_ROLE_TYPE_MUSICIAN = r9;
        UserRoleType r11 = new UserRoleType("USER_ROLE_TYPE_TAG_CREATOR", 6, 6);
        USER_ROLE_TYPE_TAG_CREATOR = r11;
        UserRoleType r13 = new UserRoleType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new UserRoleType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(UserRoleType.class);
    }

    private UserRoleType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UserRoleType fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return USER_ROLE_TYPE_TAG_CREATOR;
    L8:
        return USER_ROLE_TYPE_MUSICIAN;
    L10:
        return USER_ROLE_TYPE_EDITOR;
    L12:
        return USER_ROLE_TYPE_POSTOWNER;
    L14:
        return USER_ROLE_TYPE_OPERATOR;
    L16:
        return USER_ROLE_TYPE_OFFICIAL;
    L18:
        return USER_ROLE_TYPE_NONE;
    }

    public static UserRoleType valueOf(String r1) {
        return (UserRoleType) Enum.valueOf(UserRoleType.class, r1);
    }

    public static UserRoleType[] values() {
        return (UserRoleType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
