package com.yy.base.taskexecutor.job;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static /* synthetic */ void a(Function2 r0, Object r1, e r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ f b(Function2 r0, Object r1) {
        return d(r0, r1);
    }

    @NotNull
    public static final <T, E> a<E> c(@NotNull a<T> r1, @NotNull final Function2<? super T, ? super e<E>, Unit> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "action");
        a<E> r3 = (a<E>) r1.d(new b(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "flatMap<E> { p ->\n      …Callback)\n        }\n    }");
        return r3;
    }

    private static final f d(final Function2 r1, final Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$action");
        return new c(r1, r2);
    }

    private static final void e(Function2 r1, Object r2, e r3) {
        Intrinsics.checkNotNullParameter(r1, "$action");
        Intrinsics.checkNotNullExpressionValue(r3, "singleResultCallback");
        r1.invoke(r2, r3);
    }

    @NotNull
    public static final <T> a<T> f(@NotNull T r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        a<T> r2 = a.e(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "just(this)");
        return r2;
    }
}
