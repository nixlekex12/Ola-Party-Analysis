package com.hago.kmmbase;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class l {
    public static final void a(@NotNull k r1, @Nullable Object r2, @NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r3, "block");
        r1.a(r2);     // Catch: Throwable -> L6
        r3.invoke();     // Catch: Throwable -> L6
        r1.c(r2);
        return;
    L6:
        th = move-exception;
        r1.c(r2);
        throw th;
    }

    public static /* synthetic */ void b(k r0, Object r1, Function0 r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = null;
    L5:
        a(r0, r1, r2);
    }

    public static final <T> T c(@NotNull k r1, @Nullable Object r2, @NotNull Function0<? extends T> r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r3, "block");
        r1.a(r2);     // Catch: Throwable -> L6
        T r4 = r3.invoke();     // Catch: Throwable -> L6
        r1.c(r2);
        return r4;
    L6:
        th = move-exception;
        r1.c(r2);
        throw th;
    }

    public static /* synthetic */ Object d(k r0, Object r1, Function0 r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = null;
    L6:
        return c(r0, r1, r2);
    }
}
