package net.ihago.money.api.roomnotify;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoomMsgType extends Enum<RoomMsgType> implements WireEnum {
    private static final /* synthetic */ RoomMsgType[] $VALUES = null;
    public static final ProtoAdapter<RoomMsgType> ADAPTER = null;
    public static final RoomMsgType UNRECOGNIZED = null;
    public static final RoomMsgType kRoomMsgTypeNone = null;
    public static final RoomMsgType kRoomMsgTypeNormal = null;
    private final int value;

    static {
        RoomMsgType r0 = new RoomMsgType("kRoomMsgTypeNone", 0, 0);
        kRoomMsgTypeNone = r0;
        RoomMsgType r1 = new RoomMsgType("kRoomMsgTypeNormal", 1, 1);
        kRoomMsgTypeNormal = r1;
        RoomMsgType r3 = new RoomMsgType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new RoomMsgType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomMsgType.class);
    }

    private RoomMsgType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomMsgType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kRoomMsgTypeNormal;
    L10:
        return kRoomMsgTypeNone;
    }

    public static RoomMsgType valueOf(String r1) {
        return (RoomMsgType) Enum.valueOf(RoomMsgType.class, r1);
    }

    public static RoomMsgType[] values() {
        return (RoomMsgType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
