package kotlinx.coroutines;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class o {
    @InternalCoroutinesApi
    public static final void a(@NotNull l<?> r1, @NotNull t0 r2) {
        r1.y(new u0(r2));
    }

    @NotNull
    public static final <T> m<T> b(@NotNull kotlin.coroutines.c<? super T> r2) {
        if ((r2 instanceof kotlinx.coroutines.internal.h) == false) goto L5;
        m<T> r0 = ((kotlinx.coroutines.internal.h) r2).k();
        if (r0 == null) goto L16;
        if (r0.M() == true) goto L12;
        r0 = null;
    L12:
        if (r0 == null) goto L16;
        return r0;
    L16:
        return new m(r2, 2);
    L5:
        return new m(r2, 1);
    }
}
