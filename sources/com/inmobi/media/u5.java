package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.WorkerThread;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class u5 {

    @NotNull
    public static final u5 a = null;

    @NotNull
    public static final Object b = null;

    @NotNull
    public static final Object c = null;
    public static boolean d;
    public static boolean e;

    @Nullable
    public static JSONObject f;

    @Nullable
    public static JSONObject g;

    static {
        a = new u5();
        b = new Object();
        c = new Object();
    }

    public u5() {
    }

    @JvmStatic
    @Nullable
    public static final JSONObject a() {
        Object r0 = c;
        monitor-enter(r0);
    L24:
        th = move-exception;
        throw th;
    L5:
        if (e == false) goto L10;
        Intrinsics.o("publisherProvidedUnifiedIdInitialised initialised ", g);     // Catch: Throwable -> L24
        JSONObject r1 = g;     // Catch: Throwable -> L24
        monitor-exit(r0);
        return r1;
    L10:
        e = true;     // Catch: Throwable -> L24
        Context r2 = vc.d();     // Catch: Throwable -> L24
        String r3 = null;
        if (r2 == null) goto L28;
        r3 = t6.b.a(r2, "unified_id_info_store").a("publisher_provided_unified_id", null);     // Catch: Throwable -> L24
    L28:
        g = new JSONObject(r3);     // Catch: NullPointerException -> L16 JSONException -> L19 Throwable -> L24
    L21:
        Intrinsics.o("publisherProvidedUnifiedIdInitialised after initialising ", g);     // Catch: Throwable -> L24
        JSONObject r4 = g;     // Catch: Throwable -> L24
        monitor-exit(r0);
        return r4;
    L16:
        e = move-exception;
        String r5 = "Exception caught in getPublisherProvidedUnifiedIds : ";
        String r6 = e.getMessage();     // Catch: Throwable -> L24
    L18:
        Intrinsics.o(r5, r6);     // Catch: Throwable -> L24
    L19:
        e = move-exception;
        r5 = "Exception caught in getPublisherProvidedUnifiedIds : ";
        r6 = e.getMessage();     // Catch: Throwable -> L24
        goto L18
    }

    @JvmStatic
    @WorkerThread
    public static final void a(@Nullable JSONObject r3) {
        Object r0 = c;
        monitor-enter(r0);
        Objects.toString(g);     // Catch: Throwable -> L13
        Objects.toString(r3);     // Catch: Throwable -> L13
        g = r3;     // Catch: Throwable -> L13
        e = true;     // Catch: Throwable -> L13
        Context r4 = vc.d();     // Catch: Throwable -> L13
        if (r4 == null) goto L11;
        t6 r5 = t6.b.a(r4, "unified_id_info_store");     // Catch: Throwable -> L13
        JSONObject r1 = g;     // Catch: Throwable -> L13
        if (r1 != null) goto L10;
        r5.b("publisher_provided_unified_id");     // Catch: Throwable -> L13
        goto L11
    L10:
        r5.b("publisher_provided_unified_id", String.valueOf(r1));     // Catch: Throwable -> L13
        Unit r6 = Unit.a;     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    @Nullable
    public static final JSONObject b() {
        Object r0 = b;
        monitor-enter(r0);
    L24:
        th = move-exception;
        throw th;
    L5:
        if (d == false) goto L10;
        JSONObject r1 = f;     // Catch: Throwable -> L24
        monitor-exit(r0);
        return r1;
    L10:
        d = true;     // Catch: Throwable -> L24
        Context r2 = vc.d();     // Catch: Throwable -> L24
        if (r2 != null) goto L13;
        String r3 = null;
    L14:
        if (r3 != null) goto L27;
        monitor-exit(r0);
        return null;
    L27:
        f = new JSONObject(r3);     // Catch: JSONException -> L19 Throwable -> L24
    L21:
        JSONObject r4 = f;     // Catch: Throwable -> L24
        monitor-exit(r0);
        return r4;
    L19:
        e = move-exception;
        Intrinsics.o("Exception caught in getUnifiedIds : ", e.getMessage());     // Catch: Throwable -> L24
        goto L21
    L13:
        r3 = t6.b.a(r2, "unified_id_info_store").a("ufids", null);     // Catch: Throwable -> L24
        goto L14
    }

    @JvmStatic
    @WorkerThread
    public static final void b(@Nullable JSONObject r4) {
        Object r0 = b;
        monitor-enter(r0);
        f = r4;     // Catch: Throwable -> L18
        d = true;     // Catch: Throwable -> L18
        Context r5 = vc.d();     // Catch: Throwable -> L18
        if (r5 == null) goto L16;
        t6 r1 = t6.b.a(r5, "unified_id_info_store");     // Catch: Throwable -> L18
        JSONObject r2 = f;     // Catch: Throwable -> L18
        if (r2 != null) goto L10;
        r1.b("ufids");     // Catch: Throwable -> L18
    L11:
        SharedPreferences.Editor r6 = PreferenceManager.getDefaultSharedPreferences(r5).edit();     // Catch: Throwable -> L18
        JSONObject r3 = f;     // Catch: Throwable -> L18
        if (r3 != null) goto L14;
        r6.remove("InMobi_unifiedId");     // Catch: Throwable -> L18
    L15:
        r6.apply();     // Catch: Throwable -> L18
        goto L16
    L14:
        r6.putString("InMobi_unifiedId", String.valueOf(r3));     // Catch: Throwable -> L18
        goto L15
    L10:
        r1.b("ufids", String.valueOf(r2));     // Catch: Throwable -> L18
    L16:
        monitor-exit(r0);
        return;
    L18:
        th = move-exception;
        throw th;
    }
}
