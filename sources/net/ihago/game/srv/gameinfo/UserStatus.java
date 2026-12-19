package net.ihago.game.srv.gameinfo;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum UserStatus extends Enum<UserStatus> implements WireEnum {
    private static final /* synthetic */ UserStatus[] $VALUES = null;
    public static final ProtoAdapter<UserStatus> ADAPTER = null;
    public static final UserStatus EUS_IN_GAME = null;
    public static final UserStatus EUS_IN_ROOM = null;
    public static final UserStatus EUS_NONE = null;
    public static final UserStatus EUS_OFFLINE = null;
    public static final UserStatus EUS_ONLINE = null;
    public static final UserStatus UNRECOGNIZED = null;
    private final int value;

    static {
        UserStatus r0 = new UserStatus("EUS_NONE", 0, 0);
        EUS_NONE = r0;
        UserStatus r1 = new UserStatus("EUS_OFFLINE", 1, 1);
        EUS_OFFLINE = r1;
        UserStatus r3 = new UserStatus("EUS_ONLINE", 2, 2);
        EUS_ONLINE = r3;
        UserStatus r5 = new UserStatus("EUS_IN_ROOM", 3, 3);
        EUS_IN_ROOM = r5;
        UserStatus r7 = new UserStatus("EUS_IN_GAME", 4, 4);
        EUS_IN_GAME = r7;
        UserStatus r9 = new UserStatus("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new UserStatus[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(UserStatus.class);
    }

    private UserStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UserStatus fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return EUS_IN_GAME;
    L16:
        return EUS_IN_ROOM;
    L18:
        return EUS_ONLINE;
    L20:
        return EUS_OFFLINE;
    L22:
        return EUS_NONE;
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
