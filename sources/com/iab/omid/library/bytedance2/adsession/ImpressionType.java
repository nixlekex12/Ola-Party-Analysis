package com.iab.omid.library.bytedance2.adsession;

/* JADX INFO: loaded from: classes4.dex */
public final enum ImpressionType extends Enum<ImpressionType> {
    private static final /* synthetic */ ImpressionType[] $VALUES = null;
    public static final ImpressionType AUDIBLE = null;
    public static final ImpressionType BEGIN_TO_RENDER = null;
    public static final ImpressionType DEFINED_BY_JAVASCRIPT = null;
    public static final ImpressionType LOADED = null;
    public static final ImpressionType ONE_PIXEL = null;
    public static final ImpressionType OTHER = null;
    public static final ImpressionType UNSPECIFIED = null;
    public static final ImpressionType VIEWABLE = null;
    private final String impressionType;

    static {
        ImpressionType r0 = new ImpressionType("DEFINED_BY_JAVASCRIPT", 0, "definedByJavaScript");
        DEFINED_BY_JAVASCRIPT = r0;
        ImpressionType r1 = new ImpressionType("UNSPECIFIED", 1, "unspecified");
        UNSPECIFIED = r1;
        ImpressionType r3 = new ImpressionType("LOADED", 2, "loaded");
        LOADED = r3;
        ImpressionType r5 = new ImpressionType("BEGIN_TO_RENDER", 3, "beginToRender");
        BEGIN_TO_RENDER = r5;
        ImpressionType r7 = new ImpressionType("ONE_PIXEL", 4, "onePixel");
        ONE_PIXEL = r7;
        ImpressionType r9 = new ImpressionType("VIEWABLE", 5, "viewable");
        VIEWABLE = r9;
        ImpressionType r11 = new ImpressionType("AUDIBLE", 6, "audible");
        AUDIBLE = r11;
        ImpressionType r13 = new ImpressionType("OTHER", 7, "other");
        OTHER = r13;
        $VALUES = new ImpressionType[]{r0, r1, r3, r5, r7, r9, r11, r13};
    }

    private ImpressionType(String r1, int r2, String r3) {
        super(r1, r2);
        this.impressionType = r3;
    }

    public static ImpressionType valueOf(String r1) {
        return (ImpressionType) Enum.valueOf(ImpressionType.class, r1);
    }

    public static ImpressionType[] values() {
        return (ImpressionType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.impressionType;
    }
}
