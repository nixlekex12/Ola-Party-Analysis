package com.appsflyer.adrevenue.adnetworks;

/* JADX INFO: loaded from: classes.dex */
public final enum AppsFlyerAdNetworkEventType extends Enum<AppsFlyerAdNetworkEventType> {
    private static final /* synthetic */ AppsFlyerAdNetworkEventType[] $VALUES = null;
    public static final AppsFlyerAdNetworkEventType AD = null;
    public static final AppsFlyerAdNetworkEventType AD_CLICK = null;
    public static final AppsFlyerAdNetworkEventType AD_DISPLAY = null;
    public static final AppsFlyerAdNetworkEventType AD_EXTENDED = null;
    public static final AppsFlyerAdNetworkEventType AD_LOAD = null;
    public static final AppsFlyerAdNetworkEventType AD_REWARD = null;
    public static final AppsFlyerAdNetworkEventType AD_VIEW_EVENT = null;
    public static final AppsFlyerAdNetworkEventType APP_OPEN = null;
    public static final AppsFlyerAdNetworkEventType BANNER = null;
    public static final AppsFlyerAdNetworkEventType IMPRESSION_LEVEL_DATA = null;
    public static final AppsFlyerAdNetworkEventType INTERSTITIAL = null;
    public static final AppsFlyerAdNetworkEventType MONETIZATION = null;
    public static final AppsFlyerAdNetworkEventType NATIVE = null;
    public static final AppsFlyerAdNetworkEventType NATIVE_AD_LOAD = null;
    public static final AppsFlyerAdNetworkEventType NATIVE_AD_PRECACHE = null;
    public static final AppsFlyerAdNetworkEventType NONE = null;
    public static final AppsFlyerAdNetworkEventType POSTBACK = null;
    public static final AppsFlyerAdNetworkEventType REWARDED = null;
    public static final AppsFlyerAdNetworkEventType REWARD_VIDEO = null;
    public static final AppsFlyerAdNetworkEventType SERVICE = null;
    public static final AppsFlyerAdNetworkEventType SHOW_AD = null;
    public static final AppsFlyerAdNetworkEventType VIDEO_PLAYBACK = null;

    private static /* synthetic */ AppsFlyerAdNetworkEventType[] $values() {
        return new AppsFlyerAdNetworkEventType[]{BANNER, INTERSTITIAL, NATIVE, REWARDED, APP_OPEN, AD_LOAD, AD_DISPLAY, AD_CLICK, VIDEO_PLAYBACK, AD_VIEW_EVENT, NATIVE_AD_LOAD, NATIVE_AD_PRECACHE, AD_REWARD, POSTBACK, NONE, AD_EXTENDED, MONETIZATION, SERVICE, AD, SHOW_AD, REWARD_VIDEO, IMPRESSION_LEVEL_DATA};
    }

    static {
        BANNER = new AppsFlyerAdNetworkEventType("BANNER", 0);
        INTERSTITIAL = new AppsFlyerAdNetworkEventType("INTERSTITIAL", 1);
        NATIVE = new AppsFlyerAdNetworkEventType("NATIVE", 2);
        REWARDED = new AppsFlyerAdNetworkEventType("REWARDED", 3);
        APP_OPEN = new AppsFlyerAdNetworkEventType("APP_OPEN", 4);
        AD_LOAD = new AppsFlyerAdNetworkEventType("AD_LOAD", 5);
        AD_DISPLAY = new AppsFlyerAdNetworkEventType("AD_DISPLAY", 6);
        AD_CLICK = new AppsFlyerAdNetworkEventType("AD_CLICK", 7);
        VIDEO_PLAYBACK = new AppsFlyerAdNetworkEventType("VIDEO_PLAYBACK", 8);
        AD_VIEW_EVENT = new AppsFlyerAdNetworkEventType("AD_VIEW_EVENT", 9);
        NATIVE_AD_LOAD = new AppsFlyerAdNetworkEventType("NATIVE_AD_LOAD", 10);
        NATIVE_AD_PRECACHE = new AppsFlyerAdNetworkEventType("NATIVE_AD_PRECACHE", 11);
        AD_REWARD = new AppsFlyerAdNetworkEventType("AD_REWARD", 12);
        POSTBACK = new AppsFlyerAdNetworkEventType("POSTBACK", 13);
        NONE = new AppsFlyerAdNetworkEventType("NONE", 14);
        AD_EXTENDED = new AppsFlyerAdNetworkEventType("AD_EXTENDED", 15);
        MONETIZATION = new AppsFlyerAdNetworkEventType("MONETIZATION", 16);
        SERVICE = new AppsFlyerAdNetworkEventType("SERVICE", 17);
        AD = new AppsFlyerAdNetworkEventType("AD", 18);
        SHOW_AD = new AppsFlyerAdNetworkEventType("SHOW_AD", 19);
        REWARD_VIDEO = new AppsFlyerAdNetworkEventType("REWARD_VIDEO", 20);
        IMPRESSION_LEVEL_DATA = new AppsFlyerAdNetworkEventType("IMPRESSION_LEVEL_DATA", 21);
        $VALUES = $values();
    }

    private AppsFlyerAdNetworkEventType(String r1, int r2) {
        super(r1, r2);
    }

    public static AppsFlyerAdNetworkEventType valueOf(String r1) {
        return (AppsFlyerAdNetworkEventType) Enum.valueOf(AppsFlyerAdNetworkEventType.class, r1);
    }

    public static AppsFlyerAdNetworkEventType[] values() {
        return (AppsFlyerAdNetworkEventType[]) $VALUES.clone();
    }
}
