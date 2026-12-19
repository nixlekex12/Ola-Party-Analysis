package com.inmobi.media;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import java.lang.reflect.Method;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class me {
    public static final ScheduledExecutorService a = null;

    static {
        a = com.yy.base.taskexecutor.hook.a.j("\u200bcom.inmobi.media.me", "com.inmobi.media.me#<clinit>");
    }

    public static String a(String r1, String r2, String r3, String r4, int r5) {
        Intrinsics.checkNotNullParameter(r1, "name");
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r3, "trace");
        JSONObject r0 = new JSONObject();
        r0.put("name", r1);     // Catch: JSONException -> L5
        r0.put(CrashHianalyticsData.MESSAGE, r2);     // Catch: JSONException -> L5
        r0.put("stack", r3);     // Catch: JSONException -> L5
    L7:
        String r6 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "jsonObject.toString()");
        return r6;
    L5:
        e = move-exception;
        Intrinsics.o("JSONException: ", e);
        goto L7
    }

    public static String a(String r1, String r2, StackTraceElement[] r3, String r4, int r5) {
        Intrinsics.checkNotNullParameter(r1, "name");
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r3, "stackTrace");
        JSONObject r0 = new JSONObject();
        r0.put("name", r1);     // Catch: JSONException -> L5
        r0.put(CrashHianalyticsData.MESSAGE, r2);     // Catch: JSONException -> L5
        r0.put("stack", a(r3));     // Catch: JSONException -> L5
    L7:
        String r6 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "jsonObject.toString()");
        return r6;
    L5:
        e = move-exception;
        Intrinsics.o("JSONException: ", e);
        goto L7
    }

    @NotNull
    public static final String a(@Nullable Thread r3, @NotNull Throwable r4) {
        Intrinsics.checkNotNullParameter(r4, "error");
        JSONObject r0 = new JSONObject();
        r0.put("name", r4.getClass().getSimpleName());     // Catch: JSONException -> L9
        r0.put(CrashHianalyticsData.MESSAGE, r4.getMessage());     // Catch: JSONException -> L9
        r0.put("stack", Log.getStackTraceString(r4));     // Catch: JSONException -> L9
        if (r3 == null) goto L7;
        r0.put("thread", r3.getName());     // Catch: JSONException -> L9
    L7:
        String r5 = r0.toString();     // Catch: JSONException -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "jsonObject.toString()");     // Catch: JSONException -> L9
        return r5;
    L9:
        e = move-exception;
        Intrinsics.o("JSONException: ", e);
        return "";
    }

    public static /* synthetic */ String a(Thread r0, Throwable r1, int r2) {
        return a(null, r1);
    }

    @NotNull
    public static final String a(@NotNull StackTraceElement[] r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        StringBuilder r0 = new StringBuilder();
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        StackTraceElement r3 = r4[r2];
        r2 = r2 + 1;
        r0.append(r3.toString());
        Intrinsics.checkNotNullExpressionValue(r0, "append(value)");
        r0.append('\n');
        Intrinsics.checkNotNullExpressionValue(r0, "append('\\n')");
        goto L3
    L5:
        String r5 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r5, "stringBuilder.toString()");
        return r5;
    }

    public static final void a(@NotNull Runnable r1) {
        Intrinsics.checkNotNullParameter(r1, "runnable");
        a.execute(r1);
    }

    public static final boolean a(@NotNull x5 r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if ((r2 instanceof h3) == false) goto L10;
        StackTraceElement[] r3 = ((h3) r2).g;
        if (r3 != null) goto L19;
        Intrinsics.x("stackTrace");
        r3 = null;
    L19:
        return b(r3);
    L10:
        if ((r2 instanceof v0) == false) goto L15;
        v0 r4 = (v0) r2;
        if (r4.g != 6) goto L17;
        String r5 = r4.h;
        return new Regex("com\\.inmobi\\.(media|ads|commons|unification|sdk|unifiedId|adquality|compliance)").containsMatchIn(r5);
    L17:
        return false;
    L15:
        if ((r2 instanceof ff) == false) goto L17;
        return b(((ff) r2).g);
    }

    public static final boolean a(@NotNull StackTraceElement r5, @Nullable Class<?> r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        if (r6 != null) goto L6;
    L13:
        return false;
    L6:
        if (Intrinsics.c(r5.getClassName(), r6.getName()) == false) goto L13;
        Method[] r7 = PublisherCallbacks.class.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(r7, "PublisherCallbacks::class.java.declaredMethods");
        int r1 = r7.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L13;
        Method r3 = r7[r2];
        r2 = r2 + 1;
        if (Intrinsics.c(r5.getMethodName(), r3.getName()) == false) goto L8;
        return true;
    }

    @VisibleForTesting
    public static final boolean b(@NotNull StackTraceElement[] r14) {
        Intrinsics.checkNotNullParameter(r14, "<this>");
        Regex r3 = new Regex("com\\.inmobi\\.(media|ads|commons|unification|sdk|unifiedId|adquality|compliance)");
        int r4 = r14.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L24;
        StackTraceElement r7 = r14[r6];
        r6 = r6 + 1;
        if (a(r7, InMobiInterstitial.b.class.getSuperclass()) == true) goto L24;
        if (a(r7, InMobiInterstitial.b.class) == true) goto L24;
        if (a(r7, InMobiNative.NativeCallbacks.class) == true) goto L24;
        if (a(r7, InMobiBanner.a.class) == true) goto L24;
        if (a(r7, InMobiBanner.a.class.getSuperclass()) == true) goto L24;
        if (Intrinsics.c(r7.getClassName(), InMobiSdk.class.getName()) == true) goto L17;
    L18:
        String r8 = r7.getClassName();
        Intrinsics.checkNotNullExpressionValue(r8, "st.className");
        String r12 = g3.class.getName();
        Intrinsics.checkNotNullExpressionValue(r12, "CrashDetector::class.java.name");
        if (kotlin.text.h.U(r8, r12, false, 2, null) == true) goto L24;
        String r9 = r7.getClassName();
        Intrinsics.checkNotNullExpressionValue(r9, "st.className");
        if (r3.containsMatchIn(r9) == false) goto L3;
        return true;
    L17:
        if (Intrinsics.c(r7.getMethodName(), InMobiSdk.class.getDeclaredMethod("a", new Class[]{SdkInitializationListener.class, String.class}).getName()) == false) goto L18;
    L24:
        return false;
    }
}
