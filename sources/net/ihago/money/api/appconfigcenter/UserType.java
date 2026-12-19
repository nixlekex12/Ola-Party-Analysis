package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum UserType extends Enum<UserType> implements WireEnum {
    private static final /* synthetic */ UserType[] $VALUES = null;
    public static final ProtoAdapter<UserType> ADAPTER = null;
    public static final UserType UNRECOGNIZED = null;
    public static final UserType UserTypeAll = null;
    public static final UserType UserTypeNotRecharge = null;
    public static final UserType UserTypeRecharged = null;
    public static final UserType UserTypeRegisterBeyond7Days = null;
    public static final UserType UserTypeRegisterIn7Days = null;
    private final int value;

    static {
        UserType r0 = new UserType("UserTypeAll", 0, 0);
        UserTypeAll = r0;
        UserType r1 = new UserType("UserTypeRegisterIn7Days", 1, 1);
        UserTypeRegisterIn7Days = r1;
        UserType r3 = new UserType("UserTypeRegisterBeyond7Days", 2, 2);
        UserTypeRegisterBeyond7Days = r3;
        UserType r5 = new UserType("UserTypeRecharged", 3, 3);
        UserTypeRecharged = r5;
        UserType r7 = new UserType("UserTypeNotRecharge", 4, 4);
        UserTypeNotRecharge = r7;
        UserType r9 = new UserType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new UserType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(UserType.class);
    }

    private UserType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UserType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return UserTypeNotRecharge;
    L16:
        return UserTypeRecharged;
    L18:
        return UserTypeRegisterBeyond7Days;
    L20:
        return UserTypeRegisterIn7Days;
    L22:
        return UserTypeAll;
    }

    public static UserType valueOf(String r1) {
        return (UserType) Enum.valueOf(UserType.class, r1);
    }

    public static UserType[] values() {
        return (UserType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
