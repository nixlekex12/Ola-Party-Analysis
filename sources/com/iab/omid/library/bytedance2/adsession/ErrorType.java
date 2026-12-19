package com.iab.omid.library.bytedance2.adsession;

/* JADX INFO: loaded from: classes4.dex */
public final enum ErrorType extends Enum<ErrorType> {
    private static final /* synthetic */ ErrorType[] $VALUES = null;
    public static final ErrorType GENERIC = null;
    public static final ErrorType VIDEO = null;
    private final String errorType;

    static {
        ErrorType r0 = new ErrorType("GENERIC", 0, "generic");
        GENERIC = r0;
        ErrorType r1 = new ErrorType("VIDEO", 1, "video");
        VIDEO = r1;
        $VALUES = new ErrorType[]{r0, r1};
    }

    private ErrorType(String r1, int r2, String r3) {
        super(r1, r2);
        this.errorType = r3;
    }

    public static ErrorType valueOf(String r1) {
        return (ErrorType) Enum.valueOf(ErrorType.class, r1);
    }

    public static ErrorType[] values() {
        return (ErrorType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.errorType;
    }
}
