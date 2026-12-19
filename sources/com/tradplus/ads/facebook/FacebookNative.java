package com.tradplus.ads.facebook;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.AdSettings;
import com.facebook.ads.BidderTokenProvider;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeAdView;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.NativeBannerAdView;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.common.util.DeviceUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FacebookNative extends TPNativeAdapter {
    private String adType;
    private int mAdHeight;
    private String mAdSize;
    private int mAdWidth;
    private NativeAd mFacebookNative;
    private FacebookNativeAd mFacebookNativeAd;
    private int mIsTemplateRending;
    private String mName;
    private NativeBannerAd mNativeBannerAd;
    private boolean mNeedDownloadImg;
    private boolean mSingleIcon;
    NativeAdListener nativeAdListener;
    private String payload;
    private int placementAdType;
    private String placementId;
    private String secType;

    public FacebookNative() {
        this.nativeAdListener = new AnonymousClass2(this);
    }

    private void AdLoadedNative(Context r4) {
        NativeAd r0 = this.mFacebookNative;
        if (r0 == null) goto L5;
        r0.unregisterView();
        FacebookNativeAd r1 = new FacebookNativeAd(r4, this.mFacebookNative, this.mSingleIcon);
        this.mFacebookNativeAd = r1;
        downloadAndCallback(r1, this.mNeedDownloadImg);
        return;
    L5:
        TPLoadAdapterListener r5 = this.mLoadAdapterListener;
        if (r5 == null) goto L10;
        r5.loadAdapterLoadFailed(new TPError("Unspecified error."));
        return;
    }

    private void AdLoadedNativeBanner(Context r4) {
        NativeBannerAd r0 = this.mNativeBannerAd;
        if (r0 == null) goto L7;
        r0.unregisterView();
        FacebookNativeAd r1 = new FacebookNativeAd(r4, this.mNativeBannerAd, this.mSingleIcon);
        this.mFacebookNativeAd = r1;
        TPLoadAdapterListener r5 = this.mLoadAdapterListener;
        if (r5 == null) goto L11;
        r5.loadAdapterLoaded(r1);
        return;
    L11:
        return;
    L7:
        TPLoadAdapterListener r6 = this.mLoadAdapterListener;
        if (r6 == null) goto L13;
        r6.loadAdapterLoadFailed(new TPError("Unspecified error."));
        return;
    }

    private void AdLoadedTemplateNative(Context r7) {
        if (this.mFacebookNative == null) goto L13;
        Log.i("FacebookNative", "TemplateNativeAdLoaded: ");
        View r0 = NativeAdView.render(r7, this.mFacebookNative);
        if (this.mAdWidth != 0) goto L7;
    L9:
        FacebookNativeAd r8 = new FacebookNativeAd(r0, 1);
    L10:
        this.mFacebookNativeAd = r8;
        TPLoadAdapterListener r9 = this.mLoadAdapterListener;
        if (r9 == null) goto L17;
        r9.loadAdapterLoaded(this.mFacebookNativeAd);
        return;
    L17:
        return;
    L7:
        if (this.mAdHeight == 0) goto L9;
        RelativeLayout r1 = new RelativeLayout(r7);
        r1.addView(r0, new RelativeLayout.LayoutParams(DeviceUtils.dip2px(r7, this.mAdWidth), DeviceUtils.dip2px(r7, this.mAdHeight)));
        r1.setGravity(17);
        r8 = new FacebookNativeAd(r1, 1);
        goto L10
    L13:
        TPLoadAdapterListener r10 = this.mLoadAdapterListener;
        if (r10 == null) goto L19;
        r10.loadAdapterLoadFailed(new TPError("Unspecified error."));
        return;
    }

    private void AdLoadedTemplateNativeBanner(Context r3) {
        NativeBannerAd r0 = this.mNativeBannerAd;
        if (r0 != null) goto L5;
        TPLoadAdapterListener r4 = this.mLoadAdapterListener;
        if (r4 == null) goto L22;
        TPError r1 = new TPError("Unspecified error.");
    L17:
        r4.loadAdapterLoadFailed(r1);
        return;
    L22:
        return;
    L5:
        if (r0.isAdLoaded() == true) goto L7;
    L11:
        r4 = this.mLoadAdapterListener;
        if (r4 == null) goto L21;
        r1 = new TPError("Unspecified error.");
        goto L17
    L21:
        return;
    L7:
        if (this.mNativeBannerAd.isAdInvalidated() == true) goto L11;
        Log.i("FacebookNative", "TemplateNativeBannerAdLoaded: ");
        FacebookNativeAd r2 = new FacebookNativeAd(NativeBannerAdView.render(r3, this.mNativeBannerAd, calculateAdSize(this.mAdSize)), 1);
        this.mFacebookNativeAd = r2;
        TPLoadAdapterListener r5 = this.mLoadAdapterListener;
        if (r5 == null) goto L19;
        r5.loadAdapterLoaded(r2);
        return;
    }

    static /* synthetic */ void access$000(FacebookNative r0, Context r1) {
        r0.requestAd(r1);
    }

    static /* synthetic */ int access$100(FacebookNative r0) {
        return r0.mIsTemplateRending;
    }

    static /* synthetic */ String access$200(FacebookNative r0) {
        return r0.secType;
    }

    static /* synthetic */ int access$300(FacebookNative r0) {
        return r0.placementAdType;
    }

    static /* synthetic */ void access$400(FacebookNative r0, Context r1) {
        r0.AdLoadedTemplateNativeBanner(r1);
    }

    static /* synthetic */ void access$500(FacebookNative r0, Context r1) {
        r0.AdLoadedTemplateNative(r1);
    }

    static /* synthetic */ String access$600(FacebookNative r0) {
        return r0.adType;
    }

    static /* synthetic */ void access$700(FacebookNative r0, Context r1) {
        r0.AdLoadedNative(r1);
    }

    static /* synthetic */ void access$800(FacebookNative r0, Context r1) {
        r0.AdLoadedNativeBanner(r1);
    }

    static /* synthetic */ FacebookNativeAd access$900(FacebookNative r0) {
        return r0.mFacebookNativeAd;
    }

    private NativeBannerAdView.Type calculateAdSize(String r2) {
        if (r2.equals("1") == false) goto L7;
        return NativeBannerAdView.Type.HEIGHT_50;
    L7:
        if (r2.equals("2") == false) goto L11;
        return NativeBannerAdView.Type.HEIGHT_100;
    L11:
        if (r2.equals("3") == false) goto L15;
        return NativeBannerAdView.Type.HEIGHT_120;
    L15:
        return NativeBannerAdView.Type.HEIGHT_50;
    }

    private void loadNativeAd(Context r3, String r4) {
        Log.i("FacebookNative", "loadNativeAd: ");
        NativeAd r0 = new NativeAd(r3, r4);
        this.mFacebookNative = r0;
        NativeAdBase.NativeAdLoadConfigBuilder r5 = r0.buildLoadAdConfig();
        if (TextUtils.isEmpty(this.payload) == false) goto L5;
        String r6 = "";
    L6:
        r0.loadAd(r5.withBid(r6).withAdListener(this.nativeAdListener).build());
        return;
    L5:
        r6 = this.payload;
        goto L6
    }

    private void loadNativeBannerAd(Context r3, String r4) {
        Log.i("FacebookNative", "loadNativeBannerAd: ");
        NativeBannerAd r0 = new NativeBannerAd(r3, r4);
        this.mNativeBannerAd = r0;
        NativeAdBase.NativeAdLoadConfigBuilder r5 = r0.buildLoadAdConfig();
        if (TextUtils.isEmpty(this.payload) == false) goto L5;
        String r6 = "";
    L6:
        r0.loadAd(r5.withBid(r6).withMediaCacheFlag(NativeAdBase.MediaCacheFlag.ALL).withAdListener(this.nativeAdListener).build());
        return;
    L5:
        r6 = this.payload;
        goto L6
    }

    private void loadNativeBannerTemplateAd(Context r3, String r4) {
        Log.i("FacebookNative", "loadNativeBannerTemplateAd: ");
        NativeBannerAd r0 = new NativeBannerAd(r3, r4);
        this.mNativeBannerAd = r0;
        NativeAdBase.NativeAdLoadConfigBuilder r5 = r0.buildLoadAdConfig().withAdListener(this.nativeAdListener);
        if (TextUtils.isEmpty(this.payload) == false) goto L5;
        String r6 = "";
    L6:
        r0.loadAd(r5.withBid(r6).build());
        return;
    L5:
        r6 = this.payload;
        goto L6
    }

    private void loadNativeTemplateAd(Context r3, String r4) {
        Log.i("FacebookNative", "loadNativeTemplateAd: ");
        NativeAd r0 = new NativeAd(r3, r4);
        this.mFacebookNative = r0;
        NativeAdBase.NativeAdLoadConfigBuilder r5 = r0.buildLoadAdConfig().withAdListener(this.nativeAdListener).withMediaCacheFlag(NativeAdBase.MediaCacheFlag.ALL);
        if (TextUtils.isEmpty(this.payload) == false) goto L5;
        String r6 = "";
    L6:
        r0.loadAd(r5.withBid(r6).build());
        return;
    L5:
        r6 = this.payload;
        goto L6
    }

    private void requestAd(Context r5) {
        if (this.mIsTemplateRending != 1) goto L12;
        Log.i("FacebookNative", "requestAd Template: ");
        String r0 = this.secType;
        if (r0 == null) goto L9;
        if (r0.equals("2") == false) goto L9;
    L10:
        loadNativeBannerTemplateAd(r5, this.placementId);
        return;
    L9:
        if (this.placementAdType == 1) goto L10;
        loadNativeTemplateAd(r5, this.placementId);
        return;
    L12:
        Log.i("FacebookNative", "requestAd Normal: ");
        if ("splash".equals(this.adType) == false) goto L15;
    L14:
        loadNativeAd(r5, this.placementId);
        return;
    L15:
        String r1 = this.secType;
        if (r1 == null) goto L20;
        if (r1.equals("2") == false) goto L20;
    L21:
        loadNativeBannerAd(r5, this.placementId);
        return;
    L20:
        if (this.placementAdType != 1) goto L14;
        goto L14
    }

    private boolean serverExtrasAreValid(Map<String, String> r2) {
        String r3 = r2.get("placementId");
        if (r3 != null) goto L5;
    L7:
        return false;
    L5:
        if (r3.length() <= 0) goto L7;
        return true;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        AdSettings.clearTestDevices();
        FacebookNativeAd r0 = this.mFacebookNativeAd;
        if (r0 == null) goto L6;
        r0.clean();
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter, com.tradplus.ads.base.adapter.TPBaseBidding
    public String getBiddingToken() {
        return BidderTokenProvider.getBidderToken(GlobalTradPlus.getInstance().getContext());
    L4:
        return null;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "Meta Audience Network";
    L6:
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return "6.17.0";
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r5, Map<String, Object> r6, Map<String, String> r7) {
        if (serverExtrasAreValid(r7) == false) goto L52;
        this.placementId = r7.get("placementId");
        String r0 = r7.get("is_template_rendering");
        this.secType = r7.get("sec_ad_type");
        this.payload = r7.get("Bidding-Payload");
        this.adType = r7.get("adType");
        if (TextUtils.isEmpty(r0) == true) goto L7;
        this.mIsTemplateRending = Integer.parseInt(r0);
    L7:
        String r1 = r7.get("ad_size" + this.placementId);
        Log.i("FacebookNative", "adSize: " + r1);
        if (TextUtils.isEmpty(r1) == false) goto L10;
    L12:
        r1 = "1";
    L13:
        this.mAdSize = r1;
        if (r7.containsKey("placement_ad_type") == false) goto L19;
        String r2 = r7.get("placement_ad_type");
        if (TextUtils.isEmpty(r2) == true) goto L19;
        this.placementAdType = Integer.parseInt(r2);
    L19:
        if (r7.containsKey("name") == false) goto L22;
        this.mName = r7.get("name");
    L22:
        if (r6.size() > 0) goto L24;
    L50:
        FacebookInitManager.getInstance().initSDK(r5, r6, r7, new AnonymousClass1(this, r5));
        return;
    L24:
        if (r6.containsKey("COPPA") == false) goto L30;
        boolean r3 = ((Boolean) r6.get("COPPA")).booleanValue();
        Log.i("privacylaws", "coppa: " + r3);
        if (r3 == false) goto L30;
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Third-party network failed to provide an ad."));
        return;
    L30:
        if (r6.containsKey("com_tp_ad_width") == false) goto L33;
        this.mAdWidth = ((Integer) r6.get("com_tp_ad_width")).intValue();
    L33:
        if (r6.containsKey("com_tp_ad_height") == false) goto L35;
        this.mAdHeight = ((Integer) r6.get("com_tp_ad_height")).intValue();
    L35:
        Log.i("FacebookNative", "Width :" + this.mAdWidth + ", Height :" + this.mAdHeight);
        if (r6.containsKey("need_down_load_img") == false) goto L41;
        if (((String) r6.get("need_down_load_img")).equals("true") == false) goto L41;
        this.mNeedDownloadImg = true;
    L41:
        if (r6.containsKey("meta_singleIcon") == false) goto L46;
        Object r4 = r6.get("meta_singleIcon");
        if ((r4 instanceof Boolean) == false) goto L46;
        this.mSingleIcon = ((Boolean) r4).booleanValue();
    L46:
        if (this.mAdHeight != 0) goto L48;
    L49:
        this.mAdHeight = 320;
        this.mAdWidth = 340;
        goto L50
    L48:
        if (this.mAdWidth != 0) goto L50;
    L10:
        if ("0".equals(r1) == true) goto L12;
    L52:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
    }
}
