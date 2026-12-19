package com.yy.hiyo.plugintools.calculator.callback;

/* JADX INFO: loaded from: classes9.dex */
public final enum CalculatorType extends Enum<CalculatorType> {
    private static final /* synthetic */ CalculatorType[] $VALUES = null;
    public static final CalculatorType CHARM_TYPE = null;
    public static final CalculatorType FLOAT_GAME_TYPE = null;
    public static final CalculatorType GIFT_NUM_TYPE = null;
    private final int value;

    private static final /* synthetic */ CalculatorType[] $values() {
        return new CalculatorType[]{CHARM_TYPE, GIFT_NUM_TYPE, FLOAT_GAME_TYPE};
    }

    static {
        CHARM_TYPE = new CalculatorType("CHARM_TYPE", 0, 1);
        GIFT_NUM_TYPE = new CalculatorType("GIFT_NUM_TYPE", 1, 2);
        FLOAT_GAME_TYPE = new CalculatorType("FLOAT_GAME_TYPE", 2, 3);
        $VALUES = $values();
    }

    private CalculatorType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CalculatorType valueOf(String r1) {
        return (CalculatorType) Enum.valueOf(CalculatorType.class, r1);
    }

    public static CalculatorType[] values() {
        return (CalculatorType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
