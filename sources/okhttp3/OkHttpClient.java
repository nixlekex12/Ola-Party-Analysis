package okhttp3;

import com.huawei.hms.android.HwBuildEx;
import java.net.Proxy;
import java.net.ProxySelector;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class OkHttpClient implements Cloneable, Call.Factory, WebSocket.Factory {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final List<ConnectionSpec> DEFAULT_CONNECTION_SPECS = null;

    @NotNull
    private static final List<Protocol> DEFAULT_PROTOCOLS = null;

    @NotNull
    private final Authenticator authenticator;

    @Nullable
    private final Cache cache;
    private final int callTimeoutMillis;

    @Nullable
    private final CertificateChainCleaner certificateChainCleaner;

    @NotNull
    private final CertificatePinner certificatePinner;
    private final int connectTimeoutMillis;

    @NotNull
    private final ConnectionPool connectionPool;

    @NotNull
    private final List<ConnectionSpec> connectionSpecs;

    @NotNull
    private final CookieJar cookieJar;

    @NotNull
    private final Dispatcher dispatcher;

    @NotNull
    private final Dns dns;

    @NotNull
    private final EventListener.Factory eventListenerFactory;
    private final boolean followRedirects;
    private final boolean followSslRedirects;

    @NotNull
    private final HostnameVerifier hostnameVerifier;

    @NotNull
    private final List<Interceptor> interceptors;
    private final long minWebSocketMessageToCompress;

    @NotNull
    private final List<Interceptor> networkInterceptors;
    private final int pingIntervalMillis;

    @NotNull
    private final List<Protocol> protocols;

    @Nullable
    private final Proxy proxy;

    @NotNull
    private final Authenticator proxyAuthenticator;

    @NotNull
    private final ProxySelector proxySelector;
    private final int readTimeoutMillis;
    private final boolean retryOnConnectionFailure;

    @NotNull
    private final RouteDatabase routeDatabase;

    @NotNull
    private final SocketFactory socketFactory;

    @Nullable
    private final SSLSocketFactory sslSocketFactoryOrNull;
    private final int writeTimeoutMillis;

    @Nullable
    private final X509TrustManager x509TrustManager;

    @Metadata
    public static final class Builder {

        @NotNull
        private Authenticator authenticator;

        @Nullable
        private Cache cache;
        private int callTimeout;

        @Nullable
        private CertificateChainCleaner certificateChainCleaner;

        @NotNull
        private CertificatePinner certificatePinner;
        private int connectTimeout;

        @NotNull
        private ConnectionPool connectionPool;

        @NotNull
        private List<ConnectionSpec> connectionSpecs;

        @NotNull
        private CookieJar cookieJar;

        @NotNull
        private Dispatcher dispatcher;

        @NotNull
        private Dns dns;

        @NotNull
        private EventListener.Factory eventListenerFactory;
        private boolean followRedirects;
        private boolean followSslRedirects;

        @NotNull
        private HostnameVerifier hostnameVerifier;

        @NotNull
        private final List<Interceptor> interceptors;
        private long minWebSocketMessageToCompress;

        @NotNull
        private final List<Interceptor> networkInterceptors;
        private int pingInterval;

        @NotNull
        private List<? extends Protocol> protocols;

        @Nullable
        private Proxy proxy;

        @NotNull
        private Authenticator proxyAuthenticator;

        @Nullable
        private ProxySelector proxySelector;
        private int readTimeout;
        private boolean retryOnConnectionFailure;

        @Nullable
        private RouteDatabase routeDatabase;

        @NotNull
        private SocketFactory socketFactory;

        @Nullable
        private SSLSocketFactory sslSocketFactoryOrNull;
        private int writeTimeout;

        @Nullable
        private X509TrustManager x509TrustManagerOrNull;

        public Builder() {
            this.dispatcher = new Dispatcher();
            this.connectionPool = new ConnectionPool();
            this.interceptors = new ArrayList();
            this.networkInterceptors = new ArrayList();
            this.eventListenerFactory = Util.asFactory(EventListener.NONE);
            this.retryOnConnectionFailure = true;
            Authenticator r1 = Authenticator.NONE;
            this.authenticator = r1;
            this.followRedirects = true;
            this.followSslRedirects = true;
            this.cookieJar = CookieJar.NO_COOKIES;
            this.dns = Dns.SYSTEM;
            this.proxyAuthenticator = r1;
            SocketFactory r0 = SocketFactory.getDefault();
            Intrinsics.checkNotNullExpressionValue(r0, "getDefault()");
            this.socketFactory = r0;
            Companion r2 = OkHttpClient.Companion;
            this.connectionSpecs = r2.getDEFAULT_CONNECTION_SPECS$okhttp();
            this.protocols = r2.getDEFAULT_PROTOCOLS$okhttp();
            this.hostnameVerifier = OkHostnameVerifier.INSTANCE;
            this.certificatePinner = CertificatePinner.DEFAULT;
            this.connectTimeout = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
            this.readTimeout = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
            this.writeTimeout = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
            this.minWebSocketMessageToCompress = 1024;
        }

        public Builder(@NotNull OkHttpClient r3) {
            Intrinsics.checkNotNullParameter(r3, "okHttpClient");
            this();
            this.dispatcher = r3.dispatcher();
            this.connectionPool = r3.connectionPool();
            r.A(this.interceptors, r3.interceptors());
            r.A(this.networkInterceptors, r3.networkInterceptors());
            this.eventListenerFactory = r3.eventListenerFactory();
            this.retryOnConnectionFailure = r3.retryOnConnectionFailure();
            this.authenticator = r3.authenticator();
            this.followRedirects = r3.followRedirects();
            this.followSslRedirects = r3.followSslRedirects();
            this.cookieJar = r3.cookieJar();
            this.cache = r3.cache();
            this.dns = r3.dns();
            this.proxy = r3.proxy();
            this.proxySelector = r3.proxySelector();
            this.proxyAuthenticator = r3.proxyAuthenticator();
            this.socketFactory = r3.socketFactory();
            this.sslSocketFactoryOrNull = OkHttpClient.access$getSslSocketFactoryOrNull$p(r3);
            this.x509TrustManagerOrNull = r3.x509TrustManager();
            this.connectionSpecs = r3.connectionSpecs();
            this.protocols = r3.protocols();
            this.hostnameVerifier = r3.hostnameVerifier();
            this.certificatePinner = r3.certificatePinner();
            this.certificateChainCleaner = r3.certificateChainCleaner();
            this.callTimeout = r3.callTimeoutMillis();
            this.connectTimeout = r3.connectTimeoutMillis();
            this.readTimeout = r3.readTimeoutMillis();
            this.writeTimeout = r3.writeTimeoutMillis();
            this.pingInterval = r3.pingIntervalMillis();
            this.minWebSocketMessageToCompress = r3.minWebSocketMessageToCompress();
            this.routeDatabase = r3.getRouteDatabase();
        }

        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -addInterceptor, reason: not valid java name */
        public final Builder m951addInterceptor(@NotNull final Function1<? super Interceptor.Chain, Response> r2) {
            Intrinsics.checkNotNullParameter(r2, "block");
            return addInterceptor(new OkHttpClient$Builder$addInterceptor$2(r2));
        }

        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -addNetworkInterceptor, reason: not valid java name */
        public final Builder m952addNetworkInterceptor(@NotNull final Function1<? super Interceptor.Chain, Response> r2) {
            Intrinsics.checkNotNullParameter(r2, "block");
            return addNetworkInterceptor(new OkHttpClient$Builder$addNetworkInterceptor$2(r2));
        }

        @NotNull
        public final Builder addInterceptor(@NotNull Interceptor r2) {
            Intrinsics.checkNotNullParameter(r2, "interceptor");
            getInterceptors$okhttp().add(r2);
            return this;
        }

        @NotNull
        public final Builder addNetworkInterceptor(@NotNull Interceptor r2) {
            Intrinsics.checkNotNullParameter(r2, "interceptor");
            getNetworkInterceptors$okhttp().add(r2);
            return this;
        }

        @NotNull
        public final Builder authenticator(@NotNull Authenticator r2) {
            Intrinsics.checkNotNullParameter(r2, "authenticator");
            setAuthenticator$okhttp(r2);
            return this;
        }

        @NotNull
        public final OkHttpClient build() {
            return new OkHttpClient(this);
        }

        @NotNull
        public final Builder cache(@Nullable Cache r1) {
            setCache$okhttp(r1);
            return this;
        }

        @NotNull
        public final Builder callTimeout(long r2, @NotNull TimeUnit r4) {
            Intrinsics.checkNotNullParameter(r4, "unit");
            setCallTimeout$okhttp(Util.checkDuration("timeout", r2, r4));
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final Builder callTimeout(@NotNull Duration r3) {
            Intrinsics.checkNotNullParameter(r3, "duration");
            callTimeout(a.a(r3), TimeUnit.MILLISECONDS);
            return this;
        }

        @NotNull
        public final Builder certificatePinner(@NotNull CertificatePinner r2) {
            Intrinsics.checkNotNullParameter(r2, "certificatePinner");
            if (Intrinsics.c(r2, getCertificatePinner$okhttp()) == true) goto L5;
            setRouteDatabase$okhttp(null);
        L5:
            setCertificatePinner$okhttp(r2);
            return this;
        }

        @NotNull
        public final Builder connectTimeout(long r2, @NotNull TimeUnit r4) {
            Intrinsics.checkNotNullParameter(r4, "unit");
            setConnectTimeout$okhttp(Util.checkDuration("timeout", r2, r4));
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final Builder connectTimeout(@NotNull Duration r3) {
            Intrinsics.checkNotNullParameter(r3, "duration");
            connectTimeout(a.a(r3), TimeUnit.MILLISECONDS);
            return this;
        }

        @NotNull
        public final Builder connectionPool(@NotNull ConnectionPool r2) {
            Intrinsics.checkNotNullParameter(r2, "connectionPool");
            setConnectionPool$okhttp(r2);
            return this;
        }

        @NotNull
        public final Builder connectionSpecs(@NotNull List<ConnectionSpec> r2) {
            Intrinsics.checkNotNullParameter(r2, "connectionSpecs");
            if (Intrinsics.c(r2, getConnectionSpecs$okhttp()) == true) goto L5;
            setRouteDatabase$okhttp(null);
        L5:
            setConnectionSpecs$okhttp(Util.toImmutableList(r2));
            return this;
        }

        @NotNull
        public final Builder cookieJar(@NotNull CookieJar r2) {
            Intrinsics.checkNotNullParameter(r2, "cookieJar");
            setCookieJar$okhttp(r2);
            return this;
        }

        @NotNull
        public final Builder dispatcher(@NotNull Dispatcher r2) {
            Intrinsics.checkNotNullParameter(r2, "dispatcher");
            setDispatcher$okhttp(r2);
            return this;
        }

        @NotNull
        public final Builder dns(@NotNull Dns r2) {
            Intrinsics.checkNotNullParameter(r2, "dns");
            if (Intrinsics.c(r2, getDns$okhttp()) == true) goto L5;
            setRouteDatabase$okhttp(null);
        L5:
            setDns$okhttp(r2);
            return this;
        }

        @NotNull
        public final Builder eventListener(@NotNull EventListener r2) {
            Intrinsics.checkNotNullParameter(r2, "eventListener");
            setEventListenerFactory$okhttp(Util.asFactory(r2));
            return this;
        }

        @NotNull
        public final Builder eventListenerFactory(@NotNull EventListener.Factory r2) {
            Intrinsics.checkNotNullParameter(r2, "eventListenerFactory");
            setEventListenerFactory$okhttp(r2);
            return this;
        }

        @NotNull
        public final Builder followRedirects(boolean r1) {
            setFollowRedirects$okhttp(r1);
            return this;
        }

        @NotNull
        public final Builder followSslRedirects(boolean r1) {
            setFollowSslRedirects$okhttp(r1);
            return this;
        }

        @NotNull
        public final Authenticator getAuthenticator$okhttp() {
            return this.authenticator;
        }

        @Nullable
        public final Cache getCache$okhttp() {
            return this.cache;
        }

        public final int getCallTimeout$okhttp() {
            return this.callTimeout;
        }

        @Nullable
        public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
            return this.certificateChainCleaner;
        }

        @NotNull
        public final CertificatePinner getCertificatePinner$okhttp() {
            return this.certificatePinner;
        }

        public final int getConnectTimeout$okhttp() {
            return this.connectTimeout;
        }

        @NotNull
        public final ConnectionPool getConnectionPool$okhttp() {
            return this.connectionPool;
        }

        @NotNull
        public final List<ConnectionSpec> getConnectionSpecs$okhttp() {
            return this.connectionSpecs;
        }

        @NotNull
        public final CookieJar getCookieJar$okhttp() {
            return this.cookieJar;
        }

        @NotNull
        public final Dispatcher getDispatcher$okhttp() {
            return this.dispatcher;
        }

        @NotNull
        public final Dns getDns$okhttp() {
            return this.dns;
        }

        @NotNull
        public final EventListener.Factory getEventListenerFactory$okhttp() {
            return this.eventListenerFactory;
        }

        public final boolean getFollowRedirects$okhttp() {
            return this.followRedirects;
        }

        public final boolean getFollowSslRedirects$okhttp() {
            return this.followSslRedirects;
        }

        @NotNull
        public final HostnameVerifier getHostnameVerifier$okhttp() {
            return this.hostnameVerifier;
        }

        @NotNull
        public final List<Interceptor> getInterceptors$okhttp() {
            return this.interceptors;
        }

        public final long getMinWebSocketMessageToCompress$okhttp() {
            return this.minWebSocketMessageToCompress;
        }

        @NotNull
        public final List<Interceptor> getNetworkInterceptors$okhttp() {
            return this.networkInterceptors;
        }

        public final int getPingInterval$okhttp() {
            return this.pingInterval;
        }

        @NotNull
        public final List<Protocol> getProtocols$okhttp() {
            return this.protocols;
        }

        @Nullable
        public final Proxy getProxy$okhttp() {
            return this.proxy;
        }

        @NotNull
        public final Authenticator getProxyAuthenticator$okhttp() {
            return this.proxyAuthenticator;
        }

        @Nullable
        public final ProxySelector getProxySelector$okhttp() {
            return this.proxySelector;
        }

        public final int getReadTimeout$okhttp() {
            return this.readTimeout;
        }

        public final boolean getRetryOnConnectionFailure$okhttp() {
            return this.retryOnConnectionFailure;
        }

        @Nullable
        public final RouteDatabase getRouteDatabase$okhttp() {
            return this.routeDatabase;
        }

        @NotNull
        public final SocketFactory getSocketFactory$okhttp() {
            return this.socketFactory;
        }

        @Nullable
        public final SSLSocketFactory getSslSocketFactoryOrNull$okhttp() {
            return this.sslSocketFactoryOrNull;
        }

        public final int getWriteTimeout$okhttp() {
            return this.writeTimeout;
        }

        @Nullable
        public final X509TrustManager getX509TrustManagerOrNull$okhttp() {
            return this.x509TrustManagerOrNull;
        }

        @NotNull
        public final Builder hostnameVerifier(@NotNull HostnameVerifier r2) {
            Intrinsics.checkNotNullParameter(r2, "hostnameVerifier");
            if (Intrinsics.c(r2, getHostnameVerifier$okhttp()) == true) goto L5;
            setRouteDatabase$okhttp(null);
        L5:
            setHostnameVerifier$okhttp(r2);
            return this;
        }

        @NotNull
        public final List<Interceptor> interceptors() {
            return this.interceptors;
        }

        @NotNull
        public final Builder minWebSocketMessageToCompress(long r4) {
            if (r4 < 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L10;
            setMinWebSocketMessageToCompress$okhttp(r4);
            return this;
        L10:
            throw new IllegalArgumentException(Intrinsics.o("minWebSocketMessageToCompress must be positive: ", Long.valueOf(r4)).toString());
        L5:
            r0 = false;
            goto L6
        }

        @NotNull
        public final List<Interceptor> networkInterceptors() {
            return this.networkInterceptors;
        }

        @NotNull
        public final Builder pingInterval(long r2, @NotNull TimeUnit r4) {
            Intrinsics.checkNotNullParameter(r4, "unit");
            setPingInterval$okhttp(Util.checkDuration("interval", r2, r4));
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final Builder pingInterval(@NotNull Duration r3) {
            Intrinsics.checkNotNullParameter(r3, "duration");
            pingInterval(a.a(r3), TimeUnit.MILLISECONDS);
            return this;
        }

        @NotNull
        public final Builder protocols(@NotNull List<? extends Protocol> r5) {
            Intrinsics.checkNotNullParameter(r5, "protocols");
            List r6 = r.X0(r5);
            Protocol r0 = Protocol.H2_PRIOR_KNOWLEDGE;
            boolean r2 = false;
            if (r6.contains(r0) == false) goto L5;
        L8:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L32;
            if (r6.contains(r0) == true) goto L13;
        L14:
            r2 = true;
        L15:
            if (r2 == false) goto L30;
            if ((!r6.contains(Protocol.HTTP_1_0)) == false) goto L28;
            if ((!r6.contains(null)) == false) goto L26;
            r6.remove(Protocol.SPDY_3);
            if (Intrinsics.c(r6, getProtocols$okhttp()) == true) goto L23;
            setRouteDatabase$okhttp(null);
        L23:
            List<? extends Protocol> r7 = Collections.unmodifiableList(r6);
            Intrinsics.checkNotNullExpressionValue(r7, "unmodifiableList(protocolsCopy)");
            setProtocols$okhttp(r7);
            return this;
        L26:
            throw new IllegalArgumentException("protocols must not contain null".toString());
        L28:
            throw new IllegalArgumentException(Intrinsics.o("protocols must not contain http/1.0: ", r6).toString());
        L30:
            throw new IllegalArgumentException(Intrinsics.o("protocols containing h2_prior_knowledge cannot use other protocols: ", r6).toString());
        L13:
            if (r6.size() > 1) goto L15;
        L32:
            throw new IllegalArgumentException(Intrinsics.o("protocols must contain h2_prior_knowledge or http/1.1: ", r6).toString());
        L5:
            if (r6.contains(Protocol.HTTP_1_1) == true) goto L8;
            r1 = false;
            goto L9
        }

        @NotNull
        public final Builder proxy(@Nullable Proxy r2) {
            if (Intrinsics.c(r2, getProxy$okhttp()) == true) goto L5;
            setRouteDatabase$okhttp(null);
        L5:
            setProxy$okhttp(r2);
            return this;
        }

        @NotNull
        public final Builder proxyAuthenticator(@NotNull Authenticator r2) {
            Intrinsics.checkNotNullParameter(r2, "proxyAuthenticator");
            if (Intrinsics.c(r2, getProxyAuthenticator$okhttp()) == true) goto L5;
            setRouteDatabase$okhttp(null);
        L5:
            setProxyAuthenticator$okhttp(r2);
            return this;
        }

        @NotNull
        public final Builder proxySelector(@NotNull ProxySelector r2) {
            Intrinsics.checkNotNullParameter(r2, "proxySelector");
            if (Intrinsics.c(r2, getProxySelector$okhttp()) == true) goto L5;
            setRouteDatabase$okhttp(null);
        L5:
            setProxySelector$okhttp(r2);
            return this;
        }

        @NotNull
        public final Builder readTimeout(long r2, @NotNull TimeUnit r4) {
            Intrinsics.checkNotNullParameter(r4, "unit");
            setReadTimeout$okhttp(Util.checkDuration("timeout", r2, r4));
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final Builder readTimeout(@NotNull Duration r3) {
            Intrinsics.checkNotNullParameter(r3, "duration");
            readTimeout(a.a(r3), TimeUnit.MILLISECONDS);
            return this;
        }

        @NotNull
        public final Builder retryOnConnectionFailure(boolean r1) {
            setRetryOnConnectionFailure$okhttp(r1);
            return this;
        }

        public final void setAuthenticator$okhttp(@NotNull Authenticator r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.authenticator = r2;
        }

        public final void setCache$okhttp(@Nullable Cache r1) {
            this.cache = r1;
        }

        public final void setCallTimeout$okhttp(int r1) {
            this.callTimeout = r1;
        }

        public final void setCertificateChainCleaner$okhttp(@Nullable CertificateChainCleaner r1) {
            this.certificateChainCleaner = r1;
        }

        public final void setCertificatePinner$okhttp(@NotNull CertificatePinner r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.certificatePinner = r2;
        }

        public final void setConnectTimeout$okhttp(int r1) {
            this.connectTimeout = r1;
        }

        public final void setConnectionPool$okhttp(@NotNull ConnectionPool r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.connectionPool = r2;
        }

        public final void setConnectionSpecs$okhttp(@NotNull List<ConnectionSpec> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.connectionSpecs = r2;
        }

        public final void setCookieJar$okhttp(@NotNull CookieJar r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.cookieJar = r2;
        }

        public final void setDispatcher$okhttp(@NotNull Dispatcher r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.dispatcher = r2;
        }

        public final void setDns$okhttp(@NotNull Dns r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.dns = r2;
        }

        public final void setEventListenerFactory$okhttp(@NotNull EventListener.Factory r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.eventListenerFactory = r2;
        }

        public final void setFollowRedirects$okhttp(boolean r1) {
            this.followRedirects = r1;
        }

        public final void setFollowSslRedirects$okhttp(boolean r1) {
            this.followSslRedirects = r1;
        }

        public final void setHostnameVerifier$okhttp(@NotNull HostnameVerifier r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.hostnameVerifier = r2;
        }

        public final void setMinWebSocketMessageToCompress$okhttp(long r1) {
            this.minWebSocketMessageToCompress = r1;
        }

        public final void setPingInterval$okhttp(int r1) {
            this.pingInterval = r1;
        }

        public final void setProtocols$okhttp(@NotNull List<? extends Protocol> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.protocols = r2;
        }

        public final void setProxy$okhttp(@Nullable Proxy r1) {
            this.proxy = r1;
        }

        public final void setProxyAuthenticator$okhttp(@NotNull Authenticator r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.proxyAuthenticator = r2;
        }

        public final void setProxySelector$okhttp(@Nullable ProxySelector r1) {
            this.proxySelector = r1;
        }

        public final void setReadTimeout$okhttp(int r1) {
            this.readTimeout = r1;
        }

        public final void setRetryOnConnectionFailure$okhttp(boolean r1) {
            this.retryOnConnectionFailure = r1;
        }

        public final void setRouteDatabase$okhttp(@Nullable RouteDatabase r1) {
            this.routeDatabase = r1;
        }

        public final void setSocketFactory$okhttp(@NotNull SocketFactory r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.socketFactory = r2;
        }

        public final void setSslSocketFactoryOrNull$okhttp(@Nullable SSLSocketFactory r1) {
            this.sslSocketFactoryOrNull = r1;
        }

        public final void setWriteTimeout$okhttp(int r1) {
            this.writeTimeout = r1;
        }

        public final void setX509TrustManagerOrNull$okhttp(@Nullable X509TrustManager r1) {
            this.x509TrustManagerOrNull = r1;
        }

        @NotNull
        public final Builder socketFactory(@NotNull SocketFactory r2) {
            Intrinsics.checkNotNullParameter(r2, "socketFactory");
            if ((!(r2 instanceof SSLSocketFactory)) == false) goto L10;
            if (Intrinsics.c(r2, getSocketFactory$okhttp()) == true) goto L7;
            setRouteDatabase$okhttp(null);
        L7:
            setSocketFactory$okhttp(r2);
            return this;
        L10:
            throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory".toString());
        }

        @Deprecated
        @NotNull
        public final Builder sslSocketFactory(@NotNull SSLSocketFactory r5) {
            Intrinsics.checkNotNullParameter(r5, "sslSocketFactory");
            if (Intrinsics.c(r5, getSslSocketFactoryOrNull$okhttp()) == true) goto L5;
            setRouteDatabase$okhttp(null);
        L5:
            setSslSocketFactoryOrNull$okhttp(r5);
            Platform.Companion r0 = Platform.Companion;
            X509TrustManager r1 = r0.get().trustManager(r5);
            if (r1 == null) goto L10;
            setX509TrustManagerOrNull$okhttp(r1);
            Platform r6 = r0.get();
            X509TrustManager r2 = getX509TrustManagerOrNull$okhttp();
            Intrinsics.e(r2);
            setCertificateChainCleaner$okhttp(r6.buildCertificateChainCleaner(r2));
            return this;
        L10:
            throw new IllegalStateException("Unable to extract the trust manager on " + r0.get() + ", sslSocketFactory is " + r5.getClass());
        }

        @NotNull
        public final Builder sslSocketFactory(@NotNull SSLSocketFactory r2, @NotNull X509TrustManager r3) {
            Intrinsics.checkNotNullParameter(r2, "sslSocketFactory");
            Intrinsics.checkNotNullParameter(r3, "trustManager");
            if (Intrinsics.c(r2, getSslSocketFactoryOrNull$okhttp()) == true) goto L5;
        L6:
            setRouteDatabase$okhttp(null);
        L7:
            setSslSocketFactoryOrNull$okhttp(r2);
            setCertificateChainCleaner$okhttp(CertificateChainCleaner.Companion.get(r3));
            setX509TrustManagerOrNull$okhttp(r3);
            return this;
        L5:
            if (Intrinsics.c(r3, getX509TrustManagerOrNull$okhttp()) == true) goto L7;
            goto L6
        }

        @NotNull
        public final Builder writeTimeout(long r2, @NotNull TimeUnit r4) {
            Intrinsics.checkNotNullParameter(r4, "unit");
            setWriteTimeout$okhttp(Util.checkDuration("timeout", r2, r4));
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final Builder writeTimeout(@NotNull Duration r3) {
            Intrinsics.checkNotNullParameter(r3, "duration");
            writeTimeout(a.a(r3), TimeUnit.MILLISECONDS);
            return this;
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final List<ConnectionSpec> getDEFAULT_CONNECTION_SPECS$okhttp() {
            return OkHttpClient.access$getDEFAULT_CONNECTION_SPECS$cp();
        }

        @NotNull
        public final List<Protocol> getDEFAULT_PROTOCOLS$okhttp() {
            return OkHttpClient.access$getDEFAULT_PROTOCOLS$cp();
        }
    }

    static {
        Companion = new Companion(null);
        DEFAULT_PROTOCOLS = Util.immutableListOf(new Protocol[]{Protocol.HTTP_2, Protocol.HTTP_1_1});
        DEFAULT_CONNECTION_SPECS = Util.immutableListOf(new ConnectionSpec[]{ConnectionSpec.MODERN_TLS, ConnectionSpec.CLEARTEXT});
    }

    public OkHttpClient() {
        this(new Builder());
    }

    public OkHttpClient(@NotNull Builder r4) {
        Intrinsics.checkNotNullParameter(r4, "builder");
        this.dispatcher = r4.getDispatcher$okhttp();
        this.connectionPool = r4.getConnectionPool$okhttp();
        this.interceptors = Util.toImmutableList(r4.getInterceptors$okhttp());
        this.networkInterceptors = Util.toImmutableList(r4.getNetworkInterceptors$okhttp());
        this.eventListenerFactory = r4.getEventListenerFactory$okhttp();
        this.retryOnConnectionFailure = r4.getRetryOnConnectionFailure$okhttp();
        this.authenticator = r4.getAuthenticator$okhttp();
        this.followRedirects = r4.getFollowRedirects$okhttp();
        this.followSslRedirects = r4.getFollowSslRedirects$okhttp();
        this.cookieJar = r4.getCookieJar$okhttp();
        this.cache = r4.getCache$okhttp();
        this.dns = r4.getDns$okhttp();
        this.proxy = r4.getProxy$okhttp();
        if (r4.getProxy$okhttp() == null) goto L5;
    L4:
        ProxySelector r0 = NullProxySelector.INSTANCE;
    L10:
        this.proxySelector = r0;
        this.proxyAuthenticator = r4.getProxyAuthenticator$okhttp();
        this.socketFactory = r4.getSocketFactory$okhttp();
        List<ConnectionSpec> r1 = r4.getConnectionSpecs$okhttp();
        this.connectionSpecs = r1;
        this.protocols = r4.getProtocols$okhttp();
        this.hostnameVerifier = r4.getHostnameVerifier$okhttp();
        this.callTimeoutMillis = r4.getCallTimeout$okhttp();
        this.connectTimeoutMillis = r4.getConnectTimeout$okhttp();
        this.readTimeoutMillis = r4.getReadTimeout$okhttp();
        this.writeTimeoutMillis = r4.getWriteTimeout$okhttp();
        this.pingIntervalMillis = r4.getPingInterval$okhttp();
        this.minWebSocketMessageToCompress = r4.getMinWebSocketMessageToCompress$okhttp();
        RouteDatabase r2 = r4.getRouteDatabase$okhttp();
        if (r2 != null) goto L13;
        r2 = new RouteDatabase();
    L13:
        this.routeDatabase = r2;
        boolean r3 = true;
        if ((r1 instanceof Collection) == true) goto L16;
    L18:
        Iterator<T> r5 = r1.iterator();
    L20:
        if (r5.hasNext() == false) goto L24;
        if (((ConnectionSpec) r5.next()).isTls() == false) goto L20;
        r3 = false;
    L24:
        if (r3 == false) goto L28;
        this.sslSocketFactoryOrNull = null;
        this.certificateChainCleaner = null;
        this.x509TrustManager = null;
        CertificatePinner r6 = CertificatePinner.DEFAULT;
    L26:
        this.certificatePinner = r6;
        verifyClientState();
        return;
    L28:
        if (r4.getSslSocketFactoryOrNull$okhttp() == null) goto L30;
        this.sslSocketFactoryOrNull = r4.getSslSocketFactoryOrNull$okhttp();
        CertificateChainCleaner r7 = r4.getCertificateChainCleaner$okhttp();
        Intrinsics.e(r7);
        this.certificateChainCleaner = r7;
        X509TrustManager r8 = r4.getX509TrustManagerOrNull$okhttp();
        Intrinsics.e(r8);
        this.x509TrustManager = r8;
    L31:
        CertificatePinner r9 = r4.getCertificatePinner$okhttp();
        Intrinsics.e(r7);
        r6 = r9.withCertificateChainCleaner$okhttp(r7);
        goto L26
    L30:
        Platform.Companion r10 = Platform.Companion;
        X509TrustManager r11 = r10.get().platformTrustManager();
        this.x509TrustManager = r11;
        Platform r12 = r10.get();
        Intrinsics.e(r11);
        this.sslSocketFactoryOrNull = r12.newSslSocketFactory(r11);
        CertificateChainCleaner.Companion r13 = CertificateChainCleaner.Companion;
        Intrinsics.e(r11);
        r7 = r13.get(r11);
        this.certificateChainCleaner = r7;
        goto L31
    L16:
        if (r1.isEmpty() == false) goto L18;
    L5:
        r0 = r4.getProxySelector$okhttp();
        if (r0 != null) goto L8;
        r0 = ProxySelector.getDefault();
    L8:
        if (r0 != null) goto L10;
        goto L10
    }

    public static final /* synthetic */ List access$getDEFAULT_CONNECTION_SPECS$cp() {
        return DEFAULT_CONNECTION_SPECS;
    }

    public static final /* synthetic */ List access$getDEFAULT_PROTOCOLS$cp() {
        return DEFAULT_PROTOCOLS;
    }

    public static final /* synthetic */ SSLSocketFactory access$getSslSocketFactoryOrNull$p(OkHttpClient r0) {
        return r0.sslSocketFactoryOrNull;
    }

    private final void verifyClientState() {
        boolean r2 = true;
        if ((!this.interceptors.contains(null)) == false) goto L61;
        if ((!this.networkInterceptors.contains(null)) == false) goto L59;
        List<ConnectionSpec> r0 = this.connectionSpecs;
        if ((r0 instanceof Collection) == true) goto L9;
    L11:
        Iterator<T> r1 = r0.iterator();
    L13:
        if (r1.hasNext() == false) goto L10;
        if (((ConnectionSpec) r1.next()).isTls() == false) goto L13;
        boolean r3 = false;
    L17:
        if (r3 == false) goto L46;
        if (this.sslSocketFactoryOrNull != null) goto L21;
        boolean r4 = true;
    L23:
        if (r4 == false) goto L44;
        if (this.certificateChainCleaner != null) goto L27;
        boolean r5 = true;
    L28:
        if (r5 == false) goto L42;
        if (this.x509TrustManager == null) goto L33;
        r2 = false;
    L33:
        if (r2 == false) goto L40;
        if (Intrinsics.c(this.certificatePinner, CertificatePinner.DEFAULT) == false) goto L38;
        return;
    L38:
        throw new IllegalStateException("Check failed.".toString());
    L40:
        throw new IllegalStateException("Check failed.".toString());
    L42:
        throw new IllegalStateException("Check failed.".toString());
    L27:
        r5 = false;
        goto L28
    L44:
        throw new IllegalStateException("Check failed.".toString());
    L21:
        r4 = false;
        goto L23
    L46:
        if (this.sslSocketFactoryOrNull == null) goto L57;
        if (this.certificateChainCleaner == null) goto L55;
        if (this.x509TrustManager == null) goto L53;
        return;
    L53:
        throw new IllegalStateException("x509TrustManager == null".toString());
    L55:
        throw new IllegalStateException("certificateChainCleaner == null".toString());
    L57:
        throw new IllegalStateException("sslSocketFactory == null".toString());
    L10:
        r3 = true;
        goto L17
    L9:
        if (r0.isEmpty() == false) goto L11;
    L59:
        throw new IllegalStateException(Intrinsics.o("Null network interceptor: ", networkInterceptors()).toString());
    L61:
        throw new IllegalStateException(Intrinsics.o("Null interceptor: ", interceptors()).toString());
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_authenticator, reason: not valid java name */
    public final Authenticator m925deprecated_authenticator() {
        return this.authenticator;
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_cache, reason: not valid java name */
    public final Cache m926deprecated_cache() {
        return this.cache;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_callTimeoutMillis, reason: not valid java name */
    public final int m927deprecated_callTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_certificatePinner, reason: not valid java name */
    public final CertificatePinner m928deprecated_certificatePinner() {
        return this.certificatePinner;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_connectTimeoutMillis, reason: not valid java name */
    public final int m929deprecated_connectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_connectionPool, reason: not valid java name */
    public final ConnectionPool m930deprecated_connectionPool() {
        return this.connectionPool;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_connectionSpecs, reason: not valid java name */
    public final List<ConnectionSpec> m931deprecated_connectionSpecs() {
        return this.connectionSpecs;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_cookieJar, reason: not valid java name */
    public final CookieJar m932deprecated_cookieJar() {
        return this.cookieJar;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_dispatcher, reason: not valid java name */
    public final Dispatcher m933deprecated_dispatcher() {
        return this.dispatcher;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_dns, reason: not valid java name */
    public final Dns m934deprecated_dns() {
        return this.dns;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_eventListenerFactory, reason: not valid java name */
    public final EventListener.Factory m935deprecated_eventListenerFactory() {
        return this.eventListenerFactory;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_followRedirects, reason: not valid java name */
    public final boolean m936deprecated_followRedirects() {
        return this.followRedirects;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_followSslRedirects, reason: not valid java name */
    public final boolean m937deprecated_followSslRedirects() {
        return this.followSslRedirects;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_hostnameVerifier, reason: not valid java name */
    public final HostnameVerifier m938deprecated_hostnameVerifier() {
        return this.hostnameVerifier;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_interceptors, reason: not valid java name */
    public final List<Interceptor> m939deprecated_interceptors() {
        return this.interceptors;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_networkInterceptors, reason: not valid java name */
    public final List<Interceptor> m940deprecated_networkInterceptors() {
        return this.networkInterceptors;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_pingIntervalMillis, reason: not valid java name */
    public final int m941deprecated_pingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_protocols, reason: not valid java name */
    public final List<Protocol> m942deprecated_protocols() {
        return this.protocols;
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_proxy, reason: not valid java name */
    public final Proxy m943deprecated_proxy() {
        return this.proxy;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_proxyAuthenticator, reason: not valid java name */
    public final Authenticator m944deprecated_proxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_proxySelector, reason: not valid java name */
    public final ProxySelector m945deprecated_proxySelector() {
        return this.proxySelector;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_readTimeoutMillis, reason: not valid java name */
    public final int m946deprecated_readTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_retryOnConnectionFailure, reason: not valid java name */
    public final boolean m947deprecated_retryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_socketFactory, reason: not valid java name */
    public final SocketFactory m948deprecated_socketFactory() {
        return this.socketFactory;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_sslSocketFactory, reason: not valid java name */
    public final SSLSocketFactory m949deprecated_sslSocketFactory() {
        return sslSocketFactory();
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_writeTimeoutMillis, reason: not valid java name */
    public final int m950deprecated_writeTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    @JvmName
    @NotNull
    public final Authenticator authenticator() {
        return this.authenticator;
    }

    @JvmName
    @Nullable
    public final Cache cache() {
        return this.cache;
    }

    @JvmName
    public final int callTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    @JvmName
    @Nullable
    public final CertificateChainCleaner certificateChainCleaner() {
        return this.certificateChainCleaner;
    }

    @JvmName
    @NotNull
    public final CertificatePinner certificatePinner() {
        return this.certificatePinner;
    }

    @NotNull
    public Object clone() {
        return super.clone();
    }

    @JvmName
    public final int connectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    @JvmName
    @NotNull
    public final ConnectionPool connectionPool() {
        return this.connectionPool;
    }

    @JvmName
    @NotNull
    public final List<ConnectionSpec> connectionSpecs() {
        return this.connectionSpecs;
    }

    @JvmName
    @NotNull
    public final CookieJar cookieJar() {
        return this.cookieJar;
    }

    @JvmName
    @NotNull
    public final Dispatcher dispatcher() {
        return this.dispatcher;
    }

    @JvmName
    @NotNull
    public final Dns dns() {
        return this.dns;
    }

    @JvmName
    @NotNull
    public final EventListener.Factory eventListenerFactory() {
        return this.eventListenerFactory;
    }

    @JvmName
    public final boolean followRedirects() {
        return this.followRedirects;
    }

    @JvmName
    public final boolean followSslRedirects() {
        return this.followSslRedirects;
    }

    @NotNull
    public final RouteDatabase getRouteDatabase() {
        return this.routeDatabase;
    }

    @JvmName
    @NotNull
    public final HostnameVerifier hostnameVerifier() {
        return this.hostnameVerifier;
    }

    @JvmName
    @NotNull
    public final List<Interceptor> interceptors() {
        return this.interceptors;
    }

    @JvmName
    public final long minWebSocketMessageToCompress() {
        return this.minWebSocketMessageToCompress;
    }

    @JvmName
    @NotNull
    public final List<Interceptor> networkInterceptors() {
        return this.networkInterceptors;
    }

    @NotNull
    public Builder newBuilder() {
        return new Builder(this);
    }

    @Override // okhttp3.Call.Factory
    @NotNull
    public Call newCall(@NotNull Request r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new RealCall(this, r3, false);
    }

    @Override // okhttp3.WebSocket.Factory
    @NotNull
    public WebSocket newWebSocket(@NotNull Request r12, @NotNull WebSocketListener r13) {
        Intrinsics.checkNotNullParameter(r12, "request");
        Intrinsics.checkNotNullParameter(r13, "listener");
        RealWebSocket r0 = new RealWebSocket(TaskRunner.INSTANCE, r12, r13, new Random(), this.pingIntervalMillis, null, this.minWebSocketMessageToCompress);
        r0.connect(this);
        return r0;
    }

    @JvmName
    public final int pingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    @JvmName
    @NotNull
    public final List<Protocol> protocols() {
        return this.protocols;
    }

    @JvmName
    @Nullable
    public final Proxy proxy() {
        return this.proxy;
    }

    @JvmName
    @NotNull
    public final Authenticator proxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    @JvmName
    @NotNull
    public final ProxySelector proxySelector() {
        return this.proxySelector;
    }

    @JvmName
    public final int readTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    @JvmName
    public final boolean retryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    @JvmName
    @NotNull
    public final SocketFactory socketFactory() {
        return this.socketFactory;
    }

    @JvmName
    @NotNull
    public final SSLSocketFactory sslSocketFactory() {
        SSLSocketFactory r0 = this.sslSocketFactoryOrNull;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    @JvmName
    public final int writeTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    @JvmName
    @Nullable
    public final X509TrustManager x509TrustManager() {
        return this.x509TrustManager;
    }
}
