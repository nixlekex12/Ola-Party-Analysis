package com.yy.hiyo;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.webkit.internal.l;
import com.yy.appbase.unifyconfig.config.y0;
import com.yy.base.env.h;
import com.yy.base.env.i;
import com.yy.base.env.j;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g1;
import com.yy.base.utils.n1;
import com.yy.base.utils.p1;
import com.yy.hiyo.home.base.startup.StartUpBridgeHelper;
import com.yy.hiyo.newchannellist.NewChannelListRequest;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class LiteApplication extends Application implements androidx.work.a.c {
    private static volatile boolean b;
    private static boolean c;
    private static AtomicBoolean d;
    private i a;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ boolean c;
        final /* synthetic */ LiteApplication d;

        a(LiteApplication r1, String r2, int r3, boolean r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("LiteApplication", "SharedPreference name:%s, mode:%d, isStartFinished:%d", new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c ? 1 : 0)});
        }
    }

    static {
        System.out.println("load yydccm");     // Catch: Throwable -> L4
        System.loadLibrary("yydccm");     // Catch: Throwable -> L4
        System.out.println("load yydccm success");     // Catch: Throwable -> L4
        return;
    L4:
        error = move-exception;
        error.printStackTrace();
        System.out.println("load yydccm error");
    }

    public LiteApplication() {
    }

    public static /* synthetic */ void b(Throwable r0) {
        g(r0);
    }

    public static String c(Application r0) {
        return h.c(r0);
    }

    private void d() {
        if (p1.G(g.m) == true) goto L5;
    L7:
        g.b = this;
        g.m = getPackageName();
        String r0 = c(this);
        if (p1.m(g.m, r0) == false) goto L11;
        g.d = true;
        return;
    L11:
        return;
    L5:
        if (g.b == null) goto L7;
    }

    private void e() {
        String r0 = c(this);
        if ("com.live.party".equals(r0) == false) goto L5;
        return;
    L5:
        com.yy.base.timing.b.a("startup", "initPieWebView");
        if (Build.VERSION.SDK_INT >= 28) goto L8;
        return;
    L8:
        if (c == true) goto L31;
        File r2 = getFilesDir();
        if (r2 != null) goto L12;
        return;
    L12:
        String r3 = r2.getAbsolutePath();
        if (r3 != null) goto L15;
    L28:
        Log.i("LiteApplication", "initPieWebView path = " + r3);
        return;
    L15:
        if (r3.startsWith("/mnt/expand/") == true) goto L28;
        c = true;
        if ("com.live.party".equals(r0) == true) goto L32;
        int r1 = r0.lastIndexOf(":");
        if (r1 > 0) goto L22;
    L24:
        String r4 = r0;
    L25:
        Log.i("LiteApplication", r0 + " , suf " + r4);
        if (p1.G(r4) == false) goto L33;
        l.a(r4);
        return;
    L33:
        return;
    L22:
        if (r1 >= (r0.length() - 1)) goto L24;
        r4 = r0.substring(r1 + 1);
        goto L25
    L32:
        return;
    }

    public static boolean f(Application r2) {
        if (d != null) goto L6;
        d = new AtomicBoolean(c(r2).contains("hiyoGame"));
    L6:
        return d.get();
    }

    private static /* synthetic */ void g(Throwable r1) {
        m.e("LiteApplication", r1);
    }

    @Override // androidx.work.a.c
    @NonNull
    @SuppressLint({"RestrictedApi"})
    public androidx.work.a a() {
        return new androidx.work.a.b().b(new e()).a();
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context r3) {
        if (f(this) == false) goto L7;
        com.yy.hiyo.applicationroute.c.a(r3);
        super.attachBaseContext(r3);
        return;
    L7:
        if (com.yy.base.env.l.D() == false) goto L10;
        super.attachBaseContext(r3);
        c.a(r3);
        return;
    L10:
        g.b = this;
        this.a = com.yy.hiyo.applicationroute.a.a(this);
        Log.e("loadDex", "App onCreate processnane: " + c(this));
        if (com.yy.base.utils.g.e() == true) goto L13;
    L15:
        super.attachBaseContext(com.yy.hiyo.login.base.language.a.g(r3));
        if (this.a == null) goto L25;
    L21:
        i r4 = this.a;
        if (r4 == null) goto L28;
        r4.d(this);
        return;
    L28:
        return;
    L25:
        e();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        Log.e("loadDex", "", th);
        goto L21
    L13:
        if (com.yy.hiyo.restart.a.a(r3) == false) goto L15;
        super.attachBaseContext(r3);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return super.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return super.getResources();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SharedPreferences getSharedPreferences(String r4, int r5) {
        if (com.yy.base.env.l.D() == true) goto L24;
        if (f(this) == true) goto L24;
        if (com.yy.hiyo.applicationroute.b.b(this) == false) goto L22;
        if (b == true) goto L20;
        d();
        boolean r0 = com.yy.base.env.l.F();
        d1.s(this);
        if (r0 == false) goto L14;
        j.m(this);
        com.yy.hiyo.module.performancemonitor.perfcollect.c.HO(this);
        j.h();
    L15:
        g1.a.c(this);
        if (g.f == false) goto L18;
        u.q(new a(this, r4, r5, g.o));
    L18:
        b = true;
        goto L20
    L14:
        com.yy.hiyo.module.performancemonitor.perfcollect.c.HO(this);
    L20:
        return g1.a.f(this, r4, r5, true);
    L22:
        return super.getSharedPreferences(r4, r5);
    L24:
        return super.getSharedPreferences(r4, r5);
    }

    @Override // android.app.Application
    public void onCreate() {
        if (f(this) == false) goto L7;
        super.onCreate();
        com.yy.hiyo.applicationroute.c.b(this);
        return;
    L7:
        if (com.yy.base.env.l.D() == false) goto L10;
        super.onCreate();
        c.b(this);
        return;
    L10:
        com.yy.base.timing.b.b("startup");
        d();
        Log.e("loadDex", "App onCreate processnane: " + g.n);
        if (g.d == false) goto L23;
        n1.a();
        i r0 = this.a;
        if (r0 == null) goto L16;
        r0.e(this);
    L16:
        if (y0.i() == false) goto L18;
        return;
    L18:
        if (com.yy.hiyo.applicationroute.m.b(this) == true) goto L20;
        return;
    L20:
        if (com.yy.base.env.a.e() == true) goto L35;
        NewChannelListRequest.a.i("LiteApplication.onCreate");
        return;
    L35:
        return;
    L23:
        if (com.yy.base.utils.g.e() == true) goto L25;
    L27:
        i r1 = this.a;
        if (r1 == null) goto L30;
        r1.e(this);
    L31:
        e();
        return;
    L30:
        super.onCreate();
        StartUpBridgeHelper.a.b().fbAudieNetworkWrapperInit(this);
        goto L31
    L25:
        if (com.yy.hiyo.restart.a.a(this) == false) goto L27;
        super.onCreate();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int r6) {
        if (com.yy.base.env.l.D() == false) goto L5;
        return;
    L5:
        if (f(this) == false) goto L8;
        return;
    L8:
        if (g.k > 0) goto L10;
    L13:
        super.onTrimMemory(r6);
        i r0 = this.a;
        if (r0 == null) goto L18;
        r0.a(this, r6);
        return;
    L18:
        return;
    L10:
        if ((SystemClock.uptimeMillis() - g.k) >= 60000) goto L13;
        m.w("onTrimMemory", "onTrimMemory too early, ignore, level: " + r6, new Object[0]);
    }
}
