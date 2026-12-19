package com.iab.omid.library.bytedance2.adsession;

/* JADX INFO: loaded from: classes4.dex */
public final enum CreativeType extends Enum<CreativeType> {
    private static final /* synthetic */ CreativeType[] $VALUES = null;
    public static final CreativeType AUDIO = null;
    public static final CreativeType DEFINED_BY_JAVASCRIPT = null;
    public static final CreativeType HTML_DISPLAY = null;
    public static final CreativeType NATIVE_DISPLAY = null;
    public static final CreativeType VIDEO = null;
    private final String creativeType;

    static {
        CreativeType r0 = new CreativeType("DEFINED_BY_JAVASCRIPT", 0, "definedByJavaScript");
        DEFINED_BY_JAVASCRIPT = r0;
        CreativeType r1 = new CreativeType("HTML_DISPLAY", 1, "htmlDisplay");
        HTML_DISPLAY = r1;
        CreativeType r3 = new CreativeType("NATIVE_DISPLAY", 2, "nativeDisplay");
        NATIVE_DISPLAY = r3;
        CreativeType r5 = new CreativeType("VIDEO", 3, "video");
        VIDEO = r5;
        CreativeType r7 = new CreativeType("AUDIO", 4, "audio");
        AUDIO = r7;
        $VALUES = new CreativeType[]{r0, r1, r3, r5, r7};
    }

    private CreativeType(String r1, int r2, String r3) {
        super(r1, r2);
        this.creativeType = r3;
    }

    public static CreativeType valueOf(String r1) {
        return (CreativeType) Enum.valueOf(CreativeType.class, r1);
    }

    public static CreativeType[] values() {
        return (CreativeType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.creativeType;
    }
}
