package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoomBgPic2DDisplayType extends Enum<RoomBgPic2DDisplayType> implements WireEnum {
    private static final /* synthetic */ RoomBgPic2DDisplayType[] $VALUES = null;
    public static final ProtoAdapter<RoomBgPic2DDisplayType> ADAPTER = null;
    public static final RoomBgPic2DDisplayType RoomBgPic2DDisplayTypeExtra = null;
    public static final RoomBgPic2DDisplayType RoomBgPic2DDisplayTypeNormal = null;
    public static final RoomBgPic2DDisplayType UNRECOGNIZED = null;
    private final int value;

    static {
        RoomBgPic2DDisplayType r0 = new RoomBgPic2DDisplayType("RoomBgPic2DDisplayTypeNormal", 0, 0);
        RoomBgPic2DDisplayTypeNormal = r0;
        RoomBgPic2DDisplayType r1 = new RoomBgPic2DDisplayType("RoomBgPic2DDisplayTypeExtra", 1, 1);
        RoomBgPic2DDisplayTypeExtra = r1;
        RoomBgPic2DDisplayType r3 = new RoomBgPic2DDisplayType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new RoomBgPic2DDisplayType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomBgPic2DDisplayType.class);
    }

    private RoomBgPic2DDisplayType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomBgPic2DDisplayType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return RoomBgPic2DDisplayTypeExtra;
    L10:
        return RoomBgPic2DDisplayTypeNormal;
    }

    public static RoomBgPic2DDisplayType valueOf(String r1) {
        return (RoomBgPic2DDisplayType) Enum.valueOf(RoomBgPic2DDisplayType.class, r1);
    }

    public static RoomBgPic2DDisplayType[] values() {
        return (RoomBgPic2DDisplayType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
