package com.facebook.appevents.suggestedevents;

import android.app.Activity;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.t;
import com.facebook.w;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final AtomicBoolean b = null;

    @NotNull
    private static final Set<String> c = null;

    @NotNull
    private static final Set<String> d = null;

    static {
        a = new e();
        b = new AtomicBoolean(false);
        c = new LinkedHashSet();
        d = new LinkedHashSet();
    }

    private e() {
    }

    public static /* synthetic */ void a() {
        c();
    }

    @JvmStatic
    public static final synchronized void b() {
        monitor-enter(e.class);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L18;
        monitor-exit(e.class);
        return;
    L18:
        w.u().execute(new d());     // Catch: Throwable -> L11
        monitor-exit(e.class);
        return;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);     // Catch: Throwable -> L15
    }

    private static final void c() {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L13;
        return;
    L13:
        AtomicBoolean r1 = b;     // Catch: Throwable -> L10
        if (r1.get() == false) goto L8;
        return;
    L8:
        r1.set(true);     // Catch: Throwable -> L10
        a.d();     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
    }

    private final void d() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L26;
        return;
    L26:
        FetchedAppSettingsManager r0 = FetchedAppSettingsManager.a;     // Catch: Throwable -> L22 Exception -> L25
        t r1 = FetchedAppSettingsManager.q(w.m(), false);     // Catch: Throwable -> L22 Exception -> L25
        if (r1 != null) goto L8;
        return;
    L8:
        String r2 = r1.s();     // Catch: Throwable -> L22 Exception -> L25
        if (r2 != null) goto L11;
        return;
    L11:
        g(r2);     // Catch: Throwable -> L22 Exception -> L25
        if ((!c.isEmpty()) == false) goto L14;
    L15:
        ModelManager r3 = ModelManager.a;     // Catch: Throwable -> L22 Exception -> L25
        File r4 = ModelManager.l(ModelManager.Task.MTML_APP_EVENT_PREDICTION);     // Catch: Throwable -> L22 Exception -> L25
        if (r4 != null) goto L18;
        return;
    L18:
        a.d(r4);     // Catch: Throwable -> L22 Exception -> L25
        Activity r5 = com.facebook.appevents.internal.f.l();     // Catch: Throwable -> L22 Exception -> L25
        if (r5 == null) goto L29;
        h(r5);     // Catch: Throwable -> L22 Exception -> L25
        goto L31
    L30:
        return;
    L29:
        return;
    L14:
        if ((!d.isEmpty()) == true) goto L15;
        return;
    L22:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    }

    @JvmStatic
    public static final boolean e(@NotNull String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L10;
        return false;
    L10:
        Intrinsics.checkNotNullParameter(r3, "event");     // Catch: Throwable -> L7
        return d.contains(r3);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
        return false;
    }

    @JvmStatic
    public static final boolean f(@NotNull String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L10;
        return false;
    L10:
        Intrinsics.checkNotNullParameter(r3, "event");     // Catch: Throwable -> L7
        return c.contains(r3);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
        return false;
    }

    @JvmStatic
    public static final void h(@NotNull Activity r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L21;
        return;
    L21:
        Intrinsics.checkNotNullParameter(r2, "activity");     // Catch: Throwable -> L17
        if (b.get() == true) goto L9;
    L15:
        g.d.b(r2);     // Catch: Exception -> L20 Throwable -> L17
        return;
    L9:
        if (a.f() == false) goto L15;
        if (c.isEmpty() == true) goto L13;
    L14:
        g.d.a(r2);     // Catch: Exception -> L20 Throwable -> L17
        return;
    L13:
        if (d.isEmpty() == true) goto L15;
    L24:
        return;
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
    }

    @VisibleForTesting
    public final void g(@Nullable String r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L27;
        return;
    L27:
        JSONObject r2 = new JSONObject(r9);     // Catch: Throwable -> L23 Exception -> L26
        int r4 = 0;
        if (r2.has("production_events") == false) goto L16;
        JSONArray r10 = r2.getJSONArray("production_events");     // Catch: Throwable -> L23 Exception -> L26
        int r1 = r10.length();     // Catch: Throwable -> L23 Exception -> L26
        if (r1 <= 0) goto L16;
        int r5 = 0;
    L11:
        int r6 = r5 + 1;     // Catch: Throwable -> L23 Exception -> L26
        Set<String> r7 = c;     // Catch: Throwable -> L23 Exception -> L26
        String r8 = r10.getString(r5);     // Catch: Throwable -> L23 Exception -> L26
        Intrinsics.checkNotNullExpressionValue(r8, "jsonArray.getString(i)");     // Catch: Throwable -> L23 Exception -> L26
        r7.add(r8);     // Catch: Throwable -> L23 Exception -> L26
        if (r6 >= r1) goto L16;
        r5 = r6;
    L16:
        if (r2.has("eligible_for_prediction_events") == false) goto L31;
        JSONArray r11 = r2.getJSONArray("eligible_for_prediction_events");     // Catch: Throwable -> L23 Exception -> L26
        int r0 = r11.length();     // Catch: Throwable -> L23 Exception -> L26
        if (r0 <= 0) goto L32;
    L19:
        int r3 = r4 + 1;     // Catch: Throwable -> L23 Exception -> L26
        Set<String> r12 = d;     // Catch: Throwable -> L23 Exception -> L26
        String r13 = r11.getString(r4);     // Catch: Throwable -> L23 Exception -> L26
        Intrinsics.checkNotNullExpressionValue(r13, "jsonArray.getString(i)");     // Catch: Throwable -> L23 Exception -> L26
        r12.add(r13);     // Catch: Throwable -> L23 Exception -> L26
        if (r3 >= r0) goto L34;
        r4 = r3;
        goto L19
    L34:
        return;
        goto L33
    L32:
        return;
    L31:
        return;
    L23:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    }
}
