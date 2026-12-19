package com.yy.base.application;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.SystemClock;
import androidx.webkit.internal.l;
import com.yy.base.g;
import com.yy.base.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseApplication extends Application {
    protected a a;
    private final String b;

    public BaseApplication() {
        this.b = getClass().getSimpleName();
    }

    private final void a() {
        if (Build.VERSION.SDK_INT < 28) goto L13;
        String r0 = h.f(this);
        Intrinsics.checkNotNullExpressionValue(r0, "getProcessName(this)");
        if (Intrinsics.c(getPackageName(), r0) == true) goto L16;
        l.a(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.c(this.b, "configWebViewCacheDirWithAndroidP error", new Object[]{th});
        return;
    L12:
        throw th;
    L16:
        return;
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "base");
        super.attachBaseContext(r3);
        d(b());
        c().a(r3, this);
        com.yy.base.a.l(this.b, "attachBaseContext", new Object[0]);
    }

    @NotNull
    protected abstract a b();

    @NotNull
    protected final a c() {
        a r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("proxy");
        return null;
    }

    protected final void d(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration r3) {
        Intrinsics.checkNotNullParameter(r3, "newConfig");
        super.onConfigurationChanged(r3);
        c().onConfigurationChanged(r3);
        com.yy.base.a.l(this.b, "onConfigurationChanged", new Object[0]);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        g.b = this;
        g.n = h.f(this);
        g.k = SystemClock.uptimeMillis();
        g.j = true;
        c().onCreate();
        a();
        g.l = SystemClock.uptimeMillis();
        com.yy.base.a.l(this.b, "onCreate", new Object[0]);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int r3) {
        super.onTrimMemory(r3);
        c().onTrimMemory(r3);
        com.yy.base.a.l(this.b, "onTrimMemory", new Object[0]);
    }
}
