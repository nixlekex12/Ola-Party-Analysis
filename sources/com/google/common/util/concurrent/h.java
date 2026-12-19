package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class h extends k {
    @CanIgnoreReturnValue
    @ParametricNullness
    public static <V> V a(Future<V> r2) throws ExecutionException {
        com.google.common.base.o.z(r2.isDone(), "Future was expected to be done: %s", r2);
        return (V) u.a(r2);
    }

    public static <V> m<V> b(Throwable r1) {
        com.google.common.base.o.p(r1);
        return new l.a(r1);
    }

    public static <V> m<V> c(@ParametricNullness V r1) {
        if (r1 != null) goto L6;
        return (m<V>) l.b;
    L6:
        return new l(r1);
    }

    @Beta
    public static <I, O> m<O> d(m<I> r0, com.google.common.base.g<? super I, ? extends O> r1, Executor r2) {
        return a.F(r0, r1, r2);
    }
}
