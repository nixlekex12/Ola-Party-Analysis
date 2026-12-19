package com.facebook.appevents.eventdeactivation;

import androidx.annotation.RestrictTo;
import com.facebook.appevents.AppEvent;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.t;
import com.facebook.internal.z0;
import com.facebook.w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class a {

    @NotNull
    public static final a a = null;
    private static boolean b;

    @NotNull
    private static final List<C0318a> c = null;

    @NotNull
    private static final Set<String> d = null;

    /* JADX INFO: renamed from: com.facebook.appevents.eventdeactivation.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0318a {

        @NotNull
        private String a;

        @NotNull
        private List<String> b;

        public C0318a(@NotNull String r2, @NotNull List<String> r3) {
            Intrinsics.checkNotNullParameter(r2, "eventName");
            Intrinsics.checkNotNullParameter(r3, "deprecateParams");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final List<String> a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        public final void c(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }
    }

    static {
        a = new a();
        c = new ArrayList();
        d = new HashSet();
    }

    private a() {
    }

    @JvmStatic
    public static final void a() {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L11;
        return;
    L11:
        b = true;     // Catch: Throwable -> L8
        a.b();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
    }

    private final synchronized void b() {
        monitor-enter(this);
    L36:
        th = move-exception;
        throw th;
    L4:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L41;
        monitor-exit(this);
        return;
    L41:
        FetchedAppSettingsManager r0 = FetchedAppSettingsManager.a;     // Catch: Throwable -> L30 Exception -> L39
        boolean r1 = false;
        t r2 = FetchedAppSettingsManager.q(w.m(), false);     // Catch: Throwable -> L30 Exception -> L39
        if (r2 != null) goto L11;
        monitor-exit(this);
        return;
    L11:
        String r3 = r2.n();     // Catch: Throwable -> L30 Exception -> L39
        if (r3 == null) goto L34;
        if (r3.length() <= 0) goto L16;
        r1 = true;
    L16:
        if (r1 == false) goto L34;
        JSONObject r4 = new JSONObject(r3);     // Catch: Throwable -> L30 Exception -> L39
        c.clear();     // Catch: Throwable -> L30 Exception -> L39
        Iterator<String> r5 = r4.keys();     // Catch: Throwable -> L30 Exception -> L39
    L18:
        if (r5.hasNext() == false) goto L34;
        String r6 = r5.next();     // Catch: Throwable -> L30 Exception -> L39
        JSONObject r7 = r4.getJSONObject(r6);     // Catch: Throwable -> L30 Exception -> L39
        if (r7 == null) goto L18;
        if (r7.optBoolean("is_deprecated_event") == true) goto L24;
        JSONArray r8 = r7.optJSONArray("deprecated_param");     // Catch: Throwable -> L30 Exception -> L39
        Intrinsics.checkNotNullExpressionValue(r6, "key");     // Catch: Throwable -> L30 Exception -> L39
        C0318a r9 = new C0318a(r6, new ArrayList());     // Catch: Throwable -> L30 Exception -> L39
        if (r8 == null) goto L28;
        r9.c(z0.n(r8));     // Catch: Throwable -> L30 Exception -> L39
    L28:
        c.add(r9);     // Catch: Throwable -> L30 Exception -> L39
        goto L18
    L24:
        Set<String> r10 = d;     // Catch: Throwable -> L30 Exception -> L39
        Intrinsics.checkNotNullExpressionValue(r6, "key");     // Catch: Throwable -> L30 Exception -> L39
        r10.add(r6);     // Catch: Throwable -> L30 Exception -> L39
        goto L18
    L30:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L36
        return;
    L34:
        monitor-exit(this);
    }

    @JvmStatic
    public static final void c(@NotNull Map<String, String> r7, @NotNull String r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L25;
        return;
    L25:
        Intrinsics.checkNotNullParameter(r7, "parameters");     // Catch: Throwable -> L22
        Intrinsics.checkNotNullParameter(r8, "eventName");     // Catch: Throwable -> L22
        if (b == true) goto L8;
        return;
    L8:
        ArrayList r1 = new ArrayList(r7.keySet());     // Catch: Throwable -> L22
        Iterator r2 = new ArrayList(c).iterator();     // Catch: Throwable -> L22
    L10:
        if (r2.hasNext() == false) goto L21;
        C0318a r3 = (C0318a) r2.next();     // Catch: Throwable -> L22
        if (Intrinsics.c(r3.b(), r8) == false) goto L10;
        Iterator r4 = r1.iterator();     // Catch: Throwable -> L22
    L16:
        if (r4.hasNext() == false) goto L10;
        String r5 = (String) r4.next();     // Catch: Throwable -> L22
        if (r3.a().contains(r5) == false) goto L16;
        r7.remove(r5);     // Catch: Throwable -> L22
        goto L16
    L21:
        return;
    L22:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
    }

    @JvmStatic
    public static final void d(@NotNull List<AppEvent> r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L19;
        return;
    L19:
        Intrinsics.checkNotNullParameter(r3, "events");     // Catch: Throwable -> L16
        if (b == true) goto L8;
        return;
    L8:
        Iterator<AppEvent> r4 = r3.iterator();     // Catch: Throwable -> L16
    L10:
        if (r4.hasNext() == false) goto L15;
        AppEvent r1 = r4.next();     // Catch: Throwable -> L16
        if (d.contains(r1.getName()) == false) goto L10;
        r4.remove();     // Catch: Throwable -> L16
        goto L10
    L15:
        return;
    L16:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
    }
}
