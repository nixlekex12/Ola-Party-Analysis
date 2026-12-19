package com.linecorp.linesdk;

/* JADX INFO: loaded from: classes4.dex */
public final enum LineApiResponseCode extends Enum<LineApiResponseCode> {
    private static final /* synthetic */ LineApiResponseCode[] $VALUES = null;
    public static final LineApiResponseCode AUTHENTICATION_AGENT_ERROR = null;
    public static final LineApiResponseCode CANCEL = null;
    public static final LineApiResponseCode INTERNAL_ERROR = null;
    public static final LineApiResponseCode NETWORK_ERROR = null;
    public static final LineApiResponseCode SERVER_ERROR = null;
    public static final LineApiResponseCode SUCCESS = null;

    static {
        LineApiResponseCode r0 = new LineApiResponseCode("SUCCESS", 0);
        SUCCESS = r0;
        LineApiResponseCode r1 = new LineApiResponseCode("CANCEL", 1);
        CANCEL = r1;
        LineApiResponseCode r3 = new LineApiResponseCode("NETWORK_ERROR", 2);
        NETWORK_ERROR = r3;
        LineApiResponseCode r5 = new LineApiResponseCode("SERVER_ERROR", 3);
        SERVER_ERROR = r5;
        LineApiResponseCode r7 = new LineApiResponseCode("AUTHENTICATION_AGENT_ERROR", 4);
        AUTHENTICATION_AGENT_ERROR = r7;
        LineApiResponseCode r9 = new LineApiResponseCode("INTERNAL_ERROR", 5);
        INTERNAL_ERROR = r9;
        $VALUES = new LineApiResponseCode[]{r0, r1, r3, r5, r7, r9};
    }

    private LineApiResponseCode(String r1, int r2) {
        super(r1, r2);
    }

    public static LineApiResponseCode valueOf(String r1) {
        return (LineApiResponseCode) Enum.valueOf(LineApiResponseCode.class, r1);
    }

    public static LineApiResponseCode[] values() {
        return (LineApiResponseCode[]) $VALUES.clone();
    }
}
