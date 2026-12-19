package kotlin.coroutines.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class e {
    /* JADX WARN: Multi-variable type inference failed */
    @SinceKotlin
    @NotNull
    public static final <T> kotlin.coroutines.c<T> a(@NotNull kotlin.coroutines.c<? super T> r1) {
        Intrinsics.checkNotNullParameter(r1, "completion");
        return r1;
    }

    @SinceKotlin
    public static final void b(@NotNull kotlin.coroutines.c<?> r1) {
        Intrinsics.checkNotNullParameter(r1, "frame");
    }

    @SinceKotlin
    public static final void c(@NotNull kotlin.coroutines.c<?> r1) {
        Intrinsics.checkNotNullParameter(r1, "frame");
    }
}
