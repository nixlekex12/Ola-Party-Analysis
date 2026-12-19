package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Coupon2DType extends Enum<Coupon2DType> implements WireEnum {
    private static final /* synthetic */ Coupon2DType[] $VALUES = null;
    public static final ProtoAdapter<Coupon2DType> ADAPTER = null;
    public static final Coupon2DType Coupon2DTypeCash = null;
    public static final Coupon2DType Coupon2DTypeDeduct = null;
    public static final Coupon2DType Coupon2DTypeDiscount = null;
    public static final Coupon2DType Coupon2DTypeNone = null;
    public static final Coupon2DType UNRECOGNIZED = null;
    private final int value;

    static {
        Coupon2DType r0 = new Coupon2DType("Coupon2DTypeNone", 0, 0);
        Coupon2DTypeNone = r0;
        Coupon2DType r1 = new Coupon2DType("Coupon2DTypeCash", 1, 1);
        Coupon2DTypeCash = r1;
        Coupon2DType r3 = new Coupon2DType("Coupon2DTypeDeduct", 2, 2);
        Coupon2DTypeDeduct = r3;
        Coupon2DType r5 = new Coupon2DType("Coupon2DTypeDiscount", 3, 3);
        Coupon2DTypeDiscount = r5;
        Coupon2DType r7 = new Coupon2DType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new Coupon2DType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(Coupon2DType.class);
    }

    private Coupon2DType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Coupon2DType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return Coupon2DTypeDiscount;
    L14:
        return Coupon2DTypeDeduct;
    L16:
        return Coupon2DTypeCash;
    L18:
        return Coupon2DTypeNone;
    }

    public static Coupon2DType valueOf(String r1) {
        return (Coupon2DType) Enum.valueOf(Coupon2DType.class, r1);
    }

    public static Coupon2DType[] values() {
        return (Coupon2DType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
