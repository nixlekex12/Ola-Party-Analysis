package com.applovin.impl.sdk.nativeAd;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.ar;
import com.applovin.impl.bc;
import com.applovin.impl.bq;
import com.applovin.impl.cr;
import com.applovin.impl.ig;
import com.applovin.impl.lg;
import com.applovin.impl.ng;
import com.applovin.impl.oj;
import com.applovin.impl.ql;
import com.applovin.impl.s;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.up;
import com.applovin.impl.x3;
import com.applovin.impl.zp;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinNativeAdImpl extends AppLovinAdBase implements AppLovinNativeAd, View.OnClickListener, AppLovinTouchToClickListener.OnClickListener {
    private final lg adEventTracker;
    private final String advertiser;
    private final String body;
    private final String callToAction;
    private final Uri clickDestinationBackupUri;
    private final Uri clickDestinationUri;
    private final List<String> clickTrackingUrls;
    private AppLovinNativeAdEventListener eventListener;
    private Uri iconUri;
    private final List<com.applovin.impl.sdk.network.e> impressionRequests;
    private final AtomicBoolean impressionTracked;
    private final List<String> jsTrackers;
    private Uri mainImageUri;
    private AppLovinMediaView mediaView;
    private ViewGroup nativeAdView;
    private final b onAttachStateChangeHandler;
    private AppLovinOptionsView optionsView;
    private Uri privacyDestinationUri;
    private Uri privacyIconUri;
    private final List<View> registeredViews;
    private final Double starRating;
    private final String tag;
    private final String title;
    private final bq vastAd;

    @Nullable
    private View videoView;
    private final c viewableMRC100Callback;
    private cr viewableMRC100Tracker;
    private final c viewableMRC50Callback;
    private cr viewableMRC50Tracker;

    @Nullable
    private c viewableVideoMRC50Callback;

    @Nullable
    private cr viewableVideoMRC50Tracker;

    public static class Builder {
        private final JSONObject adObject;
        private String advertiser;
        private String body;
        private String callToAction;
        private Uri clickDestinationBackupUri;
        private Uri clickDestinationUri;
        private List<String> clickTrackingUrls;
        private final JSONObject fullResponse;
        private Uri iconUri;
        private List<com.applovin.impl.sdk.network.e> impressionRequests;
        private List<String> jsTrackers;
        private Uri mainImageUri;
        private Uri privacyDestinationUri;
        private Uri privacyIconUri;
        private final k sdk;
        private Double starRating;
        private String title;
        private bq vastAd;
        private List<com.applovin.impl.sdk.network.e> viewableMRC100Requests;
        private List<com.applovin.impl.sdk.network.e> viewableMRC50Requests;
        private List<com.applovin.impl.sdk.network.e> viewableVideo50Requests;

        public Builder(JSONObject r1, JSONObject r2, k r3) {
            this.adObject = r1;
            this.fullResponse = r2;
            this.sdk = r3;
        }

        static /* synthetic */ JSONObject access$000(Builder r0) {
            return r0.adObject;
        }

        static /* synthetic */ JSONObject access$100(Builder r0) {
            return r0.fullResponse;
        }

        static /* synthetic */ bq access$1000(Builder r0) {
            return r0.vastAd;
        }

        static /* synthetic */ Uri access$1100(Builder r0) {
            return r0.clickDestinationUri;
        }

        static /* synthetic */ Uri access$1200(Builder r0) {
            return r0.clickDestinationBackupUri;
        }

        static /* synthetic */ List access$1300(Builder r0) {
            return r0.clickTrackingUrls;
        }

        static /* synthetic */ List access$1400(Builder r0) {
            return r0.jsTrackers;
        }

        static /* synthetic */ List access$1500(Builder r0) {
            return r0.impressionRequests;
        }

        static /* synthetic */ Double access$1600(Builder r0) {
            return r0.starRating;
        }

        static /* synthetic */ Uri access$1700(Builder r0) {
            return r0.privacyDestinationUri;
        }

        static /* synthetic */ List access$1800(Builder r0) {
            return r0.viewableMRC50Requests;
        }

        static /* synthetic */ List access$1900(Builder r0) {
            return r0.viewableMRC100Requests;
        }

        static /* synthetic */ k access$200(Builder r0) {
            return r0.sdk;
        }

        static /* synthetic */ List access$2000(Builder r0) {
            return r0.viewableVideo50Requests;
        }

        static /* synthetic */ String access$300(Builder r0) {
            return r0.title;
        }

        static /* synthetic */ String access$400(Builder r0) {
            return r0.advertiser;
        }

        static /* synthetic */ String access$500(Builder r0) {
            return r0.body;
        }

        static /* synthetic */ String access$600(Builder r0) {
            return r0.callToAction;
        }

        static /* synthetic */ Uri access$700(Builder r0) {
            return r0.iconUri;
        }

        static /* synthetic */ Uri access$800(Builder r0) {
            return r0.mainImageUri;
        }

        static /* synthetic */ Uri access$900(Builder r0) {
            return r0.privacyIconUri;
        }

        public AppLovinNativeAdImpl build() {
            return new AppLovinNativeAdImpl(this, null);
        }

        public Builder setAdvertiser(String r1) {
            this.advertiser = r1;
            return this;
        }

        public Builder setBody(String r1) {
            this.body = r1;
            return this;
        }

        public Builder setCallToAction(String r1) {
            this.callToAction = r1;
            return this;
        }

        public Builder setClickDestinationBackupUri(Uri r1) {
            this.clickDestinationBackupUri = r1;
            return this;
        }

        public Builder setClickDestinationUri(Uri r1) {
            this.clickDestinationUri = r1;
            return this;
        }

        public Builder setClickTrackingUrls(List<String> r1) {
            this.clickTrackingUrls = r1;
            return this;
        }

        public Builder setIconUri(Uri r1) {
            this.iconUri = r1;
            return this;
        }

        public Builder setImpressionRequests(List<com.applovin.impl.sdk.network.e> r1) {
            this.impressionRequests = r1;
            return this;
        }

        public Builder setJsTrackers(List<String> r1) {
            this.jsTrackers = r1;
            return this;
        }

        public Builder setMainImageUri(Uri r1) {
            this.mainImageUri = r1;
            return this;
        }

        public Builder setPrivacyDestinationUri(Uri r1) {
            this.privacyDestinationUri = r1;
            return this;
        }

        public Builder setPrivacyIconUri(Uri r1) {
            this.privacyIconUri = r1;
            return this;
        }

        public Builder setStarRating(Double r1) {
            this.starRating = r1;
            return this;
        }

        public Builder setTitle(String r1) {
            this.title = r1;
            return this;
        }

        public Builder setVastAd(bq r1) {
            this.vastAd = r1;
            return this;
        }

        public Builder setViewableMRC100Requests(List<com.applovin.impl.sdk.network.e> r1) {
            this.viewableMRC100Requests = r1;
            return this;
        }

        public Builder setViewableMRC50Requests(List<com.applovin.impl.sdk.network.e> r1) {
            this.viewableMRC50Requests = r1;
            return this;
        }

        public Builder setViewableVideo50Requests(List<com.applovin.impl.sdk.network.e> r1) {
            this.viewableVideo50Requests = r1;
            return this;
        }
    }

    class a implements ArrayService.DirectDownloadListener {
        final /* synthetic */ Uri a;
        final /* synthetic */ Uri b;
        final /* synthetic */ Context c;
        final /* synthetic */ AppLovinNativeAdImpl d;

        a(AppLovinNativeAdImpl r1, Uri r2, Uri r3, Context r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onAppDetailsDismissed() {
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onAppDetailsDisplayed() {
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onFailure() {
            AppLovinNativeAdImpl.access$2100(this.d, this.a, this.b, this.c);
        }
    }

    private static class b implements View.OnAttachStateChangeListener {
        private final AppLovinNativeAdImpl a;

        public b(AppLovinNativeAdImpl r1) {
            this.a = r1;
        }

        public AppLovinNativeAdImpl a() {
            return this.a;
        }

        protected boolean a(Object r1) {
            return r1 instanceof b;
        }

        public boolean equals(Object r4) {
            if (r4 != this) goto L6;
            return true;
        L6:
            if ((r4 instanceof b) == true) goto L8;
            return false;
        L8:
            b r5 = (b) r4;
            if (r5.a(this) == true) goto L11;
            return false;
        L11:
            AppLovinNativeAdImpl r1 = a();
            AppLovinNativeAdImpl r6 = r5.a();
            if (r1 != null) goto L16;
            if (r6 != null) goto L17;
        L18:
            return true;
        L17:
            return false;
        L16:
            if (r1.equals(r6) == true) goto L18;
            goto L17
        }

        public int hashCode() {
            AppLovinNativeAdImpl r0 = a();
            if (r0 != null) goto L5;
            int r1 = 43;
        L7:
            return r1 + 59;
        L5:
            r1 = r0.hashCode();
            goto L7
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r2) {
            AppLovinNativeAdImpl.access$2300(this.a, r2);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r1) {
        }

        public String toString() {
            return "AppLovinNativeAdImpl.OnAttachStateChangeHandler(ad=" + a() + ")";
        }
    }

    private class c implements cr.a {
        private final List a;
        final /* synthetic */ AppLovinNativeAdImpl b;

        public c(AppLovinNativeAdImpl r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        public List a() {
            return this.a;
        }

        protected boolean a(Object r1) {
            return r1 instanceof c;
        }

        public boolean equals(Object r4) {
            if (r4 != this) goto L6;
            return true;
        L6:
            if ((r4 instanceof c) == true) goto L8;
            return false;
        L8:
            c r5 = (c) r4;
            if (r5.a(this) == true) goto L11;
            return false;
        L11:
            List r1 = a();
            List r6 = r5.a();
            if (r1 != null) goto L16;
            if (r6 != null) goto L17;
        L18:
            return true;
        L17:
            return false;
        L16:
            if (r1.equals(r6) == true) goto L18;
            goto L17
        }

        public int hashCode() {
            List r0 = a();
            if (r0 != null) goto L5;
            int r1 = 43;
        L7:
            return r1 + 59;
        L5:
            r1 = r0.hashCode();
            goto L7
        }

        @Override // com.applovin.impl.cr.a
        public void onLogVisibilityImpression() {
            Iterator r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            com.applovin.impl.sdk.network.e r1 = (com.applovin.impl.sdk.network.e) r0.next();
            AppLovinNativeAdImpl.access$2200(this.b).a0().dispatchPostbackRequest(r1, null);
            goto L4
        }

        public String toString() {
            return "AppLovinNativeAdImpl.VisibilityCallback(requests=" + a() + ")";
        }
    }

    private AppLovinNativeAdImpl(Builder r8) {
        super(Builder.access$000(r8), Builder.access$100(r8), Builder.access$200(r8));
        this.impressionTracked = new AtomicBoolean();
        this.registeredViews = new ArrayList();
        this.onAttachStateChangeHandler = new b(this);
        this.adEventTracker = new lg(this);
        this.title = Builder.access$300(r8);
        this.advertiser = Builder.access$400(r8);
        this.body = Builder.access$500(r8);
        this.callToAction = Builder.access$600(r8);
        this.iconUri = Builder.access$700(r8);
        this.mainImageUri = Builder.access$800(r8);
        this.privacyIconUri = Builder.access$900(r8);
        bq r0 = Builder.access$1000(r8);
        this.vastAd = r0;
        this.clickDestinationUri = Builder.access$1100(r8);
        this.clickDestinationBackupUri = Builder.access$1200(r8);
        this.clickTrackingUrls = Builder.access$1300(r8);
        this.jsTrackers = Builder.access$1400(r8);
        this.impressionRequests = Builder.access$1500(r8);
        Double r1 = Builder.access$1600(r8);
        if (r1 != null) goto L5;
    L7:
        r1 = null;
    L8:
        this.starRating = r1;
        if (Builder.access$1700(r8) == null) goto L13;
        Uri r2 = Builder.access$1700(r8);
    L11:
        this.privacyDestinationUri = r2;
    L17:
        this.viewableMRC50Callback = new c(this, Builder.access$1800(r8));
        this.viewableMRC100Callback = new c(this, Builder.access$1900(r8));
        if (r0 != null) goto L20;
    L22:
        this.tag = "AppLovinNativeAd:" + getAdIdNumber();
        return;
    L20:
        if (r0.hasVideoUrl() == false) goto L22;
        this.viewableVideoMRC50Callback = new c(this, Builder.access$2000(r8));
        goto L22
    L13:
        if (isDspAd() == true) goto L15;
    L16:
        r2 = Uri.parse("https://www.applovin.com/privacy/");
        goto L11
    L15:
        if (getSdk().n0().c() == false) goto L17;
    L5:
        if (r1.doubleValue() < 3.0d) goto L7;
        goto L7
    }

    /* synthetic */ AppLovinNativeAdImpl(Builder r1, a r2) {
        this(r1);
    }

    public static /* synthetic */ List a(AppLovinNativeAdImpl r0, JSONArray r1) {
        return r0.lambda$getOpenMeasurementVerificationScriptResources$1(r1);
    }

    static /* synthetic */ void access$2100(AppLovinNativeAdImpl r0, Uri r1, Uri r2, Context r3) {
        r0.launchUri(r1, r2, r3);
    }

    static /* synthetic */ k access$2200(AppLovinNativeAdImpl r0) {
        return r0.sdk;
    }

    static /* synthetic */ void access$2300(AppLovinNativeAdImpl r0, View r1) {
        r0.maybeHandleOnAttachedToWindow(r1);
    }

    private List<s> getDirectClickTrackingPostbacks() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        JSONObject r2 = getJsonObjectFromAdObject("click_tracking_urls", new JSONObject());     // Catch: Throwable -> L11
        String r3 = getStringFromAdObject("click_tracking_url", null);     // Catch: Throwable -> L11
        List<s> r4 = zp.a(r2, getClCode(), r3, this.sdk);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r4;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r0.a(new e(this));
    }

    private List<String> getPrivacySandboxClickAttributionUrls() {
        return getStringListFromAdObject("privacy_sandbox_click_attribution_urls", Collections.emptyList());
    }

    private List<String> getPrivacySandboxImpressionAttributionUrls() {
        return getStringListFromAdObject("privacy_sandbox_impression_attribution_urls", Collections.emptyList());
    }

    private void handleNativeAdClick(Uri r5, @Nullable Uri r6, Context r7) {
        Iterator<String> r0 = this.clickTrackingUrls.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        String r1 = r0.next();
        this.sdk.a0().dispatchPostbackAsync(r1, null);
        goto L4
    L6:
        bc.b(this.eventListener, this);
        if (isDirectDownloadEnabled() == false) goto L9;
        this.sdk.l().startDirectInstallOrDownloadProcess(this, null, new a(this, r5, r6, r7));
        return;
    L9:
        launchUri(r5, r6, r7);
    }

    private boolean isDspAd() {
        return "ortb".equalsIgnoreCase(getType());
    }

    private /* synthetic */ List lambda$getDirectClickTrackingPostbacks$0(ql r4) {
        JSONObject r0 = r4.a("click_tracking_urls", new JSONObject());
        String r5 = r4.a("click_tracking_url", null);
        return zp.a(r0, getClCode(), r5, this.sdk);
    }

    private static /* synthetic */ Bundle lambda$getDirectDownloadParameters$3(ql r2) {
        return JsonUtils.toBundle(r2.a("ah_parameters", null));
    }

    private /* synthetic */ List lambda$getOpenMeasurementVerificationScriptResources$1(JSONArray r8) {
        if (r8 == null) goto L4;
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L7:
        if (r1 >= r8.length()) goto L22;
        JSONObject r3 = JsonUtils.getJSONObject(r8, r1, null);
        URL r5 = new URL(JsonUtils.getString(r3, RemoteMessageConst.Notification.URL, null));     // Catch: Throwable -> L17
        String r4 = JsonUtils.getString(r3, "vendor_key", null);     // Catch: Throwable -> L17
        String r2 = JsonUtils.getString(r3, "parameters", null);     // Catch: Throwable -> L17
        if (StringUtils.isValidString(r4) == true) goto L12;
    L15:
        VerificationScriptResource r6 = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(r5);     // Catch: Throwable -> L17
    L14:
        r0.add(r6);     // Catch: Throwable -> L17
    L21:
        r1 = r1 + 1;
        goto L7
    L12:
        if (StringUtils.isValidString(r2) == false) goto L15;
        r6 = VerificationScriptResource.createVerificationScriptResourceWithParameters(r4, r5, r2);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        this.sdk.L();
        if (t.a() == false) goto L21;
        this.sdk.L().a(this.tag, "Failed to parse OMID verification script resource", th);
        goto L21
    L22:
        return r0;
    L4:
        return Collections.emptyList();
    }

    private static /* synthetic */ List lambda$getOpenMeasurementVerificationScriptResources$2(androidx.arch.core.util.a r2, ql r3) {
        return (List) r2.apply(r3.a("omid_verification_script_resources", null));
    }

    private void launchUri(Uri r3, @Nullable Uri r4, Context r5) {
        if (up.a(r3, r5, this.sdk) == false) goto L8;
        this.sdk.L();
        if (t.a() == false) goto L13;
        this.sdk.L().a(this.tag, "Opening URL: " + r3);
        return;
    L13:
        return;
    L8:
        if (up.a(r4, r5, this.sdk) == false) goto L15;
        this.sdk.L();
        if (t.a() == false) goto L16;
        this.sdk.L().a(this.tag, "Opening backup URL: " + r4);
        return;
    L16:
        return;
    }

    private void maybeHandleOnAttachedToWindow(View r19) {
        if (this.impressionTracked.compareAndSet(false, true) == false) goto L25;
        cr r2 = new cr(this.nativeAdView, this.sdk, this.viewableMRC50Callback);
        this.viewableMRC50Tracker = r2;
        TimeUnit r1 = TimeUnit.SECONDS;
        r2.a(0, 50.0f, 50.0f, r1.toMillis(1), this.nativeAdView);
        cr r11 = new cr(this.nativeAdView, this.sdk, this.viewableMRC100Callback);
        this.viewableMRC100Tracker = r11;
        r11.a(0, 100.0f, 100.0f, r1.toMillis(1), this.nativeAdView);
        bq r3 = this.vastAd;
        if (r3 != null) goto L7;
    L9:
        List<String> r4 = this.jsTrackers;
        if (r4 == null) goto L15;
        Iterator<String> r5 = r4.iterator();
    L13:
        if (r5.hasNext() == false) goto L15;
        String r6 = r5.next();
        this.sdk.u0().b(r6);
    L15:
        Iterator<com.applovin.impl.sdk.network.e> r7 = this.impressionRequests.iterator();
    L17:
        if (r7.hasNext() == false) goto L19;
        com.applovin.impl.sdk.network.e r8 = r7.next();
        this.sdk.a0().dispatchPostbackRequest(r8, null);
        goto L17
    L19:
        this.adEventTracker.a(r19);
        this.adEventTracker.g();
        if (this.sdk.b0() == null) goto L26;
        this.sdk.b0().b(getPrivacySandboxImpressionAttributionUrls());
        return;
    L26:
        return;
    L7:
        if (r3.hasVideoUrl() == false) goto L9;
        cr r9 = new cr(this.nativeAdView, this.sdk, this.viewableVideoMRC50Callback);
        this.viewableVideoMRC50Tracker = r9;
        r9.a(0, 50.0f, 50.0f, r1.toMillis(2), this.videoView);
        goto L9
    }

    public static /* synthetic */ Bundle x(ql r0) {
        return lambda$getDirectDownloadParameters$3(r0);
    }

    public static /* synthetic */ List y(AppLovinNativeAdImpl r0, ql r1) {
        return r0.lambda$getDirectClickTrackingPostbacks$0(r1);
    }

    public static /* synthetic */ List z(androidx.arch.core.util.a r0, ql r1) {
        return lambda$getOpenMeasurementVerificationScriptResources$2(r0, r1);
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public void destroy() {
        unregisterViewsForInteraction();
        this.eventListener = null;
        this.adEventTracker.f();
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public /* bridge */ /* synthetic */ ig getAdEventTracker() {
        return getAdEventTracker();
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public lg getAdEventTracker() {
        return this.adEventTracker;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.sdk.AppLovinAd
    public long getAdIdNumber() {
        return getLongFromAdObject("ad_id", -1);
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getAdvertiser() {
        return this.advertiser;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getBody() {
        return this.body;
    }

    @Nullable
    public String getCachePrefix() {
        return getStringFromAdObject("cache_prefix", null);
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getCallToAction() {
        return this.callToAction;
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public Bundle getDirectDownloadParameters() {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L7;
        return (Bundle) r0.a(new f());
    L7:
        return JsonUtils.toBundle(getJsonObjectFromAdObject("ah_parameters", null));
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    @Nullable
    public String getDirectDownloadToken() {
        return getStringFromAdObject("ah_dd_token", null);
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public Uri getIconUri() {
        return this.iconUri;
    }

    public Uri getMainImageUri() {
        return this.mainImageUri;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public AppLovinMediaView getMediaView() {
        return this.mediaView;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    @Nullable
    public String getOpenMeasurementContentUrl() {
        return getStringFromAdObject("omid_content_url", null);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public String getOpenMeasurementCustomReferenceData() {
        return getStringFromAdObject("omid_custom_ref_data", "");
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public List<VerificationScriptResource> getOpenMeasurementVerificationScriptResources() {
        if (this.sdk.Y().e() == false) goto L6;
        URL r0 = ng.b();
        return Collections.singletonList(VerificationScriptResource.createVerificationScriptResourceWithParameters(ng.c(), r0, ng.a()));
    L6:
        final androidx.arch.core.util.a r1 = new com.applovin.impl.sdk.nativeAd.c(this);
        ql r2 = this.synchronizedAdObject;
        if (r2 != null) goto L9;
        Object r3 = this.adObjectLock;
        monitor-enter(r3);
        List<VerificationScriptResource> r4 = (List) r1.apply(getJsonArrayFromAdObject("omid_verification_script_resources", null));     // Catch: Throwable -> L15
        monitor-exit(r3);     // Catch: Throwable -> L15
        return r4;
    L15:
        th = move-exception;
        throw th;
    L9:
        return (List) r2.a(new d(r1));
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public AppLovinOptionsView getOptionsView() {
        return this.optionsView;
    }

    public Uri getPrivacyDestinationUri() {
        return this.privacyDestinationUri;
    }

    public Uri getPrivacyIconUri() {
        return this.privacyIconUri;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public Double getStarRating() {
        return this.starRating;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return getStringFromAdObject("type", "undefined");
    }

    public bq getVastAd() {
        return this.vastAd;
    }

    protected void handleNativeAdClick(Uri r3, @Nullable Uri r4, MotionEvent r5, Context r6) {
        if (this.sdk.b0() == null) goto L5;
        this.sdk.b0().b(getPrivacySandboxClickAttributionUrls(), r5);
    L5:
        handleNativeAdClick(r3, r4, r6);
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public boolean isDirectDownloadEnabled() {
        return StringUtils.isValidString(getDirectDownloadToken());
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public boolean isOpenMeasurementEnabled() {
        if (this.sdk.Y().e() == false) goto L7;
        return true;
    L7:
        return getBooleanFromAdObject("omsdk_enabled", Boolean.FALSE);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r4) {
        this.sdk.L();
        if (t.a() == false) goto L5;
        this.sdk.L().a(this.tag, "Handle view clicked");
    L5:
        this.sdk.i().maybeSubmitPersistentPostbacks(getDirectClickTrackingPostbacks());
        if (((Boolean) this.sdk.a(oj.N)).booleanValue() == false) goto L10;
        Context r0 = ar.a(this.nativeAdView, this.sdk);
        if (r0 == null) goto L10;
    L11:
        handleNativeAdClick(this.clickDestinationUri, this.clickDestinationBackupUri, r0);
        return;
    L10:
        r0 = r4.getContext();
        goto L11
    }

    @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
    public void onClick(View r4, MotionEvent r5) {
        this.sdk.L();
        if (t.a() == false) goto L5;
        this.sdk.L().a(this.tag, "Handle view clicked");
    L5:
        this.sdk.i().maybeSubmitPersistentPostbacks(getDirectClickTrackingPostbacks());
        if (((Boolean) this.sdk.a(oj.N)).booleanValue() == false) goto L10;
        Context r0 = ar.a(this.nativeAdView, this.sdk);
        if (r0 == null) goto L10;
    L11:
        handleNativeAdClick(this.clickDestinationUri, this.clickDestinationBackupUri, r5, r0);
        return;
    L10:
        r0 = r4.getContext();
        goto L11
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public void registerViewsForInteraction(List<View> r6, ViewGroup r7) {
        this.nativeAdView = r7;
        if (x3.e() == false) goto L8;
        if (this.nativeAdView.isAttachedToWindow() == false) goto L8;
    L6:
        maybeHandleOnAttachedToWindow(this.nativeAdView);
    L13:
        this.sdk.L();
        if (t.a() == false) goto L17;
        this.sdk.L().a(this.tag, "Registered ad view for impressions: " + this.nativeAdView);
    L17:
        if (this.clickDestinationUri == null) goto L19;
    L24:
        Iterator<View> r8 = r6.iterator();
    L26:
        if (r8.hasNext() == false) goto L56;
        View r0 = r8.next();
        if (r0.hasOnClickListeners() == false) goto L33;
        this.sdk.L();
        if (t.a() == false) goto L33;
        this.sdk.L().k(this.tag, "View has an onClickListener already - " + r0);
    L33:
        if (r0.isClickable() == true) goto L38;
        this.sdk.L();
        if (t.a() == false) goto L38;
        this.sdk.L().k(this.tag, "View is not clickable - " + r0);
    L38:
        if (r0.isEnabled() == true) goto L43;
        this.sdk.L();
        if (t.a() == false) goto L43;
        this.sdk.L().b(this.tag, "View is not enabled - " + r0);
    L43:
        if ((r0 instanceof Button) == false) goto L47;
        this.sdk.L();
        if (t.a() == false) goto L52;
        t r1 = this.sdk.L();
        String r2 = this.tag;
        StringBuilder r3 = new StringBuilder();
        String r4 = "Registering click for button: ";
    L50:
        r3.append(r4);
        r3.append(r0);
        r1.a(r2, r3.toString());
    L52:
        if (((Boolean) this.sdk.a(oj.S2)).booleanValue() == false) goto L54;
        r0.setOnTouchListener(new AppLovinTouchToClickListener(this.sdk, oj.D0, r7.getContext(), this));
    L55:
        this.registeredViews.add(r0);
        goto L26
    L54:
        r0.setOnClickListener(this);
        goto L55
    L47:
        this.sdk.L();
        if (t.a() == false) goto L52;
        r1 = this.sdk.L();
        r2 = this.tag;
        r3 = new StringBuilder();
        r4 = "Registering click for view: ";
        goto L50
    L56:
        this.sdk.L();
        if (t.a() == false) goto L64;
        this.sdk.L().a(this.tag, "Registered views: " + this.registeredViews);
        return;
    L64:
        return;
    L19:
        if (this.clickDestinationBackupUri != null) goto L24;
        this.sdk.L();
        if (t.a() == false) goto L63;
        this.sdk.L().a(this.tag, "Skipping click registration - no click URLs provided");
        return;
    L63:
        return;
    L8:
        if (x3.e() == false) goto L10;
    L12:
        this.nativeAdView.addOnAttachStateChangeListener(this.onAttachStateChangeHandler);
        goto L13
    L10:
        if (this.nativeAdView.getParent() == null) goto L12;
        goto L12
    }

    public void setEventListener(AppLovinNativeAdEventListener r1) {
        this.eventListener = r1;
    }

    public void setIconUri(Uri r1) {
        this.iconUri = r1;
    }

    public void setMainImageUri(Uri r1) {
        this.mainImageUri = r1;
    }

    public void setPrivacyIconUri(Uri r1) {
        this.privacyIconUri = r1;
    }

    public void setUpNativeAdViewComponents() {
        bq r0 = this.vastAd;
        if (r0 != null) goto L5;
    L13:
        AppLovinMediaView r1 = new AppLovinMediaView(this, this.sdk, k.k());
    L14:
        this.mediaView = r1;
    L16:
        if (this.privacyDestinationUri == null) goto L18;
        this.optionsView = new AppLovinOptionsView(this, this.sdk, k.k());
        return;
    L18:
        this.sdk.L();
        if (t.a() == false) goto L25;
        this.sdk.L().a(this.tag, "Privacy icon will not render because no native ad privacy URL is provided.");
        return;
    L25:
        return;
    L5:
        if (r0.hasVideoUrl() == false) goto L13;
        this.mediaView = new AppLovinVastMediaView(this, this.sdk, k.k());     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        this.sdk.L();
        if (t.a() == false) goto L12;
        this.sdk.L().d(this.tag, "Failed to create ExoPlayer VAST media view. Falling back to static image for media view.", th);
    L12:
        this.sdk.B().a("AppLovinNativeAd", "createExoPlayerVASTMediaView", th);
        r1 = new AppLovinMediaView(this, this.sdk, k.k());
        goto L14
    }

    public void setVideoView(@Nullable View r1) {
        this.videoView = r1;
    }

    @NonNull
    public String toString() {
        return "AppLovinNativeAd{adIdNumber=" + getAdIdNumber() + " - " + getTitle() + "}";
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public void unregisterViewsForInteraction() {
        Iterator<View> r0 = this.registeredViews.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        View r1 = r0.next();
        r1.setOnTouchListener(null);
        r1.setOnClickListener(null);
        goto L4
    L6:
        this.sdk.L();
        if (t.a() == false) goto L9;
        this.sdk.L().a(this.tag, "Unregistered views: " + this.registeredViews);
    L9:
        this.registeredViews.clear();
        cr r2 = this.viewableMRC50Tracker;
        if (r2 == null) goto L12;
        r2.b();
    L12:
        cr r3 = this.viewableMRC100Tracker;
        if (r3 == null) goto L15;
        r3.b();
    L15:
        cr r4 = this.viewableVideoMRC50Tracker;
        if (r4 == null) goto L18;
        r4.b();
    L18:
        ViewGroup r5 = this.nativeAdView;
        if (r5 == null) goto L21;
        r5.removeOnAttachStateChangeListener(this.onAttachStateChangeHandler);
        this.nativeAdView = null;
    L21:
        AppLovinMediaView r6 = this.mediaView;
        if (r6 == null) goto L24;
        r6.destroy();
    L24:
        AppLovinOptionsView r7 = this.optionsView;
        if (r7 == null) goto L29;
        r7.destroy();
        return;
    }
}
