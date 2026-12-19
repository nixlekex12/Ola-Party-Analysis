package com.facebook.appevents.iap;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.facebook.w;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;
    private static final String b = null;

    @NotNull
    private static final AtomicBoolean c = null;

    @Nullable
    private static Boolean d;

    @Nullable
    private static Boolean e;
    private static ServiceConnection f;
    private static Application.ActivityLifecycleCallbacks g;
    private static Intent h;

    @Nullable
    private static Object i;

    /* JADX INFO: renamed from: com.facebook.appevents.iap.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class ServiceConnectionC0319a implements ServiceConnection {
        ServiceConnectionC0319a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(@NotNull ComponentName r2, @NotNull IBinder r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "service");
            a r4 = a.a;
            i r5 = i.a;
            a.d(i.a(w.l(), r3));
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(@NotNull ComponentName r2) {
            Intrinsics.checkNotNullParameter(r2, "name");
        }
    }

    @Metadata
    public static final class b implements Application.ActivityLifecycleCallbacks {
        b() {
        }

        public static /* synthetic */ void a() {
            c();
        }

        public static /* synthetic */ void b() {
            d();
        }

        private static final void c() {
            Context r0 = w.l();
            i r1 = i.a;
            ArrayList<String> r2 = i.i(r0, a.b());
            a r3 = a.a;
            a.c(r3, r0, r2, false);
            a.c(r3, r0, i.j(r0, a.b()), true);
        }

        private static final void d() {
            Context r0 = w.l();
            i r1 = i.a;
            ArrayList<String> r2 = i.i(r0, a.b());
            if (r2.isEmpty() == false) goto L5;
            r2 = i.g(r0, a.b());
        L5:
            a.c(a.a, r0, r2, false);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity r1, @Nullable Bundle r2) {
            Intrinsics.checkNotNullParameter(r1, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            w.u().execute(new com.facebook.appevents.iap.b());     // Catch: Exception -> L5
            return;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NotNull Activity r2, @NotNull Bundle r3) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            Intrinsics.checkNotNullParameter(r3, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NotNull Activity r3) {
            Intrinsics.checkNotNullParameter(r3, "activity");
            if (Intrinsics.c(a.a(), Boolean.TRUE) == true) goto L6;
            return;
        L6:
            if (Intrinsics.c(r3.getLocalClassName(), "com.android.billingclient.api.ProxyBillingActivity") == false) goto L13;
            w.u().execute(new c());     // Catch: Exception -> L9
            return;
        L13:
            return;
        }
    }

    static {
        a = new a();
        b = a.class.getCanonicalName();
        c = new AtomicBoolean(false);
    }

    private a() {
    }

    public static final /* synthetic */ Boolean a() {
        return e;
    }

    public static final /* synthetic */ Object b() {
        return i;
    }

    public static final /* synthetic */ void c(a r0, Context r1, ArrayList r2, boolean r3) {
        r0.f(r1, r2, r3);
    }

    public static final /* synthetic */ void d(Object r0) {
        i = r0;
    }

    private final void e() {
        if (d == null) goto L5;
        return;
    L5:
        boolean r1 = true;
        if (m.a("com.android.vending.billing.IInAppBillingService$Stub") == null) goto L8;
        boolean r0 = true;
    L9:
        Boolean r2 = Boolean.valueOf(r0);
        d = r2;
        if (Intrinsics.c(r2, Boolean.FALSE) == false) goto L13;
        return;
    L13:
        if (m.a("com.android.billingclient.api.ProxyBillingActivity") != null) goto L16;
        r1 = false;
    L16:
        e = Boolean.valueOf(r1);
        i.b();
        Intent r3 = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
        Intrinsics.checkNotNullExpressionValue(r3, "Intent(\"com.android.vending.billing.InAppBillingService.BIND\")\n            .setPackage(\"com.android.vending\")");
        h = r3;
        f = new ServiceConnectionC0319a();
        g = new b();
        return;
    L8:
        r0 = false;
        goto L9
    }

    private final void f(Context r6, ArrayList<String> r7, boolean r8) {
        if (r7.isEmpty() == false) goto L5;
        return;
    L5:
        HashMap r0 = new HashMap();
        ArrayList r1 = new ArrayList();
        Iterator<String> r9 = r7.iterator();
    L7:
        if (r9.hasNext() == false) goto L13;
        String r2 = r9.next();
        String r3 = new JSONObject(r2).getString("productId");     // Catch: JSONException -> L11
        Intrinsics.checkNotNullExpressionValue(r3, "sku");     // Catch: JSONException -> L11
        Intrinsics.checkNotNullExpressionValue(r2, "purchase");     // Catch: JSONException -> L11
        r0.put(r3, r2);     // Catch: JSONException -> L11
        r1.add(r3);     // Catch: JSONException -> L11
    L11:
        e = move-exception;
        Log.e(b, "Error parsing in-app purchase data.", e);
        goto L7
    L13:
        i r10 = i.a;
        Iterator<Map.Entry<String, String>> r11 = i.k(r6, r1, i, r8).entrySet().iterator();
    L15:
        if (r11.hasNext() == false) goto L20;
        Map.Entry<String, String> r12 = r11.next();
        String r4 = r12.getKey();
        String r13 = r12.getValue();
        String r5 = (String) r0.get(r4);
        if (r5 == null) goto L15;
        com.facebook.appevents.internal.h.f(r5, r13, r8);
        goto L15
    }

    @JvmStatic
    public static final void g() {
        a r0 = a;
        r0.e();
        if (Intrinsics.c(d, Boolean.FALSE) == false) goto L6;
        return;
    L6:
        if (com.facebook.appevents.internal.h.c() == false) goto L9;
        r0.h();
        return;
    }

    private final void h() {
        if (c.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        Context r0 = w.l();
        if ((r0 instanceof Application) == false) goto L20;
        Application r1 = (Application) r0;
        Application.ActivityLifecycleCallbacks r3 = g;
        if (r3 == null) goto L18;
        r1.registerActivityLifecycleCallbacks(r3);
        Intent r2 = h;
        if (r2 == null) goto L16;
        ServiceConnection r4 = f;
        if (r4 == null) goto L14;
        r0.bindService(r2, r4, 1);
        return;
    L14:
        Intrinsics.x("serviceConnection");
        throw null;
    L16:
        Intrinsics.x(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        throw null;
    L18:
        Intrinsics.x("callbacks");
        throw null;
    }
}
