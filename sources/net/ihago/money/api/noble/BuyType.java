package net.ihago.money.api.noble;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BuyType extends Enum<BuyType> implements WireEnum {
    private static final /* synthetic */ BuyType[] $VALUES = null;
    public static final ProtoAdapter<BuyType> ADAPTER = null;
    public static final BuyType BuyTypeNone = null;
    public static final BuyType BuyTypePurchase = null;
    public static final BuyType BuyTypeRenew = null;
    public static final BuyType UNRECOGNIZED = null;
    private final int value;

    static {
        BuyType r0 = new BuyType("BuyTypeNone", 0, 0);
        BuyTypeNone = r0;
        BuyType r1 = new BuyType("BuyTypePurchase", 1, 1);
        BuyTypePurchase = r1;
        BuyType r3 = new BuyType("BuyTypeRenew", 2, 2);
        BuyTypeRenew = r3;
        BuyType r5 = new BuyType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new BuyType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(BuyType.class);
    }

    private BuyType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BuyType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return BuyTypeRenew;
    L12:
        return BuyTypePurchase;
    L14:
        return BuyTypeNone;
    }

    public static BuyType valueOf(String r1) {
        return (BuyType) Enum.valueOf(BuyType.class, r1);
    }

    public static BuyType[] values() {
        return (BuyType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
