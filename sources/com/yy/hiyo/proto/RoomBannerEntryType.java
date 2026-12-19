package com.yy.hiyo.proto;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes9.dex */
public final enum RoomBannerEntryType extends Enum<RoomBannerEntryType> implements WireEnum {
    private static final /* synthetic */ RoomBannerEntryType[] $VALUES = null;
    public static final ProtoAdapter<RoomBannerEntryType> ADAPTER = null;
    public static final RoomBannerEntryType ERBET_ACTIVITY_TAB = null;
    public static final RoomBannerEntryType ERBET_NONE = null;
    public static final RoomBannerEntryType ERBET_USER_HOLD_ACTIVITY = null;
    public static final RoomBannerEntryType UNRECOGNIZED = null;
    private final int value;

    static {
        RoomBannerEntryType r0 = new RoomBannerEntryType("ERBET_NONE", 0, 0);
        ERBET_NONE = r0;
        RoomBannerEntryType r1 = new RoomBannerEntryType("ERBET_USER_HOLD_ACTIVITY", 1, 1);
        ERBET_USER_HOLD_ACTIVITY = r1;
        RoomBannerEntryType r3 = new RoomBannerEntryType("ERBET_ACTIVITY_TAB", 2, 2);
        ERBET_ACTIVITY_TAB = r3;
        RoomBannerEntryType r5 = new RoomBannerEntryType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RoomBannerEntryType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomBannerEntryType.class);
    }

    private RoomBannerEntryType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomBannerEntryType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ERBET_ACTIVITY_TAB;
    L12:
        return ERBET_USER_HOLD_ACTIVITY;
    L14:
        return ERBET_NONE;
    }

    public static RoomBannerEntryType valueOf(String r1) {
        return (RoomBannerEntryType) Enum.valueOf(RoomBannerEntryType.class, r1);
    }

    public static RoomBannerEntryType[] values() {
        return (RoomBannerEntryType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
