package com.vungle.ads.internal.network;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.URLUtil;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.PermissionChecker;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.tradplus.ads.vungle.BuildConfig;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.VungleAds;
import com.vungle.ads.a1;
import com.vungle.ads.b1;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.load.BaseAdLoader;
import com.vungle.ads.internal.privacy.COPPA;
import com.vungle.ads.internal.protos.Sdk$MetricBatch;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKErrorBatch;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.util.o;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.k;
import kotlinx.serialization.json.m;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class VungleApiClient {

    @NotNull
    private static final String BASE_URL = null;

    @NotNull
    public static final a Companion = null;

    @Nullable
    private static VungleAds.WrapperFramework WRAPPER_FRAMEWORK_SELECTED;

    @NotNull
    private static String headerUa;

    @NotNull
    private static final kotlinx.serialization.json.a json = null;

    @NotNull
    private static final Set<Interceptor> logInterceptors = null;

    @NotNull
    private static final Set<Interceptor> networkInterceptors = null;

    @Nullable
    private com.vungle.ads.internal.model.b advertisingInfo;

    @NotNull
    private VungleApi api;

    @Nullable
    private com.vungle.ads.internal.model.c appBody;

    @Nullable
    private String appSetId;

    @NotNull
    private final Context applicationContext;

    @Nullable
    private com.vungle.ads.internal.model.g baseDeviceInfo;

    @NotNull
    private final com.vungle.ads.internal.persistence.b filePreferences;

    @NotNull
    private VungleApi gzipApi;

    @Nullable
    private Boolean isGooglePlayServicesAvailable;

    @NotNull
    private final com.vungle.ads.internal.platform.d platform;

    @NotNull
    private Interceptor responseInterceptor;

    @NotNull
    private Map<String, Long> retryAfterDataMap;

    @NotNull
    private final j signalManager$delegate;

    @Nullable
    private String uaString;

    @Metadata
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface ConnectionTypeDetail {

        @NotNull
        public static final a Companion = null;

        @Metadata
        public static final class a {
            static final /* synthetic */ a $$INSTANCE = null;

            static {
                $$INSTANCE = new a();
            }

            private a() {
            }
        }

        static {
            Companion = a.$$INSTANCE;
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ String access$defaultHeader(a r0) {
            return r0.defaultHeader();
        }

        private final String defaultHeader() {
            StringBuilder r0 = new StringBuilder();
            if (Intrinsics.c("Amazon", Build.MANUFACTURER) == false) goto L5;
            String r1 = "VungleAmazon/";
        L6:
            r0.append(r1);
            r0.append(BuildConfig.NETWORK_VERSION);
            return r0.toString();
        L5:
            r1 = "VungleDroid/";
            goto L6
        }

        @NotNull
        public final String getBASE_URL$vungle_ads_release() {
            return VungleApiClient.access$getBASE_URL$cp();
        }

        @NotNull
        public final String getHeaderUa() {
            return VungleApiClient.access$getHeaderUa$cp();
        }

        @Nullable
        public final VungleAds.WrapperFramework getWRAPPER_FRAMEWORK_SELECTED$vungle_ads_release() {
            return VungleApiClient.access$getWRAPPER_FRAMEWORK_SELECTED$cp();
        }

        public final void reset$vungle_ads_release() {
            setWRAPPER_FRAMEWORK_SELECTED$vungle_ads_release(null);
            setHeaderUa(defaultHeader());
        }

        public final void setHeaderUa(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            VungleApiClient.access$setHeaderUa$cp(r2);
        }

        public final void setWRAPPER_FRAMEWORK_SELECTED$vungle_ads_release(@Nullable VungleAds.WrapperFramework r1) {
            VungleApiClient.access$setWRAPPER_FRAMEWORK_SELECTED$cp(r1);
        }
    }

    @Metadata
    public static final class b implements Interceptor {

        @NotNull
        public static final a Companion = null;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        /* JADX INFO: renamed from: com.vungle.ads.internal.network.VungleApiClient$b$b, reason: collision with other inner class name */
        @Metadata
        public static final class C0694b extends RequestBody {
            final /* synthetic */ Buffer $output;
            final /* synthetic */ RequestBody $requestBody;

            C0694b(RequestBody r1, Buffer r2) {
                this.$requestBody = r1;
                this.$output = r2;
            }

            @Override // okhttp3.RequestBody
            public long contentLength() {
                return this.$output.size();
            }

            @Override // okhttp3.RequestBody
            @Nullable
            public MediaType contentType() {
                return this.$requestBody.contentType();
            }

            @Override // okhttp3.RequestBody
            public void writeTo(@NotNull BufferedSink r2) throws IOException {
                Intrinsics.checkNotNullParameter(r2, "sink");
                r2.write(this.$output.snapshot());
            }
        }

        static {
            Companion = new a(null);
        }

        public b() {
        }

        private final RequestBody gzip(RequestBody r3) throws IOException {
            Buffer r0 = new Buffer();
            BufferedSink r1 = Okio.buffer(new GzipSink(r0));
            r3.writeTo(r1);
            r1.close();
            return new C0694b(r3, r0);
        }

        @Override // okhttp3.Interceptor
        @NotNull
        public Response intercept(@NotNull Interceptor.Chain r6) throws IOException {
            Intrinsics.checkNotNullParameter(r6, "chain");
            Request r0 = r6.request();
            RequestBody r1 = r0.body();
            if (r1 == null) goto L10;
            if (r0.header("Content-Encoding") != null) goto L10;
            return r6.proceed(r0.newBuilder().header("Content-Encoding", "gzip").method(r0.method(), gzip(r1)).build());
        L10:
            return r6.proceed(r0);
        }
    }

    @Metadata
    public static final class c extends ProxySelector {
        c() {
        }

        @Override // java.net.ProxySelector
        public void connectFailed(@Nullable URI r2, @Nullable SocketAddress r3, @Nullable IOException r4) {
            ProxySelector.getDefault().connectFailed(r2, r3, r4);     // Catch: Exception -> L4
            return;
        }

        @Override // java.net.ProxySelector
        @NotNull
        public List<Proxy> select(@Nullable URI r2) {
            List<Proxy> r3 = ProxySelector.getDefault().select(r2);     // Catch: Exception -> L4
            Intrinsics.checkNotNullExpressionValue(r3, "{\n                      …ri)\n                    }");     // Catch: Exception -> L4
            return r3;
        L5:
            return r.e(Proxy.NO_PROXY);
        }
    }

    @Metadata
    public static final class d implements androidx.core.util.a<String> {
        final /* synthetic */ a1 $uaMetric;
        final /* synthetic */ VungleApiClient this$0;

        d(a1 r1, VungleApiClient r2) {
            this.$uaMetric = r1;
            this.this$0 = r2;
        }

        @Override // androidx.core.util.a
        public /* bridge */ /* synthetic */ void accept(String r1) {
            accept2(r1);
        }

        /* JADX INFO: renamed from: accept, reason: avoid collision after fix types in other method */
        public void accept2(@Nullable String r12) {
            if (r12 != null) goto L5;
            o.Companion.e("VungleApiClient", "Cannot Get UserAgent. Setting Default Device UserAgent");
            AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 7, "Fail to get user agent.", null, null, null, 28, null);
            return;
        L5:
            this.$uaMetric.markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.$uaMetric.getMetricType(), this.$uaMetric.calculateIntervalDuration(), null, null, null, null, 60, null);
            VungleApiClient.access$setUaString$p(this.this$0, r12);
        }
    }

    @Metadata
    public static final class e implements com.vungle.ads.internal.network.b<Void> {
        final /* synthetic */ AnalyticsClient.a $requestListener;

        e(AnalyticsClient.a r1) {
            this.$requestListener = r1;
        }

        @Override // com.vungle.ads.internal.network.b
        public void onFailure(@Nullable com.vungle.ads.internal.network.a<Void> r1, @Nullable Throwable r2) {
            this.$requestListener.onFailure();
        }

        @Override // com.vungle.ads.internal.network.b
        public void onResponse(@Nullable com.vungle.ads.internal.network.a<Void> r1, @Nullable com.vungle.ads.internal.network.d<Void> r2) {
            this.$requestListener.onSuccess();
        }
    }

    @Metadata
    public static final class f implements com.vungle.ads.internal.network.b<Void> {
        final /* synthetic */ AnalyticsClient.a $requestListener;

        f(AnalyticsClient.a r1) {
            this.$requestListener = r1;
        }

        @Override // com.vungle.ads.internal.network.b
        public void onFailure(@Nullable com.vungle.ads.internal.network.a<Void> r1, @Nullable Throwable r2) {
            this.$requestListener.onFailure();
        }

        @Override // com.vungle.ads.internal.network.b
        public void onResponse(@Nullable com.vungle.ads.internal.network.a<Void> r1, @Nullable com.vungle.ads.internal.network.d<Void> r2) {
            this.$requestListener.onSuccess();
        }
    }

    @Metadata
    public static final class g implements com.vungle.ads.internal.network.b<Void> {
        g() {
        }

        @Override // com.vungle.ads.internal.network.b
        public void onFailure(@Nullable com.vungle.ads.internal.network.a<Void> r1, @Nullable Throwable r2) {
        }

        @Override // com.vungle.ads.internal.network.b
        public void onResponse(@Nullable com.vungle.ads.internal.network.a<Void> r1, @Nullable com.vungle.ads.internal.network.d<Void> r2) {
        }
    }

    static {
        a r0 = new a(null);
        Companion = r0;
        BASE_URL = "https://config.ads.vungle.com/";
        headerUa = a.access$defaultHeader(r0);
        networkInterceptors = new HashSet();
        logInterceptors = new HashSet();
        json = m.b(null, VungleApiClient$Companion$json$1.INSTANCE, 1, null);
    }

    public VungleApiClient(@NotNull final Context r2, @NotNull com.vungle.ads.internal.platform.d r3, @NotNull com.vungle.ads.internal.persistence.b r4) {
        Intrinsics.checkNotNullParameter(r2, "applicationContext");
        Intrinsics.checkNotNullParameter(r3, "platform");
        Intrinsics.checkNotNullParameter(r4, "filePreferences");
        this.applicationContext = r2;
        this.platform = r3;
        this.filePreferences = r4;
        this.uaString = System.getProperty("http.agent");
        this.appSetId = "";
        ServiceLocator.Companion r5 = ServiceLocator.Companion;
        this.signalManager$delegate = k.a(LazyThreadSafetyMode.SYNCHRONIZED, new VungleApiClient$special$$inlined$inject$1(r2));
        this.retryAfterDataMap = new ConcurrentHashMap();
        this.responseInterceptor = new i(this);
        OkHttpClient.Builder r6 = new OkHttpClient.Builder().addInterceptor(this.responseInterceptor).proxySelector(new c());
        OkHttpClient r7 = r6.build();
        OkHttpClient r8 = r6.addInterceptor(new b()).build();
        this.api = new VungleApiImpl(r7);
        this.gzipApi = new VungleApiImpl(r8);
    }

    public static /* synthetic */ Response a(VungleApiClient r0, Interceptor.Chain r1) {
        return m120responseInterceptor$lambda0(r0, r1);
    }

    public static final /* synthetic */ String access$getBASE_URL$cp() {
        return BASE_URL;
    }

    public static final /* synthetic */ String access$getHeaderUa$cp() {
        return headerUa;
    }

    public static final /* synthetic */ VungleAds.WrapperFramework access$getWRAPPER_FRAMEWORK_SELECTED$cp() {
        return WRAPPER_FRAMEWORK_SELECTED;
    }

    public static final /* synthetic */ void access$setHeaderUa$cp(String r0) {
        headerUa = r0;
    }

    public static final /* synthetic */ void access$setUaString$p(VungleApiClient r0, String r1) {
        r0.uaString = r1;
    }

    public static final /* synthetic */ void access$setWRAPPER_FRAMEWORK_SELECTED$cp(VungleAds.WrapperFramework r0) {
        WRAPPER_FRAMEWORK_SELECTED = r0;
    }

    private final String bodyToString(RequestBody r3) {
        Buffer r1 = new Buffer();     // Catch: Exception -> L7
        if (r3 == null) goto L10;
        r3.writeTo(r1);     // Catch: Exception -> L7
        return r1.readUtf8();
    L10:
        return "";
    L11:
        return "";
    }

    private final Response defaultErrorResponse(Request r4) {
        return new Response.Builder().request(r4).code(500).protocol(Protocol.HTTP_1_1).message("Server is busy").body(ResponseBody.Companion.create("{\"Error\":\"Server is busy\"}", MediaType.Companion.parse("application/json; charset=utf-8"))).build();
    }

    @VisibleForTesting
    public static /* synthetic */ void getAppBody$vungle_ads_release$annotations() {
    }

    private final com.vungle.ads.internal.model.g getBasicDeviceBody(Context r19) {
        DisplayMetrics r2 = new DisplayMetrics();
        Object r3 = r19.getSystemService("window");
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.WindowManager");
        Display r4 = ((WindowManager) r3).getDefaultDisplay();
        if (r4 == null) goto L5;
        r4.getMetrics(r2);
    L5:
        String r5 = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(r5, "MANUFACTURER");
        String r6 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r6, "MODEL");
        String r7 = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(r7, "RELEASE");
        String r8 = com.vungle.ads.internal.platform.c.Companion.getCarrierName$vungle_ads_release(r19);
        if (Intrinsics.c("Amazon", r5) == false) goto L8;
        String r0 = "amazon";
    L9:
        com.vungle.ads.internal.model.g r9 = new com.vungle.ads.internal.model.g(r5, r6, r7, r8, r0, r2.widthPixels, r2.heightPixels, this.uaString, null, null, null, 1792, null);
        String r1 = this.platform.getUserAgent();     // Catch: Exception -> L15
        this.uaString = r1;     // Catch: Exception -> L15
        r9.setUa(r1);     // Catch: Exception -> L15
        initUserAgentLazy();     // Catch: Exception -> L15
        com.vungle.ads.internal.model.b r10 = this.advertisingInfo;     // Catch: Exception -> L15
        if (r10 != null) goto L13;
        r10 = this.platform.getAdvertisingInfo();     // Catch: Exception -> L15
    L13:
        this.advertisingInfo = r10;     // Catch: Exception -> L15
    L17:
        return r9;
    L15:
        e = move-exception;
        o.Companion.e("VungleApiClient", "Cannot Get UserAgent. Setting Default Device UserAgent." + e.getLocalizedMessage());
        goto L17
    L8:
        r0 = "android";
        goto L9
    }

    private final String getConnectionType() {
        if (PermissionChecker.a(this.applicationContext, "android.permission.ACCESS_NETWORK_STATE") != 0) goto L23;
        Object r0 = this.applicationContext.getSystemService("connectivity");
        Intrinsics.f(r0, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo r1 = ((ConnectivityManager) r0).getActiveNetworkInfo();
        if (r1 == null) goto L21;
        int r2 = r1.getType();
        if (r2 != 0) goto L9;
        return "MOBILE";
    L9:
        if (r2 != 1) goto L11;
    L19:
        return "WIFI";
    L11:
        if (r2 == 6) goto L19;
        if (r2 != 7) goto L15;
        return "BLUETOOTH";
    L15:
        if (r2 == 9) goto L17;
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L17:
        return "ETHERNET";
    L21:
        return "NONE";
    L23:
        return null;
    }

    private final com.vungle.ads.internal.model.g getDeviceBody() throws IllegalStateException {
        return getDeviceBody$vungle_ads_release(false);
    }

    private final com.vungle.ads.internal.model.d.g getExtBody(boolean r8) {
        String r0 = ConfigManager.INSTANCE.getConfigExtension();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L10:
        boolean r3 = false;
    L11:
        if (r3 == false) goto L14;
        r0 = this.filePreferences.getString("config_extension");
    L14:
        if (r8 == true) goto L36;
    L15:
        String r9 = null;
    L20:
        if (r0 != null) goto L22;
    L25:
        boolean r4 = true;
    L26:
        if (r4 == false) goto L35;
        if (r9 != null) goto L29;
    L32:
        if (r1 == false) goto L35;
        return null;
    L29:
        if (r9.length() == 0) goto L32;
        r1 = false;
    L35:
        return new com.vungle.ads.internal.model.d.g(r0, r9);
    L22:
        if (r0.length() == 0) goto L25;
        r4 = false;
        goto L26
    L36:
        r9 = getSignalManager().generateSignals();     // Catch: Exception -> L18
    L18:
        e = move-exception;
        o.Companion.e("VungleApiClient", "Couldn't convert signals for sending. Error: " + e.getMessage());
        goto L15
    L5:
        if (r0.length() != 0) goto L7;
        boolean r5 = true;
    L8:
        if (r5 != true) goto L10;
        r3 = true;
        goto L11
    L7:
        r5 = false;
        goto L8
    }

    static /* synthetic */ com.vungle.ads.internal.model.d.g getExtBody$default(VungleApiClient r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        return r0.getExtBody(r1);
    }

    @VisibleForTesting
    public static /* synthetic */ void getGzipApi$vungle_ads_release$annotations() {
    }

    private final String getPlacementID(RequestBody r5) {
        kotlinx.serialization.json.a r1 = json;     // Catch: Exception -> L12
        String r6 = bodyToString(r5);     // Catch: Exception -> L12
        kotlinx.serialization.c<Object> r2 = kotlinx.serialization.h.b(r1.a(), z.m(com.vungle.ads.internal.model.d.class));     // Catch: Exception -> L12
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");     // Catch: Exception -> L12
        com.vungle.ads.internal.model.d.h r7 = ((com.vungle.ads.internal.model.d) r1.d(r2, r6)).getRequest();     // Catch: Exception -> L12
        if (r7 == null) goto L15;
        List<String> r8 = r7.getPlacements();     // Catch: Exception -> L12
        if (r8 == null) goto L16;
        String r9 = r8.get(0);     // Catch: Exception -> L12
        if (r9 != null) goto L11;
        return "";
    L11:
        return r9;
    L16:
        return "";
    L15:
        return "";
    L18:
        return "";
    }

    @VisibleForTesting
    public static /* synthetic */ void getResponseInterceptor$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getRetryAfterDataMap$vungle_ads_release$annotations() {
    }

    private final SignalManager getSignalManager() {
        return (SignalManager) this.signalManager$delegate.getValue();
    }

    private final com.vungle.ads.internal.model.d.i getUserBody(boolean r10) {
        com.vungle.ads.internal.model.d.i r7 = new com.vungle.ads.internal.model.d.i(null, null, null, null, 15, null);
        com.vungle.ads.internal.privacy.a r0 = com.vungle.ads.internal.privacy.a.INSTANCE;
        String r2 = r0.getConsentStatus();
        String r3 = r0.getConsentSource();
        String r6 = r0.getConsentMessageVersion();
        r7.setGdpr(new com.vungle.ads.internal.model.d.f(r2, r3, r0.getConsentTimestamp(), r6));
        r7.setCcpa(new com.vungle.ads.internal.model.d.c(r0.getCcpaStatus()));
        if (r0.getCoppaStatus() == COPPA.COPPA_NOTSET) goto L5;
        r7.setCoppa(new com.vungle.ads.internal.model.d.C0691d(r0.getCoppaStatus().getValue()));
    L5:
        if (r10 == false) goto L7;
        r7.setFpd(VungleAds.firstPartyData);
    L7:
        return r7;
    }

    static /* synthetic */ com.vungle.ads.internal.model.d.i getUserBody$default(VungleApiClient r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        return r0.getUserBody(r1);
    }

    private final void initUserAgentLazy() {
        a1 r0 = new a1(Sdk$SDKMetric.SDKMetricType.USER_AGENT_LOAD_DURATION_MS);
        r0.markStart();
        this.platform.getUserAgentLazy(new d(r0, this));
    }

    public static /* synthetic */ com.vungle.ads.internal.model.d requestBody$default(VungleApiClient r1, boolean r2, boolean r3, int r4, Object r5) throws IllegalStateException {
        if ((r4 & 1) == 0) goto L6;
        r2 = false;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r3 = false;
    L9:
        return r1.requestBody(r2, r3);
    }

    /* JADX INFO: renamed from: responseInterceptor$lambda-0, reason: not valid java name */
    private static final Response m120responseInterceptor$lambda0(VungleApiClient r10, Interceptor.Chain r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "chain");
        Request r1 = r11.request();
        Response r12 = r11.proceed(r1);     // Catch: Exception -> L24 OutOfMemoryError -> L26
        String r2 = r12.headers().get("Retry-After");     // Catch: Exception -> L24 OutOfMemoryError -> L26
        boolean r3 = true;
        if (r2 != null) goto L6;
    L9:
        boolean r5 = true;
    L10:
        if (r5 == true) goto L33;
        long r6 = Long.parseLong(r2);     // Catch: Exception -> L22 OutOfMemoryError -> L26
        if (r6 <= 0) goto L34;
        String r4 = r1.url().encodedPath();     // Catch: Exception -> L22 OutOfMemoryError -> L26
        long r7 = (r6 * ((long) 1000)) + System.currentTimeMillis();     // Catch: Exception -> L22 OutOfMemoryError -> L26
        if (kotlin.text.h.y(r4, "ads", false, 2, null) == false) goto L35;
        String r8 = r10.getPlacementID(r1.body());     // Catch: Exception -> L22 OutOfMemoryError -> L26
        if (r8.length() > 0) goto L19;
        r3 = false;
    L19:
        if (r3 == false) goto L36;
        r10.retryAfterDataMap.put(r8, Long.valueOf(r7));     // Catch: Exception -> L22 OutOfMemoryError -> L26
        return r12;
    L36:
        return r12;
    L35:
        return r12;
    L34:
        return r12;
    L22:
        o.Companion.d("VungleApiClient", "Retry-After value is not an valid value");     // Catch: Exception -> L24 OutOfMemoryError -> L26
    L38:
        return r12;
    L33:
        return r12;
    L6:
        if (r2.length() == 0) goto L9;
        r5 = false;
    L24:
        e = move-exception;
        o.Companion.e("VungleApiClient", "Exception: " + e.getMessage() + " for " + r1.url());
    L28:
        return r10.defaultErrorResponse(r1);
    L26:
        o.Companion.e("VungleApiClient", "OOM for " + r1.url());
        goto L28
    }

    @VisibleForTesting
    public final void addPlaySvcAvailabilityInCookie(boolean r3) {
        this.filePreferences.put("isPlaySvcAvailable", r3).apply();
    }

    public final boolean checkIsRetryAfterActive(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "placementID");
        Long r0 = this.retryAfterDataMap.get(r6);
        if (r0 == null) goto L5;
        long r1 = r0.longValue();
    L7:
        if (r1 <= System.currentTimeMillis()) goto L9;
        return true;
    L9:
        this.retryAfterDataMap.remove(r6);
        return false;
    L5:
        r1 = 0;
        goto L7
    }

    @Nullable
    public final com.vungle.ads.internal.network.a<com.vungle.ads.internal.model.f> config() throws IOException {
        com.vungle.ads.internal.model.c r2 = this.appBody;
        if (r2 != null) goto L5;
        return null;
    L5:
        com.vungle.ads.internal.model.d r9 = new com.vungle.ads.internal.model.d(getDeviceBody$vungle_ads_release(true), r2, getUserBody$default(this, false, 1, null), null, null, 24, null);
        com.vungle.ads.internal.model.d.g r0 = getExtBody$default(this, false, 1, null);
        if (r0 == null) goto L8;
        r9.setExt(r0);
    L8:
        com.vungle.ads.internal.util.i r1 = com.vungle.ads.internal.util.i.INSTANCE;
        String r3 = BASE_URL;
        if (r1.isValidUrl(r3) == true) goto L13;
        r3 = "https://config.ads.vungle.com/";
    L13:
        if (kotlin.text.h.y(r3, "/", false, 2, null) == true) goto L16;
        r3 = r3 + '/';
    L16:
        return this.api.config(headerUa, r3 + "config", r9);
    }

    @Nullable
    public final com.vungle.ads.internal.model.c getAppBody$vungle_ads_release() {
        return this.appBody;
    }

    @Nullable
    public final String getConnectionTypeDetail() {
        if (PermissionChecker.a(this.applicationContext, "android.permission.ACCESS_NETWORK_STATE") != 0) goto L10;
        Object r0 = this.applicationContext.getSystemService("connectivity");
        Intrinsics.f(r0, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo r1 = ((ConnectivityManager) r0).getActiveNetworkInfo();
        if (r1 != null) goto L7;
        return "unknown";
    L7:
        return getConnectionTypeDetail(r1.getSubtype());
    L10:
        return null;
    }

    @NotNull
    public final String getConnectionTypeDetail(int r2) {
        if (r2 != 1) goto L5;
        return "gprs";
    L5:
        if (r2 != 2) goto L7;
        return "edge";
    L7:
        if (r2 == 20) goto L20;
        switch(r2) {
            case 4: goto L19;
            case 5: goto L18;
            case 6: goto L17;
            case 7: goto L16;
            case 8: goto L15;
            case 9: goto L14;
            default: goto L9;
        };
    L9:
        switch(r2) {
            case 12: goto L13;
            case 13: goto L12;
            case 14: goto L11;
            default: goto L10;
        };
    L10:
        return "unknown";
    L11:
        return "hrpd";
    L12:
        return "lte";
    L13:
        return "cdma_evdo_b";
    L14:
        return "hsupa";
    L15:
        return "hsdpa";
    L16:
        return "cdma_1xrtt";
    L17:
        return "cdma_evdo_a";
    L18:
        return "cdma_evdo_0";
    L19:
        return "wcdma";
    L20:
        return "5g";
    }

    @VisibleForTesting
    @NotNull
    public final synchronized com.vungle.ads.internal.model.g getDeviceBody$vungle_ads_release(boolean r24) throws IllegalStateException {
        monitor-enter(this);
        com.vungle.ads.internal.model.g r0 = this.baseDeviceInfo;     // Catch: Throwable -> L96
        if (r0 != null) goto L7;
        r0 = getBasicDeviceBody(this.applicationContext);     // Catch: Throwable -> L96
        this.baseDeviceInfo = r0;     // Catch: Throwable -> L96
    L7:
        com.vungle.ads.internal.model.g r1 = com.vungle.ads.internal.model.g.copy$default(r0, null, null, null, null, null, 0, 0, null, null, null, null, 2047, null);     // Catch: Throwable -> L96
        com.vungle.ads.internal.model.g.c r2 = new com.vungle.ads.internal.model.g.c(false, null, 0.0f, null, 0, null, null, null, null, null, 0.0f, 0, false, 0, false, null, null, 131071, null);     // Catch: Throwable -> L96
        com.vungle.ads.internal.model.b r3 = this.advertisingInfo;     // Catch: Throwable -> L96
        if (r3 != null) goto L11;
        r3 = this.platform.getAdvertisingInfo();     // Catch: Throwable -> L96
    L11:
        if (r3 == null) goto L13;
        String r4 = r3.getAdvertisingId();     // Catch: Throwable -> L96
    L14:
        if (r3 == null) goto L16;
        Boolean r5 = Boolean.valueOf(r3.getLimitAdTracking());     // Catch: Throwable -> L96
    L17:
        com.vungle.ads.internal.privacy.a r6 = com.vungle.ads.internal.privacy.a.INSTANCE;     // Catch: Throwable -> L96
        if (r6.shouldSendAdIds() == false) goto L26;
        if (r4 != null) goto L21;
        com.vungle.ads.internal.model.g.c r7 = r2;
        r4 = "";
    L24:
        r1.setIfa(r4);     // Catch: Throwable -> L96
    L28:
        if (r6.shouldSendAdIds() == false) goto L30;
        if (r24 == true) goto L30;
    L31:
        Boolean r8 = Boolean.TRUE;     // Catch: Throwable -> L96
        int r9 = 0;
        if (Intrinsics.c(r5, r8) == false) goto L34;
        int r10 = 1;     // Catch: Throwable -> L96
    L35:
        r1.setLmt(r10);     // Catch: Throwable -> L96
        r7.setGooglePlayServicesAvailable(Intrinsics.c(r8, isGooglePlayServicesAvailable()));     // Catch: Throwable -> L96
        String r11 = this.platform.getAppSetId();     // Catch: Throwable -> L96
        this.appSetId = r11;     // Catch: Throwable -> L96
        if (r11 != null) goto L38;
    L41:
        boolean r12 = true;
    L42:
        if (r12 == true) goto L44;
        r7.setAppSetId(this.appSetId);     // Catch: Throwable -> L96
    L44:
        Intent r13 = this.applicationContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));     // Catch: Throwable -> L96
        if (r13 == null) goto L65;
        int r14 = r13.getIntExtra("level", -1);     // Catch: Throwable -> L96
        int r15 = r13.getIntExtra("scale", -1);     // Catch: Throwable -> L96
        if (r14 <= 0) goto L50;
        if (r15 <= 0) goto L50;
        r7.setBatteryLevel(r14 / r15);     // Catch: Throwable -> L96
    L50:
        int r16 = r13.getIntExtra("status", -1);     // Catch: Throwable -> L96
        if (r16 == (-1)) goto L65;
        if (r16 != 2) goto L55;
    L57:
        int r17 = r13.getIntExtra("plugged", -1);     // Catch: Throwable -> L96
        if (r17 == 1) goto L64;
        if (r17 == 2) goto L63;
        if (r17 == 4) goto L62;
        String r18 = "BATTERY_PLUGGED_OTHERS";
    L66:
        r7.setBatteryState(r18);     // Catch: Throwable -> L96
        Object r19 = this.applicationContext.getSystemService("power");     // Catch: Throwable -> L96
        Intrinsics.f(r19, "null cannot be cast to non-null type android.os.PowerManager");     // Catch: Throwable -> L96
        int r20 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L96
        r7.setBatterySaverEnabled(((PowerManager) r19).isPowerSaveMode() ? 1 : 0);     // Catch: Throwable -> L96
        String r21 = getConnectionType();     // Catch: Throwable -> L96
        if (r21 == null) goto L69;
        r7.setConnectionType(r21);     // Catch: Throwable -> L96
    L69:
        String r22 = getConnectionTypeDetail();     // Catch: Throwable -> L96
        if (r22 == null) goto L72;
        r7.setConnectionTypeDetail(r22);     // Catch: Throwable -> L96
    L72:
        r7.setLocale(Locale.getDefault().toString());     // Catch: Throwable -> L96
        r7.setLanguage(Locale.getDefault().getLanguage());     // Catch: Throwable -> L96
        r7.setTimeZone(TimeZone.getDefault().getID());     // Catch: Throwable -> L96
        r7.setVolumeLevel(this.platform.getVolumeLevel());     // Catch: Throwable -> L96
        if (this.platform.isSoundEnabled() == false) goto L75;
        int r23 = 1;
    L76:
        r7.setSoundEnabled(r23);     // Catch: Throwable -> L96
        if (Intrinsics.c("Amazon", Build.MANUFACTURER) == false) goto L80;
        boolean r25 = this.applicationContext.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");     // Catch: Throwable -> L96
    L90:
        r7.setTv(r25);     // Catch: Throwable -> L96
        r7.setSideloadEnabled(this.platform.isSideLoaded());     // Catch: Throwable -> L96
        if (this.platform.isSdCardPresent() == false) goto L93;
        r9 = 1;
    L93:
        r7.setSdCardAvailable(r9);     // Catch: Throwable -> L96
        r1.setUa(this.uaString);     // Catch: Throwable -> L96
        r1.setExt(r7);     // Catch: Throwable -> L96
        monitor-exit(this);
        return r1;
    L80:
        if (r20 < 23) goto L86;
        Object r26 = this.applicationContext.getSystemService("uimode");     // Catch: Throwable -> L96
        Intrinsics.f(r26, "null cannot be cast to non-null type android.app.UiModeManager");     // Catch: Throwable -> L96
        if (((UiModeManager) r26).getCurrentModeType() == 4) goto L89;
    L84:
        r25 = false;
    L89:
        r25 = true;
        goto L90
    L86:
        if (this.applicationContext.getPackageManager().hasSystemFeature("com.google.android.tv") == true) goto L89;
        if (this.applicationContext.getPackageManager().hasSystemFeature("android.hardware.touchscreen") == true) goto L84;
    L75:
        r23 = 0;
        goto L76
    L62:
        r18 = "BATTERY_PLUGGED_WIRELESS";
        goto L66
    L63:
        r18 = "BATTERY_PLUGGED_USB";
        goto L66
    L64:
        r18 = "BATTERY_PLUGGED_AC";
        goto L66
    L55:
        if (r16 == 5) goto L57;
        r18 = "NOT_CHARGING";
    L65:
        r18 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        goto L66
    L38:
        if (r11.length() == 0) goto L41;
        r12 = false;
        goto L42
    L34:
        r10 = 0;     // Catch: Throwable -> L96
    L30:
        r1.setIfa(null);     // Catch: Throwable -> L96
        r7.setGaid(null);     // Catch: Throwable -> L96
        r7.setAmazonAdvertisingId(null);     // Catch: Throwable -> L96
        goto L31
    L21:
        if (Intrinsics.c("Amazon", Build.MANUFACTURER) == false) goto L23;
        r7 = r2;
        r7.setAmazonAdvertisingId(r4);     // Catch: Throwable -> L96
        goto L24
    L23:
        r7 = r2;
        r7.setGaid(r4);     // Catch: Throwable -> L96
        goto L24
    L26:
        r7 = r2;
        goto L28
    L16:
        r5 = null;
        goto L17
    L13:
        r4 = null;
    L96:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final VungleApi getGzipApi$vungle_ads_release() {
        return this.gzipApi;
    }

    @VisibleForTesting
    @Nullable
    public final Boolean getPlayServicesAvailabilityFromAPI() {
        Boolean r2 = null;
        GoogleApiAvailabilityLight r3 = GoogleApiAvailabilityLight.getInstance();     // Catch: Exception -> L9 NoClassDefFoundError -> L11
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance()");     // Catch: Exception -> L9 NoClassDefFoundError -> L11
        if (r3.isGooglePlayServicesAvailable(this.applicationContext) != 0) goto L6;
        boolean r4 = true;
    L7:
        r2 = Boolean.valueOf(r4);     // Catch: Exception -> L9 NoClassDefFoundError -> L11
        addPlaySvcAvailabilityInCookie(r2.booleanValue());     // Catch: Exception -> L9 NoClassDefFoundError -> L11
    L20:
        return r2;
    L6:
        r4 = false;
    L9:
        o.a r1 = o.Companion;
        String r5 = "Unexpected exception from Play services lib.";
    L10:
        r1.w("VungleApiClient", r5);
        return r2;
    L11:
        o.Companion.w("VungleApiClient", "Play services Not available");
        r2 = Boolean.FALSE;
        addPlaySvcAvailabilityInCookie(false);     // Catch: Exception -> L14
        return r2;
    L14:
        r1 = o.Companion;
        r5 = "Failure to write GPS availability to DB";
        goto L10
    }

    @VisibleForTesting
    @Nullable
    public final Boolean getPlayServicesAvailabilityFromCookie() {
        return this.filePreferences.getBoolean("isPlaySvcAvailable");
    }

    @NotNull
    public final Interceptor getResponseInterceptor$vungle_ads_release() {
        return this.responseInterceptor;
    }

    @NotNull
    public final Map<String, Long> getRetryAfterDataMap$vungle_ads_release() {
        return this.retryAfterDataMap;
    }

    public final long getRetryAfterHeaderValue(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "placementID");
        Long r4 = this.retryAfterDataMap.get(r3);
        if (r4 != null) goto L7;
        return 0;
    L7:
        return r4.longValue();
    }

    public final synchronized void initialize(@NotNull String r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r6, "appId");     // Catch: Throwable -> L14
        this.api.setAppId(r6);     // Catch: Throwable -> L14
        this.gzipApi.setAppId(r6);     // Catch: Throwable -> L14
        String r0 = "1.0";
        if (Build.VERSION.SDK_INT < 33) goto L8;
        PackageInfo r1 = this.applicationContext.getPackageManager().getPackageInfo(this.applicationContext.getPackageName(), PackageManager.PackageInfoFlags.of(0));     // Catch: Exception -> L17 Throwable -> L14
        String r2 = "{\n                    ap…      )\n                }";
    L7:
        Intrinsics.checkNotNullExpressionValue(r1, r2);     // Catch: Exception -> L17 Throwable -> L14
        String r3 = r1.versionName;     // Catch: Exception -> L17 Throwable -> L14
        Intrinsics.checkNotNullExpressionValue(r3, "packageInfo.versionName");     // Catch: Exception -> L17 Throwable -> L14
        r0 = r3;
        goto L11
    L8:
        r1 = this.applicationContext.getPackageManager().getPackageInfo(this.applicationContext.getPackageName(), 0);     // Catch: Exception -> L17 Throwable -> L14
        r2 = "{\n                    ap…      )\n                }";
    L11:
        this.baseDeviceInfo = getBasicDeviceBody(this.applicationContext);     // Catch: Throwable -> L14
        String r4 = this.applicationContext.getPackageName();     // Catch: Throwable -> L14
        Intrinsics.checkNotNullExpressionValue(r4, "applicationContext.packageName");     // Catch: Throwable -> L14
        this.appBody = new com.vungle.ads.internal.model.c(r4, r0, r6);     // Catch: Throwable -> L14
        this.isGooglePlayServicesAvailable = getPlayServicesAvailabilityFromAPI();     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    @Nullable
    public final Boolean isGooglePlayServicesAvailable() {
        if (this.isGooglePlayServicesAvailable != null) goto L6;
        this.isGooglePlayServicesAvailable = getPlayServicesAvailabilityFromCookie();
    L6:
        if (this.isGooglePlayServicesAvailable != null) goto L9;
        this.isGooglePlayServicesAvailable = getPlayServicesAvailabilityFromAPI();
    L9:
        return this.isGooglePlayServicesAvailable;
    }

    @Nullable
    public final BaseAdLoader.b pingTPAT(@NotNull String r18) {
        Intrinsics.checkNotNullParameter(r18, RemoteMessageConst.Notification.URL);
        if (r18.length() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L55;
        if (HttpUrl.Companion.parse(r18) == null) goto L55;
        String r3 = new URL(r18).getHost();     // Catch: MalformedURLException -> L48
        int r5 = Build.VERSION.SDK_INT;
        if (r5 < 24) goto L15;
        boolean r4 = h.a(com.google.android.gms.ads.internal.util.b.a(), r3);
    L18:
        if (r4 == false) goto L20;
    L56:
        String r6 = this.uaString;     // Catch: Exception -> L42
        if (r6 != null) goto L26;
        r6 = "";
    L26:
        com.vungle.ads.internal.network.d<Void> r0 = this.api.pingTPAT(r6, r18).execute();     // Catch: Exception -> L42
        Integer r7 = null;
        if (r0 != null) goto L29;
    L32:
        if (r0 == null) goto L37;
        Response r1 = r0.raw();     // Catch: Exception -> L42
        if (r1 == null) goto L37;
        r7 = Integer.valueOf(r1.code());     // Catch: Exception -> L42
    L37:
        if (r.Y(r.p(new Integer[]{301, 302, 307, 308}), r7) == false) goto L41;
        return new BaseAdLoader.b(29, "Tpat ping was redirected with code " + r7, null, false, 12, null);
    L41:
        return new BaseAdLoader.b(121, "Tpat ping was not successful", null, false, 12, null);
    L29:
        if (r0.isSuccessful() == false) goto L32;
        return null;
    L42:
        e = move-exception;
        int r8 = 121;
        String r9 = e.getLocalizedMessage();
        if (r9 != null) goto L47;
        r9 = "IOException";
    L47:
        return new BaseAdLoader.b(r8, r9, null, false, 12, null);
    L20:
        if (URLUtil.isHttpUrl(r18) == false) goto L56;
        return new BaseAdLoader.b(121, "Clear Text Traffic is blocked", null, false, 12, null);
    L15:
        if (r5 < 23) goto L17;
        r4 = com.google.android.gms.ads.internal.util.c.a(com.google.android.gms.ads.internal.util.b.a());
        goto L18
    L17:
        r4 = true;
    L48:
        e = move-exception;
        int r10 = 121;
        String r11 = e.getLocalizedMessage();
        if (r11 != null) goto L53;
        r11 = "MalformedURLException";
    L53:
        return new BaseAdLoader.b(r10, r11, null, true, 4, null);
    L55:
        return new BaseAdLoader.b(121, "Invalid URL : " + r18, null, true, 4, null);
    L5:
        r2 = false;
        goto L6
    }

    public final void reportErrors(@NotNull BlockingQueue<Sdk$SDKError.a> r7, @NotNull AnalyticsClient.a r8) {
        Intrinsics.checkNotNullParameter(r7, "errors");
        Intrinsics.checkNotNullParameter(r8, "requestListener");
        String r0 = ConfigManager.INSTANCE.getErrorLoggingEndpoint();
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        r8.onFailure();
        return;
    L12:
        Iterator<Sdk$SDKError.a> r3 = r7.iterator();
    L14:
        if (r3.hasNext() == false) goto L21;
        Sdk$SDKError.a r4 = r3.next();
        String r5 = getConnectionType();
        if (r5 == null) goto L18;
        r4.setConnectionType(r5);
    L18:
        String r6 = getConnectionTypeDetail();
        if (r6 == null) goto L14;
        r4.setConnectionTypeDetail(r6);
        r4.setConnectionTypeDetailAndroid(r6);
        goto L14
    L21:
        ArrayList r9 = new ArrayList();
        Iterator<Sdk$SDKError.a> r10 = r7.iterator();
    L23:
        if (r10.hasNext() == false) goto L25;
        r9.add(r10.next().build());
        goto L23
    L25:
        Sdk$SDKErrorBatch r11 = Sdk$SDKErrorBatch.newBuilder().addAllErrors(r9).build();
        RequestBody.Companion r12 = RequestBody.Companion;
        byte[] r13 = r11.toByteArray();
        Intrinsics.checkNotNullExpressionValue(r13, "batch.toByteArray()");
        RequestBody r14 = r12.create(r13, MediaType.Companion.parse("application/x-protobuf"), 0, r11.toByteArray().length);
        this.api.sendErrors(headerUa, r0, r14).enqueue(new e(r8));
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    public final void reportMetrics(@NotNull BlockingQueue<Sdk$SDKMetric.a> r9, @NotNull AnalyticsClient.a r10) {
        Intrinsics.checkNotNullParameter(r9, "metrics");
        Intrinsics.checkNotNullParameter(r10, "requestListener");
        String r0 = ConfigManager.INSTANCE.getMetricsEndpoint();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r10.onFailure();
        return;
    L12:
        Iterator<Sdk$SDKMetric.a> r2 = r9.iterator();
    L14:
        if (r2.hasNext() == false) goto L21;
        Sdk$SDKMetric.a r3 = r2.next();
        String r4 = getConnectionType();
        if (r4 == null) goto L18;
        r3.setConnectionType(r4);
    L18:
        String r5 = getConnectionTypeDetail();
        if (r5 == null) goto L14;
        r3.setConnectionTypeDetail(r5);
        goto L14
    L21:
        ArrayList r6 = new ArrayList();
        Iterator<Sdk$SDKMetric.a> r11 = r9.iterator();
    L23:
        if (r11.hasNext() == false) goto L25;
        r6.add(r11.next().build());
        goto L23
    L25:
        Sdk$MetricBatch r12 = Sdk$MetricBatch.newBuilder().addAllMetrics(r6).build();
        RequestBody.Companion r7 = RequestBody.Companion;
        MediaType r8 = MediaType.Companion.parse("application/x-protobuf");
        byte[] r13 = r12.toByteArray();
        Intrinsics.checkNotNullExpressionValue(r13, "batch.toByteArray()");
        RequestBody r14 = RequestBody.Companion.create$default(r7, r8, r13, 0, 0, 12, null);
        this.api.sendMetrics(headerUa, r0, r14).enqueue(new f(r10));
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Nullable
    public final com.vungle.ads.internal.network.a<com.vungle.ads.internal.model.a> requestAd(@NotNull String r13, @Nullable b1 r14) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(r13, "placement");
        ConfigManager r0 = ConfigManager.INSTANCE;
        String r1 = r0.getAdsEndpoint();
        if (r1 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L12;
        return null;
    L12:
        com.vungle.ads.internal.model.d r2 = requestBody(true ^ r0.signalsDisabled(), r0.fpdEnabled());
        com.vungle.ads.internal.model.d.h r11 = new com.vungle.ads.internal.model.d.h(r.e(r13), null, null, null, null, null, 62, null);
        if (r14 == null) goto L15;
        r11.setAdSize(new com.vungle.ads.internal.model.d.b(r14.getWidth(), r14.getHeight()));
    L15:
        r2.setRequest(r11);
        return this.gzipApi.ads(headerUa, r1, r2);
    L5:
        if (r1.length() == 0) goto L8;
        r3 = false;
        goto L9
    }

    @NotNull
    public final com.vungle.ads.internal.model.d requestBody(boolean r9, boolean r10) throws IllegalStateException {
        com.vungle.ads.internal.model.g r1 = getDeviceBody();
        com.vungle.ads.internal.model.d.i r3 = getUserBody(r10);
        com.vungle.ads.internal.model.d r11 = new com.vungle.ads.internal.model.d(r1, this.appBody, r3, null, null, 24, null);
        com.vungle.ads.internal.model.d.g r12 = getExtBody(r9);
        if (r12 == null) goto L5;
        r11.setExt(r12);
    L5:
        return r11;
    }

    @Nullable
    public final com.vungle.ads.internal.network.a<Void> ri(@NotNull com.vungle.ads.internal.model.d.h r14) {
        Intrinsics.checkNotNullParameter(r14, "request");
        String r0 = ConfigManager.INSTANCE.getRiEndpoint();
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L10:
        if (r3 == false) goto L12;
        return null;
    L12:
        com.vungle.ads.internal.model.c r7 = this.appBody;
        if (r7 != null) goto L15;
        return null;
    L15:
        com.vungle.ads.internal.model.d r4 = new com.vungle.ads.internal.model.d(getDeviceBody(), r7, getUserBody$default(this, false, 1, null), null, null, 24, null);
        r4.setRequest(r14);
        com.vungle.ads.internal.model.d.g r15 = getExtBody$default(this, false, 1, null);
        if (r15 == null) goto L19;
        r4.setExt(r15);
    L19:
        return this.api.ri(headerUa, r0, r4);
    L5:
        if (r0.length() == 0) goto L8;
        r3 = false;
        goto L10
    }

    public final void sendAdMarkup(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "adMarkup");
        Intrinsics.checkNotNullParameter(r6, "endpoint");
        this.api.sendAdMarkup(r6, RequestBody.Companion.create(r5, MediaType.Companion.parse("application/json"))).enqueue(new g());
    }

    public final void setAppBody$vungle_ads_release(@Nullable com.vungle.ads.internal.model.c r1) {
        this.appBody = r1;
    }

    public final void setGzipApi$vungle_ads_release(@NotNull VungleApi r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gzipApi = r2;
    }

    public final void setResponseInterceptor$vungle_ads_release(@NotNull Interceptor r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.responseInterceptor = r2;
    }

    public final void setRetryAfterDataMap$vungle_ads_release(@NotNull Map<String, Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.retryAfterDataMap = r2;
    }
}
