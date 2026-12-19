package net.ihago.act.api.returnusers;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum UserType extends Enum<UserType> implements WireEnum {
    private static final /* synthetic */ UserType[] $VALUES = null;
    public static final ProtoAdapter<UserType> ADAPTER = null;
    public static final UserType UNRECOGNIZED = null;
    public static final UserType kUserTypeChannel = null;
    public static final UserType kUserTypeGame = null;
    public static final UserType kUserTypeNoBehavior = null;
    private final int value;

    static {
        UserType r0 = new UserType("kUserTypeNoBehavior", 0, 0);
        kUserTypeNoBehavior = r0;
        UserType r1 = new UserType("kUserTypeGame", 1, 1);
        kUserTypeGame = r1;
        UserType r3 = new UserType("kUserTypeChannel", 2, 2);
        kUserTypeChannel = r3;
        UserType r5 = new UserType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new UserType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(UserType.class);
    }

    private UserType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UserType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kUserTypeChannel;
    L12:
        return kUserTypeGame;
    L14:
        return kUserTypeNoBehavior;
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
