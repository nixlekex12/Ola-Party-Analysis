package kotlinx.coroutines;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class a0 {
    @NotNull
    public static final <T> Object a(@Nullable Object r0, @NotNull kotlin.coroutines.c<? super T> r1) {
        if ((r0 instanceof x) == false) goto L6;
        Result.a r2 = Result.Companion;
        r0 = kotlin.n.a(((x) r0).a);
    L6:
        return Result.m826constructorimpl(r0);
    }

    @Nullable
    public static final <T> Object b(@NotNull Object r3, @Nullable Function1<? super Throwable, Unit> r4) {
        Throwable r0 = Result.m829exceptionOrNullimpl(r3);
        if (r0 != null) goto L7;
        if (r4 != null) goto L9;
        return r3;
    L9:
        return new y(r3, r4);
    L7:
        return new x(r0, false, 2, null);
    }

    @Nullable
    public static final <T> Object c(@NotNull Object r3, @NotNull l<?> r4) {
        Throwable r5 = Result.m829exceptionOrNullimpl(r3);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return new x(r5, false, 2, null);
    }

    public static /* synthetic */ Object d(Object r0, Function1 r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = null;
    L6:
        return b(r0, r1);
    }
}
