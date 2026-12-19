package com.facebook.appevents.iap;

import android.content.SharedPreferences;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.w;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class j {

    @NotNull
    public static final j a = null;
    private static SharedPreferences b;

    @NotNull
    private static final Set<String> c = null;

    @NotNull
    private static final Map<String, Long> d = null;

    static {
        a = new j();
        c = new CopyOnWriteArraySet();
        d = new ConcurrentHashMap();
    }

    private j() {
    }

    @JvmStatic
    public static final boolean d() {
        if (com.facebook.internal.instrument.crashshield.a.d(j.class) == false) goto L25;
        return false;
    L25:
        a.g();     // Catch: Throwable -> L22
        long r4 = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L22
        SharedPreferences r2 = b;     // Catch: Throwable -> L22
        if (r2 != null) goto L9;
        Intrinsics.x("sharedPreferences");     // Catch: Throwable -> L22
        throw null;     // Catch: Throwable -> L22
    L9:
        long r10 = r2.getLong("LAST_QUERY_PURCHASE_HISTORY_TIME", 0);     // Catch: Throwable -> L22
        if (r10 != 0) goto L12;
    L14:
        SharedPreferences r3 = b;     // Catch: Throwable -> L22
        if (r3 == null) goto L18;
        r3.edit().putLong("LAST_QUERY_PURCHASE_HISTORY_TIME", r4).apply();     // Catch: Throwable -> L22
        return true;
    L18:
        Intrinsics.x("sharedPreferences");     // Catch: Throwable -> L22
        throw null;     // Catch: Throwable -> L22
    L12:
        if ((r4 - r10) >= 86400) goto L14;
        return false;
    L22:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, j.class);
        return false;
    }

    @JvmStatic
    public static final void e(@NotNull Map<String, JSONObject> r2, @NotNull Map<String, ? extends JSONObject> r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(j.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "purchaseDetailsMap");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r3, "skuDetailsMap");     // Catch: Throwable -> L7
        j r1 = a;     // Catch: Throwable -> L7
        r1.g();     // Catch: Throwable -> L7
        r1.f(r1.c(r1.a(r2), r3));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, j.class);
    }

    private final void f(Map<String, String> r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L17;
        return;
    L17:
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();     // Catch: Throwable -> L14
    L7:
        if (r5.hasNext() == false) goto L13;
        Map.Entry<String, String> r0 = r5.next();     // Catch: Throwable -> L14
        String r1 = r0.getKey();     // Catch: Throwable -> L14
        String r2 = r0.getValue();     // Catch: Throwable -> L14
        if (r1 == null) goto L7;
        if (r2 == null) goto L7;
        com.facebook.appevents.internal.h.f(r1, r2, false);     // Catch: Throwable -> L14
        goto L7
    L13:
        return;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final void g() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L24;
        return;
    L24:
        SharedPreferences r0 = w.l().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);     // Catch: Throwable -> L21
        SharedPreferences r1 = w.l().getSharedPreferences("com.facebook.internal.PURCHASE", 0);     // Catch: Throwable -> L21
        if (r0.contains("LAST_CLEARED_TIME") == false) goto L8;
        r0.edit().clear().apply();     // Catch: Throwable -> L21
        r1.edit().clear().apply();     // Catch: Throwable -> L21
    L8:
        SharedPreferences r2 = w.l().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);     // Catch: Throwable -> L21
        Intrinsics.checkNotNullExpressionValue(r2, "getApplicationContext().getSharedPreferences(PRODUCT_DETAILS_STORE, Context.MODE_PRIVATE)");     // Catch: Throwable -> L21
        b = r2;     // Catch: Throwable -> L21
        Set<String> r3 = c;     // Catch: Throwable -> L21
        if (r2 == null) goto L19;
        Set<String> r4 = r2.getStringSet("PURCHASE_DETAILS_SET", new HashSet());     // Catch: Throwable -> L21
        if (r4 != null) goto L13;
        r4 = new HashSet();     // Catch: Throwable -> L21
    L13:
        r3.addAll(r4);     // Catch: Throwable -> L21
        Iterator<String> r5 = r3.iterator();     // Catch: Throwable -> L21
    L15:
        if (r5.hasNext() == false) goto L17;
        List r6 = kotlin.text.h.J0(r5.next(), new String[]{";"}, false, 2, 2, null);     // Catch: Throwable -> L21
        Map<String, Long> r7 = d;     // Catch: Throwable -> L21
        Object r8 = r6.get(0);     // Catch: Throwable -> L21
        String r9 = (String) r8;
        r7.put(r9, Long.valueOf(Long.parseLong((String) r6.get(1))));     // Catch: Throwable -> L21
        goto L15
    L17:
        b();     // Catch: Throwable -> L21
        return;
    L19:
        Intrinsics.x("sharedPreferences");     // Catch: Throwable -> L21
        throw null;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @VisibleForTesting
    @NotNull
    public final Map<String, JSONObject> a(@NotNull Map<String, JSONObject> r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L26;
        return null;
    L26:
        Intrinsics.checkNotNullParameter(r9, "purchaseDetailsMap");     // Catch: Throwable -> L22
        long r3 = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L22
        Iterator r1 = j0.v(r9).entrySet().iterator();     // Catch: Throwable -> L22
    L7:
        if (r1.hasNext() == false) goto L16;
        Map.Entry r5 = (Map.Entry) r1.next();     // Catch: Throwable -> L22
        String r6 = (String) r5.getKey();     // Catch: Throwable -> L22
        JSONObject r7 = (JSONObject) r5.getValue();     // Catch: Throwable -> L22
        if (r7.has("purchaseToken") == false) goto L7;
        String r8 = r7.getString("purchaseToken");     // Catch: Exception -> L25 Throwable -> L22
        if (d.containsKey(r8) == true) goto L13;
        c.add(r8 + ';' + r3);     // Catch: Exception -> L25 Throwable -> L22
        goto L7
    L13:
        r9.remove(r6);     // Catch: Exception -> L25 Throwable -> L22
        goto L7
    L16:
        SharedPreferences r0 = b;     // Catch: Throwable -> L22
        if (r0 == null) goto L20;
        r0.edit().putStringSet("PURCHASE_DETAILS_SET", c).apply();     // Catch: Throwable -> L22
        return new HashMap(r9);
    L20:
        Intrinsics.x("sharedPreferences");     // Catch: Throwable -> L22
        throw null;     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @VisibleForTesting
    public final void b() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L36;
        return;
    L36:
        long r1 = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L33
        SharedPreferences r3 = b;     // Catch: Throwable -> L33
        if (r3 != null) goto L9;
        Intrinsics.x("sharedPreferences");     // Catch: Throwable -> L33
        throw null;     // Catch: Throwable -> L33
    L9:
        long r8 = r3.getLong("LAST_CLEARED_TIME", 0);     // Catch: Throwable -> L33
        if (r8 != 0) goto L18;
        SharedPreferences r4 = b;     // Catch: Throwable -> L33
        if (r4 == null) goto L15;
        SharedPreferences.Editor r0 = r4.edit().putLong("LAST_CLEARED_TIME", r1);     // Catch: Throwable -> L33
    L14:
        r0.apply();     // Catch: Throwable -> L33
        return;
    L15:
        Intrinsics.x("sharedPreferences");     // Catch: Throwable -> L33
        throw null;     // Catch: Throwable -> L33
    L18:
        if ((r1 - r8) <= TelemetryConfig.DEFAULT_EVENT_TTL_SEC) goto L42;
        Iterator r5 = j0.v(d).entrySet().iterator();     // Catch: Throwable -> L33
    L21:
        if (r5.hasNext() == false) goto L25;
        Map.Entry r6 = (Map.Entry) r5.next();     // Catch: Throwable -> L33
        String r7 = (String) r6.getKey();     // Catch: Throwable -> L33
        long r9 = ((Number) r6.getValue()).longValue();     // Catch: Throwable -> L33
        if ((r1 - r9) <= 86400) goto L21;
        c.remove(r7 + ';' + r9);     // Catch: Throwable -> L33
        d.remove(r7);     // Catch: Throwable -> L33
        goto L21
    L25:
        SharedPreferences r10 = b;     // Catch: Throwable -> L33
        if (r10 == null) goto L28;
        r0 = r10.edit().putStringSet("PURCHASE_DETAILS_SET", c).putLong("LAST_CLEARED_TIME", r1);     // Catch: Throwable -> L33
        goto L14
    L28:
        Intrinsics.x("sharedPreferences");     // Catch: Throwable -> L33
        throw null;     // Catch: Throwable -> L33
    L42:
        return;
    L33:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @VisibleForTesting
    @NotNull
    public final Map<String, String> c(@NotNull Map<String, ? extends JSONObject> r17, @NotNull Map<String, ? extends JSONObject> r18) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L25;
        return null;
    L25:
        Intrinsics.checkNotNullParameter(r17, "purchaseDetailsMap");     // Catch: Throwable -> L19
        Intrinsics.checkNotNullParameter(r18, "skuDetailsMap");     // Catch: Throwable -> L19
        long r5 = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L19
        LinkedHashMap r2 = new LinkedHashMap();     // Catch: Throwable -> L19
        Iterator<Map.Entry<String, ? extends JSONObject>> r4 = r17.entrySet().iterator();     // Catch: Throwable -> L19
    L7:
        if (r4.hasNext() == false) goto L18;
        Map.Entry<String, ? extends JSONObject> r9 = r4.next();     // Catch: Throwable -> L19
        String r10 = r9.getKey();     // Catch: Throwable -> L19
        JSONObject r11 = r9.getValue();     // Catch: Throwable -> L19
        JSONObject r12 = r18.get(r10);     // Catch: Throwable -> L19
        if (r11 == null) goto L7;
        if (r11.has("purchaseTime") == false) goto L7;
        if ((r5 - (r11.getLong("purchaseTime") / 1000)) > 86400) goto L7;
        if (r12 == null) goto L7;
        String r13 = r11.toString();     // Catch: Exception -> L22 Throwable -> L19
        Intrinsics.checkNotNullExpressionValue(r13, "purchaseDetail.toString()");     // Catch: Exception -> L22 Throwable -> L19
        String r14 = r12.toString();     // Catch: Exception -> L22 Throwable -> L19
        Intrinsics.checkNotNullExpressionValue(r14, "skuDetail.toString()");     // Catch: Exception -> L22 Throwable -> L19
        r2.put(r13, r14);     // Catch: Exception -> L22 Throwable -> L19
        goto L7
    L18:
        return r2;
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }
}
