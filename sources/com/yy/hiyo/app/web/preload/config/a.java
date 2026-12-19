package com.yy.hiyo.app.web.preload.config;

import android.text.TextUtils;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespOriginJsonParseCallback;
import com.yy.appbase.http.f;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiyo.app.web.preload.config.download.WebIncrementConfig;
import com.yy.hiyo.app.web.preload.config.download.WebIncrementItem;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static int i = -1;
    private d a;
    private Runnable b;
    private PreloadConfig c;
    private List<WebIncrementItem> d;
    private String e;
    private volatile String f;
    private String g;
    private boolean h;

    /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.config.a$a, reason: collision with other inner class name */
    class C1053a extends u.i {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.config.a$a$a, reason: collision with other inner class name */
        class C1054a extends com.google.gson.reflect.a<PreloadConfig> {
            final /* synthetic */ C1053a a;

            C1054a(C1053a r1) {
                this.a = r1;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.config.a$a$b */
        class b implements INetRespOriginJsonParseCallback<PreloadConfig> {
            final /* synthetic */ C1053a a;

            b(C1053a r1) {
                this.a = r1;
            }

            public static /* synthetic */ void a(b r0, String r1) {
                r0.b(r1);
            }

            private /* synthetic */ void b(String r2) {
                a.m(this.a.a, r2);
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
            public void onError(g r1, Exception r2, int r3) {
                m.e("Web_Preload_ConfigManager", r2);
                int r4 = 5;
                if (a.a(this.a.a) != null) goto L5;
            L7:
                this.a.a.z((r4 * 60) * 1000);
                if (a.i(this.a.a) != null) goto L10;
                return;
            L10:
                if (a.a(this.a.a) != null) goto L12;
                return;
            L12:
                if (a.a(this.a.a).projects != null) goto L14;
                return;
            L14:
                if (a.a(this.a.a).projects.size() > 0) goto L16;
                return;
            L16:
                if (p1.E(a.j(this.a.a)) == false) goto L23;
                a.k(this.a.a);
                return;
            L23:
                return;
            L5:
                if (a.a(this.a.a).refreshTime <= 5) goto L7;
                r4 = a.a(this.a.a).refreshTime;
                goto L7
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onResponse(final String r5, BaseResponseBean<PreloadConfig> r6, int r7) {
                if (com.yy.base.g.f == false) goto L5;
                m.l("Web_Preload_ConfigManager", " config = " + r5 + "  res.data = " + r6.data, new Object[0]);
            L10:
                PreloadConfig r8 = r6.data;
                if (r8 == null) goto L18;
                if (r8.status == 1) goto L18;
                a.f(this.a.a, r5);
                a.l(this.a.a, r6.data);
                u.q(new com.yy.hiyo.app.web.preload.config.b(this, r5));
                return;
            L18:
                if (a.i(this.a.a) != null) goto L20;
            L28:
                int r9 = 5;
                if (a.a(this.a.a) != null) goto L31;
            L33:
                this.a.a.z((r9 * 60) * 1000);
                return;
            L31:
                if (a.a(this.a.a).refreshTime <= 5) goto L33;
                r9 = a.a(this.a.a).refreshTime;
                goto L33
            L20:
                if (a.a(this.a.a) == null) goto L28;
                if (a.a(this.a.a).projects == null) goto L28;
                if (a.a(this.a.a).projects.size() <= 0) goto L28;
                if (p1.E(a.j(this.a.a)) == false) goto L28;
                a.k(this.a.a);
                goto L28
            L5:
                Object[] r10 = new Object[1];
                if (r5 == null) goto L8;
                int r3 = r5.length();
            L9:
                r10[0] = Integer.valueOf(r3);
                m.l("Web_Preload_ConfigManager", " config length:%d", r10);
                goto L10
            L8:
                r3 = 0;
                goto L9
            }
        }

        C1053a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap r0 = new HashMap();
            r0.put("platform", "android");     // Catch: Throwable -> L23
            r0.put("appVersion", CommonHttpHeader.getHagoAppVer());     // Catch: Throwable -> L23
            r0.put("uid", String.valueOf(com.yy.appbase.account.b.n()));     // Catch: Throwable -> L23
            r0.put("region", com.yy.appbase.account.b.w());     // Catch: Throwable -> L23
            r0.put("app", "olaparty");     // Catch: Throwable -> L23
            if (a.a(this.a) != null) goto L18;
            if (a.c(this.a) != null) goto L9;
            a r1 = this.a;     // Catch: Throwable -> L23
            a.f(r1, a.g(r1));     // Catch: Throwable -> L23
        L9:
            if (p1.G(a.c(this.a)) == false) goto L18;
            Type r2 = new C1054a(this).getType();     // Catch: Throwable -> L23
            PreloadConfig r3 = (PreloadConfig) com.yy.base.utils.json.a.k(a.c(this.a), r2);     // Catch: Throwable -> L23
            if (r3 == null) goto L18;
            List<ProjectConfigItem> r4 = r3.projects;     // Catch: Throwable -> L23
            if (r4 == null) goto L18;
            if (r4.size() <= 0) goto L18;
            a.b(this.a, r3);     // Catch: Throwable -> L23
        L18:
            if (a.a(this.a) != null) goto L20;
        L25:
            a.h(this.a);
            HttpUtil.httpReq(UriProvider.G0, r0, 1, new b(this));
            return;
        L20:
            if (p1.G(a.a(this.a).md5) == false) goto L25;
            r0.put("md5", a.a(this.a).md5);     // Catch: Throwable -> L23
        L23:
            th = move-exception;
            m.e("Web_Preload_ConfigManager", th);
            goto L25
        }
    }

    class b implements WebIncrementConfig.b {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.app.web.preload.config.download.WebIncrementConfig.b
        public void a(@Nullable List<WebIncrementItem> r3, @NotNull String r4) {
            if (a.a(this.a) != null) goto L9;
            if (a.i(this.a) == null) goto L27;
            a.i(this.a).t6(a.a(this.a));
            return;
        L27:
            return;
        L9:
            if (p1.k(a.a(this.a).md5, r4) == false) goto L12;
            a.o(this.a, r3);
        L12:
            if (com.yy.base.g.f == false) goto L18;
            Object[] r5 = new Object[1];
            if (a.n(this.a) == null) goto L16;
            String r6 = a.n(this.a).toString();
        L17:
            r5[0] = r6;
            m.l("Web_Preload_ConfigManager", "onConfigUpdated, request IncrementConfig success:%s!", r5);
        L24:
            if (a.i(this.a) == null) goto L28;
            a.i(this.a).t6(a.a(this.a));
            return;
        L28:
            return;
        L16:
            r6 = "";
            goto L17
        L18:
            Object[] r7 = new Object[1];
            if (a.n(this.a) == null) goto L21;
            int r8 = a.n(this.a).size();
        L22:
            r7[0] = Integer.valueOf(r8);
            m.l("Web_Preload_ConfigManager", "onConfigUpdated, request IncrementConfig success:%d!", r7);
            goto L24
        L21:
            r8 = 0;
            goto L22
        }

        @Override // com.yy.hiyo.app.web.preload.config.download.WebIncrementConfig.b
        public void onError(@NotNull String r2, @Nullable String r3) {
            m.l("Web_Preload_ConfigManager", "onConfigUpdated, request IncrementConfig error:%s!", new Object[]{r2});
            if (a.i(this.a) == null) goto L6;
            a.i(this.a).t6(a.a(this.a));
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.i(this.a) != null) goto L5;
            return;
        L5:
            if (a.d(this.a) == true) goto L9;
            a.e(this.a, true);
            a.i(this.a).dG();
            return;
        }
    }

    public interface d {
        void dG();

        void t6(PreloadConfig r1);
    }

    static {
    }

    public a(d r2) {
        this.g = "";
        this.a = r2;
    }

    private void A() {
        if (this.h == true) goto L6;
        u.W(new c(this));
        return;
    }

    private void B() {
        m.l("Web_Preload_ConfigManager", "onConfigUpdated!", new Object[0]);
        PreloadConfig r1 = this.c;
        if (r1 == null) goto L5;
        String r2 = r1.md5;
    L6:
        this.g = r2;
        if (t() == true) goto L11;
        d r0 = this.a;
        if (r0 == null) goto L13;
        r0.t6(this.c);
        return;
    L13:
        return;
    L11:
        m.l("Web_Preload_ConfigManager", "onConfigUpdated, request IncrementConfig!", new Object[0]);
        WebIncrementConfig.Companion.j(this.c, new b(this));
        return;
    L5:
        r2 = "";
        goto L6
    }

    private synchronized void C(String r5) {
        monitor-enter(this);
        com.yy.base.utils.filestorage.b r0 = com.yy.base.utils.filestorage.b.l();     // Catch: Throwable -> L14
        if (com.yy.base.g.f == true) goto L6;
        boolean r1 = true;
    L7:
        File r2 = new File(r0.d(r1, "webview"), "config.txt");     // Catch: Throwable -> L14
        w1.R0(r2, r5.getBytes(), false);     // Catch: IOException -> L10 Throwable -> L14
    L12:
        monitor-exit(this);
        return;
    L10:
        e = move-exception;
        m.e("Web_Preload_ConfigManager", e);     // Catch: Throwable -> L14
        goto L12
    L6:
        r1 = false;
    L14:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ PreloadConfig a(a r0) {
        return r0.c;
    }

    static /* synthetic */ PreloadConfig b(a r0, PreloadConfig r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ String c(a r0) {
        return r0.f;
    }

    static /* synthetic */ boolean d(a r0) {
        return r0.h;
    }

    static /* synthetic */ boolean e(a r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ String f(a r0, String r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ String g(a r0) {
        return r0.r();
    }

    static /* synthetic */ void h(a r0) {
        r0.A();
    }

    static /* synthetic */ d i(a r0) {
        return r0.a;
    }

    static /* synthetic */ String j(a r0) {
        return r0.g;
    }

    static /* synthetic */ void k(a r0) {
        r0.B();
    }

    static /* synthetic */ void l(a r0, PreloadConfig r1) {
        r0.u(r1);
    }

    static /* synthetic */ void m(a r0, String r1) {
        r0.C(r1);
    }

    static /* synthetic */ List n(a r0) {
        return r0.d;
    }

    static /* synthetic */ List o(a r0, List r1) {
        r0.d = r1;
        return r1;
    }

    private synchronized String r() {
        monitor-enter(this);
        com.yy.base.utils.filestorage.b r0 = com.yy.base.utils.filestorage.b.l();     // Catch: Throwable -> L15
        if (com.yy.base.g.f == true) goto L6;
        boolean r1 = true;
    L7:
        File r2 = new File(r0.d(r1, "webview"), "config.txt");     // Catch: Throwable -> L15
        String r3 = "";
        if (r2.exists() == true) goto L19;
    L13:
        monitor-exit(this);
        return r3;
    L19:
        r3 = new String(w1.G(r2));     // Catch: IOException -> L11 Throwable -> L15
        goto L13
    L11:
        e = move-exception;
        m.e("Web_Preload_ConfigManager", e);     // Catch: Throwable -> L15
        goto L13
    L6:
        r1 = false;
    L15:
        th = move-exception;
        throw th;
    }

    public static boolean t() {
        int r0 = i;
        if (r0 == (-1)) goto L7;
        if (r0 != 1) goto L11;
        return true;
    L11:
        return false;
    L7:
        boolean r1 = d1.g("webincremental", com.yy.base.g.f);
        i = r1 ? 1 : 0;
        if (r1 != true) goto L12;
        return true;
    L12:
        return false;
    }

    private synchronized void u(PreloadConfig r4) {
        monitor-enter(this);
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L29
        r1.append(" handleConfigUpdate");     // Catch: Throwable -> L29
        if (r4 != null) goto L6;
        String r2 = " null";
    L7:
        r1.append(r2);     // Catch: Throwable -> L29
        m.l("Web_Preload_ConfigManager", r1.toString(), new Object[0]);     // Catch: Throwable -> L29
        if (r4 == null) goto L15;
        int r0 = r4.refreshTime;     // Catch: Throwable -> L29
        if (r0 > 5) goto L13;
        r0 = 5;
    L13:
        z((r0 * 60) * 1000);     // Catch: Throwable -> L29
    L19:
        this.c = r4;     // Catch: Throwable -> L29
        if (r4 != null) goto L22;
    L25:
        this.e = null;     // Catch: Throwable -> L29
        this.d = null;     // Catch: Throwable -> L29
    L26:
        B();     // Catch: Throwable -> L29
        monitor-exit(this);
        return;
    L22:
        if (r4.projects == null) goto L25;
        if (p1.k(r4.md5, this.e) == true) goto L26;
    L15:
        if (this.c == null) goto L19;
        Runnable r3 = this.b;     // Catch: Throwable -> L29
        if (r3 == null) goto L19;
        u.Z(r3);     // Catch: Throwable -> L29
        goto L19
    L6:
        r2 = "";
    L29:
        th = move-exception;
        throw th;
    }

    public void D() {
        Runnable r0 = this.b;
        if (r0 == null) goto L6;
        u.Z(r0);
        return;
    }

    public synchronized ProjectConfigItem p(String r5) {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (x() == true) goto L8;
        monitor-exit(this);
        return null;
    L8:
        Iterator<ProjectConfigItem> r0 = this.c.projects.iterator();     // Catch: Throwable -> L19
    L10:
        if (r0.hasNext() == false) goto L17;
        ProjectConfigItem r2 = r0.next();     // Catch: Throwable -> L19
        if (r2 == null) goto L10;
        if (p1.k(r5, r2.name) == false) goto L10;
        monitor-exit(this);
        return r2;
    L17:
        monitor-exit(this);
        return null;
    }

    public synchronized ProjectConfigItem q(String r5) {
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L4:
        if (p1.E(r5) == false) goto L6;
    L21:
        monitor-exit(this);
        return null;
    L6:
        if (x() == false) goto L21;
        Iterator<ProjectConfigItem> r0 = this.c.projects.iterator();     // Catch: Throwable -> L23
    L10:
        if (r0.hasNext() == false) goto L19;
        ProjectConfigItem r2 = r0.next();     // Catch: Throwable -> L23
        if (r2 == null) goto L10;
        if (p1.G(r2.webUrl) == false) goto L10;
        if (r5.startsWith(r2.webUrl) == false) goto L10;
        monitor-exit(this);
        return r2;
    L19:
        monitor-exit(this);
        return null;
    }

    public WebIncrementItem s(ProjectConfigItem r6) {
        if (r6 != null) goto L5;
    L36:
        return null;
    L5:
        if (p1.E(r6.name) == true) goto L36;
        if (p1.E(r6.zipMd5) == true) goto L36;
        List<WebIncrementItem> r1 = this.d;
        if (r1 == null) goto L36;
        if (r1.size() <= 0) goto L36;
        Iterator<WebIncrementItem> r2 = r1.iterator();
    L16:
        if (r2.hasNext() == false) goto L36;
        WebIncrementItem r3 = r2.next();
        if (r3 == null) goto L16;
        if (p1.k(r3.getName(), r6.name) == false) goto L16;
        if (p1.k(r3.getZipMd5(), r6.zipMd5) == false) goto L16;
        if (p1.k(r3.getZipMd5(), r3.getPatchMd5()) == true) goto L16;
        if (p1.k(r3.getZipMd5(), r3.getOldZipMd5()) == true) goto L16;
        if (p1.E(r3.getPatchMd5()) == true) goto L16;
        if (p1.E(r3.getPatchUrl()) == true) goto L16;
        return r3;
    }

    public boolean v() {
        return this.h;
    }

    public boolean w() {
        PreloadConfig r0 = this.c;
        if (r0 == null) goto L10;
        List<ProjectConfigItem> r1 = r0.projects;
        if (r1 == null) goto L10;
        if (r1.size() == 0) goto L10;
        return false;
    L10:
        return true;
    }

    public synchronized boolean x() {
        monitor-enter(this);
        PreloadConfig r0 = this.c;     // Catch: Throwable -> L14
        if (r0 == null) goto L13;
        List<ProjectConfigItem> r1 = r0.projects;     // Catch: Throwable -> L14
        if (r1 == null) goto L13;
        if (r1.size() <= 0) goto L13;
        boolean r2 = true;
    L11:
        monitor-exit(this);
        return r2;
    L13:
        r2 = false;
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized ProjectConfigItem y(String r6) {
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L5:
        if (x() == true) goto L8;
        monitor-exit(this);
        return null;
    L8:
        Iterator<ProjectConfigItem> r0 = this.c.projects.iterator();     // Catch: Throwable -> L23
    L10:
        if (r0.hasNext() == false) goto L21;
        ProjectConfigItem r2 = r0.next();     // Catch: Throwable -> L23
        if (r2 == null) goto L10;
        if (r2.type != 1) goto L10;
        if (TextUtils.isEmpty(r2.webUrl) == true) goto L10;
        if (r6.startsWith(r2.webUrl) == false) goto L10;
        monitor-exit(this);
        return r2;
    L21:
        monitor-exit(this);
        return null;
    }

    public void z(long r2) {
        Runnable r0 = this.b;
        if (r0 != null) goto L5;
        this.b = new C1053a(this);
    L6:
        u.r(this.b, r2);
        return;
    L5:
        u.Z(r0);
        goto L6
    }
}
