package com.applovin.mediation.adapters;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.ul;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinSdk;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TaboolaMediationAdapter extends MediationAdapterBase {
    private static final AtomicBoolean initialized = null;
    private static MaxAdapter.InitializationStatus status;
    private static ul taboolaApiService;
    private AppLovinNativeAd loadedNativeAd;

    private class MaxAppLovinNativeAd extends MaxNativeAd {
        final /* synthetic */ TaboolaMediationAdapter this$0;

        public MaxAppLovinNativeAd(TaboolaMediationAdapter r1, MaxNativeAd.Builder r2) {
            this.this$0 = r1;
            super(r2);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAd
        public void prepareViewForInteraction(MaxNativeAdView r6) {
            AppLovinNativeAdImpl r0 = (AppLovinNativeAdImpl) TaboolaMediationAdapter.access$100(this.this$0);
            if (r0 != null) goto L6;
            this.this$0.e("Failed to register native ad view for interaction. Native ad is null");
            return;
        L6:
            this.this$0.d("Preparing view for interaction: " + r6);
            ArrayList r1 = new ArrayList(4);
            if (StringUtils.isValidString(getTitle()) == false) goto L12;
            if (r6.getTitleTextView() == null) goto L12;
            this.this$0.d("Adding title TextView: " + r6.getTitleTextView());
            r1.add(r6.getTitleTextView());
        L12:
            if (StringUtils.isValidString(getBody()) == false) goto L17;
            if (r6.getBodyTextView() == null) goto L17;
            this.this$0.d("Adding body TextView: " + r6.getBodyTextView());
            r1.add(r6.getBodyTextView());
        L17:
            if (StringUtils.isValidString(getCallToAction()) == false) goto L22;
            if (r6.getCallToActionButton() == null) goto L22;
            this.this$0.d("Adding CTA button: " + r6.getCallToActionButton());
            this.this$0.d("CTA button is clickable: " + r6.getCallToActionButton().isClickable());
            this.this$0.d("CTA button is enabled: " + r6.getCallToActionButton().isEnabled());
            this.this$0.d("CTA button has onClickListeners: " + r6.getCallToActionButton().hasOnClickListeners());
            r1.add(r6.getCallToActionButton());
        L22:
            if (getIcon() != null) goto L24;
        L26:
            r0.registerViewsForInteraction(r1, r6);
            return;
        L24:
            if (r6.getIconImageView() == null) goto L26;
            this.this$0.d("Adding icon image view: " + r6.getIconImageView());
            r1.add(r6.getIconImageView());
            goto L26
        }
    }

    static {
        initialized = new AtomicBoolean();
    }

    public TaboolaMediationAdapter(AppLovinSdk r1) {
        super(r1);
    }

    static /* synthetic */ MaxAdapter.InitializationStatus access$000() {
        return status;
    }

    static /* synthetic */ MaxAdapter.InitializationStatus access$002(MaxAdapter.InitializationStatus r0) {
        status = r0;
        return r0;
    }

    static /* synthetic */ AppLovinNativeAd access$100(TaboolaMediationAdapter r0) {
        return r0.loadedNativeAd;
    }

    static /* synthetic */ AppLovinNativeAd access$102(TaboolaMediationAdapter r0, AppLovinNativeAd r1) {
        r0.loadedNativeAd = r1;
        return r1;
    }

    protected static Bundle getExtraInfo(AppLovinAd r2) {
        Bundle r0 = new Bundle(1);
        r0.putBundle("ad_values", ((AppLovinAdImpl) r2).getMAXAdValues());
        return r0;
    }

    protected static MaxAdapterError toMaxError(AppLovinError r4) {
        if (r4.getCode() != (-1009)) goto L6;
        MaxAdapterError r0 = MaxAdapterError.NO_CONNECTION;
    L13:
        return new MaxAdapterError(r0.getCode(), r0.getErrorMessage(), r4.getCode(), r4.getMessage());
    L6:
        if (r4.getCode() != 204) goto L9;
        r0 = MaxAdapterError.NO_FILL;
        goto L13
    L9:
        if (r4.getCode() < 500) goto L11;
        r0 = MaxAdapterError.SERVER_ERROR;
        goto L13
    L11:
        r0 = MaxAdapterError.UNSPECIFIED;
        goto L13
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getAdapterVersion() {
        return "2.0.0";
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getSdkVersion() {
        return "2.0";
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void initialize(MaxAdapterInitializationParameters r5, Activity r6, final MaxAdapter.OnCompletionListener r7) {
        if (initialized.compareAndSet(false, true) == true) goto L17;
        r7.onCompletion(status, null);
        return;
    L17:
        JSONObject r1 = new JSONObject(r5.getServerParameters().getString(HiAnalyticsConstant.BI_KEY_APP_ID, ""));     // Catch: JSONException -> L14
        String r8 = JsonUtils.getString(r1, "pub_id", null);     // Catch: JSONException -> L14
        String r2 = JsonUtils.getString(r1, "api_key", null);     // Catch: JSONException -> L14
        String r0 = JsonUtils.getString(r1, "base_url", null);     // Catch: JSONException -> L14
        if (TextUtils.isEmpty(r2) == false) goto L8;
    L11:
        MaxAdapter.InitializationStatus r9 = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
        status = r9;
        String r10 = "API Key or Publisher ID cannot be null.";
    L12:
        r7.onCompletion(r9, r10);
        return;
    L8:
        if (TextUtils.isEmpty(r8) == true) goto L11;
        status = MaxAdapter.InitializationStatus.INITIALIZING;
        ul r3 = new ul(r2, r8, r0, getWrappingSdk().a());
        taboolaApiService = r3;
        r3.a(r5, new AnonymousClass1(this, r7));
        return;
    L14:
        r9 = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
        status = r9;
        r10 = "Failed to serialize app id json string.";
        goto L12
    }

    @Override // com.applovin.mediation.adapters.MediationAdapterBase, com.applovin.mediation.adapter.MaxNativeAdAdapter
    public void loadNativeAd(final MaxAdapterResponseParameters r3, Activity r4, final MaxNativeAdAdapterListener r5) {
        if (taboolaApiService != null) goto L6;
        log("Taboola Service is not initialized");
        r5.onNativeAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
        return;
    L6:
        final String r6 = r3.getThirdPartyAdPlacementId();
        d("Loading native ad: " + r6 + "...");
        taboolaApiService.a(r3, new AnonymousClass2(this, r6, r3, r5));
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void onDestroy() {
        AppLovinNativeAd r0 = this.loadedNativeAd;
        if ((r0 instanceof AppLovinNativeAdImpl) == false) goto L6;
        ((AppLovinNativeAdImpl) r0).destroy();
        this.loadedNativeAd = null;
        return;
    }
}
