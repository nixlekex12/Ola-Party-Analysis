package com.vungle.ads.internal.ui;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.webkit.internal.r;
import com.applovin.impl.adview.f0;
import com.applovin.impl.adview.h0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.tradplus.ads.vungle.BuildConfig;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.i;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.util.o;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.h;
import kotlinx.serialization.json.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class e extends WebViewClient implements com.vungle.ads.internal.ui.view.b {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.vungle.ads.internal.model.a advertisement;
    private boolean collectConsent;

    @Nullable
    private com.vungle.ads.internal.ui.view.b.InterfaceC0699b errorHandler;

    @Nullable
    private String gdprAccept;

    @Nullable
    private String gdprBody;

    @Nullable
    private String gdprDeny;

    @Nullable
    private String gdprTitle;

    @Nullable
    private Boolean isViewable;

    @Nullable
    private WebView loadedWebView;

    @Nullable
    private com.vungle.ads.internal.ui.view.b.a mraidDelegate;

    @NotNull
    private final ExecutorService offloadExecutor;

    @NotNull
    private final i placement;

    @Nullable
    private final com.vungle.ads.internal.platform.d platform;
    private boolean ready;

    @Nullable
    private final SignalManager signalManager;

    @Nullable
    private com.vungle.ads.internal.omsdk.e webViewObserver;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @RequiresApi
    @Metadata
    public static final class b extends WebViewRenderProcessClient {

        @Nullable
        private com.vungle.ads.internal.ui.view.b.InterfaceC0699b errorHandler;

        public b(@Nullable com.vungle.ads.internal.ui.view.b.InterfaceC0699b r1) {
            this.errorHandler = r1;
        }

        @Nullable
        public final com.vungle.ads.internal.ui.view.b.InterfaceC0699b getErrorHandler() {
            return this.errorHandler;
        }

        public void onRenderProcessResponsive(@NotNull WebView r1, @Nullable WebViewRenderProcess r2) {
            Intrinsics.checkNotNullParameter(r1, "webView");
        }

        public void onRenderProcessUnresponsive(@NotNull WebView r4, @Nullable WebViewRenderProcess r5) {
            Intrinsics.checkNotNullParameter(r4, "webView");
            o.a r0 = o.Companion;
            StringBuilder r1 = new StringBuilder();
            r1.append("onRenderProcessUnresponsive(Title = ");
            r1.append(r4.getTitle());
            r1.append(", URL = ");
            r1.append(r4.getOriginalUrl());
            r1.append(", (webViewRenderProcess != null) = ");
            if (r5 == null) goto L5;
            boolean r2 = true;
        L6:
            r1.append(r2);
            r0.w("VungleWebClient", r1.toString());
            com.vungle.ads.internal.ui.view.b.InterfaceC0699b r3 = this.errorHandler;
            if (r3 == null) goto L10;
            r3.onRenderProcessUnresponsive(r4, r5);
            return;
        L10:
            return;
        L5:
            r2 = false;
            goto L6
        }

        public final void setErrorHandler(@Nullable com.vungle.ads.internal.ui.view.b.InterfaceC0699b r1) {
            this.errorHandler = r1;
        }
    }

    static {
        Companion = new a(null);
    }

    public e(@NotNull com.vungle.ads.internal.model.a r2, @NotNull i r3, @NotNull ExecutorService r4, @Nullable SignalManager r5, @Nullable com.vungle.ads.internal.platform.d r6) {
        Intrinsics.checkNotNullParameter(r2, "advertisement");
        Intrinsics.checkNotNullParameter(r3, "placement");
        Intrinsics.checkNotNullParameter(r4, "offloadExecutor");
        this.advertisement = r2;
        this.placement = r3;
        this.offloadExecutor = r4;
        this.signalManager = r5;
        this.platform = r6;
    }

    public /* synthetic */ e(com.vungle.ads.internal.model.a r8, i r9, ExecutorService r10, SignalManager r11, com.vungle.ads.internal.platform.d r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 8) == 0) goto L5;
        SignalManager r5 = null;
    L7:
        if ((r13 & 16) == 0) goto L9;
        com.vungle.ads.internal.platform.d r6 = null;
    L10:
        this(r8, r9, r10, r5, r6);
        return;
    L9:
        r6 = r12;
        goto L10
    L5:
        r5 = r11;
        goto L7
    }

    public static /* synthetic */ void a(com.vungle.ads.internal.ui.view.b.a r0, String r1, JsonObject r2, Handler r3, e r4, WebView r5) {
        m150shouldOverrideUrlLoading$lambda4$lambda3$lambda2(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void b(e r0, WebView r1) {
        m151shouldOverrideUrlLoading$lambda4$lambda3$lambda2$lambda1(r0, r1);
    }

    @VisibleForTesting
    public static /* synthetic */ void getCollectConsent$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getErrorHandler$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getGdprAccept$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getGdprBody$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getGdprDeny$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getGdprTitle$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getLoadedWebView$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getMraidDelegate$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getReady$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getWebViewObserver$vungle_ads_release$annotations() {
    }

    private final void handleWebViewError(String r2, String r3, boolean r4) {
        String r5 = r3 + ' ' + r2;
        com.vungle.ads.internal.ui.view.b.InterfaceC0699b r6 = this.errorHandler;
        if (r6 == null) goto L6;
        r6.onReceivedError(r5, r4);
        return;
    }

    private final boolean isCriticalAsset(String r3) {
        if (r3.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        return false;
    L8:
        return this.advertisement.isCriticalAsset(r3);
    L5:
        r0 = false;
        goto L6
    }

    @VisibleForTesting
    public static /* synthetic */ void isViewable$vungle_ads_release$annotations() {
    }

    private final void runJavascriptOnWebView(WebView r7, String r8) {
        boolean r0 = false;
        if (r7 != null) goto L16;
    L7:
        if (r0 == false) goto L9;
        return;
    L9:
        o.Companion.w("VungleWebClient", "mraid Injecting JS " + r8);     // Catch: Throwable -> L13
        if (r7 == null) goto L18;
        r7.evaluateJavascript(r8, null);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        AnalyticsClient.INSTANCE.logError$vungle_ads_release(313, "Evaluate js failed " + th.getLocalizedMessage(), this.placement.getReferenceId(), this.advertisement.getCreativeId(), this.advertisement.eventId());
        return;
    L18:
        return;
    L16:
        if (r7.isAttachedToWindow() == true) goto L7;
        r0 = true;
        goto L7
    }

    /* JADX INFO: renamed from: shouldOverrideUrlLoading$lambda-4$lambda-3$lambda-2, reason: not valid java name */
    private static final void m150shouldOverrideUrlLoading$lambda4$lambda3$lambda2(com.vungle.ads.internal.ui.view.b.a r1, String r2, JsonObject r3, Handler r4, final e r5, final WebView r6) {
        Intrinsics.checkNotNullParameter(r1, "$it");
        Intrinsics.checkNotNullParameter(r2, "$command");
        Intrinsics.checkNotNullParameter(r3, "$args");
        Intrinsics.checkNotNullParameter(r4, "$handler");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r1.processCommand(r2, r3) == false) goto L6;
        r4.post(new c(r5, r6));
        return;
    }

    /* JADX INFO: renamed from: shouldOverrideUrlLoading$lambda-4$lambda-3$lambda-2$lambda-1, reason: not valid java name */
    private static final void m151shouldOverrideUrlLoading$lambda4$lambda3$lambda2$lambda1(e r1, WebView r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.runJavascriptOnWebView(r2, "window.vungle.mraidBridge.notifyCommandComplete()");
    }

    public final boolean getCollectConsent$vungle_ads_release() {
        return this.collectConsent;
    }

    @Nullable
    public final com.vungle.ads.internal.ui.view.b.InterfaceC0699b getErrorHandler$vungle_ads_release() {
        return this.errorHandler;
    }

    @Nullable
    public final String getGdprAccept$vungle_ads_release() {
        return this.gdprAccept;
    }

    @Nullable
    public final String getGdprBody$vungle_ads_release() {
        return this.gdprBody;
    }

    @Nullable
    public final String getGdprDeny$vungle_ads_release() {
        return this.gdprDeny;
    }

    @Nullable
    public final String getGdprTitle$vungle_ads_release() {
        return this.gdprTitle;
    }

    @Nullable
    public final WebView getLoadedWebView$vungle_ads_release() {
        return this.loadedWebView;
    }

    @Nullable
    public final com.vungle.ads.internal.ui.view.b.a getMraidDelegate$vungle_ads_release() {
        return this.mraidDelegate;
    }

    public final boolean getReady$vungle_ads_release() {
        return this.ready;
    }

    @Nullable
    public final com.vungle.ads.internal.omsdk.e getWebViewObserver$vungle_ads_release() {
        return this.webViewObserver;
    }

    @Nullable
    public final Boolean isViewable$vungle_ads_release() {
        return this.isViewable;
    }

    public final void notifyDiskAvailableSize(long r4) {
        WebView r0 = this.loadedWebView;
        if (r0 == null) goto L6;
        runJavascriptOnWebView(r0, "window.vungle.mraidBridgeExt.notifyAvailableDiskSpace(" + r4 + ')');
        return;
    }

    @Override // com.vungle.ads.internal.ui.view.b
    public void notifyPropertiesChange(boolean r10) {
        WebView r0 = this.loadedWebView;
        if (r0 == null) goto L36;
        q r1 = new q();
        q r2 = new q();
        h.b(r2, "width", Integer.valueOf(r0.getWidth()));
        h.b(r2, "height", Integer.valueOf(r0.getHeight()));
        JsonObject r3 = r2.a();
        q r4 = new q();
        boolean r6 = false;
        h.b(r4, "x", 0);
        h.b(r4, "y", 0);
        h.b(r4, "width", Integer.valueOf(r0.getWidth()));
        h.b(r4, "height", Integer.valueOf(r0.getHeight()));
        JsonObject r5 = r4.a();
        q r7 = new q();
        Boolean r8 = Boolean.FALSE;
        h.a(r7, "sms", r8);
        h.a(r7, "tel", r8);
        h.a(r7, "calendar", r8);
        h.a(r7, "storePicture", r8);
        h.a(r7, "inlineVideo", r8);
        JsonObject r9 = r7.a();
        r1.b("maxSize", r3);
        r1.b("screenSize", r3);
        r1.b("defaultPosition", r5);
        r1.b("currentPosition", r5);
        r1.b("supports", r9);
        h.c(r1, "placementType", this.advertisement.templateType());
        Boolean r11 = this.isViewable;
        if (r11 == null) goto L7;
        h.a(r1, "isViewable", Boolean.valueOf(r11.booleanValue()));
    L7:
        h.c(r1, "os", "android");
        h.c(r1, "osVersion", String.valueOf(Build.VERSION.SDK_INT));
        h.a(r1, "incentivized", Boolean.valueOf(this.placement.isRewardedVideo()));
        h.c(r1, "version", "1.0");
        Boolean r12 = Boolean.valueOf(this.placement.isInline());
        String r13 = null;
        if (r12.booleanValue() == true) goto L11;
        r12 = null;
    L11:
        if (r12 == null) goto L16;
        r12.booleanValue();
        com.vungle.ads.internal.platform.d r14 = this.platform;
        if (r14 == null) goto L16;
        h.a(r1, "isSilent", Boolean.valueOf(r14.isSilentModeEnabled()));
    L16:
        if (this.collectConsent == false) goto L18;
        h.a(r1, "consentRequired", Boolean.TRUE);
        h.c(r1, "consentTitleText", this.gdprTitle);
        h.c(r1, "consentBodyText", this.gdprBody);
        h.c(r1, "consentAcceptButtonText", this.gdprAccept);
        h.c(r1, "consentDenyButtonText", this.gdprDeny);
    L20:
        if (ConfigManager.INSTANCE.signalsDisabled() == true) goto L34;
        SignalManager r15 = this.signalManager;
        if (r15 == null) goto L24;
        String r16 = r15.getUuid();
    L25:
        if (r16 != null) goto L27;
    L28:
        r6 = true;
    L29:
        if (r6 == true) goto L34;
        SignalManager r17 = this.signalManager;
        if (r17 == null) goto L33;
        r13 = r17.getUuid();
    L33:
        h.c(r1, "sessionId", r13);
        goto L34
    L27:
        if (r16.length() != 0) goto L29;
    L24:
        r16 = null;
    L34:
        h.c(r1, "sdkVersion", BuildConfig.NETWORK_VERSION);
        runJavascriptOnWebView(r0, "window.vungle.mraidBridge.notifyPropertiesChange(" + r1.a() + ',' + r10 + ')');
        return;
    L18:
        h.a(r1, "consentRequired", r8);
        goto L20
    }

    public final void notifySilentModeChange(boolean r4) {
        WebView r0 = this.loadedWebView;
        if (r0 == null) goto L6;
        q r1 = new q();
        h.a(r1, "isSilent", Boolean.valueOf(r4));
        runJavascriptOnWebView(r0, "window.vungle.mraidBridge.notifyPropertiesChange(" + r1.a() + ')');
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(@Nullable WebView r2, @Nullable String r3) {
        super.onPageFinished(r2, r3);
        if (r2 != null) goto L5;
        return;
    L5:
        this.loadedWebView = r2;
        r2.setVisibility(0);
        notifyPropertiesChange(true);
        if (Build.VERSION.SDK_INT < 29) goto L8;
        r.a(r2, new b(this.errorHandler));
    L8:
        com.vungle.ads.internal.omsdk.e r4 = this.webViewObserver;
        if (r4 == null) goto L12;
        r4.onPageFinished(r2);
        return;
    }

    @Override // android.webkit.WebViewClient
    @Deprecated
    public void onReceivedError(@Nullable WebView r3, int r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "description");
        Intrinsics.checkNotNullParameter(r6, "failingUrl");
        super.onReceivedError(r3, r4, r5, r6);
        if (Build.VERSION.SDK_INT >= 23) goto L6;
        boolean r7 = isCriticalAsset(r6);
        o.Companion.e("VungleWebClient", "Error desc " + r5 + " for URL " + r6);
        handleWebViewError(r5, r6, r7);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(@Nullable WebView r6, @Nullable WebResourceRequest r7, @Nullable WebResourceError r8) {
        super.onReceivedError(r6, r7, r8);
        if (Build.VERSION.SDK_INT < 23) goto L24;
        Uri r9 = null;
        if (r8 == null) goto L7;
        CharSequence r10 = h0.a(r8);
    L8:
        String r11 = String.valueOf(r10);
        if (r7 == null) goto L11;
        r9 = r7.getUrl();
    L11:
        String r12 = String.valueOf(r9);
        boolean r0 = true;
        if (r7 != null) goto L14;
    L16:
        boolean r13 = false;
    L17:
        o.Companion.e("VungleWebClient", "Error desc " + r11 + ' ' + r13 + " for URL " + r12);
        if (isCriticalAsset(r12) == false) goto L21;
        if (r13 == false) goto L21;
    L22:
        handleWebViewError(r11, r12, r0);
        return;
    L21:
        r0 = false;
        goto L22
    L14:
        if (r7.isForMainFrame() != true) goto L16;
        r13 = true;
        goto L17
    L7:
        r10 = null;
        goto L8
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(@Nullable WebView r6, @Nullable WebResourceRequest r7, @Nullable WebResourceResponse r8) {
        super.onReceivedHttpError(r6, r7, r8);
        Uri r9 = null;
        if (r8 == null) goto L5;
        Integer r10 = Integer.valueOf(r8.getStatusCode());
    L6:
        String r11 = String.valueOf(r10);
        if (r7 == null) goto L9;
        r9 = r7.getUrl();
    L9:
        String r12 = String.valueOf(r9);
        boolean r0 = true;
        if (r7 != null) goto L12;
    L14:
        boolean r13 = false;
    L15:
        o.Companion.e("VungleWebClient", "Http Error desc " + r11 + ' ' + r13 + " for URL " + r12);
        if (isCriticalAsset(r12) == false) goto L19;
        if (r13 == false) goto L19;
    L20:
        handleWebViewError(r11, r12, r0);
        return;
    L19:
        r0 = false;
        goto L20
    L12:
        if (r7.isForMainFrame() != true) goto L14;
        r13 = true;
        goto L15
    L5:
        r10 = null;
        goto L6
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(@Nullable WebView r6, @Nullable RenderProcessGoneDetail r7) {
        Boolean r0 = null;
        String r1 = null;
        this.loadedWebView = null;
        if (Build.VERSION.SDK_INT >= 26) goto L9;
        o.a r8 = o.Companion;
        StringBuilder r2 = new StringBuilder();
        r2.append("onRenderProcessGone url: ");
        if (r6 == null) goto L7;
        r1 = r6.getUrl();
    L7:
        r2.append(r1);
        r8.w("VungleWebClient", r2.toString());
        return true;
    L9:
        o.a r3 = o.Companion;
        StringBuilder r4 = new StringBuilder();
        r4.append("onRenderProcessGone url: ");
        if (r6 == null) goto L12;
        String r5 = r6.getUrl();
    L13:
        r4.append(r5);
        r4.append(", did crash: ");
        if (r7 == null) goto L16;
        Boolean r9 = Boolean.valueOf(f0.a(r7));
    L17:
        r4.append(r9);
        r3.w("VungleWebClient", r4.toString());
        com.vungle.ads.internal.ui.view.b.InterfaceC0699b r10 = this.errorHandler;
        if (r10 == null) goto L23;
        if (r7 == null) goto L24;
        r0 = Boolean.valueOf(f0.a(r7));
    L24:
        return r10.onWebRenderingProcessGone(r6, r0);
    L23:
        return super.onRenderProcessGone(r6, r7);
    L16:
        r9 = null;
        goto L17
    L12:
        r5 = null;
        goto L13
    }

    @Override // com.vungle.ads.internal.ui.view.b
    public void setAdVisibility(boolean r1) {
        this.isViewable = Boolean.valueOf(r1);
        notifyPropertiesChange(false);
    }

    public final void setCollectConsent$vungle_ads_release(boolean r1) {
        this.collectConsent = r1;
    }

    @Override // com.vungle.ads.internal.ui.view.b
    public void setConsentStatus(boolean r1, @Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable String r5) {
        this.collectConsent = r1;
        this.gdprTitle = r2;
        this.gdprBody = r3;
        this.gdprAccept = r4;
        this.gdprDeny = r5;
    }

    @Override // com.vungle.ads.internal.ui.view.b
    public void setErrorHandler(@NotNull com.vungle.ads.internal.ui.view.b.InterfaceC0699b r2) {
        Intrinsics.checkNotNullParameter(r2, "errorHandler");
        this.errorHandler = r2;
    }

    public final void setErrorHandler$vungle_ads_release(@Nullable com.vungle.ads.internal.ui.view.b.InterfaceC0699b r1) {
        this.errorHandler = r1;
    }

    public final void setGdprAccept$vungle_ads_release(@Nullable String r1) {
        this.gdprAccept = r1;
    }

    public final void setGdprBody$vungle_ads_release(@Nullable String r1) {
        this.gdprBody = r1;
    }

    public final void setGdprDeny$vungle_ads_release(@Nullable String r1) {
        this.gdprDeny = r1;
    }

    public final void setGdprTitle$vungle_ads_release(@Nullable String r1) {
        this.gdprTitle = r1;
    }

    public final void setLoadedWebView$vungle_ads_release(@Nullable WebView r1) {
        this.loadedWebView = r1;
    }

    @Override // com.vungle.ads.internal.ui.view.b
    public void setMraidDelegate(@Nullable com.vungle.ads.internal.ui.view.b.a r1) {
        this.mraidDelegate = r1;
    }

    public final void setMraidDelegate$vungle_ads_release(@Nullable com.vungle.ads.internal.ui.view.b.a r1) {
        this.mraidDelegate = r1;
    }

    public final void setReady$vungle_ads_release(boolean r1) {
        this.ready = r1;
    }

    public final void setViewable$vungle_ads_release(@Nullable Boolean r1) {
        this.isViewable = r1;
    }

    @Override // com.vungle.ads.internal.ui.view.b
    public void setWebViewObserver(@Nullable com.vungle.ads.internal.omsdk.e r1) {
        this.webViewObserver = r1;
    }

    public final void setWebViewObserver$vungle_ads_release(@Nullable com.vungle.ads.internal.omsdk.e r1) {
        this.webViewObserver = r1;
    }

    @Override // android.webkit.WebViewClient
    @Deprecated
    public boolean shouldOverrideUrlLoading(@Nullable final WebView r11, @Nullable String r12) {
        o.a r1 = o.Companion;
        r1.d("VungleWebClient", "MRAID Command " + r12);
        if (r12 != null) goto L5;
    L8:
        boolean r4 = true;
    L9:
        if (r4 == false) goto L12;
        r1.e("VungleWebClient", "Invalid URL ");
        return false;
    L12:
        Uri r5 = Uri.parse(r12);
        if (r5 != null) goto L15;
    L44:
        return false;
    L15:
        if (r5.getScheme() == null) goto L44;
        String r6 = r5.getScheme();
        if (Intrinsics.c(r6, "mraid") == false) goto L35;
        final String r3 = r5.getHost();
        if (r3 != null) goto L22;
    L39:
        return false;
    L22:
        if (Intrinsics.c("propertiesChangeCompleted", r3) == true) goto L24;
        final com.vungle.ads.internal.ui.view.b.a r2 = this.mraidDelegate;
        if (r2 == null) goto L33;
        q r0 = new q();
        Iterator<String> r7 = r5.getQueryParameterNames().iterator();
    L30:
        if (r7.hasNext() == false) goto L32;
        String r8 = r7.next();
        Intrinsics.checkNotNullExpressionValue(r8, RemoteMessageConst.MessageBody.PARAM);
        h.c(r0, r8, r5.getQueryParameter(r8));
        goto L30
    L32:
        final JsonObject r9 = r0.a();
        final Handler r10 = new Handler(Looper.getMainLooper());
        this.offloadExecutor.submit(new d(r2, r3, r9, r10, this, r11));
    L33:
        return true;
    L24:
        if (this.ready == true) goto L33;
        runJavascriptOnWebView(r11, "window.vungle.mraidBridge.notifyReadyEvent(" + this.advertisement.createMRAIDArgs() + ')');
        this.ready = true;
        goto L33
    L35:
        if (kotlin.text.h.z("http", r6, true) == false) goto L37;
    L40:
        r1.d("VungleWebClient", "Open URL" + r12);
        com.vungle.ads.internal.ui.view.b.a r13 = this.mraidDelegate;
        if (r13 == null) goto L43;
        q r14 = new q();
        h.c(r14, RemoteMessageConst.Notification.URL, r12);
        r13.processCommand("openNonMraid", r14.a());
    L43:
        return true;
    L37:
        if (kotlin.text.h.z("https", r6, true) == false) goto L39;
    L5:
        if (r12.length() == 0) goto L8;
        r4 = false;
        goto L9
    }
}
