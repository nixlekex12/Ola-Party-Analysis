package okhttp3.internal.http;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okio.GzipSource;
import okio.Okio;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class BridgeInterceptor implements Interceptor {

    @NotNull
    private final CookieJar cookieJar;

    public BridgeInterceptor(@NotNull CookieJar r2) {
        Intrinsics.checkNotNullParameter(r2, "cookieJar");
        this.cookieJar = r2;
    }

    private final String cookieHeader(List<Cookie> r5) {
        StringBuilder r0 = new StringBuilder();
        Iterator<T> r6 = r5.iterator();
        int r1 = 0;
    L4:
        if (r6.hasNext() == false) goto L12;
        Object r2 = r6.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        r.v();
    L8:
        Cookie r4 = (Cookie) r2;
        if (r1 <= 0) goto L11;
        r0.append("; ");
    L11:
        r0.append(r4.name());
        r0.append('=');
        r0.append(r4.value());
        r1 = r3;
        goto L4
    L12:
        String r7 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "StringBuilder().apply(builderAction).toString()");
        return r7;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain r13) throws IOException {
        Intrinsics.checkNotNullParameter(r13, "chain");
        Request r0 = r13.request();
        Request.Builder r1 = r0.newBuilder();
        RequestBody r2 = r0.body();
        if (r2 == null) goto L11;
        MediaType r7 = r2.contentType();
        if (r7 == null) goto L7;
        r1.header("Content-Type", r7.toString());
    L7:
        long r8 = r2.contentLength();
        if (r8 == (-1)) goto L10;
        r1.header("Content-Length", String.valueOf(r8));
        r1.removeHeader("Transfer-Encoding");
        goto L11
    L10:
        r1.header("Transfer-Encoding", "chunked");
        r1.removeHeader("Content-Length");
    L11:
        boolean r9 = false;
        if (r0.header("Host") != null) goto L15;
        r1.header("Host", Util.toHostHeader$default(r0.url(), false, 1, null));
    L15:
        if (r0.header("Connection") != null) goto L18;
        r1.header("Connection", "Keep-Alive");
    L18:
        if (r0.header("Accept-Encoding") == null) goto L20;
    L22:
        List<Cookie> r3 = this.cookieJar.loadForRequest(r0.url());
        if ((!r3.isEmpty()) == false) goto L26;
        r1.header("Cookie", cookieHeader(r3));
    L26:
        if (r0.header("User-Agent") != null) goto L28;
        r1.header("User-Agent", "okhttp/4.11.0");
    L28:
        Response r14 = r13.proceed(r1.build());
        HttpHeaders.receiveHeaders(this.cookieJar, r0.url(), r14.headers());
        Response.Builder r4 = r14.newBuilder().request(r0);
        if (r9 == false) goto L38;
        if (h.z("gzip", Response.header$default(r14, "Content-Encoding", null, 2, null), true) == false) goto L38;
        if (HttpHeaders.promisesBody(r14) == false) goto L38;
        ResponseBody r10 = r14.body();
        if (r10 == null) goto L38;
        GzipSource r11 = new GzipSource(r10.source());
        r4.headers(r14.headers().newBuilder().removeAll("Content-Encoding").removeAll("Content-Length").build());
        r4.body(new RealResponseBody(Response.header$default(r14, "Content-Type", null, 2, null), -1, Okio.buffer(r11)));
    L38:
        return r4.build();
    L20:
        if (r0.header("Range") != null) goto L22;
        r1.header("Accept-Encoding", "gzip");
        r9 = true;
        goto L22
    }
}
