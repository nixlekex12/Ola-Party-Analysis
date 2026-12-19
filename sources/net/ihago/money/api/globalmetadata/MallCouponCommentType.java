package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MallCouponCommentType extends Enum<MallCouponCommentType> implements WireEnum {
    private static final /* synthetic */ MallCouponCommentType[] $VALUES = null;
    public static final ProtoAdapter<MallCouponCommentType> ADAPTER = null;
    public static final MallCouponCommentType MallCouponCommentTypeAmountLimited = null;
    public static final MallCouponCommentType MallCouponCommentTypeAmountUnlimited = null;
    public static final MallCouponCommentType MallCouponCommentTypeCategoryLimited = null;
    public static final MallCouponCommentType MallCouponCommentTypeCommodityLimited = null;
    public static final MallCouponCommentType MallCouponCommentTypeCustom = null;
    public static final MallCouponCommentType MallCouponCommentTypeNone = null;
    public static final MallCouponCommentType UNRECOGNIZED = null;
    private final int value;

    static {
        MallCouponCommentType r0 = new MallCouponCommentType("MallCouponCommentTypeNone", 0, 0);
        MallCouponCommentTypeNone = r0;
        MallCouponCommentType r1 = new MallCouponCommentType("MallCouponCommentTypeAmountUnlimited", 1, 1);
        MallCouponCommentTypeAmountUnlimited = r1;
        MallCouponCommentType r3 = new MallCouponCommentType("MallCouponCommentTypeAmountLimited", 2, 2);
        MallCouponCommentTypeAmountLimited = r3;
        MallCouponCommentType r5 = new MallCouponCommentType("MallCouponCommentTypeCategoryLimited", 3, 3);
        MallCouponCommentTypeCategoryLimited = r5;
        MallCouponCommentType r7 = new MallCouponCommentType("MallCouponCommentTypeCommodityLimited", 4, 4);
        MallCouponCommentTypeCommodityLimited = r7;
        MallCouponCommentType r9 = new MallCouponCommentType("MallCouponCommentTypeCustom", 5, 5);
        MallCouponCommentTypeCustom = r9;
        MallCouponCommentType r11 = new MallCouponCommentType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new MallCouponCommentType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(MallCouponCommentType.class);
    }

    private MallCouponCommentType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MallCouponCommentType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return MallCouponCommentTypeCustom;
    L18:
        return MallCouponCommentTypeCommodityLimited;
    L20:
        return MallCouponCommentTypeCategoryLimited;
    L22:
        return MallCouponCommentTypeAmountLimited;
    L24:
        return MallCouponCommentTypeAmountUnlimited;
    L26:
        return MallCouponCommentTypeNone;
    }

    public static MallCouponCommentType valueOf(String r1) {
        return (MallCouponCommentType) Enum.valueOf(MallCouponCommentType.class, r1);
    }

    public static MallCouponCommentType[] values() {
        return (MallCouponCommentType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
