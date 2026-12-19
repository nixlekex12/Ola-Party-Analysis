package kotlinx.coroutines.internal;

import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@JvmInline
public final class b0<S extends a0<S>> {
    @NotNull
    public static <S extends a0<S>> Object a(@Nullable Object r0) {
        return r0;
    }

    @NotNull
    public static final S b(Object r1) {
        if (r1 == c.a()) goto L7;
        Intrinsics.f(r1, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (S) r1;
    L7:
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static final boolean c(Object r1) {
        if (r1 != c.a()) goto L5;
        return true;
    L5:
        return false;
    }
}
