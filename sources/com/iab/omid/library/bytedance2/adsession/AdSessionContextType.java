package com.iab.omid.library.bytedance2.adsession;

/* JADX INFO: loaded from: classes4.dex */
public final enum AdSessionContextType extends Enum<AdSessionContextType> {
    private static final /* synthetic */ AdSessionContextType[] $VALUES = null;
    public static final AdSessionContextType HTML = null;
    public static final AdSessionContextType JAVASCRIPT = null;
    public static final AdSessionContextType NATIVE = null;
    private final String typeString;

    static {
        AdSessionContextType r0 = new AdSessionContextType("HTML", 0, "html");
        HTML = r0;
        AdSessionContextType r1 = new AdSessionContextType("NATIVE", 1, "native");
        NATIVE = r1;
        AdSessionContextType r3 = new AdSessionContextType("JAVASCRIPT", 2, "javascript");
        JAVASCRIPT = r3;
        $VALUES = new AdSessionContextType[]{r0, r1, r3};
    }

    private AdSessionContextType(String r1, int r2, String r3) {
        super(r1, r2);
        this.typeString = r3;
    }

    public static AdSessionContextType valueOf(String r1) {
        return (AdSessionContextType) Enum.valueOf(AdSessionContextType.class, r1);
    }

    public static AdSessionContextType[] values() {
        return (AdSessionContextType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.typeString;
    }
}
