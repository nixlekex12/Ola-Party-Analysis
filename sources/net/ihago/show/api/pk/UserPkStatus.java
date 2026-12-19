package net.ihago.show.api.pk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum UserPkStatus extends Enum<UserPkStatus> implements WireEnum {
    private static final /* synthetic */ UserPkStatus[] $VALUES = null;
    public static final ProtoAdapter<UserPkStatus> ADAPTER = null;
    public static final UserPkStatus UNRECOGNIZED = null;
    public static final UserPkStatus USER_PKSTATUS_INVITED = null;
    public static final UserPkStatus USER_PKSTATUS_INVITING = null;
    public static final UserPkStatus USER_PKSTATUS_NONE = null;
    public static final UserPkStatus USER_PKSTATUS_PKING = null;
    private final int value;

    static {
        UserPkStatus r0 = new UserPkStatus("USER_PKSTATUS_NONE", 0, 0);
        USER_PKSTATUS_NONE = r0;
        UserPkStatus r1 = new UserPkStatus("USER_PKSTATUS_INVITING", 1, 1);
        USER_PKSTATUS_INVITING = r1;
        UserPkStatus r3 = new UserPkStatus("USER_PKSTATUS_INVITED", 2, 2);
        USER_PKSTATUS_INVITED = r3;
        UserPkStatus r5 = new UserPkStatus("USER_PKSTATUS_PKING", 3, 3);
        USER_PKSTATUS_PKING = r5;
        UserPkStatus r7 = new UserPkStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new UserPkStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(UserPkStatus.class);
    }

    private UserPkStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UserPkStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return USER_PKSTATUS_PKING;
    L14:
        return USER_PKSTATUS_INVITED;
    L16:
        return USER_PKSTATUS_INVITING;
    L18:
        return USER_PKSTATUS_NONE;
    }

    public static UserPkStatus valueOf(String r1) {
        return (UserPkStatus) Enum.valueOf(UserPkStatus.class, r1);
    }

    public static UserPkStatus[] values() {
        return (UserPkStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
