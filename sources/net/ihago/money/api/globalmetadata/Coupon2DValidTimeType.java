package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Coupon2DValidTimeType extends Enum<Coupon2DValidTimeType> implements WireEnum {
    private static final /* synthetic */ Coupon2DValidTimeType[] $VALUES = null;
    public static final ProtoAdapter<Coupon2DValidTimeType> ADAPTER = null;
    public static final Coupon2DValidTimeType Coupon2DValidTimeTypeDays = null;
    public static final Coupon2DValidTimeType Coupon2DValidTimeTypeEndTime = null;
    public static final Coupon2DValidTimeType Coupon2DValidTimeTypeMonths = null;
    public static final Coupon2DValidTimeType Coupon2DValidTimeTypeNone = null;
    public static final Coupon2DValidTimeType Coupon2DValidTimeTypeWeeks = null;
    public static final Coupon2DValidTimeType Coupon2DValidTimeTypeYears = null;
    public static final Coupon2DValidTimeType UNRECOGNIZED = null;
    private final int value;

    static {
        Coupon2DValidTimeType r0 = new Coupon2DValidTimeType("Coupon2DValidTimeTypeNone", 0, 0);
        Coupon2DValidTimeTypeNone = r0;
        Coupon2DValidTimeType r1 = new Coupon2DValidTimeType("Coupon2DValidTimeTypeEndTime", 1, 1);
        Coupon2DValidTimeTypeEndTime = r1;
        Coupon2DValidTimeType r3 = new Coupon2DValidTimeType("Coupon2DValidTimeTypeDays", 2, 2);
        Coupon2DValidTimeTypeDays = r3;
        Coupon2DValidTimeType r5 = new Coupon2DValidTimeType("Coupon2DValidTimeTypeWeeks", 3, 3);
        Coupon2DValidTimeTypeWeeks = r5;
        Coupon2DValidTimeType r7 = new Coupon2DValidTimeType("Coupon2DValidTimeTypeMonths", 4, 4);
        Coupon2DValidTimeTypeMonths = r7;
        Coupon2DValidTimeType r9 = new Coupon2DValidTimeType("Coupon2DValidTimeTypeYears", 5, 5);
        Coupon2DValidTimeTypeYears = r9;
        Coupon2DValidTimeType r11 = new Coupon2DValidTimeType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new Coupon2DValidTimeType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(Coupon2DValidTimeType.class);
    }

    private Coupon2DValidTimeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Coupon2DValidTimeType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return Coupon2DValidTimeTypeYears;
    L18:
        return Coupon2DValidTimeTypeMonths;
    L20:
        return Coupon2DValidTimeTypeWeeks;
    L22:
        return Coupon2DValidTimeTypeDays;
    L24:
        return Coupon2DValidTimeTypeEndTime;
    L26:
        return Coupon2DValidTimeTypeNone;
    }

    public static Coupon2DValidTimeType valueOf(String r1) {
        return (Coupon2DValidTimeType) Enum.valueOf(Coupon2DValidTimeType.class, r1);
    }

    public static Coupon2DValidTimeType[] values() {
        return (Coupon2DValidTimeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
