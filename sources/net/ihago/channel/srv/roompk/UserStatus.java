package net.ihago.channel.srv.roompk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum UserStatus extends Enum<UserStatus> implements WireEnum {
    private static final /* synthetic */ UserStatus[] $VALUES = null;
    public static final ProtoAdapter<UserStatus> ADAPTER = null;
    public static final UserStatus UNRECOGNIZED = null;
    public static final UserStatus US_CAN_INVITE = null;
    public static final UserStatus US_IN_PKING = null;
    public static final UserStatus US_IS_NOT_CHAT = null;
    public static final UserStatus US_IS_NOT_IN_CHANNEL = null;
    public static final UserStatus US_IS_NOT_MASTER = null;
    public static final UserStatus US_NONE = null;
    private final int value;

    static {
        UserStatus r0 = new UserStatus("US_NONE", 0, 0);
        US_NONE = r0;
        UserStatus r1 = new UserStatus("US_CAN_INVITE", 1, 1);
        US_CAN_INVITE = r1;
        UserStatus r3 = new UserStatus("US_IS_NOT_MASTER", 2, 2);
        US_IS_NOT_MASTER = r3;
        UserStatus r5 = new UserStatus("US_IS_NOT_CHAT", 3, 3);
        US_IS_NOT_CHAT = r5;
        UserStatus r7 = new UserStatus("US_IN_PKING", 4, 4);
        US_IN_PKING = r7;
        UserStatus r9 = new UserStatus("US_IS_NOT_IN_CHANNEL", 5, 5);
        US_IS_NOT_IN_CHANNEL = r9;
        UserStatus r11 = new UserStatus("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new UserStatus[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(UserStatus.class);
    }

    private UserStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UserStatus fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return US_IS_NOT_IN_CHANNEL;
    L18:
        return US_IN_PKING;
    L20:
        return US_IS_NOT_CHAT;
    L22:
        return US_IS_NOT_MASTER;
    L24:
        return US_CAN_INVITE;
    L26:
        return US_NONE;
    }

    public static UserStatus valueOf(String r1) {
        return (UserStatus) Enum.valueOf(UserStatus.class, r1);
    }

    public static UserStatus[] values() {
        return (UserStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
