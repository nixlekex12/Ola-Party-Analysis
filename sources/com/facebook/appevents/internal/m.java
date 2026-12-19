package com.facebook.appevents.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.c0;
import com.facebook.internal.n0;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class m {

    @NotNull
    public static final m a = null;
    private static final String b = null;

    @NotNull
    private static final long[] c = null;

    static {
        a = new m();
        b = m.class.getCanonicalName();
        c = new long[]{300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};
    }

    private m() {
    }

    private final String a(Context r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L20;
        return null;
    L20:
        PackageManager r0 = r9.getPackageManager();     // Catch: Throwable -> L16 Exception -> L19
        String r2 = Intrinsics.o("PCKGCHKSUM;", r0.getPackageInfo(r9.getPackageName(), 0).versionName);     // Catch: Throwable -> L16 Exception -> L19
        SharedPreferences r4 = r9.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);     // Catch: Throwable -> L16 Exception -> L19
        String r5 = r4.getString(r2, null);     // Catch: Throwable -> L16 Exception -> L19
        if (r5 != null) goto L8;
    L10:
        String r6 = k.b(r9, null);     // Catch: Throwable -> L16 Exception -> L19
        if (r6 != null) goto L14;
        ApplicationInfo r10 = r0.getApplicationInfo(r9.getPackageName(), 0);     // Catch: Throwable -> L16 Exception -> L19
        Intrinsics.checkNotNullExpressionValue(r10, "pm.getApplicationInfo(context.packageName, 0)");     // Catch: Throwable -> L16 Exception -> L19
        r6 = k.a(r10.sourceDir);     // Catch: Throwable -> L16 Exception -> L19
    L14:
        r4.edit().putString(r2, r6).apply();     // Catch: Throwable -> L16 Exception -> L19
        goto L23
    L22:
        return r6;
    L8:
        if (r5.length() != 32) goto L10;
        return r5;
    L16:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    L23:
        return null;
    }

    @JvmStatic
    public static final int b(long r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(m.class) == false) goto L5;
        return 0;
    L5:
        int r1 = 0;
    L16:
        long[] r3 = c;     // Catch: Throwable -> L13
        if (r1 >= r3.length) goto L12;
        if (r3[r1] >= r6) goto L12;
        r1 = r1 + 1;
    L12:
        return r1;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, m.class);
        return 0;
    }

    @JvmStatic
    public static final void c(@NotNull String r3, @Nullable n r4, @Nullable String r5, @NotNull Context r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(m.class) == false) goto L20;
        return;
    L20:
        Intrinsics.checkNotNullParameter(r3, "activityName");     // Catch: Throwable -> L17
        Intrinsics.checkNotNullParameter(r6, "context");     // Catch: Throwable -> L17
        String r1 = "Unclassified";
        if (r4 == null) goto L13;
        String r7 = r4.toString();     // Catch: Throwable -> L17
        if (r7 == null) goto L13;
        r1 = r7;
    L13:
        Bundle r8 = new Bundle();     // Catch: Throwable -> L17
        r8.putString("fb_mobile_launch_source", r1);     // Catch: Throwable -> L17
        r8.putString("fb_mobile_pckg_fp", a.a(r6));     // Catch: Throwable -> L17
        r8.putString("fb_mobile_app_cert_hash", com.facebook.internal.security.a.a(r6));     // Catch: Throwable -> L17
        c0.a r9 = c0.b;     // Catch: Throwable -> L17
        c0 r10 = r9.b(r3, r5, null);     // Catch: Throwable -> L17
        r10.d("fb_mobile_activate_app", r8);     // Catch: Throwable -> L17
        if (r9.d() == AppEventsLogger.FlushBehavior.EXPLICIT_ONLY) goto L22;
        r10.a();     // Catch: Throwable -> L17
        return;
    L22:
        return;
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, m.class);
    }

    private final void d() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        n0.a r0 = n0.e;     // Catch: Throwable -> L7
        LoggingBehavior r1 = LoggingBehavior.APP_EVENTS;     // Catch: Throwable -> L7
        String r2 = b;     // Catch: Throwable -> L7
        Intrinsics.e(r2);     // Catch: Throwable -> L7
        r0.b(r1, r2, "Clock skew detected");     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmStatic
    public static final void e(@NotNull String r15, @Nullable l r16, @Nullable String r17) {
        if (com.facebook.internal.instrument.crashshield.a.d(m.class) == false) goto L39;
        return;
    L39:
        Intrinsics.checkNotNullParameter(r15, "activityName");     // Catch: Throwable -> L36
        if (r16 != null) goto L8;
        return;
    L8:
        Long r2 = r16.b();     // Catch: Throwable -> L36
        long r3 = 0;
        if (r2 != null) goto L15;
        Long r4 = r16.e();     // Catch: Throwable -> L36
        if (r4 != null) goto L13;
        long r5 = 0;
    L14:
        long r6 = 0 - r5;     // Catch: Throwable -> L36
    L17:
        if (r6 >= 0) goto L19;
        a.d();     // Catch: Throwable -> L36
        r6 = 0;
    L19:
        long r7 = r16.f();     // Catch: Throwable -> L36
        if (r7 >= 0) goto L22;
        a.d();     // Catch: Throwable -> L36
        r7 = 0;
    L22:
        Bundle r8 = new Bundle();     // Catch: Throwable -> L36
        r8.putInt("fb_mobile_app_interruptions", r16.c());     // Catch: Throwable -> L36
        d0 r10 = d0.a;     // Catch: Throwable -> L36
        String r9 = String.format(Locale.ROOT, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(b(r6))}, 1));     // Catch: Throwable -> L36
        Intrinsics.checkNotNullExpressionValue(r9, "java.lang.String.format(locale, format, *args)");     // Catch: Throwable -> L36
        r8.putString("fb_mobile_time_between_sessions", r9);     // Catch: Throwable -> L36
        n r11 = r16.g();     // Catch: Throwable -> L36
        String r12 = "Unclassified";
        if (r11 == null) goto L30;
        String r13 = r11.toString();     // Catch: Throwable -> L36
        if (r13 == null) goto L30;
        r12 = r13;
    L30:
        r8.putString("fb_mobile_launch_source", r12);     // Catch: Throwable -> L36
        Long r14 = r16.e();     // Catch: Throwable -> L36
        if (r14 == null) goto L34;
        r3 = r14.longValue();     // Catch: Throwable -> L36
    L34:
        r8.putLong("_logTime", r3 / ((long) 1000));     // Catch: Throwable -> L36
        c0.b.b(r15, r17, null).c("fb_mobile_deactivate_app", r7 / 1000, r8);     // Catch: Throwable -> L36
        return;
    L13:
        r5 = r4.longValue();     // Catch: Throwable -> L36
        goto L14
    L15:
        r6 = r2.longValue();     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, m.class);
    }
}
