package com.yy.hago.gamesdk;

import com.yy.hago.gamesdk.interfaces.b;
import com.yy.hago.gamesdk.interfaces.e;
import com.yy.hago.gamesdk.interfaces.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class a {
    private static boolean a;
    private static boolean b;

    @Nullable
    private static e c;

    @Nullable
    private static b d;

    @Nullable
    private static f e;

    @NotNull
    public static com.yy.hago.gamesdk.api.a f;

    @NotNull
    public static final com.yy.hago.gamesdk.api.a a() {
        com.yy.hago.gamesdk.api.a r0 = f;
        if (r0 != null) goto L5;
        Intrinsics.x("codeModel");
    L5:
        return r0;
    }

    @Nullable
    public static final b b() {
        return d;
    }

    public static final boolean c() {
        return a;
    }

    @Nullable
    public static final e d() {
        return c;
    }

    @Nullable
    public static final f e() {
        return e;
    }

    public static final boolean f() {
        return b;
    }

    public static final void g(@NotNull com.yy.hago.gamesdk.api.a r1) {
        Intrinsics.g(r1, "<set-?>");
        f = r1;
    }

    public static final void h(boolean r0) {
        b = r0;
    }

    public static final void i(@Nullable b r0) {
        d = r0;
    }

    public static final void j(boolean r0) {
        a = r0;
    }

    public static final void k(@Nullable e r0) {
        c = r0;
    }

    public static final void l(@Nullable f r0) {
        e = r0;
    }
}
