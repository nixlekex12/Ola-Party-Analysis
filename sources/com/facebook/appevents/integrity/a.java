package com.facebook.appevents.integrity;

import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.t;
import com.facebook.internal.z0;
import com.facebook.w;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;
    private static boolean b;

    @NotNull
    private static Set<String> c;

    static {
        a = new a();
        c = new HashSet();
    }

    private a() {
    }

    @JvmStatic
    public static final void a() {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L18;
        return;
    L18:
        a.c();     // Catch: Throwable -> L15
        Set<String> r1 = c;     // Catch: Throwable -> L15
        if (r1 != null) goto L8;
    L11:
        boolean r2 = true;
    L12:
        if (r2 == true) goto L20;
        b = true;     // Catch: Throwable -> L15
        return;
    L20:
        return;
    L8:
        if (r1.isEmpty() == true) goto L11;
        r2 = false;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
    }

    @JvmStatic
    public static final boolean b(@NotNull String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L13;
        return false;
    L13:
        Intrinsics.checkNotNullParameter(r3, "eventName");     // Catch: Throwable -> L10
        if (b == true) goto L8;
        return false;
    L8:
        return c.contains(r3);
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
        return false;
    }

    private final void c() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return;
    L16:
        FetchedAppSettingsManager r0 = FetchedAppSettingsManager.a;     // Catch: Throwable -> L13
        t r1 = FetchedAppSettingsManager.q(w.m(), false);     // Catch: Throwable -> L13
        if (r1 != null) goto L8;
        return;
    L8:
        z0 r2 = z0.a;     // Catch: Throwable -> L13
        HashSet<String> r3 = z0.m(r1.b());     // Catch: Throwable -> L13
        if (r3 == null) goto L18;
        c = r3;     // Catch: Throwable -> L13
        return;
    L18:
        return;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
