package com.hiido.snappy;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes3.dex */
public final enum SnappyErrorCode extends Enum<SnappyErrorCode> {
    private static final /* synthetic */ SnappyErrorCode[] $VALUES = null;
    public static final SnappyErrorCode EMPTY_INPUT = null;
    public static final SnappyErrorCode FAILED_TO_LOAD_NATIVE_LIBRARY = null;
    public static final SnappyErrorCode FAILED_TO_UNCOMPRESS = null;
    public static final SnappyErrorCode INCOMPATIBLE_VERSION = null;
    public static final SnappyErrorCode INVALID_CHUNK_SIZE = null;
    public static final SnappyErrorCode NOT_A_DIRECT_BUFFER = null;
    public static final SnappyErrorCode OUT_OF_MEMORY = null;
    public static final SnappyErrorCode PARSING_ERROR = null;
    public static final SnappyErrorCode UNKNOWN = null;
    public final int id;

    static {
        SnappyErrorCode r0 = new SnappyErrorCode(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
        UNKNOWN = r0;
        SnappyErrorCode r1 = new SnappyErrorCode("FAILED_TO_LOAD_NATIVE_LIBRARY", 1, 1);
        FAILED_TO_LOAD_NATIVE_LIBRARY = r1;
        SnappyErrorCode r3 = new SnappyErrorCode("PARSING_ERROR", 2, 2);
        PARSING_ERROR = r3;
        SnappyErrorCode r5 = new SnappyErrorCode("NOT_A_DIRECT_BUFFER", 3, 3);
        NOT_A_DIRECT_BUFFER = r5;
        SnappyErrorCode r7 = new SnappyErrorCode("OUT_OF_MEMORY", 4, 4);
        OUT_OF_MEMORY = r7;
        SnappyErrorCode r9 = new SnappyErrorCode("FAILED_TO_UNCOMPRESS", 5, 5);
        FAILED_TO_UNCOMPRESS = r9;
        SnappyErrorCode r11 = new SnappyErrorCode("EMPTY_INPUT", 6, 6);
        EMPTY_INPUT = r11;
        SnappyErrorCode r13 = new SnappyErrorCode("INCOMPATIBLE_VERSION", 7, 7);
        INCOMPATIBLE_VERSION = r13;
        SnappyErrorCode r15 = new SnappyErrorCode("INVALID_CHUNK_SIZE", 8, 8);
        INVALID_CHUNK_SIZE = r15;
        $VALUES = new SnappyErrorCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    private SnappyErrorCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.id = r3;
    }

    public static SnappyErrorCode getErrorCode(int r5) {
        SnappyErrorCode[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        SnappyErrorCode r3 = r0[r2];
        if (r3.id == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        return UNKNOWN;
    }

    public static String getErrorMessage(int r0) {
        return getErrorCode(r0).name();
    }

    public static SnappyErrorCode valueOf(String r1) {
        return (SnappyErrorCode) Enum.valueOf(SnappyErrorCode.class, r1);
    }

    public static SnappyErrorCode[] values() {
        return (SnappyErrorCode[]) $VALUES.clone();
    }
}
