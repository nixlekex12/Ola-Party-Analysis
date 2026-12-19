package com.facebook.internal.instrument;

import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.facebook.internal.z0;
import com.facebook.w;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class j {

    @NotNull
    public static final j a = null;

    static {
        a = new j();
    }

    private j() {
    }

    public static /* synthetic */ boolean a(File r0, String r1) {
        return m(r0, r1);
    }

    public static /* synthetic */ boolean b(File r0, String r1) {
        return o(r0, r1);
    }

    public static /* synthetic */ boolean c(File r0, String r1) {
        return q(r0, r1);
    }

    @JvmStatic
    public static final boolean d(@Nullable String r2) {
        File r0 = f();
        if (r0 == null) goto L8;
        if (r2 != null) goto L7;
        return false;
    L7:
        return new File(r0, r2).delete();
    L8:
        return false;
    }

    @JvmStatic
    @Nullable
    public static final String e(@Nullable Throwable r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        if (r1.getCause() != null) goto L9;
        return r1.toString();
    L9:
        return String.valueOf(r1.getCause());
    }

    @JvmStatic
    @Nullable
    public static final File f() {
        File r1 = new File(w.l().getCacheDir(), "instrument");
        if (r1.exists() == false) goto L5;
        return r1;
    L5:
        if (r1.mkdirs() == true) goto L10;
        return null;
    L10:
        return r1;
    }

    @JvmStatic
    @Nullable
    public static final String g(@NotNull Thread r4) {
        Intrinsics.checkNotNullParameter(r4, "thread");
        StackTraceElement[] r5 = r4.getStackTrace();
        JSONArray r0 = new JSONArray();
        Intrinsics.checkNotNullExpressionValue(r5, "stackTrace");
        int r1 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L6;
        StackTraceElement r3 = r5[r2];
        r2 = r2 + 1;
        r0.put(r3.toString());
        goto L3
    L6:
        return r0.toString();
    }

    @JvmStatic
    @Nullable
    public static final String h(@Nullable Throwable r6) {
        Throwable r0 = null;
        if (r6 != null) goto L5;
        return null;
    L5:
        JSONArray r1 = new JSONArray();
    L6:
        if (r6 == null) goto L13;
        if (r6 == r0) goto L13;
        StackTraceElement[] r2 = r6.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(r2, "t.stackTrace");
        int r3 = 0;
        int r4 = r2.length;
    L9:
        if (r3 >= r4) goto L11;
        StackTraceElement r5 = r2[r3];
        r3 = r3 + 1;
        r1.put(r5.toString());
        goto L9
    L11:
        r0 = r6;
        r6 = r6.getCause();
    L13:
        return r1.toString();
    }

    @JvmStatic
    public static final boolean i(@NotNull StackTraceElement r6) {
        Intrinsics.checkNotNullParameter(r6, "element");
        String r0 = r6.getClassName();
        Intrinsics.checkNotNullExpressionValue(r0, "element.className");
        if (kotlin.text.h.P(r0, "com.facebook", false, 2, null) == true) goto L6;
        String r7 = r6.getClassName();
        Intrinsics.checkNotNullExpressionValue(r7, "element.className");
        if (kotlin.text.h.P(r7, "com.meta", false, 2, null) == true) goto L6;
        return false;
    L6:
        return true;
    }

    @JvmStatic
    public static final boolean j(@Nullable Throwable r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        Throwable r1 = null;
    L6:
        if (r7 == null) goto L15;
        if (r7 == r1) goto L15;
        StackTraceElement[] r2 = r7.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(r2, "t.stackTrace");
        int r3 = r2.length;
        int r4 = 0;
    L9:
        if (r4 >= r3) goto L14;
        StackTraceElement r5 = r2[r4];
        r4 = r4 + 1;
        Intrinsics.checkNotNullExpressionValue(r5, "element");
        if (i(r5) == false) goto L9;
        return true;
    L14:
        r1 = r7;
        r7 = r7.getCause();
    L15:
        return false;
    }

    @JvmStatic
    public static final boolean k(@Nullable Thread r9) {
        if (r9 == null) goto L26;
        StackTraceElement[] r10 = r9.getStackTrace();
        if (r10 == null) goto L26;
        int r1 = r10.length;
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L26;
        StackTraceElement r3 = r10[r2];
        Intrinsics.checkNotNullExpressionValue(r3, "element");
        if (i(r3) == false) goto L25;
        String r4 = r3.getClassName();
        Intrinsics.checkNotNullExpressionValue(r4, "element.className");
        if (kotlin.text.h.P(r4, "com.facebook.appevents.codeless", false, 2, null) == true) goto L16;
        String r5 = r3.getClassName();
        Intrinsics.checkNotNullExpressionValue(r5, "element.className");
        if (kotlin.text.h.P(r5, "com.facebook.appevents.suggestedevents", false, 2, null) == true) goto L16;
        return true;
    L16:
        String r6 = r3.getMethodName();
        Intrinsics.checkNotNullExpressionValue(r6, "element.methodName");
        if (kotlin.text.h.P(r6, "onClick", false, 2, null) == true) goto L25;
        String r7 = r3.getMethodName();
        Intrinsics.checkNotNullExpressionValue(r7, "element.methodName");
        if (kotlin.text.h.P(r7, "onItemClick", false, 2, null) == true) goto L25;
        String r8 = r3.getMethodName();
        Intrinsics.checkNotNullExpressionValue(r8, "element.methodName");
        if (kotlin.text.h.P(r8, "onTouch", false, 2, null) == true) goto L25;
        return true;
    L25:
        r2 = r2 + 1;
    L26:
        return false;
    }

    @JvmStatic
    @NotNull
    public static final File[] l() {
        File r0 = f();
        if (r0 == null) goto L5;
        File[] r1 = r0.listFiles(new i());
        if (r1 == null) goto L9;
        return r1;
    L9:
        return new File[0];
    L5:
        return new File[0];
    }

    private static final boolean m(File r3, String r4) {
        Intrinsics.checkNotNullExpressionValue(r4, "name");
        d0 r5 = d0.a;
        String r6 = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"anr_log_"}, 1));
        Intrinsics.checkNotNullExpressionValue(r6, "java.lang.String.format(format, *args)");
        return new Regex(r6).matches(r4);
    }

    @JvmStatic
    @NotNull
    public static final File[] n() {
        File r0 = f();
        if (r0 == null) goto L5;
        File[] r1 = r0.listFiles(new h());
        if (r1 == null) goto L9;
        return r1;
    L9:
        return new File[0];
    L5:
        return new File[0];
    }

    private static final boolean o(File r3, String r4) {
        Intrinsics.checkNotNullExpressionValue(r4, "name");
        d0 r5 = d0.a;
        String r6 = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"analysis_log_"}, 1));
        Intrinsics.checkNotNullExpressionValue(r6, "java.lang.String.format(format, *args)");
        return new Regex(r6).matches(r4);
    }

    @JvmStatic
    @NotNull
    public static final File[] p() {
        File r0 = f();
        if (r0 == null) goto L5;
        File[] r1 = r0.listFiles(new g());
        if (r1 == null) goto L9;
        return r1;
    L9:
        return new File[0];
    L5:
        return new File[0];
    }

    private static final boolean q(File r3, String r4) {
        Intrinsics.checkNotNullExpressionValue(r4, "name");
        d0 r5 = d0.a;
        String r6 = String.format("^(%s|%s|%s)[0-9]+.json$", Arrays.copyOf(new Object[]{"crash_log_", "shield_log_", "thread_check_log_"}, 3));
        Intrinsics.checkNotNullExpressionValue(r6, "java.lang.String.format(format, *args)");
        return new Regex(r6).matches(r4);
    }

    @JvmStatic
    @Nullable
    public static final JSONObject r(@Nullable String r3, boolean r4) {
        File r0 = f();
        if (r0 == null) goto L12;
        if (r3 == null) goto L12;
        return new JSONObject(z0.v0(new FileInputStream(new File(r0, r3))));
    L10:
        if (r4 == false) goto L12;
        d(r3);
    L12:
        return null;
    }

    @JvmStatic
    public static final void s(@Nullable String r5, @NotNull JSONArray r6, @Nullable GraphRequest.b r7) {
        Intrinsics.checkNotNullParameter(r6, "reports");
        if (r6.length() != 0) goto L5;
        return;
    L5:
        JSONObject r0 = new JSONObject();
        r0.put(r5, r6.toString());     // Catch: JSONException -> L15
        JSONObject r8 = z0.D();     // Catch: JSONException -> L15
        if (r8 == null) goto L13;
        Iterator<String> r9 = r8.keys();     // Catch: JSONException -> L15
    L10:
        if (r9.hasNext() == false) goto L13;
        String r1 = r9.next();     // Catch: JSONException -> L15
        r0.put(r1, r8.get(r1));     // Catch: JSONException -> L15
    L13:
        GraphRequest.c r10 = GraphRequest.n;
        d0 r2 = d0.a;
        String r3 = String.format("%s/instruments", Arrays.copyOf(new Object[]{w.m()}, 1));
        Intrinsics.checkNotNullExpressionValue(r3, "java.lang.String.format(format, *args)");
        r10.A(null, r3, r0, r7).l();
        return;
    }

    @JvmStatic
    public static final void t(@Nullable String r2, @Nullable String r3) {
        File r0 = f();
        if (r0 == null) goto L13;
        if (r2 == null) goto L14;
        if (r3 != null) goto L11;
        return;
    L11:
        FileOutputStream r4 = new FileOutputStream(new File(r0, r2));     // Catch: Exception -> L10
        byte[] r5 = r3.getBytes(kotlin.text.b.b);     // Catch: Exception -> L10
        Intrinsics.checkNotNullExpressionValue(r5, "(this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L10
        r4.write(r5);     // Catch: Exception -> L10
        r4.close();     // Catch: Exception -> L10
        return;
    L16:
        return;
    L14:
        return;
    }
}
