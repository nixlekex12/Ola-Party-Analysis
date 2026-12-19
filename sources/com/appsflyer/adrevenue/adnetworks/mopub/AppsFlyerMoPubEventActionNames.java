package com.appsflyer.adrevenue.adnetworks.mopub;

/* JADX INFO: loaded from: classes.dex */
public final enum AppsFlyerMoPubEventActionNames extends Enum<AppsFlyerMoPubEventActionNames> {
    private static final /* synthetic */ AppsFlyerMoPubEventActionNames[] $VALUES = null;
    public static final AppsFlyerMoPubEventActionNames BannerClicked = null;
    public static final AppsFlyerMoPubEventActionNames BannerCollapsed = null;
    public static final AppsFlyerMoPubEventActionNames BannerExpanded = null;
    public static final AppsFlyerMoPubEventActionNames BannerFailed = null;
    public static final AppsFlyerMoPubEventActionNames BannerLoaded = null;
    public static final AppsFlyerMoPubEventActionNames ImpressionLevelData = null;
    public static final AppsFlyerMoPubEventActionNames InterstitialClicked = null;
    public static final AppsFlyerMoPubEventActionNames InterstitialDismissed = null;
    public static final AppsFlyerMoPubEventActionNames InterstitialFailed = null;
    public static final AppsFlyerMoPubEventActionNames InterstitialLoaded = null;
    public static final AppsFlyerMoPubEventActionNames InterstitialShown = null;
    public static final AppsFlyerMoPubEventActionNames NativeClick = null;
    public static final AppsFlyerMoPubEventActionNames NativeFail = null;
    public static final AppsFlyerMoPubEventActionNames NativeImpression = null;
    public static final AppsFlyerMoPubEventActionNames NativeLoaded = null;
    public static final AppsFlyerMoPubEventActionNames RewardedVideoClicked = null;
    public static final AppsFlyerMoPubEventActionNames RewardedVideoClosed = null;
    public static final AppsFlyerMoPubEventActionNames RewardedVideoCompleted = null;
    public static final AppsFlyerMoPubEventActionNames RewardedVideoLoadFailure = null;
    public static final AppsFlyerMoPubEventActionNames RewardedVideoLoadSuccess = null;
    public static final AppsFlyerMoPubEventActionNames RewardedVideoPlaybackError = null;
    public static final AppsFlyerMoPubEventActionNames RewardedVideoStarted = null;

    private static /* synthetic */ AppsFlyerMoPubEventActionNames[] $values() {
        return new AppsFlyerMoPubEventActionNames[]{BannerLoaded, BannerClicked, BannerCollapsed, BannerExpanded, BannerFailed, InterstitialLoaded, InterstitialFailed, InterstitialShown, InterstitialClicked, InterstitialDismissed, RewardedVideoLoadSuccess, RewardedVideoStarted, RewardedVideoClicked, RewardedVideoClosed, RewardedVideoCompleted, RewardedVideoPlaybackError, RewardedVideoLoadFailure, NativeLoaded, NativeFail, NativeImpression, NativeClick, ImpressionLevelData};
    }

    static {
        BannerLoaded = new AppsFlyerMoPubEventActionNames("BannerLoaded", 0);
        BannerClicked = new AppsFlyerMoPubEventActionNames("BannerClicked", 1);
        BannerCollapsed = new AppsFlyerMoPubEventActionNames("BannerCollapsed", 2);
        BannerExpanded = new AppsFlyerMoPubEventActionNames("BannerExpanded", 3);
        BannerFailed = new AppsFlyerMoPubEventActionNames("BannerFailed", 4);
        InterstitialLoaded = new AppsFlyerMoPubEventActionNames("InterstitialLoaded", 5);
        InterstitialFailed = new AppsFlyerMoPubEventActionNames("InterstitialFailed", 6);
        InterstitialShown = new AppsFlyerMoPubEventActionNames("InterstitialShown", 7);
        InterstitialClicked = new AppsFlyerMoPubEventActionNames("InterstitialClicked", 8);
        InterstitialDismissed = new AppsFlyerMoPubEventActionNames("InterstitialDismissed", 9);
        RewardedVideoLoadSuccess = new AppsFlyerMoPubEventActionNames("RewardedVideoLoadSuccess", 10);
        RewardedVideoStarted = new AppsFlyerMoPubEventActionNames("RewardedVideoStarted", 11);
        RewardedVideoClicked = new AppsFlyerMoPubEventActionNames("RewardedVideoClicked", 12);
        RewardedVideoClosed = new AppsFlyerMoPubEventActionNames("RewardedVideoClosed", 13);
        RewardedVideoCompleted = new AppsFlyerMoPubEventActionNames("RewardedVideoCompleted", 14);
        RewardedVideoPlaybackError = new AppsFlyerMoPubEventActionNames("RewardedVideoPlaybackError", 15);
        RewardedVideoLoadFailure = new AppsFlyerMoPubEventActionNames("RewardedVideoLoadFailure", 16);
        NativeLoaded = new AppsFlyerMoPubEventActionNames("NativeLoaded", 17);
        NativeFail = new AppsFlyerMoPubEventActionNames("NativeFail", 18);
        NativeImpression = new AppsFlyerMoPubEventActionNames("NativeImpression", 19);
        NativeClick = new AppsFlyerMoPubEventActionNames("NativeClick", 20);
        ImpressionLevelData = new AppsFlyerMoPubEventActionNames("ImpressionLevelData", 21);
        $VALUES = $values();
    }

    private AppsFlyerMoPubEventActionNames(String r1, int r2) {
        super(r1, r2);
    }

    public static AppsFlyerMoPubEventActionNames valueOf(String r1) {
        return (AppsFlyerMoPubEventActionNames) Enum.valueOf(AppsFlyerMoPubEventActionNames.class, r1);
    }

    public static AppsFlyerMoPubEventActionNames[] values() {
        return (AppsFlyerMoPubEventActionNames[]) $VALUES.clone();
    }
}
