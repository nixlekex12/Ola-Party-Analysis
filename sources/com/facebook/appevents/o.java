package com.facebook.appevents;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.integrity.ProtectedModeManager;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.a1;
import com.facebook.internal.j0;
import com.facebook.internal.n0;
import com.facebook.internal.z0;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class o {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final String d = null;

    @Nullable
    private static ScheduledThreadPoolExecutor e;

    @NotNull
    private static AppEventsLogger.FlushBehavior f;

    @NotNull
    private static final Object g = null;

    @Nullable
    private static String h;
    private static boolean i;

    @Nullable
    private static String j;

    @NotNull
    private final String a;

    @NotNull
    private AccessTokenAppIdPair b;

    @Metadata
    public static final class a {

        /* JADX INFO: renamed from: com.facebook.appevents.o$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0322a implements j0.a {
            C0322a() {
            }

            @Override // com.facebook.internal.j0.a
            public void a(@Nullable String r2) {
                o.c.t(r2);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a() {
            p();
        }

        public static /* synthetic */ void b(Context r0, o r1) {
            n(r0, r1);
        }

        public static final /* synthetic */ void c(a r0) {
            r0.o();
        }

        public static final /* synthetic */ void d(a r0, AppEvent r1, AccessTokenAppIdPair r2) {
            r0.q(r1, r2);
        }

        public static final /* synthetic */ void e(a r0, String r1) {
            r0.r(r1);
        }

        private static final void n(Context r13, o r14) {
            Intrinsics.checkNotNullParameter(r13, "$context");
            Intrinsics.checkNotNullParameter(r14, "$logger");
            Bundle r0 = new Bundle();
            String[] r1 = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", "com.android.vending.billing.IInAppBillingService"};
            String[] r2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
            int r5 = 0;
            int r6 = 0;
        L3:
            int r7 = r5 + 1;
            String r8 = r1[r5];
            String r9 = r2[r5];
            Class.forName(r8);     // Catch: ClassNotFoundException -> L6
            r0.putInt(r9, 1);     // Catch: ClassNotFoundException -> L6
            r6 = r6 | (1 << r5);
        L7:
            if (r7 > 10) goto L8;
            r5 = r7;
            goto L3
        L8:
            SharedPreferences r15 = r13.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (r15.getInt("kitsBitmask", 0) == r6) goto L16;
            r15.edit().putInt("kitsBitmask", r6).apply();
            r14.o("fb_sdk_initialize", null, r0);
            return;
        }

        private final void o() {
            Object r0 = o.e();
            monitor-enter(r0);
        L16:
            th = move-exception;
            throw th;
        L5:
            if (o.b() == null) goto L8;
            monitor-exit(r0);
            return;
        L8:
            o.i(new com.yy.base.taskexecutor.hook.c(1, "\u200bcom.facebook.appevents.AppEventsLoggerImpl$Companion", "com.facebook.appevents.AppEventsLoggerImpl$Companion#initializeTimersIfNeeded"));     // Catch: Throwable -> L16
            Unit r1 = Unit.a;     // Catch: Throwable -> L16
            monitor-exit(r0);
            Runnable r3 = new m();
            ScheduledThreadPoolExecutor r2 = o.b();
            if (r2 == null) goto L15;
            r2.scheduleAtFixedRate(r3, 0, 86400, TimeUnit.SECONDS);
            return;
        L15:
            throw new IllegalStateException("Required value was null.".toString());
        }

        private static final void p() {
            HashSet r0 = new HashSet();
            Iterator<AccessTokenAppIdPair> r1 = k.p().iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            r0.add(r1.next().getApplicationId());
            goto L4
        L6:
            Iterator r2 = r0.iterator();
        L8:
            if (r2.hasNext() == false) goto L10;
            FetchedAppSettingsManager.q((String) r2.next(), true);
            goto L8
        }

        private final void q(AppEvent r3, AccessTokenAppIdPair r4) {
            k.g(r4, r3);
            FeatureManager r0 = FeatureManager.a;
            if (FeatureManager.g(FeatureManager.Feature.OnDevicePostInstallEventProcessing) == false) goto L8;
            if (com.facebook.appevents.ondeviceprocessing.c.d() == false) goto L8;
            com.facebook.appevents.ondeviceprocessing.c.e(r4.getApplicationId(), r3);
        L8:
            if (r3.getIsImplicit() == false) goto L10;
            return;
        L10:
            if (o.f() == false) goto L12;
            return;
        L12:
            if (Intrinsics.c(r3.getName(), "fb_mobile_activate_app") == false) goto L14;
            o.g(true);
            return;
        L14:
            n0.e.b(LoggingBehavior.APP_EVENTS, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
        }

        private final void r(String r4) {
            n0.e.b(LoggingBehavior.DEVELOPER_ERRORS, "AppEvents", r4);
        }

        @JvmStatic
        public final void f(@NotNull Application r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r2, "application");
            if (com.facebook.w.H() == false) goto L10;
            b.d();
            f0.e();
            if (r3 != null) goto L7;
            r3 = com.facebook.w.m();
        L7:
            com.facebook.w.M(r2, r3);
            com.facebook.appevents.internal.f.x(r2, r3);
            return;
        L10:
            throw new FacebookException("The Facebook sdk must be initialized before calling activateApp");
        }

        public final void g() {
            if (j() == AppEventsLogger.FlushBehavior.EXPLICIT_ONLY) goto L6;
            k r0 = k.a;
            k.l(FlushReason.EAGER_FLUSHING_EVENT);
            return;
        }

        @JvmStatic
        @NotNull
        public final Executor h() {
            if (o.b() != null) goto L5;
            o();
        L5:
            ScheduledThreadPoolExecutor r0 = o.b();
            if (r0 == null) goto L9;
            return r0;
        L9:
            throw new IllegalStateException("Required value was null.".toString());
        }

        @JvmStatic
        @NotNull
        public final String i(@NotNull Context r6) {
            Intrinsics.checkNotNullParameter(r6, "context");
            if (o.a() != null) goto L17;
            Object r0 = o.e();
            monitor-enter(r0);
        L14:
            th = move-exception;
            throw th;
        L7:
            if (o.a() != null) goto L11;
            o.h(r6.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null));     // Catch: Throwable -> L14
            if (o.a() != null) goto L11;
            UUID r3 = UUID.randomUUID();     // Catch: Throwable -> L14
            Intrinsics.checkNotNullExpressionValue(r3, "randomUUID()");     // Catch: Throwable -> L14
            o.h(Intrinsics.o("XZ", r3));     // Catch: Throwable -> L14
            r6.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", o.a()).apply();     // Catch: Throwable -> L14
        L11:
            Unit r7 = Unit.a;     // Catch: Throwable -> L14
            monitor-exit(r0);
        L17:
            String r8 = o.a();
            if (r8 == null) goto L21;
            return r8;
        L21:
            throw new IllegalStateException("Required value was null.".toString());
        }

        @JvmStatic
        @NotNull
        public final AppEventsLogger.FlushBehavior j() {
            Object r0 = o.e();
            monitor-enter(r0);
            AppEventsLogger.FlushBehavior r1 = o.c();     // Catch: Throwable -> L7
            monitor-exit(r0);
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @JvmStatic
        @Nullable
        public final String k() {
            j0 r0 = j0.a;
            j0.d(new C0322a());
            return com.facebook.w.l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("install_referrer", null);
        }

        @JvmStatic
        @Nullable
        public final String l() {
            Object r0 = o.e();
            monitor-enter(r0);
            String r1 = o.d();     // Catch: Throwable -> L7
            monitor-exit(r0);
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @JvmStatic
        public final void m(@NotNull final Context r3, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r3, "context");
            if (com.facebook.w.p() == true) goto L5;
            return;
        L5:
            final o r0 = new o(r3, r4, null);
            ScheduledThreadPoolExecutor r5 = o.b();
            if (r5 == null) goto L10;
            r5.execute(new n(r3, r0));
            return;
        L10:
            throw new IllegalStateException("Required value was null.".toString());
        }

        @JvmStatic
        public final void s() {
            k.s();
        }

        @JvmStatic
        public final void t(@Nullable String r4) {
            SharedPreferences r0 = com.facebook.w.l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (r4 == null) goto L6;
            r0.edit().putString("install_referrer", r4).apply();
            return;
        }
    }

    static {
        c = new a(null);
        String r0 = o.class.getCanonicalName();
        if (r0 != null) goto L5;
        r0 = "com.facebook.appevents.AppEventsLoggerImpl";
    L5:
        d = r0;
        f = AppEventsLogger.FlushBehavior.AUTO;
        g = new Object();
    }

    public o(@Nullable Context r1, @Nullable String r2, @Nullable AccessToken r3) {
        this(z0.u(r1), r2, r3);
    }

    public o(@NotNull String r2, @Nullable String r3, @Nullable AccessToken r4) {
        Intrinsics.checkNotNullParameter(r2, "activityName");
        a1.o();
        this.a = r2;
        if (r4 != null) goto L5;
        r4 = AccessToken.Companion.i();
    L5:
        if (r4 != null) goto L7;
    L12:
        if (r3 != null) goto L15;
        z0 r5 = z0.a;
        r3 = z0.K(com.facebook.w.l());
    L15:
        if (r3 == null) goto L20;
        AccessTokenAppIdPair r6 = new AccessTokenAppIdPair(null, r3);
    L17:
        this.b = r6;
        a.c(c);
        return;
    L20:
        throw new IllegalStateException("Required value was null.".toString());
    L7:
        if (r4.isExpired() == true) goto L12;
        if (r3 != null) goto L10;
    L11:
        r6 = new AccessTokenAppIdPair(r4);
        goto L17
    L10:
        if (Intrinsics.c(r3, r4.getApplicationId()) == false) goto L12;
        goto L11
    }

    public static final /* synthetic */ String a() {
        if (com.facebook.internal.instrument.crashshield.a.d(o.class) == false) goto L10;
        return null;
    L10:
        return h;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, o.class);
        return null;
    }

    public static final /* synthetic */ ScheduledThreadPoolExecutor b() {
        if (com.facebook.internal.instrument.crashshield.a.d(o.class) == false) goto L10;
        return null;
    L10:
        return e;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, o.class);
        return null;
    }

    public static final /* synthetic */ AppEventsLogger.FlushBehavior c() {
        if (com.facebook.internal.instrument.crashshield.a.d(o.class) == false) goto L10;
        return null;
    L10:
        return f;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, o.class);
        return null;
    }

    public static final /* synthetic */ String d() {
        if (com.facebook.internal.instrument.crashshield.a.d(o.class) == false) goto L10;
        return null;
    L10:
        return j;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, o.class);
        return null;
    }

    public static final /* synthetic */ Object e() {
        if (com.facebook.internal.instrument.crashshield.a.d(o.class) == false) goto L10;
        return null;
    L10:
        return g;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, o.class);
        return null;
    }

    public static final /* synthetic */ boolean f() {
        if (com.facebook.internal.instrument.crashshield.a.d(o.class) == false) goto L10;
        return false;
    L10:
        return i;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, o.class);
        return false;
    }

    public static final /* synthetic */ void g(boolean r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(o.class) == false) goto L10;
        return;
    L10:
        i = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, o.class);
    }

    public static final /* synthetic */ void h(String r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(o.class) == false) goto L10;
        return;
    L10:
        h = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, o.class);
    }

    public static final /* synthetic */ void i(ScheduledThreadPoolExecutor r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(o.class) == false) goto L10;
        return;
    L10:
        e = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, o.class);
    }

    public final void j() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        k r0 = k.a;     // Catch: Throwable -> L7
        k.l(FlushReason.EXPLICIT);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void k(@Nullable String r8, double r9, @Nullable Bundle r11) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        m(r8, Double.valueOf(r9), r11, false, com.facebook.appevents.internal.f.m());     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void l(@Nullable String r8, @Nullable Bundle r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L11;
        return;
    L11:
        m(r8, null, r9, false, com.facebook.appevents.internal.f.m());     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void m(@Nullable String r15, @Nullable Double r16, @Nullable Bundle r17, boolean r18, @Nullable UUID r19) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L5;
        return;
    L5:
        if (r15 == null) goto L36;
    L28:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L7:
        if (r15.length() != 0) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == true) goto L37;
        com.facebook.internal.s r3 = com.facebook.internal.s.a;     // Catch: Throwable -> L28
        if (com.facebook.internal.s.d("app_events_killswitch", com.facebook.w.m(), false) == false) goto L18;
        n0.e.c(LoggingBehavior.APP_EVENTS, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", new Object[]{r15});     // Catch: Throwable -> L28
        return;
    L18:
        if (com.facebook.appevents.integrity.a.b(r15) == false) goto L32;
        return;
    L32:
        com.facebook.appevents.integrity.c.h(r17, r15);     // Catch: FacebookException -> L23 JSONException -> L25 Throwable -> L28
        ProtectedModeManager.e(r17);     // Catch: FacebookException -> L23 JSONException -> L25 Throwable -> L28
        a.d(c, new AppEvent(this.a, r15, r16, r17, r18, com.facebook.appevents.internal.f.o(), r19), this.b);     // Catch: FacebookException -> L23 JSONException -> L25 Throwable -> L28
    L35:
        return;
    L23:
        e = move-exception;
        n0.e.c(LoggingBehavior.APP_EVENTS, "AppEvents", "Invalid app event: %s", new Object[]{e.toString()});     // Catch: Throwable -> L28
        return;
    L25:
        e = move-exception;
        n0.e.c(LoggingBehavior.APP_EVENTS, "AppEvents", "JSON encoding for app event failed: '%s'", new Object[]{e.toString()});     // Catch: Throwable -> L28
        return;
    L37:
        return;
    L9:
        r2 = false;
        goto L10
    }

    public final void n(@Nullable String r4, @Nullable String r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Bundle r0 = new Bundle();     // Catch: Throwable -> L7
        r0.putString("_is_suggested_event", "1");     // Catch: Throwable -> L7
        r0.putString("_button_text", r5);     // Catch: Throwable -> L7
        l(r4, r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void o(@Nullable String r8, @Nullable Double r9, @Nullable Bundle r10) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L11;
        return;
    L11:
        m(r8, r9, r10, true, com.facebook.appevents.internal.f.m());     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void p(@Nullable String r7, @Nullable BigDecimal r8, @Nullable Currency r9, @Nullable Bundle r10) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L17;
        return;
    L17:
        if (r8 == null) goto L12;
        if (r9 == null) goto L12;
        if (r10 != null) goto L10;
        r10 = new Bundle();     // Catch: Throwable -> L14
    L10:
        Bundle r3 = r10;
        r3.putString("fb_currency", r9.getCurrencyCode());     // Catch: Throwable -> L14
        m(r7, Double.valueOf(r8.doubleValue()), r3, true, com.facebook.appevents.internal.f.m());     // Catch: Throwable -> L14
        return;
    L12:
        z0 r11 = z0.a;     // Catch: Throwable -> L14
        z0.l0(d, "purchaseAmount and currency cannot be null");     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void q(@Nullable BigDecimal r7, @Nullable Currency r8, @Nullable Bundle r9, boolean r10) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L19;
        return;
    L19:
        if (r7 != null) goto L10;
        a.e(c, "purchaseAmount cannot be null");     // Catch: Throwable -> L8
        return;
    L10:
        if (r8 != null) goto L13;
        a.e(c, "currency cannot be null");     // Catch: Throwable -> L8
        return;
    L13:
        if (r9 != null) goto L15;
        r9 = new Bundle();     // Catch: Throwable -> L8
    L15:
        Bundle r3 = r9;
        r3.putString("fb_currency", r8.getCurrencyCode());     // Catch: Throwable -> L8
        m("fb_mobile_purchase", Double.valueOf(r7.doubleValue()), r3, r10, com.facebook.appevents.internal.f.m());     // Catch: Throwable -> L8
        c.g();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void r(@Nullable BigDecimal r2, @Nullable Currency r3, @Nullable Bundle r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L11;
        return;
    L11:
        q(r2, r3, r4, true);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
