package net.ihago.act.api.lowactive;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum OrderType extends Enum<OrderType> implements WireEnum {
    private static final /* synthetic */ OrderType[] $VALUES = null;
    public static final ProtoAdapter<OrderType> ADAPTER = null;
    public static final OrderType TRand = null;
    public static final OrderType TRandFromTwo2Ten = null;
    public static final OrderType TSeq = null;
    public static final OrderType UNRECOGNIZED = null;
    private final int value;

    static {
        OrderType r0 = new OrderType("TRand", 0, 0);
        TRand = r0;
        OrderType r1 = new OrderType("TRandFromTwo2Ten", 1, 1);
        TRandFromTwo2Ten = r1;
        OrderType r3 = new OrderType("TSeq", 2, 2);
        TSeq = r3;
        OrderType r5 = new OrderType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new OrderType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(OrderType.class);
    }

    private OrderType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static OrderType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return TSeq;
    L12:
        return TRandFromTwo2Ten;
    L14:
        return TRand;
    }

    public static OrderType valueOf(String r1) {
        return (OrderType) Enum.valueOf(OrderType.class, r1);
    }

    public static OrderType[] values() {
        return (OrderType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
