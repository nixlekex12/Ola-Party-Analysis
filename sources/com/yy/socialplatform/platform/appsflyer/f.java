package com.yy.socialplatform.platform.appsflyer;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerLib;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f {

    @NotNull
    public static final f a = null;
    private static boolean b;
    private static boolean c;

    @Nullable
    private static String d;

    @Nullable
    private static WeakReference<Application> e;

    @Nullable
    private static a f;
    private static boolean g;
    private static volatile boolean h;

    @Nullable
    private static WeakReference<Activity> i;

    public interface a {
        void a();

        void b(@Nullable Map<String, String> r1);

        void c(@Nullable Map<String, ? extends Object> r1);
    }

    public static final class b implements ServiceConnection {
        b() {
        }

        public static /* synthetic */ void a(com.uodis.opendevice.aidl.a r0) {
            b(r0);
        }

        private static final void b(com.uodis.opendevice.aidl.a r4) {
            boolean r0 = false;
            String r5 = r4.getOaid();     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r5, "oaidService.oaid");     // Catch: Exception -> L5
        L8:
            if (r5.length() <= 0) goto L10;
            r0 = true;
        L10:
            if (r0 == false) goto L12;
            AppsFlyerLib.getInstance().setOaidData(r5);
        L12:
            f.e(f.a);
            return;
        L5:
            e = move-exception;
            m.c("AppsFlyerManager", "collectOAID error", e, new Object[0]);
            r5 = "";
            goto L8
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(@Nullable ComponentName r3, @Nullable IBinder r4) {
            StringBuilder r0 = new StringBuilder();
            r0.append("onServiceConnected name: ");
            if (r3 == null) goto L5;
            String r5 = r3.getClassName();
        L6:
            r0.append(r5);
            m.b("AppsFlyerManager", r0.toString(), new Object[0]);
            final com.uodis.opendevice.aidl.a r6 = com.uodis.opendevice.aidl.a.AbstractBinderC0665a.Z(r4);
            u.q(new g(r6));
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(@Nullable ComponentName r3) {
            StringBuilder r0 = new StringBuilder();
            r0.append("onServiceDisconnected name: ");
            if (r3 == null) goto L5;
            String r4 = r3.getClassName();
        L6:
            r0.append(r4);
            m.b("AppsFlyerManager", r0.toString(), new Object[0]);
            return;
        L5:
            r4 = null;
            goto L6
        }
    }

    public static final class c implements AppsFlyerConversionListener {
        c() {
        }

        @Override // com.appsflyer.AppsFlyerConversionListener
        public void onAppOpenAttribution(@Nullable Map<String, String> r4) {
            m.m("AppsFlyerManager", "onAppOpenAttribution: " + r4, new Object[0]);
            a r0 = f.d();
            if (r0 == null) goto L6;
            r0.b(r4);
            return;
        }

        @Override // com.appsflyer.AppsFlyerConversionListener
        public void onAttributionFailure(@Nullable String r3) {
            m.d("AppsFlyerManager", "onAttributionFailure error: " + r3, new Object[0]);
        }

        @Override // com.appsflyer.AppsFlyerConversionListener
        public void onConversionDataFail(@Nullable String r3) {
            m.d("AppsFlyerManager", "onConversionDataFail error: " + r3, new Object[0]);
        }

        @Override // com.appsflyer.AppsFlyerConversionListener
        public void onConversionDataSuccess(@Nullable Map<String, Object> r4) {
            m.m("AppsFlyerManager", "onConversionDataSuccess: " + r4, new Object[0]);
            a r0 = f.d();
            if (r0 == null) goto L6;
            r0.c(r4);
            return;
        }
    }

    static {
        a = new f();
        g = true;
    }

    private f() {
    }

    public static /* synthetic */ void a(f r0, String r1, String r2, Application r3, a r4) {
        i(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void b(f r0, String r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void c(f r0, Activity r1) {
        o(r0, r1);
    }

    public static final /* synthetic */ a d() {
        return f;
    }

    public static final /* synthetic */ void e(f r0) {
        r0.g();
    }

    private final void f(Application r6) {
        b r2 = new b();     // Catch: Throwable -> L9 Exception -> L11
        Intent r3 = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");     // Catch: Throwable -> L9 Exception -> L11
        r3.setPackage("com.huawei.hwid");     // Catch: Throwable -> L9 Exception -> L11
        boolean r7 = r6.bindService(r3, r2, 1);     // Catch: Throwable -> L9 Exception -> L11
        m.l("AppsFlyerManager", "collectOAID call service result: " + r7, new Object[0]);     // Catch: Throwable -> L9 Exception -> L11
        if (r7 == true) goto L6;
        g();     // Catch: Throwable -> L9 Exception -> L11
    L6:
        a r8 = f;
        if (r8 == null) goto L16;
    L8:
        r8.a();
        return;
    L16:
        return;
    L11:
        e = move-exception;
        m.c("AppsFlyerManager", "collectOAID error", e, new Object[0]);     // Catch: Throwable -> L9
        g();     // Catch: Throwable -> L9
        r8 = f;
        if (r8 != null) goto L8;
        return;
    L9:
        th = move-exception;
        a r0 = f;
        if (r0 == null) goto L20;
        r0.a();
    L20:
        throw th;
    }

    private final synchronized void g() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (b == false) goto L6;
        g = false;     // Catch: Throwable -> L8
        m(this, null, 1, null);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    private static final void i(f r3, String r4, String r5, Application r6, a r7) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$application");
        monitor-enter(r3);
        boolean r1 = false;
        if (c == false) goto L7;
        m.w("AppsFlyerManager", "init ignore, has init before", new Object[0]);     // Catch: Throwable -> L40
    L37:
        Unit r8 = Unit.a;     // Catch: Throwable -> L40
        monitor-exit(r3);
        return;
    L7:
        c = true;     // Catch: Throwable -> L40
        e = new WeakReference(r6);     // Catch: Throwable -> L40
        f = r7;     // Catch: Throwable -> L40
        if (r4 != null) goto L10;
    L13:
        boolean r9 = true;
    L14:
        if (r9 == true) goto L16;
        AppsFlyerLib.getInstance().setCustomerUserId(r4);     // Catch: Throwable -> L40
    L16:
        if (r5 != null) goto L18;
    L21:
        boolean r10 = true;
    L22:
        if (r10 == true) goto L25;
        AppsFlyerLib.getInstance().setOutOfStore(r5);     // Catch: Throwable -> L40
    L25:
        if (com.yy.base.g.f == false) goto L28;
        AppsFlyerLib r11 = AppsFlyerLib.getInstance();     // Catch: Throwable -> L40
        AFLogger.LogLevel r12 = AFLogger.LogLevel.DEBUG;     // Catch: Throwable -> L40
    L27:
        r11.setLogLevel(r12);     // Catch: Throwable -> L40
        AppsFlyerLib.getInstance().init("tXsmvN55RtfUvDkCRmAGt9", new c(), r6);     // Catch: Throwable -> L40
        b = true;     // Catch: Throwable -> L40
        f r13 = a;     // Catch: Throwable -> L40
        m(r13, null, 1, null);     // Catch: Throwable -> L40
        AppsFlyerLib.getInstance().setCollectIMEI(false);     // Catch: Throwable -> L40
        AppsFlyerLib.getInstance().setCollectAndroidID(false);     // Catch: Throwable -> L40
        String r14 = d;     // Catch: Throwable -> L40
        if (r14 != null) goto L32;
    L33:
        r1 = true;
    L34:
        if (r1 == true) goto L36;
        AppsFlyerLib.getInstance().updateServerUninstallToken(r6, d);     // Catch: Throwable -> L40
    L36:
        r13.f(r6);     // Catch: Throwable -> L40
        goto L37
    L32:
        if (r14.length() != 0) goto L34;
    L28:
        r11 = AppsFlyerLib.getInstance();     // Catch: Throwable -> L40
        r12 = AFLogger.LogLevel.ERROR;     // Catch: Throwable -> L40
        goto L27
    L18:
        if (r5.length() == 0) goto L21;
        r10 = false;
        goto L22
    L10:
        if (r4.length() == 0) goto L13;
        r9 = false;
    L40:
        th = move-exception;
        throw th;
    }

    private static final void k(f r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        monitor-enter(r2);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (b == false) goto L11;
        WeakReference<Application> r0 = e;     // Catch: Throwable -> L14
        if (r0 == null) goto L11;
        Application r1 = r0.get();     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        AppsFlyerLib.getInstance().updateServerUninstallToken(r1, r3);     // Catch: Throwable -> L14
    L11:
        Unit r4 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r2);
    }

    private final void l(Activity r5) {
        if (h == false) goto L5;
        return;
    L5:
        Activity r0 = null;
        WeakReference<Activity> r1 = null;
        if (r5 != null) goto L11;
        WeakReference<Activity> r6 = i;
        if (r6 == null) goto L10;
        r5 = r6.get();
        goto L11
    L10:
        r5 = null;
    L11:
        if (r5 != null) goto L13;
        return;
    L13:
        if (b == true) goto L15;
    L18:
        WeakReference<Activity> r2 = i;
        if (r2 == null) goto L21;
        r0 = r2.get();
    L21:
        if (r0 != null) goto L25;
        r1 = new WeakReference(r5);
    L17:
        i = r1;
        return;
    L25:
        return;
    L15:
        if (g == true) goto L18;
        h = true;
        m.l("AppsFlyerManager", "start af sdk", new Object[0]);
        AppsFlyerLib.getInstance().start(r5);
        goto L17
    }

    static /* synthetic */ void m(f r0, Activity r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.l(r1);
    }

    private static final void o(f r3, Activity r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$context");
        m.l("AppsFlyerManager", "startTracking init: " + b + ", waitOAID: " + g + ", mHadStarted: " + h, new Object[0]);
        monitor-enter(r3);
        a.l(r4);     // Catch: Throwable -> L7
        Unit r5 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r3);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void h(@NotNull final Application r8, @Nullable final String r9, @Nullable final String r10, @Nullable final a r11) {
        Intrinsics.checkNotNullParameter(r8, "application");
        u.q(new d(this, r9, r10, r8, r11));
    }

    public final synchronized void j(@Nullable final String r5) {
        monitor-enter(this);
        if (r5 != null) goto L24;
    L11:
        boolean r1 = true;
    L12:
        if (r1 == false) goto L17;
        m.w("AppsFlyerManager", "setFirebaseToken ignore, token: " + r5, new Object[0]);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L17:
        if (b == false) goto L19;
        u.q(new e(this, r5));     // Catch: Throwable -> L9
    L20:
        monitor-exit(this);
        return;
    L19:
        d = r5;     // Catch: Throwable -> L9
        goto L20
    L24:
    L9:
        th = move-exception;
        throw th;
    L6:
        if (r5.length() == 0) goto L11;
        r1 = false;
        goto L12
    }

    public final void n(@NotNull final Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        u.q(new com.yy.socialplatform.platform.appsflyer.c(this, r2));
    }

    public final synchronized void p(@NotNull String r4, @NotNull String r5, double r6, @NotNull String r8) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "event");     // Catch: Throwable -> L15
        Intrinsics.checkNotNullParameter(r5, "orderId");     // Catch: Throwable -> L15
        Intrinsics.checkNotNullParameter(r8, "currency");     // Catch: Throwable -> L15
        if (b == true) goto L8;
        m.w("AppsFlyerManager", "trackEvent:" + r4 + " ignore, not init", new Object[0]);     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L8:
        WeakReference<Application> r0 = e;     // Catch: Throwable -> L15
        if (r0 == null) goto L13;
        Application r1 = r0.get();     // Catch: Throwable -> L15
        if (r1 == null) goto L13;
        HashMap r2 = new HashMap(3);     // Catch: Throwable -> L15
        r2.put("af_revenue", Double.valueOf(r6));     // Catch: Throwable -> L15
        r2.put("af_content_id", r5);     // Catch: Throwable -> L15
        r2.put("af_currency", r8);     // Catch: Throwable -> L15
        AppsFlyerLib.getInstance().logEvent(r1, r4, r2);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public final synchronized void q(@NotNull String r3, @Nullable Map<String, ? extends Object> r4) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r3, "event");     // Catch: Throwable -> L15
        if (b == true) goto L8;
        m.w("AppsFlyerManager", "trackEvent:" + r3 + " ignore, not init", new Object[0]);     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L8:
        WeakReference<Application> r0 = e;     // Catch: Throwable -> L15
        if (r0 == null) goto L13;
        Application r1 = r0.get();     // Catch: Throwable -> L15
        if (r1 == null) goto L13;
        AppsFlyerLib.getInstance().logEvent(r1, r3, r4);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }
}
