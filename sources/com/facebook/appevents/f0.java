package com.facebook.appevents;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Patterns;
import androidx.annotation.RestrictTo;
import com.facebook.internal.z0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class f0 {

    @NotNull
    public static final f0 a = null;
    private static final String b = null;
    private static SharedPreferences c;

    @NotNull
    private static final AtomicBoolean d = null;

    @NotNull
    private static final ConcurrentHashMap<String, String> e = null;

    @NotNull
    private static final ConcurrentHashMap<String, String> f = null;

    static {
        a = new f0();
        b = f0.class.getSimpleName();
        d = new AtomicBoolean(false);
        e = new ConcurrentHashMap();
        f = new ConcurrentHashMap();
    }

    private f0() {
    }

    public static /* synthetic */ void a(String r0, String r1) {
        i(r0, r1);
    }

    @JvmStatic
    @NotNull
    public static final String b() {
        if (com.facebook.internal.instrument.crashshield.a.d(f0.class) == false) goto L13;
        return null;
    L13:
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, f0.class);
        return null;
    L6:
        if (d.get() == true) goto L8;
        a.d();     // Catch: Throwable -> L10
    L8:
        HashMap r1 = new HashMap();     // Catch: Throwable -> L10
        r1.putAll(e);     // Catch: Throwable -> L10
        r1.putAll(a.c());     // Catch: Throwable -> L10
        return z0.n0(r1);
    }

    private final Map<String, String> c() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return null;
    L16:
        HashMap r0 = new HashMap();     // Catch: Throwable -> L13
        Set<String> r2 = com.facebook.appevents.aam.d.d.b();     // Catch: Throwable -> L13
        Iterator<String> r3 = f.keySet().iterator();     // Catch: Throwable -> L13
    L7:
        if (r3.hasNext() == false) goto L12;
        String r4 = r3.next();     // Catch: Throwable -> L13
        if (r2.contains(r4) == false) goto L7;
        r0.put(r4, f.get(r4));     // Catch: Throwable -> L13
        goto L7
    L12:
        return r0;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final synchronized void d() {
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L4:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L35;
        monitor-exit(this);
        return;
    L35:
        AtomicBoolean r0 = d;     // Catch: Throwable -> L28
        if (r0.get() == false) goto L11;
        monitor-exit(this);
        return;
    L11:
        SharedPreferences r1 = PreferenceManager.getDefaultSharedPreferences(com.facebook.w.l());     // Catch: Throwable -> L28
        Intrinsics.checkNotNullExpressionValue(r1, "getDefaultSharedPreferences(FacebookSdk.getApplicationContext())");     // Catch: Throwable -> L28
        c = r1;     // Catch: Throwable -> L28
        if (r1 == null) goto L26;
        String r2 = r1.getString("com.facebook.appevents.UserDataStore.userData", "");     // Catch: Throwable -> L28
        if (r2 != null) goto L16;
        r2 = "";
    L16:
        SharedPreferences r3 = c;     // Catch: Throwable -> L28
        if (r3 == null) goto L24;
        String r4 = r3.getString("com.facebook.appevents.UserDataStore.internalUserData", "");     // Catch: Throwable -> L28
        if (r4 != null) goto L21;
        r4 = "";
    L21:
        e.putAll(z0.j0(r2));     // Catch: Throwable -> L28
        f.putAll(z0.j0(r4));     // Catch: Throwable -> L28
        r0.set(true);     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L24:
        Intrinsics.x("sharedPreferences");     // Catch: Throwable -> L28
        throw null;     // Catch: Throwable -> L28
    L26:
        Intrinsics.x("sharedPreferences");     // Catch: Throwable -> L28
        throw null;     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L32
    }

    @JvmStatic
    public static final void e() {
        if (com.facebook.internal.instrument.crashshield.a.d(f0.class) == false) goto L13;
        return;
    L13:
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, f0.class);
        return;
    L6:
        if (d.get() == false) goto L8;
        return;
    L8:
        a.d();     // Catch: Throwable -> L10
    }

    private final String f(String r9, String r10) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L62;
        return null;
    L62:
        int r0 = r10.length() - 1;     // Catch: Throwable -> L59
        int r4 = 0;
        boolean r5 = false;
    L6:
        if (r4 > r0) goto L21;
        if (r5 == true) goto L9;
        int r6 = r4;
    L11:
        if (Intrinsics.h(r10.charAt(r6), 32) > 0) goto L13;
        boolean r7 = true;
    L14:
        if (r5 == false) goto L15;
        if (r7 == false) goto L21;
        r0 = r0 - 1;     // Catch: Throwable -> L59
        goto L6
    L15:
        if (r7 == false) goto L16;
        r4 = r4 + 1;     // Catch: Throwable -> L59
        goto L6
    L16:
        r5 = true;
        goto L6
    L13:
        r7 = false;
        goto L14
    L9:
        r6 = r0;
    L21:
        String r11 = r10.subSequence(r4, r0 + 1).toString();     // Catch: Throwable -> L59
        if (r11 == null) goto L58;
        String r12 = r11.toLowerCase();     // Catch: Throwable -> L59
        Intrinsics.checkNotNullExpressionValue(r12, "(this as java.lang.String).toLowerCase()");     // Catch: Throwable -> L59
        if (Intrinsics.c("em", r9) == false) goto L33;
        if (Patterns.EMAIL_ADDRESS.matcher(r12).matches() == true) goto L73;
        Log.e(b, "Setting email failure: this is not a valid email address");     // Catch: Throwable -> L59
        return "";
    L73:
        return r12;
    L33:
        if (Intrinsics.c("ph", r9) == false) goto L37;
        return new Regex("[^0-9]").replace(r12, "");
    L37:
        if (Intrinsics.c("ge", r9) == true) goto L39;
        return r12;
    L39:
        if (r12.length() <= 0) goto L41;
        boolean r13 = true;
    L42:
        if (r13 == false) goto L47;
        if (r12 == null) goto L46;
        String r14 = r12.substring(0, 1);     // Catch: Throwable -> L59
        Intrinsics.checkNotNullExpressionValue(r14, "(this as java.lang.Strin…ing(startIndex, endIndex)");     // Catch: Throwable -> L59
    L49:
        if (Intrinsics.c("f", r14) == true) goto L55;
        if (Intrinsics.c("m", r14) == true) goto L55;
        Log.e(b, "Setting gender failure: the supported value for gender is f or m");     // Catch: Throwable -> L59
        return "";
    L55:
        return r14;
    L46:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L59
    L47:
        r14 = "";
        goto L49
    L41:
        r13 = false;
        goto L42
    L58:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L59
    L59:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    public static final void g(@NotNull Map<String, String> r12) {
        if (com.facebook.internal.instrument.crashshield.a.d(f0.class) == false) goto L66;
        return;
    L66:
        Intrinsics.checkNotNullParameter(r12, "ud");     // Catch: Throwable -> L63
        if (d.get() == true) goto L8;
        a.d();     // Catch: Throwable -> L63
    L8:
        Iterator<Map.Entry<String, String>> r13 = r12.entrySet().iterator();     // Catch: Throwable -> L63
    L10:
        if (r13.hasNext() == false) goto L61;
        Map.Entry<String, String> r1 = r13.next();     // Catch: Throwable -> L63
        String r2 = r1.getKey();     // Catch: Throwable -> L63
        String r3 = r1.getValue();     // Catch: Throwable -> L63
        z0 r4 = z0.a;     // Catch: Throwable -> L63
        f0 r5 = a;     // Catch: Throwable -> L63
        int r6 = 1;
        int r7 = r3.length() - 1;     // Catch: Throwable -> L63
        int r8 = 0;
        boolean r9 = false;
    L12:
        if (r8 > r7) goto L27;
        if (r9 == true) goto L15;
        int r10 = r8;
    L17:
        if (Intrinsics.h(r3.charAt(r10), 32) > 0) goto L19;
        boolean r11 = true;
    L20:
        if (r9 == false) goto L21;
        if (r11 == false) goto L27;
        r7 = r7 - 1;     // Catch: Throwable -> L63
        goto L12
    L21:
        if (r11 == false) goto L22;
        r8 = r8 + 1;     // Catch: Throwable -> L63
        goto L12
    L22:
        r9 = true;
        goto L12
    L19:
        r11 = false;
        goto L20
    L15:
        r10 = r7;
    L27:
        String r14 = z0.I0(r5.f(r2, r3.subSequence(r8, r7 + 1).toString()));     // Catch: Throwable -> L63
        ConcurrentHashMap<String, String> r15 = f;     // Catch: Throwable -> L63
        if (r15.containsKey(r2) == true) goto L29;
        r15.put(r2, r14);     // Catch: Throwable -> L63
        goto L10
    L29:
        String r16 = r15.get(r2);     // Catch: Throwable -> L63
        String[] r17 = null;
        if (r16 == null) goto L39;
        List<String> r18 = new Regex(",").split(r16, 0);     // Catch: Throwable -> L63
        if (r18 == null) goto L39;
        Object[] r19 = r18.toArray(new String[0]);     // Catch: Throwable -> L63
        if (r19 == null) goto L59;
        r17 = (String[]) r19;     // Catch: Throwable -> L63
        goto L39
    L59:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");     // Catch: Throwable -> L63
    L39:
        if (r17 != null) goto L41;
        r17 = new String[0];     // Catch: Throwable -> L63
    L41:
        Set r20 = s0.f(Arrays.copyOf(r17, r17.length));     // Catch: Throwable -> L63
        if (r20.contains(r14) == true) goto L43;
        StringBuilder r21 = new StringBuilder();     // Catch: Throwable -> L63
        if (r17.length != 0) goto L47;
        boolean r110 = true;
    L48:
        if (r110 == false) goto L51;
    L49:
        r21.append(r14);     // Catch: Throwable -> L63
    L56:
        f.put(r2, r21.toString());     // Catch: Throwable -> L63
        goto L10
    L51:
        if (r17.length >= 5) goto L53;
        r21.append(r16);     // Catch: Throwable -> L63
        r21.append(",");     // Catch: Throwable -> L63
    L53:
        int r22 = r6 + 1;     // Catch: Throwable -> L63
        r21.append(r17[r6]);     // Catch: Throwable -> L63
        r21.append(",");     // Catch: Throwable -> L63
        if (r22 >= 5) goto L55;
        r6 = r22;
        goto L53
    L55:
        r21.append(r14);     // Catch: Throwable -> L63
        r20.remove(r17[0]);     // Catch: Throwable -> L63
        goto L56
    L47:
        r110 = false;
        goto L48
    L43:
        return;
    L61:
        f0 r111 = a;     // Catch: Throwable -> L63
        z0 r23 = z0.a;     // Catch: Throwable -> L63
        r111.h("com.facebook.appevents.UserDataStore.internalUserData", z0.n0(f));     // Catch: Throwable -> L63
        return;
    L63:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, f0.class);
    }

    private final void h(final String r3, final String r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        com.facebook.w.u().execute(new e0(r3, r4));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private static final void i(String r2, String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(f0.class) == false) goto L17;
        return;
    L17:
        Intrinsics.checkNotNullParameter(r2, "$key");     // Catch: Throwable -> L14
        Intrinsics.checkNotNullParameter(r3, "$value");     // Catch: Throwable -> L14
        if (d.get() == true) goto L8;
        a.d();     // Catch: Throwable -> L14
    L8:
        SharedPreferences r1 = c;     // Catch: Throwable -> L14
        if (r1 == null) goto L12;
        r1.edit().putString(r2, r3).apply();     // Catch: Throwable -> L14
        return;
    L12:
        Intrinsics.x("sharedPreferences");     // Catch: Throwable -> L14
        throw null;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, f0.class);
    }
}
