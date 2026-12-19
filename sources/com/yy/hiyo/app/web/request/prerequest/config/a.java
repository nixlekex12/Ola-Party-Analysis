package com.yy.hiyo.app.web.request.prerequest.config;

import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespOriginJsonParseCallback;
import com.yy.appbase.http.f;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final C1066a d = null;

    @Nullable
    private Runnable a;

    @Nullable
    private PreRequestConfig b;
    private boolean c;

    /* JADX INFO: renamed from: com.yy.hiyo.app.web.request.prerequest.config.a$a, reason: collision with other inner class name */
    public static final class C1066a {
        private C1066a() {
        }

        public /* synthetic */ C1066a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends u.i {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.app.web.request.prerequest.config.a$b$a, reason: collision with other inner class name */
        public static final class C1067a implements INetRespOriginJsonParseCallback<PreRequestConfig> {
            final /* synthetic */ a a;

            C1067a(a r1) {
                this.a = r1;
            }

            public static /* synthetic */ void a(a r0, String r1) {
                b(r0, r1);
            }

            private static final void b(a r1, String r2) {
                Intrinsics.checkNotNullParameter(r1, "this$0");
                Intrinsics.e(r2);
                a.c(r1, r2);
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
            public void onError(@NotNull g<?> r3, @NotNull Exception r4, int r5) {
                Intrinsics.checkNotNullParameter(r3, "call");
                Intrinsics.checkNotNullParameter(r4, "e");
                m.e("WebRequest_PreRequestConfigService", r4);
                int r6 = 5;
                if (a.a(this.a) == null) goto L7;
                PreRequestConfig r7 = a.a(this.a);
                Intrinsics.e(r7);
                if (r7.getRefreshTime() <= 5) goto L7;
                PreRequestConfig r8 = a.a(this.a);
                Intrinsics.e(r8);
                r6 = r8.getRefreshTime();
            L7:
                this.a.d(((long) (r6 * 60)) * 1000);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onResponse(@Nullable final String r5, @NotNull BaseResponseBean<PreRequestConfig> r6, int r7) {
                Intrinsics.checkNotNullParameter(r6, "res");
                if (com.yy.base.utils.g.e() == false) goto L5;
                m.l("WebRequest_PreRequestConfigService", " config = " + r5 + "  res.data = " + r6.data, new Object[0]);
            L10:
                PreRequestConfig r8 = r6.data;
                if (r8 == null) goto L17;
                Intrinsics.e(r8);
                if (r8.getStatus() == 1) goto L17;
                a.b(this.a, r6.data);
                final a r9 = this.a;
                u.q(new com.yy.hiyo.app.web.request.prerequest.config.b(r9, r5));
                return;
            L17:
                int r10 = 5;
                if (a.a(this.a) == null) goto L22;
                PreRequestConfig r11 = a.a(this.a);
                Intrinsics.e(r11);
                if (r11.getRefreshTime() <= 5) goto L22;
                PreRequestConfig r12 = a.a(this.a);
                Intrinsics.e(r12);
                r10 = r12.getRefreshTime();
            L22:
                this.a.d(((long) (r10 * 60)) * 1000);
                return;
            L5:
                Object[] r13 = new Object[1];
                if (r5 == null) goto L8;
                int r3 = r5.length();
            L9:
                r13[0] = Integer.valueOf(r3);
                m.l("WebRequest_PreRequestConfigService", " config length:%d", r13);
                goto L10
            L8:
                r3 = 0;
                goto L9
            }
        }

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap r0 = new HashMap();
            r0.put("platform", "android");
            String r1 = CommonHttpHeader.getHagoAppVer();
            Intrinsics.checkNotNullExpressionValue(r1, "getHagoAppVer()");
            r0.put("appVersion", r1);
            r0.put("uid", String.valueOf(com.yy.appbase.account.b.n()));
            String r2 = com.yy.appbase.account.b.w();
            Intrinsics.checkNotNullExpressionValue(r2, "registerCountry()");
            r0.put("region", r2);
            this.a.i();
            if (a.a(this.a) == null) goto L7;
            PreRequestConfig r3 = a.a(this.a);
            Intrinsics.e(r3);
            if (p1.G(r3.getMd5()) == false) goto L7;
            PreRequestConfig r4 = a.a(this.a);
            Intrinsics.e(r4);
            r0.put("md5", r4.getMd5());
        L7:
            HttpUtil.httpReq(UriProvider.I0, r0, 1, new C1067a(this.a));
        }
    }

    public static final class c extends com.google.gson.reflect.a<PreRequestConfig> {
        c() {
        }
    }

    static {
        d = new C1066a(null);
    }

    public a() {
    }

    public static final /* synthetic */ PreRequestConfig a(a r0) {
        return r0.b;
    }

    public static final /* synthetic */ void b(a r0, PreRequestConfig r1) {
        r0.g(r1);
    }

    public static final /* synthetic */ void c(a r0, String r1) {
        r0.j(r1);
    }

    private final synchronized String f() {
        monitor-enter(this);
        File r1 = new File(com.yy.base.utils.filestorage.b.l().i("webview"), "web_prerequest_config.txt");     // Catch: Throwable -> L11
        String r0 = "";
        if (r1.exists() == true) goto L15;
    L9:
        monitor-exit(this);
        return r0;
    L15:
        byte[] r2 = w1.G(r1);     // Catch: IOException -> L7 Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r2, "getBytesFromFile(configFile)");     // Catch: IOException -> L7 Throwable -> L11
        r0 = new String(r2, kotlin.text.b.b);     // Catch: IOException -> L7 Throwable -> L11
        goto L9
    L7:
        e = move-exception;
        m.e("WebRequest_PreRequestConfigService", e);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    private final synchronized void g(PreRequestConfig r6) {
        monitor-enter(this);
    L24:
        th = move-exception;
        throw th;
    L4:
        if (com.yy.base.utils.g.e() == false) goto L6;
        m.l("WebRequest_PreRequestConfigService", " handleConfigUpdate：%s", new Object[]{r6});     // Catch: Throwable -> L24
    L11:
        if (r6 == null) goto L17;
        int r1 = 5;
        if (r6.getRefreshTime() <= 5) goto L15;
        r1 = r6.getRefreshTime();     // Catch: Throwable -> L24
    L15:
        d(((long) (r1 * 60)) * 1000);     // Catch: Throwable -> L24
    L21:
        this.b = r6;     // Catch: Throwable -> L24
        monitor-exit(this);
        return;
    L17:
        if (this.b == null) goto L21;
        Runnable r0 = this.a;     // Catch: Throwable -> L24
        if (r0 == null) goto L21;
        u.Z(r0);     // Catch: Throwable -> L24
        goto L21
    L6:
        Object[] r2 = new Object[1];     // Catch: Throwable -> L24
        if (r6 == null) goto L9;
        String r4 = r6.getMd5();     // Catch: Throwable -> L24
    L10:
        r2[0] = r4;     // Catch: Throwable -> L24
        m.l("WebRequest_PreRequestConfigService", " handleConfigUpdate：%s", r2);     // Catch: Throwable -> L24
        goto L11
    L9:
        r4 = null;
        goto L10
    }

    private final synchronized void j(String r6) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (p1.E(r6) == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (com.yy.base.utils.g.e() == false) goto L10;
        m.l("WebRequest_PreRequestConfigService", " saveConfig:%s", new Object[]{r6});     // Catch: Throwable -> L18
    L11:
        File r1 = new File(com.yy.base.utils.filestorage.b.l().i("webview"), "web_prerequest_config.txt");     // Catch: Throwable -> L18
        byte[] r7 = r6.getBytes(kotlin.text.b.b);     // Catch: IOException -> L14 Throwable -> L18
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).getBytes(charset)");     // Catch: IOException -> L14 Throwable -> L18
        w1.R0(r1, r7, false);     // Catch: IOException -> L14 Throwable -> L18
    L16:
        monitor-exit(this);
        return;
    L14:
        e = move-exception;
        m.e("WebRequest_PreRequestConfigService", e);     // Catch: Throwable -> L18
        goto L16
    L10:
        m.l("WebRequest_PreRequestConfigService", " saveConfig str length:%d", new Object[]{Integer.valueOf(r6.length())});     // Catch: Throwable -> L18
        goto L11
    }

    public final void d(long r2) {
        Runnable r0 = this.a;
        if (r0 != null) goto L5;
        this.a = new b(this);
    L6:
        u.r(this.a, r2);
        return;
    L5:
        u.Z(r0);
        goto L6
    }

    @Nullable
    public final synchronized List<PreFetchItem> e(@NotNull String r9) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.URL);     // Catch: Throwable -> L45
        if (p1.E(r9) == false) goto L6;
    L42:
        m.l("WebRequest_PreRequestConfigService", "findPreFetchRequestsByUrl return null, url:%s!", new Object[]{r9});     // Catch: Throwable -> L45
        monitor-exit(this);
        return null;
    L6:
        if (h() == false) goto L42;
        com.yy.hiyo.app.web.util.a r0 = com.yy.hiyo.app.web.util.b.a.a(r9);     // Catch: Throwable -> L45
        if (r0 != null) goto L13;
        monitor-exit(this);
        return null;
    L13:
        if (r0.a() != null) goto L15;
    L39:
        m.l("WebRequest_PreRequestConfigService", "findPreFetchRequestsByUrl project null, url:%s!", new Object[]{r9});     // Catch: Throwable -> L45
        monitor-exit(this);
        return null;
    L15:
        if (r0.b() == null) goto L39;
        m.l("WebRequest_PreRequestConfigService", "findPreFetchRequestsByUrl project:%s, path:%s, url:%s!", new Object[]{r0.a(), r0.b(), r9});     // Catch: Throwable -> L45
        i();     // Catch: Throwable -> L45
        ArrayList r10 = new ArrayList();     // Catch: Throwable -> L45
        PreRequestConfig r1 = this.b;     // Catch: Throwable -> L45
        Intrinsics.e(r1);     // Catch: Throwable -> L45
        List<PreRequestConfigItem> r2 = r1.getProjects();     // Catch: Throwable -> L45
        Intrinsics.e(r2);     // Catch: Throwable -> L45
        Iterator<PreRequestConfigItem> r3 = r2.iterator();     // Catch: Throwable -> L45
    L19:
        if (r3.hasNext() == false) goto L37;
        PreRequestConfigItem r4 = r3.next();     // Catch: Throwable -> L45
        if (r4 == null) goto L23;
        String r5 = r4.getName();     // Catch: Throwable -> L45
    L24:
        if (r5 == null) goto L19;
        if (Intrinsics.c(r4.getName(), r0.a()) == false) goto L19;
        if (r4.getPrefetch() == null) goto L19;
        List<PreFetchItem> r6 = r4.getPrefetch();     // Catch: Throwable -> L45
        Intrinsics.e(r6);     // Catch: Throwable -> L45
        Iterator<PreFetchItem> r7 = r6.iterator();     // Catch: Throwable -> L45
    L32:
        if (r7.hasNext() == false) goto L19;
        PreFetchItem r8 = r7.next();     // Catch: Throwable -> L45
        if (Intrinsics.c(r8.getPath(), r0.b()) == false) goto L32;
        r10.add(r8);     // Catch: Throwable -> L45
        goto L32
    L23:
        r5 = null;
        goto L24
    L37:
        monitor-exit(this);
        return r10;
    L45:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean h() {
        monitor-enter(this);
        PreRequestConfig r0 = this.b;     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        Intrinsics.e(r0);     // Catch: Throwable -> L11
        if (r0.isConfigValid() == false) goto L8;
        boolean r1 = true;
    L9:
        monitor-exit(this);
        return r1;
    L8:
        r1 = false;
    L11:
        th = move-exception;
        throw th;
    }

    public final synchronized void i() {
        monitor-enter(this);
    L25:
        th = move-exception;
        m.e("WebRequest_PreRequestConfigService", th);     // Catch: Throwable -> L29
    L27:
        monitor-exit(this);
        return;
    L29:
        th = move-exception;
        throw th;
    L4:
        if (this.c == true) goto L27;
        String r0 = f();     // Catch: Throwable -> L25
        boolean r3 = false;
        if (p1.G(r0) == false) goto L22;
        Type r1 = new c().getType();     // Catch: Throwable -> L25
        Intrinsics.e(r0);     // Catch: Throwable -> L25
        PreRequestConfig r2 = (PreRequestConfig) com.yy.base.utils.json.a.k(r0, r1);     // Catch: Throwable -> L25
        if (com.yy.base.utils.g.e() == false) goto L10;
        m.l("WebRequest_PreRequestConfigService", " loadConfigFromFile:%s", new Object[]{r2});     // Catch: Throwable -> L25
    L11:
        if (r2 == null) goto L18;
        List<PreRequestConfigItem> r4 = r2.getProjects();     // Catch: Throwable -> L25
        if (r4 == null) goto L18;
        if (r4.isEmpty() == true) goto L17;
        r3 = true;
    L17:
        Boolean r5 = Boolean.valueOf(r3);     // Catch: Throwable -> L25
    L19:
        Intrinsics.e(r5);     // Catch: Throwable -> L25
        if (r5.booleanValue() == false) goto L23;
        this.b = r2;     // Catch: Throwable -> L25
    L23:
        this.c = true;     // Catch: Throwable -> L25
    L18:
        r5 = null;
        goto L19
    L10:
        m.l("WebRequest_PreRequestConfigService", " loadConfigFromFile str length:%d", new Object[]{Integer.valueOf(r0.length())});     // Catch: Throwable -> L25
        goto L11
    L22:
        m.l("WebRequest_PreRequestConfigService", " loadConfigFromFile empty!", new Object[0]);     // Catch: Throwable -> L25
        goto L23
    }
}
