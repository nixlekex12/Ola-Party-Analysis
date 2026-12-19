package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum OrderType extends Enum<OrderType> implements WireEnum {
    private static final /* synthetic */ OrderType[] $VALUES = null;
    public static final ProtoAdapter<OrderType> ADAPTER = null;
    public static final OrderType ORDER_TYPE_ASC = null;
    public static final OrderType ORDER_TYPE_DESC = null;
    public static final OrderType UNRECOGNIZED = null;
    private final int value;

    static {
        OrderType r0 = new OrderType("ORDER_TYPE_DESC", 0, 0);
        ORDER_TYPE_DESC = r0;
        OrderType r1 = new OrderType("ORDER_TYPE_ASC", 1, 1);
        ORDER_TYPE_ASC = r1;
        OrderType r3 = new OrderType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new OrderType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(OrderType.class);
    }

    private OrderType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static OrderType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return ORDER_TYPE_ASC;
    L10:
        return ORDER_TYPE_DESC;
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
