package com.facebook.appevents.suggestedevents;

import android.content.SharedPreferences;
import android.view.View;
import com.facebook.internal.z0;
import com.facebook.w;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;

    @NotNull
    private static final Map<String, String> b = null;
    private static SharedPreferences c;

    @NotNull
    private static final AtomicBoolean d = null;

    static {
        a = new b();
        b = new LinkedHashMap();
        d = new AtomicBoolean(false);
    }

    private b() {
    }

    @JvmStatic
    public static final void a(@NotNull String r3, @NotNull String r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L17;
        return;
    L17:
        Intrinsics.checkNotNullParameter(r3, "pathID");     // Catch: Throwable -> L14
        Intrinsics.checkNotNullParameter(r4, "predictedEvent");     // Catch: Throwable -> L14
        if (d.get() == true) goto L8;
        a.c();     // Catch: Throwable -> L14
    L8:
        Map<String, String> r1 = b;     // Catch: Throwable -> L14
        r1.put(r3, r4);     // Catch: Throwable -> L14
        SharedPreferences r5 = c;     // Catch: Throwable -> L14
        if (r5 == null) goto L12;
        SharedPreferences.Editor r6 = r5.edit();     // Catch: Throwable -> L14
        z0 r2 = z0.a;     // Catch: Throwable -> L14
        r6.putString("SUGGESTED_EVENTS_HISTORY", z0.n0(j0.v(r1))).apply();     // Catch: Throwable -> L14
        return;
    L12:
        Intrinsics.x("shardPreferences");     // Catch: Throwable -> L14
        throw null;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
    }

    @JvmStatic
    @Nullable
    public static final String b(@NotNull View r4, @NotNull String r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L16;
        return null;
    L16:
        Intrinsics.checkNotNullParameter(r4, "view");     // Catch: Throwable -> L12
        Intrinsics.checkNotNullParameter(r5, "text");     // Catch: Throwable -> L12
        JSONObject r2 = new JSONObject();     // Catch: Throwable -> L12
        r2.put("text", r5);     // Catch: JSONException -> L15 Throwable -> L12
        JSONArray r6 = new JSONArray();     // Catch: JSONException -> L15 Throwable -> L12
    L7:
        if (r4 == null) goto L9;
        r6.put(r4.getClass().getSimpleName());     // Catch: JSONException -> L15 Throwable -> L12
        r4 = com.facebook.appevents.codeless.internal.d.j(r4);     // Catch: JSONException -> L15 Throwable -> L12
        goto L7
    L9:
        r2.put("classname", r6);     // Catch: JSONException -> L15 Throwable -> L12
    L10:
        z0 r7 = z0.a;     // Catch: Throwable -> L12
        return z0.I0(r2.toString());
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
        return null;
    }

    private final void c() {
        String r0 = "";
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L21;
        return;
    L21:
        AtomicBoolean r1 = d;     // Catch: Throwable -> L18
        if (r1.get() == false) goto L8;
        return;
    L8:
        SharedPreferences r2 = w.l().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);     // Catch: Throwable -> L18
        Intrinsics.checkNotNullExpressionValue(r2, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(CLICKED_PATH_STORE, Context.MODE_PRIVATE)");     // Catch: Throwable -> L18
        c = r2;     // Catch: Throwable -> L18
        Map<String, String> r3 = b;     // Catch: Throwable -> L18
        z0 r4 = z0.a;     // Catch: Throwable -> L18
        SharedPreferences r5 = c;     // Catch: Throwable -> L18
        if (r5 == null) goto L16;
        String r6 = r5.getString("SUGGESTED_EVENTS_HISTORY", "");     // Catch: Throwable -> L18
        if (r6 == null) goto L14;
        r0 = r6;
    L14:
        r3.putAll(z0.j0(r0));     // Catch: Throwable -> L18
        r1.set(true);     // Catch: Throwable -> L18
        return;
    L16:
        Intrinsics.x("shardPreferences");     // Catch: Throwable -> L18
        throw null;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmStatic
    @Nullable
    public static final String d(@NotNull String r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L13;
        return null;
    L13:
        Intrinsics.checkNotNullParameter(r4, "pathID");     // Catch: Throwable -> L10
        Map<String, String> r1 = b;     // Catch: Throwable -> L10
        if (r1.containsKey(r4) == false) goto L15;
        return r1.get(r4);
    L15:
        return null;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
        return null;
    }
}
