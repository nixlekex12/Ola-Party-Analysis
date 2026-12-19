package com.yy.appbase.http;

import android.os.Debug;
import com.hiyo.grace.Request;
import com.hiyo.grace.RequestMethod;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.k0;
import com.hiyo.grace.r1;
import com.hiyo.grace.v1;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.http.wrap.HttpRequest;
import com.yy.appbase.http.wrap.HttpResult;
import com.yy.appbase.http.wrap.HttpResultFail;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.e0;
import com.yy.weight.extensions.k;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.security.InvalidParameterException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class HttpUtilsHelper {

    @NotNull
    public static final HttpUtilsHelper INSTANCE = null;

    private interface TypeInterface<T> {
    }

    /* JADX INFO: renamed from: com.yy.appbase.http.HttpUtilsHelper$httpReq$2, reason: invalid class name and case insensitive filesystem */
    @SourceDebugExtension
    public static final class C40092 implements com.hiyo.grace.h<byte[]> {
        final /* synthetic */ INetRespCallback<RES> $callback;
        final /* synthetic */ l<HttpResult<RES>> $cancellableContinuation;
        final /* synthetic */ HttpRequest<RES> $req;
        final /* synthetic */ String $url;

        /* JADX WARN: Multi-variable type inference failed */
        C40092(String r1, INetRespCallback<RES> r2, l<? super HttpResult<RES>> r3, HttpRequest<RES> r4) {
            this.$url = r1;
            this.$callback = r2;
            this.$cancellableContinuation = r3;
            this.$req = r4;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable com.hiyo.grace.g<byte[]> r3, @Nullable Throwable r4) {
            if ((r4 instanceof Exception) == false) goto L5;
            Exception r5 = (Exception) r4;
        L6:
            DefaultNullCall r6 = new DefaultNullCall(this.$url);
            INetRespCallback<RES> r0 = this.$callback;
            if (r0 == 0) goto L9;
            r0.onError(r6, r5, -1);
            return;
        L9:
            kotlin.coroutines.c r1 = this.$cancellableContinuation;
            Result.a r2 = Result.Companion;
            r1.resumeWith(Result.m826constructorimpl(new HttpResultFail(r6, r5)));
            return;
        L5:
            r5 = new Exception(r4);
            goto L6
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable final com.hiyo.grace.g<byte[]> r10, @Nullable final r1<byte[]> r11) {
            HttpUtilsHelper r0 = HttpUtilsHelper.INSTANCE;
            final HttpRequest<RES> r3 = this.$req;
            final INetRespCallback<RES> r6 = this.$callback;
            final l<HttpResult<RES>> r7 = this.$cancellableContinuation;
            com.yy.weight.extensions.a.C2724a r1 = com.yy.weight.extensions.a.C2724a.b;
            u.T(new HttpUtilsHelper$httpReq$2$onResponse$$inlined$parseResponseNew$1(r11, r3, this, r10, r6, r7), 0, r1.a());
        }
    }

    static {
        INSTANCE = new HttpUtilsHelper();
    }

    private HttpUtilsHelper() {
    }

    public static final /* synthetic */ void access$execute(HttpUtilsHelper r0, Request.a r1, INetRespCallback r2) {
        r0.execute(r1, r2);
    }

    public static final /* synthetic */ Class access$getActualTypeArgument(HttpUtilsHelper r0, Class r1) {
        return r0.getActualTypeArgument(r1);
    }

    public static final /* synthetic */ void access$onResponseCallback(HttpUtilsHelper r0, String r1, BaseResponseBean r2, int r3, INetRespCallback r4, String r5) {
        r0.onResponseCallback(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void access$onResponseParse(HttpUtilsHelper r0, String r1, r1 r2, int r3, INetRespCallback r4, Map r5) {
        r0.onResponseParse(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void access$stopCheckReturn(HttpUtilsHelper r0, u.i r1, String r2, String r3, String r4) {
        r0.stopCheckReturn(r1, r2, r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    private final <Data> void execute(Request.a<byte[]> r8, final INetRespCallback<Data> r9) {
        if (r9 == null) goto L6;
        v1 r0 = r9.getRetryStrategy();
        if (r0 == null) goto L6;
        r8.retryStrategy(r0);
    L6:
        Request<byte[]> r10 = r8.build();
        final Ref$ObjectRef r3 = new Ref$ObjectRef();
        r3.element = "";
        final Ref$ObjectRef r4 = new Ref$ObjectRef();
        r4.element = "";
        if (r10.F() == null) goto L9;
        r3.element = r10.F().a("X-Ymicro-Api-Service-Name");
        r4.element = r10.F().a("X-Ymicro-Api-Method-Name");
    L9:
        final String r2 = r10.M().toString();
        final u.i r1 = startCheckReturn(r2, (String) r3.element, (String) r4.element);
        com.yy.base.okhttp.g.r().S(r10).enqueue(new AnonymousClass2(r1, r2, r3, r4, r9));
    }

    private final Class<?> getActualTypeArgument(Class<?> r4) {
        Type[] r5 = r4.getGenericInterfaces();
        boolean r0 = true;
        if (r5 != null) goto L5;
    L11:
        if (r0 == true) goto L15;
        Type r6 = r5[0];
        if ((r6 instanceof ParameterizedType) == false) goto L15;
        Type r7 = ((ParameterizedType) r6).getActualTypeArguments()[0];
        Intrinsics.f(r7, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) r7;
    L15:
        return null;
    L5:
        if (r5.length != 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == true) goto L11;
        r0 = false;
        goto L11
    L7:
        r2 = false;
        goto L8
    }

    private final <Data> void onResponseCallback(final String r1, final BaseResponseBean<Data> r2, final int r3, final INetRespCallback<Data> r4, String r5) {
        k.w(this, new C40101(r4, r1, r2, r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, byte[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r2v16, types: [T, java.lang.Object, java.lang.String] */
    private final <Data> void onResponseParse(final String r16, final r1<byte[]> r17, final int r18, final INetRespCallback<Data> r19, final Map<String, ? extends List<String>> r20) {
        INetRespCallback<Data> r2 = null;
        if (r17 == null) goto L5;
        ?? r10 = r17.c();
    L7:
        if (r10 != 0) goto L11;
        m.d("HttpUtilKt", " response is null, url = " + r16, new Object[0]);
        k.w(this, new C40111(r19, r16, r17, r18));
        return;
    L11:
        if (u.O() == false) goto L68;
        final byte[] r3 = r10;
        u.S(new HttpUtilsHelper$onResponseParse$$inlined$onWork$1(r19, r3, r18, r20, r16));
        return;
    L68:
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L59
        boolean r1 = com.yy.base.g.a;     // Catch: Throwable -> L59
        BaseResponseBean<byte[]> r4 = new BaseResponseBean();     // Catch: Throwable -> L59
        if ((r19 instanceof INetCustomRespCallback) == false) goto L16;
        r2 = ((INetCustomRespCallback) r19).getOriginCallback();     // Catch: Throwable -> L59
    L16:
        if (r2 != null) goto L19;
        r2 = r19;
    L19:
        if ((r2 instanceof INetOriginRespByteArrayHeaderCallback) == false) goto L23;
        r4.data = r10;     // Catch: Throwable -> L59
        ((INetOriginRespByteArrayHeaderCallback) r2).onResponse(p1.a(r10), r4, r18, r20);     // Catch: Throwable -> L59
    L57:
        Object r5 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L59
    L61:
        Throwable r6 = Result.m829exceptionOrNullimpl(r5);
        if (r6 != null) goto L64;
        return;
    L64:
        if (com.yy.base.g.f == false) goto L66;
        m.d("HttpUtilKt", "数据解析异常，请检查!!! url = " + r16 + "  response = " + p1.a(r10) + " e = " + r6, new Object[0]);
    L66:
        k.w(INSTANCE, new HttpUtilsHelper$onResponseParse$2$2$2(r6, r19, r16, r18));
        return;
    L23:
        if ((r2 instanceof INetOriginRespByteArrayCallback) == false) goto L27;
        r4.data = r10;     // Catch: Throwable -> L59
        HttpUtilsHelper r7 = INSTANCE;     // Catch: Throwable -> L59
        String r8 = p1.a(r10);     // Catch: Throwable -> L59
        Intrinsics.checkNotNullExpressionValue(r8, "byteToStringUtf8(responseBody)");     // Catch: Throwable -> L59
        Intrinsics.e(r19);     // Catch: Throwable -> L59
        String r9 = r8;
    L25:
        access$onResponseCallback(r7, r9, r4, r18, r19, r16);     // Catch: Throwable -> L59
        goto L57
    L27:
        if ((r2 instanceof INetOriginRespStringCallback) == false) goto L30;
        ?? r11 = p1.a(r10);     // Catch: Throwable -> L59
        r4.data = r11;     // Catch: Throwable -> L59
        r7 = INSTANCE;     // Catch: Throwable -> L59
        Intrinsics.f(r11, "null cannot be cast to non-null type kotlin.String");     // Catch: Throwable -> L59
        Intrinsics.e(r19);     // Catch: Throwable -> L59
        r9 = r11;
        goto L25
    L30:
        if ((r2 instanceof INetRespOriginJsonParseCallback) == false) goto L32;
        Class r12 = access$getActualTypeArgument(INSTANCE, r2.getClass());     // Catch: Throwable -> L59
        e0.c(r12, "提供的原始Class不能为null");     // Catch: Throwable -> L59
    L33:
        if (r19 == null) goto L57;
        if (Intrinsics.c(r12, String.class) == true) goto L55;
        Intrinsics.e(r2);     // Catch: Throwable -> L59
        Type[] r13 = r2.getClass().getGenericInterfaces();     // Catch: Throwable -> L59
        Intrinsics.checkNotNullExpressionValue(r13, "types");     // Catch: Throwable -> L59
        if (r13.length != 0) goto L39;
        boolean r14 = true;
    L41:
        if ((!r14) == false) goto L43;
        Type r15 = r13[0];     // Catch: Throwable -> L59
        Intrinsics.f(r15, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");     // Catch: Throwable -> L59
        ParameterizedType r21 = (ParameterizedType) r15;     // Catch: Throwable -> L59
    L46:
        Intrinsics.e(r12);     // Catch: Throwable -> L59
        HttpUtil.ParameterizedTypeImpl r22 = new HttpUtil.ParameterizedTypeImpl(r12, r21.getActualTypeArguments());     // Catch: Throwable -> L59
        if (Intrinsics.c(r12, BaseResponseBean.class) == false) goto L52;
        Object r23 = com.yy.base.utils.json.a.l(p1.a(r10), r22);     // Catch: Throwable -> L59
        Intrinsics.checkNotNullExpressionValue(r23, "parseJsonTye(\n          …                        )");     // Catch: Throwable -> L59
        BaseResponseBean<byte[]> r24 = (BaseResponseBean) r23;     // Catch: Throwable -> L59
        if (r24 != null) goto L51;
        m.d("HttpUtilKt", "response = " + r10 + "  url = " + r16, new Object[0]);     // Catch: Throwable -> L59
        r24 = new BaseResponseBean();     // Catch: Throwable -> L59
    L51:
        r4 = r24;
    L56:
        r7 = INSTANCE;     // Catch: Throwable -> L59
        String r25 = p1.a(r10);     // Catch: Throwable -> L59
        Intrinsics.checkNotNullExpressionValue(r25, "byteToStringUtf8(responseBody)");     // Catch: Throwable -> L59
        r9 = r25;
        goto L25
    L52:
        r4.data = com.yy.base.utils.json.a.l(p1.a(r10), r22);     // Catch: Throwable -> L59
        goto L56
    L43:
        Type r26 = r2.getClass().getGenericSuperclass();     // Catch: Throwable -> L59
        if ((r26 instanceof ParameterizedType) == false) goto L54;
        r21 = (ParameterizedType) r26;     // Catch: Throwable -> L59
        goto L46
    L54:
        throw new InvalidParameterException("url " + r16 + ", callback " + r2);     // Catch: Throwable -> L59
    L39:
        r14 = false;
        goto L41
    L55:
        r4.data = r10;     // Catch: Throwable -> L59
        goto L56
    L32:
        r12 = BaseResponseBean.class;
    L59:
        th = move-exception;
        Result.a r27 = Result.Companion;
        r5 = Result.m826constructorimpl(n.a(th));
        goto L61
    L5:
        r10 = 0;
        goto L7
    }

    private final <RES> void parseResponseNew(final HttpRequest<RES> r3, final r1<byte[]> r4, final Function1<? super Exception, Unit> r5, final Function2<? super String, ? super BaseResponseBean<RES>, Unit> r6) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new HttpUtilsHelper$parseResponseNew$$inlined$postWork$default$1(r4, r3, r5, r6), 0, r0.a());
    }

    private final void runInDebug(Function0<Unit> r2) {
        if (com.yy.base.g.f == false) goto L6;
        r2.invoke();
        return;
    }

    private final u.i startCheckReturn(final String r4, final String r5, final String r6) {
        if (com.yy.base.utils.network.g.E() == null) goto L7;
        com.yy.base.utils.network.g.c r0 = com.yy.base.utils.network.g.E();
        Intrinsics.e(r0);
        if (r0.d() == false) goto L7;
    L10:
        if (Debug.isDebuggerConnected() == false) goto L12;
        return null;
    L12:
        if (com.yy.base.g.t == false) goto L16;
        u.i r1 = new C40121(r4, r5, r6);
        m.l("HttpUtil_ReturnCheck", "request:%s, sName:%s, sMethod:%s", new Object[]{r4, r5, r6});
        u.X(r1, 120000);
        return r1;
    L16:
        return null;
    L7:
        if (com.yy.base.utils.g.e() == true) goto L10;
        return null;
    }

    private final void stopCheckReturn(u.i r4, String r5, String r6, String r7) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (com.yy.base.utils.g.e() == false) goto L6;
    L15:
        r4.setArg(Boolean.TRUE);
        u.Y(r4);
        return;
    L6:
        if (r5 == null) goto L12;
        if (r6 == null) goto L12;
        if (r7 == null) goto L12;
        com.yy.base.utils.network.g.c r1 = com.yy.base.utils.network.g.E();
        if (r1 == null) goto L15;
        r1.e("Http", r5 + '_' + r6 + '_' + r7);
    L12:
        com.yy.base.utils.network.g.c r8 = com.yy.base.utils.network.g.E();
        if (r8 == null) goto L15;
        r8.e("Http", r5);
        goto L15
    }

    @NotNull
    public final <RES> IHttpRequestSender getCoroutineRequestSender(@NotNull final HttpRequest<RES> r2, @NotNull final l<? super HttpResult<RES>> r3) {
        Intrinsics.checkNotNullParameter(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.checkNotNullParameter(r3, "cancellableContinuation");
        return new AnonymousClass1(r2, r3);
    }

    public final <RES> void httpReq(@NotNull HttpRequest<RES> r6, @NotNull l<? super HttpResult<RES>> r7, @Nullable INetRespCallback<RES> r8) {
        Intrinsics.checkNotNullParameter(r6, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.checkNotNullParameter(r7, "cancellableContinuation");
        final String r0 = r6.getUrl();
        if (r0.length() != 0) goto L5;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L9;
    L13:
        m.l("HttpUtil", "url not valid" + r0, new Object[0]);
        IOException r9 = new IOException("url not valid " + r0);
        if (r8 == null) goto L16;
        r8.onError(null, r9, -1);
        return;
    L16:
        Result.a r10 = Result.Companion;
        r7.resumeWith(Result.m826constructorimpl(new HttpResultFail(null, r9)));
        return;
    L9:
        if (kotlin.text.h.P(r0, "http", false, 2, null) == false) goto L13;
        final com.hiyo.grace.g r2 = com.yy.base.okhttp.g.r().S(new HttpUtilsHelper$httpReq$reqBuilder$1().url(r0).group(BizScenc.HTTP_SERVICE).method(r6.getRequestType$appbase_release(), r6.createRequestBody$appbase_release()).addHeader(r6.getHeaders$appbase_release()).addQueryParam(r6.getParams$appbase_release()).retryStrategy(r6.getExtParams$appbase_release().getRetryStrategy()).build());
        r7.y(new C40081(r0, r2));
        r2.enqueue(new C40092(r0, r8, r7, r6));
        return;
    L5:
        r1 = false;
        goto L7
    }

    public final <Data> void httpReqReal(@Nullable final String r14, @Nullable final byte[] r15, @Nullable final Map<String, String> r16, final int r17, @Nullable final INetRespCallback<Data> r18, @Nullable final Map<String, String> r19, @Nullable final Object r20) {
        if (u.O() == false) goto L6;
        u.S(new HttpUtilsHelper$httpReqReal$$inlined$onWork$1(r14, r16, r19, r20, r17, r15, r18));
        return;
    L6:
        if (r14 != null) goto L8;
    L45:
        m.l("HttpUtil", "url not valid" + r14, new Object[0]);
        return;
    L8:
        if (kotlin.text.h.P(r14, "http", false, 2, null) == false) goto L45;
        if (r16 != null) goto L12;
        Map<String, String> r2 = new HashMap();
    L13:
        if (r19 != null) goto L15;
        Map<String, String> r3 = new HashMap();
    L16:
        Request.a<byte[]> r1 = new HttpUtilsHelper$httpReqReal$1$requestBodyBuilder$1().url(r14).group(BizScenc.HTTP_SERVICE).addHeader(r3).tag(r20);
        if (r17 == 1) goto L43;
        if (r17 == 2) goto L21;
    L44:
        access$execute(INSTANCE, r1, r18);
        return;
    L21:
        if (p1.n(r3.get("Content-Type"), "text/plain;charset=utf-8") == false) goto L29;
        com.hiyo.grace.d.a r6 = com.hiyo.grace.d.a;
        k0 r7 = HttpUtil.INSTANCE.getTEXT_PLAIN_CHARSET_UTF_8_MediaType();
        if (r15 != null) goto L25;
        byte[] r8 = new byte[0];
    L26:
        com.hiyo.grace.d r0 = com.hiyo.grace.d.a.e(r6, r7, r8, 0, 0, 12, null);
    L27:
        r1.post(r0);
        goto L44
    L25:
        r8 = r15;
        goto L26
    L29:
        if (p1.n(r3.get("Content-Type"), "application/json; charset=utf-8") == false) goto L36;
        com.hiyo.grace.d.a r9 = com.hiyo.grace.d.a;
        k0 r10 = HttpUtil.INSTANCE.getAPPLICATION_JSON_CHARSET_UTF_8_MediaType();
        if (r15 != null) goto L33;
        byte[] r11 = new byte[0];
    L34:
        r0 = com.hiyo.grace.d.a.e(r9, r10, r11, 0, 0, 12, null);
        goto L27
    L33:
        r11 = r15;
        goto L34
    L36:
        if (p1.n(r3.get("Content-Type"), "application/proto") == false) goto L42;
        com.hiyo.grace.d.a r4 = com.hiyo.grace.d.a;
        k0 r5 = HttpUtil.INSTANCE.getAPPLICATION_PROTO_MediaType();
        if (r15 != null) goto L40;
        byte[] r12 = new byte[0];
    L41:
        r0 = com.hiyo.grace.d.a.e(r4, r5, r12, 0, 0, 12, null);
        goto L27
    L40:
        r12 = r15;
        goto L41
    L42:
        r1.method(RequestMethod.POST, r2);
        goto L44
    L43:
        r1.get().addQueryParam(r2);
        goto L44
    L15:
        r3 = r19;
        goto L16
    L12:
        r2 = r16;
        goto L13
    }
}
