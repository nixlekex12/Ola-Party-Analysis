package com.facebook.appevents.codeless;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.t;
import com.facebook.internal.z0;
import com.facebook.w;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final m b = null;

    @Nullable
    private static SensorManager c;

    @Nullable
    private static l d;

    @Nullable
    private static String e;

    @NotNull
    private static final AtomicBoolean f = null;

    @NotNull
    private static final AtomicBoolean g = null;
    private static volatile boolean h;

    static {
        a = new e();
        b = new m();
        f = new AtomicBoolean(true);
        g = new AtomicBoolean(false);
    }

    private e() {
    }

    public static /* synthetic */ void a(String r0) {
        d(r0);
    }

    public static /* synthetic */ void b(t r0, String r1) {
        m(r0, r1);
    }

    private final void c(final String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return;
    L13:
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (h == false) goto L8;
        return;
    L8:
        h = true;     // Catch: Throwable -> L10
        w.u().execute(new d(r3));     // Catch: Throwable -> L10
    }

    private static final void d(String r9) {
        String r0 = "0";
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L38;
        return;
    L38:
        Bundle r2 = new Bundle();     // Catch: Throwable -> L35
        com.facebook.internal.b r3 = com.facebook.internal.b.f.e(w.l());     // Catch: Throwable -> L35
        JSONArray r4 = new JSONArray();     // Catch: Throwable -> L35
        String r5 = Build.MODEL;     // Catch: Throwable -> L35
        if (r5 != null) goto L10;
        r5 = "";
    L10:
        r4.put(r5);     // Catch: Throwable -> L35
        if (r3 != null) goto L13;
        String r7 = null;
    L14:
        if (r7 == null) goto L16;
        r4.put(r3.h());     // Catch: Throwable -> L35
    L17:
        r4.put("0");     // Catch: Throwable -> L35
        if (com.facebook.appevents.internal.g.f() == false) goto L20;
        r0 = "1";
    L20:
        r4.put(r0);     // Catch: Throwable -> L35
        Locale r1 = z0.B();     // Catch: Throwable -> L35
        r4.put(r1.getLanguage() + '_' + r1.getCountry());     // Catch: Throwable -> L35
        String r6 = r4.toString();     // Catch: Throwable -> L35
        Intrinsics.checkNotNullExpressionValue(r6, "extInfoArray.toString()");     // Catch: Throwable -> L35
        r2.putString("device_session_id", g());     // Catch: Throwable -> L35
        r2.putString("extinfo", r6);     // Catch: Throwable -> L35
        GraphRequest.c r8 = GraphRequest.n;     // Catch: Throwable -> L35
        d0 r10 = d0.a;     // Catch: Throwable -> L35
        boolean r11 = true;
        String r12 = String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{r9}, 1));     // Catch: Throwable -> L35
        Intrinsics.checkNotNullExpressionValue(r12, "java.lang.String.format(locale, format, *args)");     // Catch: Throwable -> L35
        JSONObject r13 = r8.B(null, r12, r2, null).k().c();     // Catch: Throwable -> L35
        AtomicBoolean r14 = g;     // Catch: Throwable -> L35
        if (r13 != null) goto L23;
    L25:
        r11 = false;
    L26:
        r14.set(r11);     // Catch: Throwable -> L35
        if (r14.get() == true) goto L29;
        e = null;     // Catch: Throwable -> L35
    L33:
        h = false;     // Catch: Throwable -> L35
        return;
    L29:
        l r15 = d;     // Catch: Throwable -> L35
        if (r15 == null) goto L33;
        r15.h();     // Catch: Throwable -> L35
        goto L33
    L23:
        if (r13.optBoolean("is_app_indexing_enabled", false) == false) goto L25;
    L16:
        r4.put("");     // Catch: Throwable -> L35
        goto L17
    L13:
        r7 = r3.h();     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
    }

    @JvmStatic
    public static final void e() {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L10;
        return;
    L10:
        f.set(false);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
    }

    @JvmStatic
    public static final void f() {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L10;
        return;
    L10:
        f.set(true);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
    }

    @JvmStatic
    @NotNull
    public static final String g() {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L16;
        return null;
    L16:
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
        return null;
    L6:
        if (e != null) goto L8;
        e = UUID.randomUUID().toString();     // Catch: Throwable -> L13
    L8:
        String r1 = e;     // Catch: Throwable -> L13
        if (r1 == null) goto L12;
        return r1;
    L12:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");     // Catch: Throwable -> L13
    }

    @JvmStatic
    public static final boolean h() {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L10;
        return false;
    L10:
        return g.get();
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
        return false;
    }

    private final boolean i() {
        com.facebook.internal.instrument.crashshield.a.d(this);
        return false;
    }

    @JvmStatic
    public static final void j(@NotNull Activity r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "activity");     // Catch: Throwable -> L7
        g.f.a().f(r2);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
    }

    @JvmStatic
    public static final void k(@NotNull Activity r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L20;
        return;
    L20:
        Intrinsics.checkNotNullParameter(r2, "activity");     // Catch: Throwable -> L17
        if (f.get() == true) goto L8;
        return;
    L8:
        g.f.a().h(r2);     // Catch: Throwable -> L17
        l r3 = d;     // Catch: Throwable -> L17
        if (r3 == null) goto L12;
        r3.l();     // Catch: Throwable -> L17
    L12:
        SensorManager r4 = c;     // Catch: Throwable -> L17
        if (r4 == null) goto L22;
        r4.unregisterListener(b);     // Catch: Throwable -> L17
        return;
    L22:
        return;
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
    }

    @JvmStatic
    public static final void l(@NotNull Activity r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L33;
        return;
    L33:
        Intrinsics.checkNotNullParameter(r7, "activity");     // Catch: Throwable -> L30
        if (f.get() == true) goto L8;
        return;
    L8:
        g.f.a().e(r7);     // Catch: Throwable -> L30
        Context r1 = r7.getApplicationContext();     // Catch: Throwable -> L30
        final String r2 = w.m();     // Catch: Throwable -> L30
        final t r3 = FetchedAppSettingsManager.f(r2);     // Catch: Throwable -> L30
        if (r3 != null) goto L11;
        Boolean r4 = null;
    L13:
        if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L15;
    L16:
        SensorManager r5 = (SensorManager) r1.getSystemService("sensor");     // Catch: Throwable -> L30
        if (r5 != null) goto L19;
        return;
    L19:
        c = r5;     // Catch: Throwable -> L30
        Sensor r6 = r5.getDefaultSensor(1);     // Catch: Throwable -> L30
        l r8 = new l(r7);     // Catch: Throwable -> L30
        d = r8;     // Catch: Throwable -> L30
        m r9 = b;     // Catch: Throwable -> L30
        r9.a(new c(r3, r2));     // Catch: Throwable -> L30
        r5.registerListener(r9, r6, 2);     // Catch: Throwable -> L30
        if (r3 != null) goto L22;
    L24:
        e r10 = a;     // Catch: Throwable -> L30
        if (r10.i() == true) goto L27;
        return;
    L27:
        if (g.get() == true) goto L36;
        r10.c(r2);     // Catch: Throwable -> L30
        return;
    L36:
        return;
    L22:
        if (r3.c() == false) goto L24;
        r8.h();     // Catch: Throwable -> L30
        goto L24
    L15:
        if (a.i() == false) goto L24;
    L11:
        r4 = Boolean.valueOf(r3.c());     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
    }

    private static final void m(t r4, String r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L21;
        return;
    L21:
        Intrinsics.checkNotNullParameter(r5, "$appId");     // Catch: Throwable -> L18
        boolean r1 = true;
        if (r4 != null) goto L8;
    L10:
        boolean r6 = false;
    L12:
        if (w.t() == true) goto L14;
        r1 = false;
    L14:
        if (r6 == false) goto L23;
        if (r1 == false) goto L24;
        a.c(r5);     // Catch: Throwable -> L18
        return;
    L24:
        return;
    L23:
        return;
    L8:
        if (r4.c() == false) goto L10;
        r6 = true;
    L18:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
    }

    @JvmStatic
    public static final void n(boolean r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L10;
        return;
    L10:
        g.set(r2);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
    }
}
