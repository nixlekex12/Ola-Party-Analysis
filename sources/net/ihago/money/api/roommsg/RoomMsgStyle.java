package net.ihago.money.api.roommsg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoomMsgStyle extends Enum<RoomMsgStyle> implements WireEnum {
    private static final /* synthetic */ RoomMsgStyle[] $VALUES = null;
    public static final ProtoAdapter<RoomMsgStyle> ADAPTER = null;
    public static final RoomMsgStyle UNRECOGNIZED = null;
    public static final RoomMsgStyle kRoomMsgStyleBody = null;
    public static final RoomMsgStyle kRoomMsgStyleBottom = null;
    public static final RoomMsgStyle kRoomMsgStyleNone = null;
    public static final RoomMsgStyle kRoomMsgStyleNormal = null;
    private final int value;

    static {
        RoomMsgStyle r0 = new RoomMsgStyle("kRoomMsgStyleNone", 0, 0);
        kRoomMsgStyleNone = r0;
        RoomMsgStyle r1 = new RoomMsgStyle("kRoomMsgStyleNormal", 1, 1);
        kRoomMsgStyleNormal = r1;
        RoomMsgStyle r3 = new RoomMsgStyle("kRoomMsgStyleBottom", 2, 2);
        kRoomMsgStyleBottom = r3;
        RoomMsgStyle r5 = new RoomMsgStyle("kRoomMsgStyleBody", 3, 3);
        kRoomMsgStyleBody = r5;
        RoomMsgStyle r7 = new RoomMsgStyle("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new RoomMsgStyle[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomMsgStyle.class);
    }

    private RoomMsgStyle(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomMsgStyle fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kRoomMsgStyleBody;
    L14:
        return kRoomMsgStyleBottom;
    L16:
        return kRoomMsgStyleNormal;
    L18:
        return kRoomMsgStyleNone;
    }

    public static RoomMsgStyle valueOf(String r1) {
        return (RoomMsgStyle) Enum.valueOf(RoomMsgStyle.class, r1);
    }

    public static RoomMsgStyle[] values() {
        return (RoomMsgStyle[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
