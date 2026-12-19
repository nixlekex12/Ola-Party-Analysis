package kotlin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@WasExperimental
public final class a<T, R> {

    @NotNull
    private final kotlin.jvm.functions.n<c<T, R>, T, kotlin.coroutines.c<? super R>, Object> a;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull kotlin.jvm.functions.n<? super c<T, R>, ? super T, ? super kotlin.coroutines.c<? super R>, ? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "block");
        this.a = r2;
    }

    @NotNull
    public final kotlin.jvm.functions.n<c<T, R>, T, kotlin.coroutines.c<? super R>, Object> a() {
        return this.a;
    }
}
