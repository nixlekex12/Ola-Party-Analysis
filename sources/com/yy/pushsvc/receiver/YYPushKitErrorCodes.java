package com.yy.pushsvc.receiver;

/* JADX INFO: loaded from: classes10.dex */
public final enum YYPushKitErrorCodes extends Enum<YYPushKitErrorCodes> {
    private static final /* synthetic */ YYPushKitErrorCodes[] $VALUES = null;
    public static final YYPushKitErrorCodes ERROR = null;
    public static final YYPushKitErrorCodes NOT_IMPL = null;
    public static final YYPushKitErrorCodes ON_PENDING = null;
    public static final YYPushKitErrorCodes PARAM_ERROR = null;
    public static final YYPushKitErrorCodes SUCCESS = null;
    public static final YYPushKitErrorCodes TIME_OUT = null;

    static {
        YYPushKitErrorCodes r0 = new YYPushKitErrorCodes("SUCCESS", 0);
        SUCCESS = r0;
        YYPushKitErrorCodes r1 = new YYPushKitErrorCodes("ERROR", 1);
        ERROR = r1;
        YYPushKitErrorCodes r3 = new YYPushKitErrorCodes("NOT_IMPL", 2);
        NOT_IMPL = r3;
        YYPushKitErrorCodes r5 = new YYPushKitErrorCodes("TIME_OUT", 3);
        TIME_OUT = r5;
        YYPushKitErrorCodes r7 = new YYPushKitErrorCodes("PARAM_ERROR", 4);
        PARAM_ERROR = r7;
        YYPushKitErrorCodes r9 = new YYPushKitErrorCodes("ON_PENDING", 5);
        ON_PENDING = r9;
        $VALUES = new YYPushKitErrorCodes[]{r0, r1, r3, r5, r7, r9};
    }

    private YYPushKitErrorCodes(String r1, int r2) {
        super(r1, r2);
    }

    public static YYPushKitErrorCodes valueOf(String r1) {
        return (YYPushKitErrorCodes) Enum.valueOf(YYPushKitErrorCodes.class, r1);
    }

    public static YYPushKitErrorCodes[] values() {
        return (YYPushKitErrorCodes[]) $VALUES.clone();
    }
}
