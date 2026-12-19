package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.CipherSuite;
import okhttp3.Connection;
import okhttp3.ConnectionSpec;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class RealConnection extends Http2Connection.Listener implements Connection {

    @NotNull
    public static final Companion Companion = null;
    private int allocationLimit;

    @NotNull
    private final List<Reference<RealCall>> calls;

    @NotNull
    private final RealConnectionPool connectionPool;

    @Nullable
    private Handshake handshake;

    @Nullable
    private Http2Connection http2Connection;
    private long idleAtNs;
    private boolean noCoalescedConnections;
    private boolean noNewExchanges;

    @Nullable
    private Protocol protocol;

    @Nullable
    private Socket rawSocket;
    private int refusedStreamCount;

    @NotNull
    private final Route route;
    private int routeFailureCount;

    @Nullable
    private BufferedSink sink;

    @Nullable
    private Socket socket;

    @Nullable
    private BufferedSource source;
    private int successCount;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final RealConnection newTestConnection(@NotNull RealConnectionPool r2, @NotNull Route r3, @NotNull Socket r4, long r5) {
            Intrinsics.checkNotNullParameter(r2, "connectionPool");
            Intrinsics.checkNotNullParameter(r3, "route");
            Intrinsics.checkNotNullParameter(r4, "socket");
            RealConnection r0 = new RealConnection(r2, r3);
            RealConnection.access$setSocket$p(r0, r4);
            r0.setIdleAtNs$okhttp(r5);
            return r0;
        }
    }

    @Metadata
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[Proxy.Type.values().length];
            r0[Proxy.Type.DIRECT.ordinal()] = 1;
            r0[Proxy.Type.HTTP.ordinal()] = 2;
            $EnumSwitchMapping$0 = r0;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public RealConnection(@NotNull RealConnectionPool r2, @NotNull Route r3) {
        Intrinsics.checkNotNullParameter(r2, "connectionPool");
        Intrinsics.checkNotNullParameter(r3, "route");
        this.connectionPool = r2;
        this.route = r3;
        this.allocationLimit = 1;
        this.calls = new ArrayList();
        this.idleAtNs = Long.MAX_VALUE;
    }

    public static final /* synthetic */ Handshake access$getHandshake$p(RealConnection r0) {
        return r0.handshake;
    }

    public static final /* synthetic */ void access$setSocket$p(RealConnection r0, Socket r1) {
        r0.socket = r1;
    }

    private final boolean certificateSupportHost(HttpUrl r4, Handshake r5) {
        List<Certificate> r6 = r5.peerCertificates();
        if ((!r6.isEmpty()) == true) goto L5;
    L7:
        return false;
    L5:
        if (OkHostnameVerifier.INSTANCE.verify(r4.host(), (X509Certificate) r6.get(0)) == false) goto L7;
        return true;
    }

    private final void connectSocket(int r5, int r6, Call r7, EventListener r8) throws IOException {
        Proxy r0 = this.route.proxy();
        Address r1 = this.route.address();
        Proxy.Type r2 = r0.type();
        if (r2 != null) goto L5;
        int r3 = -1;
    L7:
        if (r3 != 1) goto L9;
    L11:
        Socket r4 = r1.socketFactory().createSocket();
        Intrinsics.e(r4);
    L12:
        this.rawSocket = r4;
        r8.connectStart(r7, this.route.socketAddress(), r0);
        r4.setSoTimeout(r6);
        Platform.Companion.get().connectSocket(r4, this.route.socketAddress(), r5);     // Catch: ConnectException -> L22
        this.source = Okio.buffer(Okio.source(r4));     // Catch: NullPointerException -> L16
        this.sink = Okio.buffer(Okio.sink(r4));     // Catch: NullPointerException -> L16
        return;
    L16:
        e = move-exception;
        if (Intrinsics.c(e.getMessage(), "throw with null exception") == true) goto L21;
        return;
    L21:
        throw new IOException(e);
    L22:
        e = move-exception;
        ConnectException r9 = new ConnectException(Intrinsics.o("Failed to connect to ", this.route.socketAddress()));
        r9.initCause(e);
        throw r9;
    L9:
        if (r3 == 2) goto L11;
        r4 = new Socket(r0);
        goto L12
    L5:
        r3 = WhenMappings.$EnumSwitchMapping$0[r2.ordinal()];
        goto L7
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
    private final void connectTls(ConnectionSpecSelector r11) throws IOException {
        final Address r0 = this.route.address();
        SSLSocketFactory r1 = r0.sslSocketFactory();
        SSLSocket r2 = null;
        String r3 = null;
        Intrinsics.e(r1);     // Catch: Throwable -> L31
        Socket r4 = r1.createSocket(this.rawSocket, r0.url().host(), r0.url().port(), true);     // Catch: Throwable -> L31
        if (r4 == null) goto L30;
        SSLSocket r5 = (SSLSocket) r4;     // Catch: Throwable -> L31
        ConnectionSpec r12 = r11.configureSecureSocket(r5);     // Catch: Throwable -> L27
        if (r12.supportsTlsExtensions() == false) goto L9;
        Platform.Companion.get().configureTlsExtensions(r5, r0.url().host(), r0.protocols());     // Catch: Throwable -> L27
    L9:
        r5.startHandshake();     // Catch: Throwable -> L27
        SSLSession r6 = r5.getSession();     // Catch: Throwable -> L27
        Handshake.Companion r7 = Handshake.Companion;     // Catch: Throwable -> L27
        Intrinsics.checkNotNullExpressionValue(r6, "sslSocketSession");     // Catch: Throwable -> L27
        final Handshake r8 = r7.get(r6);     // Catch: Throwable -> L27
        HostnameVerifier r9 = r0.hostnameVerifier();     // Catch: Throwable -> L27
        Intrinsics.e(r9);     // Catch: Throwable -> L27
        if (r9.verify(r0.url().host(), r6) == true) goto L17;
        List<Certificate> r13 = r8.peerCertificates();     // Catch: Throwable -> L27
        if ((!r13.isEmpty()) == false) goto L16;
        X509Certificate r14 = (X509Certificate) r13.get(0);     // Catch: Throwable -> L27
        throw new SSLPeerUnverifiedException(h.h("\n              |Hostname " + r0.url().host() + " not verified:\n              |    certificate: " + CertificatePinner.Companion.pin(r14) + "\n              |    DN: " + r14.getSubjectDN().getName() + "\n              |    subjectAltNames: " + OkHostnameVerifier.INSTANCE.allSubjectAltNames(r14) + "\n              ", null, 1, null));     // Catch: Throwable -> L27
    L16:
        throw new SSLPeerUnverifiedException("Hostname " + r0.url().host() + " not verified (no certificates)");     // Catch: Throwable -> L27
    L17:
        final CertificatePinner r10 = r0.certificatePinner();     // Catch: Throwable -> L27
        Intrinsics.e(r10);     // Catch: Throwable -> L27
        this.handshake = new Handshake(r8.tlsVersion(), r8.cipherSuite(), r8.localCertificates(), new AnonymousClass1(r10, r8, r0));     // Catch: Throwable -> L27
        r10.check$okhttp(r0.url().host(), new AnonymousClass2(this));     // Catch: Throwable -> L27
        if (r12.supportsTlsExtensions() == false) goto L20;
        r3 = Platform.Companion.get().getSelectedProtocol(r5);     // Catch: Throwable -> L27
    L20:
        this.socket = r5;     // Catch: Throwable -> L27
        this.source = Okio.buffer(Okio.source(r5));     // Catch: Throwable -> L27
        this.sink = Okio.buffer(Okio.sink(r5));     // Catch: Throwable -> L27
        if (r3 == null) goto L23;
        Protocol r15 = Protocol.Companion.get(r3);     // Catch: Throwable -> L27
    L24:
        this.protocol = r15;     // Catch: Throwable -> L27
        Platform.Companion.get().afterHandshake(r5);
        return;
    L23:
        r15 = Protocol.HTTP_1_1;     // Catch: Throwable -> L27
    L27:
        th = th;
        r2 = r5;
    L32:
        if (r2 == null) goto L34;
        Platform.Companion.get().afterHandshake(r2);
    L34:
        if (r2 == null) goto L37;
        Util.closeQuietly(r2);
    L37:
        throw th;
    L30:
        throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");     // Catch: Throwable -> L31
    L31:
        th = th;
        goto L32
    }

    private final void connectTunnel(int r7, int r8, int r9, Call r10, EventListener r11) throws IOException {
        Request r0 = createTunnelRequest();
        HttpUrl r1 = r0.url();
        int r2 = 0;
    L4:
        if (r2 >= 21) goto L13;
        r2 = r2 + 1;
        connectSocket(r7, r8, r10, r11);
        r0 = createTunnel(r8, r9, r0, r1);
        if (r0 == null) goto L18;
        Socket r3 = this.rawSocket;
        if (r3 == null) goto L12;
        Util.closeQuietly(r3);
    L12:
        this.rawSocket = null;
        this.sink = null;
        this.source = null;
        r11.connectEnd(r10, this.route.socketAddress(), this.route.proxy(), null);
        goto L4
    L18:
        return;
    }

    private final Request createTunnel(int r10, int r11, Request r12, HttpUrl r13) throws IOException {
        String r14 = "CONNECT " + Util.toHostHeader(r13, true) + " HTTP/1.1";
    L3:
        BufferedSource r0 = this.source;
        Intrinsics.e(r0);
        BufferedSink r2 = this.sink;
        Intrinsics.e(r2);
        Http1ExchangeCodec r3 = new Http1ExchangeCodec(null, this, r0, r2);
        TimeUnit r8 = TimeUnit.MILLISECONDS;
        r0.timeout().timeout(r10, r8);
        r2.timeout().timeout(r11, r8);
        r3.writeRequest(r12.headers(), r14);
        r3.finishRequest();
        Response.Builder r5 = r3.readResponseHeaders(false);
        Intrinsics.e(r5);
        Response r15 = r5.request(r12).build();
        r3.skipConnectBody(r15);
        int r4 = r15.code();
        if (r4 == 200) goto L18;
        if (r4 != 407) goto L16;
        Request r1 = this.route.address().proxyAuthenticator().authenticate(this.route, r15);
        if (r1 == null) goto L14;
        if (h.z("close", Response.header$default(r15, "Connection", null, 2, null), true) == true) goto L11;
        r12 = r1;
        goto L3
    L11:
        return r1;
    L14:
        throw new IOException("Failed to authenticate with proxy");
    L16:
        throw new IOException(Intrinsics.o("Unexpected response code for CONNECT: ", Integer.valueOf(r15.code())));
    L18:
        if (r0.getBuffer().exhausted() == false) goto L23;
        if (r2.getBuffer().exhausted() == false) goto L23;
        return null;
    L23:
        throw new IOException("TLS tunnel buffered too many bytes!");
    }

    private final Request createTunnelRequest() throws IOException {
        Request r0 = new Request.Builder().url(this.route.address().url()).method("CONNECT", null).header("Host", Util.toHostHeader(this.route.address().url(), true)).header("Proxy-Connection", "Keep-Alive").header("User-Agent", "okhttp/4.11.0").build();
        Response r1 = new Response.Builder().request(r0).protocol(Protocol.HTTP_1_1).code(407).message("Preemptive Authenticate").body(Util.EMPTY_RESPONSE).sentRequestAtMillis(-1).receivedResponseAtMillis(-1).header("Proxy-Authenticate", "OkHttp-Preemptive").build();
        Request r2 = this.route.address().proxyAuthenticator().authenticate(this.route, r1);
        if (r2 != null) goto L6;
        return r0;
    L6:
        return r2;
    }

    private final void establishProtocol(ConnectionSpecSelector r2, int r3, Call r4, EventListener r5) throws IOException {
        if (this.route.address().sslSocketFactory() != null) goto L10;
        List<Protocol> r6 = this.route.address().protocols();
        Protocol r7 = Protocol.H2_PRIOR_KNOWLEDGE;
        if (r6.contains(r7) == false) goto L8;
        this.socket = this.rawSocket;
        this.protocol = r7;
        startHttp2(r3);
        return;
    L8:
        this.socket = this.rawSocket;
        this.protocol = Protocol.HTTP_1_1;
        return;
    L10:
        r5.secureConnectStart(r4);
        connectTls(r2);
        r5.secureConnectEnd(r4, this.handshake);
        if (this.protocol != Protocol.HTTP_2) goto L14;
        startHttp2(r3);
        return;
    }

    private final boolean routeMatchesAny(List<Route> r6) {
        if ((r6 instanceof Collection) == true) goto L5;
    L7:
        Iterator<T> r7 = r6.iterator();
    L9:
        if (r7.hasNext() == false) goto L6;
        Route r0 = (Route) r7.next();
        if (r0.proxy().type() == Proxy.Type.DIRECT) goto L13;
    L17:
        boolean r1 = false;
    L18:
        if (r1 == false) goto L9;
        return true;
    L13:
        if (this.route.proxy().type() != Proxy.Type.DIRECT) goto L17;
        if (Intrinsics.c(this.route.socketAddress(), r0.socketAddress()) == false) goto L17;
        r1 = true;
    L6:
        return false;
    L5:
        if (r6.isEmpty() == false) goto L7;
        goto L6
    }

    private final void startHttp2(int r8) throws IOException {
        Socket r0 = this.socket;
        Intrinsics.e(r0);
        BufferedSource r1 = this.source;
        Intrinsics.e(r1);
        BufferedSink r2 = this.sink;
        Intrinsics.e(r2);
        r0.setSoTimeout(0);
        Http2Connection r9 = new Http2Connection.Builder(true, TaskRunner.INSTANCE).socket(r0, this.route.address().url().host(), r1, r2).listener(this).pingIntervalMillis(r8).build();
        this.http2Connection = r9;
        this.allocationLimit = Http2Connection.Companion.getDEFAULT_SETTINGS().getMaxConcurrentStreams();
        Http2Connection.start$default(r9, false, null, 3, null);
    }

    private final boolean supportsUrl(HttpUrl r5) {
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        HttpUrl r0 = this.route.address().url();
        if (r5.port() == r0.port()) goto L13;
        return false;
    L13:
        if (Intrinsics.c(r5.host(), r0.host()) == false) goto L16;
        return true;
    L16:
        if (this.noCoalescedConnections == true) goto L23;
        Handshake r1 = this.handshake;
        if (r1 == null) goto L24;
        Intrinsics.e(r1);
        if (certificateSupportHost(r5, r1) == false) goto L25;
        return true;
    L25:
        return false;
    L24:
        return false;
    L23:
        return false;
    L5:
        if (Thread.holdsLock(this) == true) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    public final void cancel() {
        Socket r0 = this.rawSocket;
        if (r0 == null) goto L7;
        Util.closeQuietly(r0);
        return;
    }

    public final void connect(int r17, int r18, int r19, int r20, boolean r21, @NotNull Call r22, @NotNull EventListener r23) {
        Intrinsics.checkNotNullParameter(r22, "call");
        Intrinsics.checkNotNullParameter(r23, "eventListener");
        if (this.protocol != null) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L67;
        List<ConnectionSpec> r1 = this.route.address().connectionSpecs();
        ConnectionSpecSelector r11 = new ConnectionSpecSelector(r1);
        if (this.route.address().sslSocketFactory() != null) goto L19;
        if (r1.contains(ConnectionSpec.CLEARTEXT) == false) goto L17;
        String r2 = this.route.address().url().host();
        if (Platform.Companion.get().isCleartextTrafficPermitted(r2) == false) goto L15;
    L20:
        RouteException r13 = null;
    L70:
    L44:
        e = e;
    L47:
        Socket r3 = this.socket;
        if (r3 == null) goto L51;
        Util.closeQuietly(r3);
    L51:
        Socket r4 = this.rawSocket;
        if (r4 == null) goto L55;
        Util.closeQuietly(r4);
    L55:
        this.socket = null;
        this.rawSocket = null;
        this.source = null;
        this.sink = null;
        this.handshake = null;
        this.protocol = null;
        this.http2Connection = null;
        this.allocationLimit = 1;
        r23.connectFailed(r22, this.route.socketAddress(), this.route.proxy(), null, e);
        if (r13 != null) goto L58;
        r13 = new RouteException(e);
    L59:
        if (r21 == false) goto L63;
        if (r11.connectionFailed(e) == true) goto L70;
        throw r13;
    L63:
        throw r13;
    L58:
        r13.addConnectException(e);
        goto L59
    L22:
        if (this.route.requiresTunnel() == false) goto L72;
        connectTunnel(r17, r18, r19, r22, r23);     // Catch: IOException -> L44
        if (this.rawSocket == null) goto L32;
    L68:
        establishProtocol(r11, r20, r22, r23);     // Catch: IOException -> L40
        r23.connectEnd(r22, this.route.socketAddress(), this.route.proxy(), this.protocol);     // Catch: IOException -> L40
    L40:
        e = e;
    L32:
        if (this.route.requiresTunnel() == true) goto L34;
    L38:
        this.idleAtNs = System.nanoTime();
        return;
    L34:
        if (this.rawSocket != null) goto L38;
        throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
    L72:
        connectSocket(r17, r18, r22, r23);     // Catch: IOException -> L42
    L42:
        e = e;
        goto L47
    L15:
        throw new RouteException(new UnknownServiceException("CLEARTEXT communication to " + r2 + " not permitted by network security policy"));
    L17:
        throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
    L19:
        if (this.route.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE) == false) goto L20;
        throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
    L67:
        throw new IllegalStateException("already connected".toString());
    L5:
        r0 = false;
        goto L6
    }

    public final void connectFailed$okhttp(@NotNull OkHttpClient r4, @NotNull Route r5, @NotNull IOException r6) {
        Intrinsics.checkNotNullParameter(r4, "client");
        Intrinsics.checkNotNullParameter(r5, "failedRoute");
        Intrinsics.checkNotNullParameter(r6, "failure");
        if (r5.proxy().type() == Proxy.Type.DIRECT) goto L5;
        Address r0 = r5.address();
        r0.proxySelector().connectFailed(r0.url().uri(), r5.proxy().address(), r6);
    L5:
        r4.getRouteDatabase().failed(r5);
    }

    @NotNull
    public final List<Reference<RealCall>> getCalls() {
        return this.calls;
    }

    @NotNull
    public final RealConnectionPool getConnectionPool() {
        return this.connectionPool;
    }

    public final long getIdleAtNs$okhttp() {
        return this.idleAtNs;
    }

    public final boolean getNoNewExchanges() {
        return this.noNewExchanges;
    }

    public final int getRouteFailureCount$okhttp() {
        return this.routeFailureCount;
    }

    @Override // okhttp3.Connection
    @Nullable
    public Handshake handshake() {
        return this.handshake;
    }

    public final synchronized void incrementSuccessCount$okhttp() {
        monitor-enter(this);
        this.successCount++;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final boolean isEligible$okhttp(@NotNull Address r4, @Nullable List<Route> r5) {
        Intrinsics.checkNotNullParameter(r4, "address");
        if (Util.assertionsEnabled == false) goto L10;
        if (Thread.holdsLock(this) == true) goto L10;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    L10:
        if (this.calls.size() < this.allocationLimit) goto L12;
    L35:
        return false;
    L12:
        if (this.noNewExchanges == true) goto L35;
        if (this.route.address().equalsNonHost$okhttp(r4) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(r4.url().host(), route().address().url().host()) == false) goto L21;
        return true;
    L21:
        if (this.http2Connection != null) goto L23;
        return false;
    L23:
        if (r5 == null) goto L35;
        if (routeMatchesAny(r5) == false) goto L35;
        if (r4.hostnameVerifier() == OkHostnameVerifier.INSTANCE) goto L31;
        return false;
    L31:
        if (supportsUrl(r4.url()) == true) goto L37;
        return false;
    L37:
        CertificatePinner r6 = r4.certificatePinner();     // Catch: SSLPeerUnverifiedException -> L36
        Intrinsics.e(r6);     // Catch: SSLPeerUnverifiedException -> L36
        String r7 = r4.url().host();     // Catch: SSLPeerUnverifiedException -> L36
        Handshake r0 = handshake();     // Catch: SSLPeerUnverifiedException -> L36
        Intrinsics.e(r0);     // Catch: SSLPeerUnverifiedException -> L36
        r6.check(r7, r0.peerCertificates());     // Catch: SSLPeerUnverifiedException -> L36
        return true;
    }

    public final boolean isHealthy(boolean r8) {
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        long r0 = System.nanoTime();
        Socket r2 = this.rawSocket;
        Intrinsics.e(r2);
        Socket r3 = this.socket;
        Intrinsics.e(r3);
        BufferedSource r4 = this.source;
        Intrinsics.e(r4);
        if (r2.isClosed() == false) goto L12;
        return false;
    L12:
        if (r3.isClosed() == false) goto L14;
        return false;
    L14:
        if (r3.isInputShutdown() == false) goto L16;
        return false;
    L16:
        if (r3.isOutputShutdown() == true) goto L43;
        Http2Connection r5 = this.http2Connection;
        if (r5 != null) goto L21;
        monitor-enter(this);
        long r1 = r0 - getIdleAtNs$okhttp();
        monitor-exit(this);
        if (r1 < 10000000000L) goto L31;
        if (r8 == true) goto L30;
        return true;
    L30:
        return Util.isHealthy(r3, r4);
    L31:
        return true;
    L33:
        th = move-exception;
        throw th;
    L21:
        return r5.isHealthy(r0);
    L43:
        return false;
    L5:
        if (Thread.holdsLock(this) == false) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final boolean isMultiplexed$okhttp() {
        if (this.http2Connection == null) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public final ExchangeCodec newCodec$okhttp(@NotNull OkHttpClient r7, @NotNull RealInterceptorChain r8) throws SocketException {
        Intrinsics.checkNotNullParameter(r7, "client");
        Intrinsics.checkNotNullParameter(r8, "chain");
        Socket r0 = this.socket;
        Intrinsics.e(r0);
        BufferedSource r1 = this.source;
        Intrinsics.e(r1);
        BufferedSink r2 = this.sink;
        Intrinsics.e(r2);
        Http2Connection r3 = this.http2Connection;
        if (r3 != null) goto L7;
        r0.setSoTimeout(r8.readTimeoutMillis());
        Timeout r4 = r1.timeout();
        long r5 = r8.getReadTimeoutMillis$okhttp();
        TimeUnit r6 = TimeUnit.MILLISECONDS;
        r4.timeout(r5, r6);
        r2.timeout().timeout(r8.getWriteTimeoutMillis$okhttp(), r6);
        return new Http1ExchangeCodec(r7, this, r1, r2);
    L7:
        return new Http2ExchangeCodec(r7, this, r8, r3);
    }

    @NotNull
    public final RealWebSocket.Streams newWebSocketStreams$okhttp(@NotNull final Exchange r5) throws SocketException {
        Intrinsics.checkNotNullParameter(r5, "exchange");
        Socket r0 = this.socket;
        Intrinsics.e(r0);
        final BufferedSource r1 = this.source;
        Intrinsics.e(r1);
        final BufferedSink r2 = this.sink;
        Intrinsics.e(r2);
        r0.setSoTimeout(0);
        noNewExchanges$okhttp();
        return new RealConnection$newWebSocketStreams$1(r1, r2, r5);
    }

    public final synchronized void noCoalescedConnections$okhttp() {
        monitor-enter(this);
        this.noCoalescedConnections = true;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void noNewExchanges$okhttp() {
        monitor-enter(this);
        this.noNewExchanges = true;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public synchronized void onSettings(@NotNull Http2Connection r2, @NotNull Settings r3) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "connection");     // Catch: Throwable -> L6
        Intrinsics.checkNotNullParameter(r3, "settings");     // Catch: Throwable -> L6
        this.allocationLimit = r3.getMaxConcurrentStreams();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public void onStream(@NotNull Http2Stream r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "stream");
        r3.close(ErrorCode.REFUSED_STREAM, null);
    }

    @Override // okhttp3.Connection
    @NotNull
    public Protocol protocol() {
        Protocol r0 = this.protocol;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // okhttp3.Connection
    @NotNull
    public Route route() {
        return this.route;
    }

    public final void setIdleAtNs$okhttp(long r1) {
        this.idleAtNs = r1;
    }

    public final void setNoNewExchanges(boolean r1) {
        this.noNewExchanges = r1;
    }

    public final void setRouteFailureCount$okhttp(int r1) {
        this.routeFailureCount = r1;
    }

    @Override // okhttp3.Connection
    @NotNull
    public Socket socket() {
        Socket r0 = this.socket;
        Intrinsics.e(r0);
        return r0;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("Connection{");
        r0.append(this.route.address().url().host());
        r0.append(':');
        r0.append(this.route.address().url().port());
        r0.append(", proxy=");
        r0.append(this.route.proxy());
        r0.append(" hostAddress=");
        r0.append(this.route.socketAddress());
        r0.append(" cipherSuite=");
        Handshake r1 = this.handshake;
        Object r2 = "none";
        if (r1 == null) goto L9;
        CipherSuite r3 = r1.cipherSuite();
        if (r3 == null) goto L9;
        r2 = r3;
    L9:
        r0.append(r2);
        r0.append(" protocol=");
        r0.append(this.protocol);
        r0.append('}');
        return r0.toString();
    }

    public final synchronized void trackFailure$okhttp(@NotNull RealCall r4, @Nullable IOException r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "call");     // Catch: Throwable -> L29
        if ((r5 instanceof StreamResetException) == false) goto L18;
        if (((StreamResetException) r5).errorCode != ErrorCode.REFUSED_STREAM) goto L12;
        int r6 = this.refusedStreamCount + 1;     // Catch: Throwable -> L29
        this.refusedStreamCount = r6;     // Catch: Throwable -> L29
        if (r6 <= 1) goto L27;
        this.noNewExchanges = true;     // Catch: Throwable -> L29
        int r7 = this.routeFailureCount;     // Catch: Throwable -> L29
    L10:
        this.routeFailureCount = r7 + 1;     // Catch: Throwable -> L29
    L27:
        monitor-exit(this);
        return;
    L12:
        if (((StreamResetException) r5).errorCode == ErrorCode.CANCEL) goto L14;
    L16:
        this.noNewExchanges = true;     // Catch: Throwable -> L29
        r7 = this.routeFailureCount;     // Catch: Throwable -> L29
        goto L10
    L14:
        if (r4.isCanceled() == false) goto L16;
    L18:
        if (isMultiplexed$okhttp() == true) goto L20;
    L21:
        this.noNewExchanges = true;     // Catch: Throwable -> L29
        if (this.successCount != 0) goto L27;
        if (r5 == null) goto L25;
        connectFailed$okhttp(r4.getClient(), this.route, r5);     // Catch: Throwable -> L29
    L25:
        r7 = this.routeFailureCount;     // Catch: Throwable -> L29
        goto L10
    L20:
        if ((r5 instanceof ConnectionShutdownException) == false) goto L27;
    L29:
        th = move-exception;
        throw th;
    }
}
