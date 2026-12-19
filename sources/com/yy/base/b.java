package com.yy.base;

import android.app.Application;
import android.content.Context;
import com.yy.base.activity.ActivityLifecycleImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final b a = null;

    @Nullable
    private static Application b;

    static {
        a = new b();
    }

    private b() {
    }

    @JvmStatic
    @NotNull
    public static final Application a() {
        Application r0 = b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Context r1 = g.b;
        if (r1 == null) goto L10;
        b((Application) r1);
    L8:
        Application r2 = b;
        Intrinsics.e(r2);
        return r2;
    L10:
        b(ActivityLifecycleImpl.i().h());
        if (b == null) goto L14;
        a.l("Frameworks", h.f(b) + " reflect app success.", new Object[0]);
        goto L8
    L14:
        throw new NullPointerException("reflect failed.");
    }

    @JvmStatic
    public static final void b(@Nullable Application r2) {
        if (r2 != null) goto L5;
        a.f("Frameworks", "app is null.");
        return;
    L5:
        Application r0 = b;
        if (r0 != null) goto L10;
        b = r2;
        a.c(r2);
        return;
    L10:
        if (Intrinsics.c(r0, r2) == false) goto L12;
        return;
    L12:
        ActivityLifecycleImpl.i().t(b);
        b = r2;
        a.c(r2);
        ActivityLifecycleImpl.i().l(b);
    }

    private final void c(Application r1) {
        g.b = r1;
        g.d = h.h(r1);
    }
}
