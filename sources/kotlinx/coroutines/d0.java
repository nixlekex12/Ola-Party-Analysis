package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class d0 {
    @InternalCoroutinesApi
    public static final void a(@NotNull CoroutineContext r1, @NotNull Throwable r2) {
        c0 r0 = (c0) r1.get(c0.c8);     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.s(r1, r2);     // Catch: Throwable -> L8
        return;
    L6:
        kotlinx.coroutines.internal.g.a(r1, r2);
        return;
    L8:
        th = move-exception;
        kotlinx.coroutines.internal.g.a(r1, b(r2, th));
    }

    @NotNull
    public static final Throwable b(@NotNull Throwable r2, @NotNull Throwable r3) {
        if (r2 != r3) goto L4;
        return r2;
    L4:
        RuntimeException r0 = new RuntimeException("Exception while trying to handle coroutine exception", r3);
        kotlin.e.a(r0, r2);
        return r0;
    }
}
