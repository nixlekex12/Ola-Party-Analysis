package com.applovin.impl;

import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class bc {
    private static boolean a = true;
    private static boolean b = true;

    static {
    }

    public static /* synthetic */ void A(AppLovinAdVideoPlaybackListener r0, AppLovinAd r1) {
        b(r0, r1);
    }

    public static /* synthetic */ void B(AppLovinAdViewEventListener r0, AppLovinAd r1, AppLovinAdView r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void C(AppLovinAdRewardListener r0, AppLovinAd r1, int r2) {
        b(r0, r1, r2);
    }

    public static /* synthetic */ void D(boolean r0, MaxAdListener r1, MaxAd r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ void E(boolean r0, MaxNativeAdListener r1, MaxNativeAdView r2, MaxAd r3) {
        a(r0, r1, r2, r3);
    }

    public static /* synthetic */ void F(boolean r0, MaxAdListener r1, MaxAd r2) {
        b(r0, r1, r2);
    }

    public static /* synthetic */ void G(boolean r0, MaxAdListener r1, MaxAd r2) {
        g(r0, r1, r2);
    }

    public static /* synthetic */ void H(AppLovinAdDisplayListener r0, AppLovinAd r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void I(boolean r0, MaxAdRevenueListener r1, MaxAd r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void J(boolean r0, MaxAdListener r1, MaxAd r2) {
        f(r0, r1, r2);
    }

    public static /* synthetic */ void K(boolean r0, MaxAdListener r1, MaxAd r2, MaxReward r3) {
        a(r0, r1, r2, r3);
    }

    public static /* synthetic */ void L(AppLovinAdClickListener r0, AppLovinAd r1) {
        b(r0, r1);
    }

    public static /* synthetic */ void M(boolean r0, MaxAdListener r1, MaxAd r2, MaxError r3) {
        a(r0, r1, r2, r3);
    }

    public static /* synthetic */ void N(boolean r0, MaxAdListener r1, MaxAd r2) {
        h(r0, r1, r2);
    }

    public static /* synthetic */ void O(boolean r0, MaxNativeAdListener r1, MaxAd r2) {
        b(r0, r1, r2);
    }

    public static /* synthetic */ void P(AppLovinAdRewardListener r0, AppLovinAd r1, Map r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void Q(AppLovinBidTokenCollectionListener r0, String r1) {
        c(r0, r1);
    }

    public static /* synthetic */ void R(AppLovinAdVideoPlaybackListener r0, AppLovinAd r1, double r2, boolean r4) {
        b(r0, r1, r2, r4);
    }

    public static /* synthetic */ void S(AppLovinAdViewEventListener r0, AppLovinAd r1, AppLovinAdView r2) {
        f(r0, r1, r2);
    }

    private static AppLovinAd a(AppLovinAd r2) {
        AppLovinAdImpl r0 = (AppLovinAdImpl) r2;
        if (r0.getDummyAd() != null) goto L5;
        return r2;
    L5:
        return r0.getDummyAd();
    }

    public static void a(final AppLovinAdViewEventListener r1, final AppLovinAd r2, final AppLovinAdView r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(new av(r1, r2, r3));
        return;
    L7:
        return;
    }

    public static void a(final AppLovinAdViewEventListener r1, final AppLovinAd r2, final AppLovinAdView r3, final AppLovinAdViewDisplayErrorCode r4) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(new cv(r1, r2, r3, r4));
        return;
    L7:
        return;
    }

    private static /* synthetic */ void a(AppLovinNativeAdEventListener r1, AppLovinNativeAd r2) {
        r1.onNativeAdClicked(r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify native ad event listener about ad click", th);
        c("nativeAdClicked", th);
    }

    private static /* synthetic */ void a(AppLovinNativeAdLoadListener r1, AppLovinError r2) {
        r1.onNativeAdLoadFailed(r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify native ad event listener about ad failing to load", th);
        c("nativeAdLoadFailed", th);
    }

    public static void a(final MaxAdExpirationListener r1, final MaxAd r2, final MaxAd r3, final boolean r4) {
        if (r2 == null) goto L7;
        if (r3 == null) goto L8;
        if (r1 == null) goto L9;
        AppLovinSdkUtils.runOnUiThread(r4, new ou(r4, r1, r2, r3));
        return;
    L9:
        return;
    L8:
        return;
    }

    public static void a(MaxAdListener r1, MaxAd r2) {
        a(r1, r2, false);
    }

    public static void a(MaxAdListener r1, MaxAd r2, MaxError r3) {
        a(r1, r2, r3, false);
    }

    public static void a(final MaxAdListener r1, final MaxAd r2, final MaxError r3, final boolean r4) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(r4, new gu(r4, r1, r2, r3));
        return;
    L7:
        return;
    }

    public static void a(MaxAdListener r1, MaxAd r2, MaxReward r3) {
        a(r1, r2, r3, false);
    }

    public static void a(final MaxAdListener r1, final MaxAd r2, final MaxReward r3, final boolean r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        if ((r1 instanceof MaxRewardedAdListener) == false) goto L8;
        AppLovinSdkUtils.runOnUiThread(r4, new uu(r4, r1, r2, r3));
        return;
    }

    public static void a(final MaxAdListener r1, final MaxAd r2, final boolean r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(r3, new ju(r3, r1, r2));
        return;
    L7:
        return;
    }

    public static void a(MaxAdListener r1, String r2, MaxError r3) {
        a(r1, r2, r3, false);
    }

    public static void a(final MaxAdListener r1, final String r2, final MaxError r3, final boolean r4) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(r4, new xu(r4, r1, r2, r3));
        return;
    L7:
        return;
    }

    public static void a(MaxAdRequestListener r1, String r2) {
        a(r1, r2, false);
    }

    public static void a(final MaxAdRequestListener r1, final String r2, final boolean r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(r3, new bv(r3, r1, r2));
        return;
    L7:
        return;
    }

    public static void a(MaxAdRevenueListener r1, MaxAd r2) {
        a(r1, r2, false);
    }

    public static void a(final MaxAdRevenueListener r1, final MaxAd r2, final boolean r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(r3, new nu(r3, r1, r2));
        return;
    L7:
        return;
    }

    private static /* synthetic */ void a(MaxAdReviewListener r0, String r1, MaxAd r2) {
        r0.onCreativeIdGenerated(r1, r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify Ad Review creative id generated", th);
        c("adReviewCreativeIdGenerated", th);
    }

    public static void a(final MaxAdReviewListener r1, final String r2, final MaxAd r3, boolean r4) {
        if (r1 == null) goto L5;
        AppLovinSdkUtils.runOnUiThread(r4, new bu(r1, r2, r3));
        return;
    }

    public static void a(final MaxNativeAdListener r1, final MaxAd r2, final boolean r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(r3, new cu(r3, r1, r2));
        return;
    L7:
        return;
    }

    public static void a(final MaxNativeAdListener r1, final MaxNativeAdView r2, final MaxAd r3, final boolean r4) {
        if (r3 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(r4, new qu(r4, r1, r2, r3));
        return;
    L7:
        return;
    }

    public static void a(final MaxNativeAdListener r1, final String r2, final MaxError r3, final boolean r4) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(r4, new zt(r4, r1, r2, r3));
        return;
    L7:
        return;
    }

    public static void a(final AppLovinAdClickListener r1, final AppLovinAd r2) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(new ev(r1, r2));
        return;
    L7:
        return;
    }

    public static void a(final AppLovinAdDisplayListener r1, final AppLovinAd r2) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(new ru(r1, r2));
        return;
    L7:
        return;
    }

    public static void a(final AppLovinAdDisplayListener r1, final String r2) {
        if ((r1 instanceof lb) == false) goto L6;
        AppLovinSdkUtils.runOnUiThread(new eu(r1, r2));
        return;
    }

    public static void a(final AppLovinAdRewardListener r1, final AppLovinAd r2, final int r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(new hu(r1, r2, r3));
        return;
    L7:
        return;
    }

    public static void a(final AppLovinAdRewardListener r1, final AppLovinAd r2, final Map r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(new dv(r1, r2, r3));
        return;
    L7:
        return;
    }

    public static void a(final AppLovinAdVideoPlaybackListener r1, final AppLovinAd r2) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(new wt(r1, r2));
        return;
    L7:
        return;
    }

    public static void a(final AppLovinAdVideoPlaybackListener r7, final AppLovinAd r8, final double r9, final boolean r11) {
        if (r8 == null) goto L6;
        if (r7 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(new vu(r7, r8, r9, r11));
        return;
    L7:
        return;
    }

    public static void a(final AppLovinBidTokenCollectionListener r1, final String r2) {
        if (r1 == null) goto L5;
        AppLovinSdkUtils.runOnUiThread(new xt(r1, r2));
        return;
    }

    public static void a(final AppLovinPostbackListener r1, final String r2) {
        if (r1 == null) goto L5;
        AppLovinSdkUtils.runOnUiThread(new ku(r1, r2));
        return;
    }

    public static void a(final AppLovinPostbackListener r1, final String r2, final int r3) {
        if (r1 == null) goto L5;
        AppLovinSdkUtils.runOnUiThread(new lu(r1, r2, r3));
        return;
    }

    private static void a(String r2, Throwable r3) {
        com.applovin.impl.sdk.t.b("ListenerCallbackInvoker", "Error in internal callback '" + r2 + "'", r3);
    }

    private static void a(String r0, Throwable r1, boolean r2) {
        if (r2 == false) goto L4;
        b(r0, r1);
        return;
    L4:
        a(r0, r1);
    }

    public static void a(boolean r0) {
        b = r0;
    }

    private static /* synthetic */ void a(boolean r1, MaxAdExpirationListener r2, MaxAd r3, MaxAd r4) {
        if (c(r1) == true) goto L10;
        r2.onExpiredAdReloaded(r3, r4);
        return;
    L10:
        r2.onExpiredAdReloaded(r3, r4);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onExpiredAdReloaded", th, r1);
        c("maxExpiredAdReloaded", th);
    }

    private static /* synthetic */ void a(boolean r1, MaxAdListener r2, MaxAd r3) {
        if (c(r1) == true) goto L10;
        r2.onAdClicked(r3);
        return;
    L10:
        r2.onAdClicked(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onAdClicked", th, r1);
        c("maxAdClicked", th);
    }

    private static /* synthetic */ void a(boolean r1, MaxAdListener r2, MaxAd r3, MaxError r4) {
        if (c(r1) == true) goto L10;
        r2.onAdDisplayFailed(r3, r4);
        return;
    L10:
        r2.onAdDisplayFailed(r3, r4);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onAdDisplayFailed", th, r1);
        c("maxAdDisplayFailed", th);
    }

    private static /* synthetic */ void a(boolean r1, MaxAdListener r2, MaxAd r3, MaxReward r4) {
        if (c(r1) == true) goto L10;
        ((MaxRewardedAdListener) r2).onUserRewarded(r3, r4);
        return;
    L10:
        ((MaxRewardedAdListener) r2).onUserRewarded(r3, r4);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onUserRewarded", th, r1);
        c("maxRewardedUser", th);
    }

    private static /* synthetic */ void a(boolean r1, MaxAdListener r2, String r3, MaxError r4) {
        if (c(r1) == true) goto L10;
        r2.onAdLoadFailed(r3, r4);
        return;
    L10:
        r2.onAdLoadFailed(r3, r4);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onAdLoadFailed", th, r1);
        c("maxAdLoadFailed", th);
    }

    private static /* synthetic */ void a(boolean r1, MaxAdRequestListener r2, String r3) {
        if (c(r1) == true) goto L10;
        r2.onAdRequestStarted(r3);
        return;
    L10:
        r2.onAdRequestStarted(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onAdRequestStarted", th, r1);
        c("maxAdRequestStarted", th);
    }

    private static /* synthetic */ void a(boolean r1, MaxAdRevenueListener r2, MaxAd r3) {
        if (c(r1) == true) goto L10;
        r2.onAdRevenuePaid(r3);
        return;
    L10:
        r2.onAdRevenuePaid(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onAdRevenuePaid", th, r1);
        c("maxAdPaidRevenue", th);
    }

    private static /* synthetic */ void a(boolean r1, MaxNativeAdListener r2, MaxAd r3) {
        if (c(r1) == true) goto L10;
        r2.onNativeAdClicked(r3);
        return;
    L10:
        r2.onNativeAdClicked(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onNativeAdClicked", th, r1);
        c("maxNativeAdClicked", th);
    }

    private static /* synthetic */ void a(boolean r1, MaxNativeAdListener r2, MaxNativeAdView r3, MaxAd r4) {
        if (c(r1) == true) goto L10;
        r2.onNativeAdLoaded(r3, r4);
        return;
    L10:
        r2.onNativeAdLoaded(r3, r4);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onNativeAdLoaded", th, r1);
        c("maxNativeAdLoaded", th);
    }

    private static /* synthetic */ void a(boolean r1, MaxNativeAdListener r2, String r3, MaxError r4) {
        if (c(r1) == true) goto L10;
        r2.onNativeAdLoadFailed(r3, r4);
        return;
    L10:
        r2.onNativeAdLoadFailed(r3, r4);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onNativeAdLoadFailed", th, r1);
        c("maxNativeAdLoadFailed", th);
    }

    public static void b(final AppLovinAdViewEventListener r1, final AppLovinAd r2, final AppLovinAdView r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(new du(r1, r2, r3));
        return;
    L7:
        return;
    }

    private static /* synthetic */ void b(AppLovinAdViewEventListener r0, AppLovinAd r1, AppLovinAdView r2, AppLovinAdViewDisplayErrorCode r3) {
        r0.adFailedToDisplay(a(r1), r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify ad event listener about display failed event", th);
    }

    public static void b(final AppLovinNativeAdEventListener r1, final AppLovinNativeAd r2) {
        if (r1 == null) goto L5;
        AppLovinSdkUtils.runOnUiThread(new vt(r1, r2));
        return;
    }

    public static void b(final AppLovinNativeAdLoadListener r1, final AppLovinError r2) {
        if (r1 == null) goto L5;
        AppLovinSdkUtils.runOnUiThread(new zu(r1, r2));
        return;
    }

    public static void b(MaxAdListener r1, MaxAd r2) {
        b(r1, r2, false);
    }

    public static void b(final MaxAdListener r1, final MaxAd r2, final boolean r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if ((r1 instanceof MaxAdViewAdListener) == false) goto L8;
        AppLovinSdkUtils.runOnUiThread(r3, new pu(r3, r1, r2));
        return;
    }

    public static void b(MaxAdReviewListener r1, String r2, MaxAd r3) {
        a(r1, r2, r3, false);
    }

    public static void b(final MaxNativeAdListener r1, final MaxAd r2, final boolean r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(r3, new wu(r3, r1, r2));
        return;
    L7:
        return;
    }

    private static /* synthetic */ void b(AppLovinAdClickListener r1, AppLovinAd r2) {
        r1.adClicked(a(r2));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being clicked", th);
        c("adClicked", th);
    }

    public static void b(final AppLovinAdDisplayListener r1, final AppLovinAd r2) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(new mu(r1, r2));
        return;
    L7:
        return;
    }

    private static /* synthetic */ void b(AppLovinAdDisplayListener r0, String r1) {
        ((lb) r0).onAdDisplayFailed(r1);
    }

    private static /* synthetic */ void b(AppLovinAdRewardListener r0, AppLovinAd r1, int r2) {
        r0.validationRequestFailed(a(r1), r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify ad reward listener about reward validation request failing", th);
    }

    public static void b(final AppLovinAdRewardListener r1, final AppLovinAd r2, final Map r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(new au(r1, r2, r3));
        return;
    L7:
        return;
    }

    private static /* synthetic */ void b(AppLovinAdVideoPlaybackListener r1, AppLovinAd r2) {
        r1.videoPlaybackBegan(a(r2));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad playback began", th);
    }

    private static /* synthetic */ void b(AppLovinAdVideoPlaybackListener r0, AppLovinAd r1, double r2, boolean r4) {
        r0.videoPlaybackEnded(a(r1), r2, r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad playback ended", th);
    }

    public static void b(final AppLovinBidTokenCollectionListener r1, final String r2) {
        if (r1 == null) goto L5;
        AppLovinSdkUtils.runOnUiThread(new iu(r1, r2));
        return;
    }

    private static /* synthetic */ void b(AppLovinPostbackListener r2, String r3) {
        r2.onPostbackSuccess(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify AppLovinPostbackListener about postback URL (" + r3 + ") executed", th);
    }

    private static /* synthetic */ void b(AppLovinPostbackListener r2, String r3, int r4) {
        r2.onPostbackFailure(r3, r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify AppLovinPostbackListener about postback URL (" + r3 + ") failing to execute with error code (" + r4 + "):", th);
    }

    private static void b(String r2, Throwable r3) {
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Error in publisher callback '" + r2 + "'", r3);
    }

    public static void b(boolean r0) {
        a = r0;
    }

    private static /* synthetic */ void b(boolean r1, MaxAdListener r2, MaxAd r3) {
        if (c(r1) == true) goto L10;
        ((MaxAdViewAdListener) r2).onAdCollapsed(r3);
        return;
    L10:
        ((MaxAdViewAdListener) r2).onAdCollapsed(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onAdCollapsed", th, r1);
    }

    private static /* synthetic */ void b(boolean r1, MaxNativeAdListener r2, MaxAd r3) {
        if (c(r1) == true) goto L10;
        r2.onNativeAdExpired(r3);
        return;
    L10:
        r2.onNativeAdExpired(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onNativeAdExpired", th, r1);
        c("maxNativeAdExpired", th);
    }

    public static void c(final AppLovinAdViewEventListener r1, final AppLovinAd r2, final AppLovinAdView r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(new fv(r1, r2, r3));
        return;
    L7:
        return;
    }

    public static void c(MaxAdListener r1, MaxAd r2) {
        c(r1, r2, false);
    }

    public static void c(final MaxAdListener r1, final MaxAd r2, final boolean r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(r3, new su(r3, r1, r2));
        return;
    L7:
        return;
    }

    private static /* synthetic */ void c(AppLovinAdDisplayListener r1, AppLovinAd r2) {
        r1.adDisplayed(a(r2));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being displayed", th);
        c("adDisplayed", th);
    }

    public static void c(final AppLovinAdRewardListener r1, final AppLovinAd r2, final Map r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(new yt(r1, r2, r3));
        return;
    L7:
        return;
    }

    private static /* synthetic */ void c(AppLovinBidTokenCollectionListener r1, String r2) {
        r1.onBidTokenCollected(r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify bid token listener about successful bid token collection", th);
        c("onBidTokenCollected", th);
    }

    private static void c(String r2, Throwable r3) {
        com.applovin.impl.sdk.k r0 = com.applovin.impl.sdk.k.A0;
        if (r0 == null) goto L6;
        r0.B().a("ListenerCallbackInvoker", r2, r3);
        return;
    }

    private static /* synthetic */ void c(boolean r1, MaxAdListener r2, MaxAd r3) {
        if (c(r1) == true) goto L10;
        r2.onAdDisplayed(r3);
        return;
    L10:
        r2.onAdDisplayed(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onAdDisplayed", th, r1);
        c("maxAdDisplayed", th);
    }

    private static boolean c(boolean r0) {
        if (r0 == false) goto L5;
        return a;
    L5:
        return b;
    }

    private static /* synthetic */ void d(AppLovinAdViewEventListener r0, AppLovinAd r1, AppLovinAdView r2) {
        r0.adClosedFullscreen(a(r1), r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify ad event listener about fullscreen closed event", th);
    }

    public static void d(MaxAdListener r1, MaxAd r2) {
        d(r1, r2, false);
    }

    public static void d(final MaxAdListener r1, final MaxAd r2, final boolean r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if ((r1 instanceof MaxAdViewAdListener) == false) goto L8;
        AppLovinSdkUtils.runOnUiThread(r3, new yu(r3, r1, r2));
        return;
    }

    private static /* synthetic */ void d(AppLovinAdDisplayListener r1, AppLovinAd r2) {
        r1.adHidden(a(r2));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being hidden", th);
        c("adHidden", th);
    }

    private static /* synthetic */ void d(AppLovinAdRewardListener r0, AppLovinAd r1, Map r2) {
        r0.userRewardRejected(a(r1), r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify ad reward listener about reward validation request being rejected", th);
    }

    private static /* synthetic */ void d(AppLovinBidTokenCollectionListener r1, String r2) {
        r1.onBidTokenCollectionFailed(r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify bid token listener about bid token collection failure", th);
        c("onBidTokenCollectionFailed", th);
    }

    private static /* synthetic */ void d(boolean r1, MaxAdListener r2, MaxAd r3) {
        if (c(r1) == true) goto L10;
        ((MaxAdViewAdListener) r2).onAdExpanded(r3);
        return;
    L10:
        ((MaxAdViewAdListener) r2).onAdExpanded(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onAdExpanded", th, r1);
    }

    private static /* synthetic */ void e(AppLovinAdViewEventListener r0, AppLovinAd r1, AppLovinAdView r2) {
        r0.adLeftApplication(a(r1), r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify ad event listener about application leave event", th);
    }

    public static void e(MaxAdListener r1, MaxAd r2) {
        e(r1, r2, false);
    }

    public static void e(final MaxAdListener r1, final MaxAd r2, final boolean r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(r3, new gv(r3, r1, r2));
        return;
    L7:
        return;
    }

    private static /* synthetic */ void e(AppLovinAdRewardListener r0, AppLovinAd r1, Map r2) {
        r0.userOverQuota(a(r1), r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify ad reward listener about exceeding quota", th);
    }

    private static /* synthetic */ void e(boolean r1, MaxAdListener r2, MaxAd r3) {
        if (c(r1) == true) goto L10;
        r2.onAdHidden(r3);
        return;
    L10:
        r2.onAdHidden(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onAdHidden", th, r1);
        c("maxAdHidden", th);
    }

    private static /* synthetic */ void f(AppLovinAdViewEventListener r0, AppLovinAd r1, AppLovinAdView r2) {
        r0.adOpenedFullscreen(a(r1), r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify ad event listener about fullscreen opened event", th);
    }

    public static void f(MaxAdListener r1, MaxAd r2) {
        f(r1, r2, false);
    }

    public static void f(final MaxAdListener r1, final MaxAd r2, final boolean r3) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        AppLovinSdkUtils.runOnUiThread(r3, new tu(r3, r1, r2));
        return;
    L7:
        return;
    }

    private static /* synthetic */ void f(AppLovinAdRewardListener r0, AppLovinAd r1, Map r2) {
        r0.userRewardVerified(a(r1), r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("ListenerCallbackInvoker", "Unable to notify ad reward listener about successful reward validation request", th);
    }

    private static /* synthetic */ void f(boolean r1, MaxAdListener r2, MaxAd r3) {
        if (c(r1) == true) goto L10;
        r2.onAdLoaded(r3);
        return;
    L10:
        r2.onAdLoaded(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onAdLoaded", th, r1);
        c("maxAdLoaded", th);
    }

    public static /* synthetic */ void g(AppLovinAdViewEventListener r0, AppLovinAd r1, AppLovinAdView r2) {
        e(r0, r1, r2);
    }

    public static void g(MaxAdListener r1, MaxAd r2) {
        g(r1, r2, false);
    }

    public static void g(final MaxAdListener r1, final MaxAd r2, final boolean r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if ((r1 instanceof MaxRewardedAdListener) == false) goto L8;
        AppLovinSdkUtils.runOnUiThread(r3, new fu(r3, r1, r2));
        return;
    }

    private static /* synthetic */ void g(boolean r1, MaxAdListener r2, MaxAd r3) {
        if (c(r1) == true) goto L10;
        ((MaxRewardedAdListener) r2).onRewardedVideoCompleted(r3);
        return;
    L10:
        ((MaxRewardedAdListener) r2).onRewardedVideoCompleted(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onRewardedVideoCompleted", th, r1);
    }

    public static void h(MaxAdListener r1, MaxAd r2) {
        h(r1, r2, false);
    }

    public static void h(final MaxAdListener r1, final MaxAd r2, final boolean r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if ((r1 instanceof MaxRewardedAdListener) == false) goto L8;
        AppLovinSdkUtils.runOnUiThread(r3, new ut(r3, r1, r2));
        return;
    }

    public static /* synthetic */ void h(AppLovinPostbackListener r0, String r1, int r2) {
        b(r0, r1, r2);
    }

    private static /* synthetic */ void h(boolean r1, MaxAdListener r2, MaxAd r3) {
        if (c(r1) == true) goto L10;
        ((MaxRewardedAdListener) r2).onRewardedVideoStarted(r3);
        return;
    L10:
        ((MaxRewardedAdListener) r2).onRewardedVideoStarted(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        a("onRewardedVideoStarted", th, r1);
    }

    public static /* synthetic */ void i(boolean r0, MaxAdListener r1, MaxAd r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void j(boolean r0, MaxAdListener r1, String r2, MaxError r3) {
        a(r0, r1, r2, r3);
    }

    public static /* synthetic */ void k(boolean r0, MaxAdRequestListener r1, String r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void l(AppLovinPostbackListener r0, String r1) {
        b(r0, r1);
    }

    public static /* synthetic */ void m(AppLovinBidTokenCollectionListener r0, String r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void n(AppLovinNativeAdLoadListener r0, AppLovinError r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void o(MaxAdReviewListener r0, String r1, MaxAd r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void p(boolean r0, MaxNativeAdListener r1, MaxAd r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void q(boolean r0, MaxNativeAdListener r1, String r2, MaxError r3) {
        a(r0, r1, r2, r3);
    }

    public static /* synthetic */ void r(AppLovinAdDisplayListener r0, String r1) {
        b(r0, r1);
    }

    public static /* synthetic */ void s(AppLovinAdViewEventListener r0, AppLovinAd r1, AppLovinAdView r2, AppLovinAdViewDisplayErrorCode r3) {
        b(r0, r1, r2, r3);
    }

    public static /* synthetic */ void t(AppLovinAdDisplayListener r0, AppLovinAd r1) {
        c(r0, r1);
    }

    public static /* synthetic */ void u(AppLovinAdRewardListener r0, AppLovinAd r1, Map r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ void v(boolean r0, MaxAdListener r1, MaxAd r2) {
        c(r0, r1, r2);
    }

    public static /* synthetic */ void w(boolean r0, MaxAdListener r1, MaxAd r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void x(AppLovinAdRewardListener r0, AppLovinAd r1, Map r2) {
        f(r0, r1, r2);
    }

    public static /* synthetic */ void y(boolean r0, MaxAdExpirationListener r1, MaxAd r2, MaxAd r3) {
        a(r0, r1, r2, r3);
    }

    public static /* synthetic */ void z(AppLovinNativeAdEventListener r0, AppLovinNativeAd r1) {
        a(r0, r1);
    }
}
