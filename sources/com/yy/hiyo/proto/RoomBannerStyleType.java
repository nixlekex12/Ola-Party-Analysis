package com.yy.hiyo.proto;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes9.dex */
public final enum RoomBannerStyleType extends Enum<RoomBannerStyleType> implements WireEnum {
    private static final /* synthetic */ RoomBannerStyleType[] $VALUES = null;
    public static final ProtoAdapter<RoomBannerStyleType> ADAPTER = null;
    public static final RoomBannerStyleType ERBST_NONE = null;
    public static final RoomBannerStyleType ERBST_STYLE2 = null;
    public static final RoomBannerStyleType ERBST_STYLE3 = null;
    public static final RoomBannerStyleType UNRECOGNIZED = null;
    private final int value;

    static {
        RoomBannerStyleType r0 = new RoomBannerStyleType("ERBST_NONE", 0, 0);
        ERBST_NONE = r0;
        RoomBannerStyleType r1 = new RoomBannerStyleType("ERBST_STYLE2", 1, 2);
        ERBST_STYLE2 = r1;
        RoomBannerStyleType r3 = new RoomBannerStyleType("ERBST_STYLE3", 2, 3);
        ERBST_STYLE3 = r3;
        RoomBannerStyleType r6 = new RoomBannerStyleType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r6;
        $VALUES = new RoomBannerStyleType[]{r0, r1, r3, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomBannerStyleType.class);
    }

    private RoomBannerStyleType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomBannerStyleType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 2) goto L12;
        if (r1 == 3) goto L10;
        return UNRECOGNIZED;
    L10:
        return ERBST_STYLE3;
    L12:
        return ERBST_STYLE2;
    L14:
        return ERBST_NONE;
    }

    public static RoomBannerStyleType valueOf(String r1) {
        return (RoomBannerStyleType) Enum.valueOf(RoomBannerStyleType.class, r1);
    }

    public static RoomBannerStyleType[] values() {
        return (RoomBannerStyleType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
