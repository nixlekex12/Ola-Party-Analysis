package net.matrix.advert.api.admin;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CacheTimingType extends Enum<CacheTimingType> implements WireEnum {
    private static final /* synthetic */ CacheTimingType[] $VALUES = null;
    public static final ProtoAdapter<CacheTimingType> ADAPTER = null;
    public static final CacheTimingType CacheTimingTypeEnterRoom = null;
    public static final CacheTimingType CacheTimingTypeNone = null;
    public static final CacheTimingType CacheTimingTypeOpenApp = null;
    public static final CacheTimingType CacheTimingTypeOpenGame = null;
    public static final CacheTimingType UNRECOGNIZED = null;
    private final int value;

    static {
        CacheTimingType r0 = new CacheTimingType("CacheTimingTypeNone", 0, 0);
        CacheTimingTypeNone = r0;
        CacheTimingType r1 = new CacheTimingType("CacheTimingTypeOpenApp", 1, 1);
        CacheTimingTypeOpenApp = r1;
        CacheTimingType r3 = new CacheTimingType("CacheTimingTypeEnterRoom", 2, 2);
        CacheTimingTypeEnterRoom = r3;
        CacheTimingType r5 = new CacheTimingType("CacheTimingTypeOpenGame", 3, 3);
        CacheTimingTypeOpenGame = r5;
        CacheTimingType r7 = new CacheTimingType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new CacheTimingType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(CacheTimingType.class);
    }

    private CacheTimingType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CacheTimingType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return CacheTimingTypeOpenGame;
    L14:
        return CacheTimingTypeEnterRoom;
    L16:
        return CacheTimingTypeOpenApp;
    L18:
        return CacheTimingTypeNone;
    }

    public static CacheTimingType valueOf(String r1) {
        return (CacheTimingType) Enum.valueOf(CacheTimingType.class, r1);
    }

    public static CacheTimingType[] values() {
        return (CacheTimingType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
