package net.ihago.money.api.privilegemall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EGoodsType extends Enum<EGoodsType> implements WireEnum {
    private static final /* synthetic */ EGoodsType[] $VALUES = null;
    public static final ProtoAdapter<EGoodsType> ADAPTER = null;
    public static final EGoodsType EGoodsTypeBigEmoji = null;
    public static final EGoodsType EGoodsTypeHeadIcon = null;
    public static final EGoodsType EGoodsTypeInshow = null;
    public static final EGoodsType EGoodsTypeMask = null;
    public static final EGoodsType EGoodsTypeMedal = null;
    public static final EGoodsType EGoodsTypeNone = null;
    public static final EGoodsType EGoodsTypeRoomBgPic = null;
    public static final EGoodsType UNRECOGNIZED = null;
    private final int value;

    static {
        EGoodsType r0 = new EGoodsType("EGoodsTypeNone", 0, 0);
        EGoodsTypeNone = r0;
        EGoodsType r1 = new EGoodsType("EGoodsTypeHeadIcon", 1, 1);
        EGoodsTypeHeadIcon = r1;
        EGoodsType r3 = new EGoodsType("EGoodsTypeMedal", 2, 2);
        EGoodsTypeMedal = r3;
        EGoodsType r5 = new EGoodsType("EGoodsTypeInshow", 3, 3);
        EGoodsTypeInshow = r5;
        EGoodsType r7 = new EGoodsType("EGoodsTypeRoomBgPic", 4, 9);
        EGoodsTypeRoomBgPic = r7;
        EGoodsType r9 = new EGoodsType("EGoodsTypeBigEmoji", 5, 10);
        EGoodsTypeBigEmoji = r9;
        EGoodsType r11 = new EGoodsType("EGoodsTypeMask", 6, 13);
        EGoodsTypeMask = r11;
        EGoodsType r13 = new EGoodsType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new EGoodsType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(EGoodsType.class);
    }

    private EGoodsType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EGoodsType fromValue(int r1) {
        if (r1 == 0) goto L30;
        if (r1 == 1) goto L28;
        if (r1 == 2) goto L26;
        if (r1 == 3) goto L24;
        if (r1 == 9) goto L22;
        if (r1 == 10) goto L20;
        if (r1 == 13) goto L18;
        return UNRECOGNIZED;
    L18:
        return EGoodsTypeMask;
    L20:
        return EGoodsTypeBigEmoji;
    L22:
        return EGoodsTypeRoomBgPic;
    L24:
        return EGoodsTypeInshow;
    L26:
        return EGoodsTypeMedal;
    L28:
        return EGoodsTypeHeadIcon;
    L30:
        return EGoodsTypeNone;
    }

    public static EGoodsType valueOf(String r1) {
        return (EGoodsType) Enum.valueOf(EGoodsType.class, r1);
    }

    public static EGoodsType[] values() {
        return (EGoodsType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
