package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum RoomShowType extends Enum<RoomShowType> implements WireEnum {
    private static final /* synthetic */ RoomShowType[] $VALUES = null;
    public static final ProtoAdapter<RoomShowType> ADAPTER = null;
    public static final RoomShowType ROOM_SHOW_TYPE_NONE = null;
    public static final RoomShowType RST_CHANNEL_SHOW = null;
    public static final RoomShowType RST_OWN = null;
    public static final RoomShowType UNRECOGNIZED = null;
    private final int value;

    static {
        RoomShowType r0 = new RoomShowType("ROOM_SHOW_TYPE_NONE", 0, 0);
        ROOM_SHOW_TYPE_NONE = r0;
        RoomShowType r1 = new RoomShowType("RST_OWN", 1, 1);
        RST_OWN = r1;
        RoomShowType r3 = new RoomShowType("RST_CHANNEL_SHOW", 2, 2);
        RST_CHANNEL_SHOW = r3;
        RoomShowType r5 = new RoomShowType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RoomShowType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomShowType.class);
    }

    private RoomShowType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomShowType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return RST_CHANNEL_SHOW;
    L12:
        return RST_OWN;
    L14:
        return ROOM_SHOW_TYPE_NONE;
    }

    public static RoomShowType valueOf(String r1) {
        return (RoomShowType) Enum.valueOf(RoomShowType.class, r1);
    }

    public static RoomShowType[] values() {
        return (RoomShowType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
