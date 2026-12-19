package com.hiyo.grace;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class Request<T> {

    @NotNull
    public static final b w = null;

    @NotNull
    private static final kotlin.j<Regex> x = null;

    @NotNull
    private final String a;

    @NotNull
    private final RequestMethod b;

    @NotNull
    private final f0 c;

    @Nullable
    private final Object d;

    @Nullable
    private final h<T> e;

    @Nullable
    private final String f;

    @Nullable
    private final Object g;

    @NotNull
    private final Map<Object, Object> h;

    @Nullable
    private final com.hiyo.grace.d i;
    private final long j;
    private final long k;
    private final long l;
    private final long m;

    @Nullable
    private final c n;

    @Nullable
    private final v1 o;

    @Nullable
    private final com.hiyo.grace.singlerequest.strategy.b p;
    private final boolean q;

    @Nullable
    private final String r;

    @Nullable
    private final com.hiyo.grace.bridge.l s;

    @Nullable
    private final com.hiyo.grace.bridge.c t;

    @Nullable
    private final com.hiyo.grace.bridge.e u;
    private final boolean v;

    @Metadata
    public static abstract class a<T> {

        @Nullable
        private Object body;

        @Nullable
        private h<T> callback;
        private long connectTimeout;
        private boolean dispatchAble;
        private boolean enableCache;

        @Nullable
        private String filePath;

        @Nullable
        private Map<String, String> headerMap;

        @NotNull
        private f0.a headers;

        @NotNull
        private RequestMethod method;

        @Nullable
        private String network;

        @Nullable
        private Map<String, String> queryParam;
        private long readTimeout;

        @Nullable
        private com.hiyo.grace.d requestBody;

        @Nullable
        private com.hiyo.grace.bridge.c requestBodyClazz;

        @Nullable
        private com.hiyo.grace.bridge.e requestEventDelegate;

        @Nullable
        private c requestGroup;

        @Nullable
        private v1 retryStrategy;

        @Nullable
        private Object tag;

        @NotNull
        private Map<Object, ? extends Object> tags;

        @Nullable
        private com.hiyo.grace.bridge.l type;

        @Nullable
        private com.hiyo.grace.singlerequest.strategy.b uniqueRequestStrategy;

        @Nullable
        private String url;
        private long waitTimeout;
        private long writeTimeout;

        public a() {
            this.method = RequestMethod.GET;
            this.headers = new f0.a();
            this.connectTimeout = -1;
            this.readTimeout = -1;
            this.writeTimeout = -1;
            this.waitTimeout = -1;
            this.dispatchAble = true;
            this.tags = kotlin.collections.j0.h();
        }

        public a(@NotNull Request<T> r3) {
            Intrinsics.checkNotNullParameter(r3, "request");
            this.method = RequestMethod.GET;
            this.headers = new f0.a();
            this.connectTimeout = -1;
            this.readTimeout = -1;
            this.writeTimeout = -1;
            this.waitTimeout = -1;
            this.dispatchAble = true;
            this.tags = kotlin.collections.j0.h();
            this.url = r3.A();
            this.method = r3.n();
            this.headers = r3.m().d();
            this.body = r3.p();
            this.tag = r3.w();
            if (r3.x().isEmpty() == false) goto L5;
            Map<Object, ? extends Object> r0 = kotlin.collections.j0.h();
        L6:
            this.tags = r0;
            this.filePath = r3.l();
            this.callback = r3.h();
            this.type = r3.y();
            this.requestBodyClazz = r3.s();
            this.requestBody = r3.r();
            this.waitTimeout = r3.B();
            this.connectTimeout = r3.i();
            this.readTimeout = r3.q();
            this.writeTimeout = r3.C();
            this.requestGroup = r3.u();
            this.retryStrategy = r3.v();
            this.enableCache = r3.k();
            this.network = r3.o();
            this.dispatchAble = r3.j();
            this.uniqueRequestStrategy = r3.z();
            this.requestEventDelegate = r3.t();
            return;
        L5:
            r0 = new LinkedHashMap(r3.x());
            goto L6
        }

        private final void transUrlAndHeaderMap() {
            this.url = com.hiyo.grace.bridge.d.a(this.url, this.queryParam);
            this.queryParam = null;
            Map<String, String> r1 = this.headerMap;
            if (r1 != null) goto L5;
        L8:
            boolean r2 = true;
        L9:
            if (r2 == true) goto L17;
            Iterator<Map.Entry<String, String>> r3 = r1.entrySet().iterator();
        L12:
            if (r3.hasNext() == false) goto L14;
            Map.Entry<String, String> r4 = r3.next();
            String r5 = r4.getKey();
            String r6 = r4.getValue();
            this.headers.a(r5, r6);
            goto L12
        L14:
            this.headerMap = null;
            return;
        L17:
            return;
        L5:
            if (r1.isEmpty() == true) goto L8;
            r2 = false;
            goto L9
        }

        @NotNull
        public final a<T> addHeader(@Nullable String r2, @Nullable String r3) {
            this.headers.a(r2, r3);
            return this;
        }

        @NotNull
        public final a<T> addHeader(@Nullable Map<String, String> r4) {
            HashMap r0 = new HashMap();
            if (r4 == null) goto L18;
            Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();
        L6:
            if (r5.hasNext() == false) goto L18;
            Map.Entry<String, String> r1 = r5.next();
            String r2 = r1.getKey();
            if (r2 != null) goto L10;
        L13:
            boolean r3 = true;
        L14:
            if (r3 == true) goto L6;
            if (r1.getValue() == null) goto L6;
            String r6 = r1.getKey();
            Intrinsics.e(r6);
            String r7 = r1.getValue();
            Intrinsics.e(r7);
            r0.put(r6, r7);
            goto L6
        L10:
            if (r2.length() == 0) goto L13;
            r3 = false;
        L18:
            this.headerMap = r0;
            return this;
        }

        @NotNull
        public final a<T> addQueryParam(@Nullable Map<String, String> r1) {
            this.queryParam = r1;
            return this;
        }

        @NotNull
        public final Request<T> build() {
            transUrlAndHeaderMap();
            if (this.type != null) goto L6;
            this.type = com.hiyo.grace.bridge.l.b.a(this);
        L6:
            return new Request(this);
        }

        @NotNull
        public final a<T> callback$grace_release(@Nullable h<T> r1) {
            this.callback = r1;
            return this;
        }

        @NotNull
        public final a<T> connectTimeout(long r1) {
            this.connectTimeout = r1;
            return this;
        }

        @NotNull
        public final a<T> delete() {
            method(RequestMethod.DELETE, null);
            return this;
        }

        @NotNull
        public final a<T> dispatchAble(boolean r1) {
            this.dispatchAble = r1;
            return this;
        }

        @NotNull
        public final a<T> enableCache(boolean r1) {
            this.enableCache = r1;
            return this;
        }

        @NotNull
        public final a<T> filePath(@Nullable String r1) {
            this.filePath = r1;
            return this;
        }

        @NotNull
        public final a<T> get() {
            method(RequestMethod.GET, null);
            return this;
        }

        @Nullable
        public final Object getBody$grace_release() {
            return this.body;
        }

        @Nullable
        public final h<T> getCallback$grace_release() {
            return this.callback;
        }

        public final long getConnectTimeout$grace_release() {
            return this.connectTimeout;
        }

        public final boolean getDispatchAble$grace_release() {
            return this.dispatchAble;
        }

        public final boolean getEnableCache$grace_release() {
            return this.enableCache;
        }

        @Nullable
        public final String getFilePath$grace_release() {
            return this.filePath;
        }

        @Nullable
        public final Map<String, String> getHeaderMap$grace_release() {
            return this.headerMap;
        }

        @NotNull
        public final f0.a getHeaders$grace_release() {
            return this.headers;
        }

        @NotNull
        public final RequestMethod getMethod$grace_release() {
            return this.method;
        }

        @Nullable
        public final String getNetwork$grace_release() {
            return this.network;
        }

        @Nullable
        public final Map<String, String> getQueryParam$grace_release() {
            return this.queryParam;
        }

        public final long getReadTimeout$grace_release() {
            return this.readTimeout;
        }

        @Nullable
        public final com.hiyo.grace.d getRequestBody$grace_release() {
            return this.requestBody;
        }

        @Nullable
        public final com.hiyo.grace.bridge.c getRequestBodyClazz$grace_release() {
            return this.requestBodyClazz;
        }

        @Nullable
        public final com.hiyo.grace.bridge.e getRequestEventDelegate$grace_release() {
            return this.requestEventDelegate;
        }

        @Nullable
        public final c getRequestGroup$grace_release() {
            return this.requestGroup;
        }

        @Nullable
        public final v1 getRetryStrategy$grace_release() {
            return this.retryStrategy;
        }

        @Nullable
        public final Object getTag$grace_release() {
            return this.tag;
        }

        @NotNull
        public final Map<Object, Object> getTags$grace_release() {
            return this.tags;
        }

        @Nullable
        public final com.hiyo.grace.bridge.l getType$grace_release() {
            return this.type;
        }

        @Nullable
        public final com.hiyo.grace.singlerequest.strategy.b getUniqueRequestStrategy$grace_release() {
            return this.uniqueRequestStrategy;
        }

        @Nullable
        public final String getUrl$grace_release() {
            return this.url;
        }

        public final long getWaitTimeout$grace_release() {
            return this.waitTimeout;
        }

        public final long getWriteTimeout$grace_release() {
            return this.writeTimeout;
        }

        @NotNull
        public final a<T> group(@Nullable c r1) {
            this.requestGroup = r1;
            return this;
        }

        @NotNull
        public final a<T> head() {
            method(RequestMethod.HEAD, null);
            return this;
        }

        @NotNull
        public final a<T> header(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "value");
            this.headers.f(r2, r3);
            return this;
        }

        @NotNull
        public final a<T> headers(@NotNull f0 r2) {
            Intrinsics.checkNotNullParameter(r2, "headers");
            this.headers = r2.d();
            return this;
        }

        @NotNull
        public final a<T> method(@Nullable RequestMethod r1, @Nullable Object r2) {
            if (r1 != null) goto L4;
            r1 = RequestMethod.GET;
        L4:
            this.method = r1;
            if (r2 == null) goto L7;
            com.hiyo.grace.bridge.c r3 = com.hiyo.grace.bridge.c.b.a(r2);
        L8:
            this.requestBodyClazz = r3;
            this.body = r2;
            return this;
        L7:
            r3 = null;
            goto L8
        }

        @NotNull
        public final a<T> network(@Nullable String r1) {
            this.network = r1;
            return this;
        }

        @NotNull
        public final a<T> option() {
            method(RequestMethod.OPTIONS, null);
            return this;
        }

        @NotNull
        public final a<T> patch(@Nullable com.hiyo.grace.d r2) {
            method(RequestMethod.PATCH, r2);
            return this;
        }

        @NotNull
        public final a<T> post(@Nullable com.hiyo.grace.d r2) {
            method(RequestMethod.POST, r2);
            return this;
        }

        @NotNull
        public final a<T> put(@Nullable com.hiyo.grace.d r2) {
            method(RequestMethod.PUT, r2);
            return this;
        }

        @NotNull
        public final a<T> readTimeout(long r1) {
            this.readTimeout = r1;
            return this;
        }

        @NotNull
        public final a<T> removeHeader(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "name");
            this.headers.e(r2);
            return this;
        }

        @NotNull
        public final a<T> requestBody$grace_release(@Nullable com.hiyo.grace.d r1) {
            this.requestBody = r1;
            return this;
        }

        @NotNull
        public final a<T> requestDelegate(@Nullable com.hiyo.grace.bridge.e r1) {
            this.requestEventDelegate = r1;
            return this;
        }

        @NotNull
        public final a<T> retryStrategy(@Nullable v1 r1) {
            this.retryStrategy = r1;
            return this;
        }

        public final void setBody$grace_release(@Nullable Object r1) {
            this.body = r1;
        }

        public final void setCallback$grace_release(@Nullable h<T> r1) {
            this.callback = r1;
        }

        public final void setConnectTimeout$grace_release(long r1) {
            this.connectTimeout = r1;
        }

        public final void setDispatchAble$grace_release(boolean r1) {
            this.dispatchAble = r1;
        }

        public final void setEnableCache$grace_release(boolean r1) {
            this.enableCache = r1;
        }

        public final void setFilePath$grace_release(@Nullable String r1) {
            this.filePath = r1;
        }

        public final void setHeaderMap$grace_release(@Nullable Map<String, String> r1) {
            this.headerMap = r1;
        }

        public final void setHeaders$grace_release(@NotNull f0.a r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.headers = r2;
        }

        public final void setMethod$grace_release(@NotNull RequestMethod r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.method = r2;
        }

        public final void setNetwork$grace_release(@Nullable String r1) {
            this.network = r1;
        }

        public final void setQueryParam$grace_release(@Nullable Map<String, String> r1) {
            this.queryParam = r1;
        }

        public final void setReadTimeout$grace_release(long r1) {
            this.readTimeout = r1;
        }

        public final void setRequestBody$grace_release(@Nullable com.hiyo.grace.d r1) {
            this.requestBody = r1;
        }

        public final void setRequestBodyClazz$grace_release(@Nullable com.hiyo.grace.bridge.c r1) {
            this.requestBodyClazz = r1;
        }

        public final void setRequestEventDelegate$grace_release(@Nullable com.hiyo.grace.bridge.e r1) {
            this.requestEventDelegate = r1;
        }

        public final void setRequestGroup$grace_release(@Nullable c r1) {
            this.requestGroup = r1;
        }

        public final void setRetryStrategy$grace_release(@Nullable v1 r1) {
            this.retryStrategy = r1;
        }

        public final void setTag$grace_release(@Nullable Object r1) {
            this.tag = r1;
        }

        public final void setTags$grace_release(@NotNull Map<Object, ? extends Object> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.tags = r2;
        }

        public final void setType$grace_release(@Nullable com.hiyo.grace.bridge.l r1) {
            this.type = r1;
        }

        public final void setUniqueRequestStrategy$grace_release(@Nullable com.hiyo.grace.singlerequest.strategy.b r1) {
            this.uniqueRequestStrategy = r1;
        }

        public final void setUrl$grace_release(@Nullable String r1) {
            this.url = r1;
        }

        public final void setWaitTimeout$grace_release(long r1) {
            this.waitTimeout = r1;
        }

        public final void setWriteTimeout$grace_release(long r1) {
            this.writeTimeout = r1;
        }

        @NotNull
        public final a<T> tag(@Nullable Object r1) {
            this.tag = r1;
            return this;
        }

        @NotNull
        public final a<T> tag(@NotNull Object r3, @Nullable Object r4) {
            Intrinsics.checkNotNullParameter(r3, "key");
            if (r4 != null) goto L5;
        L10:
            return this;
        L5:
            if (this.tags.isEmpty() == false) goto L7;
            this.tags = new LinkedHashMap();
        L7:
            Map<Object, ? extends Object> r0 = this.tags;
            if (kotlin.jvm.internal.e0.o(r0) == false) goto L10;
            r0.put(r3, r4);
            goto L10
        }

        @NotNull
        public final a<T> uniqueRequestStrategy(@Nullable com.hiyo.grace.singlerequest.strategy.b r1) {
            this.uniqueRequestStrategy = r1;
            return this;
        }

        @NotNull
        public final a<T> url(@Nullable String r1) {
            this.url = r1;
            return this;
        }

        @NotNull
        public final a<T> waitTimeout(long r1) {
            this.waitTimeout = r1;
            return this;
        }

        @NotNull
        public final a<T> writeTimeout(long r1) {
            this.writeTimeout = r1;
            return this;
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ Regex a(b r0) {
            return r0.b();
        }

        private final Regex b() {
            return (Regex) Request.a().getValue();
        }
    }

    @Metadata
    public interface c {
        int group();
    }

    @Metadata
    public static final class d extends a<T> {
        d(Request<T> r1) {
            super(r1);
        }
    }

    static {
        w = new b(null);
        x = kotlin.k.b(Request$Companion$urlRegex$2.INSTANCE);
    }

    public Request(@NotNull a<T> r3) {
        Intrinsics.checkNotNullParameter(r3, "builder");
        String r0 = r3.getUrl$grace_release();
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        this.a = r0;
        this.b = r3.getMethod$grace_release();
        this.c = r3.getHeaders$grace_release().c();
        this.d = r3.getBody$grace_release();
        this.g = r3.getTag$grace_release();
        this.h = r3.getTags$grace_release();
        this.f = r3.getFilePath$grace_release();
        this.i = r3.getRequestBody$grace_release();
        this.j = r3.getWaitTimeout$grace_release();
        this.k = r3.getConnectTimeout$grace_release();
        this.l = r3.getReadTimeout$grace_release();
        this.m = r3.getWriteTimeout$grace_release();
        this.n = r3.getRequestGroup$grace_release();
        this.o = r3.getRetryStrategy$grace_release();
        this.q = r3.getEnableCache$grace_release();
        this.p = r3.getUniqueRequestStrategy$grace_release();
        this.r = r3.getNetwork$grace_release();
        this.v = r3.getDispatchAble$grace_release();
        this.s = r3.getType$grace_release();
        this.t = r3.getRequestBodyClazz$grace_release();
        this.e = r3.getCallback$grace_release();
        this.u = r3.getRequestEventDelegate$grace_release();
    }

    public static final /* synthetic */ kotlin.j a() {
        return x;
    }

    @NotNull
    public final String A() {
        return this.a;
    }

    public final long B() {
        return this.j;
    }

    public final long C() {
        return this.m;
    }

    @Nullable
    public final c D() {
        return this.n;
    }

    @Nullable
    public final String E(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        return this.c.a(r2);
    }

    @NotNull
    public final f0 F() {
        return this.c;
    }

    @NotNull
    public final String G() {
        return this.b.getValue();
    }

    @NotNull
    public final a<T> H() {
        return new d(this);
    }

    public final long I() {
        return this.l;
    }

    @Nullable
    public final Object J() {
        return this.g;
    }

    @Nullable
    public final Object K(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.h.get(r2);
    }

    public final long L() {
        long r0 = this.j;
        if (r0 <= 0) goto L5;
        return r0;
    L5:
        return this.k;
    }

    @NotNull
    public final String M() {
        return this.a;
    }

    public final long N() {
        return this.m;
    }

    @Nullable
    public final com.hiyo.grace.d b() {
        return this.i;
    }

    public final boolean c() {
        if (this.a.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return false;
    L9:
        if (b.a(w).matches(kotlin.text.h.f1(this.a).toString()) == true) goto L12;
        return false;
    L12:
        if (this.d != null) goto L14;
    L16:
        return true;
    L14:
        if (com.hiyo.grace.common.a.h(this.b) == true) goto L16;
        return false;
    L5:
        r0 = false;
        goto L6
    }

    public final long d() {
        return this.k;
    }

    public final boolean e() {
        return this.q;
    }

    @Nullable
    public final String f() {
        return this.r;
    }

    @Nullable
    public final String g() {
        return this.f;
    }

    @Nullable
    public final h<T> h() {
        return this.e;
    }

    public final long i() {
        return this.k;
    }

    public final boolean j() {
        return this.v;
    }

    public final boolean k() {
        return this.q;
    }

    @Nullable
    public final String l() {
        return this.f;
    }

    @NotNull
    public final f0 m() {
        return this.c;
    }

    @NotNull
    public final RequestMethod n() {
        return this.b;
    }

    @Nullable
    public final String o() {
        return this.r;
    }

    @Nullable
    public final Object p() {
        return this.d;
    }

    public final long q() {
        return this.l;
    }

    @Nullable
    public final com.hiyo.grace.d r() {
        return this.i;
    }

    @Nullable
    public final com.hiyo.grace.bridge.c s() {
        return this.t;
    }

    @Nullable
    public final com.hiyo.grace.bridge.e t() {
        return this.u;
    }

    @NotNull
    public String toString() {
        return "Request{method=" + this.b + ", url=" + this.a + ", tags=" + this.g + '}';
    }

    @Nullable
    public final c u() {
        return this.n;
    }

    @Nullable
    public final v1 v() {
        return this.o;
    }

    @Nullable
    public final Object w() {
        return this.g;
    }

    @NotNull
    public final Map<Object, Object> x() {
        return this.h;
    }

    @Nullable
    public final com.hiyo.grace.bridge.l y() {
        return this.s;
    }

    @Nullable
    public final com.hiyo.grace.singlerequest.strategy.b z() {
        return this.p;
    }
}
