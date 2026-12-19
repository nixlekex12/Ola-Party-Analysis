package okhttp3;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Request {

    @Nullable
    private final RequestBody body;

    @NotNull
    private final Headers headers;

    @Nullable
    private CacheControl lazyCacheControl;

    @NotNull
    private final String method;

    @NotNull
    private final Map<Class<?>, Object> tags;

    @NotNull
    private final HttpUrl url;

    @Metadata
    public static class Builder {

        @Nullable
        private RequestBody body;

        @NotNull
        private Headers.Builder headers;

        @NotNull
        private String method;

        @NotNull
        private Map<Class<?>, Object> tags;

        @Nullable
        private HttpUrl url;

        public Builder() {
            this.tags = new LinkedHashMap();
            this.method = "GET";
            this.headers = new Headers.Builder();
        }

        public Builder(@NotNull Request r2) {
            Intrinsics.checkNotNullParameter(r2, "request");
            this.tags = new LinkedHashMap();
            this.url = r2.url();
            this.method = r2.method();
            this.body = r2.body();
            if (r2.getTags$okhttp().isEmpty() == false) goto L5;
            Map<Class<?>, Object> r0 = new LinkedHashMap();
        L6:
            this.tags = r0;
            this.headers = r2.headers().newBuilder();
            return;
        L5:
            r0 = j0.A(r2.getTags$okhttp());
            goto L6
        }

        public static /* synthetic */ Builder delete$default(Builder r0, RequestBody r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L7;
            r1 = Util.EMPTY_REQUEST;
        L7:
            return r0.delete(r1);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }

        @NotNull
        public Builder addHeader(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "value");
            getHeaders$okhttp().add(r2, r3);
            return this;
        }

        @NotNull
        public Request build() {
            HttpUrl r1 = this.url;
            if (r1 == null) goto L7;
            return new Request(r1, this.method, this.headers.build(), this.body, Util.toImmutableMap(this.tags));
        L7:
            throw new IllegalStateException("url == null".toString());
        }

        @NotNull
        public Builder cacheControl(@NotNull CacheControl r3) {
            Intrinsics.checkNotNullParameter(r3, "cacheControl");
            String r4 = r3.toString();
            if (r4.length() != 0) goto L5;
            boolean r0 = true;
        L7:
            if (r0 == false) goto L10;
            return removeHeader("Cache-Control");
        L10:
            return header("Cache-Control", r4);
        L5:
            r0 = false;
            goto L7
        }

        @JvmOverloads
        @NotNull
        public final Builder delete() {
            return delete$default(this, null, 1, null);
        }

        @JvmOverloads
        @NotNull
        public Builder delete(@Nullable RequestBody r2) {
            return method("DELETE", r2);
        }

        @NotNull
        public Builder get() {
            return method("GET", null);
        }

        @Nullable
        public final RequestBody getBody$okhttp() {
            return this.body;
        }

        @NotNull
        public final Headers.Builder getHeaders$okhttp() {
            return this.headers;
        }

        @NotNull
        public final String getMethod$okhttp() {
            return this.method;
        }

        @NotNull
        public final Map<Class<?>, Object> getTags$okhttp() {
            return this.tags;
        }

        @Nullable
        public final HttpUrl getUrl$okhttp() {
            return this.url;
        }

        @NotNull
        public Builder head() {
            return method("HEAD", null);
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

        @NotNull
        public Builder method(@NotNull String r4, @Nullable RequestBody r5) {
            Intrinsics.checkNotNullParameter(r4, "method");
            if (r4.length() <= 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L21;
            if (r5 != null) goto L15;
            if ((true ^ HttpMethod.requiresRequestBody(r4)) == false) goto L13;
        L16:
            setMethod$okhttp(r4);
            setBody$okhttp(r5);
            return this;
        L13:
            throw new IllegalArgumentException(("method " + r4 + " must have a request body.").toString());
        L15:
            if (HttpMethod.permitsRequestBody(r4) == true) goto L16;
            throw new IllegalArgumentException(("method " + r4 + " must not have a request body.").toString());
        L21:
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        L5:
            r0 = false;
            goto L6
        }

        @NotNull
        public Builder patch(@NotNull RequestBody r2) {
            Intrinsics.checkNotNullParameter(r2, "body");
            return method("PATCH", r2);
        }

        @NotNull
        public Builder post(@NotNull RequestBody r2) {
            Intrinsics.checkNotNullParameter(r2, "body");
            return method("POST", r2);
        }

        @NotNull
        public Builder put(@NotNull RequestBody r2) {
            Intrinsics.checkNotNullParameter(r2, "body");
            return method("PUT", r2);
        }

        @NotNull
        public Builder removeHeader(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "name");
            getHeaders$okhttp().removeAll(r2);
            return this;
        }

        public final void setBody$okhttp(@Nullable RequestBody r1) {
            this.body = r1;
        }

        public final void setHeaders$okhttp(@NotNull Headers.Builder r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.headers = r2;
        }

        public final void setMethod$okhttp(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.method = r2;
        }

        public final void setTags$okhttp(@NotNull Map<Class<?>, Object> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.tags = r2;
        }

        public final void setUrl$okhttp(@Nullable HttpUrl r1) {
            this.url = r1;
        }

        @NotNull
        public <T> Builder tag(@NotNull Class<? super T> r2, @Nullable T r3) {
            Intrinsics.checkNotNullParameter(r2, "type");
            if (r3 != null) goto L6;
            getTags$okhttp().remove(r2);
        L9:
            return this;
        L6:
            if (getTags$okhttp().isEmpty() == false) goto L8;
            setTags$okhttp(new LinkedHashMap());
        L8:
            Map<Class<?>, Object> r0 = getTags$okhttp();
            T r4 = r2.cast(r3);
            Intrinsics.e(r4);
            r0.put(r2, r4);
            goto L9
        }

        @NotNull
        public Builder tag(@Nullable Object r2) {
            return tag(Object.class, r2);
        }

        @NotNull
        public Builder url(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
            if (h.N(r4, "ws:", true) == false) goto L7;
            String r5 = r4.substring(3);
            Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).substring(startIndex)");
            String r0 = "http:";
        L5:
            r4 = Intrinsics.o(r0, r5);
        L10:
            return url(HttpUrl.Companion.get(r4));
        L7:
            if (h.N(r4, "wss:", true) == false) goto L10;
            r5 = r4.substring(4);
            Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).substring(startIndex)");
            r0 = "https:";
            goto L5
        }

        @NotNull
        public Builder url(@NotNull URL r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
            HttpUrl.Companion r0 = HttpUrl.Companion;
            String r4 = r3.toString();
            Intrinsics.checkNotNullExpressionValue(r4, "url.toString()");
            return url(r0.get(r4));
        }

        @NotNull
        public Builder url(@NotNull HttpUrl r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            setUrl$okhttp(r2);
            return this;
        }
    }

    public Request(@NotNull HttpUrl r2, @NotNull String r3, @NotNull Headers r4, @Nullable RequestBody r5, @NotNull Map<Class<?>, ? extends Object> r6) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "method");
        Intrinsics.checkNotNullParameter(r4, "headers");
        Intrinsics.checkNotNullParameter(r6, "tags");
        this.url = r2;
        this.method = r3;
        this.headers = r4;
        this.body = r5;
        this.tags = r6;
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_body, reason: not valid java name */
    public final RequestBody m953deprecated_body() {
        return this.body;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_cacheControl, reason: not valid java name */
    public final CacheControl m954deprecated_cacheControl() {
        return cacheControl();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_headers, reason: not valid java name */
    public final Headers m955deprecated_headers() {
        return this.headers;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_method, reason: not valid java name */
    public final String m956deprecated_method() {
        return this.method;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_url, reason: not valid java name */
    public final HttpUrl m957deprecated_url() {
        return this.url;
    }

    @JvmName
    @Nullable
    public final RequestBody body() {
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

    @NotNull
    public final Map<Class<?>, Object> getTags$okhttp() {
        return this.tags;
    }

    @Nullable
    public final String header(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        return this.headers.get(r2);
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

    public final boolean isHttps() {
        return this.url.isHttps();
    }

    @JvmName
    @NotNull
    public final String method() {
        return this.method;
    }

    @NotNull
    public final Builder newBuilder() {
        return new Builder(this);
    }

    @Nullable
    public final Object tag() {
        return tag(Object.class);
    }

    @Nullable
    public final <T> T tag(@NotNull Class<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        return r2.cast(this.tags.get(r2));
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("Request{method=");
        r0.append(method());
        r0.append(", url=");
        r0.append(url());
        if (headers().size() == 0) goto L16;
        r0.append(", headers=[");
        int r2 = 0;
        Iterator<Pair<? extends String, ? extends String>> r1 = headers().iterator();
    L6:
        if (r1.hasNext() == false) goto L14;
        Pair<? extends String, ? extends String> r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L10;
        r.v();
    L10:
        Pair<? extends String, ? extends String> r5 = r3;
        String r6 = r5.component1();
        String r7 = r5.component2();
        if (r2 <= 0) goto L13;
        r0.append(", ");
    L13:
        r0.append(r6);
        r0.append(':');
        r0.append(r7);
        r2 = r4;
        goto L6
    L14:
        r0.append(']');
    L16:
        if ((!getTags$okhttp().isEmpty()) == false) goto L18;
        r0.append(", tags=");
        r0.append(getTags$okhttp());
    L18:
        r0.append('}');
        String r8 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "StringBuilder().apply(builderAction).toString()");
        return r8;
    }

    @JvmName
    @NotNull
    public final HttpUrl url() {
        return this.url;
    }
}
