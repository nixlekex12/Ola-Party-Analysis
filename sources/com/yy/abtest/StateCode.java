package com.yy.abtest;

/* JADX INFO: loaded from: classes5.dex */
public final enum StateCode extends Enum<StateCode> {
    private static final /* synthetic */ StateCode[] $VALUES = null;
    public static final StateCode NORMAL = null;
    public static final StateCode STATE1_OVERTIME = null;
    public static final StateCode STATE2_INIT = null;
    public static final StateCode STATE3_HTTP_FAIL = null;
    public static final StateCode STATE4_SDK_ERROR = null;
    public static final StateCode STATE5_SDK_ERROR2 = null;
    public static final StateCode STATE6_UNINIT = null;

    static {
        StateCode r0 = new StateCode("NORMAL", 0);
        NORMAL = r0;
        StateCode r1 = new StateCode("STATE1_OVERTIME", 1);
        STATE1_OVERTIME = r1;
        StateCode r3 = new StateCode("STATE2_INIT", 2);
        STATE2_INIT = r3;
        StateCode r5 = new StateCode("STATE3_HTTP_FAIL", 3);
        STATE3_HTTP_FAIL = r5;
        StateCode r7 = new StateCode("STATE4_SDK_ERROR", 4);
        STATE4_SDK_ERROR = r7;
        StateCode r9 = new StateCode("STATE5_SDK_ERROR2", 5);
        STATE5_SDK_ERROR2 = r9;
        StateCode r11 = new StateCode("STATE6_UNINIT", 6);
        STATE6_UNINIT = r11;
        $VALUES = new StateCode[]{r0, r1, r3, r5, r7, r9, r11};
    }

    private StateCode(String r1, int r2) {
        super(r1, r2);
    }

    public static StateCode valueOf(String r1) {
        return (StateCode) Enum.valueOf(StateCode.class, r1);
    }

    public static StateCode[] values() {
        return (StateCode[]) $VALUES.clone();
    }
}
