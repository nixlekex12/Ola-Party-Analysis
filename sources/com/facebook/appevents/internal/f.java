package com.facebook.appevents.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.RestrictTo;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.n0;
import com.facebook.internal.t;
import com.facebook.internal.z0;
import com.facebook.w;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class f {

    @NotNull
    public static final f a = null;

    @NotNull
    private static final String b = null;
    private static final ScheduledExecutorService c = null;

    @Nullable
    private static volatile ScheduledFuture<?> d;

    @NotNull
    private static final Object e = null;

    @NotNull
    private static final AtomicInteger f = null;

    @Nullable
    private static volatile l g;

    @NotNull
    private static final AtomicBoolean h = null;

    @Nullable
    private static String i;
    private static long j;
    private static int k;

    @Nullable
    private static WeakReference<Activity> l;

    @Metadata
    public static final class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity r4, @Nullable Bundle r5) {
            Intrinsics.checkNotNullParameter(r4, "activity");
            n0.e.b(LoggingBehavior.APP_EVENTS, f.g(), "onActivityCreated");
            g.a();
            f.p(r4);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NotNull Activity r5) {
            Intrinsics.checkNotNullParameter(r5, "activity");
            n0.e.b(LoggingBehavior.APP_EVENTS, f.g(), "onActivityDestroyed");
            f.h(f.a, r5);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NotNull Activity r5) {
            Intrinsics.checkNotNullParameter(r5, "activity");
            n0.e.b(LoggingBehavior.APP_EVENTS, f.g(), "onActivityPaused");
            g.a();
            f.i(f.a, r5);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NotNull Activity r5) {
            Intrinsics.checkNotNullParameter(r5, "activity");
            n0.e.b(LoggingBehavior.APP_EVENTS, f.g(), "onActivityResumed");
            g.a();
            f.v(r5);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NotNull Activity r3, @NotNull Bundle r4) {
            Intrinsics.checkNotNullParameter(r3, "activity");
            Intrinsics.checkNotNullParameter(r4, "outState");
            n0.e.b(LoggingBehavior.APP_EVENTS, f.g(), "onActivitySaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NotNull Activity r4) {
            Intrinsics.checkNotNullParameter(r4, "activity");
            f.j(f.f() + 1);
            n0.e.b(LoggingBehavior.APP_EVENTS, f.g(), "onActivityStarted");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NotNull Activity r4) {
            Intrinsics.checkNotNullParameter(r4, "activity");
            n0.e.b(LoggingBehavior.APP_EVENTS, f.g(), "onActivityStopped");
            AppEventsLogger.b.g();
            f.j(f.f() - 1);
        }
    }

    static {
        a = new f();
        String r0 = f.class.getCanonicalName();
        if (r0 != null) goto L5;
        r0 = "com.facebook.appevents.internal.ActivityLifecycleTracker";
    L5:
        b = r0;
        c = com.yy.base.taskexecutor.hook.a.j("\u200bcom.facebook.appevents.internal.ActivityLifecycleTracker", "com.facebook.appevents.internal.ActivityLifecycleTracker#<clinit>");
        e = new Object();
        f = new AtomicInteger(0);
        h = new AtomicBoolean(false);
    }

    private f() {
    }

    public static /* synthetic */ void a(long r0, String r2) {
        t(r0, r2);
    }

    public static /* synthetic */ void b(long r0, String r2, Context r3) {
        w(r0, r2, r3);
    }

    public static /* synthetic */ void c() {
        q();
    }

    public static /* synthetic */ void d(boolean r0) {
        y(r0);
    }

    public static /* synthetic */ void e(long r0, String r2) {
        u(r0, r2);
    }

    public static final /* synthetic */ int f() {
        return k;
    }

    public static final /* synthetic */ String g() {
        return b;
    }

    public static final /* synthetic */ void h(f r0, Activity r1) {
        r0.r(r1);
    }

    public static final /* synthetic */ void i(f r0, Activity r1) {
        r0.s(r1);
    }

    public static final /* synthetic */ void j(int r0) {
        k = r0;
    }

    private final void k() {
        Object r0 = e;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (d == null) goto L10;
        ScheduledFuture<?> r1 = d;     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        r1.cancel(false);     // Catch: Throwable -> L13
    L10:
        d = null;     // Catch: Throwable -> L13
        Unit r2 = Unit.a;     // Catch: Throwable -> L13
        monitor-exit(r0);
    }

    @JvmStatic
    @Nullable
    public static final Activity l() {
        WeakReference<Activity> r0 = l;
        if (r0 == null) goto L8;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    L8:
        return null;
    }

    @JvmStatic
    @Nullable
    public static final UUID m() {
        if (g == null) goto L9;
        l r0 = g;
        if (r0 != null) goto L8;
        return null;
    L8:
        return r0.d();
    L9:
        return null;
    }

    private final int n() {
        FetchedAppSettingsManager r0 = FetchedAppSettingsManager.a;
        t r1 = FetchedAppSettingsManager.f(w.m());
        if (r1 != null) goto L7;
        return i.a();
    L7:
        return r1.q();
    }

    @JvmStatic
    @RestrictTo
    public static final boolean o() {
        if (k != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @JvmStatic
    public static final void p(@Nullable Activity r1) {
        c.execute(new d());
    }

    private static final void q() {
        if (g != null) goto L6;
        g = l.g.b();
        return;
    }

    private final void r(Activity r1) {
        com.facebook.appevents.codeless.e.j(r1);
    }

    private final void s(Activity r4) {
        AtomicInteger r0 = f;
        if (r0.decrementAndGet() >= 0) goto L5;
        r0.set(0);
        Log.w(b, "Unexpected activity pause without a matching activity resume. Logging data may be incorrect. Make sure you call activateApp from your Application's onCreate method");
    L5:
        k();
        final long r1 = System.currentTimeMillis();
        final String r2 = z0.u(r4);
        com.facebook.appevents.codeless.e.k(r4);
        Runnable r5 = new b(r1, r2);
        c.execute(r5);
    }

    private static final void t(final long r7, final String r9) {
        Intrinsics.checkNotNullParameter(r9, "$activityName");
        if (g != null) goto L5;
        g = new l(Long.valueOf(r7), null, null, 4, null);
    L5:
        l r0 = g;
        if (r0 == null) goto L10;
        r0.k(Long.valueOf(r7));
    L10:
        if (f.get() > 0) goto L19;
        Runnable r1 = new e(r7, r9);
        Object r2 = e;
        monitor-enter(r2);
        d = c.schedule(r1, a.n(), TimeUnit.SECONDS);     // Catch: Throwable -> L16
        Unit r3 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(r2);
    L16:
        th = move-exception;
        throw th;
    L19:
        long r4 = j;
        long r5 = 0;
        if (r4 <= 0) goto L22;
        r5 = (r7 - r4) / ((long) 1000);
    L22:
        h.e(r9, r5);
        l r8 = g;
        if (r8 == null) goto L29;
        r8.m();
        return;
    }

    private static final void u(long r7, String r9) {
        Intrinsics.checkNotNullParameter(r9, "$activityName");
        if (g != null) goto L6;
        g = new l(Long.valueOf(r7), null, null, 4, null);
    L6:
        if (f.get() > 0) goto L8;
        m r8 = m.a;
        m.e(r9, g, i);
        l.g.a();
        g = null;
    L8:
        Object r10 = e;
        monitor-enter(r10);
        d = null;     // Catch: Throwable -> L13
        Unit r11 = Unit.a;     // Catch: Throwable -> L13
        monitor-exit(r10);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final void v(@NotNull Activity r4) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        l = new WeakReference(r4);
        f.incrementAndGet();
        a.k();
        final long r0 = System.currentTimeMillis();
        j = r0;
        final String r2 = z0.u(r4);
        com.facebook.appevents.codeless.e.l(r4);
        com.facebook.appevents.aam.b.d(r4);
        com.facebook.appevents.suggestedevents.e.h(r4);
        com.facebook.appevents.iap.k.b();
        final Context r5 = r4.getApplicationContext();
        Runnable r3 = new c(r0, r2, r5);
        c.execute(r3);
    }

    private static final void w(long r10, String r12, Context r13) {
        Intrinsics.checkNotNullParameter(r12, "$activityName");
        l r0 = g;
        if (r0 != null) goto L5;
        Long r1 = null;
    L7:
        if (g != null) goto L9;
        g = new l(Long.valueOf(r10), null, null, 4, null);
        m r2 = m.a;
        String r3 = i;
        Intrinsics.checkNotNullExpressionValue(r13, "appContext");
        m.c(r12, null, r3, r13);
    L19:
        l r14 = g;
        if (r14 == null) goto L23;
        r14.k(Long.valueOf(r10));
    L23:
        l r11 = g;
        if (r11 == null) goto L28;
        r11.m();
        return;
    L28:
        return;
    L9:
        if (r1 == null) goto L19;
        long r4 = r10 - r1.longValue();
        if (r4 <= (a.n() * 1000)) goto L14;
        m r5 = m.a;
        m.e(r12, g, i);
        String r6 = i;
        Intrinsics.checkNotNullExpressionValue(r13, "appContext");
        m.c(r12, null, r6, r13);
        g = new l(Long.valueOf(r10), null, null, 4, null);
        goto L19
    L14:
        if (r4 <= 1000) goto L19;
        l r15 = g;
        if (r15 == null) goto L19;
        r15.h();
        goto L19
    L5:
        r1 = r0.e();
        goto L7
    }

    @JvmStatic
    public static final void x(@NotNull Application r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, "application");
        if (h.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        FeatureManager r0 = FeatureManager.a;
        FeatureManager.a(FeatureManager.Feature.CodelessEvents, new com.facebook.appevents.internal.a());
        i = r4;
        r3.registerActivityLifecycleCallbacks(new a());
    }

    private static final void y(boolean r0) {
        if (r0 == false) goto L4;
        com.facebook.appevents.codeless.e.f();
        return;
    L4:
        com.facebook.appevents.codeless.e.e();
    }
}
