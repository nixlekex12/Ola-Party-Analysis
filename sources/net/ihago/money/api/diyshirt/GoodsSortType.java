package net.ihago.money.api.diyshirt;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GoodsSortType extends Enum<GoodsSortType> implements WireEnum {
    private static final /* synthetic */ GoodsSortType[] $VALUES = null;
    public static final ProtoAdapter<GoodsSortType> ADAPTER = null;
    public static final GoodsSortType GoodsSortTypeNone = null;
    public static final GoodsSortType UNRECOGNIZED = null;
    public static final GoodsSortType kBySales = null;
    public static final GoodsSortType kByTime = null;
    private final int value;

    static {
        GoodsSortType r0 = new GoodsSortType("GoodsSortTypeNone", 0, 0);
        GoodsSortTypeNone = r0;
        GoodsSortType r1 = new GoodsSortType("kBySales", 1, 1);
        kBySales = r1;
        GoodsSortType r3 = new GoodsSortType("kByTime", 2, 2);
        kByTime = r3;
        GoodsSortType r5 = new GoodsSortType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GoodsSortType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GoodsSortType.class);
    }

    private GoodsSortType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GoodsSortType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kByTime;
    L12:
        return kBySales;
    L14:
        return GoodsSortTypeNone;
    }

    public static GoodsSortType valueOf(String r1) {
        return (GoodsSortType) Enum.valueOf(GoodsSortType.class, r1);
    }

    public static GoodsSortType[] values() {
        return (GoodsSortType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
