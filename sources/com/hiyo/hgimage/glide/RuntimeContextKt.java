package com.hiyo.hgimage.glide;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class RuntimeContextKt {

    @Nullable
    private static k a;

    @NotNull
    private static final kotlin.j b = null;

    static {
        b = kotlin.k.b(RuntimeContextKt$defaultImageExecutor$2.INSTANCE);
    }

    @NotNull
    public static final i a() {
        k r0 = c();
        if (r0 == null) goto L7;
        i r1 = r0.d();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return new c();
    }

    private static final DefaultImageExecutor b() {
        return (DefaultImageExecutor) b.getValue();
    }

    @Nullable
    public static final k c() {
        return a;
    }

    @NotNull
    public static final m d() {
        k r0 = c();
        if (r0 == null) goto L7;
        m r1 = r0.f();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return b();
    }

    @Nullable
    public static final j e() {
        k r0 = c();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.logger();
    }

    public static final boolean f() {
        k r0 = c();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.e();
    }

    public static final boolean g() {
        k r0 = c();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.a();
    }

    public static final void h(@NotNull k r1) {
        Intrinsics.checkNotNullParameter(r1, "context");
        a = r1;
    }
}
