package com.yy.appbase.http.wrap;

import com.hiyo.grace.RequestMethod;
import com.hiyo.grace.d;
import com.hiyo.grace.k0;
import com.hiyo.grace.l0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.HttpUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlin.text.b;
import kotlinx.coroutines.g;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class HttpRequest<RES> {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private HttpRequestExtParams extParams;

    @Nullable
    private Map<String, String> headers;

    @Nullable
    private String mContentType;

    @NotNull
    private final List<l0.c> mPartList;

    @Nullable
    private Map<String, String> params;

    @Nullable
    private byte[] postContent;

    @NotNull
    private RequestMethod requestType;

    @Nullable
    private Object tag;

    @NotNull
    private final String url;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public final /* synthetic */ <RES> HttpRequest<RES> create(final String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            Intrinsics.k();
            return new HttpRequest$Companion$create$1(r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.appbase.http.wrap.HttpRequest$execute$4, reason: invalid class name */
    @DebugMetadata(c = "com.yy.appbase.http.wrap.HttpRequest$execute$4", f = "HttpRequestExtParams.kt", l = {153}, m = "invokeSuspend")
    static final class AnonymousClass4 extends SuspendLambda implements Function2<g0, c<? super Unit>, Object> {
        final /* synthetic */ RequestCallback<RES> $callback;
        int label;
        final /* synthetic */ HttpRequest<RES> this$0;

        AnonymousClass4(HttpRequest<RES> r1, RequestCallback<RES> r2, c<? super AnonymousClass4> r3) {
            this.this$0 = r1;
            this.$callback = r2;
            super(2, r3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final c<Unit> create(@Nullable Object r3, @NotNull c<?> r4) {
            return new AnonymousClass4(this.this$0, this.$callback, r4);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(g0 r1, c<? super Unit> r2) {
            return invoke2(r1, r2);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull g0 r1, @Nullable c<? super Unit> r2) {
            return ((AnonymousClass4) create(r1, r2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r4) {
            Object r0 = a.d();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            n.b(r4);
        L11:
            HttpResult r5 = (HttpResult) r4;
            if ((r5 instanceof HttpResultSuccess) == false) goto L17;
            RequestCallback<RES> r2 = this.$callback;
            if (r2 == null) goto L22;
            r2.onSuccess((HttpResultSuccess) r5);
        L22:
            return Unit.a;
        L17:
            if ((r5 instanceof HttpResultFail) == false) goto L22;
            RequestCallback<RES> r3 = this.$callback;
            if (r3 == null) goto L22;
            r3.onFail((HttpResultFail) r5);
            goto L22
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            n.b(r4);
            HttpRequest<RES> r6 = this.this$0;
            this.label = 1;
            r4 = r6.execute(this);
            if (r4 != r0) goto L11;
            return r0;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public HttpRequest(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        this.url = r2;
        this.extParams = HttpRequestExtParams.Companion.getDEFAULT_INSTANCE();
        this.mPartList = new ArrayList();
        this.requestType = RequestMethod.GET;
    }

    @Nullable
    public final d createRequestBody$appbase_release() {
        k0 r2 = null;
        if ((!this.mPartList.isEmpty()) == false) goto L9;
        l0.a r0 = new l0.a(null, 1, null).c(l0.g.b());
        Iterator<l0.c> r1 = this.mPartList.iterator();
    L6:
        if (r1.hasNext() == false) goto L17;
        r0.a(r1.next());
        goto L6
    L17:
        return r0.b();
    L9:
        byte[] r4 = this.postContent;
        if (r4 == null) goto L18;
        d.a r3 = d.a;
        String r5 = this.mContentType;
        if (r5 == null) goto L15;
        r2 = k0.e.d(r5);
    L15:
        return d.a.i(r3, r4, r2, 0, 0, 6, null);
    L18:
        return null;
    }

    @Nullable
    public final Object execute(@NotNull c<? super HttpResult<RES>> r4) {
        String r0 = this.mContentType;
        if (r0 == null) goto L11;
        if (this.headers != null) goto L7;
        new HashMap();
    L7:
        Map<String, String> r1 = this.headers;
        if (r1 == null) goto L11;
        String r2 = r1.put("Content-Type", r0);
    L11:
        return HttpUtil.INSTANCE.suspendHttpRequest(this, r4);
    }

    public final void execute(@Nullable RequestCallback<RES> r8) {
        String r0 = this.mContentType;
        if (r0 != null) goto L5;
    L10:
        g.d(com.yy.base.coroutine.c.a.a(), null, null, new AnonymousClass4(this, r8, null), 3, null);
        return;
    L5:
        if (this.headers != null) goto L7;
        new HashMap();
    L7:
        Map<String, String> r1 = this.headers;
        if (r1 == null) goto L10;
        String r2 = r1.put("Content-Type", r0);
        goto L10
    }

    @NotNull
    public final HttpRequest<RES> extParams(@NotNull HttpRequestExtParams r2) {
        Intrinsics.checkNotNullParameter(r2, "extParams");
        this.extParams = r2;
        return this;
    }

    @NotNull
    public final HttpRequest<RES> get() {
        this.requestType = RequestMethod.GET;
        return this;
    }

    @NotNull
    public final HttpRequestExtParams getExtParams$appbase_release() {
        return this.extParams;
    }

    @Nullable
    public final Map<String, String> getHeaders$appbase_release() {
        return this.headers;
    }

    public final int getHttpUtilRequestType$appbase_release() {
        if (this.requestType != RequestMethod.POST) goto L5;
        return 2;
    L5:
        return 1;
    }

    @Nullable
    public final Map<String, String> getParams$appbase_release() {
        return this.params;
    }

    @Nullable
    public final byte[] getPostContent$appbase_release() {
        return this.postContent;
    }

    @NotNull
    public final RequestMethod getRequestType$appbase_release() {
        return this.requestType;
    }

    @Nullable
    public final Object getTag$appbase_release() {
        return this.tag;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final HttpRequest<RES> headers(@Nullable Map<String, String> r1) {
        this.headers = r1;
        return this;
    }

    @NotNull
    public final HttpRequest<RES> params(@Nullable Map<String, String> r1) {
        this.params = r1;
        return this;
    }

    @NotNull
    public final HttpRequest<RES> part(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "key");
        Intrinsics.checkNotNullParameter(r4, "value");
        this.requestType = RequestMethod.POST;
        this.mPartList.add(l0.c.c.b(r3, r4));
        return this;
    }

    @NotNull
    public final HttpRequest<RES> parts(@NotNull Map<String, String> r5) {
        Intrinsics.checkNotNullParameter(r5, "map");
        Iterator<Map.Entry<String, String>> r6 = r5.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Map.Entry<String, String> r0 = r6.next();
        String r1 = r0.getKey();
        String r2 = r0.getValue();
        this.mPartList.add(l0.c.c.b(r1, r2));
        goto L4
    L6:
        return this;
    }

    @NotNull
    public final HttpRequest<RES> postContent(@Nullable byte[] r1) {
        this.postContent = r1;
        return this;
    }

    @NotNull
    public final HttpRequest<RES> postFile(@Nullable File r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r6, "key");
        Intrinsics.checkNotNullParameter(r7, "fileName");
        Intrinsics.checkNotNullParameter(r8, "mediaType");
        if (r5 == null) goto L5;
        this.requestType = RequestMethod.POST;
        this.mPartList.add(l0.c.c.c(r6, r7, d.a.a(r5, k0.e.d(r8))));
    L5:
        return this;
    }

    @NotNull
    public final HttpRequest<RES> postJson(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "json");
        this.requestType = RequestMethod.POST;
        byte[] r3 = r2.getBytes(b.b);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).getBytes(charset)");
        this.postContent = r3;
        this.mContentType = "application/json; charset=utf-8";
        return this;
    }

    @NotNull
    public final HttpRequest<RES> postText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.requestType = RequestMethod.POST;
        byte[] r3 = r2.getBytes(b.b);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).getBytes(charset)");
        this.postContent = r3;
        this.mContentType = "text/plain;charset=utf-8";
        return this;
    }

    public final void setExtParams$appbase_release(@NotNull HttpRequestExtParams r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.extParams = r2;
    }

    public final void setHeaders$appbase_release(@Nullable Map<String, String> r1) {
        this.headers = r1;
    }

    public final void setParams$appbase_release(@Nullable Map<String, String> r1) {
        this.params = r1;
    }

    public final void setPostContent$appbase_release(@Nullable byte[] r1) {
        this.postContent = r1;
    }

    public final void setRequestType$appbase_release(@NotNull RequestMethod r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.requestType = r2;
    }

    public final void setTag$appbase_release(@Nullable Object r1) {
        this.tag = r1;
    }

    @NotNull
    public final HttpRequest<RES> tag(@Nullable Object r1) {
        this.tag = r1;
        return this;
    }
}
