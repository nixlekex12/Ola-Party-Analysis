package com.facebook.ads.internal.dynamicloading;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdScrollView;
import com.facebook.ads.NativeAdView;
import com.facebook.ads.NativeAdViewAttributes;
import com.facebook.ads.NativeAdsManager;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.RewardedInterstitialAd;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.internal.api.AdOptionsViewApi;
import com.facebook.ads.internal.api.AdSettingsApi;
import com.facebook.ads.internal.api.AdSizeApi;
import com.facebook.ads.internal.api.AdViewApi;
import com.facebook.ads.internal.api.AdViewParentApi;
import com.facebook.ads.internal.api.AudienceNetworkActivityApi;
import com.facebook.ads.internal.api.AudienceNetworkAdsApi;
import com.facebook.ads.internal.api.BidderTokenProviderApi;
import com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi;
import com.facebook.ads.internal.api.InitApi;
import com.facebook.ads.internal.api.InterstitialAdApi;
import com.facebook.ads.internal.api.MediaViewApi;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.api.NativeAdApi;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.api.NativeAdImageApi;
import com.facebook.ads.internal.api.NativeAdLayoutApi;
import com.facebook.ads.internal.api.NativeAdRatingApi;
import com.facebook.ads.internal.api.NativeAdScrollViewApi;
import com.facebook.ads.internal.api.NativeAdViewApi;
import com.facebook.ads.internal.api.NativeAdViewAttributesApi;
import com.facebook.ads.internal.api.NativeAdViewTypeApi;
import com.facebook.ads.internal.api.NativeAdsManagerApi;
import com.facebook.ads.internal.api.NativeBannerAdApi;
import com.facebook.ads.internal.api.NativeBannerAdViewApi;
import com.facebook.ads.internal.api.NativeComponentTagApi;
import com.facebook.ads.internal.api.RewardedInterstitialAdApi;
import com.facebook.ads.internal.api.RewardedVideoAdApi;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public interface DynamicLoader {
    AdOptionsViewApi createAdOptionsView(Context r1, NativeAdBase r2, @Nullable NativeAdLayout r3, AdOptionsView.Orientation r4, int r5, AdOptionsView r6);

    AdOptionsViewApi createAdOptionsView(Context r1, NativeAdBase r2, @Nullable NativeAdLayout r3, AdOptionsView r4);

    AdSettingsApi createAdSettingsApi();

    AdSizeApi createAdSizeApi(int r1);

    AdViewApi createAdViewApi(Context r1, String r2, AdSize r3, AdViewParentApi r4, AdView r5);

    AdViewApi createAdViewApi(Context r1, String r2, String r3, AdViewParentApi r4, AdView r5) throws Exception;

    AudienceNetworkActivityApi createAudienceNetworkActivity(AudienceNetworkActivity r1, AudienceNetworkActivityApi r2);

    AudienceNetworkAdsApi createAudienceNetworkAdsApi();

    BidderTokenProviderApi createBidderTokenProviderApi();

    DefaultMediaViewVideoRendererApi createDefaultMediaViewVideoRendererApi();

    InterstitialAdApi createInterstitialAd(Context r1, String r2, InterstitialAd r3);

    MediaViewApi createMediaViewApi();

    MediaViewVideoRendererApi createMediaViewVideoRendererApi();

    NativeAdApi createNativeAdApi(NativeAd r1, NativeAdBaseApi r2);

    NativeAdApi createNativeAdApi(NativeAdBase r1, NativeAd r2, NativeAdBaseApi r3);

    NativeAdBaseApi createNativeAdBaseApi(Context r1, String r2);

    NativeAdBaseApi createNativeAdBaseApi(NativeAdBaseApi r1);

    NativeAdBase createNativeAdBaseFromBidPayload(Context r1, String r2, String r3) throws Exception;

    @Nullable
    NativeAdImageApi createNativeAdImageApi(JSONObject r1);

    NativeAdLayoutApi createNativeAdLayoutApi();

    @Nullable
    NativeAdRatingApi createNativeAdRatingApi(JSONObject r1);

    NativeAdScrollViewApi createNativeAdScrollViewApi(NativeAdScrollView r1, Context r2, NativeAdsManager r3, @Nullable NativeAdScrollView.AdViewProvider r4, int r5, @Nullable NativeAdView.Type r6, NativeAdViewAttributes r7, int r8);

    NativeAdViewApi createNativeAdViewApi();

    NativeAdViewAttributesApi createNativeAdViewAttributesApi();

    NativeAdViewTypeApi createNativeAdViewTypeApi(int r1);

    NativeAdsManagerApi createNativeAdsManagerApi(Context r1, String r2, int r3);

    NativeBannerAdApi createNativeBannerAdApi(NativeBannerAd r1, NativeAdBaseApi r2);

    NativeBannerAdViewApi createNativeBannerAdViewApi();

    NativeComponentTagApi createNativeComponentTagApi();

    RewardedInterstitialAdApi createRewardedInterstitialAd(Context r1, String r2, RewardedInterstitialAd r3);

    RewardedVideoAdApi createRewardedVideoAd(Context r1, String r2, RewardedVideoAd r3);

    InitApi getInitApi();

    void maybeInitInternally(Context r1);
}
