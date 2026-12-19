package okhttp3.internal.http;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class RetryAndFollowUpInterceptor implements Interceptor {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final OkHttpClient client;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public RetryAndFollowUpInterceptor(@NotNull OkHttpClient r2) {
        Intrinsics.checkNotNullParameter(r2, "client");
        this.client = r2;
    }

    private final Request buildRedirectRequest(Response r9, String r10) {
        RequestBody r1 = null;
        if (this.client.followRedirects() == true) goto L5;
        return null;
    L5:
        String r0 = Response.header$default(r9, "Location", null, 2, null);
        if (r0 != null) goto L8;
        return null;
    L8:
        HttpUrl r2 = r9.request().url().resolve(r0);
        if (r2 != null) goto L12;
        return null;
    L12:
        if (Intrinsics.c(r2.scheme(), r9.request().url().scheme()) == false) goto L14;
    L16:
        Request.Builder r3 = r9.request().newBuilder();
        if (HttpMethod.permitsRequestBody(r10) == false) goto L36;
        int r4 = r9.code();
        HttpMethod r5 = HttpMethod.INSTANCE;
        if (r5.redirectsWithBody(r10) == true) goto L24;
        if (r4 == 308) goto L24;
        if (r4 == 307) goto L24;
        boolean r6 = false;
    L26:
        if (r5.redirectsToGet(r10) == false) goto L30;
        if (r4 == 308) goto L30;
        if (r4 == 307) goto L30;
        r10 = "GET";
    L32:
        r3.method(r10, r1);
        if (r6 == true) goto L36;
        r3.removeHeader("Transfer-Encoding");
        r3.removeHeader("Content-Length");
        r3.removeHeader("Content-Type");
    L30:
        if (r6 == false) goto L32;
        r1 = r9.request().body();
    L24:
        r6 = true;
    L36:
        if (Util.canReuseConnectionFor(r9.request().url(), r2) == true) goto L39;
        r3.removeHeader("Authorization");
    L39:
        return r3.url(r2).build();
    L14:
        if (this.client.followSslRedirects() == true) goto L16;
        return null;
    }

    private final Request followUpRequest(Response r6, Exchange r7) throws IOException {
        if (r7 != null) goto L5;
    L4:
        Route r1 = null;
    L9:
        int r2 = r6.code();
        String r3 = r6.request().method();
        if (r2 == 307) goto L74;
        if (r2 == 308) goto L74;
        if (r2 == 401) goto L72;
        if (r2 != 421) goto L18;
        RequestBody r4 = r6.request().body();
        if (r4 != null) goto L62;
    L64:
        if (r7 != null) goto L66;
    L70:
        return null;
    L66:
        if (r7.isCoalescedConnection$okhttp() == false) goto L70;
        r7.getConnection$okhttp().noCoalescedConnections$okhttp();
        return r6.request();
    L62:
        if (r4.isOneShot() == false) goto L64;
        return null;
    L18:
        if (r2 != 503) goto L20;
        Response r5 = r6.priorResponse();
        if (r5 == null) goto L55;
        if (r5.code() != 503) goto L55;
        return null;
    L55:
        if (retryAfter(r6, Integer.MAX_VALUE) == 0) goto L57;
        return null;
    L57:
        return r6.request();
    L20:
        if (r2 != 407) goto L22;
        Intrinsics.e(r1);
        if (r1.proxy().type() != Proxy.Type.HTTP) goto L48;
        return this.client.proxyAuthenticator().authenticate(r1, r6);
    L48:
        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
    L22:
        if (r2 == 408) goto L26;
        switch(r2) {
            case 300: goto L74;
            case 301: goto L74;
            case 302: goto L74;
            case 303: goto L74;
            default: goto L24;
        };
    L24:
        return null;
    L26:
        if (this.client.retryOnConnectionFailure() == true) goto L28;
        return null;
    L28:
        RequestBody r8 = r6.request().body();
        if (r8 != null) goto L31;
    L33:
        Response r9 = r6.priorResponse();
        if (r9 == null) goto L39;
        if (r9.code() != 408) goto L39;
        return null;
    L39:
        if (retryAfter(r6, 0) <= 0) goto L42;
        return null;
    L42:
        return r6.request();
    L31:
        if (r8.isOneShot() == false) goto L33;
        return null;
    L72:
        return this.client.authenticator().authenticate(r1, r6);
    L74:
        return buildRedirectRequest(r6, r3);
    L5:
        RealConnection r10 = r7.getConnection$okhttp();
        if (r10 == null) goto L4;
        r1 = r10.route();
        goto L9
    }

    private final boolean isRecoverable(IOException r4, boolean r5) {
        if ((r4 instanceof ProtocolException) == false) goto L6;
        return false;
    L6:
        if ((r4 instanceof InterruptedIOException) == false) goto L13;
        if ((r4 instanceof SocketTimeoutException) == false) goto L21;
        if (r5 == true) goto L22;
        return true;
    L22:
        return false;
    L21:
        return false;
    L13:
        if ((r4 instanceof SSLHandshakeException) == false) goto L18;
        if ((r4.getCause() instanceof CertificateException) == false) goto L18;
        return false;
    L18:
        if ((r4 instanceof SSLPeerUnverifiedException) == false) goto L20;
        return false;
    L20:
        return true;
    }

    private final boolean recover(IOException r3, RealCall r4, Request r5, boolean r6) {
        if (this.client.retryOnConnectionFailure() == true) goto L5;
        return false;
    L5:
        if (r6 == false) goto L10;
        if (requestIsOneShot(r3, r5) == false) goto L10;
        return false;
    L10:
        if (isRecoverable(r3, r6) == true) goto L13;
        return false;
    L13:
        if (r4.retryAfterFailure() == true) goto L15;
        return false;
    L15:
        return true;
    }

    private final boolean requestIsOneShot(IOException r1, Request r2) {
        RequestBody r3 = r2.body();
        if (r3 == null) goto L7;
        if (r3.isOneShot() == false) goto L7;
    L8:
        return true;
    L7:
        if ((r1 instanceof FileNotFoundException) == true) goto L8;
        return false;
    }

    private final int retryAfter(Response r4, int r5) {
        String r6 = Response.header$default(r4, "Retry-After", null, 2, null);
        if (r6 != null) goto L6;
        return r5;
    L6:
        if (new Regex("\\d+").matches(r6) == false) goto L9;
        Integer r7 = Integer.valueOf(r6);
        Intrinsics.checkNotNullExpressionValue(r7, "valueOf(header)");
        return r7.intValue();
    L9:
        return Integer.MAX_VALUE;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain r11) throws IOException {
        Intrinsics.checkNotNullParameter(r11, "chain");
        RealInterceptorChain r12 = (RealInterceptorChain) r11;
        Request r0 = r12.getRequest$okhttp();
        RealCall r1 = r12.getCall$okhttp();
        List r2 = r.m();
        Response r7 = null;
        boolean r6 = true;
        int r8 = 0;
    L3:
        r1.enterNetworkInterceptorExchange(r0, r6);
    L52:
        th = move-exception;
        r1.exitNetworkInterceptorExchange$okhttp(true);
        throw th;
    L5:
        if (r1.isCanceled() == true) goto L51;
        Response r3 = r12.proceed(r0);     // Catch: IOException -> L32 RouteException -> L42 Throwable -> L52
    L7:
        if (r7 == null) goto L9;
        r3 = r3.newBuilder().priorResponse(r7.newBuilder().body(null).build()).build();     // Catch: Throwable -> L52
    L9:
        r7 = r3;
        Exchange r4 = r1.getInterceptorScopedExchange$okhttp();     // Catch: Throwable -> L52
        Request r9 = followUpRequest(r7, r4);     // Catch: Throwable -> L52
        if (r9 == null) goto L11;
        RequestBody r5 = r9.body();     // Catch: Throwable -> L52
        if (r5 != null) goto L20;
    L23:
        ResponseBody r10 = r7.body();     // Catch: Throwable -> L52
        if (r10 == null) goto L27;
        Util.closeQuietly(r10);     // Catch: Throwable -> L52
    L27:
        r8 = r8 + 1;
        if (r8 > 20) goto L31;
        r1.exitNetworkInterceptorExchange$okhttp(true);
        r0 = r9;
        r6 = true;
        goto L3
    L31:
        throw new ProtocolException(Intrinsics.o("Too many follow-up requests: ", Integer.valueOf(r8)));     // Catch: Throwable -> L52
    L20:
        if (r5.isOneShot() == false) goto L23;
        r1.exitNetworkInterceptorExchange$okhttp(false);
        return r7;
    L11:
        if (r4 != null) goto L13;
    L15:
        r1.exitNetworkInterceptorExchange$okhttp(false);
        return r7;
    L13:
        if (r4.isDuplex$okhttp() == false) goto L15;
        r1.timeoutEarlyExit();     // Catch: Throwable -> L52
    L32:
        IOException e = e;
        if ((e instanceof ConnectionShutdownException) == true) goto L36;
        boolean r13 = true;
    L38:
        if (recover(e, r1, r0, r13) == false) goto L41;
    L46:
        r2 = r.B0(r2, e);     // Catch: Throwable -> L52
        r1.exitNetworkInterceptorExchange$okhttp(true);
        r6 = false;
        goto L3
    L41:
        throw Util.withSuppressed(e, r2);     // Catch: Throwable -> L52
    L36:
        r13 = false;
    L42:
        e = move-exception;
        if (recover(e.getLastConnectException(), r1, r0, false) == false) goto L49;
        e = e.getFirstConnectException();     // Catch: Throwable -> L52
        goto L46
    L49:
        throw Util.withSuppressed(e.getFirstConnectException(), r2);     // Catch: Throwable -> L52
    L51:
        throw new IOException("Canceled");     // Catch: Throwable -> L52
    }
}
