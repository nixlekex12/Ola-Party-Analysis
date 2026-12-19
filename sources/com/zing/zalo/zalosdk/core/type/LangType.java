package com.zing.zalo.zalosdk.core.type;

/* JADX INFO: loaded from: classes10.dex */
public final enum LangType extends Enum<LangType> {
    private static final /* synthetic */ LangType[] $VALUES = null;
    public static final LangType EN = null;
    public static final LangType MY = null;
    public static final LangType VN = null;
    int code;

    static {
        LangType r0 = new LangType("VN", 0, 1);
        VN = r0;
        LangType r1 = new LangType("EN", 1, 2);
        EN = r1;
        LangType r4 = new LangType("MY", 2, 3);
        MY = r4;
        $VALUES = new LangType[]{r0, r1, r4};
    }

    private LangType(String r1, int r2, int r3) {
        super(r1, r2);
        this.code = r3;
    }

    public static LangType valueOf(String r1) {
        return (LangType) Enum.valueOf(LangType.class, r1);
    }

    public static LangType[] values() {
        return (LangType[]) $VALUES.clone();
    }

    public int getCode() {
        return this.code;
    }

    public String getCountryCode() {
        int r0 = this.code;
        if (r0 != 1) goto L7;
        return "vi";
    L7:
        if (r0 != 2) goto L10;
        return "en";
    L10:
        return "my";
    }
}
