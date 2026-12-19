package com.chinanetcenter.wcs.android.api;

/* JADX INFO: loaded from: classes2.dex */
final enum LocalResultCode extends Enum<LocalResultCode> {
    private static final /* synthetic */ LocalResultCode[] $VALUES = null;
    public static final LocalResultCode FILE_NOT_FOUND = null;
    public static final LocalResultCode UNKOWN = null;
    int code;
    String errorMsg;

    static {
        LocalResultCode r0 = new LocalResultCode("FILE_NOT_FOUND", 0, 1001, "文件不存在。");
        FILE_NOT_FOUND = r0;
        LocalResultCode r1 = new LocalResultCode("UNKOWN", 1, 4000, "未知异常。");
        UNKOWN = r1;
        $VALUES = new LocalResultCode[]{r0, r1};
    }

    private LocalResultCode(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.code = r3;
        this.errorMsg = r4;
    }

    static LocalResultCode getInstance(int r5) {
        LocalResultCode[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        LocalResultCode r3 = r0[r2];
        if (r3.code == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        return UNKOWN;
    }

    public static LocalResultCode valueOf(String r1) {
        return (LocalResultCode) Enum.valueOf(LocalResultCode.class, r1);
    }

    public static LocalResultCode[] values() {
        return (LocalResultCode[]) $VALUES.clone();
    }
}
