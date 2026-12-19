package com.appsflyer.adrevenue.adnetworks;

/* JADX INFO: loaded from: classes.dex */
public final enum AppsFlyerAdRevenueWrapperType extends Enum<AppsFlyerAdRevenueWrapperType> {
    private static final /* synthetic */ AppsFlyerAdRevenueWrapperType[] $VALUES = null;
    public static final AppsFlyerAdRevenueWrapperType APPLOVIN = null;
    public static final AppsFlyerAdRevenueWrapperType FACEBOOK_AUDIENCE_NETWORK = null;
    public static final AppsFlyerAdRevenueWrapperType GOOGLE_ADMOB = null;
    public static final AppsFlyerAdRevenueWrapperType MOPUB = null;
    public static final AppsFlyerAdRevenueWrapperType UNITY_ADS = null;

    private static /* synthetic */ AppsFlyerAdRevenueWrapperType[] $values() {
        return new AppsFlyerAdRevenueWrapperType[]{APPLOVIN, GOOGLE_ADMOB, UNITY_ADS, FACEBOOK_AUDIENCE_NETWORK, MOPUB};
    }

    static {
        APPLOVIN = new AppsFlyerAdRevenueWrapperType("APPLOVIN", 0);
        GOOGLE_ADMOB = new AppsFlyerAdRevenueWrapperType("GOOGLE_ADMOB", 1);
        UNITY_ADS = new AppsFlyerAdRevenueWrapperType("UNITY_ADS", 2);
        FACEBOOK_AUDIENCE_NETWORK = new AppsFlyerAdRevenueWrapperType("FACEBOOK_AUDIENCE_NETWORK", 3);
        MOPUB = new AppsFlyerAdRevenueWrapperType("MOPUB", 4);
        $VALUES = $values();
    }

    private AppsFlyerAdRevenueWrapperType(String r1, int r2) {
        super(r1, r2);
    }

    public static AppsFlyerAdRevenueWrapperType valueOf(String r1) {
        return (AppsFlyerAdRevenueWrapperType) Enum.valueOf(AppsFlyerAdRevenueWrapperType.class, r1);
    }

    public static AppsFlyerAdRevenueWrapperType[] values() {
        return (AppsFlyerAdRevenueWrapperType[]) $VALUES.clone();
    }
}
