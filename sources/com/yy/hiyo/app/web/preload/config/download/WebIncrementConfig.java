package com.yy.hiyo.app.web.preload.config.download;

import com.google.gson.annotations.SerializedName;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.f;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiyo.app.web.preload.config.PreloadConfig;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class WebIncrementConfig {

    @NotNull
    private static final String CONFIG_FILE_NAME = null;

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final String TAG = null;

    @Nullable
    private static WebIncrementConfig mConfig;

    @Nullable
    private static String mConfigStr;

    @Nullable
    private static Runnable mLoadConfig;

    @SerializedName("items")
    @Nullable
    private ArrayList<WebIncrementItem> items;

    @SerializedName("md5")
    @NotNull
    private String md5;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.config.download.WebIncrementConfig$a$a, reason: collision with other inner class name */
        public static final class C1055a implements INetRespCallback<WebIncrementConfig> {
            final /* synthetic */ b a;
            final /* synthetic */ PreloadConfig b;

            C1055a(b r1, PreloadConfig r2) {
                this.a = r1;
                this.b = r2;
            }

            public static /* synthetic */ void a() {
                b();
            }

            private static final void b() {
                a r0 = WebIncrementConfig.Companion;
                if (r0.d() == null) goto L10;
                r0.m(com.yy.base.utils.json.a.o(r0.d()).toString());
                if (r0.e() != null) goto L7;
                String r1 = "";
            L8:
                a.b(r0, r1);
                return;
            L7:
                r1 = r0.e();
                Intrinsics.e(r1);
                goto L8
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ long getCacheEffectiveTime() {
                return f.a(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ v1 getRetryStrategy() {
                return f.b(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public boolean needToken() {
                return false;
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onError(@Nullable g<?> r1, @Nullable Exception r2, int r3) {
                m.e(WebIncrementConfig.access$getTAG$cp(), r2);
                b r4 = this.a;
                if (r2 == null) goto L5;
                r4.onError(r2.toString(), this.b.md5);
                return;
            L5:
                r4.onError("", this.b.md5);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onResponse(@Nullable String r4, @NotNull BaseResponseBean<WebIncrementConfig> r5, int r6) {
                Intrinsics.checkNotNullParameter(r5, "res");
                if (com.yy.base.g.f == false) goto L5;
                m.l(WebIncrementConfig.access$getTAG$cp(), " config = " + r4 + "  res.data = " + r5.data, new Object[0]);
            L10:
                WebIncrementConfig r7 = r5.data;
                if (r7 != null) goto L13;
            L17:
                b r8 = this.a;
                String r0 = this.b.md5;
                Intrinsics.checkNotNullExpressionValue(r0, "preloadConfig.md5");
                r8.a(null, r0);
                return;
            L13:
                if (r7.getItems() == null) goto L17;
                a r9 = WebIncrementConfig.Companion;
                r9.l(r5.data);
                WebIncrementConfig r10 = r9.d();
                Intrinsics.e(r10);
                String r1 = this.b.md5;
                Intrinsics.checkNotNullExpressionValue(r1, "preloadConfig.md5");
                r10.setMd5(r1);
                b r11 = this.a;
                WebIncrementConfig r12 = r9.d();
                Intrinsics.e(r12);
                ArrayList<WebIncrementItem> r13 = r12.getItems();
                String r2 = this.b.md5;
                Intrinsics.checkNotNullExpressionValue(r2, "preloadConfig.md5");
                r11.a(r13, r2);
                u.q(new com.yy.hiyo.app.web.preload.config.download.b());
                return;
            L5:
                String r14 = WebIncrementConfig.access$getTAG$cp();
                Object[] r3 = new Object[1];
                if (r4 == null) goto L8;
                int r15 = r4.length();
            L9:
                r3[0] = Integer.valueOf(r15);
                m.l(r14, " config length:%d", r3);
                goto L10
            L8:
                r15 = 0;
                goto L9
            }
        }

        public static final class b extends com.google.gson.reflect.a<WebIncrementConfig> {
            b() {
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a(PreloadConfig r0, b r1) {
            i(r0, r1);
        }

        public static final /* synthetic */ void b(a r0, String r1) {
            r0.k(r1);
        }

        private final synchronized String c() {
            monitor-enter(this);
            com.yy.base.utils.filestorage.b r0 = com.yy.base.utils.filestorage.b.l();     // Catch: Throwable -> L15
            if (com.yy.base.g.f == true) goto L6;
            boolean r1 = true;
        L7:
            File r2 = new File(r0.d(r1, "webview"), WebIncrementConfig.access$getCONFIG_FILE_NAME$cp());     // Catch: Throwable -> L15
            String r3 = "";
            if (r2.exists() == true) goto L18;
        L13:
            monitor-exit(this);
            return r3;
        L18:
            byte[] r4 = w1.G(r2);     // Catch: IOException -> L11 Throwable -> L15
            Intrinsics.checkNotNullExpressionValue(r4, "getBytesFromFile(configFile)");     // Catch: IOException -> L11 Throwable -> L15
            r3 = new String(r4, kotlin.text.b.b);     // Catch: IOException -> L11 Throwable -> L15
            goto L13
        L11:
            e = move-exception;
            m.e(WebIncrementConfig.access$getTAG$cp(), e);     // Catch: Throwable -> L15
            goto L13
        L6:
            r1 = false;
        L15:
            th = move-exception;
            throw th;
        }

        private static final void i(PreloadConfig r9, b r10) {
            Intrinsics.checkNotNullParameter(r9, "$preloadConfig");
            Intrinsics.checkNotNullParameter(r10, "$callback");
            a r0 = WebIncrementConfig.Companion;
            String r4 = null;
            if (r0.d() != null) goto L30;
            if (r0.e() != null) goto L8;
            r0.m(r0.c());
        L8:
            if (com.yy.base.g.f == false) goto L11;
            m.l(WebIncrementConfig.access$getTAG$cp(), "incrementConfig, from file:%s!", new Object[]{r0.e()});
        L11:
            if (p1.G(r0.e()) == false) goto L30;
            WebIncrementConfig r1 = (WebIncrementConfig) com.yy.base.utils.json.a.k(r0.e(), new b().getType());
            if (r1 == null) goto L24;
            if (r1.getItems() == null) goto L24;
            ArrayList<WebIncrementItem> r5 = r1.getItems();
            if (r5 == null) goto L19;
            Integer r6 = Integer.valueOf(r5.size());
        L20:
            Intrinsics.e(r6);
            if (r6.intValue() <= 0) goto L24;
            r0.l(r1);
            goto L24
        L19:
            r6 = null;
        L24:
            if (com.yy.base.g.f == false) goto L30;
            if (r0.d() == null) goto L28;
            m.l(WebIncrementConfig.access$getTAG$cp(), "incrementConfig, decode from file:%s!", new Object[]{r0.d()});
            goto L30
        L28:
            m.l(WebIncrementConfig.access$getTAG$cp(), "incrementConfig empty, decode from file!", new Object[0]);
        L30:
            if (r0.d() == null) goto L45;
            WebIncrementConfig r2 = r0.d();
            if (r2 == null) goto L34;
            String r3 = r2.getMd5();
        L36:
            if (p1.k(r3, r9.md5) == false) goto L45;
            if (com.yy.base.g.f == false) goto L43;
            String r7 = WebIncrementConfig.access$getTAG$cp();
            Object[] r8 = new Object[1];
            WebIncrementConfig r11 = r0.d();
            if (r11 == null) goto L42;
            r4 = r11.getMd5();
        L42:
            r8[0] = r4;
            m.l(r7, "incrementConfig, need not update, md5 is equal:%s!", r8);
        L43:
            WebIncrementConfig r12 = r0.d();
            Intrinsics.e(r12);
            ArrayList<WebIncrementItem> r13 = r12.getItems();
            String r14 = r9.md5;
            Intrinsics.checkNotNullExpressionValue(r14, "preloadConfig.md5");
            r10.a(r13, r14);
            return;
        L34:
            r3 = null;
        L45:
            r0.k("");
            r0.l(null);
            List<c> r15 = com.yy.hiyo.app.web.preload.a.i(r9);
            if (r15 == null) goto L67;
            if (r15.size() <= 0) goto L67;
            String r16 = r0.g(r15);     // Catch: Throwable -> L52
        L55:
            if (p1.k("", r16) == false) goto L62;
            if (com.yy.base.g.f == false) goto L59;
            m.l(WebIncrementConfig.access$getTAG$cp(), "incrementConfig, need not update, no items to download!", new Object[0]);
        L59:
            String r17 = r9.md5;
            Intrinsics.checkNotNullExpressionValue(r17, "preloadConfig.md5");
            r10.a(null, r17);
            return;
        L62:
            if (com.yy.base.g.f == false) goto L64;
            m.l(WebIncrementConfig.access$getTAG$cp(), "incrementConfig request: %s", new Object[]{r16});
        L64:
            StringBuilder r18 = new StringBuilder(UriProvider.H0);
            r18.append("?");
            r18.append("platform=android");
            Intrinsics.checkNotNullExpressionValue(r18, "builder.append(\"?\")\n    …ppend(\"platform=android\")");
            StringBuilder r19 = h.k(r18, new String[]{"app", "olaparty"});
            r19.append("&appVersion=" + CommonHttpHeader.getHagoAppVer());
            r19.append("&uid=" + com.yy.appbase.account.b.n());
            r19.append("&region=" + com.yy.appbase.account.b.w());
            HttpUtil.httpReqPostString(r18.toString(), r16, null, new C1055a(r10, r9));
            return;
        L52:
            th = move-exception;
            m.e(WebIncrementConfig.access$getTAG$cp(), th);
            r16 = "";
        L67:
            if (com.yy.base.g.f == false) goto L69;
            m.l(WebIncrementConfig.access$getTAG$cp(), "incrementConfig, need not update, no items to download!", new Object[0]);
        L69:
            String r20 = r9.md5;
            Intrinsics.checkNotNullExpressionValue(r20, "preloadConfig.md5");
            r10.a(null, r20);
        }

        private final synchronized void k(String r6) {
            monitor-enter(this);
            boolean r1 = true;
            if (com.yy.base.g.f == false) goto L6;
            m.l(WebIncrementConfig.access$getTAG$cp(), "save config:%s", new Object[]{r6});     // Catch: Throwable -> L17
        L6:
            com.yy.base.utils.filestorage.b r0 = com.yy.base.utils.filestorage.b.l();     // Catch: Throwable -> L17
            if (com.yy.base.g.f == false) goto L10;
            r1 = false;
        L10:
            File r2 = new File(r0.d(r1, "webview"), WebIncrementConfig.access$getCONFIG_FILE_NAME$cp());     // Catch: Throwable -> L17
            byte[] r7 = r6.getBytes(kotlin.text.b.b);     // Catch: IOException -> L13 Throwable -> L17
            Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).getBytes(charset)");     // Catch: IOException -> L13 Throwable -> L17
            w1.R0(r2, r7, false);     // Catch: IOException -> L13 Throwable -> L17
        L15:
            monitor-exit(this);
            return;
        L13:
            e = move-exception;
            m.e(WebIncrementConfig.access$getTAG$cp(), e);     // Catch: Throwable -> L17
        L17:
            th = move-exception;
            throw th;
        }

        @Nullable
        public final WebIncrementConfig d() {
            return WebIncrementConfig.access$getMConfig$cp();
        }

        @Nullable
        public final String e() {
            return WebIncrementConfig.access$getMConfigStr$cp();
        }

        @Nullable
        public final Runnable f() {
            return WebIncrementConfig.access$getMLoadConfig$cp();
        }

        @NotNull
        public final String g(@Nullable List<c> r9) {
            if (r9 != null) goto L4;
            return "";
        L4:
            if (r9.size() == 0) goto L20;
            JSONArray r0 = new JSONArray();
            JSONObject r1 = com.yy.base.utils.json.a.e();
            int r2 = 0;
            int r3 = r9.size();     // Catch: JSONException -> L11
        L8:
            if (r2 >= r3) goto L13;
            c r4 = r9.get(r2);     // Catch: JSONException -> L11
            JSONObject r5 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L11
            Intrinsics.checkNotNullExpressionValue(r5, "obtainJSONObject()");     // Catch: JSONException -> L11
            Intrinsics.e(r4);     // Catch: JSONException -> L11
            r5.put("name", r4.a());     // Catch: JSONException -> L11
            r5.put("oldZipMd5", r4.c());     // Catch: JSONException -> L11
            r5.put("newZipMd5", r4.b());     // Catch: JSONException -> L11
            r0.put(r5);     // Catch: JSONException -> L11
            r2 = r2 + 1;
        L13:
            r1.put("items", r0);
            String r10 = r1.toString();
            Intrinsics.checkNotNullExpressionValue(r10, "data.toString()");
            return r10;
        L11:
            e = move-exception;
            m.e(WebIncrementConfig.access$getTAG$cp(), e);
            goto L13
        L20:
            return "";
        }

        public final void h(@NotNull final PreloadConfig r2, @NotNull final b r3) {
            Intrinsics.checkNotNullParameter(r2, "preloadConfig");
            Intrinsics.checkNotNullParameter(r3, "callback");
            n(new com.yy.hiyo.app.web.preload.config.download.a(r2, r3));
        }

        public final void j(@NotNull PreloadConfig r2, @NotNull b r3) {
            Intrinsics.checkNotNullParameter(r2, "preloadConfig");
            Intrinsics.checkNotNullParameter(r3, "callback");
            if (p1.E(r2.md5) == false) goto L7;
            r3.onError("params error!", r2.md5);
            m.l(WebIncrementConfig.access$getTAG$cp(), " requestIncrementConfig:params error!", new Object[0]);
            return;
        L7:
            if (f() == null) goto L9;
            u.Z(f());
        L9:
            h(r2, r3);
            if (u.O() == false) goto L12;
            u.q(f());
            return;
        L12:
            Runnable r4 = f();
            Intrinsics.e(r4);
            r4.run();
        }

        public final void l(@Nullable WebIncrementConfig r1) {
            WebIncrementConfig.access$setMConfig$cp(r1);
        }

        public final void m(@Nullable String r1) {
            WebIncrementConfig.access$setMConfigStr$cp(r1);
        }

        public final void n(@Nullable Runnable r1) {
            WebIncrementConfig.access$setMLoadConfig$cp(r1);
        }
    }

    public interface b {
        void a(@Nullable List<WebIncrementItem> r1, @NotNull String r2);

        void onError(@NotNull String r1, @Nullable String r2);
    }

    static {
        Companion = new a(null);
        CONFIG_FILE_NAME = "IncrementConfig.txt";
        TAG = "Web_Preload_WebIncrementConfig";
    }

    public WebIncrementConfig() {
        this.md5 = "";
    }

    public static final /* synthetic */ String access$getCONFIG_FILE_NAME$cp() {
        return CONFIG_FILE_NAME;
    }

    public static final /* synthetic */ WebIncrementConfig access$getMConfig$cp() {
        return mConfig;
    }

    public static final /* synthetic */ String access$getMConfigStr$cp() {
        return mConfigStr;
    }

    public static final /* synthetic */ Runnable access$getMLoadConfig$cp() {
        return mLoadConfig;
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return TAG;
    }

    public static final /* synthetic */ void access$setMConfig$cp(WebIncrementConfig r0) {
        mConfig = r0;
    }

    public static final /* synthetic */ void access$setMConfigStr$cp(String r0) {
        mConfigStr = r0;
    }

    public static final /* synthetic */ void access$setMLoadConfig$cp(Runnable r0) {
        mLoadConfig = r0;
    }

    @Nullable
    public final ArrayList<WebIncrementItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getMd5() {
        return this.md5;
    }

    public final void setItems(@Nullable ArrayList<WebIncrementItem> r1) {
        this.items = r1;
    }

    public final void setMd5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.md5 = r2;
    }

    @NotNull
    public String toString() {
        if (com.yy.base.g.f == false) goto L11;
        if (this.items == null) goto L9;
        StringBuilder r0 = new StringBuilder();
        r0.append("{md5:");
        r0.append(this.md5);
        r0.append(",items:");
        r0.append(this.items);
        r0.append('}');
    L8:
        return r0.toString();
    L9:
        r0 = new StringBuilder();
        r0.append("{md5:");
        r0.append(this.md5);
        r0.append(",items:}");
        goto L8
    L11:
        return super.toString();
    }
}
