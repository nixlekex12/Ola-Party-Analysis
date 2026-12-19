package com.yy.hiyo.wallet.base.floatplay;

/* JADX INFO: loaded from: classes9.dex */
public final enum StartPlayResultCode extends Enum<StartPlayResultCode> {
    private static final /* synthetic */ StartPlayResultCode[] $VALUES = null;
    public static final StartPlayResultCode CLOSE_SUCCESS = null;
    public static final StartPlayResultCode CONFLICT = null;
    public static final StartPlayResultCode DO_NOTHING = null;
    public static final StartPlayResultCode DUPLICATION = null;
    public static final StartPlayResultCode ERROR = null;
    public static final StartPlayResultCode NO_PLAY_DATA = null;
    public static final StartPlayResultCode RESUME = null;
    public static final StartPlayResultCode SUCCESS = null;
    public static final StartPlayResultCode TIMEOUT = null;
    public static final StartPlayResultCode UNKNOWN_TYPE = null;

    private static final /* synthetic */ StartPlayResultCode[] $values() {
        return new StartPlayResultCode[]{ERROR, SUCCESS, RESUME, DO_NOTHING, CONFLICT, NO_PLAY_DATA, DUPLICATION, UNKNOWN_TYPE, TIMEOUT, CLOSE_SUCCESS};
    }

    static {
        ERROR = new StartPlayResultCode("ERROR", 0);
        SUCCESS = new StartPlayResultCode("SUCCESS", 1);
        RESUME = new StartPlayResultCode("RESUME", 2);
        DO_NOTHING = new StartPlayResultCode("DO_NOTHING", 3);
        CONFLICT = new StartPlayResultCode("CONFLICT", 4);
        NO_PLAY_DATA = new StartPlayResultCode("NO_PLAY_DATA", 5);
        DUPLICATION = new StartPlayResultCode("DUPLICATION", 6);
        UNKNOWN_TYPE = new StartPlayResultCode("UNKNOWN_TYPE", 7);
        TIMEOUT = new StartPlayResultCode("TIMEOUT", 8);
        CLOSE_SUCCESS = new StartPlayResultCode("CLOSE_SUCCESS", 9);
        $VALUES = $values();
    }

    private StartPlayResultCode(String r1, int r2) {
        super(r1, r2);
    }

    public static StartPlayResultCode valueOf(String r1) {
        return (StartPlayResultCode) Enum.valueOf(StartPlayResultCode.class, r1);
    }

    public static StartPlayResultCode[] values() {
        return (StartPlayResultCode[]) $VALUES.clone();
    }
}
