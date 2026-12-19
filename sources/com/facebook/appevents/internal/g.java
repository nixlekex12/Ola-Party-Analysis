package com.facebook.appevents.internal;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.facebook.internal.z0;
import com.facebook.w;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class g {

    @NotNull
    public static final g a = null;

    static {
        a = new g();
    }

    private g() {
    }

    @JvmStatic
    public static final void a() {
    }

    @JvmStatic
    public static final void b() {
    }

    @JvmStatic
    @NotNull
    public static final String c(@NotNull byte[] r7) {
        Intrinsics.checkNotNullParameter(r7, "bytes");
        StringBuffer r0 = new StringBuffer();
        int r1 = r7.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        byte r4 = r7[r3];
        r3 = r3 + 1;
        d0 r5 = d0.a;
        String r6 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(r4)}, 1));
        Intrinsics.checkNotNullExpressionValue(r6, "java.lang.String.format(format, *args)");
        r0.append(r6);
        goto L3
    L5:
        String r8 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "sb.toString()");
        return r8;
    }

    @JvmStatic
    @NotNull
    public static final String d() {
        Context r0 = w.l();
        String r1 = r0.getPackageManager().getPackageInfo(r0.getPackageName(), 0).versionName;     // Catch: PackageManager.NameNotFoundException -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "{\n      val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)\n      packageInfo.versionName\n    }");     // Catch: PackageManager.NameNotFoundException -> L5
        return r1;
    L5:
        return "";
    }

    @JvmStatic
    @Nullable
    public static final View e(@Nullable Activity r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(g.class) == false) goto L5;
        return null;
    L5:
        if (r3 != null) goto L16;
        return null;
    L16:
        Window r4 = r3.getWindow();     // Catch: Throwable -> L12 Exception -> L15
        if (r4 != null) goto L10;
        return null;
    L10:
        goto L19
    L18:
        return r4.getDecorView().getRootView();
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, g.class);
        return null;
    L19:
        return null;
    }

    @JvmStatic
    public static final boolean f() {
        String r0 = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(r0, "FINGERPRINT");
        if (kotlin.text.h.P(r0, "generic", false, 2, null) == true) goto L20;
        Intrinsics.checkNotNullExpressionValue(r0, "FINGERPRINT");
        if (kotlin.text.h.P(r0, "unknown", false, 2, null) == true) goto L20;
        String r1 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r1, "MODEL");
        if (kotlin.text.h.U(r1, "google_sdk", false, 2, null) == true) goto L20;
        Intrinsics.checkNotNullExpressionValue(r1, "MODEL");
        if (kotlin.text.h.U(r1, "Emulator", false, 2, null) == true) goto L20;
        Intrinsics.checkNotNullExpressionValue(r1, "MODEL");
        if (kotlin.text.h.U(r1, "Android SDK built for x86", false, 2, null) == true) goto L20;
        String r2 = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(r2, "MANUFACTURER");
        if (kotlin.text.h.U(r2, "Genymotion", false, 2, null) == true) goto L20;
        String r3 = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(r3, "BRAND");
        if (kotlin.text.h.P(r3, "generic", false, 2, null) == false) goto L19;
        String r4 = Build.DEVICE;
        Intrinsics.checkNotNullExpressionValue(r4, "DEVICE");
        if (kotlin.text.h.P(r4, "generic", false, 2, null) == true) goto L20;
    L19:
        if (Intrinsics.c("google_sdk", Build.PRODUCT) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @JvmStatic
    public static final double g(@Nullable String r4) {
        Matcher r5 = Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8).matcher(r4);     // Catch: ParseException -> L7
        if (r5.find() == false) goto L10;
        String r6 = r5.group(0);     // Catch: ParseException -> L7
        return NumberFormat.getNumberInstance(z0.B()).parse(r6).doubleValue();
    L10:
        return 0.0d;
    L11:
        return 0.0d;
    }
}
