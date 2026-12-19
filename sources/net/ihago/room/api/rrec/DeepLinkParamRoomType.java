package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum DeepLinkParamRoomType extends Enum<DeepLinkParamRoomType> implements WireEnum {
    private static final /* synthetic */ DeepLinkParamRoomType[] $VALUES = null;
    public static final ProtoAdapter<DeepLinkParamRoomType> ADAPTER = null;
    public static final DeepLinkParamRoomType DEEP_LINK_ROOM_TYPE_JOINMIC = null;
    public static final DeepLinkParamRoomType DEEP_LINK_ROOM_TYPE_PK = null;
    public static final DeepLinkParamRoomType DEEP_LINK_ROOM_TYPE_UNSPECIFIED = null;
    public static final DeepLinkParamRoomType UNRECOGNIZED = null;
    private final int value;

    static {
        DeepLinkParamRoomType r0 = new DeepLinkParamRoomType("DEEP_LINK_ROOM_TYPE_UNSPECIFIED", 0, 0);
        DEEP_LINK_ROOM_TYPE_UNSPECIFIED = r0;
        DeepLinkParamRoomType r1 = new DeepLinkParamRoomType("DEEP_LINK_ROOM_TYPE_PK", 1, 1);
        DEEP_LINK_ROOM_TYPE_PK = r1;
        DeepLinkParamRoomType r3 = new DeepLinkParamRoomType("DEEP_LINK_ROOM_TYPE_JOINMIC", 2, 2);
        DEEP_LINK_ROOM_TYPE_JOINMIC = r3;
        DeepLinkParamRoomType r5 = new DeepLinkParamRoomType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new DeepLinkParamRoomType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(DeepLinkParamRoomType.class);
    }

    private DeepLinkParamRoomType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DeepLinkParamRoomType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return DEEP_LINK_ROOM_TYPE_JOINMIC;
    L12:
        return DEEP_LINK_ROOM_TYPE_PK;
    L14:
        return DEEP_LINK_ROOM_TYPE_UNSPECIFIED;
    }

    public static DeepLinkParamRoomType valueOf(String r1) {
        return (DeepLinkParamRoomType) Enum.valueOf(DeepLinkParamRoomType.class, r1);
    }

    public static DeepLinkParamRoomType[] values() {
        return (DeepLinkParamRoomType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
