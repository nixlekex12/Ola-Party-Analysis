package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MallCouponType extends Enum<MallCouponType> implements WireEnum {
    private static final /* synthetic */ MallCouponType[] $VALUES = null;
    public static final ProtoAdapter<MallCouponType> ADAPTER = null;
    public static final MallCouponType MallCouponTypeDeduct = null;
    public static final MallCouponType MallCouponTypeDiscount = null;
    public static final MallCouponType MallCouponTypeNone = null;
    public static final MallCouponType UNRECOGNIZED = null;
    private final int value;

    static {
        MallCouponType r0 = new MallCouponType("MallCouponTypeNone", 0, 0);
        MallCouponTypeNone = r0;
        MallCouponType r1 = new MallCouponType("MallCouponTypeDeduct", 1, 1);
        MallCouponTypeDeduct = r1;
        MallCouponType r3 = new MallCouponType("MallCouponTypeDiscount", 2, 3);
        MallCouponTypeDiscount = r3;
        MallCouponType r5 = new MallCouponType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MallCouponType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MallCouponType.class);
    }

    private MallCouponType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MallCouponType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 3) goto L10;
        return UNRECOGNIZED;
    L10:
        return MallCouponTypeDiscount;
    L12:
        return MallCouponTypeDeduct;
    L14:
        return MallCouponTypeNone;
    }

    public static MallCouponType valueOf(String r1) {
        return (MallCouponType) Enum.valueOf(MallCouponType.class, r1);
    }

    public static MallCouponType[] values() {
        return (MallCouponType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
