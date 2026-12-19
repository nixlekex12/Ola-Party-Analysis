package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoomType extends Enum<RoomType> implements WireEnum {
    private static final /* synthetic */ RoomType[] $VALUES = null;
    public static final ProtoAdapter<RoomType> ADAPTER = null;
    public static final RoomType ROOM_TYPE_CHAT = null;
    public static final RoomType ROOM_TYPE_DATE = null;
    public static final RoomType ROOM_TYPE_GAME = null;
    public static final RoomType ROOM_TYPE_KTV = null;
    public static final RoomType ROOM_TYPE_OTHER = null;
    public static final RoomType ROOM_TYPE_RADIO = null;
    public static final RoomType ROOM_TYPE_VIDEO = null;
    public static final RoomType UNRECOGNIZED = null;
    private final int value;

    static {
        RoomType r0 = new RoomType("ROOM_TYPE_OTHER", 0, 0);
        ROOM_TYPE_OTHER = r0;
        RoomType r1 = new RoomType("ROOM_TYPE_CHAT", 1, 1);
        ROOM_TYPE_CHAT = r1;
        RoomType r3 = new RoomType("ROOM_TYPE_VIDEO", 2, 2);
        ROOM_TYPE_VIDEO = r3;
        RoomType r5 = new RoomType("ROOM_TYPE_DATE", 3, 3);
        ROOM_TYPE_DATE = r5;
        RoomType r7 = new RoomType("ROOM_TYPE_GAME", 4, 4);
        ROOM_TYPE_GAME = r7;
        RoomType r9 = new RoomType("ROOM_TYPE_KTV", 5, 5);
        ROOM_TYPE_KTV = r9;
        RoomType r11 = new RoomType("ROOM_TYPE_RADIO", 6, 6);
        ROOM_TYPE_RADIO = r11;
        RoomType r13 = new RoomType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new RoomType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomType.class);
    }

    private RoomType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomType fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return ROOM_TYPE_RADIO;
    L8:
        return ROOM_TYPE_KTV;
    L10:
        return ROOM_TYPE_GAME;
    L12:
        return ROOM_TYPE_DATE;
    L14:
        return ROOM_TYPE_VIDEO;
    L16:
        return ROOM_TYPE_CHAT;
    L18:
        return ROOM_TYPE_OTHER;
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
