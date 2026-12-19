package com.facebook.appevents.integrity;

import android.os.Bundle;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.t;
import com.facebook.w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class ProtectedModeManager {

    @NotNull
    public static final ProtectedModeManager a = null;
    private static boolean b;

    @NotNull
    private static final j c = null;

    @Nullable
    private static HashSet<String> d;

    static {
        a = new ProtectedModeManager();
        c = k.b(ProtectedModeManager$defaultStandardParameterNames$2.INSTANCE);
    }

    private ProtectedModeManager() {
    }

    private final HashSet<String> a(JSONArray r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L5;
        return null;
    L5:
        if (r7 != null) goto L19;
    L18:
        return null;
    L19:
    L16:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        goto L18
    L7:
        if (r7.length() == 0) goto L18;
        HashSet<String> r0 = new HashSet();     // Catch: Throwable -> L16
        int r2 = 0;
        int r3 = r7.length();     // Catch: Throwable -> L16
        if (r3 <= 0) goto L15;
    L11:
        int r4 = r2 + 1;     // Catch: Throwable -> L16
        String r5 = r7.getString(r2);     // Catch: Throwable -> L16
        Intrinsics.checkNotNullExpressionValue(r5, "jsonArray.getString(i)");     // Catch: Throwable -> L16
        r0.add(r5);     // Catch: Throwable -> L16
        if (r4 >= r3) goto L15;
        r2 = r4;
    L15:
        return r0;
    }

    @JvmStatic
    public static final void b() {
        if (com.facebook.internal.instrument.crashshield.a.d(ProtectedModeManager.class) == false) goto L11;
        return;
    L11:
        b = true;     // Catch: Throwable -> L8
        a.d();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, ProtectedModeManager.class);
    }

    private final void d() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return;
    L16:
        FetchedAppSettingsManager r0 = FetchedAppSettingsManager.a;     // Catch: Throwable -> L13
        t r1 = FetchedAppSettingsManager.q(w.m(), false);     // Catch: Throwable -> L13
        if (r1 != null) goto L8;
        return;
    L8:
        HashSet<String> r2 = a(r1.k());     // Catch: Throwable -> L13
        if (r2 != null) goto L11;
        r2 = c();     // Catch: Throwable -> L13
    L11:
        d = r2;     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmStatic
    public static final void e(@Nullable Bundle r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(ProtectedModeManager.class) == false) goto L28;
        return;
    L28:
    L25:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, ProtectedModeManager.class);
        return;
    L6:
        if (b == false) goto L36;
        if (r5 != null) goto L9;
        return;
    L9:
        if (r5.isEmpty() == false) goto L11;
        return;
    L11:
        if (d == null) goto L39;
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L25
        Set<String> r2 = r5.keySet();     // Catch: Throwable -> L25
        Intrinsics.checkNotNullExpressionValue(r2, "parameters.keySet()");     // Catch: Throwable -> L25
        Iterator<T> r3 = r2.iterator();     // Catch: Throwable -> L25
    L15:
        if (r3.hasNext() == false) goto L19;
        String r4 = (String) r3.next();     // Catch: Throwable -> L25
        HashSet<String> r6 = d;     // Catch: Throwable -> L25
        Intrinsics.e(r6);     // Catch: Throwable -> L25
        if (r6.contains(r4) == true) goto L15;
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.MessageBody.PARAM);     // Catch: Throwable -> L25
        r1.add(r4);     // Catch: Throwable -> L25
        goto L15
    L19:
        Iterator r7 = r1.iterator();     // Catch: Throwable -> L25
    L21:
        if (r7.hasNext() == false) goto L23;
        r5.remove((String) r7.next());     // Catch: Throwable -> L25
        goto L21
    L23:
        r5.putString("pm", "1");     // Catch: Throwable -> L25
        return;
    L39:
        return;
    }

    @NotNull
    public final HashSet<String> c() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        return (HashSet) c.getValue();
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    public final boolean f(@NotNull Bundle r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L14;
        return false;
    L14:
        Intrinsics.checkNotNullParameter(r4, "parameters");     // Catch: Throwable -> L11
        if (r4.containsKey("pm") == false) goto L16;
        if (Intrinsics.c(r4.get("pm"), "1") == false) goto L17;
        return true;
    L17:
        return false;
    L16:
        return false;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }
}
