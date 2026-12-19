package com.yy.base.utils.bridge;

import com.yy.base.f;
import com.yy.base.utils.u;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @NotNull
    public static final d a = null;

    @Nullable
    private static b b;

    static {
        a = new d();
    }

    private d() {
    }

    public static /* synthetic */ void a(Runnable r0) {
        d(r0);
    }

    @JvmStatic
    public static final int b() {
        b r0 = b;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.a();
    }

    @JvmStatic
    @NotNull
    public static final a c() {
        b r0 = b;
        if (r0 == null) goto L7;
        a r1 = r0.c();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return new c();
    }

    private static final void d(Runnable r0) {
        f.e(r0);
    }

    @JvmStatic
    public static final boolean e() {
        b r0 = b;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.b();
    }

    public static final void f(@Nullable b r0) {
        b = r0;
        u.y();
    }
}
