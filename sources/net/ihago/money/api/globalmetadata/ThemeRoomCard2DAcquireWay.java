package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ThemeRoomCard2DAcquireWay extends Enum<ThemeRoomCard2DAcquireWay> implements WireEnum {
    private static final /* synthetic */ ThemeRoomCard2DAcquireWay[] $VALUES = null;
    public static final ProtoAdapter<ThemeRoomCard2DAcquireWay> ADAPTER = null;
    public static final ThemeRoomCard2DAcquireWay ThemeRoomCard2DAcquireWayCommon = null;
    public static final ThemeRoomCard2DAcquireWay ThemeRoomCard2DAcquireWayNone = null;
    public static final ThemeRoomCard2DAcquireWay ThemeRoomCard2DAcquireWayNormal = null;
    public static final ThemeRoomCard2DAcquireWay UNRECOGNIZED = null;
    private final int value;

    static {
        ThemeRoomCard2DAcquireWay r0 = new ThemeRoomCard2DAcquireWay("ThemeRoomCard2DAcquireWayNone", 0, 0);
        ThemeRoomCard2DAcquireWayNone = r0;
        ThemeRoomCard2DAcquireWay r1 = new ThemeRoomCard2DAcquireWay("ThemeRoomCard2DAcquireWayNormal", 1, 1);
        ThemeRoomCard2DAcquireWayNormal = r1;
        ThemeRoomCard2DAcquireWay r3 = new ThemeRoomCard2DAcquireWay("ThemeRoomCard2DAcquireWayCommon", 2, 2);
        ThemeRoomCard2DAcquireWayCommon = r3;
        ThemeRoomCard2DAcquireWay r5 = new ThemeRoomCard2DAcquireWay("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ThemeRoomCard2DAcquireWay[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ThemeRoomCard2DAcquireWay.class);
    }

    private ThemeRoomCard2DAcquireWay(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ThemeRoomCard2DAcquireWay fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ThemeRoomCard2DAcquireWayCommon;
    L12:
        return ThemeRoomCard2DAcquireWayNormal;
    L14:
        return ThemeRoomCard2DAcquireWayNone;
    }

    public static ThemeRoomCard2DAcquireWay valueOf(String r1) {
        return (ThemeRoomCard2DAcquireWay) Enum.valueOf(ThemeRoomCard2DAcquireWay.class, r1);
    }

    public static ThemeRoomCard2DAcquireWay[] values() {
        return (ThemeRoomCard2DAcquireWay[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
