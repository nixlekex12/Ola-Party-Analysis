package com.facebook.appevents.restrictivedatafilter;

import android.util.Log;
import androidx.annotation.RestrictTo;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.t;
import com.facebook.internal.z0;
import com.facebook.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class a {

    @NotNull
    public static final a a = null;
    private static boolean b;
    private static final String c = null;

    @NotNull
    private static final List<C0323a> d = null;

    @NotNull
    private static final Set<String> e = null;

    /* JADX INFO: renamed from: com.facebook.appevents.restrictivedatafilter.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0323a {

        @NotNull
        private String a;

        @NotNull
        private Map<String, String> b;

        public C0323a(@NotNull String r2, @NotNull Map<String, String> r3) {
            Intrinsics.checkNotNullParameter(r2, "eventName");
            Intrinsics.checkNotNullParameter(r3, "restrictiveParams");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        @NotNull
        public final Map<String, String> b() {
            return this.b;
        }

        public final void c(@NotNull Map<String, String> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }
    }

    static {
        a = new a();
        c = a.class.getCanonicalName();
        d = new ArrayList();
        e = new CopyOnWriteArraySet();
    }

    private a() {
    }

    @JvmStatic
    public static final void a() {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L11;
        return;
    L11:
        b = true;     // Catch: Throwable -> L8
        a.c();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
    }

    private final String b(String r7, String r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L28;
        return null;
    L28:
        Iterator r0 = new ArrayList(d).iterator();     // Catch: Throwable -> L20 Exception -> L22
    L7:
        if (r0.hasNext() == false) goto L24;
        C0323a r2 = (C0323a) r0.next();     // Catch: Throwable -> L20 Exception -> L22
        if (r2 == null) goto L7;
        if (Intrinsics.c(r7, r2.a()) == false) goto L7;
        Iterator<String> r3 = r2.b().keySet().iterator();     // Catch: Throwable -> L20 Exception -> L22
    L15:
        if (r3.hasNext() == false) goto L7;
        String r4 = r3.next();     // Catch: Throwable -> L20 Exception -> L22
        if (Intrinsics.c(r8, r4) == false) goto L15;
        return r2.b().get(r4);
    L24:
        return null;
    L22:
        e = move-exception;
        Log.w(c, "getMatchedRuleType failed", e);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final void c() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L32;
        return;
    L32:
        FetchedAppSettingsManager r0 = FetchedAppSettingsManager.a;     // Catch: Throwable -> L28 Exception -> L31
        boolean r1 = false;
        t r2 = FetchedAppSettingsManager.q(w.m(), false);     // Catch: Throwable -> L28 Exception -> L31
        if (r2 != null) goto L8;
        return;
    L8:
        String r3 = r2.n();     // Catch: Throwable -> L28 Exception -> L31
        if (r3 != null) goto L11;
        return;
    L11:
        if (r3.length() != 0) goto L13;
        r1 = true;
    L13:
        if (r1 == true) goto L41;
        JSONObject r4 = new JSONObject(r3);     // Catch: Throwable -> L28 Exception -> L31
        d.clear();     // Catch: Throwable -> L28 Exception -> L31
        e.clear();     // Catch: Throwable -> L28 Exception -> L31
        Iterator<String> r5 = r4.keys();     // Catch: Throwable -> L28 Exception -> L31
    L16:
        if (r5.hasNext() == false) goto L43;
        String r6 = r5.next();     // Catch: Throwable -> L28 Exception -> L31
        JSONObject r7 = r4.getJSONObject(r6);     // Catch: Throwable -> L28 Exception -> L31
        if (r7 == null) goto L16;
        JSONObject r8 = r7.optJSONObject("restrictive_param");     // Catch: Throwable -> L28 Exception -> L31
        Intrinsics.checkNotNullExpressionValue(r6, "key");     // Catch: Throwable -> L28 Exception -> L31
        C0323a r9 = new C0323a(r6, new HashMap());     // Catch: Throwable -> L28 Exception -> L31
        if (r8 == null) goto L24;
        r9.c(z0.p(r8));     // Catch: Throwable -> L28 Exception -> L31
        d.add(r9);     // Catch: Throwable -> L28 Exception -> L31
    L24:
        if (r7.has("process_event_name") == false) goto L16;
        e.add(r9.a());     // Catch: Throwable -> L28 Exception -> L31
        goto L16
    L43:
        return;
        goto L42
    L41:
        return;
    L28:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    }

    private final boolean d(String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return false;
    L10:
        return e.contains(r3);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    @JvmStatic
    @NotNull
    public static final String e(@NotNull String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L14;
        return null;
    L14:
        Intrinsics.checkNotNullParameter(r3, "eventName");     // Catch: Throwable -> L11
        if (b == false) goto L16;
        if (a.d(r3) == false) goto L17;
        return "_removed_";
    L17:
        return r3;
    L16:
        return r3;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
        return null;
    }

    @JvmStatic
    public static final void f(@NotNull Map<String, String> r5, @NotNull String r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L27;
        return;
    L27:
        Intrinsics.checkNotNullParameter(r5, "parameters");     // Catch: Throwable -> L23
        Intrinsics.checkNotNullParameter(r6, "eventName");     // Catch: Throwable -> L23
        if (b == true) goto L8;
        return;
    L8:
        HashMap r1 = new HashMap();     // Catch: Throwable -> L23
        Iterator r2 = new ArrayList(r5.keySet()).iterator();     // Catch: Throwable -> L23
    L10:
        if (r2.hasNext() == false) goto L16;
        String r3 = (String) r2.next();     // Catch: Throwable -> L23
        String r4 = a.b(r6, r3);     // Catch: Throwable -> L23
        if (r4 == null) goto L10;
        r1.put(r3, r4);     // Catch: Throwable -> L23
        r5.remove(r3);     // Catch: Throwable -> L23
        goto L10
    L16:
        if ((!r1.isEmpty()) == false) goto L36;
        JSONObject r7 = new JSONObject();     // Catch: JSONException -> L26 Throwable -> L23
        Iterator r8 = r1.entrySet().iterator();     // Catch: JSONException -> L26 Throwable -> L23
    L19:
        if (r8.hasNext() == false) goto L21;
        Map.Entry r9 = (Map.Entry) r8.next();     // Catch: JSONException -> L26 Throwable -> L23
        r7.put((String) r9.getKey(), (String) r9.getValue());     // Catch: JSONException -> L26 Throwable -> L23
        goto L19
    L21:
        r5.put("_restrictedParams", r7.toString());     // Catch: JSONException -> L26 Throwable -> L23
        return;
    L37:
        return;
    L36:
        return;
    L23:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
    }
}
