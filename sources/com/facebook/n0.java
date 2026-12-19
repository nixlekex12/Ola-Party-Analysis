package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.z0;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class n0 {

    @NotNull
    public static final n0 a = null;
    private static final String b = null;

    @NotNull
    private static final AtomicBoolean c = null;

    @NotNull
    private static final AtomicBoolean d = null;

    @NotNull
    private static final a e = null;

    @NotNull
    private static final a f = null;

    @NotNull
    private static final a g = null;

    @NotNull
    private static final a h = null;

    @NotNull
    private static final a i = null;
    private static SharedPreferences j;

    @Metadata
    private static final class a {
        private boolean a;

        @NotNull
        private String b;

        @Nullable
        private Boolean c;
        private long d;

        public a(boolean r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "key");
            this.a = r2;
            this.b = r3;
        }

        public final boolean a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        public final long c() {
            return this.d;
        }

        @Nullable
        public final Boolean d() {
            return this.c;
        }

        public final boolean e() {
            Boolean r0 = this.c;
            if (r0 != null) goto L6;
            return this.a;
        L6:
            return r0.booleanValue();
        }

        public final void f(long r1) {
            this.d = r1;
        }

        public final void g(@Nullable Boolean r1) {
            this.c = r1;
        }
    }

    static {
        a = new n0();
        b = n0.class.getName();
        c = new AtomicBoolean(false);
        d = new AtomicBoolean(false);
        e = new a(true, "com.facebook.sdk.AutoInitEnabled");
        f = new a(true, "com.facebook.sdk.AutoLogAppEventsEnabled");
        g = new a(true, "com.facebook.sdk.AdvertiserIDCollectionEnabled");
        h = new a(false, "auto_event_setup_enabled");
        i = new a(true, "com.facebook.sdk.MonitorEnabled");
    }

    private n0() {
    }

    public static /* synthetic */ void a(long r0) {
        i(r0);
    }

    private final boolean b() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L30;
        return false;
    L30:
        Map<String, Boolean> r0 = FetchedAppSettingsManager.g();     // Catch: Throwable -> L27
        if (r0 != null) goto L8;
    L11:
        boolean r3 = true;
    L12:
        if (r3 == true) goto L14;
        Boolean r4 = r0.get("auto_log_app_events_enabled");     // Catch: Throwable -> L27
        Boolean r1 = r0.get("auto_log_app_events_default");     // Catch: Throwable -> L27
        if (r4 != null) goto L26;
        Boolean r5 = c();     // Catch: Throwable -> L27
        if (r5 != null) goto L24;
        if (r1 != null) goto L22;
        return true;
    L22:
        return r1.booleanValue();
    L24:
        return r5.booleanValue();
    L26:
        return r4.booleanValue();
    L14:
        return f.e();
    L8:
        if (r0.isEmpty() == true) goto L11;
        r3 = false;
    L27:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    private final Boolean c() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L17;
        return null;
    L17:
        Boolean r0 = q();     // Catch: Throwable -> L14
        if (r0 != null) goto L13;
        Boolean r1 = l();     // Catch: Throwable -> L14
        if (r1 != null) goto L11;
        return null;
    L11:
        return Boolean.valueOf(r1.booleanValue());
    L13:
        return Boolean.valueOf(r0.booleanValue());
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    public static final boolean d() {
        if (com.facebook.internal.instrument.crashshield.a.d(n0.class) == false) goto L10;
        return false;
    L10:
        a.j();     // Catch: Throwable -> L7
        return g.e();
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, n0.class);
        return false;
    }

    @JvmStatic
    public static final boolean e() {
        if (com.facebook.internal.instrument.crashshield.a.d(n0.class) == false) goto L10;
        return false;
    L10:
        a.j();     // Catch: Throwable -> L7
        return e.e();
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, n0.class);
        return false;
    }

    @JvmStatic
    public static final boolean f() {
        if (com.facebook.internal.instrument.crashshield.a.d(n0.class) == false) goto L10;
        return false;
    L10:
        n0 r1 = a;     // Catch: Throwable -> L7
        r1.j();     // Catch: Throwable -> L7
        return r1.b();
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, n0.class);
        return false;
    }

    @JvmStatic
    public static final boolean g() {
        if (com.facebook.internal.instrument.crashshield.a.d(n0.class) == false) goto L10;
        return false;
    L10:
        a.j();     // Catch: Throwable -> L7
        return h.e();
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, n0.class);
        return false;
    }

    private final void h() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return;
    L18:
        a r0 = h;     // Catch: Throwable -> L15
        r(r0);     // Catch: Throwable -> L15
        final long r1 = System.currentTimeMillis();     // Catch: Throwable -> L15
        if (r0.d() != null) goto L8;
    L10:
        r0.g(null);     // Catch: Throwable -> L15
        r0.f(0);     // Catch: Throwable -> L15
        if (d.compareAndSet(false, true) == true) goto L13;
        return;
    L13:
        w.u().execute(new m0(r1));     // Catch: Throwable -> L15
        return;
    L8:
        if ((r1 - r0.c()) >= 604800000) goto L10;
        return;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private static final void i(long r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(n0.class) == false) goto L26;
        return;
    L26:
    L23:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, n0.class);
        return;
    L6:
        if (g.e() == false) goto L21;
        FetchedAppSettingsManager r2 = FetchedAppSettingsManager.a;     // Catch: Throwable -> L23
        com.facebook.internal.t r3 = FetchedAppSettingsManager.q(w.m(), false);     // Catch: Throwable -> L23
        if (r3 == null) goto L21;
        if (r3.c() == false) goto L21;
        com.facebook.internal.b r4 = com.facebook.internal.b.f.e(w.l());     // Catch: Throwable -> L23
        if (r4 != null) goto L14;
    L16:
        String r5 = null;
    L17:
        if (r5 == null) goto L21;
        Bundle r6 = new Bundle();     // Catch: Throwable -> L23
        r6.putString("advertiser_id", r5);     // Catch: Throwable -> L23
        r6.putString("fields", "auto_event_setup_enabled");     // Catch: Throwable -> L23
        GraphRequest r8 = GraphRequest.n.x(null, "app", null);     // Catch: Throwable -> L23
        r8.J(r6);     // Catch: Throwable -> L23
        JSONObject r9 = r8.k().c();     // Catch: Throwable -> L23
        if (r9 == null) goto L21;
        a r10 = h;     // Catch: Throwable -> L23
        r10.g(Boolean.valueOf(r9.optBoolean("auto_event_setup_enabled", false)));     // Catch: Throwable -> L23
        r10.f(r7);     // Catch: Throwable -> L23
        a.u(r10);     // Catch: Throwable -> L23
        goto L21
    L14:
        if (r4.h() == null) goto L16;
        r5 = r4.h();     // Catch: Throwable -> L23
    L21:
        d.set(false);     // Catch: Throwable -> L23
    }

    private final void j() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return;
    L16:
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (w.H() == true) goto L9;
        return;
    L9:
        if (c.compareAndSet(false, true) == true) goto L11;
        return;
    L11:
        SharedPreferences r0 = w.l().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r0, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(USER_SETTINGS, Context.MODE_PRIVATE)");     // Catch: Throwable -> L13
        j = r0;     // Catch: Throwable -> L13
        k(new a[]{f, g, e});     // Catch: Throwable -> L13
        h();     // Catch: Throwable -> L13
        p();     // Catch: Throwable -> L13
        o();     // Catch: Throwable -> L13
    }

    private final void k(a... r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L5;
        return;
    L5:
        int r0 = 0;
        int r1 = r5.length;     // Catch: Throwable -> L19
    L7:
        if (r0 >= r1) goto L18;
        a r2 = r5[r0];     // Catch: Throwable -> L19
        r0 = r0 + 1;     // Catch: Throwable -> L19
        if (r2 == h) goto L10;
        if (r2.d() == null) goto L13;
        u(r2);     // Catch: Throwable -> L19
        goto L7
    L13:
        r(r2);     // Catch: Throwable -> L19
        if (r2.d() != null) goto L7;
        m(r2);     // Catch: Throwable -> L19
        goto L7
    L10:
        h();     // Catch: Throwable -> L19
        goto L7
    L18:
        return;
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final Boolean l() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L20;
        return null;
    L20:
        t();     // Catch: Throwable -> L15
        Context r0 = w.l();     // Catch: PackageManager.NameNotFoundException -> L12 Throwable -> L15
        ApplicationInfo r1 = r0.getPackageManager().getApplicationInfo(r0.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L12 Throwable -> L15
        Intrinsics.checkNotNullExpressionValue(r1, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");     // Catch: PackageManager.NameNotFoundException -> L12 Throwable -> L15
        Bundle r2 = r1.metaData;     // Catch: PackageManager.NameNotFoundException -> L12 Throwable -> L15
        if (r2 == null) goto L14;
        a r3 = f;     // Catch: PackageManager.NameNotFoundException -> L12 Throwable -> L15
        if (r2.containsKey(r3.b()) == false) goto L14;
        return Boolean.valueOf(r1.metaData.getBoolean(r3.b()));
    L14:
        return null;
    L12:
        e = move-exception;
        z0 r4 = z0.a;     // Catch: Throwable -> L15
        z0.k0(b, e);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final void m(a r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L20;
        return;
    L20:
        t();     // Catch: Throwable -> L15
        Context r0 = w.l();     // Catch: PackageManager.NameNotFoundException -> L12 Throwable -> L15
        ApplicationInfo r1 = r0.getPackageManager().getApplicationInfo(r0.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L12 Throwable -> L15
        Intrinsics.checkNotNullExpressionValue(r1, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");     // Catch: PackageManager.NameNotFoundException -> L12 Throwable -> L15
        Bundle r2 = r1.metaData;     // Catch: PackageManager.NameNotFoundException -> L12 Throwable -> L15
        if (r2 != null) goto L9;
        return;
    L9:
        if (r2.containsKey(r4.b()) == false) goto L23;
        r4.g(Boolean.valueOf(r1.metaData.getBoolean(r4.b(), r4.a())));     // Catch: PackageManager.NameNotFoundException -> L12 Throwable -> L15
    L24:
        return;
    L23:
        return;
    L12:
        e = move-exception;
        z0 r3 = z0.a;     // Catch: Throwable -> L15
        z0.k0(b, e);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmStatic
    public static final void n() {
        if (com.facebook.internal.instrument.crashshield.a.d(n0.class) == false) goto L18;
        return;
    L18:
        Context r2 = w.l();     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
        ApplicationInfo r3 = r2.getPackageManager().getApplicationInfo(r2.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
        Intrinsics.checkNotNullExpressionValue(r3, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
        Bundle r4 = r3.metaData;     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
        if (r4 != null) goto L8;
        return;
    L8:
        if (r4.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false) == false) goto L21;
        com.facebook.appevents.c0 r5 = new com.facebook.appevents.c0(r2);     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
        Bundle r6 = new Bundle();     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
        if (z0.W() == true) goto L12;
        r6.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
        Log.w(b, "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
    L12:
        r5.d("fb_auto_applink", r6);     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
        goto L23
    L22:
        return;
    L21:
        return;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, n0.class);
        return;
    }

    private final void o() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L67;
        return;
    L67:
    L60:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (c.get() == true) goto L9;
        return;
    L9:
        if (w.H() == true) goto L11;
        return;
    L11:
        Context r1 = w.l();     // Catch: Throwable -> L60
        int r4 = 0;
        if (e.e() == false) goto L14;
        int r2 = 1;
    L15:
        int r3 = (r2 << 0) | 0;     // Catch: Throwable -> L60
        if (f.e() == false) goto L18;
        int r5 = 1;
    L19:
        int r6 = r3 | (r5 << 1);     // Catch: Throwable -> L60
        if (g.e() == false) goto L22;
        int r7 = 1;
    L23:
        int r8 = r6 | (r7 << 2);     // Catch: Throwable -> L60
        if (i.e() == false) goto L26;
        int r9 = 1;
    L27:
        int r10 = r8 | (r9 << 3);     // Catch: Throwable -> L60
        SharedPreferences r11 = j;     // Catch: Throwable -> L60
        if (r11 == null) goto L58;
        int r12 = r11.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);     // Catch: Throwable -> L60
        if (r12 == r10) goto L57;
        SharedPreferences r13 = j;     // Catch: Throwable -> L60
        if (r13 == null) goto L55;
        r13.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", r10).apply();     // Catch: Throwable -> L60
        ApplicationInfo r0 = r1.getPackageManager().getApplicationInfo(r1.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L51 Throwable -> L60
        Intrinsics.checkNotNullExpressionValue(r0, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");     // Catch: PackageManager.NameNotFoundException -> L51 Throwable -> L60
        if (r0.metaData == null) goto L50;
        String[] r14 = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};     // Catch: PackageManager.NameNotFoundException -> L51 Throwable -> L60
        boolean[] r15 = {true, true, true, true};     // Catch: PackageManager.NameNotFoundException -> L51 Throwable -> L60
        int r16 = 0;
        int r17 = 0;
        int r18 = 0;
    L39:
        int r19 = r16 + 1;
    L49:
        r4 = r18;
    L52:
        r18 = r4;
    L53:
        r4 = r17;
    L54:
        com.facebook.appevents.c0 r20 = new com.facebook.appevents.c0(r1);     // Catch: Throwable -> L60
        Bundle r21 = new Bundle();     // Catch: Throwable -> L60
        r21.putInt("usage", r4);     // Catch: Throwable -> L60
        r21.putInt("initial", r18);     // Catch: Throwable -> L60
        r21.putInt("previous", r12);     // Catch: Throwable -> L60
        r21.putInt("current", r10);     // Catch: Throwable -> L60
        r20.b(r21);     // Catch: Throwable -> L60
        return;
    L41:
        if (r0.metaData.containsKey(r14[r16]) == false) goto L43;
        int r110 = 1;
    L44:
        r17 = r17 | (r110 << r16);     // Catch: PackageManager.NameNotFoundException -> L49 Throwable -> L60
        r18 = r18 | ((r0.metaData.getBoolean(r14[r16], r15[r16]) ? 1 : 0) << r16);
        if (r19 > 3) goto L53;
        r16 = r19;
        goto L39
    L43:
        r110 = 0;
        goto L44
    L50:
        r18 = 0;
    L51:
        r17 = 0;
        goto L52
    L55:
        Intrinsics.x("userSettingPref");     // Catch: Throwable -> L60
        throw null;     // Catch: Throwable -> L60
    L57:
        return;
    L58:
        Intrinsics.x("userSettingPref");     // Catch: Throwable -> L60
        throw null;     // Catch: Throwable -> L60
    L26:
        r9 = 0;
        goto L27
    L22:
        r7 = 0;
        goto L23
    L18:
        r5 = 0;
        goto L19
    L14:
        r2 = 0;
        goto L15
    }

    private final void p() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return;
    L18:
        Context r0 = w.l();     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
        ApplicationInfo r1 = r0.getPackageManager().getApplicationInfo(r0.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
        Intrinsics.checkNotNullExpressionValue(r1, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
        Bundle r2 = r1.metaData;     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
        if (r2 != null) goto L8;
        return;
    L8:
        if (r2.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled") == true) goto L11;
        Log.w(b, "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
    L11:
        if (d() == true) goto L21;
        Log.w(b, "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.");     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L17
        goto L23
    L22:
        return;
    L21:
        return;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    }

    @JvmStatic
    private static final Boolean q() {
        String r0 = "";
        if (com.facebook.internal.instrument.crashshield.a.d(n0.class) == false) goto L28;
        return null;
    L28:
        a.t();     // Catch: Throwable -> L24
        SharedPreferences r2 = j;     // Catch: JSONException -> L21 Throwable -> L24
        if (r2 == null) goto L19;
        String r3 = r2.getString(f.b(), "");     // Catch: JSONException -> L21 Throwable -> L24
        if (r3 == null) goto L13;
        r0 = r3;
    L13:
        if (r0.length() <= 0) goto L15;
        boolean r4 = true;
    L16:
        if (r4 == true) goto L18;
    L23:
        return null;
    L18:
        return Boolean.valueOf(new JSONObject(r0).getBoolean("value"));
    L15:
        r4 = false;
        goto L16
    L19:
        Intrinsics.x("userSettingPref");     // Catch: JSONException -> L21 Throwable -> L24
        throw null;     // Catch: JSONException -> L21 Throwable -> L24
    L21:
        e = move-exception;
        z0 r5 = z0.a;     // Catch: Throwable -> L24
        z0.k0(b, e);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, n0.class);
        return null;
    }

    private final void r(a r4) {
        String r0 = "";
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L26;
        return;
    L26:
        t();     // Catch: Throwable -> L23
        SharedPreferences r1 = j;     // Catch: JSONException -> L20 Throwable -> L23
        if (r1 == null) goto L18;
        String r2 = r1.getString(r4.b(), "");     // Catch: JSONException -> L20 Throwable -> L23
        if (r2 == null) goto L13;
        r0 = r2;
    L13:
        if (r0.length() <= 0) goto L15;
        boolean r3 = true;
    L16:
        if (r3 == false) goto L28;
        JSONObject r5 = new JSONObject(r0);     // Catch: JSONException -> L20 Throwable -> L23
        r4.g(Boolean.valueOf(r5.getBoolean("value")));     // Catch: JSONException -> L20 Throwable -> L23
        r4.f(r5.getLong("last_timestamp"));     // Catch: JSONException -> L20 Throwable -> L23
        return;
    L28:
        return;
    L15:
        r3 = false;
        goto L16
    L18:
        Intrinsics.x("userSettingPref");     // Catch: JSONException -> L20 Throwable -> L23
        throw null;     // Catch: JSONException -> L20 Throwable -> L23
    L20:
        e = move-exception;
        z0 r6 = z0.a;     // Catch: Throwable -> L23
        z0.k0(b, e);     // Catch: Throwable -> L23
        return;
    L23:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmStatic
    public static final void s(boolean r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(n0.class) == false) goto L13;
        return;
    L13:
        a r1 = f;     // Catch: Throwable -> L10
        r1.g(Boolean.valueOf(r4));     // Catch: Throwable -> L10
        r1.f(System.currentTimeMillis());     // Catch: Throwable -> L10
        if (c.get() == false) goto L8;
        a.u(r1);     // Catch: Throwable -> L10
        return;
    L8:
        a.j();     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, n0.class);
    }

    private final void t() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return;
    L13:
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (c.get() == false) goto L9;
        return;
    L9:
        throw new FacebookSdkNotInitializedException("The UserSettingManager has not been initialized successfully");     // Catch: Throwable -> L10
    }

    private final void u(a r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L17;
        return;
    L17:
        t();     // Catch: Throwable -> L14
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L11 Throwable -> L14
        r0.put("value", r5.d());     // Catch: Exception -> L11 Throwable -> L14
        r0.put("last_timestamp", r5.c());     // Catch: Exception -> L11 Throwable -> L14
        SharedPreferences r1 = j;     // Catch: Exception -> L11 Throwable -> L14
        if (r1 == null) goto L9;
        r1.edit().putString(r5.b(), r0.toString()).apply();     // Catch: Exception -> L11 Throwable -> L14
        o();     // Catch: Exception -> L11 Throwable -> L14
        return;
    L9:
        Intrinsics.x("userSettingPref");     // Catch: Exception -> L11 Throwable -> L14
        throw null;     // Catch: Exception -> L11 Throwable -> L14
    L11:
        e = move-exception;
        z0 r2 = z0.a;     // Catch: Throwable -> L14
        z0.k0(b, e);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
