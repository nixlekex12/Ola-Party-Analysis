package okhttp3.internal.http1;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ForwardingTimeout;
import okio.Sink;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Http1ExchangeCodec implements ExchangeCodec {

    @NotNull
    public static final Companion Companion = null;

    @Nullable
    private final OkHttpClient client;

    @NotNull
    private final RealConnection connection;

    @NotNull
    private final HeadersReader headersReader;

    @NotNull
    private final BufferedSink sink;

    @NotNull
    private final BufferedSource source;
    private int state;

    @Nullable
    private Headers trailers;

    @Metadata
    private abstract class AbstractSource implements Source {
        private boolean closed;
        final /* synthetic */ Http1ExchangeCodec this$0;

        @NotNull
        private final ForwardingTimeout timeout;

        public AbstractSource(Http1ExchangeCodec r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.this$0 = r2;
            this.timeout = new ForwardingTimeout(Http1ExchangeCodec.access$getSource$p(r2).timeout());
        }

        protected final boolean getClosed() {
            return this.closed;
        }

        @NotNull
        protected final ForwardingTimeout getTimeout() {
            return this.timeout;
        }

        @Override // okio.Source
        public long read(@NotNull Buffer r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "sink");
            return Http1ExchangeCodec.access$getSource$p(this.this$0).read(r2, r3);
        L5:
            e = move-exception;
            this.this$0.getConnection().noNewExchanges$okhttp();
            responseBodyComplete();
            throw e;
        }

        public final void responseBodyComplete() {
            if (Http1ExchangeCodec.access$getState$p(this.this$0) != 6) goto L6;
            return;
        L6:
            if (Http1ExchangeCodec.access$getState$p(this.this$0) != 5) goto L10;
            Http1ExchangeCodec.access$detachTimeout(this.this$0, this.timeout);
            Http1ExchangeCodec.access$setState$p(this.this$0, 6);
            return;
        L10:
            throw new IllegalStateException(Intrinsics.o("state: ", Integer.valueOf(Http1ExchangeCodec.access$getState$p(this.this$0))));
        }

        protected final void setClosed(boolean r1) {
            this.closed = r1;
        }

        @Override // okio.Source
        @NotNull
        public Timeout timeout() {
            return this.timeout;
        }
    }

    @Metadata
    private final class ChunkedSink implements Sink {
        private boolean closed;
        final /* synthetic */ Http1ExchangeCodec this$0;

        @NotNull
        private final ForwardingTimeout timeout;

        public ChunkedSink(Http1ExchangeCodec r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.this$0 = r2;
            this.timeout = new ForwardingTimeout(Http1ExchangeCodec.access$getSink$p(r2).timeout());
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            monitor-enter(this);
        L11:
            th = move-exception;
            throw th;
        L4:
            if (this.closed == false) goto L8;
            monitor-exit(this);
            return;
        L8:
            this.closed = true;     // Catch: Throwable -> L11
            Http1ExchangeCodec.access$getSink$p(this.this$0).writeUtf8("0\r\n\r\n");     // Catch: Throwable -> L11
            Http1ExchangeCodec.access$detachTimeout(this.this$0, this.timeout);     // Catch: Throwable -> L11
            Http1ExchangeCodec.access$setState$p(this.this$0, 3);     // Catch: Throwable -> L11
            monitor-exit(this);
        }

        @Override // okio.Sink, java.io.Flushable
        public synchronized void flush() {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (this.closed == false) goto L7;
            monitor-exit(this);
            return;
        L7:
            Http1ExchangeCodec.access$getSink$p(this.this$0).flush();     // Catch: Throwable -> L10
            monitor-exit(this);
        }

        @Override // okio.Sink
        @NotNull
        public Timeout timeout() {
            return this.timeout;
        }

        @Override // okio.Sink
        public void write(@NotNull Buffer r4, long r5) {
            Intrinsics.checkNotNullParameter(r4, "source");
            if ((!this.closed) == false) goto L10;
            if (r5 != 0) goto L7;
            return;
        L7:
            Http1ExchangeCodec.access$getSink$p(this.this$0).writeHexadecimalUnsignedLong(r5);
            Http1ExchangeCodec.access$getSink$p(this.this$0).writeUtf8("\r\n");
            Http1ExchangeCodec.access$getSink$p(this.this$0).write(r4, r5);
            Http1ExchangeCodec.access$getSink$p(this.this$0).writeUtf8("\r\n");
            return;
        L10:
            throw new IllegalStateException("closed".toString());
        }
    }

    @Metadata
    private final class ChunkedSource extends AbstractSource {
        private long bytesRemainingInChunk;
        private boolean hasMoreChunks;
        final /* synthetic */ Http1ExchangeCodec this$0;

        @NotNull
        private final HttpUrl url;

        public ChunkedSource(@NotNull Http1ExchangeCodec r2, HttpUrl r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
            this.this$0 = r2;
            super(r2);
            this.url = r3;
            this.bytesRemainingInChunk = -1;
            this.hasMoreChunks = true;
        }

        private final void readChunkSize() {
            if (this.bytesRemainingInChunk == (-1)) goto L23;
            Http1ExchangeCodec.access$getSource$p(this.this$0).readUtf8LineStrict();
        L23:
            this.bytesRemainingInChunk = Http1ExchangeCodec.access$getSource$p(this.this$0).readHexadecimalUnsignedLong();     // Catch: NumberFormatException -> L20
            String r0 = h.f1(Http1ExchangeCodec.access$getSource$p(this.this$0).readUtf8LineStrict()).toString();     // Catch: NumberFormatException -> L20
            if (this.bytesRemainingInChunk < 0) goto L19;
            if (r0.length() <= 0) goto L10;
            boolean r1 = true;
        L11:
            if (r1 == false) goto L15;
            if (h.P(r0, ";", false, 2, null) == false) goto L19;
        L15:
            if (this.bytesRemainingInChunk != 0) goto L25;
            this.hasMoreChunks = false;
            Http1ExchangeCodec r2 = this.this$0;
            Http1ExchangeCodec.access$setTrailers$p(r2, Http1ExchangeCodec.access$getHeadersReader$p(r2).readHeaders());
            OkHttpClient r3 = Http1ExchangeCodec.access$getClient$p(this.this$0);
            Intrinsics.e(r3);
            CookieJar r4 = r3.cookieJar();
            HttpUrl r5 = this.url;
            Headers r6 = Http1ExchangeCodec.access$getTrailers$p(this.this$0);
            Intrinsics.e(r6);
            HttpHeaders.receiveHeaders(r4, r5, r6);
            responseBodyComplete();
            return;
        L25:
            return;
        L10:
            r1 = false;
        L19:
            throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + r0 + '\"');     // Catch: NumberFormatException -> L20
        L20:
            e = move-exception;
            throw new ProtocolException(e.getMessage());
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed() == false) goto L6;
            return;
        L6:
            if (this.hasMoreChunks == true) goto L8;
        L10:
            setClosed(true);
            return;
        L8:
            if (Util.discard(this, 100, TimeUnit.MILLISECONDS) == true) goto L10;
            this.this$0.getConnection().noNewExchanges$okhttp();
            responseBodyComplete();
            goto L10
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        public long read(@NotNull Buffer r8, long r9) {
            Intrinsics.checkNotNullParameter(r8, "sink");
            if (r9 < 0) goto L5;
            boolean r3 = true;
        L6:
            if (r3 == false) goto L28;
            if ((true ^ getClosed()) == false) goto L26;
            if (this.hasMoreChunks == true) goto L12;
            return -1;
        L12:
            long r5 = this.bytesRemainingInChunk;
            if (r5 != 0) goto L15;
        L16:
            readChunkSize();
            if (this.hasMoreChunks == true) goto L19;
            return -1;
        L19:
            long r10 = super.read(r8, Math.min(r9, this.bytesRemainingInChunk));
            if (r10 == (-1)) goto L23;
            this.bytesRemainingInChunk -= r10;
            return r10;
        L23:
            this.this$0.getConnection().noNewExchanges$okhttp();
            ProtocolException r11 = new ProtocolException("unexpected end of stream");
            responseBodyComplete();
            throw r11;
        L15:
            if (r5 != (-1)) goto L19;
        L26:
            throw new IllegalStateException("closed".toString());
        L28:
            throw new IllegalArgumentException(Intrinsics.o("byteCount < 0: ", Long.valueOf(r9)).toString());
        L5:
            r3 = false;
            goto L6
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    private final class FixedLengthSource extends AbstractSource {
        private long bytesRemaining;
        final /* synthetic */ Http1ExchangeCodec this$0;

        public FixedLengthSource(Http1ExchangeCodec r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            this.this$0 = r3;
            super(r3);
            this.bytesRemaining = r4;
            if (r4 != 0) goto L6;
            responseBodyComplete();
            return;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed() == false) goto L6;
            return;
        L6:
            if (this.bytesRemaining != 0) goto L8;
        L10:
            setClosed(true);
            return;
        L8:
            if (Util.discard(this, 100, TimeUnit.MILLISECONDS) == true) goto L10;
            this.this$0.getConnection().noNewExchanges$okhttp();
            responseBodyComplete();
            goto L10
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        public long read(@NotNull Buffer r8, long r9) {
            Intrinsics.checkNotNullParameter(r8, "sink");
            if (r9 < 0) goto L5;
            boolean r3 = true;
        L6:
            if (r3 == false) goto L23;
            if ((true ^ getClosed()) == false) goto L21;
            long r4 = this.bytesRemaining;
            if (r4 != 0) goto L12;
            return -1;
        L12:
            long r10 = super.read(r8, Math.min(r4, r9));
            if (r10 == (-1)) goto L18;
            long r5 = this.bytesRemaining - r10;
            this.bytesRemaining = r5;
            if (r5 != 0) goto L17;
            responseBodyComplete();
        L17:
            return r10;
        L18:
            this.this$0.getConnection().noNewExchanges$okhttp();
            ProtocolException r11 = new ProtocolException("unexpected end of stream");
            responseBodyComplete();
            throw r11;
        L21:
            throw new IllegalStateException("closed".toString());
        L23:
            throw new IllegalArgumentException(Intrinsics.o("byteCount < 0: ", Long.valueOf(r9)).toString());
        L5:
            r3 = false;
            goto L6
        }
    }

    @Metadata
    private final class KnownLengthSink implements Sink {
        private boolean closed;
        final /* synthetic */ Http1ExchangeCodec this$0;

        @NotNull
        private final ForwardingTimeout timeout;

        public KnownLengthSink(Http1ExchangeCodec r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.this$0 = r2;
            this.timeout = new ForwardingTimeout(Http1ExchangeCodec.access$getSink$p(r2).timeout());
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed == false) goto L5;
            return;
        L5:
            this.closed = true;
            Http1ExchangeCodec.access$detachTimeout(this.this$0, this.timeout);
            Http1ExchangeCodec.access$setState$p(this.this$0, 3);
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() {
            if (this.closed == false) goto L5;
            return;
        L5:
            Http1ExchangeCodec.access$getSink$p(this.this$0).flush();
        }

        @Override // okio.Sink
        @NotNull
        public Timeout timeout() {
            return this.timeout;
        }

        @Override // okio.Sink
        public void write(@NotNull Buffer r8, long r9) {
            Intrinsics.checkNotNullParameter(r8, "source");
            if ((!this.closed) == false) goto L7;
            Util.checkOffsetAndCount(r8.size(), 0, r9);
            Http1ExchangeCodec.access$getSink$p(this.this$0).write(r8, r9);
            return;
        L7:
            throw new IllegalStateException("closed".toString());
        }
    }

    @Metadata
    private final class UnknownLengthSource extends AbstractSource {
        private boolean inputExhausted;
        final /* synthetic */ Http1ExchangeCodec this$0;

        public UnknownLengthSource(Http1ExchangeCodec r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.this$0 = r2;
            super(r2);
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed() == false) goto L6;
            return;
        L6:
            if (this.inputExhausted == true) goto L8;
            responseBodyComplete();
        L8:
            setClosed(true);
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        public long read(@NotNull Buffer r5, long r6) {
            Intrinsics.checkNotNullParameter(r5, "sink");
            if (r6 < 0) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == false) goto L20;
            if ((!getClosed()) == false) goto L18;
            if (this.inputExhausted == false) goto L12;
            return -1;
        L12:
            long r7 = super.read(r5, r6);
            if (r7 != (-1)) goto L16;
            this.inputExhausted = true;
            responseBodyComplete();
            return -1;
        L16:
            return r7;
        L18:
            throw new IllegalStateException("closed".toString());
        L20:
            throw new IllegalArgumentException(Intrinsics.o("byteCount < 0: ", Long.valueOf(r6)).toString());
        L5:
            r1 = false;
            goto L6
        }
    }

    static {
        Companion = new Companion(null);
    }

    public Http1ExchangeCodec(@Nullable OkHttpClient r2, @NotNull RealConnection r3, @NotNull BufferedSource r4, @NotNull BufferedSink r5) {
        Intrinsics.checkNotNullParameter(r3, "connection");
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, "sink");
        this.client = r2;
        this.connection = r3;
        this.source = r4;
        this.sink = r5;
        this.headersReader = new HeadersReader(r4);
    }

    public static final /* synthetic */ void access$detachTimeout(Http1ExchangeCodec r0, ForwardingTimeout r1) {
        r0.detachTimeout(r1);
    }

    public static final /* synthetic */ OkHttpClient access$getClient$p(Http1ExchangeCodec r0) {
        return r0.client;
    }

    public static final /* synthetic */ HeadersReader access$getHeadersReader$p(Http1ExchangeCodec r0) {
        return r0.headersReader;
    }

    public static final /* synthetic */ BufferedSink access$getSink$p(Http1ExchangeCodec r0) {
        return r0.sink;
    }

    public static final /* synthetic */ BufferedSource access$getSource$p(Http1ExchangeCodec r0) {
        return r0.source;
    }

    public static final /* synthetic */ int access$getState$p(Http1ExchangeCodec r0) {
        return r0.state;
    }

    public static final /* synthetic */ Headers access$getTrailers$p(Http1ExchangeCodec r0) {
        return r0.trailers;
    }

    public static final /* synthetic */ void access$setState$p(Http1ExchangeCodec r0, int r1) {
        r0.state = r1;
    }

    public static final /* synthetic */ void access$setTrailers$p(Http1ExchangeCodec r0, Headers r1) {
        r0.trailers = r1;
    }

    private final void detachTimeout(ForwardingTimeout r3) {
        Timeout r0 = r3.delegate();
        r3.setDelegate(Timeout.NONE);
        r0.clearDeadline();
        r0.clearTimeout();
    }

    private final boolean isChunked(Request r3) {
        return h.z("chunked", r3.header("Transfer-Encoding"), true);
    }

    private final boolean isChunked(Response r4) {
        return h.z("chunked", Response.header$default(r4, "Transfer-Encoding", null, 2, null), true);
    }

    private final Sink newChunkedSink() {
        int r0 = this.state;
        boolean r1 = true;
        if (r0 == 1) goto L6;
        r1 = false;
    L6:
        if (r1 == false) goto L10;
        this.state = 2;
        return new ChunkedSink(this);
    L10:
        throw new IllegalStateException(Intrinsics.o("state: ", Integer.valueOf(r0)).toString());
    }

    private final Source newChunkedSource(HttpUrl r3) {
        int r0 = this.state;
        if (r0 != 4) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L10;
        this.state = 5;
        return new ChunkedSource(this, r3);
    L10:
        throw new IllegalStateException(Intrinsics.o("state: ", Integer.valueOf(r0)).toString());
    L5:
        r1 = false;
        goto L6
    }

    private final Source newFixedLengthSource(long r3) {
        int r0 = this.state;
        if (r0 != 4) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L10;
        this.state = 5;
        return new FixedLengthSource(this, r3);
    L10:
        throw new IllegalStateException(Intrinsics.o("state: ", Integer.valueOf(r0)).toString());
    L5:
        r1 = false;
        goto L6
    }

    private final Sink newKnownLengthSink() {
        int r0 = this.state;
        boolean r1 = true;
        if (r0 == 1) goto L6;
        r1 = false;
    L6:
        if (r1 == false) goto L10;
        this.state = 2;
        return new KnownLengthSink(this);
    L10:
        throw new IllegalStateException(Intrinsics.o("state: ", Integer.valueOf(r0)).toString());
    }

    private final Source newUnknownLengthSource() {
        int r0 = this.state;
        if (r0 != 4) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L10;
        this.state = 5;
        getConnection().noNewExchanges$okhttp();
        return new UnknownLengthSource(this);
    L10:
        throw new IllegalStateException(Intrinsics.o("state: ", Integer.valueOf(r0)).toString());
    L5:
        r1 = false;
        goto L6
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void cancel() {
        getConnection().cancel();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public Sink createRequestBody(@NotNull Request r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "request");
        if (r3.body() == null) goto L10;
        if (r3.body().isDuplex() == false) goto L10;
        throw new ProtocolException("Duplex connections are not supported for HTTP/1");
    L10:
        if (isChunked(r3) == false) goto L13;
        return newChunkedSink();
    L13:
        if (r4 == (-1)) goto L17;
        return newKnownLengthSink();
    L17:
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void finishRequest() {
        this.sink.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void flushRequest() {
        this.sink.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public RealConnection getConnection() {
        return this.connection;
    }

    public final boolean isClosed() {
        if (this.state != 6) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public Source openResponseBodySource(@NotNull Response r5) {
        Intrinsics.checkNotNullParameter(r5, "response");
        if (HttpHeaders.promisesBody(r5) == true) goto L7;
        long r0 = 0;
    L14:
        return newFixedLengthSource(r0);
    L7:
        if (isChunked(r5) == true) goto L15;
        r0 = Util.headersContentLength(r5);
        if (r0 != (-1)) goto L14;
        return newUnknownLengthSource();
    L15:
        return newChunkedSource(r5.request().url());
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @Nullable
    public Response.Builder readResponseHeaders(boolean r7) {
        int r0 = this.state;
        boolean r1 = false;
        if (r0 != 1) goto L5;
    L9:
        boolean r4 = true;
    L10:
        if (r4 == false) goto L32;
        StatusLine r2 = StatusLine.Companion.parse(this.headersReader.readLine());     // Catch: EOFException -> L28
        Response.Builder r5 = new Response.Builder().protocol(r2.protocol).code(r2.code).message(r2.message).headers(this.headersReader.readHeaders());     // Catch: EOFException -> L28
        if (r7 == true) goto L14;
    L16:
        int r8 = r2.code;     // Catch: EOFException -> L28
        if (r8 != 100) goto L20;
    L18:
        this.state = 3;     // Catch: EOFException -> L28
        return r5;
    L20:
        if (102 <= r8) goto L22;
    L24:
        if (r1 == true) goto L18;
        this.state = 4;     // Catch: EOFException -> L28
        return r5;
    L22:
        if (r8 >= 200) goto L24;
        r1 = true;
        goto L24
    L14:
        if (r2.code != 100) goto L16;
        return null;
    L28:
        e = move-exception;
        throw new IOException(Intrinsics.o("unexpected end of stream on ", getConnection().route().address().url().redact()), e);
    L32:
        throw new IllegalStateException(Intrinsics.o("state: ", Integer.valueOf(r0)).toString());
    L5:
        if (r0 == 2) goto L9;
        if (r0 == 3) goto L9;
        r4 = false;
        goto L10
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public long reportedContentLength(@NotNull Response r3) {
        Intrinsics.checkNotNullParameter(r3, "response");
        if (HttpHeaders.promisesBody(r3) == true) goto L6;
        return 0;
    L6:
        if (isChunked(r3) == false) goto L9;
        return -1;
    L9:
        return Util.headersContentLength(r3);
    }

    public final void skipConnectBody(@NotNull Response r5) {
        Intrinsics.checkNotNullParameter(r5, "response");
        long r0 = Util.headersContentLength(r5);
        if (r0 != (-1)) goto L5;
        return;
    L5:
        Source r6 = newFixedLengthSource(r0);
        Util.skipAll(r6, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        r6.close();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public Headers trailers() {
        if (this.state != 6) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L12;
        Headers r1 = this.trailers;
        if (r1 == null) goto L10;
        return r1;
    L10:
        return Util.EMPTY_HEADERS;
    L12:
        throw new IllegalStateException("too early; can't read the trailers yet".toString());
    L5:
        r0 = false;
        goto L6
    }

    public final void writeRequest(@NotNull Headers r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r7, "headers");
        Intrinsics.checkNotNullParameter(r8, "requestLine");
        int r0 = this.state;
        int r1 = 0;
        if (r0 != 0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L13;
        this.sink.writeUtf8(r8).writeUtf8("\r\n");
        int r9 = r7.size();
    L8:
        if (r1 >= r9) goto L10;
        int r4 = r1 + 1;
        this.sink.writeUtf8(r7.name(r1)).writeUtf8(": ").writeUtf8(r7.value(r1)).writeUtf8("\r\n");
        r1 = r4;
        goto L8
    L10:
        this.sink.writeUtf8("\r\n");
        this.state = 1;
        return;
    L13:
        throw new IllegalStateException(Intrinsics.o("state: ", Integer.valueOf(r0)).toString());
    L5:
        r3 = false;
        goto L6
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void writeRequestHeaders(@NotNull Request r4) {
        Intrinsics.checkNotNullParameter(r4, "request");
        RequestLine r0 = RequestLine.INSTANCE;
        Proxy.Type r1 = getConnection().route().proxy().type();
        Intrinsics.checkNotNullExpressionValue(r1, "connection.route().proxy.type()");
        String r2 = r0.get(r4, r1);
        writeRequest(r4.headers(), r2);
    }
}
