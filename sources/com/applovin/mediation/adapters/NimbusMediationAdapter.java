package com.applovin.mediation.adapters;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.bg;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NimbusMediationAdapter extends MediationAdapterBase implements MaxAdViewAdapter {
    private static final AtomicBoolean initialized = null;
    private static bg nimbusApiService;
    private static MaxAdapter.InitializationStatus status;
    private AppLovinAdView loadedAdView;

    public class NimbusAdapterAdViewListener implements AppLovinAdLoadListener, AppLovinAdDisplayListener, AppLovinAdClickListener, AppLovinAdViewEventListener {
        private final MaxAdFormat adFormat;
        private final MaxAdViewAdapterListener listener;
        private final NimbusMediationAdapter parentAdapter;
        final /* synthetic */ NimbusMediationAdapter this$0;

        public NimbusAdapterAdViewListener(NimbusMediationAdapter r1, NimbusMediationAdapter r2, MaxAdFormat r3, MaxAdViewAdapterListener r4) {
            this.this$0 = r1;
            this.parentAdapter = r2;
            this.adFormat = r3;
            this.listener = r4;
        }

        public static /* synthetic */ void a(NimbusAdapterAdViewListener r0, AppLovinAd r1) {
            r0.lambda$adReceived$0(r1);
        }

        private /* synthetic */ void lambda$adReceived$0(AppLovinAd r6) {
            NimbusMediationAdapter.access$002(this.parentAdapter, new AppLovinAdView(this.parentAdapter.getWrappingSdk(), r6.getSize(), this.parentAdapter.getApplicationContext()));
            NimbusMediationAdapter.access$000(this.parentAdapter).setAdDisplayListener(this);
            NimbusMediationAdapter.access$000(this.parentAdapter).setAdClickListener(this);
            NimbusMediationAdapter.access$000(this.parentAdapter).setAdViewEventListener(this);
            this.listener.onAdViewAdLoaded(NimbusMediationAdapter.access$000(this.parentAdapter));
            NimbusMediationAdapter.access$000(this.parentAdapter).renderAd(r6);
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd r4) {
            this.parentAdapter.log(this.adFormat.getLabel() + " ad clicked");
            this.listener.onAdViewAdClicked(NimbusMediationAdapter.getExtraInfo(r4));
        }

        @Override // com.applovin.adview.AppLovinAdViewEventListener
        public void adClosedFullscreen(AppLovinAd r2, AppLovinAdView r3) {
            this.parentAdapter.log(this.adFormat.getLabel() + " ad collapsed");
            this.listener.onAdViewAdCollapsed();
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd r3) {
            this.parentAdapter.log(this.adFormat.getLabel() + " ad shown");
            this.listener.onAdViewAdDisplayed();
        }

        @Override // com.applovin.adview.AppLovinAdViewEventListener
        public void adFailedToDisplay(AppLovinAd r2, AppLovinAdView r3, AppLovinAdViewDisplayErrorCode r4) {
            this.parentAdapter.log(this.adFormat.getLabel() + " failed to display with error code: " + r4);
            this.listener.onAdViewAdDisplayFailed(MaxAdapterError.UNSPECIFIED);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd r4) {
            this.parentAdapter.log(this.adFormat.getLabel() + " ad hidden");
            this.listener.onAdViewAdHidden(NimbusMediationAdapter.getExtraInfo(r4));
        }

        @Override // com.applovin.adview.AppLovinAdViewEventListener
        public void adLeftApplication(AppLovinAd r2, AppLovinAdView r3) {
            this.parentAdapter.log(this.adFormat.getLabel() + " ad left application");
        }

        @Override // com.applovin.adview.AppLovinAdViewEventListener
        public void adOpenedFullscreen(AppLovinAd r2, AppLovinAdView r3) {
            this.parentAdapter.log(this.adFormat.getLabel() + " ad expanded");
            this.listener.onAdViewAdExpanded();
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(final AppLovinAd r4) {
            this.parentAdapter.log(this.adFormat.getLabel() + " ad loaded");
            AppLovinSdkUtils.runOnUiThread(new b(this, r4));
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int r4) {
            MaxAdapterError r5 = NimbusMediationAdapter.toMaxError(r4);
            this.parentAdapter.log(this.adFormat.getLabel() + " ad failed to load with error code: " + r5);
            this.listener.onAdViewAdLoadFailed(r5);
        }
    }

    static {
        initialized = new AtomicBoolean();
    }

    public NimbusMediationAdapter(AppLovinSdk r1) {
        super(r1);
    }

    static /* synthetic */ AppLovinAdView access$000(NimbusMediationAdapter r0) {
        return r0.loadedAdView;
    }

    static /* synthetic */ AppLovinAdView access$002(NimbusMediationAdapter r0, AppLovinAdView r1) {
        r0.loadedAdView = r1;
        return r1;
    }

    protected static Bundle getExtraInfo(AppLovinAd r2) {
        Bundle r0 = new Bundle(1);
        r0.putBundle("ad_values", ((AppLovinAdImpl) r2).getMAXAdValues());
        return r0;
    }

    protected static MaxAdapterError toMaxError(int r4) {
        if (r4 != (-1009)) goto L6;
        MaxAdapterError r0 = MaxAdapterError.NO_CONNECTION;
    L13:
        return new MaxAdapterError(r0.getCode(), r0.getErrorMessage(), r4, "");
    L6:
        if (r4 != 204) goto L9;
        r0 = MaxAdapterError.NO_FILL;
        goto L13
    L9:
        if (r4 < 500) goto L11;
        r0 = MaxAdapterError.SERVER_ERROR;
        goto L13
    L11:
        r0 = MaxAdapterError.UNSPECIFIED;
        goto L13
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getAdapterVersion() {
        return "1.0.0.0";
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getSdkVersion() {
        return "2.0.0";
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void initialize(MaxAdapterInitializationParameters r5, Activity r6, MaxAdapter.OnCompletionListener r7) {
        if (initialized.compareAndSet(false, true) == true) goto L14;
        r7.onCompletion(status, null);
        return;
    L14:
        JSONObject r1 = new JSONObject(r5.getServerParameters().getString(HiAnalyticsConstant.BI_KEY_APP_ID, ""));     // Catch: JSONException -> L11
        String r8 = JsonUtils.getString(r1, "api_key", null);     // Catch: JSONException -> L11
        String r2 = JsonUtils.getString(r1, "pub_id", null);     // Catch: JSONException -> L11
        String r0 = JsonUtils.getString(r1, "base_url", null);     // Catch: JSONException -> L11
        if (TextUtils.isEmpty(r8) == false) goto L10;
        MaxAdapter.InitializationStatus r9 = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
        status = r9;
        String r10 = "API Key cannot be null.";
    L8:
        r7.onCompletion(r9, r10);
        return;
    L10:
        status = MaxAdapter.InitializationStatus.INITIALIZING;
        bg r11 = new bg(r8, r2, r0, getWrappingSdk().a());
        nimbusApiService = r11;
        r11.a(r5);
        log("Nimbus API successfully initialized");
        status = MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS;
        return;
    L11:
        r9 = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
        status = r9;
        r10 = "Failed to serialize app id json string.";
        goto L8
    }

    @Override // com.applovin.mediation.adapter.MaxAdViewAdapter
    public void loadAdViewAd(MaxAdapterResponseParameters r2, MaxAdFormat r3, Activity r4, MaxAdViewAdapterListener r5) {
        if (nimbusApiService != null) goto L6;
        log("Nimbus Service is not initialized");
        r5.onAdViewAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
        return;
    L6:
        log("Loading mediated " + r3.getLabel() + " ad: " + r2.getThirdPartyAdPlacementId() + "...");
        nimbusApiService.a(r2, r3, new NimbusAdapterAdViewListener(this, this, r3, r5));
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void onDestroy() {
        AppLovinAdView r0 = this.loadedAdView;
        if (r0 == null) goto L6;
        r0.destroy();
        this.loadedAdView = null;
        return;
    }
}
