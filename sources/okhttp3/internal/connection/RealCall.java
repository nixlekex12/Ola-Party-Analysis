package okhttp3.internal.connection;

import com.yy.base.taskexecutor.hook.f;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.e;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.CertificatePinner;
import okhttp3.Dispatcher;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheInterceptor;
import okhttp3.internal.http.BridgeInterceptor;
import okhttp3.internal.http.CallServerInterceptor;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RetryAndFollowUpInterceptor;
import okhttp3.internal.platform.Platform;
import okio.AsyncTimeout;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class RealCall implements Call {

    @Nullable
    private Object callStackTrace;
    private volatile boolean canceled;

    @NotNull
    private final OkHttpClient client;

    @Nullable
    private RealConnection connection;

    @NotNull
    private final RealConnectionPool connectionPool;

    @Nullable
    private volatile RealConnection connectionToCancel;

    @NotNull
    private final EventListener eventListener;

    @Nullable
    private volatile Exchange exchange;

    @Nullable
    private ExchangeFinder exchangeFinder;

    @NotNull
    private final AtomicBoolean executed;
    private boolean expectMoreExchanges;
    private final boolean forWebSocket;

    @Nullable
    private Exchange interceptorScopedExchange;

    @NotNull
    private final Request originalRequest;
    private boolean requestBodyOpen;
    private boolean responseBodyOpen;

    @NotNull
    private final AnonymousClass1 timeout;
    private boolean timeoutEarlyExit;

    @Metadata
    public final class AsyncCall implements Runnable {

        @NotNull
        private volatile AtomicInteger callsPerHost;

        @NotNull
        private final Callback responseCallback;
        final /* synthetic */ RealCall this$0;

        public AsyncCall(@NotNull RealCall r2, Callback r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "responseCallback");
            this.this$0 = r2;
            this.responseCallback = r3;
            this.callsPerHost = new AtomicInteger(0);
        }

        public final void executeOn(@NotNull ExecutorService r4) {
            Intrinsics.checkNotNullParameter(r4, "executorService");
            Dispatcher r0 = this.this$0.getClient().dispatcher();
            if (Util.assertionsEnabled == true) goto L5;
        L19:
            r4.execute(this);     // Catch: Throwable -> L11 RejectedExecutionException -> L13
        L22:
            return;
        L11:
            th = move-exception;
            this.this$0.getClient().dispatcher().finished$okhttp(this);
            throw th;
        L13:
            e = move-exception;
            InterruptedIOException r1 = new InterruptedIOException("executor rejected");     // Catch: Throwable -> L11
            r1.initCause(e);     // Catch: Throwable -> L11
            this.this$0.noMoreExchanges$okhttp(r1);     // Catch: Throwable -> L11
            this.responseCallback.onFailure(this.this$0, r1);     // Catch: Throwable -> L11
            this.this$0.getClient().dispatcher().finished$okhttp(this);
            return;
        L5:
            if (Thread.holdsLock(r0) == false) goto L19;
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + r0);
        }

        @NotNull
        public final RealCall getCall() {
            return this.this$0;
        }

        @NotNull
        public final AtomicInteger getCallsPerHost() {
            return this.callsPerHost;
        }

        @NotNull
        public final String getHost() {
            return this.this$0.getOriginalRequest().url().host();
        }

        @NotNull
        public final Request getRequest() {
            return this.this$0.getOriginalRequest();
        }

        public final void reuseCallsPerHostFrom(@NotNull AsyncCall r2) {
            Intrinsics.checkNotNullParameter(r2, "other");
            this.callsPerHost = r2.callsPerHost;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = Intrinsics.o("OkHttp ", this.this$0.redactedUrl$okhttp());
            RealCall r1 = this.this$0;
            Thread r2 = Thread.currentThread();
            String r3 = r2.getName();
            r2.setName(f.f(r0, "\u200bokhttp3.internal.connection.RealCall$AsyncCall"));
            RealCall.access$getTimeout$p(r1).enter();     // Catch: Throwable -> L33
            Response r4 = r1.getResponseWithInterceptorChain$okhttp();     // Catch: Throwable -> L14 IOException -> L22
            boolean r5 = true;
            this.responseCallback.onResponse(r1, r4);     // Catch: Throwable -> L10 IOException -> L12
            Dispatcher r6 = r1.getClient().dispatcher();     // Catch: Throwable -> L33
        L8:
            r6.finished$okhttp(this);     // Catch: Throwable -> L33
            r2.setName(f.f(r3, "\u200bokhttp3.internal.connection.RealCall$AsyncCall"));
            return;
        L12:
            IOException e = e;
        L24:
            if (r5 == false) goto L26;
            Platform.Companion.get().log(Intrinsics.o("Callback failure for ", RealCall.access$toLoggableString(r1)), 4, e);     // Catch: Throwable -> L20
        L27:
            r6 = r1.getClient().dispatcher();     // Catch: Throwable -> L33
            goto L8
        L26:
            this.responseCallback.onFailure(r1, e);     // Catch: Throwable -> L20
        L10:
            Throwable th = th;
        L16:
            r1.cancel();     // Catch: Throwable -> L20
            if (r5 == true) goto L19;
            IOException r7 = new IOException(Intrinsics.o("canceled due to ", th));     // Catch: Throwable -> L20
            e.a(r7, th);     // Catch: Throwable -> L20
            this.responseCallback.onFailure(r1, r7);     // Catch: Throwable -> L20
        L19:
            throw th;     // Catch: Throwable -> L20
        L22:
            e = move-exception;
            e = e;
            r5 = false;
        L14:
            th = move-exception;
            th = th;
            r5 = false;
        L33:
            th = move-exception;
            r2.setName(f.f(r3, "\u200bokhttp3.internal.connection.RealCall$AsyncCall"));
            throw th;
        L20:
            th = move-exception;
            r1.getClient().dispatcher().finished$okhttp(this);     // Catch: Throwable -> L33
            throw th;     // Catch: Throwable -> L33
        }
    }

    @Metadata
    public static final class CallReference extends WeakReference<RealCall> {

        @Nullable
        private final Object callStackTrace;

        public CallReference(@NotNull RealCall r2, @Nullable Object r3) {
            Intrinsics.checkNotNullParameter(r2, "referent");
            super(r2);
            this.callStackTrace = r3;
        }

        @Nullable
        public final Object getCallStackTrace() {
            return this.callStackTrace;
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [okhttp3.internal.connection.RealCall$timeout$1, okio.Timeout] */
    public RealCall(@NotNull OkHttpClient r2, @NotNull Request r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "client");
        Intrinsics.checkNotNullParameter(r3, "originalRequest");
        this.client = r2;
        this.originalRequest = r3;
        this.forWebSocket = r4;
        this.connectionPool = r2.connectionPool().getDelegate$okhttp();
        this.eventListener = r2.eventListenerFactory().create(this);
        ?? r5 = new AnonymousClass1(this);
        r5.timeout(getClient().callTimeoutMillis(), TimeUnit.MILLISECONDS);
        this.timeout = r5;
        this.executed = new AtomicBoolean();
        this.expectMoreExchanges = true;
    }

    public static final /* synthetic */ AnonymousClass1 access$getTimeout$p(RealCall r0) {
        return r0.timeout;
    }

    public static final /* synthetic */ String access$toLoggableString(RealCall r0) {
        return r0.toLoggableString();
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
    private final <E extends IOException> E callDone(E r4) {
        boolean r0 = Util.assertionsEnabled;
        if (r0 == true) goto L5;
    L9:
        RealConnection r1 = this.connection;
        if (r1 == null) goto L36;
        if (r0 == true) goto L13;
    L17:
        monitor-enter(r1);
        Socket r2 = releaseConnectionNoEvents$okhttp();     // Catch: Throwable -> L33
        monitor-exit(r1);
        if (this.connection != null) goto L26;
        if (r2 == null) goto L25;
        Util.closeQuietly(r2);
    L25:
        this.eventListener.connectionReleased(this, r1);
        goto L36
    L26:
        if (r2 != null) goto L28;
        boolean r3 = true;
    L29:
        if (r3 == true) goto L36;
        throw new IllegalStateException("Check failed.".toString());
    L28:
        r3 = false;
    L33:
        th = move-exception;
        throw th;
    L13:
        if (Thread.holdsLock(r1) == false) goto L17;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + r1);
    L36:
        E r5 = (E) timeoutExit(r4);
        if (r4 == null) goto L39;
        EventListener r6 = this.eventListener;
        Intrinsics.e(r5);
        r6.callFailed(this, r5);
    L40:
        return r5;
    L39:
        this.eventListener.callEnd(this);
        goto L40
    L5:
        if (Thread.holdsLock(this) == false) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    private final void callStart() {
        this.callStackTrace = Platform.Companion.get().getStackTraceForCloseable("response.body().close()");
        this.eventListener.callStart(this);
    }

    private final Address createAddress(HttpUrl r18) {
        if (r18.isHttps() == false) goto L5;
        SSLSocketFactory r2 = this.client.sslSocketFactory();
        HostnameVerifier r10 = this.client.hostnameVerifier();
        SSLSocketFactory r9 = r2;
        CertificatePinner r11 = this.client.certificatePinner();
    L7:
        return new Address(r18.host(), r18.port(), this.client.dns(), this.client.socketFactory(), r9, r10, r11, this.client.proxyAuthenticator(), this.client.proxy(), this.client.protocols(), this.client.connectionSpecs(), this.client.proxySelector());
    L5:
        r9 = null;
        r10 = null;
        r11 = null;
        goto L7
    }

    private final <E extends IOException> E timeoutExit(E r3) {
        if (this.timeoutEarlyExit == false) goto L6;
        return r3;
    L6:
        if (exit() == true) goto L8;
        return r3;
    L8:
        InterruptedIOException r0 = new InterruptedIOException("timeout");
        if (r3 == null) goto L11;
        r0.initCause(r3);
    L11:
        return r0;
    }

    private final String toLoggableString() {
        StringBuilder r0 = new StringBuilder();
        if (isCanceled() == false) goto L5;
        String r1 = "canceled ";
    L6:
        r0.append(r1);
        if (this.forWebSocket == false) goto L9;
        String r2 = "web socket";
    L10:
        r0.append(r2);
        r0.append(" to ");
        r0.append(redactedUrl$okhttp());
        return r0.toString();
    L9:
        r2 = "call";
        goto L10
    L5:
        r1 = "";
        goto L6
    }

    public final void acquireConnectionNoEvents(@NotNull RealConnection r4) {
        Intrinsics.checkNotNullParameter(r4, "connection");
        if (Util.assertionsEnabled == false) goto L10;
        if (Thread.holdsLock(r4) == true) goto L10;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + r4);
    L10:
        if (this.connection != null) goto L12;
        boolean r0 = true;
    L13:
        if (r0 == false) goto L17;
        this.connection = r4;
        r4.getCalls().add(new CallReference(this, this.callStackTrace));
        return;
    L17:
        throw new IllegalStateException("Check failed.".toString());
    L12:
        r0 = false;
        goto L13
    }

    @Override // okhttp3.Call
    public void cancel() {
        if (this.canceled == false) goto L5;
        return;
    L5:
        this.canceled = true;
        Exchange r0 = this.exchange;
        if (r0 == null) goto L9;
        r0.cancel();
    L9:
        RealConnection r1 = this.connectionToCancel;
        if (r1 == null) goto L13;
        r1.cancel();
    L13:
        this.eventListener.canceled(this);
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return clone();
    }

    @Override // okhttp3.Call
    public /* bridge */ /* synthetic */ Call clone() {
        return clone();
    }

    @Override // okhttp3.Call
    @NotNull
    public RealCall clone() {
        return new RealCall(this.client, this.originalRequest, this.forWebSocket);
    }

    @Override // okhttp3.Call
    public void enqueue(@NotNull Callback r4) {
        Intrinsics.checkNotNullParameter(r4, "responseCallback");
        if (this.executed.compareAndSet(false, true) == false) goto L7;
        callStart();
        this.client.dispatcher().enqueue$okhttp(new AsyncCall(this, r4));
        return;
    L7:
        throw new IllegalStateException("Already Executed".toString());
    }

    public final void enterNetworkInterceptorExchange(@NotNull Request r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "request");
        if (this.interceptorScopedExchange != null) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L25;
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L9:
        if ((!this.responseBodyOpen) == false) goto L20;
        if ((!this.requestBodyOpen) == false) goto L18;
        Unit r1 = Unit.a;     // Catch: Throwable -> L21
        monitor-exit(this);
        if (r4 == false) goto L27;
        this.exchangeFinder = new ExchangeFinder(this.connectionPool, createAddress(r3.url()), this, this.eventListener);
        return;
    L27:
        return;
    L18:
        throw new IllegalStateException("Check failed.".toString());     // Catch: Throwable -> L21
    L20:
        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());     // Catch: Throwable -> L21
    L25:
        throw new IllegalStateException("Check failed.".toString());
    L5:
        r0 = false;
        goto L6
    }

    @Override // okhttp3.Call
    @NotNull
    public Response execute() {
        if (this.executed.compareAndSet(false, true) == false) goto L12;
        enter();
        callStart();
        this.client.dispatcher().executed$okhttp(this);     // Catch: Throwable -> L8
        Response r0 = getResponseWithInterceptorChain$okhttp();     // Catch: Throwable -> L8
        this.client.dispatcher().finished$okhttp(this);
        return r0;
    L8:
        th = move-exception;
        this.client.dispatcher().finished$okhttp(this);
        throw th;
    L12:
        throw new IllegalStateException("Already Executed".toString());
    }

    public final void exitNetworkInterceptorExchange$okhttp(boolean r2) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.expectMoreExchanges == false) goto L15;
        Unit r0 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(this);
        if (r2 == false) goto L12;
        Exchange r3 = this.exchange;
        if (r3 == null) goto L12;
        r3.detachWithViolence();
    L12:
        this.interceptorScopedExchange = null;
        return;
    L15:
        throw new IllegalStateException("released".toString());     // Catch: Throwable -> L16
    }

    @NotNull
    public final OkHttpClient getClient() {
        return this.client;
    }

    @Nullable
    public final RealConnection getConnection() {
        return this.connection;
    }

    @Nullable
    public final RealConnection getConnectionToCancel() {
        return this.connectionToCancel;
    }

    @NotNull
    public final EventListener getEventListener$okhttp() {
        return this.eventListener;
    }

    public final boolean getForWebSocket() {
        return this.forWebSocket;
    }

    @Nullable
    public final Exchange getInterceptorScopedExchange$okhttp() {
        return this.interceptorScopedExchange;
    }

    @NotNull
    public final Request getOriginalRequest() {
        return this.originalRequest;
    }

    @NotNull
    public final Response getResponseWithInterceptorChain$okhttp() throws IOException {
        ArrayList r2 = new ArrayList();
        r.A(r2, this.client.interceptors());
        r2.add(new RetryAndFollowUpInterceptor(this.client));
        r2.add(new BridgeInterceptor(this.client.cookieJar()));
        r2.add(new CacheInterceptor(this.client.cache()));
        r2.add(ConnectInterceptor.INSTANCE);
        if (this.forWebSocket == true) goto L5;
        r.A(r2, this.client.networkInterceptors());
    L5:
        r2.add(new CallServerInterceptor(this.forWebSocket));
        RealInterceptorChain r9 = new RealInterceptorChain(this, r2, 0, null, this.originalRequest, this.client.connectTimeoutMillis(), this.client.readTimeoutMillis(), this.client.writeTimeoutMillis());
        boolean r0 = false;
        Response r3 = r9.proceed(this.originalRequest);     // Catch: Throwable -> L12 IOException -> L14
        if (isCanceled() == true) goto L10;
        noMoreExchanges$okhttp(null);
        return r3;
    L10:
        Util.closeQuietly(r3);     // Catch: Throwable -> L12 IOException -> L14
        throw new IOException("Canceled");     // Catch: Throwable -> L12 IOException -> L14
    L14:
        e = move-exception;
        IOException r1 = noMoreExchanges$okhttp(e);     // Catch: Throwable -> L21
        if (r1 == null) goto L19;
        throw r1;     // Catch: Throwable -> L21
    L19:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        th = th;
        r0 = true;
    L23:
        if (r0 == true) goto L25;
        noMoreExchanges$okhttp(null);
    L25:
        throw th;
    L12:
        th = th;
        goto L23
    }

    @NotNull
    public final Exchange initExchange$okhttp(@NotNull RealInterceptorChain r5) {
        Intrinsics.checkNotNullParameter(r5, "chain");
        monitor-enter(this);
    L30:
        th = move-exception;
        throw th;
    L5:
        if (this.expectMoreExchanges == false) goto L29;
        if ((!this.responseBodyOpen) == false) goto L27;
        if ((!this.requestBodyOpen) == false) goto L25;
        Unit r0 = Unit.a;     // Catch: Throwable -> L30
        monitor-exit(this);
        ExchangeFinder r1 = this.exchangeFinder;
        Intrinsics.e(r1);
        Exchange r2 = new Exchange(this, this.eventListener, r1, r1.find(this.client, r5));
        this.interceptorScopedExchange = r2;
        this.exchange = r2;
        monitor-enter(this);
        this.requestBodyOpen = true;     // Catch: Throwable -> L21
        this.responseBodyOpen = true;     // Catch: Throwable -> L21
        monitor-exit(this);
        if (this.canceled == true) goto L20;
        return r2;
    L20:
        throw new IOException("Canceled");
    L21:
        th = move-exception;
        throw th;
    L25:
        throw new IllegalStateException("Check failed.".toString());     // Catch: Throwable -> L30
    L27:
        throw new IllegalStateException("Check failed.".toString());     // Catch: Throwable -> L30
    L29:
        throw new IllegalStateException("released".toString());     // Catch: Throwable -> L30
    }

    @Override // okhttp3.Call
    public boolean isCanceled() {
        return this.canceled;
    }

    @Override // okhttp3.Call
    public boolean isExecuted() {
        return this.executed.get();
    }

    public final <E extends IOException> E messageDone$okhttp(@NotNull Exchange r2, boolean r3, boolean r4, E r5) {
        Intrinsics.checkNotNullParameter(r2, "exchange");
        if (Intrinsics.c(r2, this.exchange) == true) goto L5;
        return r5;
    L5:
        monitor-enter(this);
        boolean r6 = false;
        if (r3 == true) goto L47;
    L13:
        if (r4 == true) goto L15;
    L33:
        boolean r7 = false;
    L34:
        Unit r8 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        if (r6 == false) goto L41;
        this.exchange = null;
        RealConnection r9 = this.connection;
        if (r9 == null) goto L41;
        r9.incrementSuccessCount$okhttp();
    L41:
        if (r7 == true) goto L43;
        return r5;
    L43:
        return (E) callDone(r5);
    L11:
        th = move-exception;
        throw th;
    L15:
        if (this.responseBodyOpen == false) goto L33;
    L16:
        if (r3 == false) goto L18;
        this.requestBodyOpen = false;     // Catch: Throwable -> L11
    L18:
        if (r4 == false) goto L20;
        this.responseBodyOpen = false;     // Catch: Throwable -> L11
    L20:
        boolean r10 = this.requestBodyOpen;     // Catch: Throwable -> L11
        if (r10 == false) goto L23;
    L25:
        boolean r0 = false;
    L26:
        if (r10 == false) goto L28;
    L32:
        r7 = r6;
        r6 = r0;
        goto L34
    L28:
        if (this.responseBodyOpen == true) goto L32;
        if (this.expectMoreExchanges == true) goto L32;
        r6 = true;
        goto L32
    L23:
        if (this.responseBodyOpen == true) goto L25;
        r0 = true;
        goto L26
    L47:
        if (this.requestBodyOpen == true) goto L16;
        goto L16
    }

    @Nullable
    public final IOException noMoreExchanges$okhttp(@Nullable IOException r3) {
        monitor-enter(this);
        boolean r1 = false;
        if (this.expectMoreExchanges == false) goto L10;
        this.expectMoreExchanges = false;     // Catch: Throwable -> L15
        if (this.requestBodyOpen == true) goto L10;
        if (this.responseBodyOpen == true) goto L10;
        r1 = true;
    L10:
        Unit r0 = Unit.a;     // Catch: Throwable -> L15
        monitor-exit(this);
        if (r1 == true) goto L14;
        return r3;
    L14:
        return callDone(r3);
    L15:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final String redactedUrl$okhttp() {
        return this.originalRequest.url().redact();
    }

    @Nullable
    public final Socket releaseConnectionNoEvents$okhttp() {
        RealConnection r0 = this.connection;
        Intrinsics.e(r0);
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        List<Reference<RealCall>> r1 = r0.getCalls();
        Iterator<Reference<RealCall>> r2 = r1.iterator();
        boolean r3 = false;
        int r4 = 0;
    L11:
        if (r2.hasNext() == false) goto L16;
        if (Intrinsics.c(r2.next().get(), this) == true) goto L17;
        r4 = r4 + 1;
    L17:
        if (r4 == (-1)) goto L19;
        r3 = true;
    L19:
        if (r3 == false) goto L28;
        r1.remove(r4);
        this.connection = null;
        if (r1.isEmpty() == false) goto L26;
        r0.setIdleAtNs$okhttp(System.nanoTime());
        if (this.connectionPool.connectionBecameIdle(r0) == false) goto L26;
        return r0.socket();
    L26:
        return null;
    L28:
        throw new IllegalStateException("Check failed.".toString());
    L16:
        r4 = -1;
        goto L17
    L5:
        if (Thread.holdsLock(r0) == true) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + r0);
    }

    @Override // okhttp3.Call
    @NotNull
    public Request request() {
        return this.originalRequest;
    }

    public final boolean retryAfterFailure() {
        ExchangeFinder r0 = this.exchangeFinder;
        Intrinsics.e(r0);
        return r0.retryAfterFailure();
    }

    public final void setConnectionToCancel(@Nullable RealConnection r1) {
        this.connectionToCancel = r1;
    }

    @Override // okhttp3.Call
    @NotNull
    public AsyncTimeout timeout() {
        return this.timeout;
    }

    @Override // okhttp3.Call
    public /* bridge */ /* synthetic */ Timeout timeout() {
        return timeout();
    }

    public final void timeoutEarlyExit() {
        if ((!this.timeoutEarlyExit) == false) goto L7;
        this.timeoutEarlyExit = true;
        exit();
        return;
    L7:
        throw new IllegalStateException("Check failed.".toString());
    }
}
