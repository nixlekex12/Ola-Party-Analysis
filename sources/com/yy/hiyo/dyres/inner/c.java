package com.yy.hiyo.dyres.inner;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @NotNull
    public static final c a = null;

    @Nullable
    private static a b;

    @NotNull
    private static final Set<n> c = null;

    static {
        a = new c();
        c = new LinkedHashSet();
    }

    private c() {
    }

    @NotNull
    public final Set<n> a() {
        return c;
    }

    public final void b(@NotNull n r2) {
        Intrinsics.checkNotNullParameter(r2, "dr");
        c.add(r2);
        a r0 = b;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    public final void c(@Nullable a r1) {
        b = r1;
    }
}
