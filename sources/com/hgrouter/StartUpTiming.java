package com.hgrouter;

/* JADX INFO: loaded from: classes3.dex */
public final enum StartUpTiming extends Enum<StartUpTiming> {
    private static final /* synthetic */ StartUpTiming[] $VALUES = null;
    public static final StartUpTiming DEFAULT_COMPAT = null;
    public static final StartUpTiming ON_APP_CREATE = null;
    public static final StartUpTiming ON_APP_STARTUP = null;
    public static final StartUpTiming ON_APP_STARTUP_DELAY10S = null;
    public static final StartUpTiming ON_APP_STARTUP_DELAY1S = null;
    public static final StartUpTiming ON_APP_STARTUP_DELAY3S = null;
    public static final StartUpTiming ON_APP_STARTUP_DELAY5S = null;
    public static final StartUpTiming ON_BEFORE_MAIN_ACTIVITY_CREATE = null;
    public static final StartUpTiming ON_MAIN_ACTIVITY_CREATE = null;

    static {
        StartUpTiming r0 = new StartUpTiming("DEFAULT_COMPAT", 0);
        DEFAULT_COMPAT = r0;
        StartUpTiming r1 = new StartUpTiming("ON_APP_CREATE", 1);
        ON_APP_CREATE = r1;
        StartUpTiming r3 = new StartUpTiming("ON_APP_STARTUP", 2);
        ON_APP_STARTUP = r3;
        StartUpTiming r5 = new StartUpTiming("ON_BEFORE_MAIN_ACTIVITY_CREATE", 3);
        ON_BEFORE_MAIN_ACTIVITY_CREATE = r5;
        StartUpTiming r7 = new StartUpTiming("ON_MAIN_ACTIVITY_CREATE", 4);
        ON_MAIN_ACTIVITY_CREATE = r7;
        StartUpTiming r9 = new StartUpTiming("ON_APP_STARTUP_DELAY1S", 5);
        ON_APP_STARTUP_DELAY1S = r9;
        StartUpTiming r11 = new StartUpTiming("ON_APP_STARTUP_DELAY3S", 6);
        ON_APP_STARTUP_DELAY3S = r11;
        StartUpTiming r13 = new StartUpTiming("ON_APP_STARTUP_DELAY5S", 7);
        ON_APP_STARTUP_DELAY5S = r13;
        StartUpTiming r15 = new StartUpTiming("ON_APP_STARTUP_DELAY10S", 8);
        ON_APP_STARTUP_DELAY10S = r15;
        $VALUES = new StartUpTiming[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    private StartUpTiming(String r1, int r2) {
        super(r1, r2);
    }

    public static StartUpTiming valueOf(String r1) {
        return (StartUpTiming) Enum.valueOf(StartUpTiming.class, r1);
    }

    public static StartUpTiming[] values() {
        return (StartUpTiming[]) $VALUES.clone();
    }
}
