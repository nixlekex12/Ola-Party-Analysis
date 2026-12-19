package com.facebook.appevents.aam;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.t;
import com.facebook.internal.z0;
import com.facebook.w;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class b {

    @NotNull
    public static final b a = null;
    private static final String b = null;
    private static boolean c;

    static {
        a = new b();
        b = b.class.getCanonicalName();
    }

    private b() {
    }

    public static /* synthetic */ void a() {
        c();
    }

    @JvmStatic
    public static final void b() {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L17;
        return;
    L17:
        w.u().execute(new a());     // Catch: Throwable -> L7 Exception -> L9
    L14:
        return;
    L9:
        e = move-exception;
        z0 r2 = z0.a;     // Catch: Throwable -> L7
        z0.k0(b, e);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
    }

    private static final void c() {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L12;
        return;
    L12:
        Context r1 = w.l();     // Catch: Throwable -> L9
        if (com.facebook.internal.b.f.h(r1) == true) goto L14;
        a.e();     // Catch: Throwable -> L9
        c = true;     // Catch: Throwable -> L9
        return;
    L14:
        return;
    L9:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
    }

    @JvmStatic
    @UiThread
    public static final void d(@NotNull Activity r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L17;
        return;
    L17:
        Intrinsics.checkNotNullParameter(r2, "activity");     // Catch: Throwable -> L13
        if (c == true) goto L9;
        return;
    L9:
        if (d.d.c().isEmpty() == true) goto L21;
        f.f.e(r2);     // Catch: Exception -> L16 Throwable -> L13
        return;
        goto L22
    L21:
        return;
    L22:
        return;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
    }

    private final void e() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return;
    L16:
        FetchedAppSettingsManager r0 = FetchedAppSettingsManager.a;     // Catch: Throwable -> L13
        t r1 = FetchedAppSettingsManager.q(w.m(), false);     // Catch: Throwable -> L13
        if (r1 != null) goto L8;
        return;
    L8:
        String r2 = r1.l();     // Catch: Throwable -> L13
        if (r2 != null) goto L11;
        return;
    L11:
        d.d.d(r2);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
