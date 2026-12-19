package okhttp3;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http.HttpHeaders;
import okio.Buffer;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Response implements Closeable {

    @Nullable
    private final ResponseBody body;

    @Nullable
    private final Response cacheResponse;
    private final int code;

    @Nullable
    private final Exchange exchange;

    @Nullable
    private final Handshake handshake;

    @NotNull
    private final Headers headers;

    @Nullable
    private CacheControl lazyCacheControl;

    @NotNull
    private final String message;

    @Nullable
    private final Response networkResponse;

    @Nullable
    private final Response priorResponse;

    @NotNull
    private final Protocol protocol;
    private final long receivedResponseAtMillis;

    @NotNull
    private final Request request;
    private final long sentRequestAtMillis;

    @Metadata
    public static class Builder {

        @Nullable
        private ResponseBody body;

        @Nullable
        private Response cacheResponse;
        private int code;

        @Nullable
        private Exchange exchange;

        @Nullable
        private Handshake handshake;

        @NotNull
        private Headers.Builder headers;

        @Nullable
        private String message;

        @Nullable
        private Response networkResponse;

        @Nullable
        private Response priorResponse;

        @Nullable
        private Protocol protocol;
        private long receivedResponseAtMillis;

        @Nullable
        private Request request;
        private long sentRequestAtMillis;

        public Builder() {
            this.code = -1;
            this.headers = new Headers.Builder();
        }

        public Builder(@NotNull Response r3) {
            Intrinsics.checkNotNullParameter(r3, "response");
            this.code = -1;
            this.request = r3.request();
            this.protocol = r3.protocol();
            this.code = r3.code();
            this.message = r3.message();
            this.handshake = r3.handshake();
            this.headers = r3.headers().newBuilder();
            this.body = r3.body();
            this.networkResponse = r3.networkResponse();
            this.cacheResponse = r3.cacheResponse();
            this.priorResponse = r3.priorResponse();
            this.sentRequestAtMillis = r3.sentRequestAtMillis();
            this.receivedResponseAtMillis = r3.receivedResponseAtMillis();
            this.exchange = r3.exchange();
        }

        private final void checkPriorResponse(Response r2) {
            if (r2 != null) goto L5;
            return;
        L5:
            if (r2.body() != null) goto L7;
            boolean r3 = true;
        L8:
            if (r3 == false) goto L11;
            return;
        L11:
            throw new IllegalArgumentException("priorResponse.body != null".toString());
        L7:
            r3 = false;
            goto L8
        }

        private final void checkSupportResponse(String r4, Response r5) {
            if (r5 == null) goto L33;
            boolean r1 = true;
            if (r5.body() != null) goto L7;
            boolean r0 = true;
        L8:
            if (r0 == false) goto L32;
            if (r5.networkResponse() != null) goto L12;
            boolean r2 = true;
        L13:
            if (r2 == false) goto L30;
            if (r5.cacheResponse() != null) goto L17;
            boolean r3 = true;
        L18:
            if (r3 == false) goto L28;
            if (r5.priorResponse() == null) goto L23;
            r1 = false;
        L23:
            if (r1 == false) goto L26;
            return;
        L26:
            throw new IllegalArgumentException(Intrinsics.o(r4, ".priorResponse != null").toString());
        L28:
            throw new IllegalArgumentException(Intrinsics.o(r4, ".cacheResponse != null").toString());
        L17:
            r3 = false;
            goto L18
        L30:
            throw new IllegalArgumentException(Intrinsics.o(r4, ".networkResponse != null").toString());
        L12:
            r2 = false;
            goto L13
        L32:
            throw new IllegalArgumentException(Intrinsics.o(r4, ".body != null").toString());
        L7:
            r0 = false;
            goto L8
        }

        @NotNull
        public Builder addHeader(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "value");
            getHeaders$okhttp().add(r2, r3);
            return this;
        }

        @NotNull
        public Builder body(@Nullable ResponseBody r1) {
            setBody$okhttp(r1);
            return this;
        }

        @NotNull
        public Response build() {
            int r5 = this.code;
            if (r5 < 0) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == false) goto L22;
            Request r2 = this.request;
            if (r2 == null) goto L20;
            Protocol r3 = this.protocol;
            if (r3 == null) goto L18;
            String r4 = this.message;
            if (r4 == null) goto L16;
            return new Response(r2, r3, r4, r5, this.handshake, this.headers.build(), this.body, this.networkResponse, this.cacheResponse, this.priorResponse, this.sentRequestAtMillis, this.receivedResponseAtMillis, this.exchange);
        L16:
            throw new IllegalStateException("message == null".toString());
        L18:
            throw new IllegalStateException("protocol == null".toString());
        L20:
            throw new IllegalStateException("request == null".toString());
        L22:
            throw new IllegalStateException(Intrinsics.o("code < 0: ", Integer.valueOf(getCode$okhttp())).toString());
        L5:
            r1 = false;
            goto L6
        }

        @NotNull
        public Builder cacheResponse(@Nullable Response r2) {
            checkSupportResponse("cacheResponse", r2);
            setCacheResponse$okhttp(r2);
            return this;
        }

        @NotNull
        public Builder code(int r1) {
            setCode$okhttp(r1);
            return this;
        }

        @Nullable
        public final ResponseBody getBody$okhttp() {
            return this.body;
        }

        @Nullable
        public final Response getCacheResponse$okhttp() {
            return this.cacheResponse;
        }

        public final int getCode$okhttp() {
            return this.code;
        }

        @Nullable
        public final Exchange getExchange$okhttp() {
            return this.exchange;
        }

        @Nullable
        public final Handshake getHandshake$okhttp() {
            return this.handshake;
        }

        @NotNull
        public final Headers.Builder getHeaders$okhttp() {
            return this.headers;
        }

        @Nullable
        public final String getMessage$okhttp() {
            return this.message;
        }

        @Nullable
        public final Response getNetworkResponse$okhttp() {
            return this.networkResponse;
        }

        @Nullable
        public final Response getPriorResponse$okhttp() {
            return this.priorResponse;
        }

        @Nullable
        public final Protocol getProtocol$okhttp() {
            return this.protocol;
        }

        public final long getReceivedResponseAtMillis$okhttp() {
            return this.receivedResponseAtMillis;
        }

        @Nullable
        public final Request getRequest$okhttp() {
            return this.request;
        }

        public final long getSentRequestAtMillis$okhttp() {
            return this.sentRequestAtMillis;
        }

        @NotNull
        public Builder handshake(@Nullable Handshake r1) {
            setHandshake$okhttp(r1);
            return this;
        }

        @NotNull
        public Builder header(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "value");
            getHeaders$okhttp().set(r2, r3);
            return this;
        }

        @NotNull
        public Builder headers(@NotNull Headers r2) {
            Intrinsics.checkNotNullParameter(r2, "headers");
            setHeaders$okhttp(r2.newBuilder());
            return this;
        }

        public final void initExchange$okhttp(@NotNull Exchange r2) {
            Intrinsics.checkNotNullParameter(r2, "deferredTrailers");
            this.exchange = r2;
        }

        @NotNull
        public Builder message(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            setMessage$okhttp(r2);
            return this;
        }

        @NotNull
        public Builder networkResponse(@Nullable Response r2) {
            checkSupportResponse("networkResponse", r2);
            setNetworkResponse$okhttp(r2);
            return this;
        }

        @NotNull
        public Builder priorResponse(@Nullable Response r1) {
            checkPriorResponse(r1);
            setPriorResponse$okhttp(r1);
            return this;
        }

        @NotNull
        public Builder protocol(@NotNull Protocol r2) {
            Intrinsics.checkNotNullParameter(r2, "protocol");
            setProtocol$okhttp(r2);
            return this;
        }

        @NotNull
        public Builder receivedResponseAtMillis(long r1) {
            setReceivedResponseAtMillis$okhttp(r1);
            return this;
        }

        @NotNull
        public Builder removeHeader(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "name");
            getHeaders$okhttp().removeAll(r2);
            return this;
        }

        @NotNull
        public Builder request(@NotNull Request r2) {
            Intrinsics.checkNotNullParameter(r2, "request");
            setRequest$okhttp(r2);
            return this;
        }

        @NotNull
        public Builder sentRequestAtMillis(long r1) {
            setSentRequestAtMillis$okhttp(r1);
            return this;
        }

        public final void setBody$okhttp(@Nullable ResponseBody r1) {
            this.body = r1;
        }

        public final void setCacheResponse$okhttp(@Nullable Response r1) {
            this.cacheResponse = r1;
        }

        public final void setCode$okhttp(int r1) {
            this.code = r1;
        }

        public final void setExchange$okhttp(@Nullable Exchange r1) {
            this.exchange = r1;
        }

        public final void setHandshake$okhttp(@Nullable Handshake r1) {
            this.handshake = r1;
        }

        public final void setHeaders$okhttp(@NotNull Headers.Builder r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.headers = r2;
        }

        public final void setMessage$okhttp(@Nullable String r1) {
            this.message = r1;
        }

        public final void setNetworkResponse$okhttp(@Nullable Response r1) {
            this.networkResponse = r1;
        }

        public final void setPriorResponse$okhttp(@Nullable Response r1) {
            this.priorResponse = r1;
        }

        public final void setProtocol$okhttp(@Nullable Protocol r1) {
            this.protocol = r1;
        }

        public final void setReceivedResponseAtMillis$okhttp(long r1) {
            this.receivedResponseAtMillis = r1;
        }

        public final void setRequest$okhttp(@Nullable Request r1) {
            this.request = r1;
        }

        public final void setSentRequestAtMillis$okhttp(long r1) {
            this.sentRequestAtMillis = r1;
        }
    }

    public Response(@NotNull Request r7, @NotNull Protocol r8, @NotNull String r9, int r10, @Nullable Handshake r11, @NotNull Headers r12, @Nullable ResponseBody r13, @Nullable Response r14, @Nullable Response r15, @Nullable Response r16, long r17, long r19, @Nullable Exchange r21) {
        Intrinsics.checkNotNullParameter(r7, "request");
        Intrinsics.checkNotNullParameter(r8, "protocol");
        Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r12, "headers");
        this.request = r7;
        this.protocol = r8;
        this.message = r9;
        this.code = r10;
        this.handshake = r11;
        this.headers = r12;
        this.body = r13;
        this.networkResponse = r14;
        this.cacheResponse = r15;
        this.priorResponse = r16;
        this.sentRequestAtMillis = r17;
        this.receivedResponseAtMillis = r19;
        this.exchange = r21;
    }

    public static /* synthetic */ String header$default(Response r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        return r0.header(r1, r2);
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_body, reason: not valid java name */
    public final ResponseBody m958deprecated_body() {
        return this.body;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_cacheControl, reason: not valid java name */
    public final CacheControl m959deprecated_cacheControl() {
        return cacheControl();
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_cacheResponse, reason: not valid java name */
    public final Response m960deprecated_cacheResponse() {
        return this.cacheResponse;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_code, reason: not valid java name */
    public final int m961deprecated_code() {
        return this.code;
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_handshake, reason: not valid java name */
    public final Handshake m962deprecated_handshake() {
        return this.handshake;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_headers, reason: not valid java name */
    public final Headers m963deprecated_headers() {
        return this.headers;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_message, reason: not valid java name */
    public final String m964deprecated_message() {
        return this.message;
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_networkResponse, reason: not valid java name */
    public final Response m965deprecated_networkResponse() {
        return this.networkResponse;
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_priorResponse, reason: not valid java name */
    public final Response m966deprecated_priorResponse() {
        return this.priorResponse;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_protocol, reason: not valid java name */
    public final Protocol m967deprecated_protocol() {
        return this.protocol;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_receivedResponseAtMillis, reason: not valid java name */
    public final long m968deprecated_receivedResponseAtMillis() {
        return this.receivedResponseAtMillis;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_request, reason: not valid java name */
    public final Request m969deprecated_request() {
        return this.request;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_sentRequestAtMillis, reason: not valid java name */
    public final long m970deprecated_sentRequestAtMillis() {
        return this.sentRequestAtMillis;
    }

    @JvmName
    @Nullable
    public final ResponseBody body() {
        return this.body;
    }

    @JvmName
    @NotNull
    public final CacheControl cacheControl() {
        CacheControl r0 = this.lazyCacheControl;
        if (r0 != null) goto L6;
        CacheControl r1 = CacheControl.Companion.parse(this.headers);
        this.lazyCacheControl = r1;
        return r1;
    L6:
        return r0;
    }

    @JvmName
    @Nullable
    public final Response cacheResponse() {
        return this.cacheResponse;
    }

    @NotNull
    public final List<Challenge> challenges() {
        Headers r0 = this.headers;
        int r1 = this.code;
        if (r1 != 401) goto L5;
        String r2 = "WWW-Authenticate";
    L11:
        return HttpHeaders.parseChallenges(r0, r2);
    L5:
        if (r1 != 407) goto L7;
        r2 = "Proxy-Authenticate";
        goto L11
    L7:
        return r.m();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ResponseBody r0 = this.body;
        if (r0 == null) goto L7;
        r0.close();
        return;
    L7:
        throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
    }

    @JvmName
    public final int code() {
        return this.code;
    }

    @JvmName
    @Nullable
    public final Exchange exchange() {
        return this.exchange;
    }

    @JvmName
    @Nullable
    public final Handshake handshake() {
        return this.handshake;
    }

    @JvmOverloads
    @Nullable
    public final String header(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "name");
        return header$default(this, r3, null, 2, null);
    }

    @JvmOverloads
    @Nullable
    public final String header(@NotNull String r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        String r4 = this.headers.get(r2);
        if (r4 != null) goto L6;
        return r3;
    L6:
        return r4;
    }

    @NotNull
    public final List<String> headers(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        return this.headers.values(r2);
    }

    @JvmName
    @NotNull
    public final Headers headers() {
        return this.headers;
    }

    public final boolean isRedirect() {
        int r0 = this.code;
        if (r0 != 307) goto L5;
    L8:
        return true;
    L5:
        if (r0 == 308) goto L8;
        switch(r0) {
            case 300: goto L8;
            case 301: goto L8;
            case 302: goto L8;
            case 303: goto L8;
            default: goto L7;
        };
    L7:
        return false;
    }

    public final boolean isSuccessful() {
        int r0 = this.code;
        if (200 <= r0) goto L5;
        return false;
    L5:
        if (r0 >= 300) goto L9;
        return true;
    L9:
        return false;
    }

    @JvmName
    @NotNull
    public final String message() {
        return this.message;
    }

    @JvmName
    @Nullable
    public final Response networkResponse() {
        return this.networkResponse;
    }

    @NotNull
    public final Builder newBuilder() {
        return new Builder(this);
    }

    @NotNull
    public final ResponseBody peekBody(long r5) throws IOException {
        ResponseBody r0 = this.body;
        Intrinsics.e(r0);
        BufferedSource r1 = r0.source().peek();
        Buffer r2 = new Buffer();
        r1.request(r5);
        r2.write(r1, Math.min(r5, r1.getBuffer().size()));
        return ResponseBody.Companion.create(r2, this.body.contentType(), r2.size());
    }

    @JvmName
    @Nullable
    public final Response priorResponse() {
        return this.priorResponse;
    }

    @JvmName
    @NotNull
    public final Protocol protocol() {
        return this.protocol;
    }

    @JvmName
    public final long receivedResponseAtMillis() {
        return this.receivedResponseAtMillis;
    }

    @JvmName
    @NotNull
    public final Request request() {
        return this.request;
    }

    @JvmName
    public final long sentRequestAtMillis() {
        return this.sentRequestAtMillis;
    }

    @NotNull
    public String toString() {
        return "Response{protocol=" + this.protocol + ", code=" + this.code + ", message=" + this.message + ", url=" + this.request.url() + '}';
    }

    @NotNull
    public final Headers trailers() throws IOException {
        Exchange r0 = this.exchange;
        if (r0 == null) goto L7;
        return r0.trailers();
    L7:
        throw new IllegalStateException("trailers not available".toString());
    }
}
