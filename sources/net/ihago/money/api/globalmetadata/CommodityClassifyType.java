package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CommodityClassifyType extends Enum<CommodityClassifyType> implements WireEnum {
    private static final /* synthetic */ CommodityClassifyType[] $VALUES = null;
    public static final ProtoAdapter<CommodityClassifyType> ADAPTER = null;
    public static final CommodityClassifyType CommodityClassifyType2D = null;
    public static final CommodityClassifyType CommodityClassifyType3D = null;
    public static final CommodityClassifyType CommodityClassifyTypeNone = null;
    public static final CommodityClassifyType UNRECOGNIZED = null;
    private final int value;

    static {
        CommodityClassifyType r0 = new CommodityClassifyType("CommodityClassifyTypeNone", 0, 0);
        CommodityClassifyTypeNone = r0;
        CommodityClassifyType r1 = new CommodityClassifyType("CommodityClassifyType3D", 1, 1);
        CommodityClassifyType3D = r1;
        CommodityClassifyType r3 = new CommodityClassifyType("CommodityClassifyType2D", 2, 2);
        CommodityClassifyType2D = r3;
        CommodityClassifyType r5 = new CommodityClassifyType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new CommodityClassifyType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(CommodityClassifyType.class);
    }

    private CommodityClassifyType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CommodityClassifyType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CommodityClassifyType2D;
    L12:
        return CommodityClassifyType3D;
    L14:
        return CommodityClassifyTypeNone;
    }

    public static CommodityClassifyType valueOf(String r1) {
        return (CommodityClassifyType) Enum.valueOf(CommodityClassifyType.class, r1);
    }

    public static CommodityClassifyType[] values() {
        return (CommodityClassifyType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
