package com.yy.socialplatformbase.platform.google.billing;

/* JADX INFO: loaded from: classes10.dex */
public final enum IGooglePay$VERSION extends Enum<IGooglePay$VERSION> {
    private static final /* synthetic */ IGooglePay$VERSION[] $VALUES = null;
    public static final IGooglePay$VERSION V1_1 = null;
    public static final IGooglePay$VERSION V2_0_3 = null;
    private String version;

    static {
        IGooglePay$VERSION r0 = new IGooglePay$VERSION("V1_1", 0, "1.1");
        V1_1 = r0;
        IGooglePay$VERSION r1 = new IGooglePay$VERSION("V2_0_3", 1, "2.0.3");
        V2_0_3 = r1;
        $VALUES = new IGooglePay$VERSION[]{r0, r1};
    }

    private IGooglePay$VERSION(String r1, int r2, String r3) {
        super(r1, r2);
        this.version = r3;
    }

    public static IGooglePay$VERSION valueOf(String r1) {
        return (IGooglePay$VERSION) Enum.valueOf(IGooglePay$VERSION.class, r1);
    }

    public static IGooglePay$VERSION[] values() {
        return (IGooglePay$VERSION[]) $VALUES.clone();
    }
}
