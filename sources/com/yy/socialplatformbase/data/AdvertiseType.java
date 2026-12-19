package com.yy.socialplatformbase.data;

/* JADX INFO: loaded from: classes10.dex */
public final enum AdvertiseType extends Enum<AdvertiseType> {
    private static final /* synthetic */ AdvertiseType[] $VALUES = null;
    public static final AdvertiseType AppOpen = null;

    @Deprecated
    public static final AdvertiseType bigBanner = null;
    public static final AdvertiseType interstitial = null;
    public static final AdvertiseType motivation = null;
    public static final AdvertiseType nativeAd = null;
    public static final AdvertiseType nativeBanner = null;
    public static final AdvertiseType none = null;
    public static final AdvertiseType smallBanner = null;
    public final int type;

    static {
        AdvertiseType r0 = new AdvertiseType("none", 0, 0);
        none = r0;
        AdvertiseType r1 = new AdvertiseType("smallBanner", 1, 1);
        smallBanner = r1;
        AdvertiseType r3 = new AdvertiseType("bigBanner", 2, 2);
        bigBanner = r3;
        AdvertiseType r5 = new AdvertiseType("nativeBanner", 3, 3);
        nativeBanner = r5;
        AdvertiseType r7 = new AdvertiseType("nativeAd", 4, 4);
        nativeAd = r7;
        AdvertiseType r9 = new AdvertiseType("interstitial", 5, 5);
        interstitial = r9;
        AdvertiseType r11 = new AdvertiseType("motivation", 6, 6);
        motivation = r11;
        AdvertiseType r13 = new AdvertiseType("AppOpen", 7, 7);
        AppOpen = r13;
        $VALUES = new AdvertiseType[]{r0, r1, r3, r5, r7, r9, r11, r13};
    }

    private AdvertiseType(String r1, int r2, int r3) {
        super(r1, r2);
        this.type = r3;
    }

    public static AdvertiseType type(int r5) {
        AdvertiseType[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        AdvertiseType r3 = r0[r2];
        if (r3.type == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        return none;
    }

    public static AdvertiseType valueOf(String r1) {
        return (AdvertiseType) Enum.valueOf(AdvertiseType.class, r1);
    }

    public static AdvertiseType[] values() {
        return (AdvertiseType[]) $VALUES.clone();
    }

    public int getValue() {
        return this.type;
    }
}
