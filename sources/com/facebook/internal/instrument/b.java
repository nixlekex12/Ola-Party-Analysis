package com.facebook.internal.instrument;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.b0;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.z0;
import com.facebook.w;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class b {

    @NotNull
    public static final b a = null;
    private static boolean b;

    static {
        a = new b();
    }

    private b() {
    }

    public static /* synthetic */ void a(InstrumentData r0, GraphResponse r1) {
        f(r0, r1);
    }

    @JvmStatic
    public static final void b() {
        b = true;
        if (w.p() == false) goto L6;
        a.e();
        return;
    }

    @JvmStatic
    public static final void c(@Nullable Throwable r5) {
        if (b == true) goto L5;
        return;
    L5:
        if (d() == true) goto L24;
        if (r5 == null) goto L27;
        HashSet r0 = new HashSet();
        StackTraceElement[] r6 = r5.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(r6, "e.stackTrace");
        int r1 = r6.length;
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L15;
        StackTraceElement r3 = r6[r2];
        FeatureManager r4 = FeatureManager.a;
        String r7 = r3.getClassName();
        Intrinsics.checkNotNullExpressionValue(r7, "it.className");
        FeatureManager.Feature r8 = FeatureManager.d(r7);
        if (r8 == FeatureManager.Feature.Unknown) goto L13;
        FeatureManager.c(r8);
        r0.add(r8.toString());
    L13:
        r2 = r2 + 1;
        goto L9
    L15:
        if (w.p() == true) goto L17;
        return;
    L17:
        if ((!r0.isEmpty()) == false) goto L26;
        InstrumentData.a r9 = InstrumentData.a.a;
        InstrumentData.a.c(new JSONArray(r0)).g();
        return;
    L26:
        return;
    L27:
        return;
    }

    @JvmStatic
    @VisibleForTesting
    public static final boolean d() {
        return false;
    }

    private static final void f(InstrumentData r1, GraphResponse r2) {
        Intrinsics.checkNotNullParameter(r1, "$instrumentData");
        Intrinsics.checkNotNullParameter(r2, "response");
        if (r2.b() != null) goto L16;
        JSONObject r3 = r2.d();     // Catch: JSONException -> L13
        if (r3 != null) goto L8;
        Boolean r4 = null;
    L10:
        if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L17;
        r1.a();     // Catch: JSONException -> L13
        return;
    L17:
        return;
    L8:
        r4 = Boolean.valueOf(r3.getBoolean("success"));     // Catch: JSONException -> L13
        goto L10
    L16:
        return;
    }

    @VisibleForTesting
    public final void e() {
        if (z0.b0() == false) goto L5;
        return;
    L5:
        File[] r0 = j.n();
        ArrayList r1 = new ArrayList();
        int r2 = r0.length;
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L14;
        File r5 = r0[r4];
        r4 = r4 + 1;
        final InstrumentData r6 = InstrumentData.a.d(r5);
        if (r6.f() == false) goto L6;
        JSONObject r7 = new JSONObject();
        r7.put("crash_shield", r6.toString());     // Catch: JSONException -> L12
        GraphRequest.c r8 = GraphRequest.n;     // Catch: JSONException -> L12
        d0 r9 = d0.a;     // Catch: JSONException -> L12
        String r10 = String.format("%s/instruments", Arrays.copyOf(new Object[]{w.m()}, 1));     // Catch: JSONException -> L12
        Intrinsics.checkNotNullExpressionValue(r10, "java.lang.String.format(format, *args)");     // Catch: JSONException -> L12
        r1.add(r8.A(null, r10, r7, new a(r6)));     // Catch: JSONException -> L12
        goto L6
    L14:
        if (r1.isEmpty() == false) goto L16;
        return;
    L16:
        new b0(r1).g();
    }
}
