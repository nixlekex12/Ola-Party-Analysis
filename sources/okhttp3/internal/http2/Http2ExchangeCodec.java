package okhttp3.internal.http2;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okio.Sink;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Http2ExchangeCodec implements ExchangeCodec {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final List<String> HTTP_2_SKIPPED_REQUEST_HEADERS = null;

    @NotNull
    private static final List<String> HTTP_2_SKIPPED_RESPONSE_HEADERS = null;
    private volatile boolean canceled;

    @NotNull
    private final RealInterceptorChain chain;

    @NotNull
    private final RealConnection connection;

    @NotNull
    private final Http2Connection http2Connection;

    @NotNull
    private final Protocol protocol;

    @Nullable
    private volatile Http2Stream stream;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final List<Header> http2HeadersList(@NotNull Request r8) {
            Intrinsics.checkNotNullParameter(r8, "request");
            Headers r0 = r8.headers();
            ArrayList r1 = new ArrayList(r0.size() + 4);
            r1.add(new Header(Header.TARGET_METHOD, r8.method()));
            r1.add(new Header(Header.TARGET_PATH, RequestLine.INSTANCE.requestPath(r8.url())));
            String r2 = r8.header("Host");
            if (r2 == null) goto L5;
            r1.add(new Header(Header.TARGET_AUTHORITY, r2));
        L5:
            r1.add(new Header(Header.TARGET_SCHEME, r8.url().scheme()));
            int r9 = 0;
            int r3 = r0.size();
        L6:
            if (r9 >= r3) goto L15;
            int r4 = r9 + 1;
            String r5 = r0.name(r9);
            Locale r6 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(r6, "US");
            String r7 = r5.toLowerCase(r6);
            Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toLowerCase(locale)");
            if (Http2ExchangeCodec.access$getHTTP_2_SKIPPED_REQUEST_HEADERS$cp().contains(r7) == true) goto L10;
        L13:
            r1.add(new Header(r7, r0.value(r9)));
        L14:
            r9 = r4;
            goto L6
        L10:
            if (Intrinsics.c(r7, "te") == false) goto L14;
            if (Intrinsics.c(r0.value(r9), "trailers") == false) goto L14;
        L15:
            return r1;
        }

        @NotNull
        public final Response.Builder readHttp2HeadersList(@NotNull Headers r8, @NotNull Protocol r9) {
            Intrinsics.checkNotNullParameter(r8, "headerBlock");
            Intrinsics.checkNotNullParameter(r9, "protocol");
            Headers.Builder r0 = new Headers.Builder();
            int r1 = r8.size();
            StatusLine r2 = null;
            int r3 = 0;
        L3:
            if (r3 >= r1) goto L11;
            int r4 = r3 + 1;
            String r5 = r8.name(r3);
            String r6 = r8.value(r3);
            if (Intrinsics.c(r5, ":status") == false) goto L8;
            r2 = StatusLine.Companion.parse(Intrinsics.o("HTTP/1.1 ", r6));
        L10:
            r3 = r4;
            goto L3
        L8:
            if (Http2ExchangeCodec.access$getHTTP_2_SKIPPED_RESPONSE_HEADERS$cp().contains(r5) == true) goto L10;
            r0.addLenient$okhttp(r5, r6);
            goto L10
        L11:
            if (r2 == null) goto L15;
            return new Response.Builder().protocol(r9).code(r2.code).message(r2.message).headers(r0.build());
        L15:
            throw new ProtocolException("Expected ':status' header not present");
        }
    }

    static {
        Companion = new Companion(null);
        HTTP_2_SKIPPED_REQUEST_HEADERS = Util.immutableListOf(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"});
        HTTP_2_SKIPPED_RESPONSE_HEADERS = Util.immutableListOf(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});
    }

    public Http2ExchangeCodec(@NotNull OkHttpClient r2, @NotNull RealConnection r3, @NotNull RealInterceptorChain r4, @NotNull Http2Connection r5) {
        Intrinsics.checkNotNullParameter(r2, "client");
        Intrinsics.checkNotNullParameter(r3, "connection");
        Intrinsics.checkNotNullParameter(r4, "chain");
        Intrinsics.checkNotNullParameter(r5, "http2Connection");
        this.connection = r3;
        this.chain = r4;
        this.http2Connection = r5;
        List<Protocol> r6 = r2.protocols();
        Protocol r7 = Protocol.H2_PRIOR_KNOWLEDGE;
        if (r6.contains(r7) == true) goto L6;
        r7 = Protocol.HTTP_2;
    L6:
        this.protocol = r7;
    }

    public static final /* synthetic */ List access$getHTTP_2_SKIPPED_REQUEST_HEADERS$cp() {
        return HTTP_2_SKIPPED_REQUEST_HEADERS;
    }

    public static final /* synthetic */ List access$getHTTP_2_SKIPPED_RESPONSE_HEADERS$cp() {
        return HTTP_2_SKIPPED_RESPONSE_HEADERS;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void cancel() {
        this.canceled = true;
        Http2Stream r0 = this.stream;
        if (r0 == null) goto L7;
        r0.closeLater(ErrorCode.CANCEL);
        return;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public Sink createRequestBody(@NotNull Request r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "request");
        Http2Stream r3 = this.stream;
        Intrinsics.e(r3);
        return r3.getSink();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void finishRequest() {
        Http2Stream r0 = this.stream;
        Intrinsics.e(r0);
        r0.getSink().close();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void flushRequest() {
        this.http2Connection.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public RealConnection getConnection() {
        return this.connection;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public Source openResponseBodySource(@NotNull Response r2) {
        Intrinsics.checkNotNullParameter(r2, "response");
        Http2Stream r3 = this.stream;
        Intrinsics.e(r3);
        return r3.getSource$okhttp();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @Nullable
    public Response.Builder readResponseHeaders(boolean r4) {
        Http2Stream r0 = this.stream;
        if (r0 == null) goto L11;
        Headers r1 = r0.takeHeaders();
        Response.Builder r2 = Companion.readHttp2HeadersList(r1, this.protocol);
        if (r4 == true) goto L7;
        return r2;
    L7:
        if (r2.getCode$okhttp() != 100) goto L13;
        return null;
    L13:
        return r2;
    L11:
        throw new IOException("stream wasn't created");
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public long reportedContentLength(@NotNull Response r3) {
        Intrinsics.checkNotNullParameter(r3, "response");
        if (HttpHeaders.promisesBody(r3) == true) goto L6;
        return 0;
    L6:
        return Util.headersContentLength(r3);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public Headers trailers() {
        Http2Stream r0 = this.stream;
        Intrinsics.e(r0);
        return r0.trailers();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void writeRequestHeaders(@NotNull Request r4) {
        Intrinsics.checkNotNullParameter(r4, "request");
        if (this.stream == null) goto L6;
        return;
    L6:
        if (r4.body() == null) goto L8;
        boolean r0 = true;
    L9:
        this.stream = this.http2Connection.newStream(Companion.http2HeadersList(r4), r0);
        if (this.canceled == true) goto L13;
        Http2Stream r5 = this.stream;
        Intrinsics.e(r5);
        Timeout r6 = r5.readTimeout();
        long r1 = this.chain.getReadTimeoutMillis$okhttp();
        TimeUnit r2 = TimeUnit.MILLISECONDS;
        r6.timeout(r1, r2);
        Http2Stream r7 = this.stream;
        Intrinsics.e(r7);
        r7.writeTimeout().timeout(this.chain.getWriteTimeoutMillis$okhttp(), r2);
        return;
    L13:
        Http2Stream r8 = this.stream;
        Intrinsics.e(r8);
        r8.closeLater(ErrorCode.CANCEL);
        throw new IOException("Canceled");
    L8:
        r0 = false;
        goto L9
    }
}
