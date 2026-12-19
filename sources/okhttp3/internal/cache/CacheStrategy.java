package okhttp3.internal.cache;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class CacheStrategy {

    @NotNull
    public static final Companion Companion = null;

    @Nullable
    private final Response cacheResponse;

    @Nullable
    private final Request networkRequest;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean isCacheable(@NotNull Response r5, @NotNull Request r6) {
            Intrinsics.checkNotNullParameter(r5, "response");
            Intrinsics.checkNotNullParameter(r6, "request");
            int r0 = r5.code();
            if (r0 == 200) goto L34;
            if (r0 == 410) goto L34;
            if (r0 == 414) goto L34;
            if (r0 == 501) goto L34;
            if (r0 == 203) goto L34;
            if (r0 == 204) goto L34;
            if (r0 == 307) goto L25;
            if (r0 == 308) goto L34;
            if (r0 == 404) goto L34;
            if (r0 == 405) goto L34;
            switch(r0) {
                case 300: goto L34;
                case 301: goto L34;
                case 302: goto L25;
                default: goto L23;
            };
        L23:
            return false;
        L25:
            if (Response.header$default(r5, "Expires", null, 2, null) != null) goto L34;
            if (r5.cacheControl().maxAgeSeconds() != (-1)) goto L34;
            if (r5.cacheControl().isPublic() == true) goto L34;
            if (r5.cacheControl().isPrivate() == true) goto L34;
            return false;
        L34:
            if (r5.cacheControl().noStore() == false) goto L36;
            return false;
        L36:
            if (r6.cacheControl().noStore() == true) goto L40;
            return true;
        L40:
            return false;
        }
    }

    @Metadata
    public static final class Factory {
        private int ageSeconds;

        @Nullable
        private final Response cacheResponse;

        @Nullable
        private String etag;

        @Nullable
        private Date expires;

        @Nullable
        private Date lastModified;

        @Nullable
        private String lastModifiedString;
        private final long nowMillis;
        private long receivedResponseMillis;

        @NotNull
        private final Request request;
        private long sentRequestMillis;

        @Nullable
        private Date servedDate;

        @Nullable
        private String servedDateString;

        public Factory(long r5, @NotNull Request r7, @Nullable Response r8) {
            Intrinsics.checkNotNullParameter(r7, "request");
            this.nowMillis = r5;
            this.request = r7;
            this.cacheResponse = r8;
            this.ageSeconds = -1;
            if (r8 == null) goto L22;
            this.sentRequestMillis = r8.sentRequestAtMillis();
            this.receivedResponseMillis = r8.receivedResponseAtMillis();
            Headers r6 = r8.headers();
            int r9 = 0;
            int r10 = r6.size();
        L5:
            if (r9 >= r10) goto L30;
            int r0 = r9 + 1;
            String r1 = r6.name(r9);
            String r11 = r6.value(r9);
            if (h.z(r1, "Date", true) == false) goto L10;
            this.servedDate = DatesKt.toHttpDateOrNull(r11);
            this.servedDateString = r11;
        L21:
            r9 = r0;
            goto L5
        L10:
            if (h.z(r1, "Expires", true) == false) goto L13;
            this.expires = DatesKt.toHttpDateOrNull(r11);
            goto L21
        L13:
            if (h.z(r1, "Last-Modified", true) == false) goto L16;
            this.lastModified = DatesKt.toHttpDateOrNull(r11);
            this.lastModifiedString = r11;
            goto L21
        L16:
            if (h.z(r1, "ETag", true) == false) goto L19;
            this.etag = r11;
            goto L21
        L19:
            if (h.z(r1, "Age", true) == false) goto L21;
            this.ageSeconds = Util.toNonNegativeInt(r11, -1);
            goto L21
        L30:
            return;
        }

        private final long cacheResponseAge() {
            Date r0 = this.servedDate;
            long r1 = 0;
            if (r0 == null) goto L5;
            r1 = Math.max(0, this.receivedResponseMillis - r0.getTime());
        L5:
            int r2 = this.ageSeconds;
            if (r2 == (-1)) goto L8;
            r1 = Math.max(r1, TimeUnit.SECONDS.toMillis(r2));
        L8:
            long r3 = this.receivedResponseMillis;
            return (r1 + (r3 - this.sentRequestMillis)) + (this.nowMillis - r3);
        }

        private final CacheStrategy computeCandidate() {
            if (this.cacheResponse != null) goto L7;
            return new CacheStrategy(this.request, null);
        L7:
            if (this.request.isHttps() == false) goto L13;
            if (this.cacheResponse.handshake() != null) goto L13;
            return new CacheStrategy(this.request, null);
        L13:
            if (CacheStrategy.Companion.isCacheable(this.cacheResponse, this.request) == false) goto L15;
            CacheControl r0 = this.request.cacheControl();
            if (r0.noCache() == true) goto L61;
            if (hasConditions(this.request) == true) goto L61;
            CacheControl r2 = this.cacheResponse.cacheControl();
            long r3 = cacheResponseAge();
            long r5 = computeFreshnessLifetime();
            if (r0.maxAgeSeconds() == (-1)) goto L24;
            r5 = Math.min(r5, TimeUnit.SECONDS.toMillis(r0.maxAgeSeconds()));
        L24:
            long r9 = 0;
            if (r0.minFreshSeconds() == (-1)) goto L27;
            long r11 = TimeUnit.SECONDS.toMillis(r0.minFreshSeconds());
        L29:
            if (r2.mustRevalidate() == true) goto L34;
            if (r0.maxStaleSeconds() == (-1)) goto L34;
            r9 = TimeUnit.SECONDS.toMillis(r0.maxStaleSeconds());
        L34:
            if (r2.noCache() == true) goto L47;
            long r12 = r11 + r3;
            if (r12 >= (r9 + r5)) goto L47;
            Response.Builder r1 = this.cacheResponse.newBuilder();
            if (r12 < r5) goto L41;
            r1.addHeader("Warning", "110 HttpURLConnection \"Response is stale\"");
        L41:
            if (r3 <= 86400000) goto L46;
            if (isFreshnessLifetimeHeuristic() == false) goto L46;
            r1.addHeader("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
        L46:
            return new CacheStrategy(null, r1.build());
        L47:
            String r4 = this.etag;
            String r6 = "If-Modified-Since";
            if (r4 == null) goto L51;
            r6 = "If-None-Match";
        L56:
            Headers.Builder r7 = this.request.headers().newBuilder();
            Intrinsics.e(r4);
            r7.addLenient$okhttp(r6, r4);
            return new CacheStrategy(this.request.newBuilder().headers(r7.build()).build(), this.cacheResponse);
        L51:
            if (this.lastModified == null) goto L54;
            r4 = this.lastModifiedString;
            goto L56
        L54:
            if (this.servedDate == null) goto L59;
            r4 = this.servedDateString;
            goto L56
        L59:
            return new CacheStrategy(this.request, null);
        L27:
            r11 = 0;
        L61:
            return new CacheStrategy(this.request, null);
        L15:
            return new CacheStrategy(this.request, null);
        }

        private final long computeFreshnessLifetime() {
            Response r0 = this.cacheResponse;
            Intrinsics.e(r0);
            CacheControl r1 = r0.cacheControl();
            if (r1.maxAgeSeconds() != (-1)) goto L5;
            Date r2 = this.expires;
            Long r3 = null;
            if (r2 == null) goto L20;
            Date r4 = this.servedDate;
            if (r4 == null) goto L12;
            r3 = Long.valueOf(r4.getTime());
        L12:
            if (r3 != null) goto L14;
            long r5 = this.receivedResponseMillis;
        L15:
            long r6 = r2.getTime() - r5;
            if (r6 > 0) goto L18;
            return 0;
        L18:
            return r6;
        L14:
            r5 = r3.longValue();
            goto L15
        L20:
            if (this.lastModified != null) goto L22;
            return 0;
        L22:
            if (this.cacheResponse.request().url().query() != null) goto L36;
            Date r7 = this.servedDate;
            if (r7 == null) goto L27;
            r3 = Long.valueOf(r7.getTime());
        L27:
            if (r3 != null) goto L29;
            long r8 = this.sentRequestMillis;
        L30:
            Date r9 = this.lastModified;
            Intrinsics.e(r9);
            long r10 = r8 - r9.getTime();
            if (r10 > 0) goto L33;
            return 0;
        L33:
            return r10 / ((long) 10);
        L29:
            r8 = r3.longValue();
            goto L30
        L36:
            return 0;
        L5:
            return TimeUnit.SECONDS.toMillis(r1.maxAgeSeconds());
        }

        private final boolean hasConditions(Request r2) {
            if (r2.header("If-Modified-Since") == null) goto L5;
        L8:
            return true;
        L5:
            if (r2.header("If-None-Match") != null) goto L8;
            return false;
        }

        private final boolean isFreshnessLifetimeHeuristic() {
            Response r0 = this.cacheResponse;
            Intrinsics.e(r0);
            if (r0.cacheControl().maxAgeSeconds() == (-1)) goto L5;
        L7:
            return false;
        L5:
            if (this.expires != null) goto L7;
            return true;
        }

        @NotNull
        public final CacheStrategy compute() {
            CacheStrategy r0 = computeCandidate();
            if (r0.getNetworkRequest() != null) goto L5;
            return r0;
        L5:
            if (this.request.cacheControl().onlyIfCached() == true) goto L7;
            return r0;
        L7:
            return new CacheStrategy(null, null);
        }

        @NotNull
        public final Request getRequest$okhttp() {
            return this.request;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public CacheStrategy(@Nullable Request r1, @Nullable Response r2) {
        this.networkRequest = r1;
        this.cacheResponse = r2;
    }

    @Nullable
    public final Response getCacheResponse() {
        return this.cacheResponse;
    }

    @Nullable
    public final Request getNetworkRequest() {
        return this.networkRequest;
    }
}
