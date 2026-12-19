package com.yy.mediaframework.stat;

/* JADX INFO: loaded from: classes9.dex */
public final enum YMFLiveExceptionType extends Enum<YMFLiveExceptionType> {
    private static final /* synthetic */ YMFLiveExceptionType[] $VALUES = null;
    public static final YMFLiveExceptionType AnchorStatus_BACK_TO_NORMAL = null;
    public static final YMFLiveExceptionType AnchorStatus_CAPTURE_ERROR = null;
    public static final YMFLiveExceptionType AnchorStatus_CAPTURE_USED_BY_HIGHER_PRIORITY = null;
    public static final YMFLiveExceptionType AnchorStatus_ENCODE_ERROR = null;
    public static final YMFLiveExceptionType AnchorStatus_SWITCH_BACKGROUND = null;
    private final int value;

    static {
        YMFLiveExceptionType r0 = new YMFLiveExceptionType("AnchorStatus_CAPTURE_ERROR", 0, 1);
        AnchorStatus_CAPTURE_ERROR = r0;
        YMFLiveExceptionType r1 = new YMFLiveExceptionType("AnchorStatus_ENCODE_ERROR", 1, 2);
        AnchorStatus_ENCODE_ERROR = r1;
        YMFLiveExceptionType r4 = new YMFLiveExceptionType("AnchorStatus_SWITCH_BACKGROUND", 2, 3);
        AnchorStatus_SWITCH_BACKGROUND = r4;
        YMFLiveExceptionType r6 = new YMFLiveExceptionType("AnchorStatus_BACK_TO_NORMAL", 3, 4);
        AnchorStatus_BACK_TO_NORMAL = r6;
        YMFLiveExceptionType r8 = new YMFLiveExceptionType("AnchorStatus_CAPTURE_USED_BY_HIGHER_PRIORITY", 4, 5);
        AnchorStatus_CAPTURE_USED_BY_HIGHER_PRIORITY = r8;
        $VALUES = new YMFLiveExceptionType[]{r0, r1, r4, r6, r8};
    }

    private YMFLiveExceptionType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static YMFLiveExceptionType valueOf(String r1) {
        return (YMFLiveExceptionType) Enum.valueOf(YMFLiveExceptionType.class, r1);
    }

    public static YMFLiveExceptionType[] values() {
        return (YMFLiveExceptionType[]) $VALUES.clone();
    }

    public int getValue() {
        return this.value;
    }
}
