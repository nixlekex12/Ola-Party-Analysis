package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Coupon2DUseWay extends Enum<Coupon2DUseWay> implements WireEnum {
    private static final /* synthetic */ Coupon2DUseWay[] $VALUES = null;
    public static final ProtoAdapter<Coupon2DUseWay> ADAPTER = null;
    public static final Coupon2DUseWay Coupon2DUseWayNone = null;
    public static final Coupon2DUseWay Coupon2DUseWayRecharge = null;
    public static final Coupon2DUseWay UNRECOGNIZED = null;
    private final int value;

    static {
        Coupon2DUseWay r0 = new Coupon2DUseWay("Coupon2DUseWayNone", 0, 0);
        Coupon2DUseWayNone = r0;
        Coupon2DUseWay r1 = new Coupon2DUseWay("Coupon2DUseWayRecharge", 1, 8);
        Coupon2DUseWayRecharge = r1;
        Coupon2DUseWay r3 = new Coupon2DUseWay("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new Coupon2DUseWay[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(Coupon2DUseWay.class);
    }

    private Coupon2DUseWay(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Coupon2DUseWay fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 8) goto L8;
        return UNRECOGNIZED;
    L8:
        return Coupon2DUseWayRecharge;
    L10:
        return Coupon2DUseWayNone;
    }

    public static Coupon2DUseWay valueOf(String r1) {
        return (Coupon2DUseWay) Enum.valueOf(Coupon2DUseWay.class, r1);
    }

    public static Coupon2DUseWay[] values() {
        return (Coupon2DUseWay[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
