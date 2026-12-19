package com.zing.zalo.zalosdk.core.type;

/* JADX INFO: loaded from: classes10.dex */
public final enum FromSourceType extends Enum<FromSourceType> {
    private static final /* synthetic */ FromSourceType[] $VALUES = null;
    public static final FromSourceType SDK = null;
    public static final FromSourceType ZALO_APP = null;
    int code;

    static {
        FromSourceType r0 = new FromSourceType("SDK", 0, 1);
        SDK = r0;
        FromSourceType r1 = new FromSourceType("ZALO_APP", 1, 2);
        ZALO_APP = r1;
        $VALUES = new FromSourceType[]{r0, r1};
    }

    private FromSourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.code = r3;
    }

    public static FromSourceType valueOf(String r1) {
        return (FromSourceType) Enum.valueOf(FromSourceType.class, r1);
    }

    public static FromSourceType[] values() {
        return (FromSourceType[]) $VALUES.clone();
    }

    public int getCode() {
        return this.code;
    }
}
