package com.facebook.appevents.iap;

import android.content.Context;
import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    public static /* synthetic */ void a() {
        e();
    }

    public static /* synthetic */ void b() {
        f();
    }

    private final void c() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        j r0 = j.a;     // Catch: Throwable -> L7
        h.b r1 = h.s;     // Catch: Throwable -> L7
        j.e(r1.d(), r1.e());     // Catch: Throwable -> L7
        r1.d().clear();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmStatic
    public static final void d(@NotNull Context r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(f.class) == false) goto L22;
        return;
    L22:
        Intrinsics.checkNotNullParameter(r3, "context");     // Catch: Throwable -> L19
        if (m.a("com.android.billingclient.api.Purchase") != null) goto L8;
        return;
    L8:
        h.b r1 = h.s;     // Catch: Throwable -> L19
        h r4 = r1.c(r3);     // Catch: Throwable -> L19
        if (r4 != null) goto L12;
        return;
    L12:
        if (r1.f().get() == true) goto L15;
        return;
    L15:
        if (j.d() == false) goto L17;
        r4.p("inapp", new d());     // Catch: Throwable -> L19
        return;
    L17:
        r4.o("inapp", new e());     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, f.class);
    }

    private static final void e() {
        if (com.facebook.internal.instrument.crashshield.a.d(f.class) == false) goto L10;
        return;
    L10:
        a.c();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, f.class);
    }

    private static final void f() {
        if (com.facebook.internal.instrument.crashshield.a.d(f.class) == false) goto L10;
        return;
    L10:
        a.c();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, f.class);
    }
}
