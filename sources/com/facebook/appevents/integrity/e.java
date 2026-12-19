package com.facebook.appevents.integrity;

import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.t;
import com.facebook.internal.z0;
import com.facebook.w;
import java.util.ArrayList;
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
public final class e {

    @NotNull
    public static final e a = null;
    private static boolean b;

    @NotNull
    private static HashSet<String> c;

    @NotNull
    private static Map<String, HashSet<String>> d;

    static {
        a = new e();
        c = new HashSet();
        d = new HashMap();
    }

    private e() {
    }

    @JvmStatic
    public static final void a() {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L28;
        return;
    L28:
        a.b();     // Catch: Throwable -> L25
        HashSet<String> r1 = c;     // Catch: Throwable -> L25
        if (r1 != null) goto L8;
    L11:
        boolean r2 = true;
    L12:
        if (r2 == false) goto L23;
        Map<String, HashSet<String>> r3 = d;     // Catch: Throwable -> L25
        if (r3 != null) goto L16;
    L19:
        boolean r4 = true;
    L20:
        if (r4 == false) goto L23;
        b = false;     // Catch: Throwable -> L25
        return;
    L16:
        if (r3.isEmpty() == true) goto L19;
        r4 = false;
    L23:
        b = true;     // Catch: Throwable -> L25
        return;
    L8:
        if (r1.isEmpty() == true) goto L11;
        r2 = false;
    L25:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
    }

    private final void b() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L39;
        return;
    L39:
        FetchedAppSettingsManager r2 = FetchedAppSettingsManager.a;     // Catch: Throwable -> L33
        int r3 = 0;
        t r4 = FetchedAppSettingsManager.q(w.m(), false);     // Catch: Throwable -> L33
        if (r4 != null) goto L37;
        return;
    L37:
        c = new HashSet();     // Catch: Exception -> L36 Throwable -> L33
        d = new HashMap();     // Catch: Exception -> L36 Throwable -> L33
        JSONArray r5 = r4.p();     // Catch: Exception -> L36 Throwable -> L33
        if (r5 != null) goto L11;
        return;
    L11:
        if (r5.length() == 0) goto L41;
        int r6 = r5.length();     // Catch: Exception -> L36 Throwable -> L33
        if (r6 <= 0) goto L42;
    L14:
        int r7 = r3 + 1;     // Catch: Exception -> L36 Throwable -> L33
        JSONObject r8 = r5.getJSONObject(r3);     // Catch: Exception -> L36 Throwable -> L33
        boolean r9 = r8.has("key");     // Catch: Exception -> L36 Throwable -> L33
        boolean r10 = r8.has("value");     // Catch: Exception -> L36 Throwable -> L33
        if (r9 == false) goto L29;
        if (r10 == false) goto L29;
        String r11 = r8.getString("key");     // Catch: Exception -> L36 Throwable -> L33
        JSONArray r12 = r8.getJSONArray("value");     // Catch: Exception -> L36 Throwable -> L33
        if (r11 == null) goto L29;
        if (r12 == null) goto L29;
        HashSet<String> r13 = z0.m(r12);     // Catch: Exception -> L36 Throwable -> L33
        if (r13 == null) goto L29;
        if (r11.equals("_MTSDK_Default_") == false) goto L28;
        c = r13;     // Catch: Exception -> L36 Throwable -> L33
        goto L29
    L28:
        Map<String, HashSet<String>> r14 = d;     // Catch: Exception -> L36 Throwable -> L33
        Intrinsics.checkNotNullExpressionValue(r11, "sensitiveParamsScope");     // Catch: Exception -> L36 Throwable -> L33
        r14.put(r11, r13);     // Catch: Exception -> L36 Throwable -> L33
    L29:
        if (r7 >= r6) goto L44;
        r3 = r7;
        goto L14
    L44:
        return;
        goto L43
    L42:
        return;
    L41:
        return;
    L43:
        return;
    L33:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmStatic
    public static final void c(@NotNull Map<String, String> r5, @NotNull String r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L35;
        return;
    L35:
        Intrinsics.checkNotNullParameter(r5, "parameters");     // Catch: Throwable -> L31
        Intrinsics.checkNotNullParameter(r6, "eventName");     // Catch: Throwable -> L31
        if (b == true) goto L8;
        return;
    L8:
        HashSet<String> r1 = c;     // Catch: Throwable -> L31
        if (r1 != null) goto L11;
    L14:
        boolean r2 = true;
    L15:
        if (r2 == true) goto L17;
    L19:
        JSONArray r3 = new JSONArray();     // Catch: Throwable -> L31
        HashSet<String> r7 = d.get(r6);     // Catch: Exception -> L34 Throwable -> L31
        Iterator r4 = new ArrayList(r5.keySet()).iterator();     // Catch: Exception -> L34 Throwable -> L31
    L22:
        if (r4.hasNext() == false) goto L28;
        String r8 = (String) r4.next();     // Catch: Exception -> L34 Throwable -> L31
        if (a.d(r8, r7) == false) goto L22;
        r5.remove(r8);     // Catch: Exception -> L34 Throwable -> L31
        r3.put(r8);     // Catch: Exception -> L34 Throwable -> L31
    L28:
        if (r3.length() <= 0) goto L44;
        r5.put("_filteredKey", r3.toString());     // Catch: Throwable -> L31
        return;
    L44:
        return;
    L17:
        if (d.containsKey(r6) == true) goto L19;
        return;
    L11:
        if (r1.isEmpty() == true) goto L14;
        r2 = false;
    L31:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
    }

    private final boolean d(String r4, HashSet<String> r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L21;
        return false;
    L21:
    L18:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    L6:
        if (c.contains(r4) == true) goto L16;
        if (r5 != null) goto L9;
    L12:
        boolean r0 = true;
    L13:
        if (r0 == true) goto L23;
        if (r5.contains(r4) == true) goto L16;
        return false;
    L23:
        return false;
    L9:
        if (r5.isEmpty() == true) goto L12;
        r0 = false;
    L16:
        return true;
    }
}
