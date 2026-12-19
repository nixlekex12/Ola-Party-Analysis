package net.ihago.money.api.anchortask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RateType extends Enum<RateType> implements WireEnum {
    private static final /* synthetic */ RateType[] $VALUES = null;
    public static final ProtoAdapter<RateType> ADAPTER = null;
    public static final RateType UNRECOGNIZED = null;
    public static final RateType kTypeMultipleChest = null;
    public static final RateType kTypeMultipleHeart = null;
    public static final RateType kTypeSingleChest = null;
    public static final RateType kTypeSingleHeart = null;
    private final int value;

    static {
        RateType r0 = new RateType("kTypeMultipleHeart", 0, 0);
        kTypeMultipleHeart = r0;
        RateType r1 = new RateType("kTypeMultipleChest", 1, 1);
        kTypeMultipleChest = r1;
        RateType r3 = new RateType("kTypeSingleHeart", 2, 2);
        kTypeSingleHeart = r3;
        RateType r5 = new RateType("kTypeSingleChest", 3, 3);
        kTypeSingleChest = r5;
        RateType r7 = new RateType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new RateType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(RateType.class);
    }

    private RateType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RateType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kTypeSingleChest;
    L14:
        return kTypeSingleHeart;
    L16:
        return kTypeMultipleChest;
    L18:
        return kTypeMultipleHeart;
    }

    public static RateType valueOf(String r1) {
        return (RateType) Enum.valueOf(RateType.class, r1);
    }

    public static RateType[] values() {
        return (RateType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
