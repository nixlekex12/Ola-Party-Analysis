package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum OrderSource extends Enum<OrderSource> implements WireEnum {
    private static final /* synthetic */ OrderSource[] $VALUES = null;
    public static final ProtoAdapter<OrderSource> ADAPTER = null;
    public static final OrderSource ORDER_SOURCE_ACTIVITY = null;
    public static final OrderSource ORDER_SOURCE_CHARM = null;
    public static final OrderSource ORDER_SOURCE_CONTRIBUTION = null;
    public static final OrderSource ORDER_SOURCE_SCORE = null;
    public static final OrderSource UNRECOGNIZED = null;
    private final int value;

    static {
        OrderSource r0 = new OrderSource("ORDER_SOURCE_SCORE", 0, 0);
        ORDER_SOURCE_SCORE = r0;
        OrderSource r1 = new OrderSource("ORDER_SOURCE_CHARM", 1, 1);
        ORDER_SOURCE_CHARM = r1;
        OrderSource r3 = new OrderSource("ORDER_SOURCE_CONTRIBUTION", 2, 2);
        ORDER_SOURCE_CONTRIBUTION = r3;
        OrderSource r5 = new OrderSource("ORDER_SOURCE_ACTIVITY", 3, 3);
        ORDER_SOURCE_ACTIVITY = r5;
        OrderSource r7 = new OrderSource("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new OrderSource[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(OrderSource.class);
    }

    private OrderSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static OrderSource fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ORDER_SOURCE_ACTIVITY;
    L14:
        return ORDER_SOURCE_CONTRIBUTION;
    L16:
        return ORDER_SOURCE_CHARM;
    L18:
        return ORDER_SOURCE_SCORE;
    }

    public static OrderSource valueOf(String r1) {
        return (OrderSource) Enum.valueOf(OrderSource.class, r1);
    }

    public static OrderSource[] values() {
        return (OrderSource[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
