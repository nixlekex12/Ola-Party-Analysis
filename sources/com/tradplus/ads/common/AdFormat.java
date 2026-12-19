package com.tradplus.ads.common;

/* JADX INFO: loaded from: classes4.dex */
public final enum AdFormat extends Enum<AdFormat> {
    private static final /* synthetic */ AdFormat[] $VALUES = null;
    public static final AdFormat BANNER = null;
    public static final AdFormat INTERSTITIAL = null;
    public static final AdFormat NATIVE = null;
    public static final AdFormat REWARDED_VIDEO = null;

    private static /* synthetic */ AdFormat[] $values() {
        return new AdFormat[]{BANNER, INTERSTITIAL, NATIVE, REWARDED_VIDEO};
    }

    static {
        BANNER = new AdFormat("BANNER", 0);
        INTERSTITIAL = new AdFormat("INTERSTITIAL", 1);
        NATIVE = new AdFormat("NATIVE", 2);
        REWARDED_VIDEO = new AdFormat("REWARDED_VIDEO", 3);
        $VALUES = $values();
    }

    private AdFormat(String r1, int r2) {
        super(r1, r2);
    }

    public static AdFormat valueOf(String r1) {
        return (AdFormat) Enum.valueOf(AdFormat.class, r1);
    }

    public static AdFormat[] values() {
        return (AdFormat[]) $VALUES.clone();
    }
}
