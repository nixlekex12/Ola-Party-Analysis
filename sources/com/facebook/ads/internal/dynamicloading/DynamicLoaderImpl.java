package com.facebook.ads.internal.dynamicloading;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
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
import com.facebook.ads.internal.api.AudienceNetworkExportedActivityApi;
import com.facebook.ads.internal.api.AudienceNetworkRemoteServiceApi;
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
import com.facebook.ads.redexgen.X.C30585b;
import com.facebook.ads.redexgen.X.C30595c;
import com.facebook.ads.redexgen.X.C30605d;
import com.facebook.ads.redexgen.X.C30615e;
import com.facebook.ads.redexgen.X.C30645h;
import com.facebook.ads.redexgen.X.C30655i;
import com.facebook.ads.redexgen.X.C30665j;
import com.facebook.ads.redexgen.X.C30675k;
import com.facebook.ads.redexgen.X.C30685l;
import com.facebook.ads.redexgen.X.C30695m;
import com.facebook.ads.redexgen.X.C30735q;
import com.facebook.ads.redexgen.X.C30745r;
import com.facebook.ads.redexgen.X.C30755s;
import com.facebook.ads.redexgen.X.C30765t;
import com.facebook.ads.redexgen.X.C30805x;
import com.facebook.ads.redexgen.X.C3381Iv;
import com.facebook.ads.redexgen.X.C3382Iw;
import com.facebook.ads.redexgen.X.C5M;
import com.facebook.ads.redexgen.X.C5O;
import com.facebook.ads.redexgen.X.C5P;
import com.facebook.ads.redexgen.X.C5V;
import com.facebook.ads.redexgen.X.C5W;
import com.facebook.ads.redexgen.X.C5Y;
import com.facebook.ads.redexgen.X.C8V;
import com.facebook.ads.redexgen.X.C8Y;
import com.facebook.ads.redexgen.X.EnumC3388Je;
import com.facebook.ads.redexgen.X.JP;
import com.facebook.ads.redexgen.X.JQ;
import com.facebook.ads.redexgen.X.JR;
import com.facebook.ads.redexgen.X.L3;
import com.facebook.ads.redexgen.X.V2;
import com.facebook.ads.redexgen.X.VE;
import com.facebook.ads.redexgen.X.ZG;
import com.facebook.ads.redexgen.X.ZH;
import com.facebook.ads.redexgen.X.ZX;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class DynamicLoaderImpl implements DynamicLoader, RemoteRenderingApi {
    public static AdSettingsApi A00;
    public static AudienceNetworkAdsApi A01;
    public static NativeAdViewApi A02;
    public static NativeBannerAdViewApi A03;
    public static C30585b A04;
    public static String[] A05;
    public static final InitApi A06 = null;

    static {
        A05 = new String[]{"", "hl0DpOFqxM1jfK98LJTADvCdgffrETQN", "QW5nZBv4w8ebawOaJAju5UC6DpXIEYNP", "lDXIr49IIqC5d9soZ9ZlhOdK7Sq4PNcS", "1TLrXBQAGAxZIydv1bacR9cCDSxOiDhT", "HKpyy44hPf1TiYKwXHdFJYATCyhvdc4i", "5Vop4gtsdytJgHep4xjnsMChzM034SFi", "0HGMkPnlBdCz3NKZQL2lJn"};
        A06 = new C30605d();
    }

    public DynamicLoaderImpl() {
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public AdOptionsViewApi createAdOptionsView(Context r8, NativeAdBase r9, NativeAdLayout r10, AdOptionsView.Orientation r11, int r12, AdOptionsView r13) {
        return new ZX(r8, r9, r10, r11, r12, r13);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public AdOptionsViewApi createAdOptionsView(Context r2, NativeAdBase r3, NativeAdLayout r4, AdOptionsView r5) {
        return new ZX(r2, r3, r4, r5);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public AdSettingsApi createAdSettingsApi() {
        if (A00 != null) goto L5;
        A00 = new C5O();
    L5:
        AdSettingsApi r3 = A00;
        String[] r2 = A05;
        String r1 = r2[5];
        String r4 = r2[3];
        if (r1.charAt(22) == r4.charAt(22)) goto L10;
        A05[7] = "zPBUQH";
        return r3;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public AdSizeApi createAdSizeApi(int r3) {
        final EnumC3388Je r1 = L3.A02(r3);
        return new C8V(this, r1);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public AdViewApi createAdViewApi(Context r8, String r9, AdSize r10, AdViewParentApi r11, AdView r12) {
        return (AdViewApi) C5M.A00(new C5P(r8, r9, r10, r11, r12), AdViewApi.class);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public AdViewApi createAdViewApi(Context r8, String r9, String r10, AdViewParentApi r11, AdView r12) throws Exception {
        return (AdViewApi) C5M.A00(new C5P(r8, r9, r10, r11, r12), AdViewApi.class);
    L4:
        e = move-exception;
        throw new Exception(e.A01());
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public AudienceNetworkActivityApi createAudienceNetworkActivity(final AudienceNetworkActivity r3, final AudienceNetworkActivityApi r4) {
        final C5V r1 = new C5V(r3, r4);
        return new C5W(r3, r4, r1);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public AudienceNetworkAdsApi createAudienceNetworkAdsApi() {
        if (A01 != null) goto L6;
        A01 = new C5Y();
    L6:
        return A01;
    }

    @Override // com.facebook.ads.internal.dynamicloading.RemoteRenderingApi
    public AudienceNetworkExportedActivityApi createAudienceNetworkExportedActivityApi(Activity r2) {
        return new C3381Iv(r2);
    }

    @Override // com.facebook.ads.internal.dynamicloading.RemoteRenderingApi
    public AudienceNetworkRemoteServiceApi createAudienceNetworkRemoteService(Service r2) {
        return new C3382Iw(r2);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public BidderTokenProviderApi createBidderTokenProviderApi() {
        return getBidderTokenProviderApi();
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public DefaultMediaViewVideoRendererApi createDefaultMediaViewVideoRendererApi() {
        return new VE();
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public InterstitialAdApi createInterstitialAd(Context r3, String r4, InterstitialAd r5) {
        return (InterstitialAdApi) C5M.A00(new C30615e(r3, r4, r5), InterstitialAdApi.class);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public MediaViewApi createMediaViewApi() {
        return new ZH();
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public MediaViewVideoRendererApi createMediaViewVideoRendererApi() {
        return new C30645h();
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public /* bridge */ /* synthetic */ NativeAdApi createNativeAdApi(NativeAd r2, NativeAdBaseApi r3) {
        return createNativeAdApi(r2, r3);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public /* bridge */ /* synthetic */ NativeAdApi createNativeAdApi(NativeAdBase r2, NativeAd r3, NativeAdBaseApi r4) {
        return createNativeAdApi(r2, r3, r4);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public C30655i createNativeAdApi(NativeAd r2, NativeAdBaseApi r3) {
        return new C30655i(r2, r3);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public C30655i createNativeAdApi(NativeAdBase r2, NativeAd r3, NativeAdBaseApi r4) {
        return new C30655i(r2, r3, r4);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public NativeAdBaseApi createNativeAdBaseApi(Context r4, String r5) {
        return new V2(r4, r5, V2.A0K(), false);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public NativeAdBaseApi createNativeAdBaseApi(NativeAdBaseApi r2) {
        return new V2((V2) r2);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public NativeAdBase createNativeAdBaseFromBidPayload(Context r3, String r4, String r5) throws Exception {
        return V2.A0A(r3, r4, r5);
    L4:
        e = move-exception;
        throw new Exception(e.A01());
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public NativeAdImageApi createNativeAdImageApi(JSONObject r2) {
        return JP.A00(r2);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public NativeAdLayoutApi createNativeAdLayoutApi() {
        return new ZG();
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public /* bridge */ /* synthetic */ NativeAdRatingApi createNativeAdRatingApi(JSONObject r2) {
        return createNativeAdRatingApi(r2);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public JQ createNativeAdRatingApi(JSONObject r2) {
        return JQ.A00(r2);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public NativeAdScrollViewApi createNativeAdScrollViewApi(NativeAdScrollView r10, Context r11, NativeAdsManager r12, NativeAdScrollView.AdViewProvider r13, int r14, NativeAdView.Type r15, NativeAdViewAttributes r16, int r17) {
        return new C30665j(r10, r11, r12, r13, r14, r15, r16, r17);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public NativeAdViewApi createNativeAdViewApi() {
        if (A02 != null) goto L6;
        A02 = new C30675k();
    L6:
        return A02;
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public NativeAdViewAttributesApi createNativeAdViewAttributesApi() {
        return new JR();
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public NativeAdViewTypeApi createNativeAdViewTypeApi(final int r2) {
        return new C30685l(r2);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public NativeAdsManagerApi createNativeAdsManagerApi(Context r3, String r4, int r5) {
        return (NativeAdsManagerApi) C5M.A00(new C30695m(r3, r4, r5), NativeAdsManagerApi.class);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public NativeBannerAdApi createNativeBannerAdApi(NativeBannerAd r2, final NativeAdBaseApi r3) {
        return new C30735q(r3);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public NativeBannerAdViewApi createNativeBannerAdViewApi() {
        if (A03 != null) goto L6;
        A03 = new C30745r();
    L6:
        return A03;
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public NativeComponentTagApi createNativeComponentTagApi() {
        return new C30755s();
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public RewardedInterstitialAdApi createRewardedInterstitialAd(Context r3, String r4, RewardedInterstitialAd r5) {
        return (RewardedInterstitialAdApi) C5M.A00(new C30765t(r3, r4, r5), RewardedInterstitialAdApi.class);
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public RewardedVideoAdApi createRewardedVideoAd(Context r3, String r4, RewardedVideoAd r5) {
        return (RewardedVideoAdApi) C5M.A00(new C30805x(r3, r4, r5), RewardedVideoAdApi.class);
    }

    public static C30585b getBidderTokenProviderApi() {
        if (A04 != null) goto L5;
        A04 = new C30585b();
    L5:
        C30585b r3 = A04;
        if (A05[0].length() == 2) goto L10;
        A05[6] = "wbYWwuhs42I1eIPNPpozWjfLzFT5vnXv";
        return r3;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public InitApi getInitApi() {
        return A06;
    }

    @Override // com.facebook.ads.internal.dynamicloading.DynamicLoader
    public void maybeInitInternally(Context r2) {
        C8Y.A0A(C30595c.A09(r2));
    }
}
