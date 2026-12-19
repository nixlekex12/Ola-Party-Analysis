package com.iab.omid.library.bytedance2.adsession;

/* JADX INFO: loaded from: classes4.dex */
public final enum Owner extends Enum<Owner> {
    private static final /* synthetic */ Owner[] $VALUES = null;
    public static final Owner JAVASCRIPT = null;
    public static final Owner NATIVE = null;
    public static final Owner NONE = null;
    private final String owner;

    static {
        Owner r0 = new Owner("NATIVE", 0, "native");
        NATIVE = r0;
        Owner r1 = new Owner("JAVASCRIPT", 1, "javascript");
        JAVASCRIPT = r1;
        Owner r3 = new Owner("NONE", 2, "none");
        NONE = r3;
        $VALUES = new Owner[]{r0, r1, r3};
    }

    private Owner(String r1, int r2, String r3) {
        super(r1, r2);
        this.owner = r3;
    }

    public static Owner valueOf(String r1) {
        return (Owner) Enum.valueOf(Owner.class, r1);
    }

    public static Owner[] values() {
        return (Owner[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.owner;
    }
}
