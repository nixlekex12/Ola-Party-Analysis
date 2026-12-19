package com.yy.socialplatformbase.data;

/* JADX INFO: loaded from: classes10.dex */
public final enum AdPlatform extends Enum<AdPlatform> {
    private static final /* synthetic */ AdPlatform[] $VALUES = null;
    public static final AdPlatform applovin = null;
    public static final AdPlatform facebook = null;
    public static final AdPlatform google = null;
    public static final AdPlatform liffoff = null;
    public static final AdPlatform pangle = null;
    public static final AdPlatform topon = null;
    public static final AdPlatform tradplus = null;
    public static final AdPlatform unity = null;
    public static final AdPlatform unknown = null;
    public static final AdPlatform vungle = null;
    private int value;

    static {
        AdPlatform r0 = new AdPlatform("unknown", 0, 0);
        unknown = r0;
        AdPlatform r1 = new AdPlatform("facebook", 1, 1);
        facebook = r1;
        AdPlatform r3 = new AdPlatform("google", 2, 2);
        google = r3;
        AdPlatform r5 = new AdPlatform("vungle", 3, 3);
        vungle = r5;
        AdPlatform r7 = new AdPlatform("unity", 4, 4);
        unity = r7;
        AdPlatform r9 = new AdPlatform("pangle", 5, 5);
        pangle = r9;
        AdPlatform r11 = new AdPlatform("applovin", 6, 6);
        applovin = r11;
        AdPlatform r13 = new AdPlatform("topon", 7, 8);
        topon = r13;
        AdPlatform r15 = new AdPlatform("tradplus", 8, 9);
        tradplus = r15;
        AdPlatform r14 = new AdPlatform("liffoff", 9, 10);
        liffoff = r14;
        $VALUES = new AdPlatform[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
    }

    private AdPlatform(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AdPlatform platform(int r0) {
        switch(r0) {
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L4;
            case 7: goto L4;
            case 8: goto L10;
            case 9: goto L8;
            case 10: goto L6;
            default: goto L4;
        };
    L4:
        return unknown;
    L6:
        return liffoff;
    L8:
        return tradplus;
    L10:
        return topon;
    L12:
        return pangle;
    L14:
        return unity;
    L16:
        return vungle;
    L18:
        return google;
    L20:
        return facebook;
    }

    public static AdPlatform valueOf(String r1) {
        return (AdPlatform) Enum.valueOf(AdPlatform.class, r1);
    }

    public static AdPlatform[] values() {
        return (AdPlatform[]) $VALUES.clone();
    }

    public int value() {
        return this.value;
    }
}
