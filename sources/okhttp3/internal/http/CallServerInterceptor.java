package okhttp3.internal.http;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http2.ConnectionShutdownException;
import okio.BufferedSink;
import okio.Okio;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class CallServerInterceptor implements Interceptor {
    private final boolean forWebSocket;

    public CallServerInterceptor(boolean r1) {
        this.forWebSocket = r1;
    }

    private final boolean shouldIgnoreAndWaitForRealResponse(int r4) {
        if (r4 != 100) goto L6;
    L4:
        return true;
    L6:
        if (102 <= r4) goto L8;
    L10:
        boolean r5 = false;
    L11:
        if (r5 == true) goto L4;
        return false;
    L8:
        if (r4 >= 200) goto L10;
        r5 = true;
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22, types: [okhttp3.Response$Builder] */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object, okhttp3.Response$Builder] */
    /* JADX WARN: Type inference failed for: r9v5, types: [okhttp3.Response$Builder] */
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain r14) throws IOException {
        Intrinsics.checkNotNullParameter(r14, "chain");
        RealInterceptorChain r15 = (RealInterceptorChain) r14;
        Exchange r2 = r15.getExchange$okhttp();
        Intrinsics.e(r2);
        Request r16 = r15.getRequest$okhttp();
        RequestBody r3 = r16.body();
        long r4 = System.currentTimeMillis();
        Long r7 = null;
        r2.writeRequestHeaders(r16);     // Catch: IOException -> L32
        ?? r9 = HttpMethod.permitsRequestBody(r16.method());     // Catch: IOException -> L32
        if (r9 == 0) goto L23;
        if (r3 == null) goto L23;
        if (h.z("100-continue", r16.header("Expect"), true) == false) goto L13;
        r2.flushRequest();     // Catch: IOException -> L32
        r9 = r2.readResponseHeaders(true);     // Catch: IOException -> L32
        r2.responseHeadersStart();     // Catch: IOException -> L11
        boolean r10 = false;
        ?? r11 = r9;
    L14:
        if (r11 == 0) goto L16;
        r2.noRequestBody();     // Catch: IOException -> L30
        r9 = r11;
        if (r2.getConnection$okhttp().isMultiplexed$okhttp() == true) goto L25;
        r2.noNewExchangesOnConnection();     // Catch: IOException -> L30
        r9 = r11;
    L25:
        if (r3 != null) goto L27;
    L28:
        r2.finishRequest();     // Catch: IOException -> L30
    L29:
        e = null;
        ?? r12 = r9;
    L39:
        if (r12 == 0) goto L90;
    L43:
        Response r13 = r12.request(r16).handshake(r2.getConnection$okhttp().handshake()).sentRequestAtMillis(r4).receivedResponseAtMillis(System.currentTimeMillis()).build();     // Catch: IOException -> L78
        int r17 = r13.code();     // Catch: IOException -> L78
        if (shouldIgnoreAndWaitForRealResponse(r17) == false) goto L49;
        Response.Builder r6 = r2.readResponseHeaders(false);     // Catch: IOException -> L78
        Intrinsics.e(r6);     // Catch: IOException -> L78
        if (r10 == false) goto L48;
        r2.responseHeadersStart();     // Catch: IOException -> L78
    L48:
        r13 = r6.request(r16).handshake(r2.getConnection$okhttp().handshake()).sentRequestAtMillis(r4).receivedResponseAtMillis(System.currentTimeMillis()).build();     // Catch: IOException -> L78
        r17 = r13.code();     // Catch: IOException -> L78
    L49:
        r2.responseHeadersEnd(r13);     // Catch: IOException -> L78
        if (this.forWebSocket == true) goto L52;
    L55:
        Response.Builder r18 = r13.newBuilder().body(r2.openResponseBody(r13));     // Catch: IOException -> L78
    L54:
        Response r19 = r18.build();     // Catch: IOException -> L78
        if (h.z("close", r19.request().header("Connection"), true) == false) goto L59;
    L60:
        r2.noNewExchangesOnConnection();     // Catch: IOException -> L78
    L62:
        if (r17 != 204) goto L64;
    L65:
        ResponseBody r0 = r19.body();     // Catch: IOException -> L78
        if (r0 != null) goto L68;
        long r1 = -1;
    L70:
        if (r1 <= 0) goto L77;
        StringBuilder r5 = new StringBuilder();     // Catch: IOException -> L78
        r5.append("HTTP ");     // Catch: IOException -> L78
        r5.append(r17);     // Catch: IOException -> L78
        r5.append(" had non-zero Content-Length: ");     // Catch: IOException -> L78
        ResponseBody r110 = r19.body();     // Catch: IOException -> L78
        if (r110 == null) goto L75;
        r7 = Long.valueOf(r110.contentLength());     // Catch: IOException -> L78
    L75:
        r5.append(r7);     // Catch: IOException -> L78
        throw new ProtocolException(r5.toString());     // Catch: IOException -> L78
    L78:
        e = move-exception;
        if (e == null) goto L82;
        e.a(e, e);
        throw e;
    L82:
        throw e;
    L77:
        return r19;
    L68:
        r1 = r0.contentLength();     // Catch: IOException -> L78
        goto L70
    L64:
        if (r17 != 205) goto L77;
    L59:
        if (h.z("close", Response.header$default(r19, "Connection", null, 2, null), true) == false) goto L62;
    L52:
        if (r17 != 101) goto L55;
        r18 = r13.newBuilder().body(Util.EMPTY_RESPONSE);     // Catch: IOException -> L78
        goto L54
    L90:
        r12 = r2.readResponseHeaders(false);     // Catch: IOException -> L78
        Intrinsics.e(r12);     // Catch: IOException -> L78
        if (r10 == false) goto L43;
        r2.responseHeadersStart();     // Catch: IOException -> L78
        r10 = false;
        goto L43
    L27:
        if (r3.isDuplex() == true) goto L29;
    L16:
        if (r3.isDuplex() == false) goto L18;
        r2.flushRequest();     // Catch: IOException -> L30
        r3.writeTo(Okio.buffer(r2.createRequestBody(r16, true)));     // Catch: IOException -> L30
        r9 = r11;
        goto L25
    L18:
        BufferedSink r111 = Okio.buffer(r2.createRequestBody(r16, false));     // Catch: IOException -> L30
        r3.writeTo(r111);     // Catch: IOException -> L30
        r111.close();     // Catch: IOException -> L30
        r9 = r11;
    L11:
        e = e;
    L34:
        r10 = true;
    L36:
        if ((e instanceof ConnectionShutdownException) == true) goto L84;
        r12 = r9;
        if (r2.getHasFailure$okhttp() == true) goto L39;
        throw e;
    L84:
        throw e;
    L13:
        r11 = 0;
        r10 = true;
    L23:
        r2.noRequestBody();     // Catch: IOException -> L32
        r9 = 0;
        r10 = true;
    L30:
        e = e;
    L32:
        e = e;
        r9 = 0;
        goto L34
    }
}
