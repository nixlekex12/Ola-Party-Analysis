package com.facebook.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.GraphRequest;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class s {

    @NotNull
    public static final s a = null;

    @Nullable
    private static final String b = null;

    @NotNull
    private static final AtomicBoolean c = null;

    @NotNull
    private static final ConcurrentLinkedQueue<a> d = null;

    @NotNull
    private static final Map<String, JSONObject> e = null;

    @Nullable
    private static Long f;

    @Nullable
    private static com.facebook.internal.gatekeeper.b g;

    @Metadata
    public interface a {
        void a();
    }

    static {
        a = new s();
        b = kotlin.jvm.internal.z.b(s.class).f();
        c = new AtomicBoolean(false);
        d = new ConcurrentLinkedQueue();
        e = new ConcurrentHashMap();
    }

    private s() {
    }

    public static /* synthetic */ void a(a r0) {
        l(r0);
    }

    public static /* synthetic */ void b(String r0, Context r1, String r2) {
        i(r0, r1, r2);
    }

    private final JSONObject c(String r6) {
        Bundle r7 = new Bundle();
        r7.putString("platform", "android");
        r7.putString(HianalyticsBaseData.SDK_VERSION, com.facebook.w.C());
        r7.putString("fields", "gatekeepers");
        GraphRequest.c r0 = GraphRequest.n;
        kotlin.jvm.internal.d0 r1 = kotlin.jvm.internal.d0.a;
        String r2 = String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1));
        Intrinsics.checkNotNullExpressionValue(r2, "java.lang.String.format(format, *args)");
        GraphRequest r3 = r0.x(null, r2, null);
        r3.J(r7);
        JSONObject r8 = r3.k().d();
        if (r8 == null) goto L5;
        return r8;
    L5:
        return new JSONObject();
    }

    @JvmStatic
    public static final boolean d(@NotNull String r1, @Nullable String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "name");
        Map<String, Boolean> r4 = a.e(r2);
        if (r4.containsKey(r1) == false) goto L10;
        Boolean r5 = r4.get(r1);
        if (r5 != null) goto L9;
        return r3;
    L9:
        return r5.booleanValue();
    L10:
        return r3;
    }

    private final boolean f(Long r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if ((System.currentTimeMillis() - r6.longValue()) >= 3600000) goto L9;
        return true;
    L9:
        return false;
    }

    @JvmStatic
    public static final synchronized void h(@Nullable a r8) {
        monitor-enter(s.class);
        if (r8 != null) goto L40;
    L8:
        final String r9 = com.facebook.w.m();     // Catch: Throwable -> L6
        s r1 = a;     // Catch: Throwable -> L6
        if (r1.f(f) == true) goto L11;
    L15:
        final Context r2 = com.facebook.w.l();     // Catch: Throwable -> L6
        kotlin.jvm.internal.d0 r3 = kotlin.jvm.internal.d0.a;     // Catch: Throwable -> L6
        final String r4 = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{r9}, 1));     // Catch: Throwable -> L6
        Intrinsics.checkNotNullExpressionValue(r4, "java.lang.String.format(format, *args)");     // Catch: Throwable -> L6
        if (r2 != null) goto L19;
        monitor-exit(s.class);
        return;
    L19:
        JSONObject r6 = null;
        String r5 = r2.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(r4, null);     // Catch: Throwable -> L6
        if (z0.e0(r5) == false) goto L41;
    L27:
        Executor r7 = com.facebook.w.u();     // Catch: Throwable -> L6
        if (r7 != null) goto L32;
        monitor-exit(s.class);
        return;
    L32:
        if (c.compareAndSet(false, true) == true) goto L35;
        monitor-exit(s.class);
        return;
    L35:
        r7.execute(new q(r9, r2, r4));     // Catch: Throwable -> L6
        monitor-exit(s.class);
        return;
    L41:
        r6 = new JSONObject(r5);     // Catch: Throwable -> L6 JSONException -> L23
    L25:
        if (r6 == null) goto L27;
        j(r9, r6);     // Catch: Throwable -> L6
        goto L27
    L23:
        e = move-exception;
        z0.k0("FacebookSDK", e);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    L11:
        if (e.containsKey(r9) == false) goto L15;
        r1.k();     // Catch: Throwable -> L6
        monitor-exit(s.class);
        return;
    L40:
        d.add(r8);     // Catch: Throwable -> L6
        goto L8
    }

    private static final void i(String r4, Context r5, String r6) {
        Intrinsics.checkNotNullParameter(r4, "$applicationId");
        Intrinsics.checkNotNullParameter(r5, "$context");
        Intrinsics.checkNotNullParameter(r6, "$gateKeepersKey");
        s r0 = a;
        JSONObject r1 = r0.c(r4);
        if (r1.length() == 0) goto L5;
        j(r4, r1);
        r5.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(r6, r1.toString()).apply();
        f = Long.valueOf(System.currentTimeMillis());
    L5:
        r0.k();
        c.set(false);
    }

    @JvmStatic
    @VisibleForTesting
    @NotNull
    public static final synchronized JSONObject j(@NotNull String r7, @Nullable JSONObject r8) {
        monitor-enter(s.class);
        Intrinsics.checkNotNullParameter(r7, "applicationId");     // Catch: Throwable -> L32
        JSONObject r1 = e.get(r7);     // Catch: Throwable -> L32
        if (r1 != null) goto L7;
        r1 = new JSONObject();     // Catch: Throwable -> L32
    L7:
        int r2 = 0;
        JSONObject r3 = null;
        if (r8 == null) goto L14;
        JSONArray r9 = r8.optJSONArray(RemoteMessageConst.DATA);     // Catch: Throwable -> L32
        if (r9 == null) goto L14;
        r3 = r9.optJSONObject(0);     // Catch: Throwable -> L32
    L14:
        if (r3 != null) goto L16;
        r3 = new JSONObject();     // Catch: Throwable -> L32
    L16:
        JSONArray r10 = r3.optJSONArray("gatekeepers");     // Catch: Throwable -> L32
        if (r10 != null) goto L19;
        r10 = new JSONArray();     // Catch: Throwable -> L32
    L19:
        int r4 = r10.length();     // Catch: Throwable -> L32
        if (r4 <= 0) goto L29;
    L21:
        int r5 = r2 + 1;
        JSONObject r6 = r10.getJSONObject(r2);     // Catch: JSONException -> L24 Throwable -> L32
        r1.put(r6.getString("key"), r6.getBoolean("value"));     // Catch: JSONException -> L24 Throwable -> L32
    L26:
        if (r5 >= r4) goto L29;
        r2 = r5;
        goto L21
    L24:
        e = move-exception;
        z0.k0("FacebookSDK", e);     // Catch: Throwable -> L32
    L29:
        e.put(r7, r1);     // Catch: Throwable -> L32
        monitor-exit(s.class);
        return r1;
    L32:
        th = move-exception;
        throw th;
    }

    private final void k() {
        Handler r0 = new Handler(Looper.getMainLooper());
    L3:
        ConcurrentLinkedQueue<a> r1 = d;
        if (r1.isEmpty() == true) goto L8;
        final a r2 = r1.poll();
        if (r2 == null) goto L3;
        r0.post(new r(r2));
        goto L3
    }

    private static final void l(a r0) {
        r0.a();
    }

    @JvmStatic
    @NotNull
    public static final JSONObject m(@NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "applicationId");
        if (r5 == true) goto L10;
        Map<String, JSONObject> r6 = e;
        if (r6.containsKey(r4) == false) goto L10;
        JSONObject r7 = r6.get(r4);
        if (r7 == null) goto L9;
        return r7;
    L9:
        return new JSONObject();
    L10:
        JSONObject r8 = a.c(r4);
        Context r0 = com.facebook.w.l();
        kotlin.jvm.internal.d0 r1 = kotlin.jvm.internal.d0.a;
        String r2 = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{r4}, 1));
        Intrinsics.checkNotNullExpressionValue(r2, "java.lang.String.format(format, *args)");
        r0.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(r2, r8.toString()).apply();
        return j(r4, r8);
    }

    @NotNull
    public final Map<String, Boolean> e(@Nullable String r8) {
        g();
        if (r8 == null) goto L33;
        Map<String, JSONObject> r0 = e;
        if (r0.containsKey(r8) == false) goto L33;
        com.facebook.internal.gatekeeper.b r1 = g;
        if (r1 != null) goto L10;
        List<com.facebook.internal.gatekeeper.a> r2 = null;
    L11:
        if (r2 == null) goto L16;
        HashMap r9 = new HashMap();
        Iterator<T> r3 = r2.iterator();
    L14:
        if (r3.hasNext() == false) goto L37;
        com.facebook.internal.gatekeeper.a r4 = (com.facebook.internal.gatekeeper.a) r3.next();
        r9.put(r4.a(), Boolean.valueOf(r4.b()));
        goto L14
    L37:
        return r9;
    L16:
        HashMap r5 = new HashMap();
        JSONObject r6 = r0.get(r8);
        if (r6 != null) goto L19;
        r6 = new JSONObject();
    L19:
        Iterator<String> r7 = r6.keys();
    L21:
        if (r7.hasNext() == false) goto L23;
        String r10 = r7.next();
        Intrinsics.checkNotNullExpressionValue(r10, "key");
        r5.put(r10, Boolean.valueOf(r6.optBoolean(r10)));
        goto L21
    L23:
        com.facebook.internal.gatekeeper.b r11 = g;
        if (r11 != null) goto L26;
        r11 = new com.facebook.internal.gatekeeper.b();
    L26:
        ArrayList r12 = new ArrayList(r5.size());
        Iterator r13 = r5.entrySet().iterator();
    L28:
        if (r13.hasNext() == false) goto L30;
        Map.Entry r14 = (Map.Entry) r13.next();
        r12.add(new com.facebook.internal.gatekeeper.a((String) r14.getKey(), ((Boolean) r14.getValue()).booleanValue()));
        goto L28
    L30:
        r11.b(r8, r12);
        g = r11;
        return r5;
    L10:
        r2 = r1.a(r8);
    L33:
        return new HashMap();
    }

    public final void g() {
        h(null);
    }
}
