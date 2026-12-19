package com.facebook.internal.instrument.errorreport;

import androidx.annotation.RestrictTo;
import com.facebook.GraphResponse;
import com.facebook.internal.instrument.j;
import com.facebook.internal.z0;
import com.facebook.w;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.r;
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
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    public static /* synthetic */ int a(a r0, a r1) {
        return i(r0, r1);
    }

    public static /* synthetic */ void b(ArrayList r0, GraphResponse r1) {
        j(r0, r1);
    }

    public static /* synthetic */ boolean c(File r0, String r1) {
        return f(r0, r1);
    }

    @JvmStatic
    public static final void d() {
        if (w.p() == false) goto L6;
        h();
        return;
    }

    @JvmStatic
    @NotNull
    public static final File[] e() {
        File r0 = j.f();
        if (r0 == null) goto L5;
        File[] r1 = r0.listFiles(new d());
        Intrinsics.checkNotNullExpressionValue(r1, "reportDir.listFiles { dir, name ->\n      name.matches(Regex(String.format(\"^%s[0-9]+.json$\", InstrumentUtility.ERROR_REPORT_PREFIX)))\n    }");
        return r1;
    L5:
        return new File[0];
    }

    private static final boolean f(File r4, String r5) {
        Intrinsics.checkNotNullExpressionValue(r5, "name");
        d0 r0 = d0.a;
        String r1 = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        return new Regex(r1).matches(r5);
    }

    @JvmStatic
    public static final void g(@Nullable String r1) {
        new a(r1).e();     // Catch: Exception -> L4
        return;
    }

    @JvmStatic
    public static final void h() {
        if (z0.b0() == false) goto L5;
        return;
    L5:
        File[] r0 = e();
        final ArrayList r1 = new ArrayList();
        int r2 = r0.length;
        int r3 = 0;
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L10;
        File r5 = r0[r4];
        r4 = r4 + 1;
        a r6 = new a(r5);
        if (r6.d() == false) goto L6;
        r1.add(r6);
        goto L6
    L10:
        r.z(r1, new b());
        JSONArray r7 = new JSONArray();
    L12:
        if (r3 >= r1.size()) goto L16;
        if (r3 >= 1000) goto L16;
        r7.put(r1.get(r3));
        r3 = r3 + 1;
    L16:
        j r8 = j.a;
        j.s("error_reports", r7, new c(r1));
    }

    private static final int i(a r1, a r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "o2");
        return r1.b(r2);
    }

    private static final void j(ArrayList r1, GraphResponse r2) {
        Intrinsics.checkNotNullParameter(r1, "$validReports");
        Intrinsics.checkNotNullParameter(r2, "response");
        if (r2.b() != null) goto L16;
        JSONObject r3 = r2.d();     // Catch: JSONException -> L17
        if (r3 != null) goto L8;
        Boolean r4 = null;
    L10:
        if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L21;
        Iterator r5 = r1.iterator();     // Catch: JSONException -> L17
    L12:
        if (r5.hasNext() == false) goto L23;
        ((a) r5.next()).a();     // Catch: JSONException -> L17
        goto L12
    L23:
        return;
    L21:
        return;
    L8:
        r4 = Boolean.valueOf(r3.getBoolean("success"));     // Catch: JSONException -> L17
        goto L10
    L16:
        return;
    }
}
