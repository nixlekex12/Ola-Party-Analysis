package com.yy.hiyo.app.web.request.base;

import android.os.SystemClock;
import com.hiyo.grace.Grace;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetOriginRespStringCallback;
import com.yy.appbase.http.f;
import com.yy.base.utils.c1;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.webservice.WebEnvSettings;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    @NotNull
    public static final C1063a b = null;

    @Nullable
    private com.yy.hiyo.app.web.request.base.b a;

    /* JADX INFO: renamed from: com.yy.hiyo.app.web.request.base.a$a, reason: collision with other inner class name */
    public static final class C1063a {
        private C1063a() {
        }

        public /* synthetic */ C1063a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(@NotNull String r1, @NotNull WebEnvSettings r2, @NotNull NativeResponse r3, int r4);

        void b(@NotNull String r1, @NotNull WebEnvSettings r2, @NotNull NativeResponse r3, int r4);
    }

    public static final class c implements INetOriginRespStringCallback {
        final /* synthetic */ Request a;
        final /* synthetic */ Ref$LongRef b;
        final /* synthetic */ b c;
        final /* synthetic */ WebEnvSettings d;

        /* JADX INFO: renamed from: com.yy.hiyo.app.web.request.base.a$c$a, reason: collision with other inner class name */
        public static final class C1064a implements v1 {
            C1064a() {
            }

            @Override // com.hiyo.grace.v1
            public boolean enableRetry(@NotNull Grace r1, long r2, @Nullable Throwable r4, @Nullable com.hiyo.grace.Request.c r5) {
                Intrinsics.checkNotNullParameter(r1, "grace");
                return false;
            }

            @Override // com.hiyo.grace.v1
            @Nullable
            public String getBackUpUrl(@Nullable String r1, @Nullable com.hiyo.grace.Request.c r2) {
                return null;
            }

            @Override // com.hiyo.grace.v1
            public int retryTimes() {
                return 0;
            }

            @Override // com.hiyo.grace.v1
            public boolean useBackupHostInLastRetry() {
                return v1.a.a(this);
            }
        }

        c(Request r1, Ref$LongRef r2, b r3, WebEnvSettings r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public long getCacheEffectiveTime() {
            return 0;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        @Nullable
        public v1 getRetryStrategy() {
            if (this.a.getRetry() == null) goto L9;
            Boolean r0 = this.a.getRetry();
            Intrinsics.e(r0);
            if (r0.booleanValue() == false) goto L9;
            return null;
        L9:
            return new C1064a();
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(@Nullable g<?> r3, @Nullable Exception r4, int r5) {
            this.a.getHeaders().remove("not_replace_custom_header");
            NativeResponse r6 = new NativeResponse();
            r6.setStatus(-1);
            r6.setNativeStatus(new NativeStatus());
            if (r4 == null) goto L7;
            r6.getNativeStatus().setCode(com.yy.base.utils.network.g.s(r4));
            if (r4.getMessage() == null) goto L8;
            NativeStatus r7 = r6.getNativeStatus();
            String r8 = r4.getMessage();
            Intrinsics.e(r8);
            r7.setMessage(r8);
        L8:
            r6.setRequest(this.a);
            r6.setResponse(new Response());
            r6.getResponse().setBody("");
            r6.setTimeConsume((int) (SystemClock.uptimeMillis() - this.b.element));
            this.c.a(this.a.getUrl(), this.d, r6, r6.getTimeConsume());
            return;
        L7:
            r6.getNativeStatus().setCode(-1);
            goto L8
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(@Nullable String r3, @Nullable BaseResponseBean<String> r4, int r5) {
            if (r3 != null) goto L4;
            r3 = "";
        L4:
            this.a.getHeaders().remove("not_replace_custom_header");
            NativeResponse r6 = new NativeResponse();
            r6.setStatus(CrashConfig.DEFAULT_MAX_NO_OF_LINES);
            r6.setNativeStatus(new NativeStatus());
            if (r4 == null) goto L9;
            r6.getNativeStatus().setCode(r4.code);
            if (r4.message == null) goto L9;
            NativeStatus r0 = r6.getNativeStatus();
            String r7 = r4.message;
            Intrinsics.checkNotNullExpressionValue(r7, "res.message");
            r0.setMessage(r7);
        L9:
            r6.setRequest(this.a);
            r6.setResponse(new Response());
            r6.getResponse().setBody(r3);
            r6.setTimeConsume((int) (SystemClock.uptimeMillis() - this.b.element));
            this.c.b(this.a.getUrl(), this.d, r6, r6.getTimeConsume());
        }
    }

    static {
        b = new C1063a(null);
    }

    public a(@NotNull com.yy.hiyo.app.web.request.base.b r2) {
        Intrinsics.checkNotNullParameter(r2, "myCallback");
        this.a = r2;
    }

    @NotNull
    public final String a(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
        String r0 = UriProvider.s0();
        if (h.P(r7, "https://{{apiHost}}", false, 2, null) == false) goto L8;
        StringBuilder r1 = new StringBuilder();
        r1.append(r0);
        int r2 = 19;
    L5:
        String r8 = r7.substring(r2);
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).substring(startIndex)");
        r1.append(r8);
        return r1.toString();
    L8:
        if (h.P(r7, "http://{{apiHost}}", false, 2, null) == false) goto L10;
        r1 = new StringBuilder();
        r1.append(r0);
        r2 = 18;
        goto L5
    L10:
        return r7;
    }

    public final void b(@NotNull WebEnvSettings r9, @NotNull Request r10, @NotNull b r11) {
        Intrinsics.checkNotNullParameter(r9, "settings");
        Intrinsics.checkNotNullParameter(r10, "request");
        Intrinsics.checkNotNullParameter(r11, "requestCallback");
        if (p1.G(r10.getBody()) == false) goto L5;
        long r0 = System.currentTimeMillis();
        r10.setBody(h.J(r10.getBody(), "\"#{timestamp}#\"", "" + r0, false, 4, null));
    L5:
        r10.getHeaders().put("not_replace_custom_header", "1");
        Ref$LongRef r1 = new Ref$LongRef();
        r1.element = SystemClock.uptimeMillis();
        c r2 = new c(r10, r1, r11, r9);
        if (r10.isGetRequest() == false) goto L8;
        HttpUtil.httpReq(r10.getUrl(), null, 1, r2, r10.getHeaders());
        return;
    L8:
        HttpUtil.httpReqPostForJson(r10.getUrl(), r10.getBody(), r10.getHeaders(), r2);
    }

    @NotNull
    public final NativeResponse c(@NotNull String r4, @Nullable Request r5) {
        Intrinsics.checkNotNullParameter(r4, "errorMsg");
        NativeResponse r0 = new NativeResponse();
        r0.setStatus(-100);
        r0.setNativeStatus(new NativeStatus());
        r0.getNativeStatus().setCode(-100);
        r0.getNativeStatus().setMessage(r4);
        if (r5 == null) goto L5;
        r0.setRequest(r5);
    L5:
        r0.setResponse(new Response());
        r0.getResponse().setBody("");
        return r0;
    }

    public final void d(@NotNull String r3, @NotNull String r4, @NotNull NativeResponse r5, boolean r6, int r7) {
        Intrinsics.checkNotNullParameter(r3, "metricUri");
        Intrinsics.checkNotNullParameter(r4, "actUri");
        Intrinsics.checkNotNullParameter(r5, "response");
        if (r6 == false) goto L9;
        if (c1.d() == false) goto L7;
        i.I(r3, r7, String.valueOf(r5.getNativeStatus().getCode()));
    L7:
        StatisContent r8 = new StatisContent();
        r8.h("act", "hagoperf");
        r8.f("ifield", r5.getNativeStatus().getCode());
        r8.f("ifieldtwo", r7);
        r8.h("sfield", r5.getRequest().getUrl());
        r8.h("sfield", r5.getNativeStatus().getMessage());
        r8.h("perftype", r4);
        i.M(r8);
        return;
    L9:
        if (c1.d() == false) goto L13;
        i.I(r3, r7, "0");
        return;
    }
}
