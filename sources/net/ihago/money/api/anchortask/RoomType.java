package net.ihago.money.api.anchortask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoomType extends Enum<RoomType> implements WireEnum {
    private static final /* synthetic */ RoomType[] $VALUES = null;
    public static final ProtoAdapter<RoomType> ADAPTER = null;
    public static final RoomType UNRECOGNIZED = null;
    public static final RoomType kTypeMultipleRoom = null;
    public static final RoomType kTypeSingleRoom = null;
    private final int value;

    static {
        RoomType r0 = new RoomType("kTypeSingleRoom", 0, 0);
        kTypeSingleRoom = r0;
        RoomType r1 = new RoomType("kTypeMultipleRoom", 1, 1);
        kTypeMultipleRoom = r1;
        RoomType r3 = new RoomType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new RoomType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomType.class);
    }

    private RoomType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kTypeMultipleRoom;
    L10:
        return kTypeSingleRoom;
    }

    public static RoomType valueOf(String r1) {
        return (RoomType) Enum.valueOf(RoomType.class, r1);
    }

    public static RoomType[] values() {
        return (RoomType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
