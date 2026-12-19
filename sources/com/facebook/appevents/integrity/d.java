package com.facebook.appevents.integrity;

import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.t;
import com.facebook.internal.z0;
import com.facebook.w;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class d {

    @NotNull
    public static final d a = null;
    private static boolean b;

    @NotNull
    private static Map<String, HashSet<String>> c;

    static {
        a = new d();
        c = new HashMap();
    }

    private d() {
    }

    @JvmStatic
    public static final void a() {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L12;
        return;
    L12:
        a.c();     // Catch: Throwable -> L9
        if ((!c.isEmpty()) == false) goto L14;
        b = true;     // Catch: Throwable -> L9
        return;
    L14:
        return;
    L9:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
    }

    private final String b(String r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return null;
    L18:
        Iterator<T> r0 = c.keySet().iterator();     // Catch: Throwable -> L15
    L7:
        if (r0.hasNext() == false) goto L14;
        String r2 = (String) r0.next();     // Catch: Throwable -> L15
        HashSet<String> r3 = c.get(r2);     // Catch: Throwable -> L15
        if (r3 == null) goto L7;
        if (r3.contains(r5) == false) goto L7;
        return r2;
    L14:
        return null;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final void c() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L32;
        return;
    L32:
        FetchedAppSettingsManager r2 = FetchedAppSettingsManager.a;     // Catch: Throwable -> L28
        int r3 = 0;
        t r4 = FetchedAppSettingsManager.q(w.m(), false);     // Catch: Throwable -> L28
        if (r4 != null) goto L34;
        return;
    L34:
        c = new HashMap();     // Catch: Exception -> L31 Throwable -> L28
        JSONArray r5 = r4.m();     // Catch: Exception -> L31 Throwable -> L28
        if (r5 != null) goto L11;
        return;
    L11:
        if (r5.length() == 0) goto L36;
        int r6 = r5.length();     // Catch: Exception -> L31 Throwable -> L28
        if (r6 <= 0) goto L37;
    L14:
        int r7 = r3 + 1;     // Catch: Exception -> L31 Throwable -> L28
        JSONObject r8 = r5.getJSONObject(r3);     // Catch: Exception -> L31 Throwable -> L28
        boolean r9 = r8.has("key");     // Catch: Exception -> L31 Throwable -> L28
        boolean r10 = r8.has("value");     // Catch: Exception -> L31 Throwable -> L28
        if (r9 == false) goto L24;
        if (r10 == false) goto L24;
        String r11 = r8.getString("key");     // Catch: Exception -> L31 Throwable -> L28
        JSONArray r12 = r8.getJSONArray("value");     // Catch: Exception -> L31 Throwable -> L28
        if (r11 == null) goto L24;
        HashSet<String> r13 = z0.m(r12);     // Catch: Exception -> L31 Throwable -> L28
        if (r13 == null) goto L24;
        Map<String, HashSet<String>> r14 = c;     // Catch: Exception -> L31 Throwable -> L28
        Intrinsics.checkNotNullExpressionValue(r11, "redactedString");     // Catch: Exception -> L31 Throwable -> L28
        r14.put(r11, r13);     // Catch: Exception -> L31 Throwable -> L28
    L24:
        if (r7 >= r6) goto L39;
        r3 = r7;
        goto L14
    L39:
        return;
    L37:
        return;
    L36:
        return;
    L38:
        return;
    L28:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmStatic
    @NotNull
    public static final String d(@NotNull String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L15;
        return null;
    L15:
        Intrinsics.checkNotNullParameter(r3, "eventName");     // Catch: Throwable -> L12
        if (b == false) goto L11;
        String r0 = a.b(r3);     // Catch: Throwable -> L12
        if (r0 == null) goto L11;
        return r0;
    L11:
        return r3;
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
        return null;
    }
}
