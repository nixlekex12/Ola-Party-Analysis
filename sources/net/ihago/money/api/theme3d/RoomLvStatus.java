package net.ihago.money.api.theme3d;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoomLvStatus extends Enum<RoomLvStatus> implements WireEnum {
    private static final /* synthetic */ RoomLvStatus[] $VALUES = null;
    public static final ProtoAdapter<RoomLvStatus> ADAPTER = null;
    public static final RoomLvStatus ROOM_LV_STATUS_DOING = null;
    public static final RoomLvStatus ROOM_LV_STATUS_FINISH = null;
    public static final RoomLvStatus ROOM_LV_STATUS_NONE = null;
    public static final RoomLvStatus ROOM_LV_STATUS_NOT_START = null;
    public static final RoomLvStatus UNRECOGNIZED = null;
    private final int value;

    static {
        RoomLvStatus r0 = new RoomLvStatus("ROOM_LV_STATUS_NONE", 0, 0);
        ROOM_LV_STATUS_NONE = r0;
        RoomLvStatus r1 = new RoomLvStatus("ROOM_LV_STATUS_NOT_START", 1, 1);
        ROOM_LV_STATUS_NOT_START = r1;
        RoomLvStatus r3 = new RoomLvStatus("ROOM_LV_STATUS_DOING", 2, 2);
        ROOM_LV_STATUS_DOING = r3;
        RoomLvStatus r5 = new RoomLvStatus("ROOM_LV_STATUS_FINISH", 3, 3);
        ROOM_LV_STATUS_FINISH = r5;
        RoomLvStatus r7 = new RoomLvStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new RoomLvStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomLvStatus.class);
    }

    private RoomLvStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomLvStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ROOM_LV_STATUS_FINISH;
    L14:
        return ROOM_LV_STATUS_DOING;
    L16:
        return ROOM_LV_STATUS_NOT_START;
    L18:
        return ROOM_LV_STATUS_NONE;
    }

    public static RoomLvStatus valueOf(String r1) {
        return (RoomLvStatus) Enum.valueOf(RoomLvStatus.class, r1);
    }

    public static RoomLvStatus[] values() {
        return (RoomLvStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
