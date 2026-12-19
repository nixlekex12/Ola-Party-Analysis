package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoomBgPicTag extends Enum<RoomBgPicTag> implements WireEnum {
    private static final /* synthetic */ RoomBgPicTag[] $VALUES = null;
    public static final ProtoAdapter<RoomBgPicTag> ADAPTER = null;
    public static final RoomBgPicTag TagNone = null;
    public static final RoomBgPicTag TagRoomLevel = null;
    public static final RoomBgPicTag UNRECOGNIZED = null;
    private final int value;

    static {
        RoomBgPicTag r0 = new RoomBgPicTag("TagNone", 0, 0);
        TagNone = r0;
        RoomBgPicTag r1 = new RoomBgPicTag("TagRoomLevel", 1, 1);
        TagRoomLevel = r1;
        RoomBgPicTag r3 = new RoomBgPicTag("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new RoomBgPicTag[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomBgPicTag.class);
    }

    private RoomBgPicTag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomBgPicTag fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return TagRoomLevel;
    L10:
        return TagNone;
    }

    public static RoomBgPicTag valueOf(String r1) {
        return (RoomBgPicTag) Enum.valueOf(RoomBgPicTag.class, r1);
    }

    public static RoomBgPicTag[] values() {
        return (RoomBgPicTag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
