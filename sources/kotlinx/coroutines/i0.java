package kotlinx.coroutines;

import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class i0 {
    @NotNull
    public static final String a(@NotNull Object r0) {
        return r0.getClass().getSimpleName();
    }

    @NotNull
    public static final String b(@NotNull Object r0) {
        return Integer.toHexString(System.identityHashCode(r0));
    }

    @NotNull
    public static final String c(@NotNull kotlin.coroutines.c<?> r3) {
        if ((r3 instanceof kotlinx.coroutines.internal.h) == false) goto L16;
        return r3.toString();
    L16:
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L8
        Object r2 = Result.m826constructorimpl(r3 + '@' + b(r3));     // Catch: Throwable -> L8
    L11:
        if (Result.m829exceptionOrNullimpl(r2) == null) goto L15;
        r2 = r3.getClass().getName() + '@' + b(r3);
    L15:
        return (String) r2;
    L8:
        th = move-exception;
        Result.a r4 = Result.Companion;
        r2 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L11
    }
}
