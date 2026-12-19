package com.yy.appbase.http;

import com.hiyo.grace.Grace;
import com.hiyo.grace.k0;
import com.hiyo.grace.l0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.adapter.netfactory.DownloadNetworkFactory;
import com.yy.appbase.http.duplicator.GraceTrimMemoryWatcher;
import com.yy.appbase.http.netquality.DefaultNetworkTypeHandler;
import com.yy.appbase.http.netquality.HagoDetectResultListener;
import com.yy.appbase.http.wrap.HttpRequest;
import com.yy.appbase.http.wrap.HttpResult;
import com.yy.appbase.http.wrap.HttpResultFail;
import com.yy.appbase.http.wrap.NetRequestImpl;
import com.yy.appbase.http.wrap.get.AbstractGetBuilder;
import com.yy.appbase.http.wrap.post.AbstractPostBuilder;
import com.yy.appbase.http.wrap.post.AbstractPostFileBuilder;
import com.yy.appbase.http.wrap.post.AbstractPostJsonBuilder;
import com.yy.appbase.http.wrap.post.AbstractPostStringBuilder;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.mobile.http.BaseNetwork;
import com.yy.weight.extensions.k;
import java.io.File;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class HttpUtil {

    @Nullable
    private static final k0 APPLICATION_JSON_CHARSET_UTF_8_MediaType = null;

    @Nullable
    private static final k0 APPLICATION_PROTO_MediaType = null;

    @NotNull
    public static final HttpUtil INSTANCE = null;

    @Nullable
    private static final k0 TEXT_PLAIN_CHARSET_UTF_8_MediaType = null;
    private static int mTokenSwitch;

    @Nullable
    private static volatile IHttpRequestPreventDuplicater requestPreventDuplicator;

    @SourceDebugExtension
    public static final class ParameterizedTypeImpl implements ParameterizedType {

        @NotNull
        private final Type[] args;

        @NotNull
        private final Class<?> raw;

        public ParameterizedTypeImpl(@NotNull Class<?> r2, @Nullable Type[] r3) {
            Intrinsics.checkNotNullParameter(r2, "raw");
            this.raw = r2;
            if (r3 != null) goto L5;
            r3 = new Type[0];
        L5:
            this.args = r3;
        }

        @Override // java.lang.reflect.ParameterizedType
        @NotNull
        public Type[] getActualTypeArguments() {
            return this.args;
        }

        @Override // java.lang.reflect.ParameterizedType
        @Nullable
        public Type getOwnerType() {
            return null;
        }

        @Override // java.lang.reflect.ParameterizedType
        @NotNull
        public Type getRawType() {
            return this.raw;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface RequestType {
    }

    static {
        HttpUtil r0 = new HttpUtil();
        INSTANCE = r0;
        k0.a r1 = k0.e;
        TEXT_PLAIN_CHARSET_UTF_8_MediaType = r1.b("text/plain;charset=utf-8");
        APPLICATION_JSON_CHARSET_UTF_8_MediaType = r1.b("application/json; charset=utf-8");
        APPLICATION_PROTO_MediaType = r1.b("application/proto");
        r0.initGrace();
        BaseNetwork.n(DownloadNetworkFactory.sDownloadNetworkFactory());
    }

    private HttpUtil() {
    }

    private final <Data> void _httpReq(String r9, byte[] r10, Map<String, String> r11, int r12, INetRespCallback<Data> r13, Map<String, String> r14, Object r15) {
        HashMap r3 = new HashMap();
        if (r11 == null) goto L5;
        r3.putAll(r11);
    L5:
        HashMap r6 = new HashMap();
        if (r14 == null) goto L8;
        r6.putAll(r14);
    L8:
        HttpUtilsHelper.INSTANCE.httpReqReal(r9, r10, r3, r12, r13, r6, r15);
    }

    public static /* synthetic */ void a(IllegalStateException r0) {
        checkToken$lambda$2(r0);
    }

    public static final /* synthetic */ void access$_httpReq(HttpUtil r0, String r1, byte[] r2, Map r3, int r4, INetRespCallback r5, Map r6, Object r7) {
        r0._httpReq(r1, r2, r3, r4, r5, r6, r7);
    }

    public static final /* synthetic */ boolean access$checkTokenSwitch(HttpUtil r0) {
        return r0.checkTokenSwitch();
    }

    public static final /* synthetic */ boolean access$checkTokenValid(HttpUtil r0) {
        return r0.checkTokenValid();
    }

    public static final /* synthetic */ IHttpRequestPreventDuplicater access$getRequestPreventDuplicator$p() {
        return requestPreventDuplicator;
    }

    private final <Data> boolean checkToken(final String r6, final INetRespCallback<Data> r7, Map<String, String> r8) {
        if (r7 != null) goto L5;
    L21:
        return true;
    L5:
        if (r7.needToken() == false) goto L21;
        if (checkTokenSwitch() == false) goto L21;
        if (checkTokenValid() == true) goto L21;
        m.w("HttpUtil", "token 未有效，http 不能请求:%s", new Object[]{r6});
        StringBuilder r3 = new StringBuilder();
        r3.append("token 未有效，http 不能请求. ");
        r3.append(r6);
        if (r8 == null) goto L14;
        String r9 = r8.toString();
        if (r9 == null) goto L14;
    L15:
        r3.append(r9);
        final IllegalStateException r0 = new IllegalStateException(r3.toString());
        k.w(this, new AnonymousClass1(r7, r6, r0));
        if (com.yy.base.g.f == true) goto L18;
    L20:
        return false;
    L18:
        if (com.yy.appbase.account.b.n() <= 0) goto L20;
        m.e("HttpUtil", r0);
        u.q(new e(r0));
    L14:
        r9 = "";
        goto L15
    }

    private static final void checkToken$lambda$2(IllegalStateException r1) {
        Intrinsics.checkNotNullParameter(r1, "$e");
        throw r1;
    }

    private final boolean checkTokenSwitch() {
        if (mTokenSwitch != 0) goto L12;
        if (d1.e("close_token_check") == false) goto L12;
        if (d1.g("close_token_check", false) == false) goto L9;
        int r0 = -1;
    L10:
        mTokenSwitch = r0;
        goto L12
    L9:
        r0 = 1;
    L12:
        if (mTokenSwitch != (-1)) goto L16;
        return false;
    L16:
        return true;
    }

    private final boolean checkTokenValid() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
    L7:
        return false;
    L5:
        if (p1.G(CommonHttpHeader.getAuthToken()) == false) goto L7;
        return true;
    }

    @JvmStatic
    public static final void downloadFile(@Nullable String r0, @Nullable String r1, @Nullable com.hiyo.grace.h<File> r2) {
        com.yy.base.okhttp.g.m(r0, r1, r2);
    }

    @JvmStatic
    public static final void downloadFile(@Nullable String r1, @Nullable String r2, @NotNull String r3, @Nullable com.hiyo.grace.components.converter.file.a r4) {
        Intrinsics.checkNotNullParameter(r3, "md5");
        com.yy.base.okhttp.g.n(r1, r2, r3, r4);
    }

    @JvmStatic
    @NotNull
    public static final AbstractGetBuilder get() {
        AbstractGetBuilder r0 = NetRequestImpl.getInstance().get();
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance().get()");
        return r0;
    }

    private final IHttpRequestSender getActualRequestSender(final Object r2) {
        return new C40051(r2);
    }

    @JvmStatic
    public static final <Data> void httpReq(@Nullable String r1, @Nullable Map<String, String> r2, int r3, @Nullable INetRespCallback<Data> r4) {
        httpReq(r1, r2, r3, r4, null);
    }

    @JvmStatic
    public static final <Data> void httpReq(@Nullable String r8, @Nullable Map<String, String> r9, int r10, @Nullable INetRespCallback<Data> r11, @Nullable Object r12) {
        INSTANCE.httpReq(r8, null, r9, r10, r11, null, r12);
    }

    @JvmStatic
    public static final <Data> void httpReq(@Nullable String r8, @Nullable Map<String, String> r9, int r10, @Nullable INetRespCallback<Data> r11, @Nullable Map<String, String> r12) {
        INSTANCE.httpReq(r8, null, r9, r10, r11, r12, null);
    }

    @JvmStatic
    public static final <Data> void httpReq(@Nullable String r8, @Nullable Map<String, String> r9, int r10, @Nullable INetRespCallback<Data> r11, @Nullable Map<String, String> r12, @Nullable Object r13) {
        INSTANCE.httpReq(r8, null, r9, r10, r11, r12, r13);
    }

    private final <Data> void httpReq(String r10, byte[] r11, Map<String, String> r12, int r13, INetRespCallback<Data> r14, Map<String, String> r15, Object r16) {
        if (r10 != null) goto L5;
    L7:
        IHttpRequestPreventDuplicater r1 = requestPreventDuplicator;
        if (r1 == null) goto L10;
        r1.httpReq(r10, r11, r12, r13, r14, r15, getActualRequestSender(r16));
        return;
    L10:
        _httpReq(r10, r11, r12, r13, r14, r15, r16);
        return;
    L5:
        if (checkToken(r10, r14, r15) == true) goto L7;
    }

    @JvmStatic
    public static final <Data> void httpReqPostForJson(@Nullable String r8, @Nullable String r9, @Nullable Map<String, String> r10, @Nullable INetRespCallback<Data> r11) {
        if (r10 != null) goto L4;
        r10 = new HashMap();
    L4:
        Map<String, String> r6 = r10;
        r6.put("Content-Type", "application/json; charset=utf-8");
        HttpUtil r0 = INSTANCE;
        if (r9 == null) goto L7;
        byte[] r12 = r9.getBytes(kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String).getBytes(charset)");
    L8:
        r0.httpReq(r8, r12, null, 2, r11, r6, null);
        return;
    L7:
        r12 = null;
        goto L8
    }

    @JvmStatic
    public static final <Data> void httpReqPostString(@Nullable String r8, @Nullable String r9, @Nullable Map<String, String> r10, @Nullable INetRespCallback<Data> r11) {
        if (r10 != null) goto L4;
        r10 = new HashMap();
    L4:
        Map<String, String> r6 = r10;
        r6.put("Content-Type", "text/plain;charset=utf-8");
        HttpUtil r0 = INSTANCE;
        if (r9 == null) goto L7;
        byte[] r12 = r9.getBytes(kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String).getBytes(charset)");
    L8:
        r0.httpReq(r8, r12, null, 2, r11, r6, null);
        return;
    L7:
        r12 = null;
        goto L8
    }

    @JvmStatic
    public static final void init() {
        new GraceTrimMemoryWatcher().registerNotify();
        com.yy.base.okhttp.g.R(new HagoDetectResultListener());
    }

    private final void initGrace() {
        com.yy.base.okhttp.g.S(new C40071());
        com.yy.base.okhttp.g.j(new DefaultNetworkTypeHandler());
    }

    @JvmStatic
    @NotNull
    public static final AbstractPostBuilder post() {
        AbstractPostBuilder r0 = NetRequestImpl.getInstance().post();
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance().post()");
        return r0;
    }

    @JvmStatic
    @NotNull
    public static final AbstractPostFileBuilder postFile() {
        AbstractPostFileBuilder r0 = NetRequestImpl.getInstance().postFile();
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance().postFile()");
        return r0;
    }

    @JvmStatic
    @NotNull
    public static final AbstractPostJsonBuilder postJson() {
        AbstractPostJsonBuilder r0 = NetRequestImpl.getInstance().postJson();
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance().postJson()");
        return r0;
    }

    @JvmStatic
    @NotNull
    public static final AbstractPostStringBuilder postString() {
        AbstractPostStringBuilder r0 = NetRequestImpl.getInstance().postString();
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance().postString()");
        return r0;
    }

    @JvmStatic
    public static final void setRequestPreventDuplicater(@Nullable IHttpRequestPreventDuplicater r0) {
        requestPreventDuplicator = r0;
    }

    @JvmStatic
    public static final void uploadFile(@Nullable Grace r0, @Nullable String r1, long r2, long r4, long r6, @Nullable Map<String, String> r8, @Nullable List<l0.c> r9, @Nullable com.hiyo.grace.h<String> r10) {
        com.yy.base.okhttp.g.T(r0, r1, r2, r4, r6, r8, r9, r10);
    }

    @Nullable
    public final k0 getAPPLICATION_JSON_CHARSET_UTF_8_MediaType() {
        return APPLICATION_JSON_CHARSET_UTF_8_MediaType;
    }

    @Nullable
    public final k0 getAPPLICATION_PROTO_MediaType() {
        return APPLICATION_PROTO_MediaType;
    }

    @Nullable
    public final k0 getTEXT_PLAIN_CHARSET_UTF_8_MediaType() {
        return TEXT_PLAIN_CHARSET_UTF_8_MediaType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    @NotNull
    public final String httpGetSyncForPing(@Nullable r1 r5) {
        String r0 = "";
        s1 r1 = null;
        r1 r6 = com.yy.base.okhttp.g.r().S(new C40061().url(r5).get().build()).execute();     // Catch: Throwable -> L12 IOException -> L14
        Intrinsics.e(r6);     // Catch: IOException -> L10 Throwable -> L22
        if (r6.c() == null) goto L8;
        Object r2 = r6.c();     // Catch: IOException -> L10 Throwable -> L22
        Intrinsics.e(r2);     // Catch: IOException -> L10 Throwable -> L22
        r0 = ((s1) r2).string();     // Catch: IOException -> L10 Throwable -> L22
    L8:
        if (((s1) r6.c()) == null) goto L21;
    L9:
        Object r7 = r6.c();
        Intrinsics.e(r7);
        ((s1) r7).close();
    L21:
        return r0;
    L10:
        e = e;
    L16:
        e.printStackTrace();     // Catch: Throwable -> L22
        if (r6 == null) goto L19;
        r1 = (s1) r6.c();
    L19:
        if (r1 == null) goto L21;
    L22:
        th = th;
    L23:
        if (r5 == 0) goto L25;
        r1 = (s1) r5.c();
    L25:
        if (r1 == null) goto L27;
        Object r8 = r5.c();
        Intrinsics.e(r8);
        ((s1) r8).close();
    L27:
        throw th;
    L14:
        e = e;
        r6 = null;
    L12:
        th = th;
        r5 = 0;
        goto L23
    }

    public final <Data> void httpReqEx(@Nullable final String r8, @Nullable final Object r9, @Nullable final Map<String, String> r10, final int r11, @Nullable final INetRespCallback<Data> r12) {
        if (r9 != null) goto L4;
    L10:
        httpReq(r8, r10, r11, r12);
        return;
    L4:
        if (u.O() == false) goto L6;
        u.S(new HttpUtil$httpReqEx$$inlined$onWork$1(r9, r10, r8, r11, r12));
        return;
    L6:
        String r13 = com.yy.base.utils.json.a.o(r9);
        if (r10 != null) goto L9;
        r10 = new HashMap();
    L9:
        Intrinsics.checkNotNullExpressionValue(r13, "jsonStr");
        r10.put(RemoteMessageConst.DATA, r13);
        goto L10
    }

    @Nullable
    public final <RES> Object suspendHttpRequest(@NotNull final HttpRequest<RES> r13, @NotNull kotlin.coroutines.c<? super HttpResult<RES>> r14) {
        final kotlinx.coroutines.m r0 = new kotlinx.coroutines.m(kotlin.coroutines.intrinsics.a.c(r14), 1);
        r0.B();
        if (r13.getExtParams$appbase_release().getNeedToken() == false) goto L21;
        HttpUtil r1 = INSTANCE;
        if (access$checkTokenSwitch(r1) == false) goto L21;
        if (access$checkTokenValid(r1) == true) goto L21;
        m.w("HttpUtil", "token 未有效，http 不能请求:%s", new Object[]{r13.getUrl()});
        StringBuilder r4 = new StringBuilder();
        r4.append("token 未有效，http 不能请求. ");
        r4.append(r13.getUrl());
        Map<String, String> r5 = r13.getHeaders$appbase_release();
        if (r5 == null) goto L12;
        String r6 = r5.toString();
        if (r6 == null) goto L12;
    L13:
        r4.append(r6);
        final IllegalStateException r2 = new IllegalStateException(r4.toString());
        Result.a r7 = Result.Companion;
        r0.resumeWith(Result.m826constructorimpl(new HttpResultFail(null, r2)));
        if (com.yy.base.g.f == false) goto L21;
        if (com.yy.appbase.account.b.n() <= 0) goto L21;
        m.e("HttpUtil", r2);
        if (u.O() == false) goto L20;
        u.S(new HttpUtil$suspendHttpRequest$lambda$1$$inlined$onWork$1(r2));
        goto L21
    L20:
        throw r2;
    L12:
        r6 = "";
    L21:
        IHttpRequestPreventDuplicater r8 = access$getRequestPreventDuplicator$p();
        if (r8 == null) goto L24;
        r8.httpReq(r13.getUrl(), r13.getPostContent$appbase_release(), r13.getParams$appbase_release(), r13.getHttpUtilRequestType$appbase_release(), new HttpUtil$suspendHttpRequest$2$2(r13, r0), r13.getHeaders$appbase_release(), HttpUtilsHelper.INSTANCE.getCoroutineRequestSender(r13, r0));
    L25:
        Object r15 = r0.v();
        if (r15 != kotlin.coroutines.intrinsics.a.d()) goto L28;
        kotlin.coroutines.jvm.internal.e.c(r14);
    L28:
        return r15;
    L24:
        HttpUtilsHelper.INSTANCE.httpReq(r13, r0, null);
        goto L25
    }
}
