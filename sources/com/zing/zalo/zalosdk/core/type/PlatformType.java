package com.zing.zalo.zalosdk.core.type;

/* JADX INFO: loaded from: classes10.dex */
public final enum PlatformType extends Enum<PlatformType> {
    private static final /* synthetic */ PlatformType[] $VALUES = null;
    public static final PlatformType ANDROID = null;
    public static final PlatformType IOS = null;
    int code;

    static {
        PlatformType r0 = new PlatformType("ANDROID", 0, 1);
        ANDROID = r0;
        PlatformType r1 = new PlatformType("IOS", 1, 2);
        IOS = r1;
        $VALUES = new PlatformType[]{r0, r1};
    }

    private PlatformType(String r1, int r2, int r3) {
        super(r1, r2);
        this.code = r3;
    }

    public static PlatformType valueOf(String r1) {
        return (PlatformType) Enum.valueOf(PlatformType.class, r1);
    }

    public static PlatformType[] values() {
        return (PlatformType[]) $VALUES.clone();
    }

    public int getCode() {
        return this.code;
    }
}
