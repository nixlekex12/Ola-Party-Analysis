package com.facebook.appevents.ondeviceprocessing;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.RestrictTo;
import com.facebook.appevents.AppEvent;
import com.facebook.internal.z0;
import com.facebook.w;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final Set<String> b = null;

    static {
        a = new c();
        b = s0.h(new String[]{"fb_mobile_purchase", "StartTrial", "Subscribe"});
    }

    private c() {
    }

    public static /* synthetic */ void a(Context r0, String r1, String r2) {
        h(r0, r1, r2);
    }

    public static /* synthetic */ void b(String r0, AppEvent r1) {
        f(r0, r1);
    }

    private final boolean c(AppEvent r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L20;
        return false;
    L20:
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    L6:
        if (r5.isImplicit() == true) goto L8;
    L10:
        boolean r0 = false;
    L11:
        if ((!r5.isImplicit()) == true) goto L15;
        if (r0 == true) goto L15;
        return false;
    L15:
        return true;
    L8:
        if (b.contains(r5.getName()) == false) goto L10;
        r0 = true;
        goto L11
    }

    @JvmStatic
    public static final boolean d() {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L19;
        return false;
    L19:
    L16:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
        return false;
    L6:
        if (w.A(w.l()) == false) goto L8;
    L10:
        boolean r1 = false;
    L11:
        if (r1 == false) goto L21;
        if (RemoteServiceWrapper.b() == false) goto L22;
        return true;
    L22:
        return false;
    L21:
        return false;
    L8:
        if (z0.b0() == true) goto L10;
        r1 = true;
        goto L11
    }

    @JvmStatic
    public static final void e(@NotNull final String r3, @NotNull final AppEvent r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L12;
        return;
    L12:
        Intrinsics.checkNotNullParameter(r3, "applicationId");     // Catch: Throwable -> L9
        Intrinsics.checkNotNullParameter(r4, "event");     // Catch: Throwable -> L9
        if (a.c(r4) == false) goto L14;
        w.u().execute(new a(r3, r4));     // Catch: Throwable -> L9
        return;
    L14:
        return;
    L9:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
    }

    private static final void f(String r2, AppEvent r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "$applicationId");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r3, "$event");     // Catch: Throwable -> L7
        RemoteServiceWrapper r1 = RemoteServiceWrapper.a;     // Catch: Throwable -> L7
        RemoteServiceWrapper.c(r2, r.e(r3));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
    }

    @JvmStatic
    public static final void g(@Nullable final String r4, @Nullable final String r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L14;
        return;
    L14:
        final Context r1 = w.l();     // Catch: Throwable -> L11
        if (r1 == null) goto L16;
        if (r4 == null) goto L17;
        if (r5 == null) goto L18;
        w.u().execute(new b(r1, r5, r4));     // Catch: Throwable -> L11
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
    }

    private static final void h(Context r6, String r7, String r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L12;
        return;
    L12:
        Intrinsics.checkNotNullParameter(r6, "$context");     // Catch: Throwable -> L9
        SharedPreferences r9 = r6.getSharedPreferences(r7, 0);     // Catch: Throwable -> L9
        String r10 = Intrinsics.o(r8, "pingForOnDevice");     // Catch: Throwable -> L9
        if (r9.getLong(r10, 0) != 0) goto L14;
        RemoteServiceWrapper.e(r8);     // Catch: Throwable -> L9
        SharedPreferences.Editor r11 = r9.edit();     // Catch: Throwable -> L9
        r11.putLong(r10, System.currentTimeMillis());     // Catch: Throwable -> L9
        r11.apply();     // Catch: Throwable -> L9
        return;
    L14:
        return;
    L9:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
    }
}
