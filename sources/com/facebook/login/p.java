package com.facebook.login;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.appevents.c0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class p {

    @NotNull
    public static final a d = null;
    private static final ScheduledExecutorService e = null;

    @NotNull
    private final String a;

    @NotNull
    private final c0 b;

    @Nullable
    private String c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ Bundle a(a r0, String r1) {
            return r0.b(r1);
        }

        private final Bundle b(String r5) {
            Bundle r0 = new Bundle();
            r0.putLong("1_timestamp_ms", System.currentTimeMillis());
            r0.putString("0_auth_logger_id", r5);
            r0.putString("3_method", "");
            r0.putString("2_result", "");
            r0.putString("5_error_message", "");
            r0.putString("4_error_code", "");
            r0.putString("6_extras", "");
            return r0;
        }
    }

    static {
        d = new a(null);
        e = com.yy.base.taskexecutor.hook.a.j("\u200bcom.facebook.login.LoginLogger", "com.facebook.login.LoginLogger#<clinit>");
    }

    public p(@NotNull Context r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "applicationId");
        this.a = r3;
        this.b = new c0(r2, r3);
        PackageManager r4 = r2.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L9
        if (r4 == null) goto L12;
        PackageInfo r5 = r4.getPackageInfo("com.facebook.katana", 0);     // Catch: PackageManager.NameNotFoundException -> L9
        if (r5 == null) goto L13;
        this.c = r5.versionName;     // Catch: PackageManager.NameNotFoundException -> L9
        return;
    L13:
        return;
    L12:
        return;
    }

    public static /* synthetic */ void a(p r0, Bundle r1) {
        h(r0, r1);
    }

    private final void g(String r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        final Bundle r6 = a.a(d, r5);     // Catch: Throwable -> L7
        Runnable r0 = new o(this, r6);     // Catch: Throwable -> L7
        e.schedule(r0, 5, TimeUnit.SECONDS);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private static final void h(p r2, Bundle r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(p.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "this$0");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r3, "$bundle");     // Catch: Throwable -> L7
        r2.b.g("fb_mobile_login_heartbeat", r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, p.class);
    }

    public static /* synthetic */ void k(p r1, String r2, String r3, String r4, int r5, Object r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(p.class) == false) goto L6;
        return;
    L6:
        if ((r5 & 4) == 0) goto L13;
        r4 = "";
    L13:
        r1.j(r2, r3, r4);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, p.class);
    }

    @NotNull
    public final String b() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        return this.a;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmOverloads
    public final void c(@Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable Map<String, String> r7, @Nullable String r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L30;
        return;
    L30:
        Bundle r9 = a.a(d, r2);     // Catch: Throwable -> L27
        if (r4 == null) goto L8;
        r9.putString("2_result", r4);     // Catch: Throwable -> L27
    L8:
        if (r5 == null) goto L10;
        r9.putString("5_error_message", r5);     // Catch: Throwable -> L27
    L10:
        if (r6 == null) goto L12;
        r9.putString("4_error_code", r6);     // Catch: Throwable -> L27
    L12:
        if (r7 != null) goto L14;
    L25:
        r9.putString("3_method", r3);     // Catch: Throwable -> L27
        this.b.g(r8, r9);     // Catch: Throwable -> L27
        return;
    L14:
        if ((!r7.isEmpty()) == false) goto L25;
        LinkedHashMap r10 = new LinkedHashMap();     // Catch: Throwable -> L27
        Iterator<Map.Entry<String, String>> r11 = r7.entrySet().iterator();     // Catch: Throwable -> L27
    L17:
        if (r11.hasNext() == false) goto L24;
        Map.Entry<String, String> r12 = r11.next();     // Catch: Throwable -> L27
        if (r12.getKey() == null) goto L21;
        boolean r0 = true;
    L22:
        if (r0 == false) goto L17;
        r10.put(r12.getKey(), r12.getValue());     // Catch: Throwable -> L27
        goto L17
    L21:
        r0 = false;
        goto L22
    L24:
        r9.putString("6_extras", new JSONObject(r10).toString());     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmOverloads
    public final void d(@Nullable String r2, @Nullable String r3, @Nullable String r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Bundle r5 = a.a(d, r2);     // Catch: Throwable -> L7
        r5.putString("3_method", r3);     // Catch: Throwable -> L7
        this.b.g(r4, r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmOverloads
    public final void e(@Nullable String r2, @Nullable String r3, @Nullable String r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Bundle r5 = a.a(d, r2);     // Catch: Throwable -> L7
        r5.putString("3_method", r3);     // Catch: Throwable -> L7
        this.b.g(r4, r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmOverloads
    public final void f(@Nullable String r4, @NotNull Map<String, String> r5, @Nullable LoginClient.Result.Code r6, @Nullable Map<String, String> r7, @Nullable Exception r8, @Nullable String r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L38;
        return;
    L38:
        Intrinsics.checkNotNullParameter(r5, "loggingExtras");     // Catch: Throwable -> L35
        Bundle r0 = a.a(d, r4);     // Catch: Throwable -> L35
        if (r6 == null) goto L8;
        r0.putString("2_result", r6.getLoggingValue());     // Catch: Throwable -> L35
    L8:
        JSONObject r1 = null;
        if (r8 != null) goto L11;
        String r2 = null;
    L12:
        if (r2 == null) goto L15;
        r0.putString("5_error_message", r8.getMessage());     // Catch: Throwable -> L35
    L15:
        if ((!r5.isEmpty()) == false) goto L17;
        r1 = new JSONObject(r5);     // Catch: Throwable -> L35
    L17:
        if (r7 == null) goto L29;
        if (r1 == null) goto L20;
    L40:
        Iterator<Map.Entry<String, String>> r10 = r7.entrySet().iterator();     // Catch: JSONException -> L28 Throwable -> L35
    L23:
        if (r10.hasNext() == false) goto L29;
        Map.Entry<String, String> r11 = r10.next();     // Catch: JSONException -> L28 Throwable -> L35
        String r12 = r11.getKey();     // Catch: JSONException -> L28 Throwable -> L35
        String r13 = r11.getValue();     // Catch: JSONException -> L28 Throwable -> L35
        if (r12 == null) goto L23;
        r1.put(r12, r13);     // Catch: JSONException -> L28 Throwable -> L35
    L20:
        r1 = new JSONObject();     // Catch: Throwable -> L35
    L29:
        if (r1 == null) goto L31;
        r0.putString("6_extras", r1.toString());     // Catch: Throwable -> L35
    L31:
        this.b.g(r9, r0);     // Catch: Throwable -> L35
        if (r6 != LoginClient.Result.Code.SUCCESS) goto L47;
        g(r4);     // Catch: Throwable -> L35
        return;
    L47:
        return;
    L11:
        r2 = r8.getMessage();     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmOverloads
    public final void i(@NotNull LoginClient.Request r6, @Nullable String r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L19;
        return;
    L19:
        Intrinsics.checkNotNullParameter(r6, "pendingLoginRequest");     // Catch: Throwable -> L15
        Bundle r0 = a.a(d, r6.getAuthId());     // Catch: Throwable -> L15
        JSONObject r1 = new JSONObject();     // Catch: JSONException -> L18 Throwable -> L15
        r1.put("login_behavior", r6.getLoginBehavior().toString());     // Catch: JSONException -> L18 Throwable -> L15
        r1.put("request_code", LoginClient.Companion.b());     // Catch: JSONException -> L18 Throwable -> L15
        r1.put("permissions", TextUtils.join(",", r6.getPermissions()));     // Catch: JSONException -> L18 Throwable -> L15
        r1.put("default_audience", r6.getDefaultAudience().toString());     // Catch: JSONException -> L18 Throwable -> L15
        r1.put("isReauthorize", r6.isRerequest());     // Catch: JSONException -> L18 Throwable -> L15
        String r2 = this.c;     // Catch: JSONException -> L18 Throwable -> L15
        if (r2 == null) goto L10;
        r1.put("facebookVersion", r2);     // Catch: JSONException -> L18 Throwable -> L15
    L10:
        if (r6.getLoginTargetApp() == null) goto L12;
        r1.put("target_app", r6.getLoginTargetApp().toString());     // Catch: JSONException -> L18 Throwable -> L15
    L12:
        r0.putString("6_extras", r1.toString());     // Catch: JSONException -> L18 Throwable -> L15
    L13:
        this.b.g(r7, r0);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmOverloads
    public final void j(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Bundle r0 = a.a(d, "");     // Catch: Throwable -> L7
        r0.putString("2_result", LoginClient.Result.Code.ERROR.getLoggingValue());     // Catch: Throwable -> L7
        r0.putString("5_error_message", r5);     // Catch: Throwable -> L7
        r0.putString("3_method", r6);     // Catch: Throwable -> L7
        this.b.g(r4, r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
