package com.yy.hiyo.wallet.base.pay.bean;

/* JADX INFO: loaded from: classes9.dex */
public final enum OrderStatus extends Enum<OrderStatus> {
    private static final /* synthetic */ OrderStatus[] $VALUES = null;
    public static final OrderStatus LOCAL = null;
    public static final OrderStatus ORDER_FAIL = null;
    public static final OrderStatus PAY_FAIL = null;
    public static final OrderStatus RISK = null;
    public static final OrderStatus SUCCESS = null;
    public static final OrderStatus WAIT_PAY = null;
    private final int code;

    private static final /* synthetic */ OrderStatus[] $values() {
        return new OrderStatus[]{LOCAL, SUCCESS, ORDER_FAIL, WAIT_PAY, PAY_FAIL, RISK};
    }

    static {
        LOCAL = new OrderStatus("LOCAL", 0, 0);
        SUCCESS = new OrderStatus("SUCCESS", 1, 1);
        ORDER_FAIL = new OrderStatus("ORDER_FAIL", 2, 2);
        WAIT_PAY = new OrderStatus("WAIT_PAY", 3, 3);
        PAY_FAIL = new OrderStatus("PAY_FAIL", 4, 4);
        RISK = new OrderStatus("RISK", 5, 9);
        $VALUES = $values();
    }

    private OrderStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.code = r3;
    }

    public static OrderStatus valueOf(String r1) {
        return (OrderStatus) Enum.valueOf(OrderStatus.class, r1);
    }

    public static OrderStatus[] values() {
        return (OrderStatus[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
