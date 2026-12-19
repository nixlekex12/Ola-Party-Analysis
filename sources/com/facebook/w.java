package com.facebook;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.internal.AppEventsLoggerUtility;
import com.facebook.internal.BoltsMeasurementEventListener;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.a1;
import com.facebook.internal.q0;
import com.facebook.internal.t0;
import com.facebook.internal.z0;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.s0;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class w {

    @NotNull
    public static final w a = null;
    private static final String b = null;

    @NotNull
    private static final HashSet<LoggingBehavior> c = null;

    @Nullable
    private static Executor d;

    @Nullable
    private static volatile String e;

    @Nullable
    private static volatile String f;

    @Nullable
    private static volatile String g;

    @Nullable
    private static volatile Boolean h;

    @NotNull
    private static AtomicLong i;
    private static volatile boolean j;
    private static boolean k;
    private static com.facebook.internal.m0<File> l;
    private static Context m;
    private static int n;

    @NotNull
    private static final ReentrantLock o = null;

    @NotNull
    private static String p;

    @JvmField
    public static boolean q;

    @JvmField
    public static boolean r;

    @JvmField
    public static boolean s;

    @NotNull
    private static final AtomicBoolean t = null;

    @NotNull
    private static volatile String u;

    @NotNull
    private static volatile String v;

    @NotNull
    private static a w;
    private static boolean x;

    @Metadata
    @VisibleForTesting
    public interface a {
        @NotNull
        GraphRequest a(@Nullable AccessToken r1, @Nullable String r2, @Nullable JSONObject r3, @Nullable GraphRequest.b r4);
    }

    @Metadata
    public interface b {
        void a();
    }

    static {
        a = new w();
        b = w.class.getCanonicalName();
        c = s0.e(new LoggingBehavior[]{LoggingBehavior.DEVELOPER_ERRORS});
        i = new AtomicLong(65536);
        n = 64206;
        o = new ReentrantLock();
        p = t0.a();
        t = new AtomicBoolean(false);
        u = "instagram.com";
        v = "facebook.com";
        w = new u();
    }

    private w() {
    }

    @JvmStatic
    public static final boolean A(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        a1.o();
        return r2.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    @JvmStatic
    public static final long B() {
        a1.o();
        return i.get();
    }

    @JvmStatic
    @NotNull
    public static final String C() {
        return "17.0.1";
    }

    private static final GraphRequest D(AccessToken r1, String r2, JSONObject r3, GraphRequest.b r4) {
        return GraphRequest.n.A(r1, r2, r3, r4);
    }

    @JvmStatic
    public static final boolean E() {
        return j;
    }

    @JvmStatic
    public static final boolean F(int r1) {
        int r0 = n;
        if (r1 >= r0) goto L5;
    L7:
        return false;
    L5:
        if (r1 >= (r0 + 100)) goto L7;
        return true;
    }

    @JvmStatic
    @RestrictTo
    public static final synchronized boolean G() {
        monitor-enter(w.class);
        boolean r1 = x;     // Catch: Throwable -> L7
        monitor-exit(w.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final boolean H() {
        return t.get();
    }

    @JvmStatic
    public static final boolean I() {
        return k;
    }

    @JvmStatic
    public static final boolean J(@NotNull LoggingBehavior r2) {
        Intrinsics.checkNotNullParameter(r2, "behavior");
        HashSet<LoggingBehavior> r0 = c;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (E() == false) goto L9;
        if (r0.contains(r2) == false) goto L9;
        boolean r3 = true;
    L10:
        monitor-exit(r0);
        return r3;
    L9:
        r3 = false;
        goto L10
    }

    @JvmStatic
    public static final void K(@Nullable Context r6) {
        if (r6 != null) goto L35;
        return;
    L35:
        ApplicationInfo r7 = r6.getPackageManager().getApplicationInfo(r6.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L34
        Intrinsics.checkNotNullExpressionValue(r7, "try {\n          context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)\n        } catch (e: PackageManager.NameNotFoundException) {\n          return\n        }");
        if (r7.metaData != null) goto L9;
        return;
    L9:
        if (e != null) goto L22;
        Object r0 = r7.metaData.get("com.facebook.sdk.ApplicationId");
        if ((r0 instanceof String) == false) goto L17;
        String r1 = (String) r0;
        Locale r2 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(r2, "ROOT");
        String r3 = r1.toLowerCase(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "(this as java.lang.String).toLowerCase(locale)");
        if (kotlin.text.h.P(r3, "fb", false, 2, null) == false) goto L15;
        r1 = r1.substring(2);
        Intrinsics.checkNotNullExpressionValue(r1, "(this as java.lang.String).substring(startIndex)");
    L15:
        e = r1;
        goto L22
    L17:
        if ((r0 instanceof Number) == false) goto L22;
        throw new FacebookException("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
    L22:
        if (f != null) goto L25;
        f = r7.metaData.getString("com.facebook.sdk.ApplicationName");
    L25:
        if (g != null) goto L28;
        g = r7.metaData.getString("com.facebook.sdk.ClientToken");
    L28:
        if (n != 64206) goto L31;
        n = r7.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
    L31:
        if (h != null) goto L37;
        h = Boolean.valueOf(r7.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
        return;
    L37:
        return;
    }

    private final void L(Context r12, String r13) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L28;
        return;
    L28:
        com.facebook.internal.b r0 = com.facebook.internal.b.f.e(r12);     // Catch: Throwable -> L18 Exception -> L20
        SharedPreferences r1 = r12.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);     // Catch: Throwable -> L18 Exception -> L20
        String r3 = Intrinsics.o(r13, "ping");     // Catch: Throwable -> L18 Exception -> L20
        long r6 = r1.getLong(r3, 0);     // Catch: Throwable -> L18 Exception -> L20
        AppEventsLoggerUtility r8 = AppEventsLoggerUtility.a;     // Catch: JSONException -> L15 Throwable -> L18 Exception -> L20
        JSONObject r14 = AppEventsLoggerUtility.a(AppEventsLoggerUtility.GraphAPIActivityType.MOBILE_INSTALL_EVENT, r0, AppEventsLogger.b.b(r12), A(r12), r12);     // Catch: JSONException -> L15 Throwable -> L18 Exception -> L20
        String r2 = com.facebook.appevents.o.c.k();     // Catch: Throwable -> L18 Exception -> L20
        if (r2 == null) goto L10;
        r14.put("install_referrer", r2);     // Catch: Throwable -> L18 Exception -> L20
    L10:
        kotlin.jvm.internal.d0 r4 = kotlin.jvm.internal.d0.a;     // Catch: Throwable -> L18 Exception -> L20
        String r15 = String.format("%s/activities", Arrays.copyOf(new Object[]{r13}, 1));     // Catch: Throwable -> L18 Exception -> L20
        Intrinsics.checkNotNullExpressionValue(r15, "java.lang.String.format(format, *args)");     // Catch: Throwable -> L18 Exception -> L20
        GraphRequest r16 = w.a(null, r15, r14, null);     // Catch: Throwable -> L18 Exception -> L20
        if (r6 == 0) goto L13;
        return;
    L13:
        if (r16.k().b() != null) goto L30;
        SharedPreferences.Editor r17 = r1.edit();     // Catch: Throwable -> L18 Exception -> L20
        r17.putLong(r3, System.currentTimeMillis());     // Catch: Throwable -> L18 Exception -> L20
        r17.apply();     // Catch: Throwable -> L18 Exception -> L20
        com.facebook.internal.n0.a r18 = com.facebook.internal.n0.e;     // Catch: Throwable -> L18 Exception -> L20
        LoggingBehavior r19 = LoggingBehavior.APP_EVENTS;     // Catch: Throwable -> L18 Exception -> L20
        String r5 = b;     // Catch: Throwable -> L18 Exception -> L20
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");     // Catch: Throwable -> L18 Exception -> L20
        r18.b(r19, r5, "MOBILE_APP_INSTALL has been logged");     // Catch: Throwable -> L18 Exception -> L20
        return;
    L30:
        return;
    L15:
        e = move-exception;
        throw new FacebookException("An error occurred while publishing install.", e);     // Catch: Throwable -> L18 Exception -> L20
    L20:
        e = move-exception;
        z0.k0("Facebook-publish", e);     // Catch: Throwable -> L18
        return;
    L18:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmStatic
    @VisibleForTesting
    public static final void M(@NotNull Context r4, @NotNull final String r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(w.class) == false) goto L20;
        return;
    L20:
        Intrinsics.checkNotNullParameter(r4, "context");     // Catch: Throwable -> L17
        Intrinsics.checkNotNullParameter(r5, "applicationId");     // Catch: Throwable -> L17
        final Context r6 = r4.getApplicationContext();     // Catch: Throwable -> L17
        if (r6 != null) goto L8;
        return;
    L8:
        com.facebook.internal.s r1 = com.facebook.internal.s.a;     // Catch: Throwable -> L17
        if (com.facebook.internal.s.d("app_events_killswitch", m(), false) == true) goto L11;
        u().execute(new v(r6, r5));     // Catch: Throwable -> L17
    L11:
        FeatureManager r7 = FeatureManager.a;     // Catch: Throwable -> L17
        if (FeatureManager.g(FeatureManager.Feature.OnDeviceEventProcessing) == true) goto L14;
        return;
    L14:
        if (com.facebook.appevents.ondeviceprocessing.c.d() == false) goto L23;
        com.facebook.appevents.ondeviceprocessing.c.g(r5, "com.facebook.sdk.attributionTracking");     // Catch: Throwable -> L17
        return;
    L23:
        return;
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, w.class);
    }

    private static final void N(Context r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "$applicationContext");
        Intrinsics.checkNotNullParameter(r2, "$applicationId");
        a.L(r1, r2);
    }

    @Deprecated
    @JvmStatic
    public static final synchronized void O(@NotNull Context r2) {
        monitor-enter(w.class);
        Intrinsics.checkNotNullParameter(r2, "applicationContext");     // Catch: Throwable -> L7
        P(r2, null);     // Catch: Throwable -> L7
        monitor-exit(w.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Deprecated
    @JvmStatic
    public static final synchronized void P(@NotNull Context r5, @Nullable final b r6) {
        monitor-enter(w.class);
        Intrinsics.checkNotNullParameter(r5, "applicationContext");     // Catch: Throwable -> L57
        AtomicBoolean r1 = t;     // Catch: Throwable -> L57
        if (r1.get() == false) goto L11;
        if (r6 == null) goto L9;
        r6.a();     // Catch: Throwable -> L57
    L9:
        monitor-exit(w.class);
        return;
    L11:
        boolean r2 = false;
        a1.g(r5, false);     // Catch: Throwable -> L57
        a1.i(r5, false);     // Catch: Throwable -> L57
        Context r3 = r5.getApplicationContext();     // Catch: Throwable -> L57
        Intrinsics.checkNotNullExpressionValue(r3, "applicationContext.applicationContext");     // Catch: Throwable -> L57
        m = r3;     // Catch: Throwable -> L57
        AppEventsLogger.b.b(r5);     // Catch: Throwable -> L57
        Context r7 = m;     // Catch: Throwable -> L57
        if (r7 == null) goto L55;
        K(r7);     // Catch: Throwable -> L57
        String r8 = e;     // Catch: Throwable -> L57
        if (r8 != null) goto L17;
    L20:
        boolean r9 = true;
    L21:
        if (r9 == true) goto L54;
        String r10 = g;     // Catch: Throwable -> L57
        if (r10 != null) goto L25;
    L26:
        r2 = true;
    L27:
        if (r2 == true) goto L52;
        r1.set(true);     // Catch: Throwable -> L57
        if (o() == false) goto L31;
        j();     // Catch: Throwable -> L57
    L31:
        Context r11 = m;     // Catch: Throwable -> L57
        if (r11 != null) goto L34;
        Intrinsics.x("applicationContext");     // Catch: Throwable -> L57
        throw null;     // Catch: Throwable -> L57
    L34:
        if ((r11 instanceof Application) == true) goto L36;
    L42:
        FetchedAppSettingsManager.h();     // Catch: Throwable -> L57
        q0.E();     // Catch: Throwable -> L57
        BoltsMeasurementEventListener.a r12 = BoltsMeasurementEventListener.b;     // Catch: Throwable -> L57
        Context r4 = m;     // Catch: Throwable -> L57
        if (r4 == null) goto L47;
        r12.a(r4);     // Catch: Throwable -> L57
        l = new com.facebook.internal.m0(new n());     // Catch: Throwable -> L57
        FeatureManager r13 = FeatureManager.a;     // Catch: Throwable -> L57
        FeatureManager.a(FeatureManager.Feature.Instrument, new o());     // Catch: Throwable -> L57
        FeatureManager.a(FeatureManager.Feature.AppEvents, new p());     // Catch: Throwable -> L57
        FeatureManager.a(FeatureManager.Feature.ChromeCustomTabsPrefetching, new q());     // Catch: Throwable -> L57
        FeatureManager.a(FeatureManager.Feature.IgnoreAppSwitchToLoggedOut, new r());     // Catch: Throwable -> L57
        FeatureManager.a(FeatureManager.Feature.BypassAppSwitch, new s());     // Catch: Throwable -> L57
        FutureTask r14 = new FutureTask(new t(r6));     // Catch: Throwable -> L57
        u().execute(r14);     // Catch: Throwable -> L57
        monitor-exit(w.class);
        return;
    L47:
        Intrinsics.x("applicationContext");     // Catch: Throwable -> L57
        throw null;     // Catch: Throwable -> L57
    L36:
        if (n0.f() == false) goto L42;
        com.facebook.appevents.internal.f r15 = com.facebook.appevents.internal.f.a;     // Catch: Throwable -> L57
        Context r16 = m;     // Catch: Throwable -> L57
        if (r16 == null) goto L40;
        com.facebook.appevents.internal.f.x((Application) r16, e);     // Catch: Throwable -> L57
        goto L42
    L40:
        Intrinsics.x("applicationContext");     // Catch: Throwable -> L57
        throw null;     // Catch: Throwable -> L57
    L52:
        throw new FacebookException("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");     // Catch: Throwable -> L57
    L25:
        if (r10.length() != 0) goto L27;
    L54:
        throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");     // Catch: Throwable -> L57
    L17:
        if (r8.length() == 0) goto L20;
        r9 = false;
        goto L21
    L55:
        Intrinsics.x("applicationContext");     // Catch: Throwable -> L57
        throw null;     // Catch: Throwable -> L57
    L57:
        th = move-exception;
        throw th;
    }

    private static final File Q() {
        Context r0 = m;
        if (r0 != null) goto L5;
        Intrinsics.x("applicationContext");
        throw null;
    L5:
        return r0.getCacheDir();
    }

    private static final void R(boolean r0) {
        if (r0 == false) goto L5;
        com.facebook.internal.instrument.f.d();
        return;
    }

    private static final void S(boolean r0) {
        if (r0 == false) goto L5;
        com.facebook.appevents.a0.a();
        return;
    }

    private static final void T(boolean r0) {
        if (r0 == false) goto L5;
        q = true;
        return;
    }

    private static final void U(boolean r0) {
        if (r0 == false) goto L5;
        r = true;
        return;
    }

    private static final void V(boolean r0) {
        if (r0 == false) goto L5;
        s = true;
        return;
    }

    private static final Void W(b r2) {
        f.f.e().j();
        e0.d.a().d();
        if (AccessToken.Companion.k() == false) goto L7;
        Profile.b r0 = Profile.Companion;
        if (r0.b() != null) goto L7;
        r0.a();
    L7:
        if (r2 == null) goto L10;
        r2.a();
    L10:
        AppEventsLogger.a r3 = AppEventsLogger.b;
        r3.e(l(), e);
        n0.n();
        Context r1 = l().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r1, "getApplicationContext().applicationContext");
        r3.f(r1).a();
        return null;
    }

    @JvmStatic
    public static final void X(boolean r1) {
        n0.s(r1);
        if (r1 == false) goto L6;
        Application r2 = (Application) l();
        com.facebook.appevents.internal.f r0 = com.facebook.appevents.internal.f.a;
        com.facebook.appevents.internal.f.x(r2, m());
        return;
    }

    @JvmStatic
    public static final void Y(@NotNull Executor r1) {
        Intrinsics.checkNotNullParameter(r1, "executor");
        ReentrantLock r0 = o;
        r0.lock();
        d = r1;     // Catch: Throwable -> L6
        Unit r2 = Unit.a;     // Catch: Throwable -> L6
        r0.unlock();
        return;
    L6:
        th = move-exception;
        r0.unlock();
        throw th;
    }

    public static /* synthetic */ void a(boolean r0) {
        R(r0);
    }

    public static /* synthetic */ void b(boolean r0) {
        U(r0);
    }

    public static /* synthetic */ void c(boolean r0) {
        V(r0);
    }

    public static /* synthetic */ Void d(b r0) {
        return W(r0);
    }

    public static /* synthetic */ void e(boolean r0) {
        S(r0);
    }

    public static /* synthetic */ void f(Context r0, String r1) {
        N(r0, r1);
    }

    public static /* synthetic */ void g(boolean r0) {
        T(r0);
    }

    public static /* synthetic */ File h() {
        return Q();
    }

    public static /* synthetic */ GraphRequest i(AccessToken r0, String r1, JSONObject r2, GraphRequest.b r3) {
        return D(r0, r1, r2, r3);
    }

    @JvmStatic
    public static final void j() {
        x = true;
    }

    @JvmStatic
    public static final boolean k() {
        return n0.d();
    }

    @JvmStatic
    @NotNull
    public static final Context l() {
        a1.o();
        Context r0 = m;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("applicationContext");
        throw null;
    }

    @JvmStatic
    @NotNull
    public static final String m() {
        a1.o();
        String r0 = e;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    @JvmStatic
    @Nullable
    public static final String n() {
        a1.o();
        return f;
    }

    @JvmStatic
    public static final boolean o() {
        return n0.e();
    }

    @JvmStatic
    public static final boolean p() {
        return n0.f();
    }

    @JvmStatic
    @Nullable
    public static final File q() {
        a1.o();
        com.facebook.internal.m0<File> r0 = l;
        if (r0 != null) goto L5;
        Intrinsics.x("cacheDir");
        throw null;
    L5:
        return r0.c();
    }

    @JvmStatic
    public static final int r() {
        a1.o();
        return n;
    }

    @JvmStatic
    @NotNull
    public static final String s() {
        a1.o();
        String r0 = g;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new FacebookException("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    @JvmStatic
    public static final boolean t() {
        return n0.g();
    }

    @JvmStatic
    @NotNull
    public static final Executor u() {
        ReentrantLock r0 = o;
        r0.lock();
    L12:
        th = move-exception;
        r0.unlock();
        throw th;
    L4:
        if (d != null) goto L6;
        d = AsyncTask.THREAD_POOL_EXECUTOR;     // Catch: Throwable -> L12
    L6:
        Unit r1 = Unit.a;     // Catch: Throwable -> L12
        r0.unlock();
        Executor r2 = d;
        if (r2 == null) goto L11;
        return r2;
    L11:
        throw new IllegalStateException("Required value was null.".toString());
    }

    @JvmStatic
    @NotNull
    public static final String v() {
        return v;
    }

    @JvmStatic
    @NotNull
    public static final String w() {
        return "fb.gg";
    }

    @JvmStatic
    @NotNull
    public static final String x() {
        z0 r0 = z0.a;
        String r1 = b;
        kotlin.jvm.internal.d0 r2 = kotlin.jvm.internal.d0.a;
        String r3 = String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{p}, 1));
        Intrinsics.checkNotNullExpressionValue(r3, "java.lang.String.format(format, *args)");
        z0.l0(r1, r3);
        return p;
    }

    @JvmStatic
    @NotNull
    public static final String y() {
        AccessToken r0 = AccessToken.Companion.i();
        if (r0 == null) goto L5;
        String r1 = r0.getGraphDomain();
    L7:
        return z0.F(r1);
    L5:
        r1 = null;
        goto L7
    }

    @JvmStatic
    @NotNull
    public static final String z() {
        return u;
    }
}
