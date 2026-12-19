package com.tradplus.ads.unity;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.ads.AdSettings;
import com.google.android.gms.location.LocationRequest;
import com.tradplus.ads.BuildConfig;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPDownloadConfirm;
import com.tradplus.ads.base.common.TPDiskManager;
import com.tradplus.ads.base.common.TPPrivacyManager;
import com.tradplus.ads.base.common.TPUseTimeManager;
import com.tradplus.ads.base.util.SegmentUtils;
import com.tradplus.ads.base.util.TestDeviceUtil;
import com.tradplus.ads.common.util.Json;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import com.tradplus.ads.open.TradPlusSdk;
import com.unity3d.player.UnityPlayer;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONArray;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class TradplusUnityPlugin {
    private static boolean CNlanguageLog;
    private static boolean mIsSdkInitialized;
    private static boolean needTest;
    protected final String mAdUnitId;
    protected boolean mAutoload;

    protected static final enum UnityEvent extends Enum<UnityEvent> {
        private static final /* synthetic */ UnityEvent[] $VALUES = null;
        public static final UnityEvent GDPRFailed = null;
        public static final UnityEvent GDPRSuccess = null;
        public static final UnityEvent SdkInitialized = null;
        public static final UnityEvent awardCurrencyFailed = null;
        public static final UnityEvent awardCurrencySuccess = null;
        public static final UnityEvent checkCurrentAreaFailed = null;
        public static final UnityEvent checkCurrentAreaSuccess = null;
        public static final UnityEvent currencyBalanceFailed = null;
        public static final UnityEvent currencyBalanceSuccess = null;
        public static final UnityEvent onAdAllLoaded = null;
        public static final UnityEvent onAdClicked = null;
        public static final UnityEvent onAdClosed = null;
        public static final UnityEvent onAdImpression = null;
        public static final UnityEvent onAdLoadFailed = null;
        public static final UnityEvent onAdLoaded = null;
        public static final UnityEvent onAdPlayAgainReward = null;
        public static final UnityEvent onAdShowFailed = null;
        public static final UnityEvent onAdStartLoad = null;
        public static final UnityEvent onBiddingEnd = null;
        public static final UnityEvent onBiddingStart = null;
        public static final UnityEvent onDownloadFail = null;
        public static final UnityEvent onDownloadFinish = null;
        public static final UnityEvent onDownloadPause = null;
        public static final UnityEvent onDownloadStart = null;
        public static final UnityEvent onDownloadUpdate = null;
        public static final UnityEvent onInstalled = null;
        public static final UnityEvent onInterstitialAdAllLoaded = null;
        public static final UnityEvent onInterstitialAdClicked = null;
        public static final UnityEvent onInterstitialAdClosed = null;
        public static final UnityEvent onInterstitialAdFailed = null;
        public static final UnityEvent onInterstitialAdImpression = null;
        public static final UnityEvent onInterstitialAdLoaded = null;
        public static final UnityEvent onInterstitialAdStartLoad = null;
        public static final UnityEvent onInterstitialAdVideoError = null;
        public static final UnityEvent onInterstitialBiddingEnd = null;
        public static final UnityEvent onInterstitialBiddingStart = null;
        public static final UnityEvent onInterstitialDownloadFail = null;
        public static final UnityEvent onInterstitialDownloadFinish = null;
        public static final UnityEvent onInterstitialDownloadPause = null;
        public static final UnityEvent onInterstitialDownloadStart = null;
        public static final UnityEvent onInterstitialDownloadUpdate = null;
        public static final UnityEvent onInterstitialInstalled = null;
        public static final UnityEvent onInterstitialVideoPlayEnd = null;
        public static final UnityEvent onInterstitialVideoPlayStart = null;
        public static final UnityEvent onNativeAdAllLoaded = null;
        public static final UnityEvent onNativeAdClicked = null;
        public static final UnityEvent onNativeAdClosed = null;
        public static final UnityEvent onNativeAdImpression = null;
        public static final UnityEvent onNativeAdLoadFailed = null;
        public static final UnityEvent onNativeAdLoaded = null;
        public static final UnityEvent onNativeAdShowFailed = null;
        public static final UnityEvent onNativeAdStartLoad = null;
        public static final UnityEvent onNativeAdVideoPlayEnd = null;
        public static final UnityEvent onNativeAdVideoPlayStart = null;
        public static final UnityEvent onNativeBannerAdAllLoaded = null;
        public static final UnityEvent onNativeBannerAdClicked = null;
        public static final UnityEvent onNativeBannerAdClosed = null;
        public static final UnityEvent onNativeBannerAdImpression = null;
        public static final UnityEvent onNativeBannerAdLoadFailed = null;
        public static final UnityEvent onNativeBannerAdLoaded = null;
        public static final UnityEvent onNativeBannerAdStartLoad = null;
        public static final UnityEvent onNativeBannerBiddingEnd = null;
        public static final UnityEvent onNativeBannerBiddingStart = null;
        public static final UnityEvent onNativeBannerDownloadFail = null;
        public static final UnityEvent onNativeBannerDownloadFinish = null;
        public static final UnityEvent onNativeBannerDownloadPause = null;
        public static final UnityEvent onNativeBannerDownloadStart = null;
        public static final UnityEvent onNativeBannerDownloadUpdate = null;
        public static final UnityEvent onNativeBannerInstalled = null;
        public static final UnityEvent onNativeBannerShowFailed = null;
        public static final UnityEvent onNativeBiddingEnd = null;
        public static final UnityEvent onNativeBiddingStart = null;
        public static final UnityEvent onNativeDownloadFail = null;
        public static final UnityEvent onNativeDownloadFinish = null;
        public static final UnityEvent onNativeDownloadPause = null;
        public static final UnityEvent onNativeDownloadStart = null;
        public static final UnityEvent onNativeDownloadUpdate = null;
        public static final UnityEvent onNativeInstalled = null;
        public static final UnityEvent onOfferWallAdAllLoaded = null;
        public static final UnityEvent onOfferWallAdClicked = null;
        public static final UnityEvent onOfferWallAdClosed = null;
        public static final UnityEvent onOfferWallAdFailed = null;
        public static final UnityEvent onOfferWallAdImpression = null;
        public static final UnityEvent onOfferWallAdLoaded = null;
        public static final UnityEvent onOfferWallAdReward = null;
        public static final UnityEvent onOfferWallAdStartLoad = null;
        public static final UnityEvent onOfferWallAdVideoError = null;
        public static final UnityEvent onRewardedVideoAdAllLoaded = null;
        public static final UnityEvent onRewardedVideoAdClicked = null;
        public static final UnityEvent onRewardedVideoAdClosed = null;
        public static final UnityEvent onRewardedVideoAdFailed = null;
        public static final UnityEvent onRewardedVideoAdImpression = null;
        public static final UnityEvent onRewardedVideoAdLoaded = null;
        public static final UnityEvent onRewardedVideoAdReward = null;
        public static final UnityEvent onRewardedVideoAdStartLoad = null;
        public static final UnityEvent onRewardedVideoAdVideoError = null;
        public static final UnityEvent onRewardedVideoAgainImpression = null;
        public static final UnityEvent onRewardedVideoAgainVideoClicked = null;
        public static final UnityEvent onRewardedVideoAgainVideoEnd = null;
        public static final UnityEvent onRewardedVideoAgainVideoStart = null;
        public static final UnityEvent onRewardedVideoBiddingEnd = null;
        public static final UnityEvent onRewardedVideoBiddingStart = null;
        public static final UnityEvent onRewardedVideoDownloadFail = null;
        public static final UnityEvent onRewardedVideoDownloadFinish = null;
        public static final UnityEvent onRewardedVideoDownloadPause = null;
        public static final UnityEvent onRewardedVideoDownloadStart = null;
        public static final UnityEvent onRewardedVideoDownloadUpdate = null;
        public static final UnityEvent onRewardedVideoInstalled = null;
        public static final UnityEvent onRewardedVideoPlayAgainReward = null;
        public static final UnityEvent onRewardedVideoPlayEnd = null;
        public static final UnityEvent onRewardedVideoPlayStart = null;
        public static final UnityEvent oneInterstitialLayerLoadFailed = null;
        public static final UnityEvent oneInterstitialLayerLoaded = null;
        public static final UnityEvent oneInterstitialLayerStartLoad = null;
        public static final UnityEvent oneLayerLoadFailed = null;
        public static final UnityEvent oneLayerLoaded = null;
        public static final UnityEvent oneLayerStartLoad = null;
        public static final UnityEvent oneNativeBannerLayerLoadFailed = null;
        public static final UnityEvent oneNativeBannerLayerLoaded = null;
        public static final UnityEvent oneNativeBannerLayerStartLoad = null;
        public static final UnityEvent oneNativeLayerLoadFailed = null;
        public static final UnityEvent oneNativeLayerLoaded = null;
        public static final UnityEvent oneNativeLayerStartLoad = null;
        public static final UnityEvent oneOfferWallLayerLoadFailed = null;
        public static final UnityEvent oneOfferWallLayerLoaded = null;
        public static final UnityEvent oneOfferWallLayerStartLoad = null;
        public static final UnityEvent oneRewardedVideoLayerLoadFailed = null;
        public static final UnityEvent oneRewardedVideoLayerLoaded = null;
        public static final UnityEvent oneRewardedVideoLayerStartLoad = null;
        public static final UnityEvent setUserIdFailed = null;
        public static final UnityEvent setUserIdSuccess = null;
        public static final UnityEvent spendCurrencyFailed = null;
        public static final UnityEvent spendCurrencySuccess = null;
        private final String name;

        private static /* synthetic */ UnityEvent[] $values() {
            return new UnityEvent[]{SdkInitialized, onAdLoaded, onAdLoadFailed, onAdClicked, onAdImpression, onAdClosed, onAdShowFailed, onAdAllLoaded, oneLayerLoadFailed, oneLayerLoaded, oneLayerStartLoad, onAdStartLoad, onBiddingStart, onBiddingEnd, onDownloadStart, onDownloadUpdate, onDownloadPause, onDownloadFinish, onDownloadFail, onInstalled, onNativeBannerAdLoaded, onNativeBannerAdLoadFailed, onNativeBannerAdClicked, onNativeBannerAdImpression, onNativeBannerAdClosed, onNativeBannerShowFailed, onNativeBannerAdAllLoaded, oneNativeBannerLayerLoadFailed, oneNativeBannerLayerLoaded, oneNativeBannerLayerStartLoad, onNativeBannerAdStartLoad, onNativeBannerBiddingStart, onNativeBannerBiddingEnd, onNativeBannerDownloadStart, onNativeBannerDownloadUpdate, onNativeBannerDownloadPause, onNativeBannerDownloadFinish, onNativeBannerDownloadFail, onNativeBannerInstalled, onNativeAdLoaded, onNativeAdLoadFailed, onNativeAdClicked, onNativeAdImpression, onNativeAdClosed, onNativeAdShowFailed, onNativeAdAllLoaded, oneNativeLayerLoadFailed, oneNativeLayerLoaded, oneNativeLayerStartLoad, onNativeAdStartLoad, onNativeBiddingStart, onNativeBiddingEnd, onNativeAdVideoPlayStart, onNativeAdVideoPlayEnd, onNativeDownloadStart, onNativeDownloadUpdate, onNativeDownloadPause, onNativeDownloadFinish, onNativeDownloadFail, onNativeInstalled, onInterstitialAdLoaded, onInterstitialAdFailed, onInterstitialAdImpression, onInterstitialAdClicked, onInterstitialAdClosed, onInterstitialAdVideoError, onInterstitialAdAllLoaded, oneInterstitialLayerLoadFailed, oneInterstitialLayerLoaded, oneInterstitialLayerStartLoad, onInterstitialAdStartLoad, onInterstitialBiddingStart, onInterstitialBiddingEnd, onInterstitialVideoPlayStart, onInterstitialVideoPlayEnd, onInterstitialDownloadStart, onInterstitialDownloadUpdate, onInterstitialDownloadPause, onInterstitialDownloadFinish, onInterstitialDownloadFail, onInterstitialInstalled, onRewardedVideoAdLoaded, onRewardedVideoAdFailed, onRewardedVideoAdImpression, onRewardedVideoAdClicked, onRewardedVideoAdClosed, onRewardedVideoAdReward, onRewardedVideoAdVideoError, onAdPlayAgainReward, onRewardedVideoAdAllLoaded, oneRewardedVideoLayerLoadFailed, oneRewardedVideoLayerLoaded, oneRewardedVideoLayerStartLoad, onRewardedVideoAdStartLoad, onRewardedVideoBiddingStart, onRewardedVideoBiddingEnd, onRewardedVideoPlayStart, onRewardedVideoPlayEnd, onRewardedVideoAgainImpression, onRewardedVideoAgainVideoStart, onRewardedVideoAgainVideoEnd, onRewardedVideoAgainVideoClicked, onRewardedVideoPlayAgainReward, onRewardedVideoDownloadStart, onRewardedVideoDownloadUpdate, onRewardedVideoDownloadPause, onRewardedVideoDownloadFinish, onRewardedVideoDownloadFail, onRewardedVideoInstalled, onOfferWallAdLoaded, onOfferWallAdFailed, onOfferWallAdImpression, onOfferWallAdClicked, onOfferWallAdClosed, onOfferWallAdReward, onOfferWallAdVideoError, onOfferWallAdAllLoaded, oneOfferWallLayerLoadFailed, oneOfferWallLayerLoaded, oneOfferWallLayerStartLoad, onOfferWallAdStartLoad, currencyBalanceSuccess, currencyBalanceFailed, spendCurrencySuccess, spendCurrencyFailed, awardCurrencySuccess, awardCurrencyFailed, setUserIdSuccess, setUserIdFailed, checkCurrentAreaSuccess, checkCurrentAreaFailed, GDPRSuccess, GDPRFailed};
        }

        static {
            SdkInitialized = new UnityEvent("SdkInitialized", 0, "SdkInitialized");
            onAdLoaded = new UnityEvent("onAdLoaded", 1, "OnAdLoaded");
            onAdLoadFailed = new UnityEvent("onAdLoadFailed", 2, "OnAdLoadFailed");
            onAdClicked = new UnityEvent("onAdClicked", 3, "OnAdClicked");
            onAdImpression = new UnityEvent("onAdImpression", 4, "OnAdImpression");
            onAdClosed = new UnityEvent("onAdClosed", 5, "OnAdClosed");
            onAdShowFailed = new UnityEvent("onAdShowFailed", 6, "OnAdShowFailed");
            onAdAllLoaded = new UnityEvent("onAdAllLoaded", 7, "OnAdAllLoaded");
            oneLayerLoadFailed = new UnityEvent("oneLayerLoadFailed", 8, "OneLayerLoadFailed");
            oneLayerLoaded = new UnityEvent("oneLayerLoaded", 9, "OneLayerLoaded");
            oneLayerStartLoad = new UnityEvent("oneLayerStartLoad", 10, "OneLayerStartLoad");
            onAdStartLoad = new UnityEvent("onAdStartLoad", 11, "OnAdStartLoad");
            onBiddingStart = new UnityEvent("onBiddingStart", 12, "OnBiddingStart");
            onBiddingEnd = new UnityEvent("onBiddingEnd", 13, "OnBiddingEnd");
            onDownloadStart = new UnityEvent("onDownloadStart", 14, "OnDownloadStart");
            onDownloadUpdate = new UnityEvent("onDownloadUpdate", 15, "OnDownloadUpdate");
            onDownloadPause = new UnityEvent("onDownloadPause", 16, "OnDownloadPause");
            onDownloadFinish = new UnityEvent("onDownloadFinish", 17, "OnDownloadFinish");
            onDownloadFail = new UnityEvent("onDownloadFail", 18, "OnDownloadFail");
            onInstalled = new UnityEvent("onInstalled", 19, "OnInstalled");
            onNativeBannerAdLoaded = new UnityEvent("onNativeBannerAdLoaded", 20, "OnNativeBannerAdLoaded");
            onNativeBannerAdLoadFailed = new UnityEvent("onNativeBannerAdLoadFailed", 21, "OnNativeBannerAdLoadFailed");
            onNativeBannerAdClicked = new UnityEvent("onNativeBannerAdClicked", 22, "OnNativeBannerAdClicked");
            onNativeBannerAdImpression = new UnityEvent("onNativeBannerAdImpression", 23, "OnNativeBannerAdImpression");
            onNativeBannerAdClosed = new UnityEvent("onNativeBannerAdClosed", 24, "OnNativeBannerAdClosed");
            onNativeBannerShowFailed = new UnityEvent("onNativeBannerShowFailed", 25, "OnNativeBannerShowFailed");
            onNativeBannerAdAllLoaded = new UnityEvent("onNativeBannerAdAllLoaded", 26, "OnNativeBannerAdAllLoaded");
            oneNativeBannerLayerLoadFailed = new UnityEvent("oneNativeBannerLayerLoadFailed", 27, "OneNativeBannerLayerLoadFailed");
            oneNativeBannerLayerLoaded = new UnityEvent("oneNativeBannerLayerLoaded", 28, "OneNativeBannerLayerLoaded");
            oneNativeBannerLayerStartLoad = new UnityEvent("oneNativeBannerLayerStartLoad", 29, "OneNativeBannerLayerStartLoad");
            onNativeBannerAdStartLoad = new UnityEvent("onNativeBannerAdStartLoad", 30, "OnNativeBannerAdStartLoad");
            onNativeBannerBiddingStart = new UnityEvent("onNativeBannerBiddingStart", 31, "OnNativeBannerBiddingStart");
            onNativeBannerBiddingEnd = new UnityEvent("onNativeBannerBiddingEnd", 32, "OnNativeBannerBiddingEnd");
            onNativeBannerDownloadStart = new UnityEvent("onNativeBannerDownloadStart", 33, "OnNativeBannerDownloadStart");
            onNativeBannerDownloadUpdate = new UnityEvent("onNativeBannerDownloadUpdate", 34, "OnNativeBannerDownloadUpdate");
            onNativeBannerDownloadPause = new UnityEvent("onNativeBannerDownloadPause", 35, "OnNativeBannerDownloadPause");
            onNativeBannerDownloadFinish = new UnityEvent("onNativeBannerDownloadFinish", 36, "OnNativeBannerDownloadFinish");
            onNativeBannerDownloadFail = new UnityEvent("onNativeBannerDownloadFail", 37, "OnNativeBannerDownloadFail");
            onNativeBannerInstalled = new UnityEvent("onNativeBannerInstalled", 38, "OnNativeBannerInstalled");
            onNativeAdLoaded = new UnityEvent("onNativeAdLoaded", 39, "OnNativeAdLoaded");
            onNativeAdLoadFailed = new UnityEvent("onNativeAdLoadFailed", 40, "OnNativeAdLoadFailed");
            onNativeAdClicked = new UnityEvent("onNativeAdClicked", 41, "OnNativeAdClicked");
            onNativeAdImpression = new UnityEvent("onNativeAdImpression", 42, "OnNativeAdImpression");
            onNativeAdClosed = new UnityEvent("onNativeAdClosed", 43, "OnNativeAdClosed");
            onNativeAdShowFailed = new UnityEvent("onNativeAdShowFailed", 44, "OnNativeAdShowFailed");
            onNativeAdAllLoaded = new UnityEvent("onNativeAdAllLoaded", 45, "OnNativeAdAllLoaded");
            oneNativeLayerLoadFailed = new UnityEvent("oneNativeLayerLoadFailed", 46, "OneNativeLayerLoadFailed");
            oneNativeLayerLoaded = new UnityEvent("oneNativeLayerLoaded", 47, "OneNativeLayerLoaded");
            oneNativeLayerStartLoad = new UnityEvent("oneNativeLayerStartLoad", 48, "OneNativeLayerStartLoad");
            onNativeAdStartLoad = new UnityEvent("onNativeAdStartLoad", 49, "OnNativeAdStartLoad");
            onNativeBiddingStart = new UnityEvent("onNativeBiddingStart", 50, "OnNativeBiddingStart");
            onNativeBiddingEnd = new UnityEvent("onNativeBiddingEnd", 51, "OnNativeBiddingEnd");
            onNativeAdVideoPlayStart = new UnityEvent("onNativeAdVideoPlayStart", 52, "OnNativeAdVideoPlayStart");
            onNativeAdVideoPlayEnd = new UnityEvent("onNativeAdVideoPlayEnd", 53, "OnNativeAdVideoPlayEnd");
            onNativeDownloadStart = new UnityEvent("onNativeDownloadStart", 54, "OnNativeDownloadStart");
            onNativeDownloadUpdate = new UnityEvent("onNativeDownloadUpdate", 55, "OnNativeDownloadUpdate");
            onNativeDownloadPause = new UnityEvent("onNativeDownloadPause", 56, "OnNativeDownloadPause");
            onNativeDownloadFinish = new UnityEvent("onNativeDownloadFinish", 57, "OnNativeDownloadFinish");
            onNativeDownloadFail = new UnityEvent("onNativeDownloadFail", 58, "OnNativeDownloadFail");
            onNativeInstalled = new UnityEvent("onNativeInstalled", 59, "OnNativeInstalled");
            onInterstitialAdLoaded = new UnityEvent("onInterstitialAdLoaded", 60, "OnInterstitialAdLoaded");
            onInterstitialAdFailed = new UnityEvent("onInterstitialAdFailed", 61, "OnInterstitialAdFailed");
            onInterstitialAdImpression = new UnityEvent("onInterstitialAdImpression", 62, "OnInterstitialAdImpression");
            onInterstitialAdClicked = new UnityEvent("onInterstitialAdClicked", 63, "OnInterstitialAdClicked");
            onInterstitialAdClosed = new UnityEvent("onInterstitialAdClosed", 64, "OnInterstitialAdClosed");
            onInterstitialAdVideoError = new UnityEvent("onInterstitialAdVideoError", 65, "OnInterstitialAdVideoError");
            onInterstitialAdAllLoaded = new UnityEvent("onInterstitialAdAllLoaded", 66, "OnInterstitialAdAllLoaded");
            oneInterstitialLayerLoadFailed = new UnityEvent("oneInterstitialLayerLoadFailed", 67, "OneInterstitialLayerLoadFailed");
            oneInterstitialLayerLoaded = new UnityEvent("oneInterstitialLayerLoaded", 68, "OneInterstitialLayerLoaded");
            oneInterstitialLayerStartLoad = new UnityEvent("oneInterstitialLayerStartLoad", 69, "OneInterstitialLayerStartLoad");
            onInterstitialAdStartLoad = new UnityEvent("onInterstitialAdStartLoad", 70, "OnInterstitialAdStartLoad");
            onInterstitialBiddingStart = new UnityEvent("onInterstitialBiddingStart", 71, "OnInterstitialBiddingStart");
            onInterstitialBiddingEnd = new UnityEvent("onInterstitialBiddingEnd", 72, "OnInterstitialBiddingEnd");
            onInterstitialVideoPlayStart = new UnityEvent("onInterstitialVideoPlayStart", 73, "OnInterstitialVideoPlayStart");
            onInterstitialVideoPlayEnd = new UnityEvent("onInterstitialVideoPlayEnd", 74, "OnInterstitialVideoPlayEnd");
            onInterstitialDownloadStart = new UnityEvent("onInterstitialDownloadStart", 75, "OnInterstitialDownloadStart");
            onInterstitialDownloadUpdate = new UnityEvent("onInterstitialDownloadUpdate", 76, "OnInterstitialDownloadUpdate");
            onInterstitialDownloadPause = new UnityEvent("onInterstitialDownloadPause", 77, "OnInterstitialDownloadPause");
            onInterstitialDownloadFinish = new UnityEvent("onInterstitialDownloadFinish", 78, "OnInterstitialDownloadFinish");
            onInterstitialDownloadFail = new UnityEvent("onInterstitialDownloadFail", 79, "OnInterstitialDownloadFail");
            onInterstitialInstalled = new UnityEvent("onInterstitialInstalled", 80, "OnInterstitialInstalled");
            onRewardedVideoAdLoaded = new UnityEvent("onRewardedVideoAdLoaded", 81, "OnRewardedVideoAdLoaded");
            onRewardedVideoAdFailed = new UnityEvent("onRewardedVideoAdFailed", 82, "OnRewardedVideoAdFailed");
            onRewardedVideoAdImpression = new UnityEvent("onRewardedVideoAdImpression", 83, "OnRewardedVideoAdImpression");
            onRewardedVideoAdClicked = new UnityEvent("onRewardedVideoAdClicked", 84, "OnRewardedVideoAdClicked");
            onRewardedVideoAdClosed = new UnityEvent("onRewardedVideoAdClosed", 85, "OnRewardedVideoAdClosed");
            onRewardedVideoAdReward = new UnityEvent("onRewardedVideoAdReward", 86, "OnRewardedVideoAdReward");
            onRewardedVideoAdVideoError = new UnityEvent("onRewardedVideoAdVideoError", 87, "OnRewardedVideoAdVideoError");
            onAdPlayAgainReward = new UnityEvent("onAdPlayAgainReward", 88, "OnAdPlayAgainReward");
            onRewardedVideoAdAllLoaded = new UnityEvent("onRewardedVideoAdAllLoaded", 89, "OnRewardedVideoAdAllLoaded");
            oneRewardedVideoLayerLoadFailed = new UnityEvent("oneRewardedVideoLayerLoadFailed", 90, "OneRewardedVideoLayerLoadFailed");
            oneRewardedVideoLayerLoaded = new UnityEvent("oneRewardedVideoLayerLoaded", 91, "OneRewardedVideoLayerLoaded");
            oneRewardedVideoLayerStartLoad = new UnityEvent("oneRewardedVideoLayerStartLoad", 92, "OneRewardedVideoLayerStartLoad");
            onRewardedVideoAdStartLoad = new UnityEvent("onRewardedVideoAdStartLoad", 93, "OnRewardedVideoAdStartLoad");
            onRewardedVideoBiddingStart = new UnityEvent("onRewardedVideoBiddingStart", 94, "OnRewardedVideoBiddingStart");
            onRewardedVideoBiddingEnd = new UnityEvent("onRewardedVideoBiddingEnd", 95, "OnRewardedVideoBiddingEnd");
            onRewardedVideoPlayStart = new UnityEvent("onRewardedVideoPlayStart", 96, "OnRewardedVideoPlayStart");
            onRewardedVideoPlayEnd = new UnityEvent("onRewardedVideoPlayEnd", 97, "OnRewardedVideoPlayEnd");
            onRewardedVideoAgainImpression = new UnityEvent("onRewardedVideoAgainImpression", 98, "OnRewardedVideoAgainImpression");
            onRewardedVideoAgainVideoStart = new UnityEvent("onRewardedVideoAgainVideoStart", 99, "OnRewardedVideoAgainVideoStart");
            onRewardedVideoAgainVideoEnd = new UnityEvent("onRewardedVideoAgainVideoEnd", 100, "OnRewardedVideoAgainVideoEnd");
            onRewardedVideoAgainVideoClicked = new UnityEvent("onRewardedVideoAgainVideoClicked", 101, "OnRewardedVideoAgainVideoClicked");
            onRewardedVideoPlayAgainReward = new UnityEvent("onRewardedVideoPlayAgainReward", LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "OnRewardedVideoPlayAgainReward");
            onRewardedVideoDownloadStart = new UnityEvent("onRewardedVideoDownloadStart", 103, "OnRewardedVideoDownloadStart");
            onRewardedVideoDownloadUpdate = new UnityEvent("onRewardedVideoDownloadUpdate", LocationRequest.PRIORITY_LOW_POWER, "OnRewardedVideoDownloadUpdate");
            onRewardedVideoDownloadPause = new UnityEvent("onRewardedVideoDownloadPause", LocationRequest.PRIORITY_NO_POWER, "OnRewardedVideoDownloadPause");
            onRewardedVideoDownloadFinish = new UnityEvent("onRewardedVideoDownloadFinish", 106, "OnRewardedVideoDownloadFinish");
            onRewardedVideoDownloadFail = new UnityEvent("onRewardedVideoDownloadFail", 107, "OnRewardedVideoDownloadFail");
            onRewardedVideoInstalled = new UnityEvent("onRewardedVideoInstalled", 108, "OnRewardedVideoInstalled");
            onOfferWallAdLoaded = new UnityEvent("onOfferWallAdLoaded", 109, "OnOfferWallAdLoaded");
            onOfferWallAdFailed = new UnityEvent("onOfferWallAdFailed", 110, "OnOfferWallAdFailed");
            onOfferWallAdImpression = new UnityEvent("onOfferWallAdImpression", 111, "OnOfferWallAdImpression");
            onOfferWallAdClicked = new UnityEvent("onOfferWallAdClicked", 112, "OnOfferWallAdClicked");
            onOfferWallAdClosed = new UnityEvent("onOfferWallAdClosed", 113, "OnOfferWallAdClosed");
            onOfferWallAdReward = new UnityEvent("onOfferWallAdReward", 114, "OnOfferWallAdReward");
            onOfferWallAdVideoError = new UnityEvent("onOfferWallAdVideoError", 115, "OnOfferWallAdShowFailed");
            onOfferWallAdAllLoaded = new UnityEvent("onOfferWallAdAllLoaded", 116, "OnOfferWallAdAllLoaded");
            oneOfferWallLayerLoadFailed = new UnityEvent("oneOfferWallLayerLoadFailed", 117, "OneOfferWallLayerLoadFailed");
            oneOfferWallLayerLoaded = new UnityEvent("oneOfferWallLayerLoaded", 118, "OneOfferWallLayerLoaded");
            oneOfferWallLayerStartLoad = new UnityEvent("oneOfferWallLayerStartLoad", 119, "OneOfferWallLayerStartLoad");
            onOfferWallAdStartLoad = new UnityEvent("onOfferWallAdStartLoad", 120, "OnOfferWallAdStartLoad");
            currencyBalanceSuccess = new UnityEvent("currencyBalanceSuccess", 121, "OnCurrencyBalanceSuccess");
            currencyBalanceFailed = new UnityEvent("currencyBalanceFailed", 122, "OnCurrencyBalanceFailed");
            spendCurrencySuccess = new UnityEvent("spendCurrencySuccess", 123, "OnSpendCurrencySuccess");
            spendCurrencyFailed = new UnityEvent("spendCurrencyFailed", 124, "OnSpendCurrencyFailed");
            awardCurrencySuccess = new UnityEvent("awardCurrencySuccess", 125, "OnAwardCurrencySuccess");
            awardCurrencyFailed = new UnityEvent("awardCurrencyFailed", 126, "OnAwardCurrencyFailed");
            setUserIdSuccess = new UnityEvent("setUserIdSuccess", 127, "OnSetUserIdSuccess");
            setUserIdFailed = new UnityEvent("setUserIdFailed", TJ.FLAG_FORCESSE3, "OnSetUserIdFailed");
            checkCurrentAreaSuccess = new UnityEvent("checkCurrentAreaSuccess", 129, "OnCheckCurrentAreaSuccess");
            checkCurrentAreaFailed = new UnityEvent("checkCurrentAreaFailed", 130, "OnCheckCurrentAreaFailed");
            GDPRSuccess = new UnityEvent("GDPRSuccess", 131, "GDPRSuccess");
            GDPRFailed = new UnityEvent("GDPRFailed", 132, "GDPRFailed");
            $VALUES = $values();
        }

        private UnityEvent(String r1, int r2, String r3) {
            super(r1, r2);
            this.name = "Emit" + r3 + "Event";
        }

        public static UnityEvent valueOf(String r1) {
            return (UnityEvent) Enum.valueOf(UnityEvent.class, r1);
        }

        public static UnityEvent[] values() {
            return (UnityEvent[]) $VALUES.clone();
        }

        public void Emit(String... r5) {
            JSONArray r0 = new JSONArray();
            int r1 = r5.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L5;
            r0.put(r5[r2]);
            r2 = r2 + 1;
            goto L3
        L5:
            String r6 = r0.toString();
            UnityPlayer.UnitySendMessage("TradPlusManager", this.name, r6);
        }
    }

    class a implements Runnable {

        /* JADX INFO: renamed from: com.tradplus.ads.unity.TradplusUnityPlugin$a$a, reason: collision with other inner class name */
        class C0659a implements TPPrivacyManager.OnPrivacyRegionListener {
            final /* synthetic */ a a;

            C0659a(a r1) {
                this.a = r1;
            }

            @Override // com.tradplus.ads.base.common.TPPrivacyManager.OnPrivacyRegionListener
            public void onFailed() {
                UnityEvent.checkCurrentAreaFailed.Emit(new String[]{""});
            }

            @Override // com.tradplus.ads.base.common.TPPrivacyManager.OnPrivacyRegionListener
            public void onSuccess(boolean r5, boolean r6, boolean r7) {
                UnityEvent.checkCurrentAreaSuccess.Emit(new String[]{r6 + "", r7 + "", r5 + ""});
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TradPlusSdk.checkCurrentArea(TradplusUnityPlugin.getActivity(), new C0659a(this));
        }
    }

    class b implements TradPlusSdk.TPGDPRAuthListener {
        b() {
        }

        @Override // com.tradplus.ads.open.TradPlusSdk.TPGDPRAuthListener
        public void onAuthResult(int r3) {
            Log.i("GDPR level", "onAuthResult: " + r3);
            TradPlusSdk.setIsFirstShowGDPR(TradplusUnityPlugin.getActivity(), true);
        }
    }

    class c implements Runnable {

        class a implements TradPlusSdk.TPGDPRListener {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // com.tradplus.ads.open.TradPlusSdk.TPGDPRListener
            public void failed(String r4) {
                UnityEvent.GDPRFailed.Emit(new String[]{r4});
            }

            @Override // com.tradplus.ads.open.TradPlusSdk.TPGDPRListener
            public void success(String r4) {
                UnityEvent.GDPRSuccess.Emit(new String[]{r4});
            }
        }

        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TradPlusSdk.setGDPRListener(new a(this));
        }
    }

    class d implements Runnable {
        final /* synthetic */ String a;

        d(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            UnityEvent.SdkInitialized.Emit(new String[]{this.a});
            TradPlusSdk.initSdk(TradplusUnityPlugin.getActivity(), this.a);
            TradplusUnityPlugin.access$002(true);
        }
    }

    class e implements Runnable {
        final /* synthetic */ boolean a;

        e(boolean r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TradPlusSdk.setDebugMode(this.a);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    class g implements Runnable {
        final /* synthetic */ Runnable a;

        g(Runnable r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.run();     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            e.printStackTrace();
        }
    }

    static {
    }

    public TradplusUnityPlugin(String r2) {
        this.mAutoload = true;
        this.mAdUnitId = r2;
    }

    static /* synthetic */ boolean access$002(boolean r0) {
        mIsSdkInitialized = r0;
        return r0;
    }

    public static void addFacebookTestDeviceId(String r7) {
        AdSettings.class.getMethod("addTestDevice", new Class[]{String.class}).invoke(AdSettings.class, new Object[]{r7});     // Catch: InvocationTargetException -> L5 IllegalArgumentException -> L7 IllegalAccessException -> L9 NoSuchMethodException -> L11 ClassNotFoundException -> L12
        Log.i("TradPlusUnity", "successfully added Facebook test device: " + r7);     // Catch: InvocationTargetException -> L5 IllegalArgumentException -> L7 IllegalAccessException -> L9 NoSuchMethodException -> L11 ClassNotFoundException -> L12
    L18:
        return;
    L12:
        String r8 = "could not find Facebook AdSettings class. Did you add the Audience Network SDK to your Android folder?";
    L13:
        Log.i("TradPlusUnity", r8);
        return;
    L9:
        e = e;
    L10:
        e.printStackTrace();
        return;
    L7:
        e = e;
    L11:
        r8 = "could not find Facebook AdSettings.addTestDevice method. Did you add the Audience Network SDK to your Android folder?";
    L5:
        e = e;
        goto L10
    }

    public static void checkAutoExpiration() {
        Log.i("TradPlusUnity", "checkAutoExpiration: ");
        AutoLoadManager.getInstance().timeToLoadAd();
    }

    private static void checkCurrentArea() {
        runSafelyOnUiThread(new a());
    }

    protected static Activity getActivity() {
        return UnityPlayer.currentActivity;
    }

    public static int getGDPRDataCollection() {
        return TradPlusSdk.getGDPRDataCollection(getActivity());
    }

    public static String getSDKVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public static void initCustomMap(String r2) {
        Log.i("TradPlusUnity", "initCustomMap: map" + r2);
        if (r2.isEmpty() == false) goto L10;
        return;
    L10:
        SegmentUtils.initCustomMap(Json.jsonStringToMap(r2));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
    }

    public static void initPlacementCustomMap(String r2, String r3) {
        Log.i("TradPlusUnity", "initPlacementCustomMap: placementId  ：" + r2 + " ，map ：" + r3);
        if (r3.isEmpty() == false) goto L5;
        return;
    L5:
        if (r2.isEmpty() == true) goto L15;
        SegmentUtils.initPlacementCustomMap(r2, Json.jsonStringToMap(r3));     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public static void initializeSdk(String r1) {
        runSafelyOnUiThread(new d(r1));
    }

    public static boolean isCalifornia() {
        return TradPlusSdk.isCalifornia(getActivity());
    }

    public static void isDebugMode(boolean r1) {
        runSafelyOnUiThread(new e(r1));
    }

    public static boolean isEUTraffic() {
        return TradPlusSdk.isEUTraffic(getActivity());
    }

    public static boolean isFirstShow() {
        return TradPlusSdk.isFirstShowGDPR(getActivity());
    }

    public static void isLocalDebugMode(boolean r0) {
        runSafelyOnUiThread(new f());
    }

    public static boolean isOpenPersonalizedAd() {
        return TradPlusSdk.isOpenPersonalizedAd();
    }

    public static boolean isPrivacyUserAgree() {
        return TradPlusSdk.isPrivacyUserAgree();
    }

    public static boolean isSdkInitialized() {
        return mIsSdkInitialized;
    }

    protected static void printExceptionStackTrace(Exception r2) {
        StringWriter r0 = new StringWriter();
        r2.printStackTrace(new PrintWriter(r0));
        Log.e("TradPlusUnity", r0.toString());
    }

    protected static void runSafelyOnUiThread(Runnable r2) {
        getActivity().runOnUiThread(new g(r2));
    }

    public static void setAdmobTestDevice(String r1) {
        TestDeviceUtil.getInstance().setAdmobTestDevice(r1);
    }

    public static void setAllowMessagePush(boolean r2) {
        Log.i("TradPlusUnity", "setAllowMessagePush: " + r2);
        TradPlusSdk.setAllowMessagePush(r2);
    }

    public static void setAllowPostUseTime(boolean r2) {
        Log.i("TradPlusUnity", "setAllowPostUseTime: " + r2);
        TPUseTimeManager.getInstance().setTrackUseTimeAllow(r2);
    }

    public static void setAuthUID(boolean r1) {
        TradPlusSdk.setAuthUID(getActivity(), r1);
    }

    public static void setAutoExpiration(boolean r2) {
        Log.i("TradPlusUnity", "setAutoExpiration: isOn :" + r2);
        if (r2 == false) goto L5;
        AutoLoadManager.getInstance().startAutoLoadRunnable();
        return;
    L5:
        AutoLoadManager.getInstance().removeAutoLoadRunnable();
    }

    public static void setCCPADoNotSell(boolean r1) {
        TradPlusSdk.setCCPADoNotSell(getActivity(), r1);
    }

    public static void setCOPPAIsAgeRestrictedUser(boolean r1) {
        TradPlusSdk.setCOPPAIsAgeRestrictedUser(getActivity(), r1);
    }

    public static void setCalifornia(boolean r1) {
        TradPlusSdk.setCalifornia(getActivity(), r1);
    }

    public static void setCnServer(boolean r2) {
        Log.i("TradPlusUnity", "是否访问国内服务器 : " + r2);
        TradPlusSdk.setCnServer(r2);
    }

    public static void setFacebookTestDevice(String r1) {
        TestDeviceUtil.getInstance().setFacebookTestDevice(r1);
    }

    public static void setFirstShow(Boolean r1) {
        TradPlusSdk.setIsFirstShowGDPR(getActivity(), r1.booleanValue());
    }

    public static void setGDPRChild(boolean r1) {
        TradPlusSdk.setGDPRChild(getActivity(), r1);
    }

    public static void setGDPRDataCollection(int r1) {
        TradPlusSdk.setGDPRDataCollection(getActivity(), r1);
    }

    public static void setGDPRListener() {
        runSafelyOnUiThread(new c());
    }

    public static void setIsCNLanguageLog(boolean r0) {
        CNlanguageLog = r0;
        TradPlusSdk.setIsCNLanguageLog(r0);
    }

    private static void setMaxDatabaseSize(long r2) {
        Log.i("TradPlusUnity", "size :" + r2);
        TPDiskManager.getInstance().setMaxDatabaseSize(r2);
    }

    public static void setNeedTestDevice(boolean r1) {
        needTest = r1;
        setNeedTestDevice(r1, "");
    }

    public static void setNeedTestDevice(boolean r1, String r2) {
        needTest = r1;
        if (TextUtils.isEmpty(r2) == false) goto L5;
        TestDeviceUtil.getInstance().setTestDevice(needTest);
        return;
    L5:
        TestDeviceUtil.getInstance().setTestDevice(needTest, r2);
    }

    public static void setOpenPersonalizedAd(boolean r2) {
        Log.i("TradPlusUnity", "setOpenPersonalizedAd: " + r2);
        TradPlusSdk.setOpenPersonalizedAd(r2);
    }

    public static void setPrivacyUserAgree(boolean r2) {
        Log.i("TradPlusUnity", "privacyUserAgree: " + r2);
        TradPlusSdk.setPrivacyUserAgree(r2);
    }

    private static void setToutiaoIsConfirmDownload(boolean r2) {
        Log.i("TradPlusUnity", "setToutiaoIsConfirmDownload: confirm  :" + r2);
        TPDownloadConfirm.getInstance().setToutiaoConfirmDownload(r2);
    }

    private static void setWxAppId(String r2) {
        Log.i("TradPlusUnity", "setWxAppId :" + r2);
        GlobalTradPlus.getInstance().setWxAppId(r2);
    }

    public static void showUploadDataNotifyDialog(String r3) {
        Activity r0 = getActivity();
        b r1 = new b();
        if (r3.isEmpty() == false) goto L5;
        r3 = "file:////android_asset/privacy_policy_setting";
    L5:
        TradPlusSdk.showUploadDataNotifyDialog(r0, r1, r3);
    }
}
